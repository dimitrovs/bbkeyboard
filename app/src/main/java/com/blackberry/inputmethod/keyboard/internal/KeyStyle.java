package com.blackberry.inputmethod.keyboard.internal;

import android.content.res.TypedArray;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.z */
/* JADX INFO: loaded from: classes.dex */
public abstract class KeyStyle {

    /* JADX INFO: renamed from: a */
    private final KeyboardTextsSet f6294a;

    /* JADX INFO: renamed from: a */
    public abstract int getInt(TypedArray typedArray, int i, int i2);

    /* JADX INFO: renamed from: a */
    public abstract String[] mo7099a(TypedArray typedArray, int i, boolean z);

    /* JADX INFO: renamed from: b */
    public abstract String mo7100b(TypedArray typedArray, int i);

    /* JADX INFO: renamed from: c */
    public abstract int getFlags(TypedArray typedArray, int i);

    /* JADX INFO: renamed from: a */
    public String[] m7463a(TypedArray typedArray, int i) {
        return mo7099a(typedArray, i, false);
    }

    protected KeyStyle(KeyboardTextsSet keyboardTextsSet) {
        this.f6294a = keyboardTextsSet;
    }

    /* JADX INFO: renamed from: d */
    protected String m7465d(TypedArray typedArray, int i) {
        if (typedArray.hasValue(i)) {
            return this.f6294a.m7263b(typedArray.getString(i));
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    protected String[] m7464b(TypedArray typedArray, int i, boolean z) {
        if (!typedArray.hasValue(i)) {
            return null;
        }
        boolean z2 = z && this.f6294a.m7262a();
        return MoreKeySpec.m7281a(this.f6294a.m7258a(typedArray.getString(i), z2), z2);
    }
}
