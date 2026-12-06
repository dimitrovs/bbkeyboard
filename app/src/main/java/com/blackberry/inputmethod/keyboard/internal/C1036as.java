package com.blackberry.inputmethod.keyboard.internal;

import android.content.res.TypedArray;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.as */
/* JADX INFO: loaded from: classes.dex */
public class C1036as {

    /* JADX INFO: renamed from: a */
    public final String f6087a;

    /* JADX INFO: renamed from: b */
    public final String[] f6088b;

    /* JADX INFO: renamed from: c */
    public final String[] f6089c;

    /* JADX INFO: renamed from: d */
    public final String[] f6090d;

    public C1036as(String str, TypedArray typedArray, KeyStyle keyStyle) {
        this.f6087a = str;
        this.f6088b = m7287a(keyStyle.mo7099a(typedArray, 2, true), "%");
        this.f6089c = keyStyle.m7463a(typedArray, 3);
        this.f6090d = keyStyle.m7463a(typedArray, 0);
    }

    /* JADX INFO: renamed from: a */
    private String[] m7287a(String[] strArr, String str) {
        boolean z;
        if (strArr == null) {
            return strArr;
        }
        int length = strArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = false;
                break;
            }
            if (strArr[i].equals(str)) {
                z = true;
                break;
            }
            i++;
        }
        if (!z) {
            return strArr;
        }
        int length2 = strArr.length;
        String[] strArr2 = new String[length2 - 1];
        int i2 = 0;
        for (int i3 = 0; i3 < length2; i3++) {
            if (!strArr[i3].equals(str)) {
                strArr2[i2] = strArr[i3];
                i2++;
            }
        }
        return strArr2;
    }

    public String toString() {
        return this.f6087a;
    }
}
