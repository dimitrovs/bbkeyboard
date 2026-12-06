package com.blackberry.inputmethod.core.settings;

import com.blackberry.inputmethod.core.EnumC0690f;
import com.blackberry.inputmethod.p062h.C0933a;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.settings.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0808h {

    /* JADX INFO: renamed from: a */
    private final String[] f4213a = new String[3];

    public C0808h(C0933a.b bVar) {
        this.f4213a[0] = C0933a.m6075a(bVar, EnumC0690f.SOFTWARE);
        this.f4213a[1] = C0933a.m6075a(bVar, EnumC0690f.HARDWARE);
        this.f4213a[2] = C0933a.m6075a(bVar, EnumC0690f.EXTERNAL);
    }

    /* JADX INFO: renamed from: a */
    public String[] m5213a() {
        return m5214a(3);
    }

    /* JADX INFO: renamed from: a */
    public String[] m5214a(int i) {
        if (i == 3) {
            return (String[]) this.f4213a.clone();
        }
        return new String[]{this.f4213a[i]};
    }
}
