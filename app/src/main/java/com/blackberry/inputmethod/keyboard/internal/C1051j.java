package com.blackberry.inputmethod.keyboard.internal;

import com.blackberry.inputmethod.accessibility.AccessibilityUtils;
import com.blackberry.inputmethod.core.utils.C0860aa;
import com.blackberry.inputmethod.keyboard.Keyboard;
import com.blackberry.inputmethod.keyboard.KeyboardSwitcher;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1051j {

    /* JADX INFO: renamed from: a */
    private boolean f6132a;

    /* JADX INFO: renamed from: b */
    private boolean f6133b;

    /* JADX INFO: renamed from: c */
    private boolean f6134c;

    /* JADX INFO: renamed from: d */
    private boolean f6135d;

    /* JADX INFO: renamed from: e */
    private boolean f6136e;

    /* JADX INFO: renamed from: f */
    private boolean f6137f;

    /* JADX INFO: renamed from: c */
    private synchronized boolean m7357c() {
        return this.f6134c && this.f6135d && !AccessibilityUtils.getInstance().m3756c() && !C0860aa.m5508a();
    }

    /* JADX INFO: renamed from: e */
    private void m7358e(boolean z) {
        this.f6132a = z && this.f6136e;
    }

    /* JADX INFO: renamed from: f */
    private void m7359f(boolean z) {
        this.f6133b = z && this.f6137f;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m7360a(boolean z) {
        if (this.f6134c != z) {
            this.f6134c = z;
            boolean zM7357c = m7357c();
            m7358e(zM7357c);
            m7359f(zM7357c);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m7362b(boolean z) {
        if (this.f6136e != z) {
            this.f6136e = z;
            m7358e(m7357c());
        }
    }

    /* JADX INFO: renamed from: c */
    public void m7364c(boolean z) {
        if (this.f6137f != z) {
            this.f6137f = z;
            m7359f(m7357c());
        }
    }

    /* JADX INFO: renamed from: d */
    public void m7365d(boolean z) {
        if (this.f6135d == z) {
            this.f6135d = !z;
            boolean zM7357c = m7357c();
            m7358e(zM7357c);
            m7359f(zM7357c);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m7361a() {
        Keyboard keyboardM6834l = KeyboardSwitcher.getInstance().m6834l();
        return this.f6132a && keyboardM6834l != null && keyboardM6834l.mId.m6709a();
    }

    /* JADX INFO: renamed from: b */
    public boolean m7363b() {
        Keyboard keyboardM6834l = KeyboardSwitcher.getInstance().m6834l();
        return this.f6133b && keyboardM6834l != null && keyboardM6834l.mId.m6711c();
    }
}
