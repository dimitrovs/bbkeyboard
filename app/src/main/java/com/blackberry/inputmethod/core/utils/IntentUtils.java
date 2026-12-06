package com.blackberry.inputmethod.core.utils;

import android.content.Intent;
import android.text.TextUtils;
import java.util.Locale;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.w */
/* JADX INFO: loaded from: classes.dex */
public final class IntentUtils {

    /* JADX INFO: renamed from: a */
    private static final String f4572a = "w";

    private IntentUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static Intent getInputLanguageSelectionIntent(String str, int i) {
        Intent intent = new Intent("android.settings.INPUT_METHOD_SUBTYPE_SETTINGS");
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("input_method_id", str);
        }
        if (i > 0) {
            intent.setFlags(i);
        }
        return intent;
    }

    /* JADX INFO: renamed from: a */
    public static Intent m5787a(String str, Locale locale) {
        if (str == null || str.isEmpty()) {
            C0861ab.m5534e(f4572a, "getAddToDictionaryDialogIntent() called with empty word");
            return null;
        }
        Intent intent = new Intent("com.android.settings.USER_DICTIONARY_INSERT");
        intent.putExtra("word", str);
        if (locale == null) {
            C0861ab.m5530b(f4572a, "getAddToDictionaryDialogIntent() called with null locale; adding word to all languages dictionary");
        } else {
            intent.putExtra("locale", locale.toString());
        }
        intent.addFlags(268435456);
        return intent;
    }
}
