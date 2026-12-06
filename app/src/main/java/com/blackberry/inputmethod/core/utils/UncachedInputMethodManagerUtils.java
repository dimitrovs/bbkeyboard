package com.blackberry.inputmethod.core.utils;

import android.content.Context;
import android.provider.Settings;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.as */
/* JADX INFO: loaded from: classes.dex */
public final class UncachedInputMethodManagerUtils {
    /* JADX INFO: renamed from: a */
    public static boolean m5659a(Context context, InputMethodManager inputMethodManager) {
        InputMethodInfo inputMethodInfoOf = getInputMethodInfoOf(context.getPackageName(), inputMethodManager);
        return inputMethodInfoOf != null && inputMethodInfoOf.getId().equals(Settings.Secure.getString(context.getContentResolver(), "default_input_method"));
    }

    /* JADX INFO: renamed from: a */
    public static InputMethodInfo getInputMethodInfoOf(String str, InputMethodManager inputMethodManager) {
        for (InputMethodInfo inputMethodInfo : inputMethodManager.getInputMethodList()) {
            if (str.equals(inputMethodInfo.getPackageName())) {
                return inputMethodInfo;
            }
        }
        return null;
    }
}
