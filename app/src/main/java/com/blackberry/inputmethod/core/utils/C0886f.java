package com.blackberry.inputmethod.core.utils;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0886f {
    /* JADX INFO: renamed from: a */
    public static <E> ArrayList<E> m5681a(E[] eArr, int i, int i2) {
        if (eArr == null) {
            throw new NullPointerException();
        }
        if (i < 0 || i > i2 || i2 > eArr.length) {
            throw new IllegalArgumentException();
        }
        ArrayList<E> arrayList = new ArrayList<>(i2 - i);
        while (i < i2) {
            arrayList.add(eArr[i]);
            i++;
        }
        return arrayList;
    }
}
