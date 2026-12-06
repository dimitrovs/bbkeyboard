package com.blackberry.inputmethod.keyboard.internal;

import android.content.res.Resources;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.f */
/* JADX INFO: loaded from: classes.dex */
public final class BogusMoveEventDetector {

    /* JADX INFO: renamed from: b */
    private static final String TAG = "f";

    /* JADX INFO: renamed from: c */
    private static boolean f6121c;

    /* JADX INFO: renamed from: a */
    int mAccumulatedDistanceFromDownKey;

    /* JADX INFO: renamed from: d */
    private int f6123d;

    /* JADX INFO: renamed from: e */
    private int f6124e;

    /* JADX INFO: renamed from: f */
    private int f6125f;

    /* JADX INFO: renamed from: g */
    private int f6126g;

    /* JADX INFO: renamed from: a */
    public static void init(Resources resources) {
        int integer = resources.getInteger(R.integer.config_screen_metrics);
        boolean z = true;
        boolean z2 = integer == 2;
        boolean z3 = integer == 3;
        boolean z4 = resources.getDisplayMetrics().densityDpi < 240;
        if (!z2 && (!z3 || !z4)) {
            z = false;
        }
        f6121c = z;
    }

    /* JADX INFO: renamed from: a */
    public void m7337a(int i, int i2) {
        float fHypot = (float) Math.hypot(i, i2);
        this.f6123d = (int) (0.53f * fHypot);
        this.f6124e = (int) (fHypot * 1.14f);
    }

    /* JADX INFO: renamed from: b */
    public void m7339b(int i, int i2) {
        this.f6125f = i;
        this.f6126g = i2;
    }

    /* JADX INFO: renamed from: a */
    public void onDownKey() {
        this.mAccumulatedDistanceFromDownKey = 0;
    }

    /* JADX INFO: renamed from: a */
    public void onMoveKey(int i) {
        this.mAccumulatedDistanceFromDownKey += i;
    }

    /* JADX INFO: renamed from: c */
    public boolean m7340c(int i, int i2) {
        return f6121c && Math.abs(i - this.f6125f) >= Math.abs(i2 - this.f6126g) && this.mAccumulatedDistanceFromDownKey >= this.f6123d;
    }

    /* JADX INFO: renamed from: b */
    public int getAccumulatedDistanceFromDownKey() {
        return this.mAccumulatedDistanceFromDownKey;
    }

    /* JADX INFO: renamed from: d */
    public int getDistanceFromDownEvent(int i, int i2) {
        return getDistance(i, i2, this.f6125f, this.f6126g);
    }

    /* JADX INFO: renamed from: a */
    private static int getDistance(int i, int i2, int i3, int i4) {
        return (int) Math.hypot(i - i3, i2 - i4);
    }

    /* JADX INFO: renamed from: e */
    public boolean m7342e(int i, int i2) {
        return f6121c && getDistanceFromDownEvent(i, i2) < this.f6124e;
    }
}
