package com.blackberry.inputmethod.core.utils;

import android.os.Build;
import android.text.InputType;
import android.view.inputmethod.EditorInfo;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.v */
/* JADX INFO: loaded from: classes.dex */
public final class C0902v implements InputType {

    /* JADX INFO: renamed from: a */
    private static final int[] f4570a = {32, 128, 144, 224};

    /* JADX INFO: renamed from: b */
    private static final int[] f4571b = {160, 80, 64};

    /* JADX INFO: renamed from: b */
    public static boolean m5768b(int i) {
        return i == 16;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m5770c(int i) {
        return i == 192;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m5771d(int i) {
        return i == 176;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m5773f(int i) {
        return (i & 4095) == 145;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m5775h(int i) {
        return (i & 15) == 1;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m5778k(int i) {
        int i2 = i & 4095;
        return i2 == 20 || i2 == 4 || i2 == 36;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m5779l(int i) {
        int i2 = i & 4095;
        return i2 == 18 || i2 == 4098 || i2 == 8194 || i2 == 2;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m5780m(int i) {
        return i == 3;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m5781n(int i) {
        return (262144 & i) == 0 && (i & 131072) == 0;
    }

    /* JADX INFO: renamed from: o */
    private static boolean m5782o(int i) {
        return i == 225;
    }

    /* JADX INFO: renamed from: p */
    private static boolean m5783p(int i) {
        return i == 18;
    }

    /* JADX INFO: renamed from: q */
    private static boolean m5784q(int i) {
        return i == 129;
    }

    /* JADX INFO: renamed from: r */
    private static boolean m5785r(int i) {
        return i == 208;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m5767a(int i) {
        return i == 32 || m5785r(i);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m5772e(int i) {
        int i2 = i & 4095;
        return m5784q(i2) || m5782o(i2) || m5783p(i2);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m5774g(int i) {
        return m5773f(i) || m5772e(i);
    }

    /* JADX INFO: renamed from: i */
    public static boolean m5776i(int i) {
        if (1 != (i & 15)) {
            return false;
        }
        int i2 = i & 4080;
        for (int i3 : f4570a) {
            if (i2 == i3) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static int m5766a(EditorInfo editorInfo) {
        if ((editorInfo.imeOptions & 1073741824) != 0 && (m5781n(editorInfo.inputType) || m5769b(editorInfo) || !C0900t.m5757a() || !C0863ad.m5540a() || Build.VERSION.SDK_INT <= 23)) {
            return 1;
        }
        if (editorInfo.actionLabel != null) {
            return 256;
        }
        return editorInfo.imeOptions & 255;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m5777j(int i) {
        if (1 != (i & 15)) {
            return false;
        }
        int i2 = i & 4080;
        for (int i3 : f4571b) {
            if (i2 == i3) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m5769b(EditorInfo editorInfo) {
        int i = editorInfo.imeOptions & 255;
        return i == 6 || i == 5;
    }
}
