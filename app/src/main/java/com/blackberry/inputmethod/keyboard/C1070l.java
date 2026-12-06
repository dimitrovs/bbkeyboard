package com.blackberry.inputmethod.keyboard;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1070l extends KeyDetector {

    /* JADX INFO: renamed from: a */
    private final int f6307a;

    /* JADX INFO: renamed from: b */
    private final int f6308b;

    @Override // com.blackberry.inputmethod.keyboard.KeyDetector
    /* JADX INFO: renamed from: b */
    public boolean alwaysAllowsKeySelectionByDraggingFinger() {
        return true;
    }

    public C1070l(float f) {
        this.f6307a = (int) (f * f);
        this.f6308b = this.f6307a * 2;
    }

    @Override // com.blackberry.inputmethod.keyboard.KeyDetector
    /* JADX INFO: renamed from: a */
    public Key detectHitKey(int i, int i2) {
        Keyboard keyboardA = getKeyboard();
        Key key = null;
        if (keyboardA == null) {
            return null;
        }
        int iA = m6588a(i);
        int iB = m6593b(i2);
        int i3 = i2 < 0 ? this.f6308b : this.f6307a;
        for (Key key2 : keyboardA.getSortedKeys()) {
            int iSquaredDistanceToEdge = key2.squaredDistanceToEdge(iA, iB);
            if (iSquaredDistanceToEdge < i3) {
                key = key2;
                i3 = iSquaredDistanceToEdge;
            }
        }
        return key;
    }
}
