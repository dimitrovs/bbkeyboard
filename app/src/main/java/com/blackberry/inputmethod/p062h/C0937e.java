package com.blackberry.inputmethod.p062h;

import com.blackberry.inputmethod.core.EnumC0690f;

/* JADX INFO: renamed from: com.blackberry.inputmethod.h.e */
/* JADX INFO: loaded from: classes.dex */
class C0937e {

    /* JADX INFO: renamed from: a */
    boolean f4865a = false;

    /* JADX INFO: renamed from: b */
    EnumC0690f f4866b = EnumC0690f.UNKNOWN;

    /* JADX INFO: renamed from: c */
    private C0938f f4867c;

    public C0937e(C0938f c0938f) {
        this.f4867c = null;
        this.f4867c = c0938f;
    }

    /* JADX INFO: renamed from: a */
    public void m6091a() {
        if (!this.f4865a || this.f4866b == EnumC0690f.UNKNOWN) {
            return;
        }
        this.f4865a = false;
        this.f4867c.m6113a(C0933a.m6075a(C0933a.b.BACKSPACE_RUN_COUNT, this.f4866b), 1L);
    }

    /* JADX INFO: renamed from: a */
    public void m6092a(EnumC0690f enumC0690f) {
        if (this.f4865a) {
            this.f4865a = false;
            this.f4867c.m6113a(C0933a.m6075a(C0933a.b.BACKSPACE_RUN_COUNT, enumC0690f), 1L);
        }
    }
}
