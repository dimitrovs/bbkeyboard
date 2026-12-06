package com.blackberry.inputmethod.core.utils;

import com.blackberry.inputmethod.core.SuggestedWords;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0884d {

    /* JADX INFO: renamed from: a */
    private static final String f4535a = "d";

    private C0884d() {
    }

    /* JADX INFO: renamed from: a */
    public static boolean m5677a(SuggestedWords.SuggestedWordInfo suggestedWordInfo, String str) {
        return suggestedWordInfo.isKindOf(1) && suggestedWordInfo.mWord.length() == 1 && str.length() == 1 && !suggestedWordInfo.mWord.toLowerCase().equals(str.toLowerCase());
    }

    /* JADX INFO: renamed from: a */
    public static String m5676a(String str) {
        if (str == null) {
            return null;
        }
        return str.replaceAll("(?i)" + Pattern.quote("%B"), "");
    }
}
