package com.blackberry.inputmethod.core;

import com.blackberry.inputmethod.annotations.UsedForTesting;
import com.blackberry.inputmethod.core.utils.ResizableIntArray;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.m */
/* JADX INFO: loaded from: classes.dex */
public final class C0697m {

    /* JADX INFO: renamed from: a */
    private static final String f3646a = "m";

    /* JADX INFO: renamed from: b */
    private final int f3647b;

    /* JADX INFO: renamed from: c */
    private final ResizableIntArray mPoints;

    /* JADX INFO: renamed from: d */
    private final ResizableIntArray f3649d;

    /* JADX INFO: renamed from: e */
    private final ResizableIntArray f3650e;

    /* JADX INFO: renamed from: f */
    private final ResizableIntArray f3651f;

    /* JADX INFO: renamed from: g */
    private final ResizableIntArray mTime;

    /* JADX INFO: renamed from: h */
    private final ResizableIntArray mIntentionals;

    public C0697m(int i) {
        this.f3647b = i;
        this.mPoints = new ResizableIntArray(i);
        this.f3649d = new ResizableIntArray(i);
        this.f3650e = new ResizableIntArray(i);
        this.f3651f = new ResizableIntArray(i);
        this.mTime = new ResizableIntArray(i);
        this.mIntentionals = new ResizableIntArray(i);
    }

    /* JADX INFO: renamed from: a */
    public void m4695a(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.mPoints.m5572a(i, i2);
        this.f3649d.m5572a(i, i3);
        this.f3650e.m5572a(i, i4);
        this.f3651f.m5572a(i, i5);
        this.mTime.m5572a(i, i6);
        this.mIntentionals.m5572a(i, i7);
    }

    @UsedForTesting
    void addPointer(int i, int i2, int i3, int i4, int i5, int i6) {
        this.mPoints.m5575b(i);
        this.f3649d.m5575b(i2);
        this.f3650e.m5575b(i3);
        this.f3651f.m5575b(i4);
        this.mTime.m5575b(i5);
        this.mIntentionals.m5575b(i6);
    }

    /* JADX INFO: renamed from: a */
    public void m4696a(C0697m c0697m) {
        this.mPoints.m5573a(c0697m.mPoints);
        this.f3649d.m5573a(c0697m.f3649d);
        this.f3650e.m5573a(c0697m.f3650e);
        this.f3651f.m5573a(c0697m.f3651f);
        this.mTime.m5573a(c0697m.mTime);
        this.mIntentionals.m5573a(c0697m.mIntentionals);
    }

    /* JADX INFO: renamed from: b */
    public void m4700b(C0697m c0697m) {
        this.mPoints.m5576b(c0697m.mPoints);
        this.f3649d.m5576b(c0697m.f3649d);
        this.f3650e.m5576b(c0697m.f3650e);
        this.f3651f.m5576b(c0697m.f3651f);
        this.mTime.m5576b(c0697m.mTime);
        this.mIntentionals.m5576b(c0697m.mIntentionals);
    }

    /* JADX INFO: renamed from: a */
    public void m4694a(int i) {
        if (i <= 0) {
            i = 0;
        }
        this.mPoints.m5578c(i);
        this.f3649d.m5578c(i);
        this.f3650e.m5578c(i);
        this.f3651f.m5578c(i);
        this.mTime.m5578c(i);
        this.mIntentionals.m5578c(i);
    }

    /* JADX INFO: renamed from: a */
    public void m4697a(ResizableIntArray resizableIntArray, ResizableIntArray resizableIntArray2, ResizableIntArray resizableIntArray3, ResizableIntArray resizableIntArray4, ResizableIntArray resizableIntArray5, ResizableIntArray resizableIntArray6, int i, int i2) {
        if (i2 == 0) {
            return;
        }
        this.mPoints.m5574a(resizableIntArray2, i, i2);
        this.f3649d.m5574a(resizableIntArray3, i, i2);
        this.f3650e.m5574a(resizableIntArray4, i, i2);
        this.f3651f.m5574a(resizableIntArray5, i, i2);
        this.mTime.m5574a(resizableIntArray, i, i2);
        this.mIntentionals.m5574a(resizableIntArray6, i, i2);
    }

    /* JADX INFO: renamed from: b */
    public void m4699b(int i) {
        this.mPoints.m5580e(i);
        this.f3649d.m5580e(i);
        this.f3650e.m5580e(i);
        this.f3651f.m5580e(i);
        this.mTime.m5580e(i);
        this.mIntentionals.m5580e(i);
    }

    /* JADX INFO: renamed from: c */
    public C0697m m4701c(int i) {
        C0697m c0697m = new C0697m(48);
        c0697m.m4697a(this.mTime, this.mPoints, this.f3649d, this.f3650e, this.f3651f, this.mIntentionals, 0, i);
        return c0697m;
    }

    /* JADX INFO: renamed from: a */
    public void m4693a() {
        int i = this.f3647b;
        this.mPoints.m5579d(i);
        this.f3649d.m5579d(i);
        this.f3650e.m5579d(i);
        this.f3651f.m5579d(i);
        this.mTime.m5579d(i);
        this.mIntentionals.m5579d(i);
    }

    /* JADX INFO: renamed from: b */
    public int m4698b() {
        return this.f3649d.m5570a();
    }

    /* JADX INFO: renamed from: c */
    public int[] m4702c() {
        return this.f3649d.m5577b();
    }

    /* JADX INFO: renamed from: d */
    public int[] m4703d() {
        return this.f3650e.m5577b();
    }

    /* JADX INFO: renamed from: e */
    public int[] m4704e() {
        return this.mIntentionals.m5577b();
    }

    public String toString() {
        return "size=" + m4698b() + " id=" + this.f3651f + " time=" + this.mTime + " code points=" + this.mPoints + " x=" + this.f3649d + " y=" + this.f3650e + " intentionals=" + this.mIntentionals;
    }
}
