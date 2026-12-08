package com.blackberry.inputmethod.core;

import android.content.Context;
import android.text.TextUtils;
import com.blackberry.inputmethod.core.permissions.C0719a;
import com.blackberry.inputmethod.core.permissions.C0720b;
import com.blackberry.inputmethod.core.permissions.C0721c;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.settings.SettingsValues;
import com.blackberry.inputmethod.core.settings.SettingsValuesForSuggestion;
import com.blackberry.inputmethod.core.utils.C0860aa;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.core.utils.EmojiUtils;
import com.blackberry.inputmethod.core.utils.StringUtils;
import com.blackberry.inputmethod.core.utils.SuggestionResults;
import com.blackberry.inputmethod.languagepack.C1086b;
import com.blackberry.inputmethod.p051b.C0624a;
import com.blackberry.inputmethod.p062h.C0935c;
import com.blackberry.keyboard.R;
import com.blackberry.nuanceshim.NuanceSDK;
import com.blackberry.nuanceshim.WordInfo;
import com.google.common.base.Strings;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.r */
/* JADX INFO: loaded from: classes.dex */
public class NuanceDictionary extends Dictionary {

    /* JADX INFO: renamed from: f */
    C0935c f3804f;

    /* JADX INFO: renamed from: g */
    private Set<Locale> f3805g;

    /* JADX INFO: renamed from: h */
    private NuanceSDK f3806h;

    /* JADX INFO: renamed from: i */
    private Context f3807i;

    /* JADX INFO: renamed from: j */
    private boolean f3808j;

    public NuanceDictionary(NuanceSDK nuanceSDK, Context context, Locale locale) {
        super("main");
        this.f3808j = true;
        this.f3804f = new C0935c("SDKSuggestion");
        this.f3806h = nuanceSDK;
        this.f3805g = new LinkedHashSet();
        this.f3805g.add(locale);
        this.f3807i = context;
        m4869c();
    }

    /* JADX INFO: renamed from: c */
    private boolean m4869c() {
        if (!C1086b.m7667a(this.f3807i).m7679a(this.f3806h, (Locale[]) this.f3805g.toArray(new Locale[0]))) {
            return false;
        }
        Locale currentSubtypeLocale = SubtypeSwitcher.getInstance().getCurrentSubtypeLocale();
        if (!C0860aa.m5511b(currentSubtypeLocale)) {
            return true;
        }
        this.f3806h.setInputMethod(C0860aa.m5523i(currentSubtypeLocale));
        return true;
    }

    @Override // com.blackberry.inputmethod.core.Dictionary
    /* JADX INFO: renamed from: a */
    public ArrayList<SuggestedWords.SuggestedWordInfo> mo4196a(WordComposer wordComposer, PrevWordsInfo prevWordsInfo, SettingsValuesForSuggestion settingsValuesForSuggestion, int i) {
        int i2;
        this.f3804f.m6088b();
        String strM4360m = wordComposer.m4360m();
        m4864a(prevWordsInfo, strM4360m);
        ArrayList<SuggestedWords.SuggestedWordInfo> arrayList = new ArrayList<>();
        this.f3806h.syncComposingWord(strM4360m);
        this.f3806h.setBatchMode(wordComposer.getIsBatchMode());
        int iBuildSelectionList = this.f3806h.buildSelectionList();
        int selectionListSize = this.f3806h.getSelectionListSize();
        PunctuationSuggestions punctuationSuggestionsM4870d = m4870d();
        Locale localeM4872e = m4872e();
        int i3 = 0;
        while (i3 < selectionListSize) {
            WordInfo selectionListWord = this.f3806h.getSelectionListWord(i3);
            if (selectionListWord == null) {
                i3 = i3;
                i2 = selectionListSize;
            } else if (m4867a(selectionListWord, punctuationSuggestionsM4870d)) {
                i3 = i3;
                i2 = selectionListSize;
            } else {
                int i4 = 1;
                if (strM4360m.length() == 0) {
                    selectionListWord = selectionListWord;
                    i3 = i3;
                    i4 = 8;
                } else if (i3 == 0 && StringUtils.m5471a(strM4360m, selectionListWord.word, localeM4872e) && !C0860aa.m5514d()) {
                    selectionListWord = selectionListWord;
                    i3 = i3;
                    i4 = 0;
                } else if (StringUtils.m5481b(selectionListWord.word, strM4360m, localeM4872e) && !StringUtils.m5471a(strM4360m, selectionListWord.word, localeM4872e)) {
                    selectionListWord = selectionListWord;
                    i3 = i3;
                    i4 = 2;
                } else if (i3 == 0 && !StringUtils.m5471a(strM4360m, selectionListWord.word, localeM4872e) && C0860aa.m5508a()) {
                    WordInfo wordInfo = new WordInfo();
                    wordInfo.word = strM4360m;
                    i3 = i3;
                    arrayList.add(new SuggestedWords.SuggestedWordInfo(wordInfo.word, selectionListSize - i3, 0, this, -1, Integer.MAX_VALUE, wordInfo));
                    selectionListWord = selectionListWord;
                } else if (EmojiUtils.m5741a(selectionListWord.word)) {
                    i4 = 11;
                }
                int i5 = selectionListSize - i3;
                i2 = selectionListSize;
                arrayList.add(new SuggestedWords.SuggestedWordInfo(selectionListWord.word, i5, i4, this, -1, Integer.MAX_VALUE, selectionListWord));
                if (i3 == 0 && iBuildSelectionList == 0 && strM4360m.length() > 0 && i4 == 0) {
                    arrayList.add(new SuggestedWords.SuggestedWordInfo(selectionListWord.word, i5, 0, this, -1, Integer.MAX_VALUE, selectionListWord));
                }
            }
            i3++;
            selectionListSize = i2;
        }
        this.f3804f.m6086a();
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private void m4864a(PrevWordsInfo prevWordsInfo, String str) {
        if (prevWordsInfo != null && prevWordsInfo.m4217a() != null) {
            this.f3806h.setContextBuffer(prevWordsInfo.m4217a());
            m4871d(str);
        } else {
            this.f3806h.setContextBuffer("");
        }
    }

    /* JADX INFO: renamed from: d */
    private void m4871d(String str) {
        if (TextUtils.isEmpty(str) && C0860aa.m5514d()) {
            this.f3806h.clear();
        }
    }

    /* JADX INFO: renamed from: d */
    private PunctuationSuggestions m4870d() {
        SettingsValues current = Settings.getInstance().getCurrent();
        if (current != null) {
            return current.mSpacingAndPunctuations.mSuggestPuncList;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private Locale m4872e() {
        if (this.f3806h.getLanguage().length > 0) {
            return this.f3806h.getLanguage()[0];
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    static boolean m4867a(WordInfo wordInfo, PunctuationSuggestions punctuationSuggestions) {
        if (".".equals(wordInfo.word)) {
            return true;
        }
        if (punctuationSuggestions == null) {
            return false;
        }
        for (int i = 0; i < punctuationSuggestions.size(); i++) {
            if (wordInfo.word.equals(punctuationSuggestions.mo4286b(i))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public boolean m4874a(WordComposer wordComposer, ArrayList<SuggestedWords.SuggestedWordInfo> arrayList, SuggestionResults suggestionResults) {
        C0624a.b bVar;
        String strM4360m = wordComposer.m4360m();
        if (Strings.isNullOrEmpty(strM4360m)) {
            return false;
        }
        if (wordComposer.m4363p()) {
            bVar = C0624a.b.ALL_CAPS;
        } else if (wordComposer.m4362o()) {
            bVar = C0624a.b.FIRST_LETTER_CAPS;
        } else {
            bVar = C0624a.b.NO_CAPS;
        }
        try {
            String strM4863a = m4863a(strM4360m, bVar, suggestionResults.mLocale);
            if (!strM4863a.equals(strM4360m)) {
                C0861ab.m5530b("NuanceDictionary", "Adding substitution: " + strM4863a);
                arrayList.add(C0860aa.m5514d() ? 0 : 1, new SuggestedWords.SuggestedWordInfo(strM4863a, arrayList.size(), 7, DICTIONARY_APPLICATION_DEFINED, -1, Integer.MAX_VALUE, null));
                return true;
            }
        } catch (SecurityException e) {
            if (e.getMessage().contains("android.permission.READ_SMS") && !C0721c.m4832b(this.f3807i, "android.permission.READ_PHONE_STATE") && this.f3808j) {
                C0861ab.m5532c("NuanceDictionary", "Word substitution failed permissions check for " + strM4360m);
                m4873f();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private String m4863a(String str, C0624a.b bVar, Locale locale) {
        C0624a c0624aM3831b = C0624a.m3831b();
        String strM3845a = c0624aM3831b.m3845a(str, bVar, locale);
        if (str.length() <= 0 || !Pattern.matches("\\p{Punct}", str.substring(str.length() - 1))) {
            return strM3845a;
        }
        String strSubstring = str.substring(0, str.length() - 1);
        if (strSubstring.length() <= 0) {
            return strM3845a;
        }
        String strM3845a2 = c0624aM3831b.m3845a(strSubstring, bVar, locale);
        if (strSubstring.equals(strM3845a)) {
            return strM3845a;
        }
        return strM3845a2 + str.substring(str.length() - 1);
    }

    /* JADX INFO: renamed from: f */
    private void m4873f() {
        C0720b.m4823a(this.f3807i).m4825a(new C0720b.a() { // from class: com.blackberry.inputmethod.core.r.1
            @Override // com.blackberry.inputmethod.core.permissions.C0720b.a
            /* JADX INFO: renamed from: a */
            public void mo4820a(boolean z, boolean z2) {
                NuanceDictionary.this.f3808j = z2;
                if (NuanceDictionary.this.f3808j) {
                    new C0719a(NuanceDictionary.this.f3807i, new C0719a.b() { // from class: com.blackberry.inputmethod.core.r.1.1
                        @Override // com.blackberry.inputmethod.core.permissions.C0719a.b
                        /* JADX INFO: renamed from: a */
                        public void mo3865a(String str, C0719a.c cVar) {
                            NuanceDictionary.this.f3808j = cVar == C0719a.c.PERMISSION_GRANTED;
                        }
                    }).m4819a("android.permission.READ_PHONE_STATE", NuanceDictionary.this.f3807i.getString(R.string.mynumber_permission_rationale));
                }
            }
        }, null, "android.permission.READ_PHONE_STATE");
    }

    @Override // com.blackberry.inputmethod.core.Dictionary
    /* JADX INFO: renamed from: b */
    public boolean mo4203b(String str) {
        return this.f3806h.isSpellingCorrect(str);
    }

    @Override // com.blackberry.inputmethod.core.Dictionary
    /* JADX INFO: renamed from: c */
    public String mo4204c(String str) {
        return this.f3806h.isCurrLocaleChinese() ? "" : String.valueOf(this.f3806h.getDefaultWordSeparator());
    }

    @Override // com.blackberry.inputmethod.core.Dictionary
    /* JADX INFO: renamed from: a */
    public boolean mo4200a(String str, int i, String str2, String str3) {
        if (str == null || str2 == null || str3 == null || str.isEmpty() || str2.isEmpty() || str3.isEmpty()) {
            return false;
        }
        return this.f3806h.wordChanged(str, i, str2, str3);
    }

    @Override // com.blackberry.inputmethod.core.Dictionary
    /* JADX INFO: renamed from: a */
    public boolean mo4201a(Set<Locale> set) {
        super.mo4201a(set);
        this.f3805g.addAll(set);
        return m4869c();
    }

    @Override // com.blackberry.inputmethod.core.Dictionary
    /* JADX INFO: renamed from: a */
    public void mo4198a(boolean z) {
        super.mo4198a(z);
    }
}
