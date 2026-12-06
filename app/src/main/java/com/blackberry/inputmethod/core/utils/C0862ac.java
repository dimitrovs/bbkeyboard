package com.blackberry.inputmethod.core.utils;

import android.content.ContentResolver;
import android.provider.Settings;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.ac */
/* JADX INFO: loaded from: classes.dex */
public final class C0862ac {
    /* JADX INFO: renamed from: a */
    public static boolean m5535a(ContentResolver contentResolver) {
        return m5536b(contentResolver) && m5537c(contentResolver);
    }

    /* JADX INFO: renamed from: b */
    static boolean m5536b(ContentResolver contentResolver) {
        int i;
        try {
            i = Settings.Global.getInt(contentResolver, "device_provisioned");
        } catch (Settings.SettingNotFoundException unused) {
            i = -1;
        }
        return i == 1;
    }

    /* JADX INFO: renamed from: c */
    static boolean m5537c(ContentResolver contentResolver) {
        int i;
        try {
            i = Settings.Secure.getInt(contentResolver, "user_setup_complete");
        } catch (Settings.SettingNotFoundException unused) {
            i = -1;
        }
        return i == 1;
    }
}
