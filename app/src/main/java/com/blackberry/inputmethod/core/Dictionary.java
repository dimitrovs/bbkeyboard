package com.blackberry.inputmethod.core;

import com.blackberry.inputmethod.core.settings.SettingsValuesForSuggestion;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class Dictionary {

    /* JADX INFO: renamed from: a */
    public static final Dictionary DICTIONARY_USER_TYPED;

    /* JADX INFO: renamed from: b */
    public static final Dictionary DICTIONARY_APPLICATION_DEFINED;

    /* JADX INFO: renamed from: c */
    public static final Dictionary DICTIONARY_HARDCODED;

    /* JADX INFO: renamed from: d */
    public static final Dictionary DICTIONARY_RESUMED;

    /* JADX INFO: renamed from: e */
    public final String mDictType;

    /* JADX INFO: renamed from: a */
    public abstract ArrayList<SuggestedWords.SuggestedWordInfo> mo4196a(WordComposer wordComposer, PrevWordsInfo prevWordsInfo, SettingsValuesForSuggestion settingsValuesForSuggestion, int i);

    /* JADX INFO: renamed from: a */
    public void close() {
    }

    /* JADX INFO: renamed from: a */
    public void mo4198a(boolean z) {
    }

    /* JADX INFO: renamed from: a */
    public boolean mo4200a(String str, int i, String str2, String str3) {
        return false;
    }

    /* JADX INFO: renamed from: a */
    public boolean mo4201a(Set<Locale> set) {
        return false;
    }

    /* JADX INFO: renamed from: b */
    public boolean isInitialized() {
        return true;
    }

    /* JADX INFO: renamed from: b */
    public abstract boolean mo4203b(String str);

    /* JADX INFO: renamed from: c */
    public String mo4204c(String str) {
        return "";
    }

    static {
        DICTIONARY_USER_TYPED = new C0654a("user_typed");
        DICTIONARY_APPLICATION_DEFINED = new C0654a("application_defined");
        DICTIONARY_HARDCODED = new C0654a("hardcoded");
        DICTIONARY_RESUMED = new C0654a("resumed");
    }

    public Dictionary(String str) {
        this.mDictType = str;
    }

    /* JADX INFO: renamed from: a */
    public boolean m4199a(String str) {
        return mo4203b(str);
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.Dictionary$a */
    private static final class C0654a extends Dictionary {
        @Override // com.blackberry.inputmethod.core.Dictionary
        /* JADX INFO: renamed from: a */
        public ArrayList<SuggestedWords.SuggestedWordInfo> mo4196a(WordComposer wordComposer, PrevWordsInfo prevWordsInfo, SettingsValuesForSuggestion settingsValuesForSuggestion, int i) {
            return null;
        }

        @Override // com.blackberry.inputmethod.core.Dictionary
        /* JADX INFO: renamed from: b */
        public boolean mo4203b(String str) {
            return false;
        }

        private C0654a(String str) {
            super(str);
        }
    }
}
