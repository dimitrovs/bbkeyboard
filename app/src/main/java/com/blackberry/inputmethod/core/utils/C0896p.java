package com.blackberry.inputmethod.core.utils;

import android.os.Build;
import com.blackberry.inputmethod.annotations.UsedForTesting;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.p */
/* JADX INFO: loaded from: classes.dex */
public final class C0896p {

    /* JADX INFO: renamed from: a */
    private static final boolean f4562a;

    /* JADX INFO: renamed from: b */
    private static final boolean f4563b;

    /* JADX INFO: renamed from: c */
    private static String mRootDirForTesting;

    static {
        f4562a = "goldfish".equals(Build.HARDWARE) || "ranchu".equals(Build.HARDWARE);
        f4563b = !"Dalvik".equals(System.getProperty("java.vm.name"));
    }

    /* JADX INFO: renamed from: a */
    public static boolean m5749a() {
        return !f4563b;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m5750b() {
        return f4563b;
    }

    @UsedForTesting
    public static void setRootDirForTesting(String str) {
        mRootDirForTesting = str;
    }
}
