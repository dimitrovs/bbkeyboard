package com.blackberry.inputmethod.core.utils;

import java.util.Arrays;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.af */
/* JADX INFO: loaded from: classes.dex */
public final class ResizableIntArray {

    /* JADX INFO: renamed from: a */
    private int[] f4485a;

    /* JADX INFO: renamed from: b */
    private int f4486b;

    public ResizableIntArray(int i) {
        m5579d(i);
    }

    /* JADX INFO: renamed from: a */
    public int m5571a(int i) {
        if (i < this.f4486b) {
            return this.f4485a[i];
        }
        throw new ArrayIndexOutOfBoundsException("length=" + this.f4486b + "; index=" + i);
    }

    /* JADX INFO: renamed from: a */
    public void m5572a(int i, int i2) {
        if (i < this.f4486b) {
            this.f4485a[i] = i2;
        } else {
            this.f4486b = i;
            m5575b(i2);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m5575b(int i) {
        int i2 = this.f4486b;
        int i3 = i2 + 1;
        m5569g(i3);
        this.f4485a[i2] = i;
        this.f4486b = i3;
    }

    /* JADX INFO: renamed from: f */
    private int m5568f(int i) {
        int length = this.f4485a.length;
        if (length >= i) {
            return 0;
        }
        int i2 = length * 2;
        return i > i2 ? i : i2;
    }

    /* JADX INFO: renamed from: g */
    private void m5569g(int i) {
        int iM5568f = m5568f(i);
        if (iM5568f > 0) {
            this.f4485a = Arrays.copyOf(this.f4485a, iM5568f);
        }
    }

    /* JADX INFO: renamed from: a */
    public int m5570a() {
        return this.f4486b;
    }

    /* JADX INFO: renamed from: c */
    public void m5578c(int i) {
        m5569g(i);
        this.f4486b = i;
    }

    /* JADX INFO: renamed from: d */
    public void m5579d(int i) {
        this.f4485a = new int[i];
        this.f4486b = 0;
    }

    /* JADX INFO: renamed from: b */
    public int[] m5577b() {
        return this.f4485a;
    }

    /* JADX INFO: renamed from: a */
    public void m5573a(ResizableIntArray resizableIntArray) {
        this.f4485a = resizableIntArray.f4485a;
        this.f4486b = resizableIntArray.f4486b;
    }

    /* JADX INFO: renamed from: b */
    public void m5576b(ResizableIntArray resizableIntArray) {
        int iM5568f = m5568f(resizableIntArray.f4486b);
        if (iM5568f > 0) {
            this.f4485a = new int[iM5568f];
        }
        System.arraycopy(resizableIntArray.f4485a, 0, this.f4485a, 0, resizableIntArray.f4486b);
        this.f4486b = resizableIntArray.f4486b;
    }

    /* JADX INFO: renamed from: a */
    public void m5574a(ResizableIntArray resizableIntArray, int i, int i2) {
        if (i2 == 0) {
            return;
        }
        int i3 = this.f4486b;
        int i4 = i3 + i2;
        m5569g(i4);
        System.arraycopy(resizableIntArray.f4485a, i, this.f4485a, i3, i2);
        this.f4486b = i4;
    }

    /* JADX INFO: renamed from: e */
    public void m5580e(int i) {
        int[] iArr = this.f4485a;
        System.arraycopy(iArr, i, iArr, 0, this.f4486b - i);
        this.f4486b -= i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.f4486b; i++) {
            if (i != 0) {
                sb.append(",");
            }
            sb.append(this.f4485a[i]);
        }
        return "[" + ((Object) sb) + "]";
    }
}
