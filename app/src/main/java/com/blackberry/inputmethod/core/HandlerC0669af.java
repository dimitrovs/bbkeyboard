package com.blackberry.inputmethod.core;

import com.blackberry.inputmethod.core.utils.LeakGuardHandlerWrapper;
import com.blackberry.inputmethod.keyboard.KeyboardSwitcher;
import com.blackberry.inputmethod.p059e.C0914a;
import com.blackberry.inputmethod.p059e.InterfaceC0915b;
import com.blackberry.inputmethod.p059e.InterfaceC0923j;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.af */
/* JADX INFO: loaded from: classes.dex */
public final class HandlerC0669af extends LeakGuardHandlerWrapper<BlackBerryIME> implements InterfaceC0923j {

    /* JADX INFO: renamed from: a */
    private int f3408a;

    /* JADX INFO: renamed from: b */
    private int f3409b;

    /* JADX INFO: renamed from: c */
    private int f3410c;

    /* JADX INFO: renamed from: d */
    private boolean f3411d;

    /* JADX INFO: renamed from: e */
    private final KeyboardSwitcher f3412e;

    public HandlerC0669af(BlackBerryIME blackBerryIME, KeyboardSwitcher keyboardSwitcher) {
        super(blackBerryIME);
        this.f3408a = 0;
        this.f3409b = 0;
        this.f3410c = -1;
        this.f3411d = false;
        this.f3412e = keyboardSwitcher;
    }

    /* JADX INFO: renamed from: a */
    public void m4311a(C0914a c0914a) {
        if (!c0914a.m5927h()) {
            m4310a();
            return;
        }
        this.f3411d = true;
        int i = c0914a.f4623a;
        if (this.f3408a == i) {
            this.f3410c++;
            String[] strArrM6822b = this.f3412e.m6822b(this.f3409b);
            if (strArrM6822b == null || this.f3410c >= strArrM6822b.length) {
                this.f3410c = -1;
            }
        } else {
            this.f3410c = -1;
            this.f3409b = c0914a.f4623a;
            this.f3408a = i;
        }
        getOwnerInstance().f3244b.m4179h();
    }

    /* JADX INFO: renamed from: a */
    public void m4310a() {
        if (m4313c()) {
            m4312b();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m4312b() {
        BlackBerryIME blackBerryIMEV = getOwnerInstance();
        blackBerryIMEV.f3244b.m4184m();
        blackBerryIMEV.m4112b();
        this.f3408a = 0;
        this.f3409b = 0;
        this.f3410c = -1;
        this.f3411d = false;
    }

    /* JADX INFO: renamed from: a */
    private String m4308a(int i, int i2) {
        String[] strArrM6822b = this.f3412e.m6822b(i);
        if (strArrM6822b == null || i2 >= strArrM6822b.length) {
            i2 = -1;
        }
        return i2 == -1 ? Character.toString((char) i) : strArrM6822b[i2];
    }

    /* JADX INFO: renamed from: c */
    public boolean m4313c() {
        return this.f3411d;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC0915b.a m4309a(int i) {
        int i2;
        boolean z;
        int i3;
        boolean z2;
        if (this.f3408a == i) {
            int i4 = this.f3410c + 1;
            i2 = this.f3409b;
            i3 = i4;
            z = true;
            z2 = true;
        } else if (this.f3412e.m6822b(i) != null) {
            i2 = i;
            z = true;
            i3 = -1;
            z2 = false;
        } else {
            i2 = i;
            z = false;
            i3 = -1;
            z2 = false;
        }
        if (z) {
            return new InterfaceC0915b.a(m4308a(i2, i3).codePointAt(0), z2, true);
        }
        return null;
    }
}
