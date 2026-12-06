package com.blackberry.inputmethod.p059e;

import android.view.KeyEvent;

/* JADX INFO: renamed from: com.blackberry.inputmethod.e.h */
/* JADX INFO: loaded from: classes.dex */
public class C0921h implements InterfaceC0922i {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0922i f4668a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC0922i f4669b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC0922i f4670c;

    public C0921h(InterfaceC0922i interfaceC0922i, InterfaceC0922i interfaceC0922i2, InterfaceC0922i interfaceC0922i3) {
        this.f4668a = interfaceC0922i;
        this.f4669b = interfaceC0922i2;
        this.f4670c = interfaceC0922i3;
    }

    @Override // com.blackberry.inputmethod.p059e.InterfaceC0922i
    /* JADX INFO: renamed from: a */
    public InterfaceC0915b.a mo4601a(KeyEvent keyEvent, int i) {
        InterfaceC0915b.a aVarMo4601a = this.f4668a.mo4601a(keyEvent, i);
        if (aVarMo4601a == null) {
            aVarMo4601a = this.f4669b.mo4601a(keyEvent, i);
        }
        return aVarMo4601a == null ? this.f4670c.mo4601a(keyEvent, i) : aVarMo4601a;
    }
}
