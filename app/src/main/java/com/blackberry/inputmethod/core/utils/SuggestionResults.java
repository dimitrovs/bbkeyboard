package com.blackberry.inputmethod.core.utils;

import com.blackberry.inputmethod.core.SuggestedWords;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.an */
/* JADX INFO: loaded from: classes.dex */
public final class SuggestionResults {

    /* JADX INFO: renamed from: a */
    public final Locale mLocale;

    /* JADX INFO: renamed from: c */
    public final boolean mIsBeginningOfSentence;

    /* JADX INFO: renamed from: e */
    private int mCapacity;

    /* JADX INFO: renamed from: b */
    public final ArrayList<SuggestedWords.SuggestedWordInfo> mRawSuggestions = null;

    /* JADX INFO: renamed from: d */
    private ArrayList<SuggestedWords.SuggestedWordInfo> f4513d = new ArrayList<>();

    public SuggestionResults(Locale locale, int i, boolean z) {
        this.mLocale = locale;
        this.mCapacity = i;
        this.mIsBeginningOfSentence = z;
    }

    /* JADX INFO: renamed from: a */
    public ArrayList<SuggestedWords.SuggestedWordInfo> m5639a() {
        return this.f4513d;
    }

    /* JADX INFO: renamed from: a */
    public void m5640a(ArrayList<SuggestedWords.SuggestedWordInfo> arrayList) {
        int size = arrayList.size();
        int i = this.mCapacity;
        if (size <= i) {
            this.f4513d.addAll(arrayList);
        } else {
            this.f4513d.addAll(arrayList.subList(0, i));
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m5641b() {
        ArrayList<SuggestedWords.SuggestedWordInfo> arrayList = this.f4513d;
        return arrayList == null || arrayList.size() == 0;
    }

    /* JADX INFO: renamed from: c */
    public SuggestedWords.SuggestedWordInfo m5642c() {
        if (this.f4513d.size() > 0) {
            return this.f4513d.get(0);
        }
        return null;
    }
}
