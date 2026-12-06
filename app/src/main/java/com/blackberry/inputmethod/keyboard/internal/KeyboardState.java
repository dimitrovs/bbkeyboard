package com.blackberry.inputmethod.keyboard.internal;

import android.util.Log;
import com.blackberry.inputmethod.core.Constants;
import com.blackberry.inputmethod.core.utils.C0860aa;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.core.utils.C0863ad;
import com.blackberry.inputmethod.p062h.C0940h;
import java.util.Locale;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.ak */
/* JADX INFO: loaded from: classes.dex */
public final class KeyboardState {

    /* JADX INFO: renamed from: a */
    private static final String TAG = "ak";

    /* JADX INFO: renamed from: A */
    private boolean f5939A;

    /* JADX INFO: renamed from: B */
    private boolean f5940B;

    /* JADX INFO: renamed from: D */
    private C0940h f5942D;

    /* JADX INFO: renamed from: b */
    private final b f5943b;

    /* JADX INFO: renamed from: l */
    private boolean f5953l;

    /* JADX INFO: renamed from: m */
    private boolean f5954m;

    /* JADX INFO: renamed from: n */
    private boolean f5955n;

    /* JADX INFO: renamed from: o */
    private boolean f5956o;

    /* JADX INFO: renamed from: s */
    private int mSymbolPage;

    /* JADX INFO: renamed from: t */
    private boolean f5961t;

    /* JADX INFO: renamed from: u */
    private int f5962u;

    /* JADX INFO: renamed from: w */
    private int f5964w;

    /* JADX INFO: renamed from: x */
    private int f5965x;

    /* JADX INFO: renamed from: y */
    private HandlerC1059r f5966y;

    /* JADX INFO: renamed from: z */
    private String f5967z;

    /* JADX INFO: renamed from: c */
    private C1039av f5944c = new C1039av("Shift");

    /* JADX INFO: renamed from: d */
    private C1033ap f5945d = new C1033ap("Symbol");

    /* JADX INFO: renamed from: e */
    private C1033ap f5946e = new C1033ap("SymbolPaging");

    /* JADX INFO: renamed from: f */
    private int f5947f = 0;

    /* JADX INFO: renamed from: g */
    private int f5948g = 1;

    /* JADX INFO: renamed from: h */
    private int f5949h = 0;

    /* JADX INFO: renamed from: i */
    private int f5950i = 0;

    /* JADX INFO: renamed from: j */
    private int f5951j = this.f5949h;

    /* JADX INFO: renamed from: k */
    private int f5952k = this.f5950i;

    /* JADX INFO: renamed from: p */
    private boolean f5957p = false;

    /* JADX INFO: renamed from: q */
    private boolean f5958q = false;

    /* JADX INFO: renamed from: r */
    private AlphabetShiftState f5959r = new AlphabetShiftState();

    /* JADX INFO: renamed from: C */
    private final a f5941C = new a();

    /* JADX INFO: renamed from: v */
    private int f5963v = -1;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.ak$b */
    public interface b {
        /* JADX INFO: renamed from: A */
        void mo6771A();

        /* JADX INFO: renamed from: B */
        boolean mo6772B();

        /* JADX INFO: renamed from: C */
        boolean mo6773C();

        /* JADX INFO: renamed from: D */
        boolean mo6774D();

        /* JADX INFO: renamed from: E */
        boolean mo6775E();

        /* JADX INFO: renamed from: F */
        int mo6776F();

        /* JADX INFO: renamed from: G */
        void mo6777G();

        /* JADX INFO: renamed from: H */
        HandlerC1059r mo6778H();

        /* JADX INFO: renamed from: I */
        void mo6779I();

        /* JADX INFO: renamed from: J */
        void mo6780J();

        /* JADX INFO: renamed from: K */
        void mo6781K();

        /* JADX INFO: renamed from: L */
        void mo6782L();

        /* JADX INFO: renamed from: N */
        boolean mo6784N();

        /* JADX INFO: renamed from: O */
        boolean mo6785O();

        /* JADX INFO: renamed from: a */
        void mo6803a(int i, boolean z, boolean z2, int i2);

        /* JADX INFO: renamed from: a */
        void mo6806a(boolean z);

        /* JADX INFO: renamed from: b */
        void mo6821b(int i, boolean z, boolean z2, int i2);

        /* JADX INFO: renamed from: c */
        void mo6824c(int i, int i2);

        /* JADX INFO: renamed from: k */
        boolean mo6833k();

        /* JADX INFO: renamed from: r */
        void mo6840r();

        /* JADX INFO: renamed from: s */
        void mo6841s();

        /* JADX INFO: renamed from: t */
        void mo6842t();

        /* JADX INFO: renamed from: u */
        void mo6843u();

        /* JADX INFO: renamed from: v */
        void mo6844v();

        /* JADX INFO: renamed from: w */
        void mo6845w();

        /* JADX INFO: renamed from: x */
        void mo6846x();

        /* JADX INFO: renamed from: y */
        void mo6847y();

        /* JADX INFO: renamed from: z */
        void mo6848z();
    }

    /* JADX INFO: renamed from: c */
    static String m7198c(int i) {
        switch (i) {
            case 0:
                return "UNSHIFT";
            case 1:
                return "MANUAL";
            case 2:
                return "AUTOMATIC";
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: i */
    private static boolean isSpaceOrEnter(int i) {
        return i == 32 || i == 10;
    }

    /* JADX INFO: renamed from: k */
    private static String m7217k(int i) {
        switch (i) {
            case 0:
                return "ALPHA";
            case 1:
                return "SYMBOL-BEGIN";
            case 2:
                return "SYMBOL";
            case 3:
                return "SYMBOL-AFTER-SPACE";
            case 4:
                return "MOMENTARY-ALPHA-SYMBOL";
            case 5:
                return "MOMENTARY-SYMBOL-MORE";
            case 6:
                return "MOMENTARY-ALPHA_SHIFT";
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.ak$a */
    static final class a {

        /* JADX INFO: renamed from: a */
        public boolean f5969a;

        /* JADX INFO: renamed from: b */
        public boolean f5970b;

        /* JADX INFO: renamed from: c */
        public boolean f5971c;

        /* JADX INFO: renamed from: d */
        public boolean f5972d;

        /* JADX INFO: renamed from: e */
        public boolean f5973e;

        /* JADX INFO: renamed from: f */
        public boolean f5974f;

        /* JADX INFO: renamed from: g */
        public boolean f5975g;

        /* JADX INFO: renamed from: h */
        public int f5976h;

        /* JADX INFO: renamed from: i */
        public int f5977i;

        /* JADX INFO: renamed from: j */
        public int f5978j;

        a() {
        }

        public String toString() {
            if (!this.f5969a) {
                return "INVALID";
            }
            if (this.f5970b) {
                if (this.f5971c) {
                    return "ALPHABET_SHIFT_LOCKED";
                }
                return "ALPHABET_" + KeyboardState.m7198c(this.f5976h);
            }
            if (this.f5972d) {
                return "EMOJI";
            }
            if (this.f5973e) {
                return "MENU";
            }
            return "SYMBOLS_" + this.f5977i;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m7237a(int i) {
        return i != this.f5941C.f5978j;
    }

    public KeyboardState(b bVar, C0940h c0940h) {
        this.f5943b = bVar;
        this.f5942D = c0940h;
        this.f5966y = this.f5943b.mo6778H();
        if (this.f5966y != null) {
            this.f5966y.m7406a(new HandlerC1059r.b() { // from class: com.blackberry.inputmethod.keyboard.internal.ak.1
                @Override // com.blackberry.inputmethod.keyboard.internal.HandlerC1059r.b
                /* JADX INFO: renamed from: a */
                public void mo7253a() {
                    if (KeyboardState.this.f5955n) {
                        KeyboardState.this.m7220l(2);
                        if (KeyboardState.this.f5952k == 0 && KeyboardState.this.f5958q) {
                            KeyboardState.this.m7189a(0, true, true);
                        }
                    }
                }

                @Override // com.blackberry.inputmethod.keyboard.internal.HandlerC1059r.b
                /* JADX INFO: renamed from: b */
                public void mo7254b() {
                    if (KeyboardState.this.f5955n) {
                        if (KeyboardState.this.f5950i == 0) {
                            KeyboardState.this.m7220l(1);
                        } else {
                            KeyboardState.this.m7220l(0);
                        }
                        if (KeyboardState.this.f5958q) {
                            KeyboardState.this.m7189a(0, true, true);
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public void m7234a(int i, int i2, Locale locale, int i3, String str) {
        this.f5959r.m7315b(false);
        this.f5961t = false;
        this.f5962u = 0;
        this.f5944c.m7273b();
        this.f5945d.m7273b();
        this.f5946e.m7273b();
        this.f5948g = 1;
        if (C0860aa.m5511b(locale)) {
            this.f5964w = 3;
        } else {
            this.f5964w = 2;
        }
        this.f5965x = m7228t() ? this.f5964w + 1 : this.f5964w;
        this.f5964w = m7226r() ? this.f5964w + 1 : this.f5964w;
        m7199c(i, i2, i3);
        this.f5967z = str;
    }

    /* JADX INFO: renamed from: b */
    public void m7238b(int i) {
        int i2;
        a aVar = this.f5941C;
        aVar.f5970b = this.f5953l;
        aVar.f5972d = this.f5954m;
        aVar.f5973e = this.f5956o;
        aVar.f5974f = this.f5955n;
        aVar.f5975g = this.f5943b.mo6833k();
        if (this.f5953l) {
            aVar.f5971c = this.f5959r.m7317c();
            if (this.f5959r.m7319e()) {
                i2 = 2;
            } else {
                i2 = this.f5959r.m7316b() ? 1 : 0;
            }
            aVar.f5976h = i2;
        } else {
            aVar.f5971c = this.f5961t;
            aVar.f5977i = this.mSymbolPage;
        }
        aVar.f5978j = i;
        aVar.f5969a = true;
    }

    /* JADX INFO: renamed from: c */
    private void m7199c(int i, int i2, int i3) {
        a aVar = this.f5941C;
        if (m7237a(i3)) {
            aVar.f5969a = false;
        }
        if (!aVar.f5969a || aVar.f5970b) {
            m7209h(i, i2);
        } else if (aVar.f5972d) {
            this.f5943b.mo6771A();
        } else if (aVar.f5973e) {
            m7213j();
        } else if (aVar.f5974f) {
            if (aVar.f5975g) {
                m7189a(aVar.f5977i, true, m7247d(aVar.f5977i));
            } else {
                m7196b(aVar.f5977i, true, m7247d(aVar.f5977i));
            }
        } else {
            Log.e(TAG, "Invalid keyboard state onRestoreKeyboardState: saved=" + aVar + " " + this);
            m7209h(i, i2);
        }
        if (aVar.f5969a) {
            aVar.f5969a = false;
            if (aVar.f5970b) {
                setShiftLocked(aVar.f5971c);
                if (aVar.f5971c) {
                    return;
                }
                m7204f(aVar.f5976h);
                return;
            }
            this.f5961t = aVar.f5971c;
        }
    }

    /* JADX INFO: renamed from: f */
    private void m7204f(int i) {
        int i2;
        if (this.f5959r.m7319e()) {
            i2 = 2;
        } else if (this.f5959r.m7320f()) {
            i2 = 1;
        } else {
            i2 = this.f5959r.m7317c() ? 3 : 0;
        }
        if (i != 4) {
            switch (i) {
                case 0:
                    this.f5959r.m7314a(false);
                    if (i != i2 && !this.f5955n) {
                        this.f5943b.mo6841s();
                    }
                    break;
                case 1:
                    this.f5959r.m7314a(true);
                    if (i != i2 && !this.f5955n) {
                        this.f5943b.mo6843u();
                    }
                    break;
                case 2:
                    this.f5959r.setAutomaticShifted();
                    if (i != i2 && !this.f5955n) {
                        this.f5943b.mo6844v();
                    }
                    break;
            }
        } else {
            this.f5959r.m7314a(true);
            if (!this.f5955n) {
                this.f5943b.mo6846x();
            }
        }
        this.f5943b.mo6806a(this.f5959r.m7316b());
    }

    /* JADX INFO: renamed from: a */
    private void setShiftLocked(boolean z) {
        if (this.f5953l) {
            if (z && ((!this.f5959r.m7317c() || this.f5959r.m7318d()) && !this.f5955n)) {
                this.f5943b.mo6845w();
            }
            if (!z && this.f5959r.m7317c() && !this.f5955n) {
                this.f5943b.mo6841s();
            }
            this.f5959r.m7315b(z);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m7203e(int i, int i2) {
        this.f5948g = 1;
        if (this.f5953l) {
            this.f5961t = this.f5959r.m7317c();
            m7214j(m7224p());
            int i3 = this.f5962u;
            m7196b(i3, true, m7247d(i3));
            return;
        }
        this.f5962u = this.mSymbolPage;
        m7209h(i, i2);
        if (this.f5961t) {
            setShiftLocked(true);
        }
        this.f5961t = false;
    }

    /* JADX INFO: renamed from: f */
    private void m7205f(int i, int i2) {
        this.f5948g = 0;
        if (this.f5955n) {
            this.f5962u = this.mSymbolPage;
            if (this.f5943b.mo6785O()) {
                m7211i(i, i2);
            } else {
                m7209h(i, i2);
            }
            if (this.f5961t) {
                setShiftLocked(true);
            }
            this.f5961t = false;
            return;
        }
        this.f5961t = this.f5959r.m7317c();
        m7214j(m7224p());
        int i3 = this.f5962u;
        m7196b(i3, false, m7247d(i3));
    }

    /* JADX INFO: renamed from: g */
    private void m7207g(int i, int i2) {
        if (this.f5953l) {
            return;
        }
        this.f5962u = this.mSymbolPage;
        if ("com.citibanamex.banamexmobile".equals(this.f5967z) && this.f5943b.mo6785O()) {
            m7211i(i, i2);
        } else {
            m7209h(i, i2);
        }
        if (this.f5961t) {
            setShiftLocked(true);
        }
        this.f5961t = false;
    }

    /* JADX INFO: renamed from: i */
    private void m7210i() {
        int i = this.mSymbolPage;
        int i2 = this.f5964w;
        m7196b((i + 1) % i2, true, m7247d((i + 1) % i2));
    }

    /* JADX INFO: renamed from: h */
    private void m7209h(int i, int i2) {
        this.f5943b.mo6841s();
        this.f5953l = true;
        this.f5955n = false;
        this.f5954m = false;
        this.f5956o = false;
        this.mSymbolPage = 0;
        this.f5963v = -1;
        this.f5947f = 0;
        this.f5943b.mo6824c(i, i2);
        this.f5942D.m6162a(C0940h.b.ALPHABET, "");
    }

    /* JADX INFO: renamed from: i */
    private void m7211i(int i, int i2) {
        this.f5943b.mo6842t();
        this.f5953l = true;
        this.f5955n = false;
        this.f5954m = false;
        this.f5956o = false;
        this.mSymbolPage = 0;
        this.f5963v = -1;
        this.f5947f = 0;
        this.f5943b.mo6824c(i, i2);
        this.f5942D.m6162a(C0940h.b.ALPHABET, "");
    }

    /* JADX INFO: renamed from: j */
    private void m7213j() {
        this.f5943b.mo6840r();
        this.f5956o = true;
        this.f5963v = -1;
        this.f5961t = this.f5959r.m7317c();
        this.f5959r.m7315b(false);
        this.f5942D.m6162a(C0940h.b.UNIFIED_INPUT_MENU, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m7189a(int i, boolean z, boolean z2) {
        C0861ab.m5530b(TAG, "setPKBSymbolsKeyboard " + i);
        int iM7219l = 0;
        if (z2) {
            iM7219l = m7219l();
            this.f5958q = true;
        } else {
            this.f5958q = false;
        }
        this.f5943b.mo6821b(i, z, z2, iM7219l);
        if (z2) {
            this.f5952k = this.f5950i;
        }
        m7206g(i);
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toString(i));
        sb.append(z2 ? "-custom" : "");
        this.f5942D.m6162a(C0940h.b.PKB_SYMBOLS, sb.toString());
    }

    /* JADX INFO: renamed from: b */
    private void m7196b(int i, boolean z, boolean z2) {
        C0861ab.m5530b(TAG, "setSymbolsKeyboard " + i);
        int iM7216k = 0;
        if (z2) {
            this.f5957p = true;
            iM7216k = m7216k();
        } else {
            this.f5957p = false;
        }
        this.f5943b.mo6803a(i, z, z2, iM7216k);
        if (z2) {
            this.f5951j = this.f5949h;
        }
        m7206g(i);
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toString(i));
        sb.append(z2 ? "-custom" : "");
        this.f5942D.m6162a(C0940h.b.VKB_SYMBOLS, sb.toString());
    }

    /* JADX INFO: renamed from: k */
    private int m7216k() {
        if (this.f5949h != 0) {
            return this.f5951j == 0 ? 1 : 0;
        }
        return this.f5951j != 0 ? 2 : 0;
    }

    /* JADX INFO: renamed from: l */
    private int m7219l() {
        if (this.f5950i != 0) {
            return this.f5952k == 0 ? 1 : 0;
        }
        return this.f5952k != 0 ? 2 : 0;
    }

    /* JADX INFO: renamed from: g */
    private void m7206g(int i) {
        this.f5953l = false;
        this.f5955n = true;
        this.f5956o = false;
        this.f5954m = false;
        this.mSymbolPage = i;
        this.f5959r.m7315b(false);
        this.f5947f = 1;
    }

    /* JADX INFO: renamed from: a */
    public void m7231a() {
        this.f5953l = false;
        this.f5955n = false;
        this.f5956o = false;
        this.f5954m = true;
        this.f5963v = -1;
        this.f5961t = this.f5959r.m7317c();
        this.f5959r.m7315b(false);
    }

    /* JADX INFO: renamed from: a */
    public void m7236a(int i, boolean z, int i2, int i3) {
        int i4;
        if (i != -1) {
            this.f5943b.mo6782L();
        }
        switch (i) {
            case -16:
            case -2:
                break;
            case -15:
                m7222n();
                break;
            case -9:
            case -8:
                m7210i();
                break;
            case -3:
                m7215j(i2, i3);
                break;
            case -1:
                m7221m();
                break;
            default:
                if (this.f5947f == 1 && !isSpaceOrEnter(i)) {
                    this.f5947f = 4;
                }
                this.f5944c.mo7274c();
                this.f5945d.mo7274c();
                this.f5946e.mo7274c();
                boolean z2 = false;
                if (this.f5955n && ((i4 = this.f5948g) == 1 || i4 == 2)) {
                    this.f5948g = 0;
                }
                if (!z && this.f5953l && i2 != 4096) {
                    if (this.f5959r.m7319e() || (this.f5959r.m7320f() && this.f5944c.m7276e())) {
                        z2 = true;
                    }
                    if (z2) {
                        this.f5943b.mo6841s();
                    }
                    break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m7233a(int i, int i2, int i3) {
        switch (i) {
            case 59:
            case 60:
            case 62:
                break;
            case 61:
            case 64:
            case 65:
            case 66:
            default:
                int i4 = this.f5947f;
                if (i4 == 1) {
                    this.f5947f = 2;
                } else if (i4 != 4) {
                    this.f5947f = 4;
                }
                break;
            case 63:
                if (this.f5947f == 4) {
                    m7207g(i2, i3);
                } else if (this.f5943b.mo6833k()) {
                    this.f5948g = 2;
                }
                break;
            case 67:
                if (this.f5947f == 3) {
                    this.f5947f = 4;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m7241b(int i, boolean z, int i2, int i3) {
        if (i == -15) {
            m7223o();
            return;
        }
        if (i != 32) {
            switch (i) {
                case -3:
                    m7197b(z, i2, i3);
                    break;
                case -2:
                    setShiftLocked(!this.f5959r.m7317c() || this.f5959r.m7318d());
                    break;
                case -1:
                    m7200c(z, i2, i3);
                    break;
            }
            return;
        }
        m7193a(z, i2, i3);
    }

    /* JADX INFO: renamed from: a */
    private void m7193a(boolean z, int i, int i2) {
        if (z) {
            return;
        }
        this.f5944c.mo7274c();
        this.f5945d.mo7274c();
        this.f5946e.mo7274c();
        if ((this.f5955n || this.f5954m) && !this.f5943b.mo6833k()) {
            this.f5943b.mo6848z();
            m7209h(i, i2);
            this.f5943b.mo6847y();
        }
    }

    /* JADX INFO: renamed from: j */
    private void m7215j(int i, int i2) {
        this.f5945d.m7272a();
        this.f5947f = 2;
    }

    /* JADX INFO: renamed from: b */
    private void m7197b(boolean z, int i, int i2) {
        if (this.f5945d.m7277f()) {
            m7205f(i, i2);
        } else if (!z) {
            this.f5962u = 0;
        }
        m7205f(i, i2);
        this.f5945d.m7273b();
    }

    /* JADX INFO: renamed from: a */
    public void m7232a(int i, int i2) {
        this.f5963v = i2;
        m7218k(i, i2);
    }

    /* JADX INFO: renamed from: b */
    public void m7239b(int i, int i2) {
        m7207g(i, i2);
    }

    /* JADX INFO: renamed from: h */
    private void m7208h(int i) {
        switch (i) {
            case 2:
                m7204f(2);
                break;
            case 3:
                m7204f(4);
                break;
            default:
                m7204f(0);
                break;
        }
    }

    /* JADX INFO: renamed from: k */
    private void m7218k(int i, int i2) {
        if (this.f5953l) {
            if (-1 != i2) {
                m7208h(i2);
                return;
            }
            if (!this.f5944c.m7276e() || this.f5959r.m7317c() || this.f5944c.m7302i()) {
                return;
            }
            if (!this.f5944c.m7276e() || i == 0) {
                m7204f(this.f5944c.m7277f() ? 1 : 0);
            } else {
                m7204f(2);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    private void m7221m() {
        if (-1 == this.f5963v && this.f5953l) {
            this.f5940B = this.f5943b.mo6784N();
            if (!this.f5940B) {
                this.f5943b.mo6781K();
            }
            if (this.f5940B) {
                if (this.f5959r.m7320f() || this.f5939A) {
                    setShiftLocked(true);
                    return;
                }
                return;
            }
            if (this.f5959r.m7317c()) {
                this.f5944c.m7272a();
                m7204f(4);
            } else if (this.f5959r.m7319e()) {
                m7204f(1);
                this.f5944c.m7272a();
            } else if (this.f5959r.m7316b()) {
                this.f5944c.m7300g();
            } else {
                m7204f(1);
                this.f5944c.m7272a();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m7242b() {
        return this.f5944c.m7275d();
    }

    /* JADX INFO: renamed from: c */
    public boolean m7244c() {
        return this.f5944c.m7301h();
    }

    /* JADX INFO: renamed from: d */
    public boolean m7246d() {
        return this.f5944c.m7276e();
    }

    /* JADX INFO: renamed from: n */
    private void m7222n() {
        this.f5946e.m7272a();
    }

    /* JADX INFO: renamed from: o */
    private void m7223o() {
        if (this.f5943b.mo6833k()) {
            int i = this.mSymbolPage;
            int i2 = this.f5965x;
            m7189a((i + 1) % i2, true, m7249e((i + 1) % i2));
        } else {
            int i3 = this.mSymbolPage;
            int i4 = this.f5964w;
            m7196b((i3 + 1) % i4, true, m7247d((i3 + 1) % i4));
        }
        this.f5946e.m7273b();
    }

    /* JADX INFO: renamed from: c */
    private void m7200c(boolean z, int i, int i2) {
        int i3 = this.f5963v;
        if (-1 != i3) {
            m7208h(i3);
        } else if (this.f5953l) {
            boolean zM7317c = this.f5959r.m7317c();
            this.f5939A = false;
            if (this.f5940B) {
                this.f5940B = false;
            } else {
                if (this.f5944c.m7277f()) {
                    m7204f(0);
                    this.f5944c.m7273b();
                    this.f5943b.mo6824c(i, i2);
                    return;
                }
                if (this.f5959r.m7318d() && z) {
                    setShiftLocked(true);
                } else if (this.f5959r.m7320f() && z) {
                    this.f5947f = 6;
                } else if (!zM7317c || this.f5959r.m7318d() || ((!this.f5944c.m7275d() && !this.f5944c.m7301h()) || z)) {
                    if (zM7317c && !this.f5944c.m7302i() && !z) {
                        setShiftLocked(false);
                    } else if (this.f5959r.m7316b() && this.f5944c.m7301h() && !z) {
                        m7204f(0);
                        this.f5939A = true;
                    } else if (this.f5959r.m7321g() && this.f5944c.m7275d() && !z) {
                        m7204f(0);
                        this.f5939A = true;
                    } else if ((this.f5959r.m7320f() || this.f5959r.m7317c()) && this.f5944c.m7302i() && !z) {
                        m7204f(0);
                        this.f5939A = true;
                    }
                }
            }
        } else if (this.f5944c.m7277f()) {
            m7210i();
        }
        this.f5944c.m7273b();
    }

    /* JADX INFO: renamed from: c */
    public void m7243c(int i, int i2) {
        switch (this.f5947f) {
            case 4:
                m7203e(i, i2);
                break;
            case 5:
                m7210i();
                break;
            case 6:
                m7209h(i, i2);
                break;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m7240b(int i, int i2, int i3) {
        switch (this.f5947f) {
            case 1:
                if (!this.f5954m) {
                    if (!isSpaceOrEnter(i) && (Constants.m4375b(i) || i == -4)) {
                        this.f5947f = 2;
                    } else if (i == -3) {
                        this.f5947f = 4;
                    }
                }
                break;
            case 2:
                if (i == 32) {
                    this.f5947f = 3;
                } else {
                    this.f5947f = 0;
                }
                break;
            case 3:
                if (Character.isAlphabetic(i) && !this.f5953l) {
                    m7203e(i2, i3);
                    this.f5962u = 0;
                } else if (i != -1) {
                    this.f5947f = 4;
                }
                break;
            case 4:
                if (i != -3) {
                    if (i == 32) {
                        this.f5947f = 3;
                    }
                } else if (this.f5953l) {
                    this.f5947f = 0;
                } else {
                    this.f5947f = 1;
                }
                break;
            case 5:
                if (i == -1) {
                    this.f5947f = 1;
                }
                break;
        }
        if (Constants.m4375b(i)) {
            if (this.f5955n) {
                if (this.f5957p) {
                    m7225q();
                } else if (this.f5958q && this.f5950i == 1) {
                    m7220l(0);
                    this.f5943b.mo6777G();
                    m7189a(0, true, true);
                }
            } else {
                m7218k(i2, i3);
            }
            this.f5943b.mo6780J();
            return;
        }
        if (i == -43) {
            m7209h(i2, i3);
            this.f5943b.mo6779I();
            return;
        }
        if (i != -37) {
            if (i == -14) {
                m7209h(i2, i3);
                return;
            }
            if (i == -11) {
                this.f5943b.mo6771A();
                return;
            }
            switch (i) {
                case -40:
                case -39:
                    break;
                default:
                    switch (i) {
                        case -23:
                            m7213j();
                            break;
                    }
                    return;
            }
        }
        m7209h(i2, i3);
    }

    /* JADX INFO: renamed from: e */
    public boolean m7248e() {
        return this.f5948g != 0;
    }

    /* JADX INFO: renamed from: a */
    public void m7235a(int i, int i2, boolean z, boolean z2) {
        if (!this.f5955n) {
            if (z2) {
                m7220l(m7230v());
                m7189a(0, true, m7228t() && m7229u());
            } else {
                m7214j(m7224p());
                m7196b(0, false, m7226r() && m7227s());
            }
            if (z) {
                this.f5948g = z2 ? 2 : 3;
                return;
            }
            return;
        }
        if (this.f5943b.mo6833k()) {
            int i3 = this.mSymbolPage;
            if (i3 == this.f5965x - 1) {
                C0863ad.m5545b(false);
                m7203e(i, i2);
                this.f5943b.mo6779I();
                this.f5962u = 0;
                return;
            }
            m7189a(i3 + 1, true, m7249e(i3 + 1));
            return;
        }
        int i4 = this.mSymbolPage;
        if (i4 == this.f5964w - 1) {
            m7203e(i, i2);
            this.f5962u = 0;
        } else {
            m7196b(i4 + 1, false, m7247d(i4 + 1));
        }
    }

    /* JADX INFO: renamed from: d */
    public void m7245d(int i, int i2) {
        int i3 = this.f5948g;
        if ((i3 == 2 || i3 == 3) && this.f5955n) {
            m7203e(i, i2);
            this.f5962u = 0;
        }
    }

    /* JADX INFO: renamed from: f */
    public AlphabetShiftState m7250f() {
        return this.f5959r;
    }

    /* JADX INFO: renamed from: p */
    private int m7224p() {
        if (this.f5959r.m7320f() || this.f5959r.m7319e()) {
            return 1;
        }
        return this.f5959r.m7317c() ? 2 : 0;
    }

    /* JADX INFO: renamed from: j */
    private void m7214j(int i) {
        this.f5949h = i;
    }

    /* JADX INFO: renamed from: g */
    public boolean m7251g() {
        return this.f5955n;
    }

    /* JADX INFO: renamed from: d */
    public boolean m7247d(int i) {
        if (!m7226r()) {
            return false;
        }
        if (m7227s()) {
            return i == 0;
        }
        return i == this.f5964w - 1;
    }

    /* JADX INFO: renamed from: e */
    public boolean m7249e(int i) {
        if (!m7228t()) {
            return false;
        }
        if (m7229u()) {
            return i == 0;
        }
        return i == this.f5965x - 1;
    }

    /* JADX INFO: renamed from: q */
    private void m7225q() {
        if (m7252h()) {
            m7214j(0);
            m7196b(0, false, true);
        }
    }

    public String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        sb.append("[keyboard=");
        if (this.f5953l) {
            string = this.f5959r.toString();
        } else {
            string = "symbolPage=" + this.mSymbolPage;
        }
        sb.append(string);
        sb.append(" shift=");
        sb.append(this.f5944c);
        sb.append(" symbol=");
        sb.append(this.f5945d);
        sb.append(" symbolPagingKey=");
        sb.append(this.f5946e);
        sb.append(" symbolPageMax=");
        sb.append(this.f5964w);
        sb.append(" pkbSymbolPageMax=");
        sb.append(this.f5965x);
        sb.append(" switch=");
        sb.append(m7217k(this.f5947f));
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: r */
    private boolean m7226r() {
        return this.f5943b.mo6772B();
    }

    /* JADX INFO: renamed from: s */
    private boolean m7227s() {
        return this.f5943b.mo6773C();
    }

    /* JADX INFO: renamed from: t */
    private boolean m7228t() {
        return this.f5943b.mo6774D();
    }

    /* JADX INFO: renamed from: u */
    private boolean m7229u() {
        return this.f5943b.mo6775E();
    }

    /* JADX INFO: renamed from: h */
    public boolean m7252h() {
        return this.f5949h == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m7220l(int i) {
        this.f5950i = i;
    }

    /* JADX INFO: renamed from: v */
    private int m7230v() {
        int iMo6776F = this.f5943b.mo6776F();
        if (iMo6776F != 1) {
            if (iMo6776F == 3) {
                return 2;
            }
            if (iMo6776F != 5) {
                return iMo6776F != 7 ? 0 : 2;
            }
        }
        return 1;
    }
}
