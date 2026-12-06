package com.blackberry.inputmethod.core.utils;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.k */
/* JADX INFO: loaded from: classes.dex */
public final class C0891k {
    /* JADX INFO: renamed from: a */
    public static float m5697a(float f, float f2, float f3, float f4) {
        return (float) Math.sqrt(Math.pow(f - f3, 2.0d) + Math.pow(f2 - f4, 2.0d));
    }

    /* JADX INFO: renamed from: a */
    public static float m5698a(float f, float f2, float f3, float f4, float f5, float f6) {
        float f7 = f5 + f3;
        float f8 = f6 + f4;
        if (f < f3) {
            if (f2 < f4) {
                return m5697a(f, f2, f3, f4);
            }
            return (f2 < f4 || f2 > f8) ? m5697a(f, f2, f3, f8) : f3 - f;
        }
        if (f < f3 || f > f7) {
            if (f2 < f4) {
                return m5697a(f, f2, f7, f4);
            }
            return (f2 < f4 || f2 > f8) ? m5697a(f, f2, f7, f8) : f - f7;
        }
        if (f2 < f4) {
            return f4 - f2;
        }
        if (f2 < f4 || f2 > f8) {
            return f2 - f8;
        }
        return 0.0f;
    }
}
