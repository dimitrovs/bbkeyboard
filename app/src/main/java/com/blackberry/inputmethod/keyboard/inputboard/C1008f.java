package com.blackberry.inputmethod.keyboard.inputboard;

import android.view.KeyEvent;
import android.view.View;
import com.blackberry.inputmethod.core.BlackBerryIME;
import com.blackberry.inputmethod.core.RichInputConnection;
import com.blackberry.inputmethod.core.SubtypeSwitcher;
import com.blackberry.inputmethod.core.inputlogic.C0678e;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.core.utils.C0863ad;
import com.blackberry.inputmethod.core.utils.SubtypeLocaleUtils;
import com.blackberry.inputmethod.p062h.C0933a;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.inputboard.f */
/* JADX INFO: loaded from: classes.dex */
public class C1008f implements FccView.InterfaceC0993b, InterfaceC1012j {

    /* JADX INFO: renamed from: a */
    private static final String f5769a = "f";

    /* JADX INFO: renamed from: b */
    private BlackBerryIME f5770b;

    /* JADX INFO: renamed from: c */
    private final C0940h f5771c;

    /* JADX INFO: renamed from: d */
    private FccView mFccView;

    /* JADX INFO: renamed from: e */
    private a f5773e;

    /* JADX INFO: renamed from: f */
    private boolean f5774f = false;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.inputboard.f$a */
    public interface a {
        /* JADX INFO: renamed from: j */
        void mo4787j();

        /* JADX INFO: renamed from: k */
        void mo4788k();
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    public int getKeyCode() {
        return -42;
    }

    public C1008f(BlackBerryIME blackBerryIME, a aVar) {
        this.f5770b = blackBerryIME;
        this.f5773e = aVar;
        this.f5771c = this.f5770b.m4031J();
    }

    /* JADX INFO: renamed from: a */
    public void m6995a(View view) {
        this.mFccView = (FccView) view.findViewById(R.id.fcc_view);
        this.mFccView.m6899a(this, new FccView.InterfaceC0994c() { // from class: com.blackberry.inputmethod.keyboard.inputboard.f.1
            @Override // com.blackberry.inputmethod.keyboard.inputboard.FccView.InterfaceC0994c
            /* JADX INFO: renamed from: a */
            public boolean mo6922a() {
                return C1008f.this.f5770b.m4105at().f3472h.m5855s();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public boolean m6997a() {
        return this.mFccView != null;
    }

    /* JADX INFO: renamed from: b */
    public boolean m6998b() {
        return m6997a() && (this.mFccView.m6906h() || this.mFccView.m6901c());
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.FccView.InterfaceC0993b
    /* JADX INFO: renamed from: a */
    public void mo6919a(FccView.EnumC0992a enumC0992a) {
        switch (enumC0992a) {
            case LEFT:
                this.f5770b.mo4130g(1);
                break;
            case RIGHT:
                this.f5770b.mo4128f(1);
                break;
            case UP:
                this.f5770b.mo4132h(1);
                break;
            case DOWN:
                this.f5770b.mo4134i(1);
                break;
        }
        this.f5771c.m6167b().m6128e(1);
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.FccView.InterfaceC0993b
    /* JADX INFO: renamed from: a */
    public void mo6918a(int i) {
        if (i == 29) {
            this.f5770b.m4106au().m5901a();
        }
        this.f5770b.m4105at().m4474b(i, 12288);
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.FccView.InterfaceC0993b
    /* JADX INFO: renamed from: b */
    public void mo6920b(int i) {
        this.f5770b.m4105at().m4485c(i, 12288);
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.FccView.InterfaceC0993b
    /* JADX INFO: renamed from: c */
    public void mo6921c(int i) {
        if (m6999c()) {
            m6991s();
            return;
        }
        m6989d(i);
        m6992t();
        this.f5770b.m4047Z().m5984i();
    }

    /* JADX INFO: renamed from: c */
    public boolean m6999c() {
        return m6997a() && this.mFccView.m6900b();
    }

    /* JADX INFO: renamed from: d */
    private void m6989d(int i) {
        int iMin;
        if (i == -1) {
            return;
        }
        RichInputConnection richInputConnection = this.f5770b.m4105at().f3472h;
        boolean zM5623b = SubtypeLocaleUtils.m5623b(SubtypeSwitcher.getInstance().getCurrentSubtypeLocale());
        int expectedSelStart = richInputConnection.getExpectedSelStart();
        int expectedSelEnd = richInputConnection.getExpectedSelEnd();
        if (i != 1 || zM5623b) {
            iMin = Math.min(expectedSelStart, expectedSelEnd);
        } else {
            iMin = Math.max(expectedSelStart, expectedSelEnd);
        }
        richInputConnection.setSelection(iMin, iMin);
    }

    /* JADX INFO: renamed from: r */
    private void m6990r() {
        C0861ab.m5530b(f5769a, "FCC hack to unstuck shift key performed");
        m6991s();
        m6992t();
        if (m6997a()) {
            this.mFccView.setNeedsUnstuckShiftHack(false);
        }
    }

    /* JADX INFO: renamed from: s */
    private void m6991s() {
        this.f5774f = true;
        int i = Settings.getInstance().getCurrent().f4122be == 1 ? 60 : 59;
        this.f5770b.onKeyDown(i, new KeyEvent(0L, 0L, 0, i, 0, 0, 0, 0));
    }

    /* JADX INFO: renamed from: t */
    private void m6992t() {
        this.f5774f = false;
        int i = Settings.getInstance().getCurrent().f4122be == 1 ? 60 : 59;
        this.f5770b.onKeyUp(i, new KeyEvent(0L, 0L, 1, i, 0, 0, 0, 0));
    }

    /* JADX INFO: renamed from: d */
    public void m7000d() {
        if (m6997a() && !this.mFccView.m6906h() && this.f5770b.m4047Z().getNumberOfKeysDown() == 0) {
            C0861ab.m5530b(f5769a, "Showing FCC view");
            this.mFccView.setOpening(true);
            if (!this.f5770b.m4105at().f3472h.m5855s() && this.mFccView.m6904f()) {
                m6990r();
            }
            this.f5770b.m4047Z().m5984i();
            this.f5770b.m4088ac().mo6841s();
            this.mFccView.m6907i();
            this.f5773e.mo4787j();
            this.mFccView.setOpening(false);
            this.f5771c.m6167b().m6111a(C0933a.a.INPUT_BOARD_FCC_MODE_INVOKED_COUNT);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m7001e() {
        if (m6997a() && this.mFccView.m6906h()) {
            C0861ab.m5530b(f5769a, "Hiding FCC view");
            this.mFccView.setClosing(true);
            this.mFccView.m6908j();
            this.f5773e.mo4788k();
            this.f5770b.m4120c(false);
            if (C0863ad.m5546b(this.f5770b.getApplicationContext())) {
                this.mFccView.setClosing(false);
            }
            this.f5771c.m6167b().m6111a(C0933a.a.INPUT_BOARD_FCC_MODE_HIDDEN_COUNT);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m7002g() {
        if (m6997a()) {
            this.mFccView.m6899a((FccView.InterfaceC0993b) null, (FccView.InterfaceC0994c) null);
            this.mFccView = null;
        }
        this.f5770b = null;
        this.f5773e = null;
    }

    /* JADX INFO: renamed from: j */
    public void m7003j() {
        if (m6999c()) {
            this.mFccView.setNeedsUnstuckShiftHack(true);
        }
        m7001e();
    }

    /* JADX INFO: renamed from: u */
    private void m6993u() {
        if (m6998b()) {
            if (!this.mFccView.m6905g()) {
                m7001e();
            } else {
                this.mFccView.m6917s();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m6994a(int i, int i2) {
        if (i != i2 && !this.f5770b.m4095aj()) {
            m6993u();
        }
        if (m6998b()) {
            this.mFccView.m6912n();
        }
    }

    /* JADX INFO: renamed from: m */
    public boolean m7004m() {
        boolean z = m6997a() && this.mFccView.m6902d();
        if (z) {
            this.mFccView.setClosing(false);
        }
        return z;
    }

    /* JADX INFO: renamed from: n */
    public void m7005n() {
        if (m6998b() && !this.mFccView.m6903e() && this.mFccView.m6900b()) {
            this.f5770b.m4047Z().m5984i();
        }
    }

    /* JADX INFO: renamed from: o */
    public void m7006o() {
        if (!m6998b() || this.mFccView.m6903e()) {
            return;
        }
        m7001e();
    }

    /* JADX INFO: renamed from: a */
    public void m6996a(boolean z) {
        if (!z && m6997a() && this.mFccView.m6904f()) {
            m6990r();
        }
    }

    /* JADX INFO: renamed from: p */
    public void m7007p() {
        if (!m6998b() || mo6440l()) {
            return;
        }
        m7001e();
    }

    /* JADX INFO: renamed from: q */
    public boolean m7008q() {
        return this.f5774f;
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    /* JADX INFO: renamed from: h */
    public void mo6436h() {
        m7001e();
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    /* JADX INFO: renamed from: i */
    public void mo6437i() {
        m7000d();
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    /* JADX INFO: renamed from: k */
    public boolean mo6439k() {
        return m6998b();
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    /* JADX INFO: renamed from: l */
    public boolean mo6440l() {
        C0678e c0678eM4539a = C0678e.m4539a();
        return c0678eM4539a != null && c0678eM4539a.m4551h();
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    /* JADX INFO: renamed from: f */
    public void mo6434f() {
        if (m6998b()) {
            this.mFccView.requestLayout();
        }
    }
}
