package com.blackberry.inputmethod.core.spellcheck;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.os.Binder;
import android.os.ConditionVariable;
import android.provider.UserDictionary;
import android.service.textservice.SpellCheckerService;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.textservice.SuggestionsInfo;
import android.view.textservice.TextInfo;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import com.blackberry.inputmethod.compat.SuggestionsInfoCompatUtils;
import com.blackberry.inputmethod.core.C0693i;
import com.blackberry.inputmethod.core.C0732s;
import com.blackberry.inputmethod.core.InterfaceC0673c;
import com.blackberry.inputmethod.core.PrevWordsInfo;
import com.blackberry.inputmethod.core.SubtypeSwitcher;
import com.blackberry.inputmethod.core.SuggestedWords;
import com.blackberry.inputmethod.core.WordComposer;
import com.blackberry.inputmethod.core.utils.C0860aa;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.core.utils.C0887g;
import com.blackberry.inputmethod.core.utils.ScriptUtils;
import com.blackberry.inputmethod.core.utils.StringUtils;
import com.blackberry.inputmethod.core.utils.SuggestionResults;
import com.blackberry.inputmethod.keyboard.Keyboard;
import com.blackberry.inputmethod.keyboard.ProximityInfo;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.spellcheck.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AndroidWordLevelSpellCheckerSession extends SpellCheckerService.Session {

    /* JADX INFO: renamed from: a */
    public static final String[] EMPTY_STRING_ARRAY = new String[0];

    /* JADX INFO: renamed from: c */
    private Locale mLocale;

    /* JADX INFO: renamed from: d */
    private Set<Locale> f4230d;

    /* JADX INFO: renamed from: e */
    private int mScript;

    /* JADX INFO: renamed from: f */
    private final AndroidSpellCheckerService mService;

    /* JADX INFO: renamed from: h */
    private final ContentObserver mObserver;

    @UsedForTesting
    String mLocaleForTesting;

    /* JADX INFO: renamed from: g */
    private final ConditionVariable f4233g = new ConditionVariable(true);

    /* JADX INFO: renamed from: b */
    protected final b f4228b = new b();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.spellcheck.c$c */
    static final class c {

        /* JADX INFO: renamed from: a */
        public final String[] f4240a;

        /* JADX INFO: renamed from: b */
        public final int f4241b;

        public c(String[] strArr, int i) {
            this.f4240a = strArr;
            this.f4241b = i;
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.spellcheck.c$b */
    protected static final class b {

        /* JADX INFO: renamed from: a */
        private final LruCache<String, c> f4239a = new LruCache<>(50);

        protected b() {
        }

        /* JADX INFO: renamed from: b */
        private static String m5243b(String str, PrevWordsInfo prevWordsInfo) {
            if (TextUtils.isEmpty(str) || !prevWordsInfo.isValid()) {
                return str;
            }
            return str + (char) 65532 + prevWordsInfo;
        }

        /* JADX INFO: renamed from: a */
        public c m5244a(String str, PrevWordsInfo prevWordsInfo) {
            return this.f4239a.get(m5243b(str, prevWordsInfo));
        }

        /* JADX INFO: renamed from: a */
        public void m5246a(String str, PrevWordsInfo prevWordsInfo, String[] strArr, int i) {
            if (strArr == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.f4239a.put(m5243b(str, prevWordsInfo), new c(strArr, i));
        }

        /* JADX INFO: renamed from: a */
        public void m5245a() {
            this.f4239a.evictAll();
        }
    }

    AndroidWordLevelSpellCheckerSession(AndroidSpellCheckerService androidSpellCheckerService) {
        this.mService = androidSpellCheckerService;
        ContentResolver contentResolver = androidSpellCheckerService.getContentResolver();
        this.mObserver = new ContentObserver(null) { // from class: com.blackberry.inputmethod.core.spellcheck.c.1
            @Override // android.database.ContentObserver
            public void onChange(boolean z) {
                AndroidWordLevelSpellCheckerSession.this.f4233g.close();
                AndroidWordLevelSpellCheckerSession.this.f4228b.m5245a();
                new Timer().schedule(new TimerTask() { // from class: com.blackberry.inputmethod.core.spellcheck.c.1.1
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        AndroidWordLevelSpellCheckerSession.this.f4233g.open();
                    }
                }, 3000L);
            }
        };
        contentResolver.registerContentObserver(UserDictionary.Words.CONTENT_URI, true, this.mObserver);
    }

    @Override // android.service.textservice.SpellCheckerService.Session
    @UsedForTesting
    public String getLocale() {
        String str = this.mLocaleForTesting;
        return str != null ? str : super.getLocale();
    }

    @Override // android.service.textservice.SpellCheckerService.Session
    public void onCreate() {
        String locale = getLocale();
        this.mLocale = C0860aa.m5507a(locale);
        Locale locale2 = this.mLocale;
        if (locale2 == null) {
            C0861ab.m5534e("BlackBerrySpellChecker", "onCreate() failed to init locale");
            throw new NullPointerException("Failed to create locale: " + locale);
        }
        this.mScript = ScriptUtils.getScriptFromSpellCheckerLocale(locale2);
        C0732s.m4877c().setLanguage(new Locale[]{this.mLocale});
        if (m5242a()) {
            C0732s.m4877c().loadKeyboardLayout(this.mService.m5230b(this.mLocale).m6614f());
        }
    }

    @Override // android.service.textservice.SpellCheckerService.Session
    public void onClose() {
        this.mService.getContentResolver().unregisterContentObserver(this.mObserver);
    }

    /* JADX INFO: renamed from: a */
    protected boolean m5242a() {
        Set<Locale> setM4260i = SubtypeSwitcher.getInstance().m4260i();
        if (setM4260i == null) {
            this.f4230d = null;
        }
        if (setM4260i != null && !setM4260i.equals(this.f4230d)) {
            this.f4230d = setM4260i;
            this.mScript = ScriptUtils.getScriptFromSpellCheckerLocale(this.mLocale);
            if (!this.mService.hasMainDictionaryForLocale(this.mLocale)) {
                return false;
            }
            if (!C0860aa.m5516e()) {
                return true;
            }
            C0732s.m4877c().loadKeyboardLayout(this.mService.m5230b(this.mLocale).m6614f());
            return true;
        }
        return this.mService.hasMainDictionaryForLocale(this.mLocale);
    }

    /* JADX INFO: renamed from: a */
    private static int getCheckabilityInScript(String str, int i) {
        if (TextUtils.isEmpty(str) || str.length() <= 1) {
            return 5;
        }
        int iCodePointAt = str.codePointAt(0);
        if (!ScriptUtils.isLetterPartOfScript(iCodePointAt, i) && 39 != iCodePointAt) {
            return 4;
        }
        int length = str.length();
        int iOffsetByCodePoints = 0;
        int i2 = 0;
        while (iOffsetByCodePoints < length) {
            int iCodePointAt2 = str.codePointAt(iOffsetByCodePoints);
            if (64 == iCodePointAt2 || 47 == iCodePointAt2) {
                return 3;
            }
            if (46 == iCodePointAt2) {
                return 2;
            }
            if (ScriptUtils.isLetterPartOfScript(iCodePointAt2, i)) {
                i2++;
            }
            iOffsetByCodePoints = str.offsetByCodePoints(iOffsetByCodePoints, 1);
        }
        return i2 * 4 < length * 3 ? 1 : 0;
    }

    /* JADX INFO: renamed from: b */
    private boolean isInDictForAnyCapitalization(String str, int i) {
        if (this.mService.m5228a(str)) {
            return true;
        }
        if (i == 0) {
            return false;
        }
        String lowerCase = str.toLowerCase(this.mLocale);
        if (this.mService.m5228a(lowerCase)) {
            return true;
        }
        if (1 == i) {
            return false;
        }
        return this.mService.m5228a(StringUtils.m5477b(lowerCase, this.mLocale));
    }

    /* JADX INFO: renamed from: a */
    private SuggestionsInfo onGetSuggestionsInternal(TextInfo textInfo, int i) {
        return onGetSuggestionsInternal(textInfo, null, i);
    }

    /* JADX INFO: renamed from: a */
    protected SuggestionsInfo onGetSuggestionsInternal(TextInfo textInfo, PrevWordsInfo prevWordsInfo, int i) {
        boolean z;
        this.f4233g.block();
        try {
            String text = textInfo.getText();
            String strReplaceAll = text.replaceAll("’", "'");
            int iM5483c = StringUtils.m5483c(strReplaceAll);
            boolean zIsInDictForAnyCapitalization = isInDictForAnyCapitalization(strReplaceAll, iM5483c);
            if (this.mService.m5231c()) {
                this.f4228b.m5245a();
                this.mService.m5232d();
            }
            c cVarM5244a = this.f4228b.m5244a(text, prevWordsInfo);
            int i2 = 1;
            boolean z2 = true;
            if (cVarM5244a != null) {
                if (C0861ab.m5529a("BlackBerrySpellChecker", 3)) {
                    C0861ab.m5530b("BlackBerrySpellChecker", "Cache hit: " + text + ", " + cVarM5244a.f4241b);
                }
                if ((cVarM5244a.f4241b == 1) == zIsInDictForAnyCapitalization) {
                    return new SuggestionsInfo(cVarM5244a.f4241b, cVarM5244a.f4240a);
                }
            }
            int checkabilityInScript = getCheckabilityInScript(text, this.mScript);
            if (checkabilityInScript != 0) {
                if (2 == checkabilityInScript) {
                    String[] strArrSplit = text.split("\\.");
                    int length = strArrSplit.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            z = true;
                            break;
                        }
                        if (!this.mService.m5228a(strArrSplit[i3])) {
                            z = false;
                            break;
                        }
                        i3++;
                    }
                    if (z) {
                        return new SuggestionsInfo(6, new String[]{TextUtils.join(" ", strArrSplit)});
                    }
                }
                if (this.mService.m5228a(text)) {
                    return AndroidSpellCheckerService.getInDictEmptySuggestions();
                }
                if (2 != checkabilityInScript) {
                    z2 = false;
                }
                return AndroidSpellCheckerService.getNotInDictEmptySuggestions(z2);
            }
            Keyboard keyboardM5230b = this.mService.m5230b(this.mLocale);
            WordComposer wordComposer = new WordComposer(C0732s.m4877c());
            int[] codePointArray = StringUtils.toCodePointArray((CharSequence) strReplaceAll);
            ProximityInfo proximityInfo = keyboardM5230b != null ? keyboardM5230b.getProximityInfo() : null;
            if (wordComposer.m4344b() == InterfaceC0673c.b.NOT_DEFINED && C0860aa.m5516e()) {
                wordComposer.m4335a(new C0693i());
            }
            wordComposer.setComposingWord(codePointArray, C0887g.m5689a(codePointArray.length, -1, -1));
            Result result = getResult(iM5483c, this.mLocale, i, this.mService.getRecommendedThreshold(), strReplaceAll, zIsInDictForAnyCapitalization ? null : this.mService.m5227a(wordComposer, prevWordsInfo, proximityInfo));
            if (C0861ab.m5529a("BlackBerrySpellChecker", 3)) {
                C0861ab.m5530b("BlackBerrySpellChecker", "Spell checking results for " + strReplaceAll + " with suggestion limit " + i);
                StringBuilder sb = new StringBuilder();
                sb.append("IsInDict = ");
                sb.append(zIsInDictForAnyCapitalization);
                C0861ab.m5530b("BlackBerrySpellChecker", sb.toString());
                StringBuilder sb2 = new StringBuilder();
                sb2.append("LooksLikeTypo = ");
                sb2.append(!zIsInDictForAnyCapitalization);
                C0861ab.m5530b("BlackBerrySpellChecker", sb2.toString());
                C0861ab.m5530b("BlackBerrySpellChecker", "HasRecommendedSuggestions = " + result.mHasRecommendedSuggestions);
                if (result.mSuggestions != null) {
                    for (String str : result.mSuggestions) {
                        C0861ab.m5530b("BlackBerrySpellChecker", str);
                    }
                }
            }
            if (!zIsInDictForAnyCapitalization) {
                i2 = 2;
            }
            int valueOf_RESULT_ATTR_HAS_RECOMMENDED_SUGGESTIONS = (result.mHasRecommendedSuggestions ? SuggestionsInfoCompatUtils.getValueOf_RESULT_ATTR_HAS_RECOMMENDED_SUGGESTIONS() : 0) | i2;
            SuggestionsInfo suggestionsInfo = new SuggestionsInfo(valueOf_RESULT_ATTR_HAS_RECOMMENDED_SUGGESTIONS, result.mSuggestions);
            this.f4228b.m5246a(strReplaceAll, prevWordsInfo, result.mSuggestions, valueOf_RESULT_ATTR_HAS_RECOMMENDED_SUGGESTIONS);
            return suggestionsInfo;
        } catch (RuntimeException e) {
            C0861ab.m5531b("BlackBerrySpellChecker", e, "Exception while spellchecking");
            return AndroidSpellCheckerService.getNotInDictEmptySuggestions(false);
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.spellcheck.c$a */
    private static final class Result {

        /* JADX INFO: renamed from: a */
        public final String[] mSuggestions;

        /* JADX INFO: renamed from: b */
        public final boolean mHasRecommendedSuggestions;

        public Result(String[] strArr, boolean z) {
            this.mSuggestions = strArr;
            this.mHasRecommendedSuggestions = z;
        }
    }

    /* JADX INFO: renamed from: a */
    private static Result getResult(int i, Locale locale, int i2, float f, String str, SuggestionResults suggestionResults) {
        String strM5464a;
        if (suggestionResults == null || suggestionResults.m5641b() || i2 <= 0) {
            return new Result(null, false);
        }
        if (C0861ab.m5529a("BlackBerrySpellChecker", 3)) {
            for (SuggestedWords.SuggestedWordInfo suggestedWordInfo : suggestionResults.m5639a()) {
                C0861ab.m5530b("BlackBerrySpellChecker", "" + suggestedWordInfo.mScore + " " + suggestedWordInfo.mWord);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (SuggestedWords.SuggestedWordInfo suggestedWordInfo2 : suggestionResults.m5639a()) {
            if (!suggestedWordInfo2.isKindOf(0)) {
                if (2 == i) {
                    strM5464a = suggestedWordInfo2.mWord.toUpperCase(locale);
                } else if (1 == i) {
                    strM5464a = StringUtils.m5464a(suggestedWordInfo2.mWord, locale);
                } else {
                    strM5464a = suggestedWordInfo2.mWord;
                }
                arrayList.add(strM5464a);
            }
        }
        StringUtils.removeDupes((ArrayList<String>) arrayList);
        return new Result((String[]) arrayList.subList(0, Math.min(arrayList.size(), i2)).toArray(EMPTY_STRING_ARRAY), true);
    }

    @Override // android.service.textservice.SpellCheckerService.Session
    public SuggestionsInfo onGetSuggestions(TextInfo textInfo, int i) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            return onGetSuggestionsInternal(textInfo, i);
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }
}
