package com.blackberry.util;

import android.util.Log;

/* JADX INFO: renamed from: com.blackberry.util.b */
/* JADX INFO: loaded from: classes.dex */
public class C1146b {
    /* JADX INFO: renamed from: a */
    public static int m8050a(String str, String str2) {
        return Log.d(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public static int m8051a(String str, String str2, Throwable th) {
        return Log.d(str, str2, th);
    }

    /* JADX INFO: renamed from: b */
    public static int m8052b(String str, String str2) {
        return Log.e(str, str2);
    }

    /* JADX INFO: renamed from: b */
    public static int m8053b(String str, String str2, Throwable th) {
        return Log.e(str, str2, th);
    }

    /* JADX INFO: renamed from: c */
    public static int m8054c(String str, String str2) {
        return Log.i(str, str2);
    }

    /* JADX INFO: renamed from: d */
    public static int m8056d(String str, String str2) {
        return Log.w(str, str2);
    }

    /* JADX INFO: renamed from: c */
    public static int m8055c(String str, String str2, Throwable th) {
        return Log.wtf(str, str2, th);
    }
}
