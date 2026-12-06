package com.blackberry.inputmethod.accessibility;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import com.blackberry.inputmethod.keyboard.Key;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.a.b */
/* JADX INFO: loaded from: classes.dex */
final class HandlerC0614b extends Handler {

    /* JADX INFO: renamed from: a */
    private final a f3033a;

    /* JADX INFO: renamed from: b */
    private final int mAccessibilityKeyRepeatTimeout;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.a.b$a */
    public interface a {
        /* JADX INFO: renamed from: b */
        void mo3742b(Key key);
    }

    public HandlerC0614b(a aVar, Context context) {
        this.f3033a = aVar;
        this.mAccessibilityKeyRepeatTimeout = context.getResources().getInteger(R.integer.config_accessibility_key_repeat_timeout);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message.what == 1) {
            this.f3033a.mo3742b((Key) message.obj);
        } else {
            super.handleMessage(message);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m3740a(Key key) {
        m3741b(key);
    }

    /* JADX INFO: renamed from: b */
    public void m3741b(Key key) {
        sendMessageDelayed(obtainMessage(1, key), this.mAccessibilityKeyRepeatTimeout);
    }

    /* JADX INFO: renamed from: a */
    public void m3739a() {
        removeMessages(1);
    }
}
