package com.blackberry.basl;

import android.util.Log;
import com.google.common.base.Throwables;

/* JADX INFO: loaded from: classes.dex */
class LogUtil {
    LogUtil() {
    }

    /* JADX INFO: renamed from: d */
    static void m3602d(String str, String str2) {
        Log.d(str, str2);
    }

    /* JADX INFO: renamed from: w */
    static void m3605w(String str, String str2) {
        Log.w(str, str2);
    }

    /* JADX INFO: renamed from: w */
    static void m3606w(String str, Throwable th) {
        Log.w(str, Throwables.getStackTraceAsString(th));
    }

    /* JADX INFO: renamed from: e */
    static void m3603e(String str, String str2) {
        Log.e(str, str2);
    }

    /* JADX INFO: renamed from: e */
    static void m3604e(String str, Throwable th) {
        Log.e(str, Throwables.getStackTraceAsString(th));
    }
}
