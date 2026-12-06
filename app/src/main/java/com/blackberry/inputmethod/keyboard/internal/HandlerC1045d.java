package com.blackberry.inputmethod.keyboard.internal;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import com.blackberry.inputmethod.keyboard.AbstractC1072n;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.d */
/* JADX INFO: loaded from: classes.dex */
public final class HandlerC1045d extends Handler implements InterfaceC1046e {

    /* JADX INFO: renamed from: a */
    private final int f6118a;

    /* JADX INFO: renamed from: b */
    private int mTimeoutCount = 0;

    @UsedForTesting
    public int getBatchInputTimerMSGID() {
        return 1;
    }

    public HandlerC1045d(int i) {
        this.f6118a = i;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        AbstractC1072n abstractC1072n = (AbstractC1072n) message.obj;
        if (message.what != 1) {
            return;
        }
        this.mTimeoutCount++;
        abstractC1072n.mo6396a(SystemClock.uptimeMillis());
        mo7331a(abstractC1072n);
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.InterfaceC1046e
    /* JADX INFO: renamed from: a */
    public void mo7331a(AbstractC1072n abstractC1072n) {
        if (this.f6118a <= 0) {
            return;
        }
        removeMessages(1, abstractC1072n);
        sendMessageDelayed(obtainMessage(1, abstractC1072n), this.f6118a);
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.InterfaceC1046e
    /* JADX INFO: renamed from: b */
    public void mo7332b(AbstractC1072n abstractC1072n) {
        removeMessages(1, abstractC1072n);
        this.mTimeoutCount = 0;
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.InterfaceC1046e
    /* JADX INFO: renamed from: a */
    public void mo7330a() {
        removeMessages(1);
        this.mTimeoutCount = 0;
    }

    @UsedForTesting
    public int getTimeoutCount() {
        return this.mTimeoutCount;
    }
}
