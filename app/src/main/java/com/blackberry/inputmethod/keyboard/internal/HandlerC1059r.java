package com.blackberry.inputmethod.keyboard.internal;

import android.os.Message;
import com.blackberry.inputmethod.core.utils.LeakGuardHandlerWrapper;
import com.blackberry.inputmethod.p059e.AbstractC0918e;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.r */
/* JADX INFO: loaded from: classes.dex */
public class HandlerC1059r extends LeakGuardHandlerWrapper<HandlerC1059r.a> {

    /* JADX INFO: renamed from: a */
    private b f6218a;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.r$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo5979a(AbstractC0918e abstractC0918e, int i);
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.r$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo7253a();

        /* JADX INFO: renamed from: b */
        void mo7254b();
    }

    public HandlerC1059r(AbstractC0918e abstractC0918e) {
        super(abstractC0918e);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        a aVarV = getOwnerInstance();
        if (aVarV == null) {
            return;
        }
        AbstractC0918e abstractC0918e = (AbstractC0918e) message.obj;
        int i = message.arg1;
        if (message.what != 1) {
            return;
        }
        aVarV.mo5979a(abstractC0918e, i);
        if (i == 60 || i == 59) {
            this.f6218a.mo7253a();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m7405a(AbstractC0918e abstractC0918e, int i, int i2) {
        sendMessageDelayed(obtainMessage(1, i, 0, abstractC0918e), i2);
        if (i == 60 || i == 59) {
            this.f6218a.mo7254b();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m7404a() {
        removeMessages(1);
    }

    /* JADX INFO: renamed from: b */
    public void m7407b() {
        sendMessageDelayed(obtainMessage(2), AbstractC0918e.m5950e());
    }

    /* JADX INFO: renamed from: c */
    public void m7408c() {
        removeMessages(2);
    }

    /* JADX INFO: renamed from: d */
    public boolean m7409d() {
        return hasMessages(2);
    }

    /* JADX INFO: renamed from: a */
    public void m7406a(b bVar) {
        this.f6218a = bVar;
    }
}
