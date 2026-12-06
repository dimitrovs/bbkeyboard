package com.blackberry.inputmethod.core.userdictionary;

import android.content.Context;
import android.text.TextUtils;
import com.blackberry.inputmethod.core.utils.C0860aa;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.userdictionary.g */
/* JADX INFO: loaded from: classes.dex */
public final class UserDictionarySettingsUtils {
    /* JADX INFO: renamed from: a */
    public static String getLocaleDisplayName(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return context.getResources().getString(R.string.user_dict_settings_all_languages);
        }
        return C0860aa.m5507a(str).getDisplayName(context.getResources().getConfiguration().locale);
    }
}
