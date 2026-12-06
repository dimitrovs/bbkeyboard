package com.blackberry.util;

import android.os.SystemProperties;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class SystemPropUtils {

    /* JADX INFO: renamed from: a */
    private static final String f6835a = "com.blackberry.util.SystemPropUtils";

    private SystemPropUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static String m8045a(String str) {
        String str2;
        try {
            str2 = SystemProperties.get(str);
        } catch (Exception e) {
            Log.e(f6835a, "catched exception: ", e);
            str2 = null;
        }
        return str2 == null ? "" : str2;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m8047a(String str, boolean z) {
        try {
            return SystemProperties.getBoolean(str, z);
        } catch (Exception e) {
            Log.e(f6835a, "catched exception: ", e);
            return z;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m8046a() {
        String strM8045a = m8045a("diag.enabled");
        boolean z = strM8045a == null || strM8045a.isEmpty() || "1".equals(strM8045a);
        if ("0".equals(strM8045a)) {
            String str = f6835a;
            StringBuilder sb = new StringBuilder();
            sb.append("diag.enabled prop: ");
            sb.append(z ? "enabled" : "disabled");
            Log.v(str, sb.toString());
        }
        return z;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m8048b() {
        String strM8045a = m8045a("ro.boot.binfo.bbss_insecure");
        if (strM8045a != null && !strM8045a.isEmpty()) {
            String lowerCase = strM8045a.toLowerCase();
            if (lowerCase.equals("true") || lowerCase.equals("false")) {
                return true ^ Boolean.parseBoolean(lowerCase);
            }
            return false;
        }
        Log.e(f6835a, "device isSecure info is not available");
        return true;
    }
}
