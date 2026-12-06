package com.blackberry.inputmethod.keyboard.internal;

import com.blackberry.inputmethod.core.utils.ResizableIntArray;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1053l {

    /* JADX INFO: renamed from: d */
    private final GestureStrokeDrawingParams f6145d;

    /* JADX INFO: renamed from: e */
    private int f6146e;

    /* JADX INFO: renamed from: f */
    private int f6147f;

    /* JADX INFO: renamed from: h */
    private int f6149h;

    /* JADX INFO: renamed from: i */
    private int f6150i;

    /* JADX INFO: renamed from: j */
    private int f6151j;

    /* JADX INFO: renamed from: k */
    private double f6152k;

    /* JADX INFO: renamed from: a */
    private final ResizableIntArray f6142a = new ResizableIntArray(256);

    /* JADX INFO: renamed from: b */
    private final ResizableIntArray f6143b = new ResizableIntArray(256);

    /* JADX INFO: renamed from: c */
    private final ResizableIntArray f6144c = new ResizableIntArray(256);

    /* JADX INFO: renamed from: g */
    private final C1060s f6148g = new C1060s();

    /* JADX INFO: renamed from: a */
    private static double m7366a(double d, double d2) {
        double d3 = d - d2;
        while (d3 > 3.141592653589793d) {
            d3 -= 6.283185307179586d;
        }
        while (d3 < -3.141592653589793d) {
            d3 += 6.283185307179586d;
        }
        return d3;
    }

    public C1053l(GestureStrokeDrawingParams gestureStrokeDrawingParams) {
        this.f6145d = gestureStrokeDrawingParams;
    }

    /* JADX INFO: renamed from: b */
    private void m7368b() {
        this.f6146e++;
        this.f6147f = 0;
        this.f6149h = 0;
        this.f6142a.m5578c(0);
        this.f6143b.m5578c(0);
        this.f6144c.m5578c(0);
    }

    /* JADX INFO: renamed from: a */
    public int m7369a() {
        return this.f6146e;
    }

    /* JADX INFO: renamed from: a */
    public void m7371a(int i, int i2, int i3) {
        m7368b();
        m7373b(i, i2, i3);
    }

    /* JADX INFO: renamed from: a */
    private boolean m7367a(int i, int i2) {
        this.f6152k += Math.hypot(i - this.f6150i, i2 - this.f6151j);
        this.f6150i = i;
        this.f6151j = i2;
        boolean z = this.f6142a.m5570a() == 0;
        if (this.f6152k < this.f6145d.mMinSamplingDistance && !z) {
            return false;
        }
        this.f6152k = 0.0d;
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m7373b(int i, int i2, int i3) {
        if (m7367a(i, i2)) {
            this.f6142a.m5575b(i3);
            this.f6143b.m5575b(i);
            this.f6144c.m5575b(i2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m7372a(ResizableIntArray resizableIntArray, ResizableIntArray resizableIntArray2, ResizableIntArray resizableIntArray3, ResizableIntArray resizableIntArray4) {
        int iM5570a = this.f6142a.m5570a();
        int i = this.f6147f;
        int i2 = iM5570a - i;
        if (i2 <= 0) {
            return;
        }
        resizableIntArray.m5574a(this.f6142a, i, i2);
        resizableIntArray2.m5574a(this.f6143b, this.f6147f, i2);
        resizableIntArray3.m5574a(this.f6144c, this.f6147f, i2);
        this.f6147f = this.f6142a.m5570a();
    }

    /* JADX INFO: renamed from: a */
    public int m7370a(int i, ResizableIntArray resizableIntArray, ResizableIntArray resizableIntArray2, ResizableIntArray resizableIntArray3, ResizableIntArray resizableIntArray4) {
        int iM5570a = this.f6142a.m5570a();
        int[] iArrM5577b = this.f6142a.m5577b();
        int[] iArrM5577b2 = this.f6143b.m5577b();
        int[] iArrM5577b3 = this.f6144c.m5577b();
        this.f6148g.m7412a(iArrM5577b2, iArrM5577b3, 0, iM5570a);
        int i2 = this.f6149h + 1;
        int i3 = i;
        int i4 = i3;
        while (i2 < iM5570a) {
            int i5 = i2 - 1;
            int i6 = i2 + 1;
            this.f6149h = i5;
            this.f6148g.m7411a(i5 - 1, i5, i2, i6);
            int iMin = Math.min(this.f6145d.mMaxInterpolationSegments, Math.max((int) Math.ceil(Math.abs(m7366a(Math.atan2(this.f6148g.f6226h, this.f6148g.f6225g), Math.atan2(this.f6148g.f6224f, this.f6148g.f6223e))) / this.f6145d.mMaxInterpolationAngularThreshold), (int) Math.ceil(Math.hypot(this.f6148g.f6219a - this.f6148g.f6221c, this.f6148g.f6220b - this.f6148g.f6222d) / this.f6145d.mMaxInterpolationDistanceThreshold)));
            int iM5571a = resizableIntArray.m5571a(i4);
            int i7 = iArrM5577b[i2] - iArrM5577b[i5];
            int i8 = i4 + 1;
            int i9 = 1;
            while (i9 < iMin) {
                float f = i9 / iMin;
                this.f6148g.m7410a(f);
                resizableIntArray.m5572a(i8, ((int) (i7 * f)) + iM5571a);
                resizableIntArray2.m5572a(i8, (int) this.f6148g.f6227i);
                resizableIntArray3.m5572a(i8, (int) this.f6148g.f6228j);
                i8++;
                i9++;
                iM5570a = iM5570a;
            }
            resizableIntArray.m5572a(i8, iArrM5577b[i2]);
            resizableIntArray2.m5572a(i8, iArrM5577b2[i2]);
            resizableIntArray3.m5572a(i8, iArrM5577b3[i2]);
            i3 = i4;
            i4 = i8;
            i2 = i6;
            iM5570a = iM5570a;
        }
        return i3;
    }
}
