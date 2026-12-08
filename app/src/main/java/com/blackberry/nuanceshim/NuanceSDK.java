package com.blackberry.nuanceshim;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Build;
import android.os.FileObserver;
import android.text.TextUtils;
import android.util.Log;
import com.blackberry.inputmethod.llama.LlamaEngine;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes.dex */
public class NuanceSDK {
    public static final String CANGJIE_VARIANT = "cangjie";
    private static final char CATEGORY_CONTACTS = 65281;
    private static final char CATEGORY_WORK = 65282;
    public static final String CHINESE_LOCALE = "zh";
    private static final char CODE_NULL = 0;
    private static final boolean DEBUG = true;
    public static final String DEVICE_ATHENA = "bbf100";
    public static final String DEVICE_MERCURY = "bbb100";
    public static final String DEVICE_VENICE = "venice";
    public static final String DYNAMIC_MODEL_ABSTRACT_DIR = "nuance";
    public static final String DYNAMIC_MODEL_ABSTRACT_DIR_TEMP = "temp";
    public static final String DYNAMIC_MODEL_FILE_NAME_WORK = "alphadlm_work.bin";
    public static final String DYNAMIC_MODEL_FILE_NAME_ZH_WORK = "zhdlm_work.bin";
    public static final char ET9CPSYLLABLEDELIMITER = '\'';
    public static final int MAX_CONTEXT_LENGTH = 1024;
    public static final int NO_SHIFT = 0;
    public static final String QUICK_CANGJIE_VARIANT = "quick_cangjie";
    public static final int SHIFT = 1;
    public static final int SHIFT_LOCK = 2;
    private static final String TAG = "NuanceSDK";
    private InterfaceC1132a mAutoCommitHandler;
    private InterfaceC1133b mCallbackHandler;
    private Context mContext;
    private boolean mIsCurrLocaleChinese;
    private boolean mIsLanguageInit;
    private boolean mIsManaged;
    private long mNativeHandle;
    // Not in the original app: the second prediction engine. While it is active, the calls that
    // feed letters and context to XT9 and read its candidate list go to it instead (outside
    // sMutex: the model takes a while and must not block the calls made while typing).
    private final LlamaEngine mLlama = LlamaEngine.getInstance();
    private FileObserver mNuanceFileObserver;
    public static final String DYNAMIC_MODEL_FILE_NAME = "alphadlm.bin";
    public static final String DYNAMIC_MODEL_FILE_NAME_ZH = "zhdlm.bin";
    public static final String[] DYNAMIC_MODEL_FILE_ARRAY = {DYNAMIC_MODEL_FILE_NAME, DYNAMIC_MODEL_FILE_NAME_ZH};
    private static final Map<String, int[]> sPkbDimensionsMap = Collections.unmodifiableMap(new HashMap<String, int[]>() { // from class: com.blackberry.nuanceshim.NuanceSDK.1
        {
            put(NuanceSDK.DEVICE_MERCURY, new int[]{1080, 324});
            put(NuanceSDK.DEVICE_ATHENA, new int[]{1080, 525});
            put(NuanceSDK.DEVICE_VENICE, new int[]{1420, 609});
        }
    });
    private static final Object sMutex = new Object();
    private Locale mPrevPrimaryLocale = null;
    private boolean mIsExplicitLearning = false;
    public boolean mIsPkb = true;

    /* JADX INFO: renamed from: com.blackberry.nuanceshim.NuanceSDK$a */
    public interface InterfaceC1132a {
        /* JADX INFO: renamed from: d */
        void mo4494d(String str);
    }

    /* JADX INFO: renamed from: com.blackberry.nuanceshim.NuanceSDK$b */
    public interface InterfaceC1133b {
        /* JADX INFO: renamed from: b */
        void mo6068b(boolean z);
    }

    private native int addCategoryWords(long j, char c, String[] strArr);

    private native boolean addExplicitSymb(long j, char c);

    private native boolean addPartialWord(long j, String str, String str2);

    private native boolean addWord(long j, String str);

    private native boolean attachDLMFile(long j, String str);

    private native String buildHangul(long j);

    private native int buildSelectionList(long j);

    private native boolean clear(long j);

    private native boolean clearOneSymbol(long j);

    private native String compatibilityJamoToJamo(String str);

    private native String convertBpmfSymbolToLower(long j, char c);

    private native boolean cursorMoved(long j, boolean z);

    private native String decodeHangul(long j, String str, boolean z);

    private native boolean deleteDLMWord(long j, String str);

    private native void deregisterLdb(long j, String[] strArr);

    private native boolean detachDLMFile(long j);

    private native void dispose(long j);

    private native String getDLMWord(long j, int i);

    private native int getDLMWordCount(long j, boolean z);

    private native char getDefaultWordSeparator(long j);

    private native int[] getDimensions(long j);

    private native String getInlineWord(long j);

    private native KeyInfo[] getKeys(long j);

    private native String[] getLanguage(long j);

    private native int getSelectionListSize(long j);

    private native WordInfo getSelectionListWord(long j, int i);

    private native long init(AssetManager assetManager, String str, String str2);

    private native boolean invalidateKeyboard(long j, String str);

    private native boolean isBpmfUpperCaseSymbol(long j, char c);

    private native boolean isChineseBPMFMode(long j);

    private native boolean isChineseCangjieMode(long j);

    private native boolean isChineseStrokeMode(long j);

    private native boolean isSpellingCorrect(long j, String str);

    private native boolean loadKeyboardLayout(long j, boolean z, String str);

    private static native void nativeInit();

    private native boolean processKey(long j, byte b);

    private native boolean processKeyBySymbol(long j, char c);

    private native boolean registerLdb(long j, String str);

    private native boolean scanBuffer(long j, String str);

    private native boolean selectionListSelectWord(long j, int i, boolean z, String str);

    private native boolean setCategoryState(long j, char c, boolean z);

    private native boolean setContextBuffer(long j, String str);

    private native boolean setEmojiPredictionEnabled(long j, boolean z);

    private native boolean setExplicitLearning(long j, boolean z);

    private native boolean setInputMethod(long j, String str);

    private native boolean setKeyboardSize(long j, short s, short s2);

    private native boolean setLanguage(long j, String[] strArr);

    private native boolean setShiftState(long j, int i);

    private native boolean setSymbols(long j, String str);

    private native boolean touchCancel(long j, long j2);

    private native boolean touchEnd(long j, long j2, float f, float f2, long j3);

    private native boolean touchMove(long j, long j2, float f, float f2, long j3);

    private native boolean touchStart(long j, long j2, float f, float f2, long j3);

    private native boolean wordChanged(long j, String str, int i, String str2, String str3);

    static {
        System.loadLibrary("native-lib");
        nativeInit();
    }

    public NuanceSDK(Context context) {
        synchronized (sMutex) {
            this.mContext = context;
            this.mNativeHandle = init(context.getAssets(), context.getFilesDir().getAbsolutePath(), context.getNoBackupFilesDir().getAbsolutePath());
            setIsPkb(true);
            observeNuanceFiles(context);
            if (this.mNativeHandle == 0) {
                throw new IllegalStateException("Failed to initialize text prediction");
            }
            Log.i(TAG, "NuanceSDK(): " + this);
        }
    }

    public void dispose() {
        synchronized (sMutex) {
            if (this.mNuanceFileObserver != null) {
                this.mNuanceFileObserver.stopWatching();
            }
            setIsPkb(false);
            dispose(this.mNativeHandle);
            this.mCallbackHandler = null;
            this.mAutoCommitHandler = null;
            this.mNativeHandle = 0L;
            Log.i(TAG, "dispose(): " + this);
        }
    }

    public void setCallbackHandler(InterfaceC1133b interfaceC1133b) {
        synchronized (sMutex) {
            this.mCallbackHandler = interfaceC1133b;
        }
    }

    public void setAutoCommitCallbackHandler(InterfaceC1132a interfaceC1132a) {
        synchronized (sMutex) {
            this.mAutoCommitHandler = interfaceC1132a;
        }
    }

    public void updateAutoCommittedString(String str) {
        InterfaceC1132a interfaceC1132a;
        synchronized (sMutex) {
            interfaceC1132a = this.mAutoCommitHandler;
        }
        if (interfaceC1132a == null) {
            Log.w(TAG, "Callback handler is null.");
        } else {
            interfaceC1132a.mo4494d(str);
        }
    }

    private void observeNuanceFiles(Context context) {
        final String absolutePath = context.getFilesDir().getAbsolutePath();
        this.mNuanceFileObserver = new FileObserver(context.getFilesDir().getAbsolutePath()) { // from class: com.blackberry.nuanceshim.NuanceSDK.2
            @Override // android.os.FileObserver
            public void onEvent(int i, String str) {
                if (i == 2) {
                    NuanceSDK.this.invalidateKeyboard(absolutePath + "/" + str);
                }
            }
        };
        this.mNuanceFileObserver.startWatching();
    }

    public boolean isManaged() {
        boolean z;
        synchronized (sMutex) {
            z = this.mIsManaged;
        }
        return z;
    }

    public void setIsManaged(boolean z) {
        synchronized (sMutex) {
            this.mIsManaged = z;
        }
    }

    public void setIsExplicitLearning(boolean z) {
        synchronized (sMutex) {
            this.mIsExplicitLearning = z;
            setExplicitLearning(this.mNativeHandle, z);
        }
    }

    public void setIsPkb(boolean z) {
        synchronized (sMutex) {
            this.mIsPkb = z;
        }
    }

    public boolean isCurrLocaleChinese() {
        boolean z;
        synchronized (sMutex) {
            z = this.mIsCurrLocaleChinese;
        }
        return z;
    }

    public int buildSelectionList() {
        if (this.mLlama.isActive()) {
            return this.mLlama.buildSelectionList();
        }
        int iBuildSelectionList;
        synchronized (sMutex) {
            iBuildSelectionList = buildSelectionList(this.mNativeHandle);
        }
        return iBuildSelectionList;
    }

    public String buildHangul() {
        String strBuildHangul;
        synchronized (sMutex) {
            strBuildHangul = buildHangul(this.mNativeHandle);
            if (strBuildHangul == null) {
                strBuildHangul = "";
            }
        }
        return strBuildHangul;
    }

    public String decodeHangul(String str, boolean z) {
        String strDecodeHangul;
        synchronized (sMutex) {
            strDecodeHangul = decodeHangul(this.mNativeHandle, str, z);
        }
        return strDecodeHangul;
    }

    public String compatibilityJamoToJamoTransform(String str) {
        String strCompatibilityJamoToJamo;
        synchronized (sMutex) {
            strCompatibilityJamoToJamo = compatibilityJamoToJamo(str);
        }
        return strCompatibilityJamoToJamo;
    }

    public char compatibilityJamoToJamoTransform(char c) {
        char cCharAt;
        synchronized (sMutex) {
            String strCompatibilityJamoToJamo = compatibilityJamoToJamo(Character.toString(c));
            boolean zIsEmpty = TextUtils.isEmpty(strCompatibilityJamoToJamo);
            cCharAt = CODE_NULL;
            if (!zIsEmpty) {
                cCharAt = strCompatibilityJamoToJamo.charAt(0);
            }
        }
        return cCharAt;
    }

    public int getSelectionListSize() {
        if (this.mLlama.isActive()) {
            return this.mLlama.getSelectionListSize();
        }
        int selectionListSize;
        synchronized (sMutex) {
            selectionListSize = getSelectionListSize(this.mNativeHandle);
        }
        return selectionListSize;
    }

    public WordInfo getSelectionListWord(int i) {
        if (this.mLlama.isActive()) {
            return this.mLlama.getSelectionListWord(i);
        }
        WordInfo selectionListWord;
        synchronized (sMutex) {
            selectionListWord = getSelectionListWord(this.mNativeHandle, i);
        }
        return selectionListWord;
    }

    public String getInlineWord() {
        if (this.mLlama.isActive()) {
            return this.mLlama.getInlineWord();
        }
        String inlineWord;
        synchronized (sMutex) {
            inlineWord = getInlineWord(this.mNativeHandle);
        }
        return inlineWord;
    }

    public boolean processKey(byte b) {
        boolean zProcessKey;
        synchronized (sMutex) {
            zProcessKey = processKey(this.mNativeHandle, b);
        }
        return zProcessKey;
    }

    public boolean processKeyBySymbol(char c) {
        if (this.mLlama.isActive()) {
            return this.mLlama.processKeyBySymbol(c);
        }
        boolean zProcessKeyBySymbol;
        synchronized (sMutex) {
            zProcessKeyBySymbol = processKeyBySymbol(this.mNativeHandle, c);
        }
        return zProcessKeyBySymbol;
    }

    public boolean addExplicitSymb(char c) {
        if (this.mLlama.isActive()) {
            return this.mLlama.addExplicitSymb(c);
        }
        boolean zAddExplicitSymb;
        synchronized (sMutex) {
            zAddExplicitSymb = addExplicitSymb(this.mNativeHandle, c);
        }
        return zAddExplicitSymb;
    }

    public boolean clearOneSymbol() {
        if (this.mLlama.isActive()) {
            return this.mLlama.clearOneSymbol();
        }
        boolean zClearOneSymbol;
        synchronized (sMutex) {
            zClearOneSymbol = clearOneSymbol(this.mNativeHandle);
        }
        return zClearOneSymbol;
    }

    public boolean clear() {
        boolean zClear;
        synchronized (sMutex) {
            zClear = clear(this.mNativeHandle);
        }
        // Both engines start the new word empty. This is also where a change of engine takes
        // effect, so that one word is never split between the two.
        return this.mLlama.clear() || zClear;
    }

    /**
     * Not in the original app. The word being composed, given before a candidate list is built.
     * XT9 keeps track of it through the key calls alone; the language model engine is told again.
     */
    public void syncComposingWord(String str) {
        if (this.mLlama.isActive()) {
            this.mLlama.syncComposingWord(str);
        }
    }

    /** Not in the original app: whether the word is being swiped. XT9 tells from the touch calls. */
    public void setBatchMode(boolean z) {
        if (this.mLlama.isActive()) {
            this.mLlama.setBatchMode(z);
        }
    }

    public boolean setSymbols(String str) {
        boolean symbols;
        synchronized (sMutex) {
            symbols = setSymbols(this.mNativeHandle, str);
        }
        return symbols;
    }

    public boolean cursorMoved(boolean z) {
        boolean zCursorMoved;
        synchronized (sMutex) {
            zCursorMoved = cursorMoved(this.mNativeHandle, z);
        }
        return zCursorMoved;
    }

    public boolean setKeyboardSize(boolean z, short s, short s2) {
        synchronized (sMutex) {
            try {
                if (z) {
                    return setKeyboardSizePkb();
                }
                return setKeyboardSize(this.mNativeHandle, s, s2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean setKeyboardSizePkb() {
        int i;
        boolean keyboardSize;
        synchronized (sMutex) {
            int[] iArr = sPkbDimensionsMap.get(Build.DEVICE);
            int i2 = 0;
            if (iArr != null) {
                i2 = iArr[0];
                i = iArr[1];
            } else {
                i = 0;
            }
            keyboardSize = setKeyboardSize(this.mNativeHandle, (short) i2, (short) i);
        }
        return keyboardSize;
    }

    public boolean setLanguage(Locale[] localeArr) {
        synchronized (sMutex) {
            if (localeArr != null) {
                if (localeArr.length > 0) {
                    this.mPrevPrimaryLocale = getPrimaryLanguage();
                    if (setLanguage(this.mNativeHandle, localeToString(localeArr))) {
                        checkAndUpdateLearningStatus();
                        if (!shouldReloadDLMFile()) {
                            return true;
                        }
                        return loadDLMFromFile();
                    }
                    Log.e(TAG, "Failed to set Language");
                    return false;
                }
            }
            return false;
        }
    }

    private void checkAndUpdateLearningStatus() {
        Locale locale = this.mPrevPrimaryLocale;
        if (locale == null || !CHINESE_LOCALE.equals(locale.getLanguage())) {
            return;
        }
        setExplicitLearning(this.mIsExplicitLearning);
    }

    private String[] localeToString(Locale[] localeArr) {
        String[] strArr = new String[localeArr.length * 2];
        for (int i = 0; i < localeArr.length; i++) {
            int i2 = i * 2;
            strArr[i2] = localeArr[i].getLanguage();
            strArr[i2 + 1] = localeArr[i].getCountry();
        }
        return strArr;
    }

    public Locale[] getLanguage() {
        Locale[] localeArr;
        synchronized (sMutex) {
            String[] language = getLanguage(this.mNativeHandle);
            localeArr = new Locale[language.length / 2];
            for (int i = 0; i < language.length / 2; i++) {
                int i2 = i * 2;
                localeArr[i] = new Locale(language[i2], language[i2 + 1]);
            }
        }
        return localeArr;
    }

    public Locale getPrimaryLanguage() {
        Locale[] language = getLanguage();
        if (language.length > 0) {
            return language[0];
        }
        return Locale.ENGLISH;
    }

    public boolean registerLdb(String str) {
        boolean zRegisterLdb;
        synchronized (sMutex) {
            zRegisterLdb = registerLdb(this.mNativeHandle, str);
        }
        return zRegisterLdb;
    }

    public void deregisterLdb(String str, String str2) {
        synchronized (sMutex) {
            String[] strArr = new String[2];
            strArr[0] = str;
            if (str2 == null) {
                str2 = "";
            }
            strArr[1] = str2;
            deregisterLdb(this.mNativeHandle, strArr);
        }
    }

    public boolean isSpellingCorrect(String str) {
        boolean zIsSpellingCorrect;
        synchronized (sMutex) {
            zIsSpellingCorrect = isSpellingCorrect(this.mNativeHandle, str);
        }
        return zIsSpellingCorrect;
    }

    public boolean selectionListSelectWord(int i, boolean z, String str) {
        if (this.mLlama.isActive()) {
            return this.mLlama.selectionListSelectWord(i, z, str);
        }
        boolean zSelectionListSelectWord;
        synchronized (sMutex) {
            zSelectionListSelectWord = selectionListSelectWord(this.mNativeHandle, i, z, str);
        }
        return zSelectionListSelectWord;
    }

    public char getDefaultWordSeparator() {
        char defaultWordSeparator;
        synchronized (sMutex) {
            defaultWordSeparator = getDefaultWordSeparator(this.mNativeHandle);
        }
        return defaultWordSeparator;
    }

    public KeyInfo[] getKeys() {
        KeyInfo[] keys;
        synchronized (sMutex) {
            keys = getKeys(this.mNativeHandle);
        }
        return keys;
    }

    public int[] getDimensions() {
        int[] dimensions;
        synchronized (sMutex) {
            dimensions = getDimensions(this.mNativeHandle);
        }
        return dimensions;
    }

    public boolean setExplicitLearning(boolean z) {
        boolean explicitLearning;
        synchronized (sMutex) {
            explicitLearning = setExplicitLearning(this.mNativeHandle, z);
        }
        return explicitLearning;
    }

    public boolean scanBuffer(String str) {
        boolean zScanBuffer;
        synchronized (sMutex) {
            zScanBuffer = scanBuffer(this.mNativeHandle, str);
        }
        return zScanBuffer;
    }

    public boolean addWord(String str) {
        boolean zAddWord;
        synchronized (sMutex) {
            zAddWord = addWord(this.mNativeHandle, str);
        }
        return zAddWord;
    }

    public boolean addPartialWord(String str, String str2) {
        synchronized (sMutex) {
            if (str2.length() > 0) {
                return addPartialWord(this.mNativeHandle, str, str2);
            }
            return addWord(this.mNativeHandle, str);
        }
    }

    public synchronized boolean wordChanged(String str, int i, String str2, String str3) {
        return wordChanged(this.mNativeHandle, str, i, str2, str3);
    }

    public int addCategoryWords(String[] strArr, String str) {
        synchronized (sMutex) {
            for (String str2 : strArr) {
                Log.d(TAG, "addWords: (" + str2 + ", " + str + ")");
            }
            if (str.equals("work-model")) {
                return addCategoryWords(this.mNativeHandle, CATEGORY_WORK, strArr);
            }
            if (str.equals("contacts")) {
                return addCategoryWords(this.mNativeHandle, CATEGORY_CONTACTS, strArr);
            }
            Log.e(TAG, "Could not find appropriate category for tag: " + str);
            return 0;
        }
    }

    public void addContactsWords(String[] strArr) {
        synchronized (sMutex) {
            addCategoryWords(this.mNativeHandle, CATEGORY_CONTACTS, strArr);
        }
    }

    public void addContactsWords(String[] strArr, boolean z) {
        synchronized (sMutex) {
            if (z == this.mIsManaged) {
                addContactsWords(strArr);
            }
        }
    }

    public boolean setContactsCategoryState(boolean z) {
        boolean categoryState;
        synchronized (sMutex) {
            categoryState = setCategoryState(this.mNativeHandle, CATEGORY_CONTACTS, z);
        }
        return categoryState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean invalidateKeyboard(String str) {
        boolean zInvalidateKeyboard;
        synchronized (sMutex) {
            zInvalidateKeyboard = invalidateKeyboard(this.mNativeHandle, str);
        }
        return zInvalidateKeyboard;
    }

    public boolean touchStart(long j, float f, float f2, long j2) {
        if (this.mLlama.isActive()) {
            return this.mLlama.touchStart(j, f, f2, j2);
        }
        boolean z;
        synchronized (sMutex) {
            z = touchStart(this.mNativeHandle, j, f, f2, j2);
        }
        return z;
    }

    public boolean touchMove(long j, float f, float f2, long j2) {
        if (this.mLlama.isActive()) {
            return this.mLlama.touchMove(j, f, f2, j2);
        }
        boolean z;
        synchronized (sMutex) {
            z = touchMove(this.mNativeHandle, j, f, f2, j2);
        }
        return z;
    }

    public boolean touchEnd(long j, float f, float f2, long j2) {
        if (this.mLlama.isActive()) {
            return this.mLlama.touchEnd(j, f, f2, j2);
        }
        boolean z;
        synchronized (sMutex) {
            z = touchEnd(this.mNativeHandle, j, f, f2, j2);
        }
        return z;
    }

    public boolean touchCancel(long j) {
        if (this.mLlama.isActive()) {
            return this.mLlama.touchCancel(j);
        }
        boolean z;
        synchronized (sMutex) {
            z = touchCancel(this.mNativeHandle, j);
        }
        return z;
    }

    public boolean syncKeyboardLayout(boolean z, String str, int i, int i2) {
        synchronized (sMutex) {
            if (!loadKeyboardLayout(this.mNativeHandle, z, str)) {
                return false;
            }
            return setKeyboardSize(z, (short) i, (short) i2);
        }
    }

    public boolean loadKeyboardLayout(boolean z) {
        boolean zLoadKeyboardLayout;
        synchronized (sMutex) {
            zLoadKeyboardLayout = loadKeyboardLayout(this.mNativeHandle, z, "");
        }
        return zLoadKeyboardLayout;
    }

    public boolean setContextBuffer(String str) {
        if (this.mLlama.isActive()) {
            return this.mLlama.setContextBuffer(str);
        }
        boolean contextBuffer;
        synchronized (sMutex) {
            contextBuffer = setContextBuffer(this.mNativeHandle, str);
        }
        return contextBuffer;
    }

    public boolean setEmojiPredictionEnabled(boolean z) {
        boolean emojiPredictionEnabled;
        synchronized (sMutex) {
            emojiPredictionEnabled = setEmojiPredictionEnabled(this.mNativeHandle, z);
        }
        return emojiPredictionEnabled;
    }

    public boolean shouldReloadDLMFile() {
        synchronized (sMutex) {
            boolean zIsChineseLocale = isChineseLocale();
            if (this.mIsCurrLocaleChinese == zIsChineseLocale && this.mIsLanguageInit) {
                return false;
            }
            this.mIsLanguageInit = true;
            this.mIsCurrLocaleChinese = zIsChineseLocale;
            return true;
        }
    }

    public boolean loadDLMFromFile() {
        synchronized (sMutex) {
            if (!loadDLMFromFile(getDLMFilePath())) {
                return false;
            }
            if (this.mCallbackHandler != null) {
                this.mCallbackHandler.mo6068b(this.mIsManaged);
            }
            return true;
        }
    }

    public int getDLMWordCount(boolean z) {
        int dLMWordCount;
        synchronized (sMutex) {
            dLMWordCount = getDLMWordCount(this.mNativeHandle, z);
        }
        return dLMWordCount;
    }

    public String getDLMWord(int i) {
        String dLMWord;
        synchronized (sMutex) {
            dLMWord = getDLMWord(this.mNativeHandle, i);
        }
        return dLMWord;
    }

    public boolean deleteDLMWord(String str) {
        boolean zDeleteDLMWord;
        synchronized (sMutex) {
            zDeleteDLMWord = deleteDLMWord(this.mNativeHandle, str);
        }
        return zDeleteDLMWord;
    }

    public ArrayList<String> getDLMWords() {
        ArrayList<String> arrayList;
        synchronized (sMutex) {
            arrayList = new ArrayList<>();
            int dLMWordCount = getDLMWordCount(false);
            for (int i = 0; i < dLMWordCount; i++) {
                String dLMWord = getDLMWord(i);
                if (dLMWord != null) {
                    arrayList.add(dLMWord);
                }
            }
        }
        return arrayList;
    }

    public String getDLMFilePath() {
        synchronized (sMutex) {
            if (this.mIsCurrLocaleChinese) {
                return this.mIsManaged ? DYNAMIC_MODEL_FILE_NAME_ZH_WORK : DYNAMIC_MODEL_FILE_NAME_ZH;
            }
            return this.mIsManaged ? DYNAMIC_MODEL_FILE_NAME_WORK : DYNAMIC_MODEL_FILE_NAME;
        }
    }

    private boolean isChineseLocale() {
        for (Locale locale : getLanguage()) {
            if (CHINESE_LOCALE.equals(locale.getLanguage())) {
                return true;
            }
        }
        return false;
    }

    public boolean isChineseStrokeMode() {
        boolean zIsChineseStrokeMode;
        synchronized (sMutex) {
            zIsChineseStrokeMode = isChineseStrokeMode(this.mNativeHandle);
        }
        return zIsChineseStrokeMode;
    }

    public boolean isChineseCangjieMode() {
        boolean zIsChineseCangjieMode;
        synchronized (sMutex) {
            zIsChineseCangjieMode = isChineseCangjieMode(this.mNativeHandle);
        }
        return zIsChineseCangjieMode;
    }

    public boolean isChineseBPMFMode() {
        boolean zIsChineseBPMFMode;
        synchronized (sMutex) {
            zIsChineseBPMFMode = isChineseBPMFMode(this.mNativeHandle);
        }
        return zIsChineseBPMFMode;
    }

    public boolean isBpmfUpperCaseSymbol(char c) {
        boolean zIsBpmfUpperCaseSymbol;
        synchronized (sMutex) {
            zIsBpmfUpperCaseSymbol = isBpmfUpperCaseSymbol(this.mNativeHandle, c);
        }
        return zIsBpmfUpperCaseSymbol;
    }

    public String convertBpmfSymbolToLower(char c) {
        String strConvertBpmfSymbolToLower;
        synchronized (sMutex) {
            strConvertBpmfSymbolToLower = convertBpmfSymbolToLower(this.mNativeHandle, c);
        }
        return strConvertBpmfSymbolToLower;
    }

    public boolean loadDLMFromFile(String str) {
        boolean z;
        synchronized (sMutex) {
            z = detachDLMFile(this.mNativeHandle) && attachDLMFile(this.mNativeHandle, getDLMFilePath());
        }
        return z;
    }

    public boolean copyDLMFile() {
        synchronized (sMutex) {
            if (!detachDLMFile(this.mNativeHandle)) {
                return false;
            }
            String dLMFilePath = getDLMFilePath();
            copyFileToTempFolder(dLMFilePath);
            return attachDLMFile(this.mNativeHandle, dLMFilePath);
        }
    }

    private void copyFileToTempFolder(String str) {
        File file = new File(new File(this.mContext.getFilesDir(), DYNAMIC_MODEL_ABSTRACT_DIR), str);
        File tempFolder = getTempFolder();
        if (tempFolder == null || !file.exists()) {
            return;
        }
        try {
            FileUtils.copyFile(file, new File(tempFolder, str), true);
        } catch (IOException e) {
            Log.e(TAG, e.toString());
        }
    }

    public File getTempFolder() {
        File file = new File(new File(this.mContext.getFilesDir(), DYNAMIC_MODEL_ABSTRACT_DIR) + File.separator + DYNAMIC_MODEL_ABSTRACT_DIR_TEMP);
        if (!file.exists() ? file.mkdirs() : true) {
            return file;
        }
        return null;
    }

    public String getTempFolderName() {
        return DYNAMIC_MODEL_ABSTRACT_DIR + File.separator + DYNAMIC_MODEL_ABSTRACT_DIR_TEMP;
    }

    public void removeFileFromTempFolder(String str) {
        File tempFolder = getTempFolder();
        if (tempFolder != null) {
            File file = new File(tempFolder, str);
            if (!file.exists() || file.delete()) {
                return;
            }
            Log.e(TAG, "Failed to delete file : " + str);
        }
    }

    public void deleteWorkDLMWordsExplicitly(ArrayList<String> arrayList) {
        synchronized (sMutex) {
            boolean zLoadWorkDLMExplicitly = loadWorkDLMExplicitly();
            for (String str : arrayList) {
                if (!deleteDLMWord(str)) {
                    Log.w(TAG, "Failed to delete word : " + str);
                }
            }
            setDLMToPrevState(zLoadWorkDLMExplicitly);
        }
    }

    public void clearWorkDLMWordsExplicitly() {
        synchronized (sMutex) {
            boolean zLoadWorkDLMExplicitly = loadWorkDLMExplicitly();
            for (String str : getDLMWords()) {
                if (!deleteDLMWord(str)) {
                    Log.w(TAG, "Failed to delete word : " + str);
                }
            }
            setDLMToPrevState(zLoadWorkDLMExplicitly);
        }
    }

    public ArrayList<String> getWorkDLMWordsExplicitly() {
        ArrayList<String> dLMWords;
        synchronized (sMutex) {
            boolean zLoadWorkDLMExplicitly = loadWorkDLMExplicitly();
            dLMWords = getDLMWords();
            setDLMToPrevState(zLoadWorkDLMExplicitly);
        }
        return dLMWords;
    }

    private boolean loadWorkDLMExplicitly() {
        boolean z;
        synchronized (sMutex) {
            z = this.mIsManaged;
            if (!this.mIsManaged) {
                this.mIsManaged = true;
                loadDLMFromFile(getDLMFilePath());
            }
        }
        return z;
    }

    private void setDLMToPrevState(boolean z) {
        this.mIsManaged = z;
        if (z) {
            return;
        }
        loadDLMFromFile(getDLMFilePath());
    }

    public void setInputMethod(String str) {
        setInputMethod(this.mNativeHandle, str);
    }

    public void setShiftState(int i) {
        synchronized (sMutex) {
            setShiftState(this.mNativeHandle, i);
        }
    }
}
