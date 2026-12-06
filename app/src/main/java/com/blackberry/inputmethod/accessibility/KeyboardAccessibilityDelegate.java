package com.blackberry.inputmethod.accessibility;

import android.os.SystemClock;
import android.support.v4.view.AccessibilityDelegateCompat;
import android.support.v4.view.ViewCompat;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import com.blackberry.inputmethod.keyboard.Key;
import com.blackberry.inputmethod.keyboard.KeyDetector;
import com.blackberry.inputmethod.keyboard.Keyboard;
import com.blackberry.inputmethod.keyboard.KeyboardView;

/* JADX INFO: renamed from: com.blackberry.inputmethod.a.f */
/* JADX INFO: loaded from: classes.dex */
public class KeyboardAccessibilityDelegate<KV extends KeyboardView> extends AccessibilityDelegateCompat {

    /* JADX INFO: renamed from: c */
    private static final String f3049c = "f";

    /* JADX INFO: renamed from: a */
    protected final KV f3050a;

    /* JADX INFO: renamed from: b */
    protected final KeyDetector f3051b;

    /* JADX INFO: renamed from: d */
    private Keyboard mKeyboard;

    /* JADX INFO: renamed from: e */
    private KeyboardAccessibilityNodeProvider<KV> mAccessibilityNodeProvider;

    /* JADX INFO: renamed from: f */
    private Key mLastHoverKey;

    /* JADX INFO: renamed from: c */
    public void performLongClickOn(Key key) {
    }

    /* JADX INFO: renamed from: g */
    protected void m3788g(Key key) {
    }

    public KeyboardAccessibilityDelegate(KV kv, KeyDetector keyDetector) {
        this.f3050a = kv;
        this.f3051b = keyDetector;
        ViewCompat.setAccessibilityDelegate(kv, this);
    }

    /* JADX INFO: renamed from: a */
    public void setKeyboard(Keyboard keyboard) {
        if (keyboard == null) {
            return;
        }
        KeyboardAccessibilityNodeProvider<KV> keyboardAccessibilityNodeProvider = this.mAccessibilityNodeProvider;
        if (keyboardAccessibilityNodeProvider != null) {
            keyboardAccessibilityNodeProvider.setKeyboard(keyboard);
        }
        this.mKeyboard = keyboard;
    }

    /* JADX INFO: renamed from: b */
    protected final Keyboard getKeyboard() {
        return this.mKeyboard;
    }

    /* JADX INFO: renamed from: d */
    protected final void m3784d(Key key) {
        this.mLastHoverKey = key;
    }

    /* JADX INFO: renamed from: c */
    protected final Key getLastHoverKey() {
        return this.mLastHoverKey;
    }

    /* JADX INFO: renamed from: a */
    protected void sendWindowStateChanged(int i) {
        if (i == 0) {
            return;
        }
        sendWindowStateChanged(this.f3050a.getContext().getString(i));
    }

    /* JADX INFO: renamed from: a */
    protected void sendWindowStateChanged(String str) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(32);
        this.f3050a.onInitializeAccessibilityEvent(accessibilityEventObtain);
        accessibilityEventObtain.getText().add(str);
        accessibilityEventObtain.setContentDescription(null);
        ViewParent parent = this.f3050a.getParent();
        if (parent != null) {
            parent.requestSendAccessibilityEvent(this.f3050a, accessibilityEventObtain);
        }
    }

    @Override // android.support.v4.view.AccessibilityDelegateCompat
    /* JADX INFO: renamed from: b, reason: collision with other method in class and merged with bridge method [inline-methods] */
    public KeyboardAccessibilityNodeProvider<KV> getAccessibilityNodeProvider(View view) {
        return getAccessibilityNodeProvider();
    }

    /* JADX INFO: renamed from: d */
    protected KeyboardAccessibilityNodeProvider<KV> getAccessibilityNodeProvider() {
        if (this.mAccessibilityNodeProvider == null) {
            this.mAccessibilityNodeProvider = new KeyboardAccessibilityNodeProvider<>(this.f3050a, this);
        }
        return this.mAccessibilityNodeProvider;
    }

    /* JADX INFO: renamed from: a */
    protected final Key getHoverKeyOf(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        return this.f3051b.detectHitKey((int) motionEvent.getX(actionIndex), (int) motionEvent.getY(actionIndex));
    }

    /* JADX INFO: renamed from: b */
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 7) {
            switch (actionMasked) {
                case 9:
                    mo3781c(motionEvent);
                    break;
                case 10:
                    mo3785e(motionEvent);
                    break;
                default:
                    Log.w(getClass().getSimpleName(), "Unknown hover event: " + motionEvent);
                    break;
            }
            return true;
        }
        mo3783d(motionEvent);
        return true;
    }

    /* JADX INFO: renamed from: c */
    protected void mo3781c(MotionEvent motionEvent) {
        Key hoverKeyOf = getHoverKeyOf(motionEvent);
        if (hoverKeyOf != null) {
            mo3787f(hoverKeyOf);
        }
        m3784d(hoverKeyOf);
    }

    /* JADX INFO: renamed from: d */
    protected void mo3783d(MotionEvent motionEvent) {
        Key lastHoverKey = getLastHoverKey();
        Key hoverKeyOf = getHoverKeyOf(motionEvent);
        if (hoverKeyOf != lastHoverKey) {
            if (lastHoverKey != null) {
                mo3789h(lastHoverKey);
            }
            if (hoverKeyOf != null) {
                mo3787f(hoverKeyOf);
            }
        }
        if (hoverKeyOf != null) {
            m3788g(hoverKeyOf);
        }
        m3784d(hoverKeyOf);
    }

    /* JADX INFO: renamed from: e */
    protected void mo3785e(MotionEvent motionEvent) {
        Key lastHoverKey = getLastHoverKey();
        Key hoverKeyOf = getHoverKeyOf(motionEvent);
        if (hoverKeyOf != lastHoverKey && lastHoverKey != null) {
            mo3789h(lastHoverKey);
        }
        if (hoverKeyOf != null) {
            mo3789h(hoverKeyOf);
            mo3786e(hoverKeyOf);
        }
        m3784d((Key) null);
    }

    /* JADX INFO: renamed from: e */
    public void mo3786e(Key key) {
        simulateTouchEvent(0, key);
        simulateTouchEvent(1, key);
    }

    /* JADX INFO: renamed from: a */
    private void simulateTouchEvent(int i, Key key) {
        int iCenterX = key.getHitBox().centerX();
        int iCenterY = key.getHitBox().centerY();
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, i, iCenterX, iCenterY, 0);
        this.f3050a.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    /* JADX INFO: renamed from: f */
    protected void mo3787f(Key key) {
        key.m6220af();
        this.f3050a.invalidateKey(key);
        KeyboardAccessibilityNodeProvider<KV> accessibilityNodeProvider = getAccessibilityNodeProvider();
        accessibilityNodeProvider.m3801a(key);
        accessibilityNodeProvider.performActionForKey(key, 64);
    }

    /* JADX INFO: renamed from: h */
    protected void mo3789h(Key key) {
        key.m6221ag();
        this.f3050a.invalidateKey(key);
        getAccessibilityNodeProvider().m3803b(key);
    }
}
