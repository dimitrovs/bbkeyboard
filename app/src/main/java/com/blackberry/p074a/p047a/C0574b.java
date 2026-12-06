package com.blackberry.p074a.p047a;

import android.util.Log;
import com.blackberry.ddt.logs.LogTypeURI;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.blackberry.a.a.b */
/* JADX INFO: loaded from: classes.dex */
public class C0574b {

    /* JADX INFO: renamed from: a */
    public static final String f2884a = C0573a.m3582a();

    /* JADX INFO: renamed from: b */
    private static final Pattern f2885b = Pattern.compile("GMT([-+]\\d{4})$");

    /* JADX INFO: renamed from: c */
    private static long f2886c = -1;

    /* JADX INFO: renamed from: d */
    private static Boolean f2887d = null;

    /* JADX INFO: renamed from: e */
    private static final Class<?> f2888e = new Object[0].getClass();

    /* JADX INFO: renamed from: a */
    protected static boolean m3585a() {
        Boolean bool = f2887d;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3586a(String str, int i) {
        if (2 > i) {
            return false;
        }
        if (str != null && str.length() > 23) {
            str = str.substring(0, 22);
        }
        return Log.isLoggable(str, i) || Log.isLoggable(f2884a, i) || m3585a();
    }

    /* JADX INFO: renamed from: a */
    static String m3584a(String str, Object... objArr) {
        try {
            if (f2886c != -1) {
                str = "(profile " + f2886c + ") " + str;
            }
            return String.format(Locale.US, str, objArr);
        } catch (Exception e) {
            Log.e(f2884a, "Exception occured when logging", e);
            return str != null ? str : LogTypeURI.SYS_UNKNOWN;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m3583a(String str, String str2, Object... objArr) {
        if (m3586a(str, 3)) {
            return Log.d(str, m3584a(str2, objArr));
        }
        return 0;
    }
}
