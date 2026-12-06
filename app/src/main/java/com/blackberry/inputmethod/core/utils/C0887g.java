package com.blackberry.inputmethod.core.utils;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0887g {
    /* JADX INFO: renamed from: a */
    public static int[] m5687a() {
        return new int[2];
    }

    /* JADX INFO: renamed from: a */
    public static int m5682a(int[] iArr) {
        return iArr[0];
    }

    /* JADX INFO: renamed from: b */
    public static int m5690b(int[] iArr) {
        return iArr[1];
    }

    /* JADX INFO: renamed from: a */
    public static void m5684a(int[] iArr, int i, int i2) {
        iArr[0] = i;
        iArr[1] = i2;
    }

    /* JADX INFO: renamed from: a */
    public static void m5686a(int[] iArr, int[] iArr2) {
        iArr[0] = iArr2[0];
        iArr[1] = iArr2[1];
    }

    /* JADX INFO: renamed from: a */
    public static int[] m5688a(int i) {
        return new int[i * 2];
    }

    /* JADX INFO: renamed from: a */
    public static int[] m5689a(int i, int i2, int i3) {
        int[] iArr = new int[i * 2];
        for (int i4 = 0; i4 < i; i4++) {
            m5685a(iArr, i4, i2, i3);
        }
        return iArr;
    }

    /* JADX INFO: renamed from: a */
    public static int m5683a(int[] iArr, int i) {
        return iArr[(i * 2) + 0];
    }

    /* JADX INFO: renamed from: b */
    public static int m5691b(int[] iArr, int i) {
        return iArr[(i * 2) + 1];
    }

    /* JADX INFO: renamed from: a */
    public static void m5685a(int[] iArr, int i, int i2, int i3) {
        int i4 = i * 2;
        iArr[i4 + 0] = i2;
        iArr[i4 + 1] = i3;
    }
}
