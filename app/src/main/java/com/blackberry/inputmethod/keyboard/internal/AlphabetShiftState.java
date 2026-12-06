package com.blackberry.inputmethod.keyboard.internal;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.b */
/* JADX INFO: loaded from: classes.dex */
public final class AlphabetShiftState {

    /* JADX INFO: renamed from: a */
    private static final String TAG = "b";

    /* JADX INFO: renamed from: b */
    private int mState = 0;

    /* JADX INFO: renamed from: a */
    private static String m7312a(int i) {
        switch (i) {
            case 0:
                return "UNSHIFTED";
            case 1:
                return "MANUAL_SHIFTED";
            case 2:
                return "MANUAL_SHIFTED_FROM_AUTO";
            case 3:
                return "AUTOMATIC_SHIFTED";
            case 4:
                return "SHIFT_LOCKED";
            case 5:
                return "SHIFT_LOCK_SHIFTED";
            default:
                return "UNKNOWN";
        }
    }

    /* JADX INFO: renamed from: a */
    public void m7314a(boolean z) {
        int i = this.mState;
        if (!z) {
            this.mState = 0;
            return;
        }
        if (i == 0) {
            this.mState = 1;
            return;
        }
        switch (i) {
            case 3:
                this.mState = 2;
                break;
            case 4:
                this.mState = 5;
                break;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m7315b(boolean z) {
        int i = this.mState;
        if (z) {
            this.mState = 4;
        } else {
            this.mState = 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public void setAutomaticShifted() {
        int i = this.mState;
        this.mState = 3;
    }

    /* JADX INFO: renamed from: b */
    public boolean m7316b() {
        return this.mState != 0;
    }

    /* JADX INFO: renamed from: c */
    public boolean m7317c() {
        int i = this.mState;
        return i == 4 || i == 5;
    }

    /* JADX INFO: renamed from: d */
    public boolean m7318d() {
        return this.mState == 5;
    }

    /* JADX INFO: renamed from: e */
    public boolean m7319e() {
        return this.mState == 3;
    }

    /* JADX INFO: renamed from: f */
    public boolean m7320f() {
        int i = this.mState;
        return i == 1 || i == 2 || i == 5;
    }

    /* JADX INFO: renamed from: g */
    public boolean m7321g() {
        return this.mState == 2;
    }

    public String toString() {
        return m7312a(this.mState);
    }
}
