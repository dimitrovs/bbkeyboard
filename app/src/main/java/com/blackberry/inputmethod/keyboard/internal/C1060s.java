package com.blackberry.inputmethod.keyboard.internal;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.s */
/* JADX INFO: loaded from: classes.dex */
public final class C1060s {

    /* JADX INFO: renamed from: a */
    public int f6219a;

    /* JADX INFO: renamed from: b */
    public int f6220b;

    /* JADX INFO: renamed from: c */
    public int f6221c;

    /* JADX INFO: renamed from: d */
    public int f6222d;

    /* JADX INFO: renamed from: e */
    public float f6223e;

    /* JADX INFO: renamed from: f */
    public float f6224f;

    /* JADX INFO: renamed from: g */
    public float f6225g;

    /* JADX INFO: renamed from: h */
    public float f6226h;

    /* JADX INFO: renamed from: i */
    public float f6227i;

    /* JADX INFO: renamed from: j */
    public float f6228j;

    /* JADX INFO: renamed from: k */
    private int[] f6229k;

    /* JADX INFO: renamed from: l */
    private int[] f6230l;

    /* JADX INFO: renamed from: m */
    private int f6231m;

    /* JADX INFO: renamed from: n */
    private int f6232n;

    /* JADX INFO: renamed from: a */
    public void m7412a(int[] iArr, int[] iArr2, int i, int i2) {
        this.f6229k = iArr;
        this.f6230l = iArr2;
        this.f6231m = i;
        this.f6232n = i2;
    }

    /* JADX INFO: renamed from: a */
    public void m7411a(int i, int i2, int i3, int i4) {
        int[] iArr = this.f6229k;
        this.f6219a = iArr[i2];
        int[] iArr2 = this.f6230l;
        this.f6220b = iArr2[i2];
        this.f6221c = iArr[i3];
        this.f6222d = iArr2[i3];
        int i5 = this.f6221c;
        int i6 = this.f6219a;
        int i7 = i5 - i6;
        int i8 = this.f6222d;
        int i9 = this.f6220b;
        int i10 = i8 - i9;
        if (i >= this.f6231m) {
            this.f6223e = (i5 - iArr[i]) / 2.0f;
            this.f6224f = (i8 - iArr2[i]) / 2.0f;
        } else if (i4 < this.f6232n) {
            float f = (iArr[i4] - i6) / 2.0f;
            float f2 = (iArr2[i4] - i9) / 2.0f;
            float f3 = i7;
            float f4 = i10;
            float f5 = (f3 * f2) - (f4 * f);
            float f6 = (f * f3) + (f2 * f4);
            float f7 = (1.0f / ((i7 * i7) + (i10 * i10))) / 2.0f;
            this.f6223e = ((f6 * f3) + (f5 * f4)) * f7;
            this.f6224f = f7 * ((f6 * f4) - (f5 * f3));
        } else {
            this.f6223e = i7;
            this.f6224f = i10;
        }
        if (i4 < this.f6232n) {
            this.f6225g = (this.f6229k[i4] - this.f6219a) / 2.0f;
            this.f6226h = (this.f6230l[i4] - this.f6220b) / 2.0f;
            return;
        }
        if (i >= this.f6231m) {
            float f8 = (this.f6221c - this.f6229k[i]) / 2.0f;
            float f9 = (this.f6222d - this.f6230l[i]) / 2.0f;
            float f10 = i7;
            float f11 = i10;
            float f12 = (f10 * f9) - (f11 * f8);
            float f13 = (f8 * f10) + (f9 * f11);
            float f14 = (1.0f / ((i7 * i7) + (i10 * i10))) / 2.0f;
            this.f6225g = ((f13 * f10) + (f12 * f11)) * f14;
            this.f6226h = f14 * ((f13 * f11) - (f12 * f10));
            return;
        }
        this.f6225g = i7;
        this.f6226h = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m7410a(float f) {
        float f2 = 1.0f - f;
        float f3 = 2.0f * f;
        float f4 = 1.0f + f3;
        float f5 = 3.0f - f3;
        float f6 = f2 * f2;
        float f7 = f * f;
        this.f6227i = (((this.f6219a * f4) + (this.f6223e * f)) * f6) + (((this.f6221c * f5) - (this.f6225g * f2)) * f7);
        this.f6228j = (((f4 * this.f6220b) + (f * this.f6224f)) * f6) + (((f5 * this.f6222d) - (f2 * this.f6226h)) * f7);
    }
}
