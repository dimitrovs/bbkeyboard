package com.blackberry.inputmethod.core;

import com.blackberry.inputmethod.core.utils.StringUtils;
import com.blackberry.inputmethod.keyboard.internal.KeySpecParser;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.w */
/* JADX INFO: loaded from: classes.dex */
public final class PunctuationSuggestions extends SuggestedWords {
    @Override // com.blackberry.inputmethod.core.SuggestedWords
    /* JADX INFO: renamed from: a */
    public boolean isPunctuationSuggestions() {
        return true;
    }

    private PunctuationSuggestions(ArrayList<SuggestedWords.SuggestedWordInfo> arrayList) {
        super(arrayList, null, false, false, false, 0);
    }

    /* JADX INFO: renamed from: a */
    public static PunctuationSuggestions newPunctuationSuggestions(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(newHardCodedWordInfo(str));
        }
        return new PunctuationSuggestions(arrayList);
    }

    @Override // com.blackberry.inputmethod.core.SuggestedWords
    /* JADX INFO: renamed from: a */
    public String mo4284a(int i) {
        String strMo4284a = super.mo4284a(i);
        int iM7454c = KeySpecParser.m7454c(strMo4284a);
        if (iM7454c == -4) {
            return KeySpecParser.m7452b(strMo4284a);
        }
        return StringUtils.newSingleCodePointString(iM7454c);
    }

    @Override // com.blackberry.inputmethod.core.SuggestedWords
    /* JADX INFO: renamed from: b */
    public String mo4286b(int i) {
        return KeySpecParser.m7450a(super.mo4284a(i));
    }

    @Override // com.blackberry.inputmethod.core.SuggestedWords
    /* JADX INFO: renamed from: c */
    public SuggestedWords.SuggestedWordInfo getInfo(int i) {
        return newHardCodedWordInfo(mo4284a(i));
    }

    @Override // com.blackberry.inputmethod.core.SuggestedWords
    public String toString() {
        return "PunctuationSuggestions:  words=" + Arrays.toString(this.mSuggestedWordInfoList.toArray());
    }

    /* JADX INFO: renamed from: a */
    private static SuggestedWords.SuggestedWordInfo newHardCodedWordInfo(String str) {
        return new SuggestedWords.SuggestedWordInfo(str, Integer.MAX_VALUE, 5, Dictionary.DICTIONARY_HARDCODED, -1, -1, null);
    }
}
