package com.blackberry.inputmethod.core;

import android.view.KeyEvent;
import com.blackberry.inputmethod.core.utils.C0863ad;
import com.blackberry.inputmethod.core.utils.LeakGuardHandlerWrapper;
import com.blackberry.inputmethod.p059e.C0914a;
import com.blackberry.inputmethod.p059e.InterfaceC0915b;
import com.blackberry.inputmethod.p059e.InterfaceC0922i;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.v */
/* JADX INFO: loaded from: classes.dex */
public final class HandlerC0907v extends LeakGuardHandlerWrapper<BlackBerryIME> implements InterfaceC0922i {

    /* JADX INFO: renamed from: a */
    private int f4578a;

    /* JADX INFO: renamed from: b */
    private String f4579b;

    /* JADX INFO: renamed from: c */
    private int f4580c;

    /* JADX INFO: renamed from: d */
    private boolean f4581d;

    /* JADX INFO: renamed from: e */
    private boolean f4582e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC0842u f4583f;

    /* JADX INFO: renamed from: f */
    public InterfaceC0922i m5801f() {
        return this;
    }

    public HandlerC0907v(BlackBerryIME blackBerryIME, InterfaceC0842u interfaceC0842u) {
        super(blackBerryIME);
        this.f4578a = 0;
        this.f4579b = null;
        this.f4580c = -1;
        this.f4581d = false;
        this.f4583f = interfaceC0842u;
    }

    /* JADX INFO: renamed from: a */
    public void m5796a(C0914a c0914a) {
        if (!c0914a.m5927h()) {
            m5795a();
            return;
        }
        this.f4581d = true;
        int i = c0914a.f4625c;
        if (this.f4578a == i) {
            this.f4580c++;
            if (this.f4580c >= this.f4583f.mo5390b(this.f4579b).length) {
                this.f4580c = -1;
            }
        } else {
            this.f4580c = -1;
            this.f4579b = String.valueOf(Character.toChars(c0914a.f4623a));
            this.f4578a = i;
        }
        getOwnerInstance().f3244b.m4179h();
    }

    /* JADX INFO: renamed from: a */
    public void m5795a() {
        if (m5799d()) {
            m5797b();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m5797b() {
        BlackBerryIME blackBerryIMEV = getOwnerInstance();
        blackBerryIMEV.f3244b.m4184m();
        blackBerryIMEV.m4112b();
        this.f4578a = 0;
        this.f4579b = null;
        this.f4580c = -1;
        this.f4581d = false;
    }

    /* JADX INFO: renamed from: a */
    private String m5794a(String str, int i) {
        String[] strArrMo5390b = this.f4583f.mo5390b(str);
        if (i >= strArrMo5390b.length) {
            i = -1;
        }
        return i == -1 ? str : strArrMo5390b[i];
    }

    /* JADX INFO: renamed from: c */
    public void m5798c() {
        this.f4582e = C0863ad.m5558m();
    }

    /* JADX INFO: renamed from: d */
    public boolean m5799d() {
        return this.f4581d;
    }

    /* JADX INFO: renamed from: e */
    public boolean m5800e() {
        return this.f4582e;
    }

    @Override // com.blackberry.inputmethod.p059e.InterfaceC0922i
    /* JADX INFO: renamed from: a */
    public InterfaceC0915b.a mo4601a(KeyEvent keyEvent, int i) {
        int i2;
        String strValueOf;
        boolean z;
        boolean z2;
        if (!m5800e() || keyEvent.getDeviceId() != 0) {
            return null;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode != 0 && this.f4578a == keyCode) {
            int i3 = this.f4580c + 1;
            strValueOf = this.f4579b;
            i2 = i3;
            z = true;
            z2 = true;
        } else {
            i2 = -1;
            strValueOf = String.valueOf(Character.toChars(keyEvent.getUnicodeChar(i)));
            if (this.f4583f.mo5390b(strValueOf) != null) {
                z = true;
                z2 = false;
            } else {
                z = false;
                z2 = false;
            }
        }
        if (z) {
            return new InterfaceC0915b.a(m5794a(strValueOf, i2).codePointAt(0), z2, true);
        }
        return null;
    }
}
