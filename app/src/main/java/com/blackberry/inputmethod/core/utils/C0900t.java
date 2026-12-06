package com.blackberry.inputmethod.core.utils;

import android.os.Build;
import com.blackberry.nuanceshim.NuanceSDK;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.t */
/* JADX INFO: loaded from: classes.dex */
public final class C0900t {

    /* JADX INFO: renamed from: a */
    private static Boolean f4568a;

    /* JADX INFO: renamed from: a */
    public static boolean m5757a() {
        if (f4568a == null) {
            try {
                f4568a = "disabled".equals((String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, "ro.product.google.services")) ? Boolean.TRUE : Boolean.FALSE;
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                f4568a = Boolean.FALSE;
            }
        }
        return f4568a.booleanValue();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m5758b() {
        return "blackberry".equals(Build.BRAND) && NuanceSDK.DEVICE_MERCURY.equals(Build.DEVICE);
    }
}
