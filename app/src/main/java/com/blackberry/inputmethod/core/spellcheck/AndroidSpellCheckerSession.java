package com.blackberry.inputmethod.core.spellcheck;

import android.content.res.Resources;
import android.os.Binder;
import android.text.TextUtils;
import android.view.textservice.SentenceSuggestionsInfo;
import android.view.textservice.SuggestionsInfo;
import android.view.textservice.TextInfo;
import com.blackberry.basl.SentenceTextInfoParams;
import com.blackberry.basl.SentenceWordItem;
import com.blackberry.inputmethod.compat.TextInfoCompatUtils;
import com.blackberry.inputmethod.core.PrevWordsInfo;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.core.utils.StringUtils;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.spellcheck.a */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidSpellCheckerSession extends AndroidWordLevelSpellCheckerSession {

    /* JADX INFO: renamed from: c */
    private final Resources mResources;

    /* JADX INFO: renamed from: d */
    private SentenceLevelAdapter mSentenceLevelAdapter;

    public AndroidSpellCheckerSession(AndroidSpellCheckerService androidSpellCheckerService) {
        super(androidSpellCheckerService);
        this.mResources = androidSpellCheckerService.getResources();
    }

    /* JADX INFO: renamed from: a */
    private SentenceSuggestionsInfo fixWronglyInvalidatedWordWithSingleQuote(TextInfo textInfo, SentenceSuggestionsInfo sentenceSuggestionsInfo) {
        CharSequence[] charSequenceArrSplit;
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence charSequenceOrString = TextInfoCompatUtils.getCharSequenceOrString(textInfo);
        if (!charSequenceOrString.toString().contains("'")) {
            return null;
        }
        int suggestionsCount = sentenceSuggestionsInfo.getSuggestionsCount();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        CharSequence charSequence3 = null;
        int i = 0;
        while (i < suggestionsCount) {
            SuggestionsInfo suggestionsInfoAt = sentenceSuggestionsInfo.getSuggestionsInfoAt(i);
            if ((suggestionsInfoAt.getSuggestionsAttributes() & 1) == 0) {
                charSequence = charSequenceOrString;
            } else {
                int offsetAt = sentenceSuggestionsInfo.getOffsetAt(i);
                CharSequence charSequenceSubSequence = charSequenceOrString.subSequence(offsetAt, sentenceSuggestionsInfo.getLengthAt(i) + offsetAt);
                PrevWordsInfo prevWordsInfo = new PrevWordsInfo(new PrevWordsInfo.WordInfo(charSequence3));
                if (charSequenceSubSequence.toString().contains("'") && (charSequenceArrSplit = StringUtils.split(charSequenceSubSequence, "'", true)) != null && charSequenceArrSplit.length > 1) {
                    int length = charSequenceArrSplit.length;
                    int i2 = 0;
                    while (i2 < length) {
                        CharSequence charSequence4 = charSequenceArrSplit[i2];
                        if (TextUtils.isEmpty(charSequence4)) {
                            charSequence2 = charSequenceOrString;
                            suggestionsInfoAt = suggestionsInfoAt;
                        } else {
                            charSequence2 = charSequenceOrString;
                            if (this.f4228b.m5244a(charSequence4.toString(), prevWordsInfo) == null) {
                                suggestionsInfoAt = suggestionsInfoAt;
                            } else {
                                int length2 = charSequence4.length();
                                SuggestionsInfo suggestionsInfo = new SuggestionsInfo(0, EMPTY_STRING_ARRAY);
                                suggestionsInfo.setCookieAndSequence(suggestionsInfoAt.getCookie(), suggestionsInfoAt.getSequence());
                                if (C0861ab.m5529a("BlackBerrySpellChecker", 3)) {
                                    C0861ab.m5530b("BlackBerrySpellChecker", "Override and remove old span over: " + ((Object) charSequence4) + ", " + offsetAt + "," + length2);
                                }
                                arrayList.add(Integer.valueOf(offsetAt));
                                arrayList2.add(Integer.valueOf(length2));
                                arrayList3.add(suggestionsInfo);
                            }
                        }
                        i2++;
                        charSequenceOrString = charSequence2;
                        charSequenceArrSplit = charSequenceArrSplit;
                        length = length;
                        suggestionsInfoAt = suggestionsInfoAt;
                    }
                    charSequence = charSequenceOrString;
                } else {
                    charSequence = charSequenceOrString;
                }
                charSequence3 = charSequenceSubSequence;
            }
            i++;
            charSequenceOrString = charSequence;
        }
        int size = arrayList.size();
        if (size <= 0) {
            return null;
        }
        int i3 = size + suggestionsCount;
        int[] iArr = new int[i3];
        int[] iArr2 = new int[i3];
        SuggestionsInfo[] suggestionsInfoArr = new SuggestionsInfo[i3];
        int i4 = 0;
        while (i4 < suggestionsCount) {
            iArr[i4] = sentenceSuggestionsInfo.getOffsetAt(i4);
            iArr2[i4] = sentenceSuggestionsInfo.getLengthAt(i4);
            suggestionsInfoArr[i4] = sentenceSuggestionsInfo.getSuggestionsInfoAt(i4);
            i4++;
        }
        while (i4 < i3) {
            int i5 = i4 - suggestionsCount;
            iArr[i4] = ((Integer) arrayList.get(i5)).intValue();
            iArr2[i4] = ((Integer) arrayList2.get(i5)).intValue();
            suggestionsInfoArr[i4] = (SuggestionsInfo) arrayList3.get(i5);
            i4++;
        }
        return new SentenceSuggestionsInfo(suggestionsInfoArr, iArr, iArr2);
    }

    @Override // android.service.textservice.SpellCheckerService.Session
    public SentenceSuggestionsInfo[] onGetSentenceSuggestionsMultiple(TextInfo[] textInfoArr, int i) {
        if (i == 0) {
            i = 5;
        }
        int length = textInfoArr.length;
        if (!m5242a()) {
            return new SentenceSuggestionsInfo[length];
        }
        SentenceSuggestionsInfo[] sentenceSuggestionsInfoArrSplitAndSuggest = splitAndSuggest(textInfoArr, i);
        if (sentenceSuggestionsInfoArrSplitAndSuggest == null || sentenceSuggestionsInfoArrSplitAndSuggest.length != textInfoArr.length) {
            return new SentenceSuggestionsInfo[length];
        }
        for (int i2 = 0; i2 < sentenceSuggestionsInfoArrSplitAndSuggest.length; i2++) {
            SentenceSuggestionsInfo sentenceSuggestionsInfoFixWronglyInvalidatedWordWithSingleQuote = fixWronglyInvalidatedWordWithSingleQuote(textInfoArr[i2], sentenceSuggestionsInfoArrSplitAndSuggest[i2]);
            if (sentenceSuggestionsInfoFixWronglyInvalidatedWordWithSingleQuote != null) {
                sentenceSuggestionsInfoArrSplitAndSuggest[i2] = sentenceSuggestionsInfoFixWronglyInvalidatedWordWithSingleQuote;
            }
        }
        return sentenceSuggestionsInfoArrSplitAndSuggest;
    }

    /* JADX INFO: renamed from: a */
    private SentenceSuggestionsInfo[] splitAndSuggest(TextInfo[] textInfoArr, int i) {
        SentenceLevelAdapter sentenceLevelAdapter;
        if (textInfoArr == null || textInfoArr.length == 0) {
            return SentenceLevelAdapter.getEmptySentenceSuggestionsInfo();
        }
        synchronized (this) {
            sentenceLevelAdapter = this.mSentenceLevelAdapter;
            if (sentenceLevelAdapter == null) {
                String locale = getLocale();
                if (!TextUtils.isEmpty(locale)) {
                    sentenceLevelAdapter = new SentenceLevelAdapter(this.mResources, new Locale(locale));
                    this.mSentenceLevelAdapter = sentenceLevelAdapter;
                }
            }
        }
        if (sentenceLevelAdapter == null) {
            return SentenceLevelAdapter.getEmptySentenceSuggestionsInfo();
        }
        int length = textInfoArr.length;
        SentenceSuggestionsInfo[] sentenceSuggestionsInfoArr = new SentenceSuggestionsInfo[length];
        for (int i2 = 0; i2 < length; i2++) {
            SentenceTextInfoParams splitWords = sentenceLevelAdapter.getSplitWords(textInfoArr[i2]);
            if (splitWords == null) {
                return null;
            }
            ArrayList<SentenceWordItem> arrayList = splitWords.mItems;
            int size = arrayList.size();
            TextInfo[] textInfoArr2 = new TextInfo[size];
            for (int i3 = 0; i3 < size; i3++) {
                textInfoArr2[i3] = arrayList.get(i3).mTextInfo;
            }
            sentenceSuggestionsInfoArr[i2] = SentenceLevelAdapter.reconstructSuggestions(splitWords, onGetSuggestionsMultiple(textInfoArr2, i, true));
        }
        return sentenceSuggestionsInfoArr;
    }

    @Override // android.service.textservice.SpellCheckerService.Session
    public SuggestionsInfo[] onGetSuggestionsMultiple(TextInfo[] textInfoArr, int i, boolean z) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            int length = textInfoArr.length;
            SuggestionsInfo[] suggestionsInfoArr = new SuggestionsInfo[length];
            for (int i2 = 0; i2 < length; i2++) {
                CharSequence charSequence = null;
                if (z && i2 > 0) {
                    CharSequence charSequenceOrString = TextInfoCompatUtils.getCharSequenceOrString(textInfoArr[i2 - 1]);
                    if (!TextUtils.isEmpty(charSequenceOrString)) {
                        charSequence = charSequenceOrString;
                    }
                }
                PrevWordsInfo prevWordsInfo = new PrevWordsInfo(new PrevWordsInfo.WordInfo(charSequence));
                TextInfo textInfo = textInfoArr[i2];
                suggestionsInfoArr[i2] = onGetSuggestionsInternal(textInfo, prevWordsInfo, i);
                suggestionsInfoArr[i2].setCookieAndSequence(textInfo.getCookie(), textInfo.getSequence());
            }
            return suggestionsInfoArr;
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }
}
