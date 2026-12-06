package com.blackberry.inputmethod.keyboard.internal;

import com.blackberry.inputmethod.annotations.UsedForTesting;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.ax */
/* JADX INFO: loaded from: classes.dex */
public final class TouchPositionCorrection {

    /* JADX INFO: renamed from: a */
    private boolean mEnabled;

    /* JADX INFO: renamed from: b */
    private float[] mXs;

    /* JADX INFO: renamed from: c */
    private float[] mYs;

    /* JADX INFO: renamed from: d */
    private float[] mRadii;

    /* JADX INFO: renamed from: a */
    public void load(String[] strArr) {
        boolean z;
        int length = strArr.length;
        if (length % 3 != 0) {
            return;
        }
        int i = length / 3;
        this.mXs = new float[i];
        this.mYs = new float[i];
        this.mRadii = new float[i];
        int i2 = 0;
        while (true) {
            z = true;
            if (i2 >= length) {
                break;
            }
            try {
                int i3 = i2 % 3;
                int i4 = i2 / 3;
                float f = Float.parseFloat(strArr[i2]);
                if (i3 == 0) {
                    this.mXs[i4] = f;
                } else if (i3 == 1) {
                    this.mYs[i4] = f;
                } else {
                    this.mRadii[i4] = f;
                }
                i2++;
            } catch (NumberFormatException unused) {
                this.mEnabled = false;
                this.mXs = null;
                this.mYs = null;
                this.mRadii = null;
                return;
            }
            this.mEnabled = false;
            this.mXs = null;
            this.mYs = null;
            this.mRadii = null;
            return;
        }
        if (length <= 0) {
            z = false;
        }
        this.mEnabled = z;
    }

    @UsedForTesting
    public void setEnabled(boolean z) {
        this.mEnabled = z;
    }
}
