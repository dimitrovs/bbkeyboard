package com.blackberry.inputmethod.accessibility;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import com.blackberry.inputmethod.keyboard.Key;

/* JADX INFO: renamed from: com.blackberry.inputmethod.a.a */
/* JADX INFO: loaded from: classes.dex */
final class HandlerC0613a extends Handler {

    /* JADX INFO: renamed from: a */
    private final a f3031a;

    /* JADX INFO: renamed from: b */
    private long f3032b = 0;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.a.a$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo3738a(Key key);
    }

    public HandlerC0613a(a aVar, Context context) {
        this.f3031a = aVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message.what == 1) {
            this.f3031a.mo3738a((Key) message.obj);
        } else {
            super.handleMessage(message);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m3736a(long j) {
        this.f3032b = j;
    }

    /* JADX INFO: renamed from: a */
    public void m3737a(Key key) {
        sendMessageDelayed(obtainMessage(1, key), this.f3032b);
    }
}
