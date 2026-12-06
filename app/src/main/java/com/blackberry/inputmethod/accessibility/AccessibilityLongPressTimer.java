package com.blackberry.inputmethod.accessibility;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import com.blackberry.inputmethod.keyboard.Key;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.a.c */
/* JADX INFO: loaded from: classes.dex */
final class AccessibilityLongPressTimer extends Handler {

    /* JADX INFO: renamed from: a */
    private final LongPressTimerCallback mCallback;

    /* JADX INFO: renamed from: b */
    private final long mConfigAccessibilityLongPressTimeout;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.a.c$a */
    public interface LongPressTimerCallback {
        /* JADX INFO: renamed from: c */
        void performLongClickOn(Key key);
    }

    public AccessibilityLongPressTimer(LongPressTimerCallback longPressTimerCallback, Context context) {
        this.mCallback = longPressTimerCallback;
        this.mConfigAccessibilityLongPressTimeout = context.getResources().getInteger(R.integer.config_accessibility_long_press_key_timeout);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message.what == 1) {
            cancelLongPress();
            this.mCallback.performLongClickOn((Key) message.obj);
        } else {
            super.handleMessage(message);
        }
    }

    /* JADX INFO: renamed from: a */
    public void startLongPress(Key key) {
        cancelLongPress();
        sendMessageDelayed(obtainMessage(1, key), this.mConfigAccessibilityLongPressTimeout);
    }

    /* JADX INFO: renamed from: a */
    public void cancelLongPress() {
        removeMessages(1);
    }
}
