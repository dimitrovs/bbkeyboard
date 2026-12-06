package com.blackberry.inputmethod.p059e;

import android.text.Editable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import android.view.View;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import com.blackberry.inputmethod.core.BlackBerryIME;
import com.blackberry.inputmethod.core.C0714p;

/* JADX INFO: renamed from: com.blackberry.inputmethod.e.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0919f extends AbstractC0918e implements BlackBerryIME.InterfaceC0648a {

    /* JADX INFO: renamed from: b */
    private C0714p f4650b;

    /* JADX INFO: renamed from: a */
    private Editable f4649a = new SpannableStringBuilder("");

    /* JADX INFO: renamed from: c */
    private int[] f4651c = {-2, -2};

    /* JADX INFO: renamed from: d */
    private int[] f4652d = {-2, -2};

    /* JADX INFO: renamed from: e */
    private InterfaceC0922i.a f4653e = InterfaceC0922i.a.f4671a;

    /* JADX INFO: renamed from: f */
    private int mNumberOfKeysDown = 0;

    /* JADX INFO: renamed from: g */
    private boolean f4655g = false;

    /* JADX INFO: renamed from: d */
    public static boolean m5965d(int i) {
        return i == 59 || i == 60;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m5966e(int i) {
        return i == 57 || i == 58;
    }

    public C0919f(C0714p c0714p) {
        this.f4650b = c0714p;
    }

    /* JADX INFO: renamed from: h */
    public void m5982h() {
        m5984i();
    }

    /* JADX INFO: renamed from: a */
    public void m5976a(int i, KeyEvent keyEvent) {
        if (keyEvent.getDeviceId() == 0 && keyEvent.getRepeatCount() == 0) {
            this.mNumberOfKeysDown++;
            if (!m5967f(i)) {
                if (i == 63) {
                    m5985j();
                }
            } else {
                super.m5954a((View) null, this.f4649a, i, keyEvent);
                m5968i(i);
                C0714p c0714p = this.f4650b;
                if (c0714p != null) {
                    c0714p.m4808a(m5970s(), false);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m5980b(int i, KeyEvent keyEvent) {
        if (keyEvent.getDeviceId() == 0) {
            this.mNumberOfKeysDown--;
            if (this.mNumberOfKeysDown < 0) {
                this.mNumberOfKeysDown = 0;
            }
            if (m5967f(i)) {
                super.m5955a(null, this.f4649a, i, keyEvent, m5966e(i) ? m5992q() : m5965d(i) ? m5990o() : false);
                m5969j(i);
                C0714p c0714p = this.f4650b;
                if (c0714p != null) {
                    c0714p.m4808a(m5970s(), false);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m5978a(int i, boolean z) {
        if (KeyEvent.isModifierKey(i) || !z) {
            return;
        }
        m5961d(this.f4649a);
        if (!m5989n()) {
            this.f4655g = i != 0;
        }
        m5964b(true);
    }

    /* JADX INFO: renamed from: a */
    public int m5975a(KeyEvent keyEvent) {
        if (keyEvent.getDeviceId() == 0) {
            int iA = m5942a((CharSequence) this.f4649a, keyEvent);
            if (m5963g()) {
                iA |= 256;
            }
            return this.f4653e.m6008a(iA);
        }
        return keyEvent.getMetaState();
    }

    /* JADX INFO: renamed from: s */
    private int m5970s() {
        int iA = m5941a((CharSequence) this.f4649a);
        if (m5963g()) {
            iA |= 1;
        }
        return this.f4653e.m6008a(iA);
    }

    /* JADX INFO: renamed from: i */
    public void m5984i() {
        m5952a((Spannable) this.f4649a);
        this.mNumberOfKeysDown = 0;
        this.f4653e = InterfaceC0922i.a.f4671a;
        this.f4655g = false;
        m5973v();
        C0714p c0714p = this.f4650b;
        if (c0714p != null) {
            c0714p.m4808a(0, true);
        }
    }

    /* JADX INFO: renamed from: j */
    public void m5985j() {
        m5956b(this.f4649a);
        m5974w();
        C0714p c0714p = this.f4650b;
        if (c0714p != null) {
            c0714p.m4808a(m5970s(), false);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m5977a(int i, InterfaceC0922i.a aVar) {
        this.f4653e = aVar;
        if (m5989n()) {
            m5953a((!m5981g(1) || m5963g()) && i != 0);
        }
        C0714p c0714p = this.f4650b;
        if (c0714p != null) {
            c0714p.m4808a(m5970s(), false);
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m5967f(int i) {
        return m5965d(i) || m5966e(i);
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.HandlerC1059r.a
    /* JADX INFO: renamed from: a */
    public void mo5979a(AbstractC0918e abstractC0918e, int i) {
        if (this.mNumberOfKeysDown == 1) {
            if ((m5965d(i) && m5988m()) || (m5966e(i) && m5991p())) {
                m5951a(this.f4649a, i);
                C0714p c0714p = this.f4650b;
                if (c0714p != null) {
                    c0714p.m4808a(m5970s(), false);
                }
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public void m5986k() {
        if (this.mNumberOfKeysDown != 1 || m5989n() || m5983h(256)) {
            return;
        }
        super.m5957c();
        super.m5960d();
        m5951a(this.f4649a, 59);
        C0714p c0714p = this.f4650b;
        if (c0714p != null) {
            c0714p.m4808a(m5970s(), false);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m5987l() {
        if (mo4153b()) {
            m5959c(this.f4649a);
            C0714p c0714p = this.f4650b;
            if (c0714p != null) {
                c0714p.m4808a(m5970s(), false);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private void m5968i(int i) {
        switch (i) {
            case 57:
                this.f4652d[0] = -1;
                break;
            case 58:
                this.f4652d[1] = -1;
                break;
            case 59:
                this.f4651c[0] = -1;
                break;
            case 60:
                this.f4651c[1] = -1;
                break;
        }
        m5964b(false);
    }

    /* JADX INFO: renamed from: b */
    private void m5964b(boolean z) {
        if (z || this.mNumberOfKeysDown > 1) {
            super.m5957c();
            super.m5960d();
            m5971t();
            m5972u();
        }
    }

    /* JADX INFO: renamed from: t */
    private void m5971t() {
        int[] iArr = this.f4651c;
        if (iArr[0] == -1) {
            iArr[0] = -3;
        }
        int[] iArr2 = this.f4651c;
        if (iArr2[1] == -1) {
            iArr2[1] = -3;
        }
    }

    /* JADX INFO: renamed from: u */
    private void m5972u() {
        int[] iArr = this.f4652d;
        if (iArr[0] == -1) {
            iArr[0] = -3;
        }
        int[] iArr2 = this.f4652d;
        if (iArr2[1] == -1) {
            iArr2[1] = -3;
        }
    }

    /* JADX INFO: renamed from: j */
    private void m5969j(int i) {
        switch (i) {
            case 57:
                this.f4652d[0] = -2;
                break;
            case 58:
                this.f4652d[1] = -2;
                break;
            case 59:
                this.f4651c[0] = -2;
                break;
            case 60:
                this.f4651c[1] = -2;
                break;
        }
        if (m5989n()) {
            this.f4655g = false;
        }
    }

    /* JADX INFO: renamed from: v */
    private void m5973v() {
        this.mNumberOfKeysDown = 0;
        int[] iArr = this.f4651c;
        iArr[0] = -2;
        iArr[1] = -2;
        int[] iArr2 = this.f4652d;
        iArr2[0] = -2;
        iArr2[1] = -2;
    }

    /* JADX INFO: renamed from: w */
    private void m5974w() {
        int[] iArr = this.f4652d;
        iArr[0] = -2;
        iArr[1] = -2;
    }

    @Override // com.blackberry.inputmethod.core.BlackBerryIME.InterfaceC0648a
    /* JADX INFO: renamed from: a */
    public int mo4152a() {
        if (m5963g()) {
            return 5;
        }
        if (m5983h(1)) {
            return 1;
        }
        return m5981g(256) ? 3 : 0;
    }

    /* JADX INFO: renamed from: m */
    public boolean m5988m() {
        int[] iArr = this.f4651c;
        return iArr[0] == -1 || iArr[1] == -1;
    }

    /* JADX INFO: renamed from: n */
    public boolean m5989n() {
        int[] iArr = this.f4651c;
        return iArr[0] == -2 && iArr[1] == -2;
    }

    /* JADX INFO: renamed from: o */
    public boolean m5990o() {
        int[] iArr = this.f4651c;
        return iArr[0] == -3 || iArr[1] == -3;
    }

    /* JADX INFO: renamed from: g */
    public boolean m5981g(int i) {
        return i == m5970s() || (i & m5970s()) != 0;
    }

    /* JADX INFO: renamed from: h */
    public boolean m5983h(int i) {
        return (m5941a((CharSequence) this.f4649a) & i) != 0 && (this.f4653e.m6008a(i) & i) == i;
    }

    @Override // com.blackberry.inputmethod.core.BlackBerryIME.InterfaceC0648a
    /* JADX INFO: renamed from: b */
    public boolean mo4153b() {
        return m5983h(1) && m5989n();
    }

    /* JADX INFO: renamed from: p */
    public boolean m5991p() {
        int[] iArr = this.f4652d;
        return iArr[0] == -1 || iArr[1] == -1;
    }

    /* JADX INFO: renamed from: q */
    public boolean m5992q() {
        int[] iArr = this.f4652d;
        return iArr[0] == -3 || iArr[1] == -3;
    }

    /* JADX INFO: renamed from: r */
    public boolean m5993r() {
        return this.f4655g;
    }

    @UsedForTesting
    public int getInternalMetaState() {
        return m5970s();
    }

    @UsedForTesting
    public int getNumberOfKeysDown() {
        return this.mNumberOfKeysDown;
    }
}
