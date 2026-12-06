package com.blackberry.inputmethod.core.utils;

import android.os.Build;
import android.util.Log;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.ab */
/* JADX INFO: loaded from: classes.dex */
public final class C0861ab {

    /* JADX INFO: renamed from: a */
    private static final int f4460a;

    static {
        if (C0896p.m5749a()) {
            f4460a = (Build.TYPE.equals("eng") || Build.TYPE.equals("userdebug")) ? 2 : 4;
        } else {
            f4460a = 7;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m5529a(String str, int i) {
        if (f4460a > i) {
            return false;
        }
        return Log.isLoggable(str, i);
    }

    /* JADX INFO: renamed from: a */
    public static int m5527a(String str, String str2) {
        if (m5529a(str, 2)) {
            return Log.v(str, str2);
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static int m5530b(String str, String str2) {
        if (m5529a(str, 3)) {
            return Log.d(str, str2);
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m5528a(String str, Throwable th, String str2) {
        if (m5529a(str, 3)) {
            return Log.d(str, str2, th);
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public static int m5532c(String str, String str2) {
        if (m5529a(str, 4)) {
            return Log.i(str, str2);
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public static int m5533d(String str, String str2) {
        if (m5529a(str, 5)) {
            return Log.w(str, str2);
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public static int m5534e(String str, String str2) {
        if (m5529a(str, 6)) {
            return Log.e(str, str2);
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static int m5531b(String str, Throwable th, String str2) {
        if (m5529a(str, 6)) {
            return Log.e(str, str2, th);
        }
        return 0;
    }
}
