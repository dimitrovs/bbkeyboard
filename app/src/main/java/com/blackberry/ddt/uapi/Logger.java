package com.blackberry.ddt.uapi;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class Logger {
    public static final String LOG_TAG = "apiDDT";

    /* JADX INFO: renamed from: d */
    public static void m3674d(String str, String str2) {
        if (isLoggable(str, 3)) {
            Log.d(str, str2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m3675d(String str, String str2, Throwable th) {
        if (isLoggable(str, 3)) {
            Log.d(str, str2, th);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m3676e(String str, String str2) {
        if (isLoggable(str, 6)) {
            Log.e(str, str2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m3677e(String str, String str2, Throwable th) {
        if (isLoggable(str, 6)) {
            Log.e(str, str2, th);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m3682w(String str, String str2) {
        if (isLoggable(str, 5)) {
            Log.w(str, str2);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m3683w(String str, String str2, Throwable th) {
        if (isLoggable(str, 5)) {
            Log.w(str, str2, th);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m3678i(String str, String str2) {
        if (isLoggable(str, 4)) {
            Log.i(str, str2);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m3679i(String str, String str2, Throwable th) {
        if (isLoggable(str, 4)) {
            Log.i(str, str2, th);
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m3680v(String str, String str2) {
        if (isLoggable(str, 2)) {
            Log.v(str, str2);
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m3681v(String str, String str2, Throwable th) {
        if (isLoggable(str, 2)) {
            Log.v(str, str2, th);
        }
    }

    public static void wtf(String str, String str2) {
        Log.wtf(str, str2);
    }

    public static void wtf(String str, String str2, Throwable th) {
        Log.wtf(str, str2, th);
    }

    public static void wtf(String str, Throwable th) {
        Log.wtf(str, th);
    }

    public static boolean isLoggable(String str, int i) {
        return DDT.isDebugBuild() || Log.isLoggable(str.substring(0, Math.min(str.length(), 23)), i);
    }
}
