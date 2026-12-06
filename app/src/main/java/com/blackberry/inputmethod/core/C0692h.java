package com.blackberry.inputmethod.core;

import android.content.Context;
import android.util.Log;
import com.blackberry.inputmethod.core.settings.SettingsValuesForSuggestion;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0692h {

    /* JADX INFO: renamed from: a */
    private static final String f3617a = "h";

    private C0692h() {
    }

    /* JADX INFO: renamed from: a */
    public static Dictionary m4661a(Context context, Locale locale, boolean z) {
        NuanceDictionary nuanceDictionary = null;
        if (locale != null) {
            try {
                if (!z) {
                    nuanceDictionary = new NuanceDictionary(C0732s.m4875a(), context, locale);
                } else {
                    nuanceDictionary = new NuanceDictionary(C0732s.m4877c(), context, locale);
                }
            } catch (IllegalStateException unused) {
                Log.e(f3617a, "Swiftkey license expired.");
            }
        } else {
            Log.e(f3617a, "No locale defined for dictionary");
        }
        return nuanceDictionary == null ? new Dictionary("main") { // from class: com.blackberry.inputmethod.core.h.1
            @Override // com.blackberry.inputmethod.core.Dictionary
            /* JADX INFO: renamed from: b */
            public boolean mo4203b(String str) {
                return false;
            }

            @Override // com.blackberry.inputmethod.core.Dictionary
            /* JADX INFO: renamed from: a */
            public ArrayList<SuggestedWords.SuggestedWordInfo> mo4196a(WordComposer wordComposer, PrevWordsInfo prevWordsInfo, SettingsValuesForSuggestion settingsValuesForSuggestion, int i) {
                return new ArrayList<>();
            }
        } : nuanceDictionary;
    }

    /* JADX INFO: renamed from: a */
    public static Dictionary m4660a(Context context, Locale locale) {
        return m4661a(context, locale, false);
    }
}
