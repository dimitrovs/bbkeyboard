package com.blackberry.inputmethod.keyboard.internal;

import android.util.Log;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@UsedForTesting
public final class MatrixUtils {

    /* JADX INFO: renamed from: a */
    private static final String f5827a = "MatrixUtils";

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.MatrixUtils$a */
    public static class C1016a extends Exception {
        public C1016a(String str) {
            super(str);
            Log.d(MatrixUtils.f5827a, str);
        }
    }

    private MatrixUtils() {
    }

    /* JADX INFO: renamed from: a */
    private static void m7081a(int i, float[][] fArr, float[][] fArr2, int i2) {
        float fAbs = Math.abs(fArr[i][i]);
        int i3 = i;
        for (int i4 = i + 1; i4 < i2; i4++) {
            if (fAbs < Math.abs(fArr[i4][i])) {
                fAbs = Math.abs(fArr[i4][i]);
                i3 = i4;
            }
        }
        if (i3 != i) {
            for (int i5 = 0; i5 < i2; i5++) {
                float f = fArr[i3][i5];
                fArr[i3][i5] = fArr[i][i5];
                fArr[i][i5] = f;
                float f2 = fArr2[i3][i5];
                fArr2[i3][i5] = fArr2[i][i5];
                fArr2[i][i5] = f2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m7082b(int i, float[][] fArr, float[][] fArr2, int i2) throws C1016a {
        float f = fArr[i][i];
        if (f == 0.0f) {
            throw new C1016a("Inverse failed. Invalid pivot");
        }
        for (int i3 = 0; i3 < i2; i3++) {
            float[] fArr3 = fArr[i];
            fArr3[i3] = fArr3[i3] / f;
            float[] fArr4 = fArr2[i];
            fArr4[i3] = fArr4[i3] / f;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            float f2 = fArr[i4][i];
            if (i4 != i) {
                for (int i5 = i; i5 < i2; i5++) {
                    float[] fArr5 = fArr[i4];
                    fArr5[i5] = fArr5[i5] - (fArr[i][i5] * f2);
                }
                for (int i6 = 0; i6 < i2; i6++) {
                    float[] fArr6 = fArr2[i4];
                    fArr6[i6] = fArr6[i6] - (fArr2[i][i6] * f2);
                }
            }
        }
    }

    @UsedForTesting
    public static void inverse(float[][] fArr, float[][] fArr2) throws C1016a {
        int length = fArr.length;
        if (fArr[0].length != length || fArr2.length != length || fArr2[0].length != length) {
            throw new C1016a("--- invalid length. column should be 2 times larger than row.");
        }
        for (int i = 0; i < length; i++) {
            Arrays.fill(fArr2[i], 0.0f);
            fArr2[i][i] = 1.0f;
        }
        for (int i2 = 0; i2 < length; i2++) {
            m7081a(i2, fArr, fArr2, length);
            m7082b(i2, fArr, fArr2, length);
        }
    }

    @UsedForTesting
    public static void multiply(float[][] fArr, float[][] fArr2, float[][] fArr3) throws C1016a {
        if (fArr[0].length != fArr2.length) {
            throw new C1016a("--- invalid length for multiply " + fArr[0].length + ", " + fArr2.length);
        }
        int length = fArr.length;
        int length2 = fArr[0].length;
        int length3 = fArr2[0].length;
        if (fArr3.length != length || fArr3[0].length != length3) {
            throw new C1016a("--- invalid length of retval " + fArr3.length + ", " + fArr3[0].length);
        }
        for (int i = 0; i < length; i++) {
            Arrays.fill(fArr3[i], 0.0f);
            for (int i2 = 0; i2 < length3; i2++) {
                for (int i3 = 0; i3 < length2; i3++) {
                    float[] fArr4 = fArr3[i];
                    fArr4[i2] = fArr4[i2] + (fArr[i][i3] * fArr2[i3][i2]);
                }
            }
        }
    }

    @UsedForTesting
    public static void dump(String str, float[][] fArr) {
        int length = fArr[0].length;
        Log.d(f5827a, "Dump matrix: " + str);
        Log.d(f5827a, "/*---------------------");
        StringBuilder sb = new StringBuilder();
        for (float[] fArr2 : fArr) {
            sb.setLength(0);
            for (int i = 0; i < length; i++) {
                sb.append(String.format("%4f", Float.valueOf(fArr2[i])));
                sb.append(' ');
            }
            Log.d(f5827a, sb.toString());
        }
        Log.d(f5827a, "---------------------*/");
    }
}
