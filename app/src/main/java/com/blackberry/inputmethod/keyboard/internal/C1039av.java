package com.blackberry.inputmethod.keyboard.internal;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.av */
/* JADX INFO: loaded from: classes.dex */
final class C1039av extends C1033ap {
    public C1039av(String str) {
        super(str);
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.C1033ap
    /* JADX INFO: renamed from: c */
    public void mo7274c() {
        int i = this.f6079c;
        if (i == 1) {
            this.f6079c = 2;
        } else if (i == 3) {
            this.f6079c = 4;
        }
    }

    /* JADX INFO: renamed from: g */
    public void m7300g() {
        int i = this.f6079c;
        this.f6079c = 3;
    }

    /* JADX INFO: renamed from: h */
    public boolean m7301h() {
        return this.f6079c == 3;
    }

    /* JADX INFO: renamed from: i */
    public boolean m7302i() {
        return this.f6079c == 4;
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.C1033ap
    public String toString() {
        return mo7271a(this.f6079c);
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.C1033ap
    /* JADX INFO: renamed from: a */
    protected String mo7271a(int i) {
        switch (i) {
            case 3:
                return "PRESSING_ON_SHIFTED";
            case 4:
                return "IGNORING";
            default:
                return super.mo7271a(i);
        }
    }
}
