package com.blackberry.inputmethod.p059e;

import android.text.Editable;
import android.text.NoCopySpan;
import android.text.Spannable;
import android.text.Spanned;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.keyboard.internal.HandlerC1059r;
import com.blackberry.nuanceshim.NuanceSDK;

/* JADX INFO: renamed from: com.blackberry.inputmethod.e.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0918e implements HandlerC1059r.a {

    /* JADX INFO: renamed from: a */
    private static final int f4640a = ViewConfiguration.getDoubleTapTimeout() * 2;

    /* JADX INFO: renamed from: f */
    private static final Object f4641f = new NoCopySpan.Concrete();

    /* JADX INFO: renamed from: g */
    private static final Object f4642g = new NoCopySpan.Concrete();

    /* JADX INFO: renamed from: h */
    private static final Object f4643h = new NoCopySpan.Concrete();

    /* JADX INFO: renamed from: i */
    private static final Object f4644i = new NoCopySpan.Concrete();

    /* JADX INFO: renamed from: c */
    private int f4646c = 0;

    /* JADX INFO: renamed from: d */
    private boolean f4647d = false;

    /* JADX INFO: renamed from: e */
    private boolean f4648e = false;

    /* JADX INFO: renamed from: b */
    private HandlerC1059r mTimer = new HandlerC1059r(this);

    /* JADX INFO: renamed from: a */
    public static boolean m5947a(int i) {
        return i == 59 || i == 60;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m5948b(int i) {
        return i == 57 || i == 58;
    }

    protected AbstractC0918e() {
    }

    @UsedForTesting
    public void setTimer(HandlerC1059r handlerC1059r) {
        this.mTimer = handlerC1059r;
    }

    /* JADX INFO: renamed from: a */
    public void m5952a(Spannable spannable) {
        m5957c();
        m5960d();
        this.f4648e = false;
        spannable.removeSpan(f4641f);
        spannable.removeSpan(f4642g);
        spannable.removeSpan(f4643h);
        spannable.removeSpan(f4644i);
    }

    /* JADX INFO: renamed from: b */
    public void m5956b(Spannable spannable) {
        m5957c();
        m5960d();
        spannable.removeSpan(f4642g);
    }

    /* JADX INFO: renamed from: c */
    public void m5959c(Spannable spannable) {
        m5957c();
        m5960d();
        m5953a(false);
        spannable.removeSpan(f4641f);
    }

    /* JADX INFO: renamed from: a */
    public static int m5941a(CharSequence charSequence) {
        return m5943a(charSequence, f4644i, 2048, 2048) | m5943a(charSequence, f4641f, 1, 256) | m5943a(charSequence, f4642g, 2, 512) | m5943a(charSequence, f4643h, 4, NuanceSDK.MAX_CONTEXT_LENGTH);
    }

    /* JADX INFO: renamed from: a */
    public static int m5942a(CharSequence charSequence, KeyEvent keyEvent) {
        int metaState = keyEvent.getMetaState();
        return keyEvent.getKeyCharacterMap().getModifierBehavior() == 1 ? metaState | m5941a(charSequence) : metaState;
    }

    /* JADX INFO: renamed from: a */
    private static int m5943a(CharSequence charSequence, Object obj, int i, int i2) {
        if (!(charSequence instanceof Spanned)) {
            return 0;
        }
        int spanFlags = ((Spanned) charSequence).getSpanFlags(obj);
        if (spanFlags == 67108881) {
            return i2;
        }
        if (spanFlags != 0) {
            return i;
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public void m5961d(Spannable spannable) {
        this.f4648e = false;
        m5946a(spannable, f4641f);
        m5946a(spannable, f4642g);
        m5946a(spannable, f4643h);
    }

    /* JADX INFO: renamed from: a */
    private static void m5946a(Spannable spannable, Object obj) {
        int spanFlags = spannable.getSpanFlags(obj);
        if (spanFlags == 16777233) {
            spannable.setSpan(obj, 0, 0, 50331665);
        } else if (spanFlags == 33554449) {
            spannable.removeSpan(obj);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m5954a(View view, Editable editable, int i, KeyEvent keyEvent) {
        m5949d(i);
        if (!this.mTimer.m7409d() || i != this.f4646c) {
            m5960d();
            if ((C0919f.m5965d(i) && m5941a((CharSequence) editable) != 256) || (C0919f.m5966e(i) && m5941a((CharSequence) editable) != 512)) {
                m5958c(i);
            }
        } else {
            this.f4647d = true;
        }
        if (m5947a(i) && this.f4648e) {
            this.f4648e = false;
            return true;
        }
        if (C0919f.m5965d(i)) {
            m5944a(editable, f4641f);
            return true;
        }
        if (C0919f.m5966e(i)) {
            m5944a(editable, f4642g);
            return true;
        }
        if (i != 63) {
            return false;
        }
        m5944a(editable, f4643h);
        return true;
    }

    /* JADX INFO: renamed from: a */
    private void m5944a(Editable editable, Object obj) {
        int spanFlags = editable.getSpanFlags(obj);
        if (spanFlags == 16777233) {
            return;
        }
        if (spanFlags == 33554449) {
            editable.removeSpan(obj);
        } else {
            if (spanFlags == 50331665) {
                return;
            }
            if (spanFlags == 67108881) {
                editable.removeSpan(obj);
            } else {
                editable.setSpan(obj, 0, 0, 16777233);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m5955a(View view, Editable editable, int i, KeyEvent keyEvent, boolean z) {
        this.mTimer.m7404a();
        if (this.mTimer.m7409d() && this.f4647d) {
            m5951a(editable, i);
            m5960d();
            return true;
        }
        if (C0919f.m5965d(i)) {
            m5945a(editable, f4641f, keyEvent, z);
            return true;
        }
        if (C0919f.m5966e(i)) {
            m5945a(editable, f4642g, keyEvent, z);
            return true;
        }
        if (i != 63) {
            return false;
        }
        m5945a(editable, f4643h, keyEvent, z);
        return true;
    }

    /* JADX INFO: renamed from: a */
    private void m5945a(Editable editable, Object obj, KeyEvent keyEvent, boolean z) {
        int spanFlags = editable.getSpanFlags(obj);
        if (keyEvent.getKeyCharacterMap().getModifierBehavior() != 1) {
            editable.removeSpan(obj);
            return;
        }
        if (spanFlags == 50331665) {
            editable.removeSpan(obj);
            return;
        }
        if (spanFlags == 16777233) {
            editable.setSpan(obj, 0, 0, 33554449);
        } else if (spanFlags == 67108881 && z) {
            editable.removeSpan(obj);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m5949d(int i) {
        int i2 = Settings.getInstance().getCurrent().f4165z * 2;
        int i3 = Settings.getInstance().getCurrent().mLongpressShiftKeyTimeout;
        if (m5947a(i)) {
            this.mTimer.m7405a(this, 59, i3);
        } else if (m5948b(i)) {
            this.mTimer.m7405a(this, 57, i2);
        }
    }

    /* JADX INFO: renamed from: a */
    protected void m5951a(Editable editable, int i) {
        if (m5947a(i) && m5941a((CharSequence) editable) != 256) {
            editable.setSpan(f4641f, 0, 0, 67108881);
        } else {
            if (!m5948b(i) || m5941a((CharSequence) editable) == 512) {
                return;
            }
            editable.setSpan(f4642g, 0, 0, 67108881);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m5957c() {
        this.mTimer.m7404a();
    }

    /* JADX INFO: renamed from: d */
    protected void m5960d() {
        this.mTimer.m7408c();
        this.f4647d = false;
        this.f4646c = 0;
    }

    /* JADX INFO: renamed from: c */
    protected void m5958c(int i) {
        this.mTimer.m7407b();
        this.f4646c = i;
    }

    /* JADX INFO: renamed from: e */
    public static int m5950e() {
        return f4640a;
    }

    /* JADX INFO: renamed from: f */
    public HandlerC1059r m5962f() {
        return this.mTimer;
    }

    /* JADX INFO: renamed from: a */
    protected void m5953a(boolean z) {
        this.f4648e = z;
    }

    /* JADX INFO: renamed from: g */
    protected boolean m5963g() {
        return this.f4648e;
    }
}
