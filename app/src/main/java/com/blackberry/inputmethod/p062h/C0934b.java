package com.blackberry.inputmethod.p062h;

import com.blackberry.inputmethod.core.utils.C0861ab;

/* JADX INFO: renamed from: com.blackberry.inputmethod.h.b */
/* JADX INFO: loaded from: classes.dex */
public class C0934b {

    /* JADX INFO: renamed from: g */
    private static final String f4848g = "b";

    /* JADX INFO: renamed from: a */
    final long f4849a = 5000;

    /* JADX INFO: renamed from: b */
    boolean f4850b;

    /* JADX INFO: renamed from: c */
    long f4851c;

    /* JADX INFO: renamed from: d */
    long f4852d;

    /* JADX INFO: renamed from: e */
    long f4853e;

    /* JADX INFO: renamed from: f */
    int f4854f;

    /* JADX INFO: renamed from: a */
    public void m6078a() {
        this.f4850b = false;
        this.f4851c = 0L;
        this.f4852d = 0L;
        this.f4853e = 0L;
        this.f4854f = 0;
    }

    /* JADX INFO: renamed from: b */
    void m6080b() {
        if (this.f4850b) {
            this.f4853e += this.f4852d - this.f4851c;
            this.f4851c = 0L;
            this.f4852d = 0L;
            this.f4850b = false;
        }
    }

    /* JADX INFO: renamed from: c */
    long m6081c() {
        return this.f4853e;
    }

    /* JADX INFO: renamed from: d */
    int m6082d() {
        return this.f4854f;
    }

    /* JADX INFO: renamed from: e */
    boolean m6083e() {
        return m6082d() == 0;
    }

    /* JADX INFO: renamed from: a */
    void m6079a(long j, int i) {
        if (i < 0) {
            throw new IllegalArgumentException("expecting newEventCount >= 0");
        }
        long j2 = this.f4852d;
        if (j < j2) {
            C0861ab.m5530b(f4848g, "expecting currentTime to be monotonic");
            return;
        }
        this.f4854f += i;
        if (this.f4850b) {
            if (j - j2 > this.f4849a) {
                this.f4853e += j2 - this.f4851c;
                this.f4851c = j;
            }
            this.f4852d = j;
            return;
        }
        this.f4850b = true;
        this.f4851c = j;
        this.f4852d = j;
    }
}
