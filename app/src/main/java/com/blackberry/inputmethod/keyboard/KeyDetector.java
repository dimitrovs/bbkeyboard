package com.blackberry.inputmethod.keyboard;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.d */
/* JADX INFO: loaded from: classes.dex */
public class KeyDetector {

    /* JADX INFO: renamed from: a */
    private final int mKeyHysteresisDistanceSquared;

    /* JADX INFO: renamed from: b */
    private final int mKeyHysteresisDistanceForSlidingModifierSquared;

    /* JADX INFO: renamed from: c */
    private Keyboard mKeyboard;

    /* JADX INFO: renamed from: d */
    private int mCorrectionX;

    /* JADX INFO: renamed from: e */
    private int mCorrectionY;

    /* JADX INFO: renamed from: b */
    public boolean alwaysAllowsKeySelectionByDraggingFinger() {
        return false;
    }

    public KeyDetector() {
        this(0.0f, 0.0f);
    }

    public KeyDetector(float f, float f2) {
        this.mKeyHysteresisDistanceSquared = (int) (f * f);
        this.mKeyHysteresisDistanceForSlidingModifierSquared = (int) (f2 * f2);
    }

    /* JADX INFO: renamed from: a */
    public void setKeyboard(Keyboard keyboard, float f, float f2) {
        if (keyboard == null) {
            throw new NullPointerException();
        }
        this.mCorrectionX = (int) f;
        this.mCorrectionY = (int) f2;
        this.mKeyboard = keyboard;
    }

    /* JADX INFO: renamed from: a */
    public int getKeyHysteresisDistanceSquared(boolean z) {
        return z ? this.mKeyHysteresisDistanceForSlidingModifierSquared : this.mKeyHysteresisDistanceSquared;
    }

    /* JADX INFO: renamed from: a */
    public int m6588a(int i) {
        return i + this.mCorrectionX;
    }

    /* JADX INFO: renamed from: b */
    public int m6593b(int i) {
        return i + this.mCorrectionY;
    }

    /* JADX INFO: renamed from: a */
    public Keyboard getKeyboard() {
        return this.mKeyboard;
    }

    /* JADX INFO: renamed from: a */
    public Key detectHitKey(int i, int i2) {
        int iSquaredDistanceToEdge;
        Key key = null;
        if (this.mKeyboard == null) {
            return null;
        }
        int iM6588a = m6588a(i);
        int iM6593b = m6593b(i2);
        int i3 = Integer.MAX_VALUE;
        for (Key key2 : this.mKeyboard.getNearestKeys(iM6588a, iM6593b)) {
            if (key2.isOnKey(iM6588a, iM6593b) && (iSquaredDistanceToEdge = key2.squaredDistanceToEdge(iM6588a, iM6593b)) <= i3 && (key == null || iSquaredDistanceToEdge < i3 || key2.m6232c() > key.m6232c())) {
                key = key2;
                i3 = iSquaredDistanceToEdge;
            }
        }
        return key;
    }
}
