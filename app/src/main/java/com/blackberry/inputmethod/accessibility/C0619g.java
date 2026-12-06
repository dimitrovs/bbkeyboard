package com.blackberry.inputmethod.accessibility;

import android.inputmethodservice.Keyboard;
import android.inputmethodservice.KeyboardView;
import android.os.SystemClock;
import android.support.v4.view.AccessibilityDelegateCompat;
import android.support.v4.view.ViewCompat;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: com.blackberry.inputmethod.a.g */
/* JADX INFO: loaded from: classes.dex */
public class C0619g<KV extends KeyboardView> extends AccessibilityDelegateCompat {

    /* JADX INFO: renamed from: b */
    private static final String f3055b = KeyboardAccessibilityDelegate.class.getSimpleName();

    /* JADX INFO: renamed from: a */
    protected final KV f3056a;

    /* JADX INFO: renamed from: c */
    private Keyboard f3057c;

    /* JADX INFO: renamed from: d */
    private C0621i<KV> f3058d;

    /* JADX INFO: renamed from: b */
    public void m3795b(Keyboard.Key key) {
    }

    public C0619g(KV kv) {
        this.f3056a = kv;
        ViewCompat.setAccessibilityDelegate(kv, this);
    }

    /* JADX INFO: renamed from: a */
    public void m3792a(Keyboard keyboard) {
        if (keyboard == null) {
            return;
        }
        C0621i<KV> c0621i = this.f3058d;
        if (c0621i != null) {
            c0621i.m3812a(keyboard);
        }
        this.f3057c = keyboard;
    }

    @Override // android.support.v4.view.AccessibilityDelegateCompat
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C0621i<KV> getAccessibilityNodeProvider(View view) {
        return m3793b();
    }

    /* JADX INFO: renamed from: b */
    protected C0621i<KV> m3793b() {
        if (this.f3058d == null) {
            this.f3058d = new C0621i<>(this.f3056a, this);
        }
        return this.f3058d;
    }

    /* JADX INFO: renamed from: a */
    public void m3791a(Keyboard.Key key) {
        m3790a(0, key);
        m3790a(1, key);
    }

    /* JADX INFO: renamed from: a */
    private void m3790a(int i, Keyboard.Key key) {
        int i2 = key.x + (key.width / 2);
        int i3 = key.y + (key.height / 2);
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, i, i2, i3, 0);
        this.f3056a.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }
}
