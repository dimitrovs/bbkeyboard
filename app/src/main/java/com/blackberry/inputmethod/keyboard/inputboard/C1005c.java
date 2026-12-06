package com.blackberry.inputmethod.keyboard.inputboard;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.view.View;
import com.blackberry.inputmethod.core.BlackBerryIME;
import com.blackberry.inputmethod.core.enterprise.C0688a;
import com.blackberry.inputmethod.core.inputlogic.C0678e;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.p052c.ClipboardManagerOnPrimaryClipChangedListenerC0626b;
import com.blackberry.inputmethod.p062h.C0933a;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.keyboard.R;
import com.blackberry.profile.C1142d;
import com.blackberry.profile.C1144f;
import com.blackberry.profile.InterfaceC1140b;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.inputboard.c */
/* JADX INFO: loaded from: classes.dex */
public class C1005c implements ClipboardView.InterfaceC0980a, InterfaceC1012j, InterfaceC1140b {

    /* JADX INFO: renamed from: a */
    private static final String f5746a = "c";

    /* JADX INFO: renamed from: b */
    private static final String f5747b = C1005c.class.getPackage().getName() + f5746a;

    /* JADX INFO: renamed from: c */
    private a f5748c;

    /* JADX INFO: renamed from: d */
    private BlackBerryIME f5749d;

    /* JADX INFO: renamed from: e */
    private final C0940h f5750e;

    /* JADX INFO: renamed from: f */
    private ClipboardView mInputboardClipboardView;

    /* JADX INFO: renamed from: g */
    private ClipboardManagerOnPrimaryClipChangedListenerC0626b f5752g;

    /* JADX INFO: renamed from: i */
    private Handler f5754i = new Handler(Looper.getMainLooper()) { // from class: com.blackberry.inputmethod.keyboard.inputboard.c.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Bundle data;
            ClipData clipData;
            if (C1005c.this.f5752g == null || (data = message.getData()) == null || (clipData = (ClipData) data.getParcelable("clipdata")) == null) {
                return;
            }
            C1005c.this.f5752g.m3880a(clipData);
        }
    };

    /* JADX INFO: renamed from: h */
    private boolean f5753h = false;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.inputboard.c$a */
    public interface a {
        /* JADX INFO: renamed from: n */
        void mo4791n();

        /* JADX INFO: renamed from: o */
        void mo4792o();
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    public int getKeyCode() {
        return -25;
    }

    public C1005c(BlackBerryIME blackBerryIME, a aVar) {
        this.f5748c = aVar;
        this.f5749d = blackBerryIME;
        this.f5750e = this.f5749d.m4031J();
        this.f5752g = new ClipboardManagerOnPrimaryClipChangedListenerC0626b(blackBerryIME);
        C1142d.m8006a(f5747b, this, (Object) null);
    }

    /* JADX INFO: renamed from: a */
    public void m6970a(boolean z) {
        this.f5753h = z;
        ClipboardView clipboardView = this.mInputboardClipboardView;
        if (clipboardView != null) {
            clipboardView.setManaged(z);
        }
        this.f5752g.m3884a(z);
    }

    /* JADX INFO: renamed from: a */
    public void m6969a(View view) {
        ClipboardView clipboardView = this.mInputboardClipboardView;
        if (clipboardView != null) {
            clipboardView.m6859f();
            this.mInputboardClipboardView.setListener(null);
        }
        this.mInputboardClipboardView = (ClipboardView) view.findViewById(R.id.inputboard_clipboard_view);
        ClipboardView clipboardView2 = this.mInputboardClipboardView;
        if (clipboardView2 != null) {
            clipboardView2.setListener(this);
            this.mInputboardClipboardView.m6851a(this.f5752g, this.f5749d, this.f5753h);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m6968a() {
        m6975g();
    }

    /* JADX INFO: renamed from: b */
    public void m6971b() {
        if (m6972c()) {
            this.mInputboardClipboardView.m6859f();
            this.mInputboardClipboardView.setListener(null);
            this.mInputboardClipboardView = null;
        }
        if (m6967n()) {
            this.f5752g.m3885b();
        }
        this.f5748c = null;
        this.f5749d = null;
        C1142d.m8005a(f5747b);
    }

    /* JADX INFO: renamed from: n */
    private boolean m6967n() {
        return this.f5752g != null;
    }

    /* JADX INFO: renamed from: c */
    public boolean m6972c() {
        return this.mInputboardClipboardView != null;
    }

    /* JADX INFO: renamed from: d */
    public boolean m6973d() {
        return m6972c() && (this.mInputboardClipboardView.m6854b() || this.mInputboardClipboardView.m6856c());
    }

    /* JADX INFO: renamed from: e */
    public void m6974e() {
        if (!m6972c() || this.mInputboardClipboardView.m6854b()) {
            return;
        }
        C0861ab.m5530b(f5746a, "Showing Clipboard");
        this.mInputboardClipboardView.setOpening(true);
        this.f5748c.mo4791n();
        this.mInputboardClipboardView.m6857d();
        this.mInputboardClipboardView.setOpening(false);
        this.f5750e.m6167b().m6111a(C0933a.a.INPUT_BOARD_CLIPBOARD_MODE_INVOKED_COUNT);
        this.mInputboardClipboardView.getContext();
    }

    /* JADX INFO: renamed from: g */
    public void m6975g() {
        if (m6972c() && this.mInputboardClipboardView.m6854b()) {
            C0861ab.m5530b(f5746a, "Hiding Clipboard");
            this.mInputboardClipboardView.m6858e();
            this.f5748c.mo4792o();
            this.f5750e.m6167b().m6111a(C0933a.a.INPUT_BOARD_CLIPBOARD_MODE_HIDDEN_COUNT);
        }
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.ClipboardView.InterfaceC0980a
    /* JADX INFO: renamed from: j */
    public void mo6860j() {
        this.f5749d.m4105at().m4491d();
    }

    /* JADX INFO: renamed from: m */
    public int m6976m() {
        if (m6972c()) {
            return this.mInputboardClipboardView.getViewHeight();
        }
        return 0;
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    /* JADX INFO: renamed from: h */
    public void mo6436h() {
        m6975g();
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    /* JADX INFO: renamed from: i */
    public void mo6437i() {
        m6974e();
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    /* JADX INFO: renamed from: k */
    public boolean mo6439k() {
        return m6973d();
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    /* JADX INFO: renamed from: l */
    public boolean mo6440l() {
        C0678e c0678eM4539a = C0678e.m4539a();
        return c0678eM4539a != null && c0678eM4539a.m4549f();
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    /* JADX INFO: renamed from: f */
    public void mo6434f() {
        if (m6973d()) {
            this.mInputboardClipboardView.requestLayout();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m6966a(Context context) {
        C1144f c1144fM4624c = C0688a.m4624c(context);
        if (c1144fM4624c != null) {
            Intent intentPutExtra = new Intent().setClass(context, ClipboardWorkSender.class).putExtra("messenger", new Messenger(this.f5754i));
            C0861ab.m5532c(f5746a, "Kicking ClipboardWorkSender");
            C1142d.m8014b(context, c1144fM4624c, intentPutExtra);
        }
    }

    @Override // com.blackberry.profile.InterfaceC1140b
    /* JADX INFO: renamed from: a */
    public void mo4577a(int i, Object obj) {
        switch (i) {
            case 1:
                C0861ab.m5532c(f5746a, "HA communication enabled");
                if (C0688a.m4619a(this.f5749d) && C0688a.m4623b(this.f5749d) && !C0688a.m4626e(this.f5749d)) {
                    m6966a(this.f5749d);
                    break;
                }
                break;
            case 2:
                C0861ab.m5532c(f5746a, "HA communication disabled");
                break;
        }
    }
}
