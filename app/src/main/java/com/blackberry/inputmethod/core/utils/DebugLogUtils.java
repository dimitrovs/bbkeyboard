package com.blackberry.inputmethod.core.utils;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.i */
/* JADX INFO: loaded from: classes.dex */
public final class DebugLogUtils {

    /* JADX INFO: renamed from: a */
    private static final String f4536a = "i";

    private DebugLogUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static String getStackTrace() {
        return getStackTrace(2147483646);
    }

    /* JADX INFO: renamed from: a */
    public static String getStackTrace(int i) {
        StringBuilder sb = new StringBuilder();
        try {
            throw new RuntimeException();
        } catch (RuntimeException e) {
            StackTraceElement[] stackTrace = e.getStackTrace();
            for (int i2 = 1; i2 < stackTrace.length && i2 < i + 1; i2++) {
                sb.append(stackTrace[i2].toString() + "\n");
            }
            return sb.toString();
        }
    }
}
