package com.blackberry.inputmethod.keyboard.autofillintegration;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.os.IBinder;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.inputmethod.EditorInfo;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import com.blackberry.inputmethod.keyboard.autofillintegration.p064a.BinderC0955a;
import com.blackberry.inputmethod.keyboard.autofillintegration.p065b.BinderC0958a;
import com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.autofillintegration.a */
/* JADX INFO: loaded from: classes.dex */
public final class AutoFillIntegrator implements InterfaceC1012j {

    /* JADX INFO: renamed from: a */
    private static AutoFillIntegrator f5147a = null;

    /* JADX INFO: renamed from: b */
    private static boolean f5148b = true;

    /* JADX INFO: renamed from: c */
    private BinderC0958a f5149c;

    /* JADX INFO: renamed from: d */
    private BinderC0955a f5150d;

    /* JADX INFO: renamed from: e */
    private boolean f5151e;

    /* JADX INFO: renamed from: f */
    private boolean mIsPasswordKeeperAvailable;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.autofillintegration.a$a */
    public enum a {
        STATE_NONE,
        STATE_LOCKED,
        STATE_SELECT,
        STATE_RECORD,
        STATE_LOCKED_FP_READY,
        STATE_LOCKED_FP_CORRECT,
        STATE_LOCKED_FP_INCORRECT
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.autofillintegration.a$b */
    public interface b {
        /* JADX INFO: renamed from: aD */
        String mo4076aD();
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.autofillintegration.a$c */
    public interface c {
        /* JADX INFO: renamed from: r */
        void mo4795r();

        /* JADX INFO: renamed from: s */
        void mo4796s();
    }

    /* JADX INFO: renamed from: a */
    public static AutoFillIntegrator m6423a(Context context) {
        if (f5147a == null) {
            f5147a = new AutoFillIntegrator(context);
        }
        return f5147a;
    }

    /* JADX INFO: renamed from: a */
    public static void m6424a() {
        AutoFillIntegrator autoFillIntegrator = f5147a;
        if (autoFillIntegrator != null) {
            autoFillIntegrator.m6430b();
            f5147a = null;
        }
    }

    private AutoFillIntegrator(Context context) {
        m6426b(context);
    }

    /* JADX INFO: renamed from: b */
    private void m6426b(Context context) {
        m6430b();
        this.f5151e = false;
        this.mIsPasswordKeeperAvailable = false;
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = ((AccessibilityManager) context.getSystemService("accessibility")).getEnabledAccessibilityServiceList(-1);
        if (enabledAccessibilityServiceList != null) {
            Iterator<AccessibilityServiceInfo> it = enabledAccessibilityServiceList.iterator();
            while (it.hasNext()) {
                if (it.next().getId().contains("com.blackberry.passwordkeeper")) {
                    this.mIsPasswordKeeperAvailable = true;
                }
            }
        }
        if (this.f5151e) {
            this.f5149c = BinderC0958a.m6507a();
        } else if (this.mIsPasswordKeeperAvailable) {
            Log.d("AutoFillIntegrator", "PasswordKeeper available");
            this.f5150d = BinderC0955a.m6454a();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m6428a(Context context, View view, b bVar, c cVar, IBinder iBinder) {
        BinderC0958a binderC0958a;
        m6426b(context);
        if (this.f5151e && (binderC0958a = this.f5149c) != null) {
            binderC0958a.m6535a(context, view, bVar, cVar, iBinder);
        } else {
            if (!this.mIsPasswordKeeperAvailable || this.f5150d == null) {
                return;
            }
            Log.d("AutoFillIntegrator", "PK    : init()");
            this.f5150d.m6482a(context, view, bVar, cVar, iBinder);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m6430b() {
        BinderC0958a binderC0958a = this.f5149c;
        if (binderC0958a != null) {
            binderC0958a.m6546q();
            this.f5149c = null;
        }
        BinderC0955a binderC0955a = this.f5150d;
        if (binderC0955a != null) {
            binderC0955a.m6493q();
            this.f5150d = null;
        }
        m6425a(true);
    }

    /* JADX INFO: renamed from: a */
    public void m6429a(EditorInfo editorInfo, boolean z) {
        BinderC0955a binderC0955a;
        BinderC0958a binderC0958a;
        if (this.f5151e && (binderC0958a = this.f5149c) != null) {
            binderC0958a.m6536a(editorInfo, z);
        } else {
            if (!this.mIsPasswordKeeperAvailable || (binderC0955a = this.f5150d) == null) {
                return;
            }
            binderC0955a.m6483a(editorInfo, z);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m6431c() {
        BinderC0955a binderC0955a;
        BinderC0958a binderC0958a;
        if (this.f5151e && (binderC0958a = this.f5149c) != null) {
            binderC0958a.m6545p();
        } else {
            if (!this.mIsPasswordKeeperAvailable || (binderC0955a = this.f5150d) == null) {
                return;
            }
            binderC0955a.m6492p();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m6432d() {
        BinderC0955a binderC0955a;
        BinderC0958a binderC0958a;
        if (this.f5151e && (binderC0958a = this.f5149c) != null) {
            binderC0958a.m6539d();
        } else {
            if (!this.mIsPasswordKeeperAvailable || (binderC0955a = this.f5150d) == null) {
                return;
            }
            binderC0955a.m6486d();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m6433e() {
        BinderC0955a binderC0955a;
        BinderC0958a binderC0958a;
        if (this.f5151e && (binderC0958a = this.f5149c) != null) {
            binderC0958a.m6543n();
        } else {
            if (!this.mIsPasswordKeeperAvailable || (binderC0955a = this.f5150d) == null) {
                return;
            }
            binderC0955a.m6490n();
        }
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    /* JADX INFO: renamed from: f */
    public void mo6434f() {
        BinderC0955a binderC0955a;
        BinderC0958a binderC0958a;
        if (this.f5151e && (binderC0958a = this.f5149c) != null) {
            binderC0958a.mo6434f();
        } else {
            if (!this.mIsPasswordKeeperAvailable || (binderC0955a = this.f5150d) == null) {
                return;
            }
            binderC0955a.mo6434f();
        }
    }

    /* JADX INFO: renamed from: g */
    public void m6435g() {
        BinderC0955a binderC0955a;
        BinderC0958a binderC0958a;
        if (this.f5151e && (binderC0958a = this.f5149c) != null) {
            binderC0958a.m6548s();
        } else {
            if (!this.mIsPasswordKeeperAvailable || (binderC0955a = this.f5150d) == null) {
                return;
            }
            binderC0955a.m6495s();
        }
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    /* JADX INFO: renamed from: h */
    public void mo6436h() {
        BinderC0955a binderC0955a;
        BinderC0958a binderC0958a;
        if (this.f5151e && (binderC0958a = this.f5149c) != null) {
            binderC0958a.mo6436h();
        } else {
            if (!this.mIsPasswordKeeperAvailable || (binderC0955a = this.f5150d) == null) {
                return;
            }
            binderC0955a.mo6436h();
        }
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    /* JADX INFO: renamed from: i */
    public void mo6437i() {
        BinderC0955a binderC0955a;
        BinderC0958a binderC0958a;
        if (this.f5151e && (binderC0958a = this.f5149c) != null) {
            binderC0958a.mo6437i();
        } else {
            if (!this.mIsPasswordKeeperAvailable || (binderC0955a = this.f5150d) == null) {
                return;
            }
            binderC0955a.mo6437i();
        }
    }

    /* JADX INFO: renamed from: j */
    public String m6438j() {
        BinderC0955a binderC0955a;
        BinderC0958a binderC0958a;
        if (this.f5151e && (binderC0958a = this.f5149c) != null) {
            return binderC0958a.m6547r();
        }
        if (!this.mIsPasswordKeeperAvailable || (binderC0955a = this.f5150d) == null) {
            return null;
        }
        String strM6494r = binderC0955a.m6494r();
        Log.d("AutoFillIntegrator", "PK    : dump() {" + strM6494r + "}");
        return strM6494r;
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    /* JADX INFO: renamed from: k */
    public boolean mo6439k() {
        BinderC0955a binderC0955a;
        BinderC0958a binderC0958a;
        if (this.f5151e && (binderC0958a = this.f5149c) != null) {
            return binderC0958a.mo6439k();
        }
        if (!this.mIsPasswordKeeperAvailable || (binderC0955a = this.f5150d) == null) {
            return false;
        }
        return binderC0955a.mo6439k();
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    /* JADX INFO: renamed from: l */
    public boolean mo6440l() {
        BinderC0955a binderC0955a;
        BinderC0958a binderC0958a;
        if (this.f5151e && (binderC0958a = this.f5149c) != null) {
            return binderC0958a.mo6440l();
        }
        if (!this.mIsPasswordKeeperAvailable || (binderC0955a = this.f5150d) == null) {
            return false;
        }
        return binderC0955a.mo6440l();
    }

    /* JADX INFO: renamed from: m */
    public boolean m6441m() {
        BinderC0955a binderC0955a;
        BinderC0958a binderC0958a;
        if (this.f5151e && (binderC0958a = this.f5149c) != null) {
            return binderC0958a.m6544o();
        }
        if (!this.mIsPasswordKeeperAvailable || (binderC0955a = this.f5150d) == null) {
            return false;
        }
        return binderC0955a.m6491o();
    }

    /* JADX INFO: renamed from: n */
    public boolean m6442n() {
        BinderC0955a binderC0955a;
        BinderC0958a binderC0958a;
        if (this.f5151e && (binderC0958a = this.f5149c) != null) {
            return binderC0958a.m6538c();
        }
        if (!this.mIsPasswordKeeperAvailable || (binderC0955a = this.f5150d) == null) {
            return false;
        }
        return binderC0955a.m6485c();
    }

    /* JADX INFO: renamed from: o */
    public boolean m6443o() {
        BinderC0955a binderC0955a;
        BinderC0958a binderC0958a;
        if (this.f5151e && (binderC0958a = this.f5149c) != null) {
            return binderC0958a.m6541g();
        }
        if (!this.mIsPasswordKeeperAvailable || (binderC0955a = this.f5150d) == null) {
            return false;
        }
        return binderC0955a.m6488g();
    }

    @UsedForTesting
    boolean isPasswordKeeperAvailable() {
        return this.mIsPasswordKeeperAvailable;
    }

    /* JADX INFO: renamed from: p */
    public boolean m6444p() {
        return (this.f5151e && this.f5149c != null) || (this.mIsPasswordKeeperAvailable && this.f5150d != null);
    }

    /* JADX INFO: renamed from: q */
    public InterfaceC1012j m6445q() {
        BinderC0955a binderC0955a;
        BinderC0958a binderC0958a;
        if (this.f5151e && (binderC0958a = this.f5149c) != null) {
            return binderC0958a;
        }
        if (!this.mIsPasswordKeeperAvailable || (binderC0955a = this.f5150d) == null) {
            return null;
        }
        return binderC0955a;
    }

    /* JADX INFO: renamed from: r */
    public int m6446r() {
        BinderC0955a binderC0955a;
        BinderC0958a binderC0958a;
        if (this.f5151e && (binderC0958a = this.f5149c) != null) {
            return binderC0958a.m6537b();
        }
        if (!this.mIsPasswordKeeperAvailable || (binderC0955a = this.f5150d) == null) {
            return 0;
        }
        return binderC0955a.m6484b();
    }

    /* JADX INFO: renamed from: s */
    public String m6447s() {
        BinderC0955a binderC0955a;
        BinderC0958a binderC0958a;
        if (this.f5151e && (binderC0958a = this.f5149c) != null) {
            return binderC0958a.m6540e();
        }
        if (!this.mIsPasswordKeeperAvailable || (binderC0955a = this.f5150d) == null) {
            return null;
        }
        return binderC0955a.m6487e();
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    public int getKeyCode() {
        BinderC0955a binderC0955a;
        BinderC0958a binderC0958a;
        if (this.f5151e && (binderC0958a = this.f5149c) != null) {
            return binderC0958a.getKeyCode();
        }
        if (!this.mIsPasswordKeeperAvailable || (binderC0955a = this.f5150d) == null) {
            return -1;
        }
        return binderC0955a.getKeyCode();
    }

    /* JADX INFO: renamed from: t */
    a m6448t() {
        BinderC0955a binderC0955a;
        BinderC0958a binderC0958a;
        a aVar = a.STATE_NONE;
        if (!this.f5151e || (binderC0958a = this.f5149c) == null) {
            return (!this.mIsPasswordKeeperAvailable || (binderC0955a = this.f5150d) == null) ? aVar : binderC0955a.m6489j();
        }
        return binderC0958a.m6542j();
    }

    /* JADX INFO: renamed from: a */
    public static void m6425a(boolean z) {
        f5148b = z;
    }

    /* JADX INFO: renamed from: u */
    public static boolean m6427u() {
        return f5148b;
    }
}
