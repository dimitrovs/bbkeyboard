package com.blackberry.inputmethod.core;

import android.text.TextUtils;
import android.view.inputmethod.CompletionInfo;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import com.blackberry.inputmethod.core.utils.C0860aa;
import com.blackberry.inputmethod.core.utils.StringUtils;
import com.blackberry.nuanceshim.WordInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.ac */
/* JADX INFO: loaded from: classes.dex */
public class SuggestedWords {

    /* JADX INFO: renamed from: b */
    public final String mTypedWord;

    /* JADX INFO: renamed from: c */
    public final boolean mTypedWordValid;

    /* JADX INFO: renamed from: d */
    public final boolean mWillAutoCorrect;

    /* JADX INFO: renamed from: e */
    public final boolean mIsObsoleteSuggestions;

    /* JADX INFO: renamed from: f */
    public final int mInputStyle;

    /* JADX INFO: renamed from: g */
    public final int mSequenceNumber;

    /* JADX INFO: renamed from: h */
    protected final ArrayList<SuggestedWordInfo> mSuggestedWordInfoList;

    /* JADX INFO: renamed from: i */
    public final ArrayList<SuggestedWordInfo> mRawSuggestions;

    /* JADX INFO: renamed from: j */
    static final /* synthetic */ boolean f3384j = !SuggestedWords.class.desiredAssertionStatus();

    /* JADX INFO: renamed from: k */
    private static final ArrayList<SuggestedWordInfo> f3385k = new ArrayList<>(0);

    /* JADX INFO: renamed from: a */
    public static final SuggestedWords EMPTY = new SuggestedWords(f3385k, null, false, false, false, 0);

    /* JADX INFO: renamed from: e */
    private static boolean isPrediction(int i) {
        return 6 == i || 7 == i;
    }

    /* JADX INFO: renamed from: a */
    public boolean isPunctuationSuggestions() {
        return false;
    }

    /* JADX INFO: renamed from: d */
    public String m4290d(int i) {
        return null;
    }

    public SuggestedWords(ArrayList<SuggestedWordInfo> arrayList, ArrayList<SuggestedWordInfo> arrayList2, boolean z, boolean z2, boolean z3, int i) {
        this(arrayList, arrayList2, z, z2, z3, i, -1);
    }

    public SuggestedWords(ArrayList<SuggestedWordInfo> arrayList, ArrayList<SuggestedWordInfo> arrayList2, boolean z, boolean z2, boolean z3, int i, int i2) {
        this(arrayList, arrayList2, (arrayList.isEmpty() || isPrediction(i)) ? null : arrayList.get(0).mWord, z, z2, z3, i, i2);
    }

    public SuggestedWords(ArrayList<SuggestedWordInfo> arrayList, ArrayList<SuggestedWordInfo> arrayList2, String str, boolean z, boolean z2, boolean z3, int i, int i2) {
        this.mSuggestedWordInfoList = arrayList;
        this.mRawSuggestions = arrayList2;
        this.mTypedWordValid = z;
        this.mWillAutoCorrect = z2;
        this.mIsObsoleteSuggestions = z3;
        this.mInputStyle = i;
        this.mSequenceNumber = i2;
        this.mTypedWord = str;
    }

    /* JADX INFO: renamed from: b */
    public boolean m4287b() {
        return this.mSuggestedWordInfoList.isEmpty();
    }

    /* JADX INFO: renamed from: c */
    public int size() {
        return this.mSuggestedWordInfoList.size();
    }

    /* JADX INFO: renamed from: a */
    public String mo4284a(int i) {
        return this.mSuggestedWordInfoList.get(i).mWord;
    }

    /* JADX INFO: renamed from: b */
    public String mo4286b(int i) {
        return this.mSuggestedWordInfoList.get(i).mWord;
    }

    /* JADX INFO: renamed from: c */
    public SuggestedWordInfo getInfo(int i) {
        return this.mSuggestedWordInfoList.get(i);
    }

    public String toString() {
        return "SuggestedWords: mTypedWordValid=" + this.mTypedWordValid + " mWillAutoCorrect=" + this.mWillAutoCorrect + " mInputStyle=" + this.mInputStyle + " words=" + Arrays.toString(this.mSuggestedWordInfoList.toArray());
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList<SuggestedWordInfo> getFromApplicationSpecifiedCompletions(CompletionInfo[] completionInfoArr) {
        ArrayList<SuggestedWordInfo> arrayList = new ArrayList<>();
        for (CompletionInfo completionInfo : completionInfoArr) {
            if (completionInfo != null && completionInfo.getText() != null) {
                arrayList.add(new SuggestedWordInfo(completionInfo));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList<SuggestedWordInfo> getTypedWordAndPreviousSuggestions(String str, SuggestedWords suggestedWords) {
        ArrayList<SuggestedWordInfo> arrayList = new ArrayList<>();
        HashSet hashSet = new HashSet();
        arrayList.add(new SuggestedWordInfo(str, Integer.MAX_VALUE, 0, Dictionary.DICTIONARY_USER_TYPED, -1, -1, null));
        hashSet.add(str.toString());
        int size = suggestedWords.size();
        for (int i = 1; i < size; i++) {
            SuggestedWordInfo info = suggestedWords.getInfo(i);
            String str2 = info.mWord;
            if (!hashSet.contains(str2)) {
                arrayList.add(info);
                hashSet.add(str2);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.ac$a */
    public static class SuggestedWordInfo {

        /* JADX INFO: renamed from: a */
        public final String mWord;

        /* JADX INFO: renamed from: b */
        public final CompletionInfo mApplicationSpecifiedCompletionInfo;

        /* JADX INFO: renamed from: c */
        public final int mScore;

        /* JADX INFO: renamed from: d */
        public final int mKindAndFlags;

        /* JADX INFO: renamed from: e */
        public final int mCodePointCount;

        /* JADX INFO: renamed from: f */
        public final Dictionary mSourceDict;

        /* JADX INFO: renamed from: g */
        public final int mIndexOfTouchPointOfSecondWord;

        /* JADX INFO: renamed from: h */
        public final int mAutoCommitFirstWordConfidence;

        /* JADX INFO: renamed from: i */
        public WordInfo f3402i;

        /* JADX INFO: renamed from: j */
        private String mDebugString;

        public SuggestedWordInfo(String str, int i, int i2, Dictionary dictionary, int i3, int i4, WordInfo wordInfo) {
            this.mDebugString = "";
            this.mWord = str;
            this.mApplicationSpecifiedCompletionInfo = null;
            this.mScore = i;
            this.mKindAndFlags = i2;
            this.mSourceDict = dictionary;
            this.mCodePointCount = StringUtils.m5461a(this.mWord);
            this.mIndexOfTouchPointOfSecondWord = i3;
            this.mAutoCommitFirstWordConfidence = i4;
            this.f3402i = wordInfo;
        }

        public SuggestedWordInfo(CompletionInfo completionInfo) {
            this.mDebugString = "";
            this.mWord = completionInfo.getText().toString();
            this.mApplicationSpecifiedCompletionInfo = completionInfo;
            this.mScore = Integer.MAX_VALUE;
            this.mKindAndFlags = 6;
            this.mSourceDict = Dictionary.DICTIONARY_APPLICATION_DEFINED;
            this.mCodePointCount = StringUtils.m5461a(this.mWord);
            this.mIndexOfTouchPointOfSecondWord = -1;
            this.mAutoCommitFirstWordConfidence = -1;
            this.f3402i = null;
        }

        /* JADX INFO: renamed from: a */
        public int getKind() {
            return this.mKindAndFlags & 255;
        }

        /* JADX INFO: renamed from: a */
        public boolean isKindOf(int i) {
            return getKind() == i;
        }

        /* JADX INFO: renamed from: b */
        public boolean m4298b() {
            return (this.mKindAndFlags & 536870912) != 0;
        }

        /* JADX INFO: renamed from: c */
        public boolean m4299c() {
            return (this.mKindAndFlags & 268435456) != 0;
        }

        public String toString() {
            if (TextUtils.isEmpty(this.mDebugString)) {
                return this.mWord;
            }
            return this.mWord + " (" + this.mDebugString + ")";
        }

        /* JADX INFO: renamed from: a */
        public static void m4294a(String str, ArrayList<SuggestedWordInfo> arrayList) {
            if (arrayList.isEmpty()) {
                return;
            }
            if (!TextUtils.isEmpty(str)) {
                m4295a(str, arrayList, -1, false);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                m4295a(arrayList.get(i).mWord, arrayList, i, false);
            }
        }

        /* JADX INFO: renamed from: a */
        private static boolean m4295a(String str, ArrayList<SuggestedWordInfo> arrayList, int i, boolean z) {
            int i2 = i + 1;
            boolean z2 = false;
            while (i2 < arrayList.size()) {
                SuggestedWordInfo suggestedWordInfo = arrayList.get(i2);
                if (str.equals(suggestedWordInfo.mWord) || (z && str.equalsIgnoreCase(suggestedWordInfo.mWord))) {
                    arrayList.remove(i2);
                    i2--;
                    z2 = true;
                }
                i2++;
            }
            return z2;
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m4291d() {
        return isPrediction(this.mInputStyle);
    }

    /* JADX INFO: renamed from: e */
    SuggestedWords m4292e() {
        ArrayList arrayList = new ArrayList();
        for (SuggestedWordInfo suggestedWordInfo : this.mSuggestedWordInfoList) {
            if (!this.mTypedWordValid || this.mWillAutoCorrect || !suggestedWordInfo.isKindOf(0)) {
                arrayList.add(suggestedWordInfo);
            }
        }
        return new SuggestedWords(arrayList, null, this.mTypedWord, this.mTypedWordValid, this.mWillAutoCorrect, this.mIsObsoleteSuggestions, 5, -1);
    }

    /* JADX INFO: renamed from: f */
    public SuggestedWords m4293f() {
        ArrayList arrayList = new ArrayList();
        String str = null;
        for (int i = 0; i < this.mSuggestedWordInfoList.size(); i++) {
            SuggestedWordInfo suggestedWordInfo = this.mSuggestedWordInfoList.get(i);
            if (!suggestedWordInfo.isKindOf(0)) {
                arrayList.add(suggestedWordInfo);
            } else {
                if (!f3384j && str != null) {
                    throw new AssertionError();
                }
                str = suggestedWordInfo.mWord;
            }
        }
        return new SuggestedWords(arrayList, null, str, true, false, this.mIsObsoleteSuggestions, 5, -1);
    }

    @UsedForTesting
    public SuggestedWordInfo getTypedWordInfoOrNull() {
        if (size() <= 0) {
            return null;
        }
        SuggestedWordInfo info = getInfo(0);
        if (info.getKind() == 0) {
            return info;
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static int m4282g() {
        return (C0860aa.m5508a() || C0860aa.m5514d()) ? 150 : 18;
    }

    /* JADX INFO: renamed from: a */
    public static SuggestedWordInfo m4278a(SuggestedWords suggestedWords, String str) {
        for (SuggestedWordInfo suggestedWordInfo : suggestedWords.mSuggestedWordInfoList) {
            if (suggestedWordInfo.f3402i != null && StringUtils.m5471a(suggestedWordInfo.f3402i.word, str, SubtypeSwitcher.getInstance().getCurrentSubtypeLocale())) {
                return suggestedWordInfo;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static int m4283h() {
        return !C0860aa.m5514d() ? 1 : 0;
    }
}
