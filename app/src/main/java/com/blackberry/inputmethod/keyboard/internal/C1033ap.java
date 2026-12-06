package com.blackberry.inputmethod.keyboard.internal;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.ap */
/* JADX INFO: loaded from: classes.dex */
class C1033ap {

    /* JADX INFO: renamed from: a */
    protected static final String f6077a = "ap";

    /* JADX INFO: renamed from: b */
    protected final String f6078b;

    /* JADX INFO: renamed from: c */
    protected int f6079c = 0;

    /* JADX INFO: renamed from: a */
    protected String mo7271a(int i) {
        switch (i) {
            case 0:
                return "RELEASING";
            case 1:
                return "PRESSING";
            case 2:
                return "CHORDING";
            default:
                return "UNKNOWN";
        }
    }

    public C1033ap(String str) {
        this.f6078b = str;
    }

    /* JADX INFO: renamed from: a */
    public void m7272a() {
        int i = this.f6079c;
        this.f6079c = 1;
    }

    /* JADX INFO: renamed from: b */
    public void m7273b() {
        int i = this.f6079c;
        this.f6079c = 0;
    }

    /* JADX INFO: renamed from: c */
    public void mo7274c() {
        if (this.f6079c == 1) {
            this.f6079c = 2;
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m7275d() {
        return this.f6079c == 1;
    }

    /* JADX INFO: renamed from: e */
    public boolean m7276e() {
        return this.f6079c == 0;
    }

    /* JADX INFO: renamed from: f */
    public boolean m7277f() {
        return this.f6079c == 2;
    }

    public String toString() {
        return mo7271a(this.f6079c);
    }
}
