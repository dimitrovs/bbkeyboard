package com.blackberry.inputmethod.core.utils;

import android.content.Context;
import android.os.Build;
import android.view.InputDevice;
import android.view.KeyCharacterMap;
import android.view.MotionEvent;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import com.blackberry.inputmethod.keyboard.KeyboardSwitcher;
import com.blackberry.nuanceshim.NuanceSDK;
import java.lang.reflect.Method;
import java.util.HashSet;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.ad */
/* JADX INFO: loaded from: classes.dex */
public final class C0863ad {

    /* JADX INFO: renamed from: a */
    private static final String f4461a = "ad";

    /* JADX INFO: renamed from: b */
    private static final boolean f4462b;

    /* JADX INFO: renamed from: c */
    private static String f4463c = "qwerty";

    /* JADX INFO: renamed from: d */
    private static String f4464d = "none";

    /* JADX INFO: renamed from: e */
    private static int f4465e = -1;

    /* JADX INFO: renamed from: f */
    private static float f4466f;

    /* JADX INFO: renamed from: g */
    private static boolean f4467g;

    /* JADX INFO: renamed from: h */
    private static boolean f4468h;

    /* JADX INFO: renamed from: i */
    private static final HashSet<String> f4469i = new HashSet<String>() { // from class: com.blackberry.inputmethod.core.utils.ad.1
    };

    /* JADX INFO: renamed from: j */
    private static int mForcePkbMode = 0;

    /* JADX INFO: renamed from: k */
    private static int f4471k = 61216;

    static {
        InputDevice device = C0896p.m5749a() ? InputDevice.getDevice(0) : null;
        f4462b = device != null;
        m5538a(device);
    }

    /* JADX INFO: renamed from: a */
    private static void m5538a(InputDevice inputDevice) {
        if (inputDevice == null) {
            return;
        }
        String variantName = null;
        String keypadType = null;
        try {
            try {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                Method method = cls.getMethod("get", String.class);
                Object[] objArr = {"ro.hwf.keypadlanguage"};
                String keypadLanguage = (String) method.invoke(cls, objArr);
                if (keypadLanguage == null) {
                    objArr[0] = "ro.product.keypadlanguage";
                    keypadLanguage = (String) method.invoke(cls, objArr);
                }
                if (keypadLanguage != null) {
                    int iIndexOf = keypadLanguage.indexOf(32);
                    if (iIndexOf >= 0 && iIndexOf + 1 < keypadLanguage.length()) {
                        variantName = keypadLanguage.substring(iIndexOf + 1);
                    }
                }
                C0861ab.m5530b(f4461a, "Read keypadlanguage: " + keypadLanguage + "variantName: " + variantName);
                objArr[0] = "ro.hwf.keypadtype";
                keypadType = (String) method.invoke(cls, objArr);
                if (keypadType == null) {
                    objArr[0] = "ro.product.keypadtype";
                    keypadType = (String) method.invoke(cls, objArr);
                }
            } catch (ReflectiveOperationException e) {
                C0861ab.m5534e(f4461a, "Exception trying to read SystemProperties: " + e.toString());
                if (inputDevice.getKeyboardType() == 2 && inputDevice.getDescriptor().equals("485d69228e24f5e46da1598745890b214130dbc4")) {
                    C0861ab.m5530b(f4461a, "Reduced keyboard device:\n" + inputDevice.toString());
                }
            }
        } finally {
            if (inputDevice.getKeyboardType() == 2) {
                if (variantName == null) {
                    String name = inputDevice.getName();
                    C0861ab.m5532c(f4461a, "Use device to decide keypad: " + name);
                    if (name.endsWith("qwerty_keypad")) {
                        variantName = "qwerty";
                    } else if (name.endsWith("qwertz_keypad")) {
                        variantName = "qwertz";
                    } else if (name.endsWith("azerty_keypad")) {
                        variantName = "azerty";
                    }
                }
                if (keypadType == null || keypadType.isEmpty()) {
                    keypadType = "4 4row";
                }
            }
        }
        C0861ab.m5530b(f4461a, "keypadlanguage: variantName: " + variantName + ", keypad: " + keypadType);
        if (variantName != null && variantName.matches("(qwerty|azerty|qwertz)")) {
            f4463c = variantName;
        }
        if (keypadType != null) {
            f4464d = keypadType;
        } else {
            f4464d = "unknown";
        }
        int[] deviceIds = C0896p.m5749a() ? InputDevice.getDeviceIds() : new int[0];
        int touchKeypadId = -1;
        float resolution = -1.0f;
        for (int i = 0; i < deviceIds.length; i++) {
            // As in the original: the loop index, not deviceIds[i], is used as the device id.
            InputDevice device = InputDevice.getDevice(i);
            if (device != null && (device.getSources() & 1048584) == 1048584 && device.getDescriptor().equals("954faadc99bb5a7c1d0537b923e0490c90b47e98")) {
                C0861ab.m5530b(f4461a, "Touch keypad device:\n" + device.toString());
                InputDevice.MotionRange motionRange = device.getMotionRange(0);
                InputDevice.MotionRange motionRange2 = device.getMotionRange(1);
                if (motionRange == null || motionRange2 == null) {
                    C0861ab.m5534e(f4461a, "Expected both X and Y motion ranges. Skip touch keypad initialization.");
                } else {
                    resolution = ((motionRange.getResolution() + motionRange2.getResolution()) * 0.15875f) / 2.0f;
                    touchKeypadId = i;
                }
                break;
            }
        }
        f4465e = touchKeypadId;
        f4466f = resolution;
    }

    private C0863ad() {
    }

    /* JADX INFO: renamed from: a */
    public static boolean m5540a() {
        return f4462b;
    }

    /* JADX INFO: renamed from: b */
    public static int m5544b() {
        return f4465e;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m5542a(MotionEvent motionEvent) {
        return m5540a() && motionEvent.getDeviceId() == m5544b();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m5547c() {
        return f4465e != -1;
    }

    /* JADX INFO: renamed from: d */
    public static float m5549d() {
        return f4466f;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m5550e() {
        int[] deviceIds = InputDevice.getDeviceIds();
        for (int i = 1; i < deviceIds.length; i++) {
            InputDevice device = InputDevice.getDevice(i);
            if (device != null && device.getKeyboardType() == 2) {
                C0861ab.m5530b(f4461a, "Alphabetic keyboard device:\n" + device.toString());
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static String m5551f() {
        return f4463c;
    }

    /* JADX INFO: renamed from: g */
    public static String m5552g() {
        return f4464d;
    }

    /* JADX INFO: renamed from: h */
    public static KeyCharacterMap m5553h() {
        InputDevice device;
        if (m5540a() && (device = InputDevice.getDevice(0)) != null) {
            return device.getKeyCharacterMap();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m5541a(Context context) {
        if (mForcePkbMode != 0) {
            return m5560o();
        }
        return m5540a() && (context == null || context.getResources().getConfiguration().hardKeyboardHidden != 2);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m5546b(Context context) {
        return m5541a(context) && !m5550e();
    }

    /* JADX INFO: renamed from: i */
    public static boolean m5554i() {
        return !KeyboardSwitcher.getInstance().m6812ae();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m5548c(Context context) {
        return m5541a(context) && !m5554i();
    }

    /* JADX INFO: renamed from: a */
    public static void m5539a(boolean z) {
        f4467g = z;
    }

    /* JADX INFO: renamed from: b */
    public static void m5545b(boolean z) {
        f4468h = z;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m5555j() {
        return f4468h;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m5543a(String str) {
        return f4469i.contains(str);
    }

    /* JADX INFO: renamed from: k */
    public static boolean m5556k() {
        return f4467g || m5554i();
    }

    /* JADX INFO: renamed from: l */
    public static boolean m5557l() {
        return ("blackberry".equals(Build.BRAND) && NuanceSDK.DEVICE_MERCURY.equals(Build.DEVICE)) || NuanceSDK.DEVICE_VENICE.equals(Build.DEVICE);
    }

    /* JADX INFO: renamed from: m */
    public static boolean m5558m() {
        if (m5560o()) {
            return true;
        }
        KeyCharacterMap keyCharacterMapM5553h = m5553h();
        return keyCharacterMapM5553h != null && keyCharacterMapM5553h.get(68, 80) == f4471k;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m5559n() {
        return Build.VERSION.SDK_INT < 23;
    }

    @UsedForTesting
    public static void setForcePkbMode(int i) {
        mForcePkbMode = i;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m5560o() {
        return 1 == mForcePkbMode;
    }
}
