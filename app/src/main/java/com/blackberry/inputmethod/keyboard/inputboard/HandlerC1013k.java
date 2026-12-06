package com.blackberry.inputmethod.keyboard.inputboard;

import android.os.Message;
import com.blackberry.inputmethod.core.utils.LeakGuardHandlerWrapper;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.inputboard.k */
/* JADX INFO: loaded from: classes.dex */
public class HandlerC1013k extends LeakGuardHandlerWrapper<HandlerC1013k.a> {

    /* JADX INFO: renamed from: a */
    private long f5816a;

    /* JADX INFO: renamed from: b */
    private a f5817b;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.inputboard.k$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo7066a();

        /* JADX INFO: renamed from: b */
        void mo7067b();
    }

    public HandlerC1013k(a aVar, long j) {
        super(aVar);
        this.f5816a = j;
        this.f5817b = aVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        a aVar = this.f5817b;
        if (aVar == null) {
        }
        switch (message.what) {
            case 0:
                aVar.mo7066a();
                break;
            case 1:
                aVar.mo7067b();
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m7068a() {
        if (hasMessages(1)) {
            removeMessages(1);
        } else {
            sendMessage(obtainMessage(0));
        }
        sendMessageDelayed(obtainMessage(1), this.f5816a);
    }
}
