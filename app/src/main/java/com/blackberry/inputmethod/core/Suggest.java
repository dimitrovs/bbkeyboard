package com.blackberry.inputmethod.core;

import android.content.Context;
import android.text.TextUtils;
import com.blackberry.inputmethod.core.settings.SettingsValuesForSuggestion;
import com.blackberry.inputmethod.core.utils.C0884d;
import com.blackberry.inputmethod.core.utils.StringUtils;
import com.blackberry.inputmethod.core.utils.SuggestionResults;
import com.blackberry.inputmethod.keyboard.ProximityInfo;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.ab */
/* JADX INFO: loaded from: classes.dex */
public final class Suggest {

    /* JADX INFO: renamed from: a */
    public static final String TAG = "ab";

    /* JADX INFO: renamed from: b */
    private final DictionaryFacilitator mDictionaryFacilitator;

    /* JADX INFO: renamed from: c */
    private int f3379c;

    /* JADX INFO: renamed from: d */
    private int f3380d;

    /* JADX INFO: renamed from: e */
    private volatile boolean f3381e = false;

    /* JADX INFO: renamed from: f */
    private volatile boolean f3382f = false;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.ab$a */
    public interface OnGetSuggestedWordsCallback {
        /* JADX INFO: renamed from: a */
        void onGetSuggestedWords(SuggestedWords suggestedWords);
    }

    public Suggest(DictionaryFacilitator dictionaryFacilitator) {
        this.mDictionaryFacilitator = dictionaryFacilitator;
    }

    /* JADX INFO: renamed from: a */
    public Locale getLocale() {
        return this.mDictionaryFacilitator.getLocale();
    }

    /* JADX INFO: renamed from: a */
    public void m4272a(int i) {
        this.f3379c = i;
    }

    /* JADX INFO: renamed from: b */
    public void m4275b(int i) {
        this.f3380d = i;
    }

    /* JADX INFO: renamed from: a */
    public void m4274a(boolean z) {
        this.f3381e = z;
    }

    /* JADX INFO: renamed from: b */
    public void m4276b(boolean z) {
        this.f3382f = z;
    }

    /* JADX INFO: renamed from: a */
    public void m4273a(Context context, WordComposer wordComposer, PrevWordsInfo prevWordsInfo, ProximityInfo proximityInfo, SettingsValuesForSuggestion settingsValuesForSuggestion, boolean z, int i, int i2, OnGetSuggestedWordsCallback onGetSuggestedWordsCallback) {
        if (wordComposer.getIsBatchMode()) {
            getSuggestedWordsForBatchInput(wordComposer, prevWordsInfo, proximityInfo, settingsValuesForSuggestion, i, i2, onGetSuggestedWordsCallback);
        } else {
            m4268a(context, wordComposer, prevWordsInfo, proximityInfo, settingsValuesForSuggestion, i, z, i2, onGetSuggestedWordsCallback);
        }
    }

    /* JADX INFO: renamed from: a */
    private static ArrayList<SuggestedWords.SuggestedWordInfo> getTransformedSuggestedWordInfoList(WordComposer wordComposer, SuggestionResults suggestionResults, int i) {
        boolean zM4363p = wordComposer.m4363p();
        boolean zM4362o = wordComposer.m4362o();
        ArrayList<SuggestedWords.SuggestedWordInfo> arrayListM5639a = suggestionResults.m5639a();
        int size = arrayListM5639a.size();
        if (zM4362o || zM4363p || i != 0) {
            for (int i2 = 0; i2 < size; i2++) {
                arrayListM5639a.set(i2, getTransformedSuggestedWordInfo(arrayListM5639a.get(i2), suggestionResults.mLocale, zM4363p, zM4362o, i));
            }
        }
        return arrayListM5639a;
    }

    /* JADX INFO: renamed from: a */
    private void m4268a(Context context, WordComposer wordComposer, PrevWordsInfo prevWordsInfo, ProximityInfo proximityInfo, SettingsValuesForSuggestion settingsValuesForSuggestion, int i, boolean z, int i2, OnGetSuggestedWordsCallback onGetSuggestedWordsCallback) {
        boolean zM4874a;
        int i3;
        int trailingSingleQuotesCount = StringUtils.getTrailingSingleQuotesCount((CharSequence) wordComposer.m4360m());
        SuggestionResults suggestionResults = this.mDictionaryFacilitator.getSuggestionResults(wordComposer, prevWordsInfo, proximityInfo, settingsValuesForSuggestion, 0);
        ArrayList<SuggestedWords.SuggestedWordInfo> transformedSuggestedWordInfoList = getTransformedSuggestedWordInfoList(wordComposer, suggestionResults, trailingSingleQuotesCount);
        boolean z2 = !wordComposer.m4354g();
        boolean zM4270a = m4270a(wordComposer, transformedSuggestedWordInfoList);
        boolean z3 = (!z || !zM4270a || z2 || suggestionResults.m5641b() || wordComposer.m4366s() || wordComposer.m4365r() || wordComposer.getIsResumed() || !this.mDictionaryFacilitator.m4654d() || suggestionResults.m5642c().isKindOf(7)) ? false : zM4270a;
        if (this.f3382f || !this.mDictionaryFacilitator.m4654d()) {
            zM4874a = z3;
        } else {
            Dictionary dictionaryM4653c = this.mDictionaryFacilitator.m4653c();
            if (dictionaryM4653c instanceof NuanceDictionary) {
                zM4874a = ((NuanceDictionary) dictionaryM4653c).m4874a(wordComposer, transformedSuggestedWordInfoList, suggestionResults) | z3;
            } else {
                zM4874a = z3;
            }
        }
        if (z2) {
            i3 = suggestionResults.mIsBeginningOfSentence ? 7 : 6;
        } else {
            i3 = i;
        }
        onGetSuggestedWordsCallback.onGetSuggestedWords(new SuggestedWords(transformedSuggestedWordInfoList, suggestionResults.mRawSuggestions, (z2 || zM4270a) ? false : true, zM4874a, false, i3, i2));
    }

    /* JADX INFO: renamed from: a */
    private void getSuggestedWordsForBatchInput(WordComposer wordComposer, PrevWordsInfo prevWordsInfo, ProximityInfo proximityInfo, SettingsValuesForSuggestion settingsValuesForSuggestion, int i, int i2, OnGetSuggestedWordsCallback onGetSuggestedWordsCallback) {
        SuggestionResults suggestionResults = this.mDictionaryFacilitator.getSuggestionResults(wordComposer, prevWordsInfo, proximityInfo, settingsValuesForSuggestion, 1);
        ArrayList<SuggestedWords.SuggestedWordInfo> arrayListM5639a = suggestionResults.m5639a();
        int size = arrayListM5639a.size();
        boolean z = wordComposer.m4364q() || (wordComposer.m4360m().length() > 0 && Character.isUpperCase(wordComposer.m4360m().codePointAt(0)));
        boolean zM4363p = wordComposer.m4363p();
        if (z || zM4363p) {
            for (int i3 = 0; i3 < size; i3++) {
                arrayListM5639a.set(i3, getTransformedSuggestedWordInfo(arrayListM5639a.get(i3), suggestionResults.mLocale, zM4363p, z, 0));
            }
        }
        if (arrayListM5639a.size() > 1 && TextUtils.equals(arrayListM5639a.get(0).mWord, wordComposer.getRejectedBatchModeSuggestion())) {
            arrayListM5639a.add(1, arrayListM5639a.remove(0));
        }
        SuggestedWords.SuggestedWordInfo.m4294a(null, arrayListM5639a);
        for (int size2 = arrayListM5639a.size() - 1; size2 >= 0; size2--) {
            if (arrayListM5639a.get(size2).mScore < -2000000000) {
                arrayListM5639a.remove(size2);
            }
        }
        onGetSuggestedWordsCallback.onGetSuggestedWords(new SuggestedWords(arrayListM5639a, suggestionResults.mRawSuggestions, true, false, false, i, i2));
    }

    /* JADX INFO: renamed from: a */
    static SuggestedWords.SuggestedWordInfo getTransformedSuggestedWordInfo(SuggestedWords.SuggestedWordInfo suggestedWordInfo, Locale locale, boolean z, boolean z2, int i) {
        StringBuilder sb = new StringBuilder(suggestedWordInfo.mWord.length());
        if (z) {
            sb.append(suggestedWordInfo.mWord.toUpperCase(locale));
        } else if (z2) {
            sb.append(StringUtils.m5464a(suggestedWordInfo.mWord, locale));
        } else {
            sb.append(suggestedWordInfo.mWord);
        }
        for (int i2 = (i - (-1 == suggestedWordInfo.mWord.indexOf(39) ? 0 : 1)) - 1; i2 >= 0; i2--) {
            sb.appendCodePoint(39);
        }
        return new SuggestedWords.SuggestedWordInfo(sb.toString(), suggestedWordInfo.mScore, suggestedWordInfo.mKindAndFlags, suggestedWordInfo.mSourceDict, suggestedWordInfo.mIndexOfTouchPointOfSecondWord, suggestedWordInfo.mAutoCommitFirstWordConfidence, suggestedWordInfo.f3402i);
    }

    /* JADX INFO: renamed from: a */
    private boolean m4270a(WordComposer wordComposer, ArrayList<SuggestedWords.SuggestedWordInfo> arrayList) {
        boolean z;
        if (arrayList.size() <= 1 || this.f3381e) {
            return false;
        }
        String strM4360m = wordComposer.m4360m();
        int trailingSingleQuotesCount = StringUtils.getTrailingSingleQuotesCount((CharSequence) strM4360m);
        int length = (trailingSingleQuotesCount > 0 ? strM4360m.substring(0, strM4360m.length() - trailingSingleQuotesCount) : strM4360m).length();
        if (length <= 1) {
            if (length == 1) {
                return C0884d.m5677a(arrayList.get(1), strM4360m);
            }
            return false;
        }
        SuggestedWords.SuggestedWordInfo suggestedWordInfo = arrayList.get(1);
        if (!suggestedWordInfo.isKindOf(2)) {
            z = false;
        } else if (this.f3380d == 0) {
            z = length > 3 && this.f3379c == 3;
        } else {
            z = length > 3 || this.f3379c == 3;
        }
        boolean z2 = (!(z || suggestedWordInfo.isKindOf(1) || suggestedWordInfo.isKindOf(3)) || StringUtils.m5488e((CharSequence) suggestedWordInfo.mWord) || StringUtils.m5486d((CharSequence) suggestedWordInfo.mWord)) ? false : true;
        if (wordComposer.m4370w() || wordComposer.m4371x() || strM4360m.equals(suggestedWordInfo.mWord)) {
            return false;
        }
        return z2;
    }
}
