package com.blackberry.inputmethod.core.spellcheck;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.provider.Settings;
import android.service.textservice.SpellCheckerService;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodSubtype;
import android.view.textservice.SuggestionsInfo;
import com.blackberry.inputmethod.core.DictionaryFacilitator;
import com.blackberry.inputmethod.core.PrevWordsInfo;
import com.blackberry.inputmethod.core.SubtypeSwitcher;
import com.blackberry.inputmethod.core.WordComposer;
import com.blackberry.inputmethod.core.p075d.p057a.C0681a;
import com.blackberry.inputmethod.core.settings.SettingsValuesForSuggestion;
import com.blackberry.inputmethod.core.utils.C0859a;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.core.utils.ScriptUtils;
import com.blackberry.inputmethod.core.utils.SuggestionResults;
import com.blackberry.inputmethod.keyboard.Keyboard;
import com.blackberry.inputmethod.keyboard.KeyboardLayoutSet;
import com.blackberry.inputmethod.keyboard.ProximityInfo;
import com.blackberry.inputmethod.languagepack.C1086b;
import com.blackberry.inputmethod.languagepack.C1087c;
import com.blackberry.keyboard.R;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: classes.dex */
public final class AndroidSpellCheckerService extends SpellCheckerService implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: a */
    private static final String[] EMPTY_STRING_ARRAY = new String[0];

    /* JADX INFO: renamed from: f */
    private float mRecommendedThreshold;

    /* JADX INFO: renamed from: g */
    private boolean mUseContactsDictionary;

    /* JADX INFO: renamed from: i */
    private C0681a f4222i;

    /* JADX INFO: renamed from: j */
    private volatile boolean f4223j;

    /* JADX INFO: renamed from: b */
    private final Semaphore mSemaphore = new Semaphore(2, true);

    /* JADX INFO: renamed from: c */
    private final ConcurrentLinkedQueue<Integer> mSessionIdPool = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: d */
    private DictionaryFacilitator f4217d = null;

    /* JADX INFO: renamed from: e */
    private final ConcurrentHashMap<Locale, Keyboard> mKeyboardCache = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: h */
    private final SettingsValuesForSuggestion mSettingsValuesForSuggestion = new SettingsValuesForSuggestion(true, null, false);

    public AndroidSpellCheckerService() {
        for (int i = 0; i < 2; i++) {
            this.mSessionIdPool.add(Integer.valueOf(i));
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        SubtypeSwitcher.m4242b(getApplicationContext());
        this.mRecommendedThreshold = Float.parseFloat(getString(R.string.spellchecker_recommended_threshold_value));
        this.f4222i = new C0681a(this);
        this.f4223j = false;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this);
        defaultSharedPreferences.registerOnSharedPreferenceChangeListener(this);
        onSharedPreferenceChanged(defaultSharedPreferences, "pref_spellcheck_use_contacts");
    }

    /* JADX INFO: renamed from: a */
    public float getRecommendedThreshold() {
        return this.mRecommendedThreshold;
    }

    /* JADX INFO: renamed from: c */
    private static String m5221c(Locale locale) {
        switch (ScriptUtils.getScriptFromSpellCheckerLocale(locale)) {
            case 0:
                return "arabic";
            case 1:
                return "armenian_phonetic";
            case 2:
                return "bengali";
            case 3:
                switch (locale.getLanguage()) {
                    case "bg":
                        return "bulgarian";
                    case "mn":
                        return "mongolian";
                    case "mk":
                        return "south_slavic";
                    default:
                        return "east_slavic";
                }
            case 4:
                return "hindi";
            case 5:
                return "georgian";
            case 6:
                return "greek";
            case 7:
            case 12:
            case 13:
            case 16:
            case 17:
            default:
                throw new RuntimeException("Unknown script supplied for [" + locale + "] locale: " + ScriptUtils.getScriptFromSpellCheckerLocale(locale));
            case 8:
                return "hangul";
            case 9:
                return "hebrew";
            case 10:
                return "romaji";
            case 11:
                return "kannada";
            case 14:
                return "qwerty";
            case 15:
                return "malayalam";
            case 18:
                return "tamil";
            case 19:
                return "telugu";
            case 20:
                return "thai";
            case 21:
                return "qwerty";
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        boolean z;
        if ("pref_spellcheck_use_contacts".equals(str) && (z = sharedPreferences.getBoolean("pref_spellcheck_use_contacts", true)) != this.mUseContactsDictionary) {
            this.mSemaphore.acquireUninterruptibly(2);
            try {
                this.mUseContactsDictionary = z;
                if (this.f4217d != null) {
                    Locale locale = this.f4217d.getLocale();
                    this.f4217d = null;
                    m5225f(locale);
                }
                this.f4222i.m4571a(this.mUseContactsDictionary);
                this.f4223j = true;
            } finally {
                this.mSemaphore.release(2);
            }
        }
    }

    @Override // android.service.textservice.SpellCheckerService
    public SpellCheckerService.Session createSession() {
        return AndroidSpellCheckerSessionFactory.newInstance(this);
    }

    /* JADX INFO: renamed from: a */
    public static SuggestionsInfo getNotInDictEmptySuggestions(boolean z) {
        return new SuggestionsInfo(z ? 2 : 0, EMPTY_STRING_ARRAY);
    }

    /* JADX INFO: renamed from: b */
    public static SuggestionsInfo getInDictEmptySuggestions() {
        return new SuggestionsInfo(1, EMPTY_STRING_ARRAY);
    }

    /* JADX INFO: renamed from: a */
    public boolean m5228a(String str) {
        boolean zIsValidWord;
        this.mSemaphore.acquireUninterruptibly();
        try {
            if (this.f4217d != null) {
                zIsValidWord = this.f4217d.isValidWord(str, false);
            } else {
                C0861ab.m5532c("BlackBerrySpellChecker", "Dictionary Facilitator isn't available, can't check if word is valid");
                zIsValidWord = true;
            }
            return zIsValidWord;
        } finally {
            this.mSemaphore.release();
        }
    }

    /* JADX INFO: renamed from: a */
    public SuggestionResults m5227a(WordComposer wordComposer, PrevWordsInfo prevWordsInfo, ProximityInfo proximityInfo) {
        Integer sessionId = null;
        this.mSemaphore.acquireUninterruptibly();
        try {
            sessionId = this.mSessionIdPool.poll();
            return this.f4217d.getSuggestionResults(wordComposer, prevWordsInfo, proximityInfo, this.mSettingsValuesForSuggestion, sessionId.intValue());
        } finally {
            if (sessionId != null) {
                this.mSessionIdPool.add(sessionId);
            }
            this.mSemaphore.release();
        }
    }

    /* JADX INFO: renamed from: d */
    private void m5222d(Locale locale) {
        Context applicationContext = getApplicationContext();
        C1086b c1086bM7667a = C1086b.m7667a(applicationContext);
        if (!c1086bM7667a.m7689e(locale) || c1086bM7667a.m7688d(locale)) {
            return;
        }
        C1087c.m7697a(applicationContext, locale);
    }

    /* JADX INFO: renamed from: a */
    public boolean hasMainDictionaryForLocale(Locale locale) {
        boolean zM5224e = m5224e();
        Set<Locale> setM4260i = SubtypeSwitcher.getInstance().m4260i();
        boolean zM7707e = C1087c.m7707e(getApplicationContext());
        this.mSemaphore.acquireUninterruptibly();
        try {
            if (this.f4217d == null || !locale.equals(this.f4217d.getLocale()) || (zM7707e && !this.f4217d.m4654d())) {
                if (!zM5224e) {
                    m5222d(locale);
                }
                m5225f(locale);
            }
            if (this.f4217d.m4654d()) {
                return (!locale.equals(SubtypeSwitcher.getInstance().getCurrentSubtypeLocale()) || setM4260i == null) ? true : this.f4217d.m4651a(setM4260i, false, null);
            }
            return false;
        } finally {
            this.mSemaphore.release();
        }
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        this.mSemaphore.acquireUninterruptibly(2);
        try {
            if (this.f4217d != null) {
                this.f4217d.m4652b();
                this.f4217d = null;
            }
            this.f4222i.m4567a();
            this.mSemaphore.release(2);
            this.mKeyboardCache.clear();
            return false;
        } catch (Throwable th) {
            this.mSemaphore.release(2);
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public Keyboard m5230b(Locale locale) {
        Keyboard keyboardM5223e = this.mKeyboardCache.get(locale);
        if (keyboardM5223e == null && (keyboardM5223e = m5223e(locale)) != null) {
            this.mKeyboardCache.put(locale, keyboardM5223e);
        }
        return keyboardM5223e;
    }

    /* JADX INFO: renamed from: e */
    private Keyboard m5223e(Locale locale) {
        return createKeyboardSetForSpellChecker(C0859a.m5499a(locale.toString(), m5221c(locale))).getKeyboard(0);
    }

    /* JADX INFO: renamed from: a */
    private KeyboardLayoutSet createKeyboardSetForSpellChecker(InputMethodSubtype inputMethodSubtype) {
        EditorInfo editorInfo = new EditorInfo();
        editorInfo.inputType = 1;
        KeyboardLayoutSet.a aVar = new KeyboardLayoutSet.a(this, editorInfo);
        aVar.m6745a(480, 368);
        aVar.m6746a(inputMethodSubtype);
        aVar.m6747a(true);
        aVar.m6748a();
        return aVar.m6751b();
    }

    /* JADX INFO: renamed from: e */
    private boolean m5224e() {
        String string = Settings.Secure.getString(getContentResolver(), "selected_spell_checker_subtype");
        return string != null && string.equals("0");
    }

    /* JADX INFO: renamed from: f */
    private void m5225f(Locale locale) {
        DictionaryFacilitator dictionaryFacilitator = this.f4217d;
        if (dictionaryFacilitator != null) {
            dictionaryFacilitator.m4652b();
        }
        this.f4217d = new DictionaryFacilitator();
        this.f4217d.m4649a(this, locale, this.mUseContactsDictionary, false, false, null, "spellcheck_");
    }

    /* JADX INFO: renamed from: c */
    boolean m5231c() {
        return this.f4223j;
    }

    /* JADX INFO: renamed from: d */
    void m5232d() {
        this.f4223j = false;
    }
}
