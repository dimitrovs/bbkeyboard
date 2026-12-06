package com.blackberry.basl;

import android.content.Context;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
final class DynamicContentHandler {
    private static final String TAG = "DynamicContentHandler";

    private DynamicContentHandler() {
    }

    static String handleDynamicContent(Context context, WordSubstitution wordSubstitution, Locale locale) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(wordSubstitution);
        Preconditions.checkNotNull(locale);
        String word = wordSubstitution.getWord();
        if (word.contains("%")) {
            for (DynamicMacroType dynamicMacroType : DynamicMacroType.values()) {
                word = evaluateMacro(context, wordSubstitution, dynamicMacroType, word, locale);
            }
        }
        return word;
    }

    @VisibleForTesting
    static String evaluateMacro(Context context, WordSubstitution wordSubstitution, DynamicMacroType dynamicMacroType, String str, Locale locale) {
        String tag = dynamicMacroType.getTag();
        if (!str.contains(tag)) {
            return str;
        }
        String dynamicText = dynamicMacroType.getHandler().getDynamicText(context, locale);
        if (!Strings.isNullOrEmpty(dynamicText)) {
            return str.replaceAll(tag, dynamicText);
        }
        if (!dynamicMacroType.getCanExpectNullOrEmpty()) {
            LogUtil.m3603e(TAG, "Expected that the macro would be expanded but null/empty was returned so replacing tag with WS key, locale: " + locale + ", macroType: " + dynamicMacroType);
        }
        return str.replaceAll(tag, wordSubstitution.getKey());
    }
}
