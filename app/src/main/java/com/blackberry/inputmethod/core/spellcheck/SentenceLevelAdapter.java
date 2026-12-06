package com.blackberry.inputmethod.core.spellcheck;

import android.content.res.Resources;
import android.view.textservice.SentenceSuggestionsInfo;
import android.view.textservice.SuggestionsInfo;
import android.view.textservice.TextInfo;
import com.blackberry.basl.BlackBerryTokenizer;
import com.blackberry.basl.SentenceTextInfoParams;
import com.blackberry.basl.SentenceWordItem;
import com.blackberry.inputmethod.core.C0732s;
import java.util.Locale;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.spellcheck.d */
/* JADX INFO: loaded from: classes.dex */
public class SentenceLevelAdapter {

    /* JADX INFO: renamed from: a */
    private static final SuggestionsInfo f4242a = new SuggestionsInfo(0, null);

    /* JADX INFO: renamed from: b */
    private static final String f4243b = AndroidSpellCheckerSession.class.getSimpleName();

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.spellcheck.d$a */
    private static class a {

        /* JADX INFO: renamed from: a */
        public static final SentenceSuggestionsInfo[] f4244a = new SentenceSuggestionsInfo[0];
    }

    /* JADX INFO: renamed from: a */
    public static SentenceSuggestionsInfo[] getEmptySentenceSuggestionsInfo() {
        return a.f4244a;
    }

    public SentenceLevelAdapter(Resources resources, Locale locale) {
    }

    /* JADX INFO: renamed from: a */
    public SentenceTextInfoParams getSplitWords(TextInfo textInfo) {
        return new BlackBerryTokenizer(C0732s.m4877c().getPrimaryLanguage()).split(textInfo);
    }

    /* JADX INFO: renamed from: a */
    public static SentenceSuggestionsInfo reconstructSuggestions(SentenceTextInfoParams sentenceTextInfoParams, SuggestionsInfo[] suggestionsInfoArr) {
        SuggestionsInfo suggestionsInfo;
        if (suggestionsInfoArr == null || suggestionsInfoArr.length == 0 || sentenceTextInfoParams == null) {
            return null;
        }
        int cookie = sentenceTextInfoParams.mOriginalTextInfo.getCookie();
        int sequence = sentenceTextInfoParams.mOriginalTextInfo.getSequence();
        int i = sentenceTextInfoParams.mSize;
        int[] iArr = new int[i];
        int[] iArr2 = new int[i];
        SuggestionsInfo[] suggestionsInfoArr2 = new SuggestionsInfo[i];
        for (int i2 = 0; i2 < i; i2++) {
            SentenceWordItem sentenceWordItem = sentenceTextInfoParams.mItems.get(i2);
            int i3 = 0;
            while (true) {
                if (i3 >= suggestionsInfoArr.length) {
                    suggestionsInfo = null;
                    break;
                }
                suggestionsInfo = suggestionsInfoArr[i3];
                if (suggestionsInfo != null && suggestionsInfo.getSequence() == sentenceWordItem.mTextInfo.getSequence()) {
                    suggestionsInfo.setCookieAndSequence(cookie, sequence);
                    break;
                }
                i3++;
            }
            iArr[i2] = sentenceWordItem.mStart;
            iArr2[i2] = sentenceWordItem.mLength;
            if (suggestionsInfo == null) {
                suggestionsInfo = f4242a;
            }
            suggestionsInfoArr2[i2] = suggestionsInfo;
        }
        return new SentenceSuggestionsInfo(suggestionsInfoArr2, iArr, iArr2);
    }
}
