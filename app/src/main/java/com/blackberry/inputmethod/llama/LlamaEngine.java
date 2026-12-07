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
 * prediction and correction this engine asks nothing of XT9.
 *
 * Not supported: typing by swiping (a language model predicts from words, not from a path over the
 * keys; the touch calls are ignored and the setting is switched off while this engine is chosen)
 * and learning new words.
 */
public final class LlamaEngine {
    private static final String TAG = "LlamaEngine";
    /** Words asked of the model per list. */
    private static final int LIST_LIMIT = 8;
    /** Longest time a search for words may take, in milliseconds. */
    private static final int SEARCH_BUDGET_MS = 240;
    /** The keyboard passes the last 146 characters; more than this many are not kept either. */
    private static final int MAX_CONTEXT_CHARS = 400;
    private static final int CONTEXT_OVERLAP_CHARS = 24;
    private static final int MAX_WORD_CHARS = 32;
    /**
     * Setting "Correction strength": how readily a typed word is replaced. Three levels: 0
     * (cautious), 4 (balanced) and 8 (eager). See {@link #correctionMargin}.
     */
    public static final String PREF_CORRECTION_LEVEL = "pref_llama_correction_level";
    public static final int DEFAULT_CORRECTION_LEVEL = 4;
    public static final int MAX_CORRECTION_LEVEL = 8;
    public static final int CORRECTION_LEVEL_STEP = 4;
    /**
     * Setting "Run the model on": "cpu" (the default), "gpu" (the graphics processor, through
     * llama.cpp's Vulkan back end) or "npu" (the neural processor of a Snapdragon chip, through
     * its Hexagon back end). The CPU is the default because the other two are untested on most
     * phones and, for a model this small, not necessarily faster.
     */
    public static final String PREF_PROCESSOR = "pref_llama_processor";
    public static final String PROCESSOR_CPU = "cpu";
    public static final String PROCESSOR_GPU = "gpu";
    public static final String PROCESSOR_NPU = "npu";
    /**
     * Guards against a driver that takes the keyboard down with it: "busy" while the model is
     * loaded onto the graphics or neural processor and tried there, "failed" once that did not
     * end well. With "failed" the CPU is used until the user chooses a processor again.
     */
    static final String PREF_PROCESSOR_STATE = "pref_llama_processor_state";
    private static final String STATE_BUSY = "busy";
    private static final String STATE_FAILED = "failed";
    /**
     * The model file and processor (as in mLoadedFile) for which the processor was last found to
     * give the same words as the CPU. While it matches, the comparison is not repeated.
     */
    static final String PREF_PROCESSOR_VERIFIED = "pref_llama_processor_verified";
    /** Whole phrases offered in the panel beside the keyboard, their length and the time to find them. */
    private static final int PHRASE_COUNT = 4;
    private static final int PHRASE_WORDS = 5;
    private static final int PHRASE_BUDGET_MS = 1500;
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
    private final ExecutorService mPhraseMaker = Executors.newSingleThreadExecutor(runnable -> {
        Thread thread = new Thread(runnable, "llama-phrases");
        thread.setPriority(Thread.NORM_PRIORITY - 1);
        return thread;
    });
    private volatile int mPhraseRequest;
    private volatile PhraseListener mPhraseListener;
    private volatile String mDevice = "";
    private volatile boolean mBusyHere;  // this process wrote STATE_BUSY and is still at it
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

    /** The graphics or neural processor the model runs on, as its driver names it; empty for the CPU. */
    public String getDevice() {
        return this.mDevice;
    }

    /** Whether the chosen processor was given up after it failed or the keyboard stopped while using it. */
    public boolean hasProcessorFailed() {
        SharedPreferences prefs = this.mPrefs;
        return prefs != null && STATE_FAILED.equals(prefs.getString(PREF_PROCESSOR_STATE, ""));
    }

    /** The processor chosen in the settings, if this device and this build of the app can try it; the CPU otherwise. */
    public static int chosenProcessor(Context context, SharedPreferences prefs) {
        String value = prefs.getString(PREF_PROCESSOR, PROCESSOR_CPU);
        int processor = PROCESSOR_GPU.equals(value) ? LlamaNative.GPU : PROCESSOR_NPU.equals(value) ? LlamaNative.NPU : LlamaNative.CPU;
        return LlamaNative.isSupported(context, processor) ? processor : LlamaNative.CPU;
    }

    /** For the settings screen: whether this kind of processor can be offered. */
    public static boolean isProcessorSupported(Context context, String value) {
        return LlamaNative.isSupported(context, PROCESSOR_GPU.equals(value) ? LlamaNative.GPU : PROCESSOR_NPU.equals(value) ? LlamaNative.NPU : LlamaNative.CPU);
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
                if (PREF_PROCESSOR.equals(key)) {
                    // Chosen (again): whatever went wrong before, try afresh.
                    sharedPreferences.edit().remove(PREF_PROCESSOR_STATE).apply();
                    this.mBusyHere = false;
                }
                if (LlamaModel.PREF_ENGINE.equals(key) || PREF_PROCESSOR.equals(key)) {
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
            int processor = chosenProcessor(this.mAppContext, this.mPrefs);
            String wanted = selected && model.isFile() ? model.length() + ":" + model.lastModified() + ":" + processor : null;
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
                boolean attempt = processor != LlamaNative.CPU && beginAttempt();
                // A graphics driver can run the model without complaint and still compute it
                // wrongly (seen on a Pixel 10: words of another language). So the first time, the
                // CPU answers some questions and the processor must give the same answers.
                boolean verified = wanted.equals(this.mPrefs.getString(PREF_PROCESSOR_VERIFIED, ""));
                String[] expected = null;
                if (attempt && !verified && LlamaNative.load(path, threads, LlamaNative.CPU) == null) {
                    expected = tryOut();
                }
                byte[] problem = LlamaNative.load(path, threads, attempt ? processor : LlamaNative.CPU);
                if (problem == null && LlamaNative.processor() != LlamaNative.CPU) {
                    String[] answers = tryOut();
                    if (answers != null && !verified && expected != null && sameAnswers(expected, answers)) {
                        this.mPrefs.edit().putString(PREF_PROCESSOR_VERIFIED, wanted).apply();
                        verified = true;
                    }
                    if (answers == null || !verified) {
                        Log.w(TAG, answers == null ? "The chosen processor failed; the CPU is used" : "The chosen processor gives other words than the CPU; the CPU is used");
                        this.mPrefs.edit().putString(PREF_PROCESSOR_STATE, STATE_FAILED).commit();
                        this.mBusyHere = false;
                        attempt = false;
                        problem = LlamaNative.load(path, threads, LlamaNative.CPU);
                    }
                }
                if (attempt) {
                    endAttempt();
                }
                this.mAverageListMs = 0;
                this.mTimedLists = 0;
                if (problem == null) {
                    this.mDevice = LlamaNative.device();
                    this.mLoaded = true;
                    this.mLoadedFile = wanted;
                    Log.i(TAG, "Model loaded in " + (System.currentTimeMillis() - started) + " ms, runs on " + (this.mDevice.isEmpty() ? "the CPU" : this.mDevice));
                } else {
                    error = new String(problem, StandardCharsets.UTF_8);
                    Log.w(TAG, "Model not loaded: " + error);
                }
            }
            if (!this.mLoaded) {
                this.mDevice = "";
            }
            this.mSelected = selected;
            this.mLoadError = error;
            this.mLoading = false;
            notifyStatus();
        });
    }

    /**
     * Marks that a graphics or neural processor is about to be used. False if it must not be: the
     * mark of an earlier attempt is still there, so that attempt ended with the keyboard's process.
     */
    private boolean beginAttempt() {
        String state = this.mPrefs.getString(PREF_PROCESSOR_STATE, "");
        if (STATE_FAILED.equals(state)) {
            return false;
        }
        if (STATE_BUSY.equals(state) && !this.mBusyHere) {
            Log.w(TAG, "The keyboard stopped while trying the chosen processor; the CPU is used from now on");
            this.mPrefs.edit().putString(PREF_PROCESSOR_STATE, STATE_FAILED).commit();
            return false;
        }
        // Written to storage before going on: it has to be there if the process dies.
        this.mPrefs.edit().putString(PREF_PROCESSOR_STATE, STATE_BUSY).commit();
        this.mBusyHere = true;
        return true;
    }

    private void endAttempt() {
        this.mPrefs.edit().remove(PREF_PROCESSOR_STATE).commit();
        this.mBusyHere = false;
    }

    /** Text and typed letters of the questions put to a freshly loaded model; each has one clearly best answer. */
    private static final String[][] TRY_OUT = {
        {"The capital of France is ", ""}, {"Thank you very ", ""}, {"I am going to the store to buy some ", "mi"}, {"Yesterday I saw the cat and I ", "dont"},
    };

    /**
     * Runs the freshly loaded model each way the keyboard does. Returns the likeliest word for
     * each question, or null if the model does not answer.
     */
    private static String[] tryOut() {
        byte[] language = "English".getBytes(StandardCharsets.UTF_8);
        String[] answers = new String[TRY_OUT.length];
        for (int i = 0; i < TRY_OUT.length; i++) {
            byte[] answer = LlamaNative.complete(TRY_OUT[i][0].getBytes(StandardCharsets.UTF_8), language, TRY_OUT[i][1].getBytes(StandardCharsets.UTF_8), 1, LIST_LIMIT, SEARCH_BUDGET_MS * 4);
            if (answer == null) {
                return null;
            }
            String text = new String(answer, StandardCharsets.UTF_8);
            int tab = text.indexOf('\t');
            answers[i] = tab < 0 ? "" : text.substring(0, tab);
        }
        return answers;
    }

    /** Two processors differ a little in their arithmetic, so one answer of the four may differ. None may be empty. */
    private static boolean sameAnswers(String[] expected, String[] answers) {
        int same = 0;
        for (int i = 0; i < expected.length; i++) {
            if (answers[i].isEmpty()) {
                return false;
            }
            if (expected[i].equals(answers[i])) {
                same++;
            }
        }
        return same >= expected.length - 1;
    }

    /** The graphics or neural processor stopped answering in the middle of typing: back to the CPU. */
    private void onProcessorFailed() {
        Log.w(TAG, "The chosen processor failed; loading the model on the CPU");
        this.mPrefs.edit().putString(PREF_PROCESSOR_STATE, STATE_FAILED).apply();
        this.mLoaded = false;
        this.mLoadedFile = null;
        onModelChanged();
    }

    /**
     * The processor that had failed was chosen again in the settings. (Choosing another one is
     * seen by the listener on the settings; choosing the same one changes no setting.)
     */
    public void retryProcessor() {
        if (!ensureStarted() || !hasProcessorFailed()) {
            return;
        }
        this.mPrefs.edit().remove(PREF_PROCESSOR_STATE).apply();
        this.mBusyHere = false;
        this.mLoaded = false;
        this.mLoadedFile = null;
        onModelChanged();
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
        // A search for the shorter word may be running; its answer is no longer wanted.
        LlamaNative.cancel();
        dropPhrases();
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
        LlamaNative.cancel();
        dropPhrases();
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
        boolean changed;
        synchronized (this.mLock) {
            String before = this.mContext;
            this.mContext = context == null ? "" : context;
            changed = !this.mContext.equals(before);
        }
        if (changed) {
            dropPhrases();
        }
        return true;
    }

    /**
     * Builds the list of candidate words for the letters typed so far, or of likely next words when
     * there are none. Slow (the model runs): the keyboard calls it on its suggestion thread.
     *
     * As with XT9 the first entry is the word as typed, and the value returned is the index of
     * the entry to use when the word is finished: 0 to leave the word as typed, 1 to correct it.
     */
    public int buildSelectionList() {
        String typed;
        String context;
        synchronized (this.mLock) {
            typed = this.mTyped.toString();
            context = anchorContext(this.mContext);
        }
        long started = System.currentTimeMillis();
        ArrayList<WordInfo> list = new ArrayList<>();
        int defaultIndex = 0;
        if (typed.length() > 0) {
            list.add(newWord(typed, typed, 0, false));
        }
        if (typed.codePointCount(0, typed.length()) <= MAX_WORD_CHARS) {
            Locale locale = currentLocale();
            String language = locale == null ? "" : locale.getDisplayLanguage(Locale.ENGLISH);
            if (language.isEmpty()) {
                language = "English";
            }
            byte[] answer = LlamaNative.complete(context.getBytes(StandardCharsets.UTF_8), language.getBytes(StandardCharsets.UTF_8),
                    typed.getBytes(StandardCharsets.UTF_8), 1, LIST_LIMIT, SEARCH_BUDGET_MS);
            if (answer == null && this.mLoaded && !this.mDevice.isEmpty()) {
                onProcessorFailed();
            }
            String[] lines = answer == null ? new String[0] : new String(answer, StandardCharsets.UTF_8).split("\n");
            int typedLetters = countLetters(typed);
            SharedPreferences prefs = this.mPrefs;
            float margin = correctionMargin(prefs == null ? DEFAULT_CORRECTION_LEVEL : getCorrectionLevel(prefs));
            // How likely the model finds the typed letters as a word of their own, if at all.
            float typedScore = Float.NaN;
            for (String line : lines) {
                String[] fields = line.split("\t");
                if (fields.length >= 3 && "0".equals(fields[2]) && fields[0].indexOf(' ') < 0 && countLetters(fields[0]) == typedLetters && Float.isNaN(typedScore)) {
                    typedScore = parseScore(fields[1]);
                }
            }
            boolean firstLine = true;
            boolean firstOther = true;
            for (String line : lines) {
                String[] fields = line.split("\t");
                if (fields.length < 3 || fields[0].isEmpty()) {
                    continue;
                }
                String word = matchCase(fields[0], typed);
                boolean corrected = !"0".equals(fields[2]);
                float score = parseScore(fields[1]);
                // A correction is judged when it is the best word other than the typed one (the
                // typed word may be the more likely of the two, see correctionMargin); another
                // way of writing the same letters only when it is the most likely word of all.
                // Two words ("of the") are a prediction only: never what the typed word is replaced by.
                boolean phrase = word.indexOf(' ') >= 0;
                boolean best = !phrase && (corrected ? firstOther : firstLine);
                if (!phrase) {
                    firstLine = false;
                }
                if (word.equals(typed) || contains(list, word)) {
                    continue;
                }
                if (!phrase) {
                    firstOther = false;
                }
                // The best candidate replaces the typed word when the word is finished, but only
                // where that is a repair and not a guess: the same letters written properly
                // ("dont", "paris", "cafe") or one typing error in a word of similar length.
                boolean repair = best && typedLetters > 0 && (corrected
                        ? typedLetters >= 3 && Math.abs(countLetters(word) - typedLetters) <= 1
                                && (Float.isNaN(typedScore) || score - typedScore > margin)
                        : countLetters(word) == typedLetters);
                if (repair) {
                    // As with XT9 the word to correct to comes right after the typed word,
                    // whatever was listed before it (a two-word prediction, for one).
                    defaultIndex = 1;
                    list.add(1, newWord(word, typed, 1, corrected));
                } else {
                    list.add(newWord(word, typed, list.size(), corrected));
                }
            }
            if (defaultIndex > 0) {
                list.get(defaultIndex).shouldAutoAccept = true;
            }
            for (int i = 0; i < list.size(); i++) {
                list.get(i).selectionListIndex = i;
            }
            if (showsWordsOnKeys()) {
                spreadOverKeys(list, (typed.isEmpty() ? 0 : 1) + (defaultIndex > 0 ? 1 : 0), typed.codePointCount(0, typed.length()));
            }
        }
        synchronized (this.mLock) {
            this.mList = list;
        }
        long elapsed = System.currentTimeMillis() - started;
        // For the settings screen, where it lets the CPU and the graphics processor be compared.
        this.mAverageListMs = this.mTimedLists == 0 ? elapsed : this.mAverageListMs * 0.95f + elapsed * 0.05f;
        this.mTimedLists++;
        // Timing only, never the text. Enable with: adb shell setprop log.tag.LlamaEngine DEBUG
        if (Log.isLoggable(TAG, Log.DEBUG)) {
            Log.d(TAG, "list of " + list.size() + " for " + typed.length() + " letters after " + context.length() + " characters in "
                    + elapsed + " ms, default " + defaultIndex);
        }
        return defaultIndex;
    }

    /**
     * The text has changed since phrases were asked for: they no longer continue it. Whoever shows
     * them is told that there are none.
     */
    private void dropPhrases() {
        PhraseListener listener = this.mPhraseListener;
        if (listener != null) {
            this.mPhraseListener = null;
            this.mPhraseRequest++;
            listener.onPhrases(new ArrayList<>());
        }
    }

    /** Receives the phrases asked for with {@link #suggestPhrases}, on an arbitrary thread. */
    public interface PhraseListener {
        /**
         * Each entry: the phrase as shown, and what to write when it is chosen. Called a second
         * time, with an empty list, if the text changes while the phrases may still be on show.
         */
        void onPhrases(java.util.List<String[]> phrases);
    }

    /**
     * Not one of XT9's calls: asks for whole phrases that could come next, for the panel beside
     * the keyboard. They continue the text before the cursor, the word being typed included.
     * Returns false, and does nothing, while this engine is not the one in use or there is no text yet.
     */
    public boolean suggestPhrases(final PhraseListener listener) {
        if (!this.mActive || !this.mLoaded) {
            return false;
        }
        final String typed;
        final String context;
        synchronized (this.mLock) {
            typed = this.mTyped.toString();
            context = anchorContext(this.mContext);
        }
        if (typed.isEmpty() && context.trim().isEmpty()) {
            // Nothing to go on: what the model would write is no better than the user's own phrases.
            return false;
        }
        final int request = ++this.mPhraseRequest;
        this.mPhraseListener = listener;
        this.mPhraseMaker.execute(() -> {
            java.util.ArrayList<String[]> phrases = new java.util.ArrayList<>();
            if (request == this.mPhraseRequest && this.mLoaded && typed.codePointCount(0, typed.length()) <= MAX_WORD_CHARS) {
                Locale locale = currentLocale();
                String language = locale == null ? "" : locale.getDisplayLanguage(Locale.ENGLISH);
                byte[] answer = LlamaNative.phrases(context.getBytes(StandardCharsets.UTF_8), (language.isEmpty() ? "English" : language).getBytes(StandardCharsets.UTF_8),
                        typed.getBytes(StandardCharsets.UTF_8), PHRASE_COUNT, PHRASE_WORDS, PHRASE_BUDGET_MS);
                if (answer == null && !this.mDevice.isEmpty()) {
                    onProcessorFailed();
                }
                String before = context.trim();
                char last = before.isEmpty() ? '.' : before.charAt(before.length() - 1);
                boolean sentenceStart = typed.isEmpty() && (last == '.' || last == '!' || last == '?');
                for (String phrase : answer == null ? new String[0] : new String(answer, StandardCharsets.UTF_8).split("\n")) {
                    // The letters typed so far stay as they are; the phrase must go on from them.
                    if (phrase.length() <= typed.length() || !phrase.regionMatches(true, 0, typed, 0, typed.length())) {
                        continue;
                    }
                    String rest = phrase.substring(typed.length());
                    if (sentenceStart) {
                        rest = rest.substring(0, 1).toUpperCase(locale == null ? Locale.ROOT : locale) + rest.substring(1);
                    }
                    phrases.add(new String[] {typed + rest, rest + " "});
                }
            }
            if (request == this.mPhraseRequest) {
                listener.onPhrases(phrases);
            }
        });
        return true;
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

    // ---- helpers ----

    private static WordInfo newWord(String word, String typed, int index, boolean corrected) {
        WordInfo info = new WordInfo();
        info.word = word;
        info.spell = typed;
        info.selectionListIndex = index;
        info.isSpellCorrected = corrected;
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
            // A word no longer than the typed letters (a correction) is shown on another key.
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

    public static int getCorrectionLevel(SharedPreferences prefs) {
        try {
            int level = Math.max(0, Math.min(MAX_CORRECTION_LEVEL, prefs.getInt(PREF_CORRECTION_LEVEL, DEFAULT_CORRECTION_LEVEL)));
            return level - level % CORRECTION_LEVEL_STEP;
        } catch (ClassCastException e) {
            return DEFAULT_CORRECTION_LEVEL;
        }
    }

    /**
     * A correction replaces the typed word only if the model finds it this much more likely, typing
     * error included (natural log; 3 is a factor of 20), than the letters as they were typed:
     * 6 at level 0, 3 at level 4, and at level 8 it only has to be the more likely of the two.
     *
     * The user chooses because the model cannot tell a rare real word from a common misspelling:
     * measured with the default model, "stork" and the name "Anja" lose to "stock" and "Anna" by
     * 1.9 and 2.6, while "becuase", "goign" and "adress" lose to their corrections by less than 2.
     * The default, 3 at level 4, leaves those words alone and those misspellings uncorrected (they
     * are still offered as suggestions).
     */
    static float correctionMargin(int level) {
        return 6.0f - 0.75f * level;
    }

    private static float parseScore(String text) {
        try {
            return Float.parseFloat(text);
        } catch (NumberFormatException e) {
            return Float.NaN;
        }
    }

    private static boolean contains(ArrayList<WordInfo> list, String word) {
        for (WordInfo info : list) {
            if (info.word.equals(word)) {
                return true;
            }
        }
        return false;
    }

    private static int countLetters(String word) {
        int count = 0;
        for (int i = 0; i < word.length(); ) {
            int c = word.codePointAt(i);
            if (Character.isLetter(c)) {
                count++;
            }
            i += Character.charCount(c);
        }
        return count;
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
