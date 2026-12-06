package com.blackberry.inputmethod.keyboard.internal;

import android.os.Message;
import com.blackberry.inputmethod.core.utils.LeakGuardHandlerWrapper;
import com.blackberry.inputmethod.keyboard.Key;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.h */
/* JADX INFO: loaded from: classes.dex */
public class HandlerC1049h extends LeakGuardHandlerWrapper<HandlerC1049h.a> {

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.h$a */
    public interface a {
        /* JADX INFO: renamed from: d */
        void mo6318d(Key key);

        /* JADX INFO: renamed from: i */
        void mo6323i();
    }

    public HandlerC1049h(a aVar) {
        super(aVar);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        a aVarV = getOwnerInstance();
        if (aVarV != null && message.what == 0) {
            aVarV.mo6318d((Key) message.obj);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m7353a(long j, Key key) {
        sendMessageDelayed(obtainMessage(0, key), j);
    }

    /* JADX INFO: renamed from: b */
    private void m7351b() {
        removeMessages(0);
        a aVarV = getOwnerInstance();
        if (aVarV == null) {
            return;
        }
        aVarV.mo6323i();
    }

    /* JADX INFO: renamed from: a */
    public void m7352a() {
        m7351b();
    }
}
