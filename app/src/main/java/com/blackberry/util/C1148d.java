package com.blackberry.util;

import android.os.ServiceManager;
import android.util.Log;
import com.blackberry.tokenservice.ITokenService;

/* JADX INFO: renamed from: com.blackberry.util.d */
/* JADX INFO: loaded from: classes.dex */
public class C1148d {

    /* JADX INFO: renamed from: a */
    private static final String f6836a = "com.blackberry.util.d";

    /* JADX INFO: renamed from: b */
    private static String f6837b = "NO_DDT_TOKEN";

    /* JADX INFO: renamed from: c */
    private static int f6838c = 4;

    /* JADX INFO: renamed from: d */
    private static String f6839d = "BlackBerry";

    /* JADX INFO: renamed from: e */
    private static int f6840e = -1;

    /* JADX INFO: renamed from: b */
    public static String m8063b(int i) {
        switch (i) {
            case 0:
                return "BlackBerry Employee";
            case 1:
                return "Carrier Tester";
            case 2:
            default:
                return "Unknown";
            case 3:
                return "External Beta Tester";
            case 4:
                return "End Customer";
        }
    }

    private C1148d() {
    }

    /* JADX INFO: renamed from: a */
    public static boolean m8061a(int i) {
        boolean z = false;
        boolean zM8062a;
        String tokenPayload = null;
        try {
            ITokenService iTokenServiceAsInterface = ITokenService.Stub.asInterface(ServiceManager.getService("TokenService"));
            z = iTokenServiceAsInterface.isTokenPresent("ddt.tkn") == 1;
            if (z) {
                tokenPayload = iTokenServiceAsInterface.getTokenPayload("ddt.tkn");
            }
        } catch (Throwable th) {
            Log.w(f6836a, "isTokenPresent error: " + th.getMessage());
        }
        if (!z) {
            Log.d(f6836a, "ddt token is absent");
        }
        if (!z) {
            zM8062a = z;
        } else if (tokenPayload != null) {
            Log.d(f6836a, "Token payload: " + tokenPayload);
            f6838c = m8059a(tokenPayload);
            f6837b = "DDT_" + m8063b(f6838c).replace(" ", "_");
            zM8062a = m8062a(i, f6838c);
        } else {
            Log.e(f6836a, "Token payload empty. Unable to determine user role.");
            return false;
        }
        if (!zM8062a && m8064b()) {
            f6838c = 0;
            zM8062a = true;
        }
        return zM8062a && SystemPropUtils.m8046a();
    }

    /* JADX INFO: renamed from: b */
    private static boolean m8064b() {
        if (SystemPropUtils.m8048b()) {
            return false;
        }
        Log.d(f6836a, "ddt token check ignored on insecure device");
        f6837b = "DDT_NO_TOKEN_INSECURE";
        return true;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m8062a(int i, int i2) {
        int i3;
        if (i == 0) {
            Log.d(f6836a, "DDT Feature permitted for user role " + m8063b(i2));
            return true;
        }
        if (i2 != 3) {
            switch (i2) {
                case 0:
                    i3 = 1;
                    break;
                case 1:
                    i3 = 4;
                    break;
                default:
                    Log.e(f6836a, "isUserRoleSupported() failed due to invalid role");
                    return false;
            }
        } else {
            i3 = 2;
        }
        boolean z = (i & i3) == i3;
        String str = f6836a;
        StringBuilder sb = new StringBuilder();
        sb.append("DDT feature permitted for user role ");
        sb.append(m8063b(i2));
        sb.append(z ? ": true" : ": false");
        Log.d(str, sb.toString());
        return z;
    }

    /* JADX INFO: renamed from: a */
    private static int m8059a(String str) {
        if (str.contains("carrier")) {
            f6839d = m8063b(1);
            return 1;
        }
        if (str.contains("ext")) {
            f6839d = m8063b(3);
            return 3;
        }
        f6839d = "BlackBerry";
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m8060a() {
        if (f6840e == -1) {
            String strM8065c = m8065c();
            if (strM8065c != null && strM8065c.contains("sfilab")) {
                Log.i(f6836a, "Special sfilab build found");
                f6840e = 1;
            } else {
                f6840e = 0;
            }
        }
        return f6840e == 1 || m8066d();
    }

    /* JADX INFO: renamed from: c */
    private static String m8065c() {
        String strM8045a = SystemPropUtils.m8045a("ro.build.flavor");
        if (strM8045a == null || strM8045a.isEmpty()) {
            Log.e(f6836a, "ro.build.flavor is not available");
        }
        return strM8045a;
    }

    /* JADX INFO: renamed from: d */
    private static boolean m8066d() {
        return SystemPropUtils.m8047a("ro.boot.inproductionflag", false);
    }
}
