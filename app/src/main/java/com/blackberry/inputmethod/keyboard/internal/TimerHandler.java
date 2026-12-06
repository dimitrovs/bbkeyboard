package com.blackberry.inputmethod.keyboard.internal;

import android.os.Message;
import android.view.ViewConfiguration;
import com.blackberry.inputmethod.core.utils.LeakGuardHandlerWrapper;
import com.blackberry.inputmethod.keyboard.Key;
import com.blackberry.inputmethod.keyboard.PointerTracker;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.ab */
/* JADX INFO: loaded from: classes.dex */
public final class TimerHandler extends LeakGuardHandlerWrapper<TimerHandler.a> implements TimerProxy {

    /* JADX INFO: renamed from: a */
    private final int f5839a;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.ab$a */
    public interface a {
        /* JADX INFO: renamed from: c */
        void mo6315c(PointerTracker pointerTracker);

        /* JADX INFO: renamed from: g */
        void mo6321g();

        /* JADX INFO: renamed from: h */
        void mo6322h();
    }

    public TimerHandler(a aVar, int i) {
        super(aVar);
        this.f5839a = i;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        a aVarV = getOwnerInstance();
        if (aVarV == null) {
            return;
        }
        PointerTracker pointerTracker = (PointerTracker) message.obj;
        int i = message.what;
        if (i != 5) {
            switch (i) {
                case 0:
                    aVarV.mo6321g();
                    break;
                case 1:
                    pointerTracker.onKeyRepeat(message.arg1, message.arg2);
                    break;
                case 2:
                case 3:
                    m7112d();
                    aVarV.mo6315c(pointerTracker);
                    break;
            }
            return;
        }
        pointerTracker.m7660w();
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.TimerProxy
    /* JADX INFO: renamed from: a */
    public void startKeyRepeatTimerOf(PointerTracker pointerTracker, int i, int i2) {
        Key key = pointerTracker.getKey();
        if (key == null || i2 == 0) {
            return;
        }
        sendMessageDelayed(obtainMessage(1, key.m6232c(), i, pointerTracker), i2);
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.TimerProxy
    /* JADX INFO: renamed from: a */
    public void mo7104a(PointerTracker pointerTracker) {
        removeMessages(1, pointerTracker);
    }

    /* JADX INFO: renamed from: a */
    public void m7102a() {
        removeMessages(1);
    }

    /* JADX INFO: renamed from: b */
    public boolean m7109b() {
        return hasMessages(1);
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.TimerProxy
    /* JADX INFO: renamed from: a */
    public void mo7105a(PointerTracker pointerTracker, int i) {
        Key key = pointerTracker.getKey();
        if (key == null) {
            return;
        }
        sendMessageDelayed(obtainMessage(key.m6232c() == -1 ? 3 : 2, pointerTracker), i);
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.TimerProxy
    /* JADX INFO: renamed from: b */
    public void mo7107b(PointerTracker pointerTracker) {
        removeMessages(2, pointerTracker);
        removeMessages(3, pointerTracker);
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.TimerProxy
    /* JADX INFO: renamed from: b */
    public void mo7108b(PointerTracker pointerTracker, int i) {
        sendMessageDelayed(obtainMessage(5, pointerTracker), i);
    }

    /* JADX INFO: renamed from: c */
    public void m7111c(PointerTracker pointerTracker) {
        removeMessages(5, pointerTracker);
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.TimerProxy
    /* JADX INFO: renamed from: c */
    public void mo7110c() {
        removeMessages(3);
    }

    /* JADX INFO: renamed from: d */
    public void m7112d() {
        removeMessages(2);
        removeMessages(3);
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.TimerProxy
    /* JADX INFO: renamed from: a */
    public void startTypingStateTimer(Key key) {
        if (key.m6256t() || key.m6259w()) {
            return;
        }
        boolean zMo7114e = mo7114e();
        removeMessages(0);
        a aVarV = getOwnerInstance();
        if (aVarV == null) {
            return;
        }
        int iM6232c = key.m6232c();
        if (iM6232c == 32 || iM6232c == 10) {
            if (zMo7114e) {
                aVarV.mo6321g();
            }
        } else {
            sendMessageDelayed(obtainMessage(0), this.f5839a);
            if (zMo7114e) {
                return;
            }
            aVarV.mo6322h();
        }
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.TimerProxy
    /* JADX INFO: renamed from: e */
    public boolean mo7114e() {
        return hasMessages(0);
    }

    /* JADX INFO: renamed from: f */
    public void m7115f() {
        sendMessageDelayed(obtainMessage(4), ViewConfiguration.getDoubleTapTimeout());
    }

    /* JADX INFO: renamed from: g */
    public void m7116g() {
        removeMessages(4);
    }

    /* JADX INFO: renamed from: h */
    public boolean m7117h() {
        return hasMessages(4);
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.TimerProxy
    /* JADX INFO: renamed from: d */
    public void mo7113d(PointerTracker pointerTracker) {
        mo7104a(pointerTracker);
        mo7107b(pointerTracker);
        m7111c(pointerTracker);
    }

    /* JADX INFO: renamed from: i */
    public void m7118i() {
        m7102a();
        m7112d();
    }

    /* JADX INFO: renamed from: j */
    public void m7119j() {
        m7118i();
    }
}
