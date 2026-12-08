package com.blackberry.inputmethod.llama;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.UserManager;
import android.preference.PreferenceManager;
import android.util.Log;
import com.blackberry.inputmethod.core.ImeApplication;
import com.blackberry.inputmethod.core.SubtypeSwitcher;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.settings.SettingsValues;
import com.blackberry.nuanceshim.WordInfo;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Not in the original app: a second word prediction engine, a language model run on the device by
 * llama.cpp, that the user can choose instead of Nuance XT9 (Settings, Prediction and correction).
 *
 * It answers the same calls the keyboard makes to {@link com.blackberry.nuanceshim.NuanceSDK} for
 * tap typing, with the same meaning: letters arrive through {@link #processKeyBySymbol} and
 * {@link #clearOneSymbol}, the text before the word through {@link #setContextBuffer}, and
 * {@link #buildSelectionList} produces the list that {@link #getSelectionListWord} reads. NuanceSDK
 * forwards those calls here while {@link #isActive} is true. Everything else (keyboard geometry,
 * languages, the personal word list, Chinese, Japanese and Korean input) stays with XT9. For
 * prediction this engine asks nothing of XT9.
 *
 * Typing by swiping goes through the touch calls and {@link #setBatchMode}: see {@link #swipeList}.
 *
 * Not supported: learning new words, and correcting typing errors: only words that begin with the typed letters
 * are offered, and a finished word is never replaced. (Auto-correction with XT9 is unaffected.)
 */
public final class LlamaEngine {
    private static final String TAG = "LlamaEngine";
    /** Words asked of the model per list (it adds up to four for keys that have none). */
    private static final int LIST_LIMIT = 8;
    /** The keyboard passes the last 146 characters; more than this many are not kept either. */
    private static final int MAX_CONTEXT_CHARS = 400;
    private static final int CONTEXT_OVERLAP_CHARS = 24;
    private static final int MAX_WORD_CHARS = 32;
    /** Lists to time before {@link #getAverageListMs} says anything. */
    private static final int MIN_TIMED_LISTS = 10;

    public enum Status { OFF, NO_MODEL, LOADING, READY, FAILED, UNAVAILABLE }

    private static final LlamaEngine sInstance = new LlamaEngine();

    private final Object mLock = new Object();
    private final StringBuilder mTyped = new StringBuilder();
    private final ExecutorService mLoader = Executors.newSingleThreadExecutor(runnable -> {
        Thread thread = new Thread(runnable, "llama-model-loader");
        thread.setPriority(Thread.NORM_PRIORITY - 1);
        return thread;
    });
    private String mContext = "";
    // The context as last given to the model. Kept so that a long text does not lose its first
    // character with every word typed, which would make the model read all of it again each time.
    private String mAnchoredContext = "";
    private ArrayList<WordInfo> mList = new ArrayList<>();
    // The swipe being made or just made: touch points as x0, y0, x1, y1, ... of one finger.
    private float[] mStroke = new float[384];  // x, y, milliseconds since the swipe began
    private long mStrokeStart;
    private int mStrokeLength;
    private long mStrokePointer = -1;
    private volatile boolean mStrokeEnded;  // the keyboard asks for the word of a finished swipe
    private boolean mBatch;  // the keyboard reads the current word as a swipe

    private Context mAppContext;
    private SharedPreferences mPrefs;
    // Held in a field: SharedPreferences keeps its listeners by weak reference only.
    private SharedPreferences.OnSharedPreferenceChangeListener mPrefsListener;
    private volatile boolean mSelected;
    private volatile boolean mLoaded;
    private volatile boolean mLoading;
    private volatile boolean mActive;
    private volatile String mLoadError;
    private String mLoadedFile;  // size and date of the model file that is loaded; loader thread only
    private volatile Runnable mStatusListener;
    private volatile float mAverageListMs;
    private volatile int mTimedLists;

    private LlamaEngine() {
    }

    public static LlamaEngine getInstance() {
        return sInstance;
    }

    // ---- choosing the engine and loading the model ----

    /**
     * Whether this engine currently answers the prediction calls. Changes only between two words
     * (see {@link #clear}), so that one word is never split between the two engines.
     */
    public boolean isActive() {
        return this.mActive;
    }

    public Status getStatus() {
        if (!LlamaNative.isAvailable()) {
            return Status.UNAVAILABLE;
        }
        if (!this.mSelected) {
            return Status.OFF;
        }
        if (this.mLoaded) {
            return Status.READY;
        }
        if (this.mLoading) {
            return Status.LOADING;
        }
        return this.mLoadError != null ? Status.FAILED : Status.NO_MODEL;
    }

    /** Why the model could not be loaded, when the status is FAILED. */
    public String getLoadError() {
        return this.mLoadError;
    }

    /** How long a list of predictions takes on average since the model was loaded, or -1 if not known yet. */
    public int getAverageListMs() {
        return this.mTimedLists >= MIN_TIMED_LISTS ? Math.round(this.mAverageListMs) : -1;
    }

    /** One listener, run on an arbitrary thread when the status changes; for the settings screen. */
    public void setStatusListener(Runnable listener) {
        this.mStatusListener = listener;
    }

    /** Reads the settings on first use. Does nothing until the user has unlocked the device. */
    private boolean ensureStarted() {
        if (this.mPrefs != null) {
            return true;
        }
        synchronized (this) {
            if (this.mPrefs != null) {
                return true;
            }
            Context context = ImeApplication.m4208a();
            if (context == null || !LlamaNative.isAvailable()) {
                return false;
            }
            if (Build.VERSION.SDK_INT >= 24) {
                UserManager userManager = (UserManager) context.getSystemService(Context.USER_SERVICE);
                if (userManager != null && !userManager.isUserUnlocked()) {
                    return false;
                }
            }
            SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(context);
            this.mAppContext = context;
            this.mPrefsListener = (sharedPreferences, key) -> {
                if (LlamaModel.PREF_ENGINE.equals(key)) {
                    onModelChanged();
                }
            };
            prefs.registerOnSharedPreferenceChangeListener(this.mPrefsListener);
            this.mPrefs = prefs;
        }
        onModelChanged();
        return true;
    }

    /** Call after the engine setting or the model file changed: loads or unloads the model. */
    public void onModelChanged() {
        if (!ensureStarted()) {
            return;
        }
        this.mSelected = LlamaModel.isLlamaSelected(this.mPrefs);
        this.mLoading = this.mSelected;
        notifyStatus();
        this.mLoader.execute(() -> {
            boolean selected = LlamaModel.isLlamaSelected(this.mPrefs);
            File model = LlamaModel.file(this.mAppContext);
            String wanted = selected && model.isFile() ? model.length() + ":" + model.lastModified() : null;
            if (wanted != null && this.mLoaded && wanted.equals(this.mLoadedFile)) {
                // Already loaded.
                this.mSelected = selected;
                this.mLoading = false;
                notifyStatus();
                return;
            }
            this.mLoaded = false;
            this.mLoadedFile = null;
            LlamaNative.unload();
            String error = null;
            if (wanted != null) {
                long started = System.currentTimeMillis();
                int threads = Math.max(1, Math.min(4, Runtime.getRuntime().availableProcessors()));
                byte[] path = model.getPath().getBytes(StandardCharsets.UTF_8);
                byte[] problem = LlamaNative.load(path, threads);
                this.mAverageListMs = 0;
                this.mTimedLists = 0;
                if (problem == null) {
                    loadSwipeModel();
                    this.mLoaded = true;
                    this.mLoadedFile = wanted;
                    Log.i(TAG, "Model loaded in " + (System.currentTimeMillis() - started) + " ms");
                } else {
                    error = new String(problem, StandardCharsets.UTF_8);
                    Log.w(TAG, "Model not loaded: " + error);
                }
            }
            this.mSelected = selected;
            this.mLoadError = error;
            this.mLoading = false;
            notifyStatus();
        });
    }

    private boolean mSwipeModelLoaded;

    /**
     * The swipe network shipped in the APK (assets/swipe/swipe-model.bin, OpenSwipe's model, MIT
     * licence: see THIRD_PARTY_NOTICES.md). Without it swipes are matched by their shape alone.
     */
    private void loadSwipeModel() {
        if (this.mSwipeModelLoaded) {
            return;
        }
        try (java.io.InputStream in = this.mAppContext.getAssets().open("swipe/swipe-model.bin")) {
            java.io.ByteArrayOutputStream bytes = new java.io.ByteArrayOutputStream(1 << 21);
            byte[] buffer = new byte[1 << 16];
            for (int n; (n = in.read(buffer)) > 0; ) {
                bytes.write(buffer, 0, n);
            }
            this.mSwipeModelLoaded = LlamaNative.loadSwipeModel(bytes.toByteArray());
        } catch (java.io.IOException e) {
            Log.w(TAG, "Swipe model not read", e);
        }
        Log.i(TAG, "Swipe model " + (this.mSwipeModelLoaded ? "loaded" : "not loaded"));
    }

    private void notifyStatus() {
        Runnable listener = this.mStatusListener;
        if (listener != null) {
            listener.run();
        }
    }

    /** Chinese, Japanese and Korean are composed by XT9 itself and stay with it. */
    private static boolean isLanguageSupported(Locale locale) {
        if (locale == null) {
            return true;
        }
        String language = locale.getLanguage();
        return !("zh".equals(language) || "ja".equals(language) || "ko".equals(language));
    }

    private static Locale currentLocale() {
        try {
            return SubtypeSwitcher.getInstance().getCurrentSubtypeLocale();
        } catch (RuntimeException e) {
            return null;  // the keyboard has not started yet
        }
    }

    // ---- the calls shared with NuanceSDK ----

    /** Forgets the letters typed so far; called when a new word begins. */
    public boolean clear() {
        boolean active = ensureStarted() && this.mSelected && this.mLoaded && isLanguageSupported(currentLocale());
        synchronized (this.mLock) {
            this.mActive = active;
            this.mTyped.setLength(0);
            this.mList = new ArrayList<>();
        }
        return active;
    }

    public boolean processKeyBySymbol(char c) {
        synchronized (this.mLock) {
            if (this.mTyped.length() < MAX_WORD_CHARS * 2) {
                this.mTyped.append(c);
            }
        }
        return true;
    }

    public boolean addExplicitSymb(char c) {
        return processKeyBySymbol(c);
    }

    public boolean clearOneSymbol() {
        synchronized (this.mLock) {
            int length = this.mTyped.length();
            if (length == 0) {
                return false;
            }
            this.mTyped.setLength(length - 1);
        }
        return true;
    }

    /**
     * Not one of XT9's calls: tells the engine the word being composed, in case letters reached the
     * composer by another way than the key calls (a word picked up again for editing, for one).
     */
    public void syncComposingWord(String word) {
        synchronized (this.mLock) {
            if (word != null && !word.contentEquals(this.mTyped)) {
                this.mTyped.setLength(0);
                this.mTyped.append(word, 0, Math.min(word.length(), MAX_WORD_CHARS * 2));
            }
        }
    }

    /** The text before the word being typed. */
    public boolean setContextBuffer(String context) {
        synchronized (this.mLock) {
            this.mContext = context == null ? "" : context;
        }
        return true;
    }

    /**
     * Builds the list of candidate words for the letters typed so far, or of likely next words when
     * there are none. The model runs once for each new text before the word (tens of
     * milliseconds); further letters of the same word only filter that run's answer. The keyboard
     * calls it on its suggestion thread.
     *
     * As with XT9 the first entry is the word as typed. The value returned is the index of the
     * entry to use when the word is finished: always 0, the word as typed, since this engine does
     * not correct.
     */
    public int buildSelectionList() {
        String typed;
        String context;
        float[] stroke = null;
        boolean ended = false;
        synchronized (this.mLock) {
            ended = this.mStrokeEnded;
            typed = this.mTyped.toString();
            context = anchorContext(this.mContext);
            if (this.mBatch && this.mStrokeLength >= 6) {
                stroke = java.util.Arrays.copyOf(this.mStroke, this.mStrokeLength);
            }
        }
        long started = System.currentTimeMillis();
        ArrayList<WordInfo> list = new ArrayList<>();
        if (stroke != null) {
            list = swipeList(context, stroke, ended);
        } else if (typed.codePointCount(0, typed.length()) <= MAX_WORD_CHARS) {
            if (typed.length() > 0) {
                list.add(newWord(typed, typed, 0));
            }
            byte[] answer = LlamaNative.complete(context.getBytes(StandardCharsets.UTF_8), languageName().getBytes(StandardCharsets.UTF_8),
                    typed.getBytes(StandardCharsets.UTF_8), LIST_LIMIT);
            for (String line : answer == null ? new String[0] : new String(answer, StandardCharsets.UTF_8).split("\n")) {
                int tab = line.indexOf('\t');
                String word = matchCase(tab < 0 ? line : line.substring(0, tab), typed);
                if (word.isEmpty() || word.equals(typed) || contains(list, word)) {
                    continue;
                }
                list.add(newWord(word, typed, list.size()));
            }
            if (showsWordsOnKeys()) {
                spreadOverKeys(list, typed.isEmpty() ? 0 : 1, typed.codePointCount(0, typed.length()));
            }
        }
        synchronized (this.mLock) {
            this.mList = list;
        }
        long elapsed = System.currentTimeMillis() - started;
        // For the settings screen.
        this.mAverageListMs = this.mTimedLists == 0 ? elapsed : this.mAverageListMs * 0.95f + elapsed * 0.05f;
        this.mTimedLists++;
        // Timing only, never the text. Enable with: adb shell setprop log.tag.LlamaEngine DEBUG
        if (Log.isLoggable(TAG, Log.DEBUG)) {
            Log.d(TAG, "list of " + list.size() + " for " + (stroke != null ? "a swipe of " + stroke.length / 2 + " points" : typed.length() + " letters")
                    + " after " + context.length() + " characters in " + elapsed + " ms");
        }
        return 0;
    }

    public int getSelectionListSize() {
        synchronized (this.mLock) {
            return this.mList.size();
        }
    }

    public WordInfo getSelectionListWord(int index) {
        synchronized (this.mLock) {
            return index >= 0 && index < this.mList.size() ? this.mList.get(index) : null;
        }
    }

    /** XT9 learns from the word the user settled on. A language model does not; nothing to do. */
    public boolean selectionListSelectWord(int index, boolean learn, String spell) {
        return true;
    }

    /** XT9 keeps part of a Chinese word here; this engine has no such thing. */
    public String getInlineWord() {
        return "";
    }

    // ---- swiping ----

    /**
     * Not one of XT9's calls: where the letter keys of the keyboard on screen are, for reading
     * swipes. The correction is what the keyboard adds to a touch point to get keyboard
     * coordinates (KeyDetector).
     */
    public static void setKeyboard(com.blackberry.inputmethod.keyboard.Keyboard keyboard, float correctionX, float correctionY) {
        if (keyboard == null || !LlamaNative.isAvailable()) {
            return;
        }
        ArrayList<Integer> letters = new ArrayList<>();
        ArrayList<Float> centres = new ArrayList<>();
        ArrayList<Integer> widths = new ArrayList<>();
        for (com.blackberry.inputmethod.keyboard.Key key : keyboard.getSortedKeys()) {
            int code = key.m6232c();  // the character the key types
            if (code <= 0 || !Character.isLetter(code)) {
                continue;
            }
            letters.add(code);
            centres.add(key.mo6216ab() + key.m6204Z() / 2f - correctionX);
            centres.add(key.mo6217ac() + key.m6215aa() / 2f - correctionY);
            widths.add(key.m6204Z());
        }
        int[] codes = new int[letters.size()];
        float[] points = new float[centres.size()];
        for (int i = 0; i < codes.length; i++) {
            codes[i] = letters.get(i);
        }
        for (int i = 0; i < points.length; i++) {
            points[i] = centres.get(i);
        }
        java.util.Collections.sort(widths);
        synchronized (sLayoutLock) {
            sLayoutLetters = codes;
            sLayoutCentres = points;
            sLayoutKeyWidth = widths.isEmpty() ? 0 : widths.get(widths.size() / 2);
            sLayoutChanged = true;
        }
    }

    // The layout waiting to reach the native side; handed over on the suggestion thread, since
    // the native side can be busy with the model for a while and the UI thread must not wait.
    private static final Object sLayoutLock = new Object();
    private static int[] sLayoutLetters;
    private static float[] sLayoutCentres;
    private static float sLayoutKeyWidth;
    private static boolean sLayoutChanged;

    private static void pushLayout() {
        int[] letters;
        float[] centres;
        float width;
        synchronized (sLayoutLock) {
            if (!sLayoutChanged) {
                return;
            }
            sLayoutChanged = false;
            letters = sLayoutLetters;
            centres = sLayoutCentres;
            width = sLayoutKeyWidth;
        }
        LlamaNative.setKeys(letters, centres, width);
    }

    /** A finger touched the keyboard: a tap or the start of a swipe. */
    public boolean touchStart(long pointer, float x, float y, long time) {
        synchronized (this.mLock) {
            this.mStrokePointer = pointer;
            this.mStrokeLength = 0;
            this.mStrokeStart = time;
            addPoint(x, y, time);
        }
        return true;
    }

    public boolean touchMove(long pointer, float x, float y, long time) {
        synchronized (this.mLock) {
            if (pointer == this.mStrokePointer) {
                addPoint(x, y, time);
            }
        }
        return true;
    }

    public boolean touchEnd(long pointer, float x, float y, long time) {
        return touchMove(pointer, x, y, time);
    }

    /**
     * Not one of XT9's calls: whether the next words asked for are those of a finished swipe (the
     * one to enter) or a preview while the finger moves. Set before the keyboard asks.
     */
    public void setSwipeFinished(boolean finished) {
        this.mStrokeEnded = finished;
    }

    public boolean touchCancel(long pointer) {
        synchronized (this.mLock) {
            if (pointer == this.mStrokePointer) {
                this.mStrokeLength = 0;
            }
        }
        return true;
    }

    private void addPoint(float x, float y, long time) {
        if (this.mStrokeLength + 3 > this.mStroke.length) {
            if (this.mStroke.length >= 6144) {
                return;  // a very long swipe: the rest is not needed to tell the word
            }
            this.mStroke = java.util.Arrays.copyOf(this.mStroke, this.mStroke.length * 2);
        }
        this.mStroke[this.mStrokeLength++] = x;
        this.mStroke[this.mStrokeLength++] = y;
        this.mStroke[this.mStrokeLength++] = (float) (time - this.mStrokeStart);
    }

    /** Not one of XT9's calls: whether the keyboard reads the current word as a swipe. */
    public void setBatchMode(boolean batch) {
        synchronized (this.mLock) {
            this.mBatch = batch;
        }
    }

    /**
     * The words the swipe means, best first; the keyboard enters the first. From the same one run
     * of the model as the next-word predictions for this text, so a swipe costs a few milliseconds.
     */
    private ArrayList<WordInfo> swipeList(String context, float[] points, boolean ended) {
        ArrayList<WordInfo> list = new ArrayList<>();
        pushLayout();
        byte[] answer = LlamaNative.swipe(context.getBytes(StandardCharsets.UTF_8), languageName().getBytes(StandardCharsets.UTF_8), points, ended, LIST_LIMIT);
        for (String line : answer == null ? new String[0] : new String(answer, StandardCharsets.UTF_8).split("\n")) {
            int tab = line.indexOf('\t');
            String word = tab < 0 ? line : line.substring(0, tab);
            if (!word.isEmpty() && !contains(list, word)) {
                list.add(newWord(word, "", list.size()));
            }
        }
        return list;
    }

    private static String languageName() {
        Locale locale = currentLocale();
        String language = locale == null ? "" : locale.getDisplayLanguage(Locale.ENGLISH);
        return language.isEmpty() ? "English" : language;
    }

    // ---- helpers ----

    private static WordInfo newWord(String word, String typed, int index) {
        WordInfo info = new WordInfo();
        info.word = word;
        info.spell = typed;
        info.selectionListIndex = index;
        return info;
    }

    /** Whether predictions are shown on the keys of the keyboard rather than in a row above it. */
    private static boolean showsWordsOnKeys() {
        try {
            SettingsValues current = Settings.getInstance().getCurrent();
            return current != null && current.f4046I && current.f4045H;
        } catch (RuntimeException e) {
            return false;
        }
    }

    /**
     * The keyboard shows a word on the key of its next letter, one word per key and at most five,
     * in the order of the list (FlickSuggestionView). Words are listed by likelihood, and the
     * likeliest often go on with the same letter ("minutes", "mint", "mineral"), which would leave
     * most of the list unseen. So from {@code start} on the likeliest word for each key comes
     * first, then the others; both groups keep their order.
     */
    private static void spreadOverKeys(ArrayList<WordInfo> list, int start, int typedLength) {
        ArrayList<WordInfo> shown = new ArrayList<>();
        ArrayList<WordInfo> hidden = new ArrayList<>();
        ArrayList<Integer> keys = new ArrayList<>();
        for (int i = start; i < list.size(); i++) {
            WordInfo info = list.get(i);
            int length = info.word.codePointCount(0, info.word.length());
            // A word no longer than the typed letters ("dont" offers "don't") is shown on another key.
            int key = length > typedLength ? foldLetter(info.word.codePointAt(info.word.offsetByCodePoints(0, typedLength))) : -1 - i;
            if (keys.contains(key)) {
                hidden.add(info);
            } else {
                keys.add(key);
                shown.add(info);
            }
        }
        shown.addAll(hidden);
        for (int i = 0; i < shown.size(); i++) {
            WordInfo info = shown.get(i);
            info.selectionListIndex = start + i;
            list.set(start + i, info);
        }
    }

    /** The key a letter is on: lower case, accents removed. */
    private static int foldLetter(int c) {
        String base = Normalizer.normalize(new String(Character.toChars(Character.toLowerCase(c))), Normalizer.Form.NFD);
        return base.codePointAt(0);
    }

    private static boolean contains(ArrayList<WordInfo> list, String word) {
        for (WordInfo info : list) {
            if (info.word.equals(word)) {
                return true;
            }
        }
        return false;
    }

    /** Gives a candidate the capitals the user typed: "Sto" offers "Store", "STO" offers "STORE". */
    private static String matchCase(String word, String typed) {
        if (typed.isEmpty() || word.isEmpty() || !Character.isUpperCase(typed.codePointAt(0))) {
            return word;
        }
        boolean allCaps = typed.codePointCount(0, typed.length()) > 1;
        for (int i = 0; allCaps && i < typed.length(); ) {
            int c = typed.codePointAt(i);
            allCaps = !Character.isLowerCase(c);
            i += Character.charCount(c);
        }
        if (allCaps) {
            return word.toUpperCase(Locale.ROOT);
        }
        int head = word.codePointAt(0);
        return new StringBuilder().appendCodePoint(Character.toUpperCase(head)).append(word, Character.charCount(head), word.length()).toString();
    }

    /**
     * Turns the window of text the keyboard passes (the last 146 characters) into the context for
     * the model. While the text only grows, the previous context is extended instead of sliding
     * along with the window, up to {@link #MAX_CONTEXT_CHARS}.
     */
    private String anchorContext(String window) {
        String anchored = this.mAnchoredContext;
        if (window.length() >= CONTEXT_OVERLAP_CHARS && !anchored.isEmpty()) {
            int at = anchored.lastIndexOf(window.substring(0, CONTEXT_OVERLAP_CHARS));
            if (at >= 0 && window.startsWith(anchored.substring(at)) && at + window.length() <= MAX_CONTEXT_CHARS) {
                this.mAnchoredContext = anchored.substring(0, at) + window;
                return this.mAnchoredContext;
            }
        }
        String fresh = window;
        if (window.length() >= 146) {
            // The window probably starts in the middle of a word.
            int space = window.indexOf(' ');
            if (space >= 0 && space < 40) {
                fresh = window.substring(space + 1);
            }
        }
        this.mAnchoredContext = fresh;
        return fresh;
    }
}
