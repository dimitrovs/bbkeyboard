package com.blackberry.inputmethod.keyboard.internal;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.ay */
/* JADX INFO: loaded from: classes.dex */
public final class C1042ay {

    /* JADX INFO: renamed from: a */
    private final int f6107a;

    /* JADX INFO: renamed from: b */
    private final int f6108b;

    /* JADX INFO: renamed from: c */
    private long f6109c;

    /* JADX INFO: renamed from: d */
    private long f6110d;

    /* JADX INFO: renamed from: e */
    private long f6111e;

    public C1042ay(int i, int i2) {
        this.f6107a = i;
        this.f6108b = i2;
    }

    /* JADX INFO: renamed from: a */
    public boolean m7309a(long j) {
        return j - this.f6110d < ((long) this.f6107a);
    }

    /* JADX INFO: renamed from: b */
    private boolean m7306b() {
        return this.f6109c >= this.f6111e;
    }

    /* JADX INFO: renamed from: a */
    public void m7308a(int i, long j) {
        if (Character.isLetter(i)) {
            if (m7306b() || j - this.f6109c < this.f6107a) {
                this.f6110d = j;
            }
        } else if (j - this.f6110d < this.f6107a) {
            this.f6110d = j;
        }
        this.f6109c = j;
    }

    /* JADX INFO: renamed from: b */
    public void m7310b(long j) {
        this.f6111e = j;
    }

    /* JADX INFO: renamed from: a */
    public long m7307a() {
        return this.f6110d;
    }

    /* JADX INFO: renamed from: c */
    public boolean m7311c(long j) {
        return !m7306b() && j - this.f6111e < ((long) this.f6108b);
    }
}
