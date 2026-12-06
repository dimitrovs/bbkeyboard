package com.blackberry.inputmethod.keyboard.internal;

import com.blackberry.inputmethod.keyboard.Key;
import com.blackberry.inputmethod.keyboard.PointerTracker;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.ac */
/* JADX INFO: loaded from: classes.dex */
public interface TimerProxy {
    /* JADX INFO: renamed from: a */
    void startTypingStateTimer(Key key);

    /* JADX INFO: renamed from: a */
    void mo7104a(PointerTracker pointerTracker);

    /* JADX INFO: renamed from: a */
    void mo7105a(PointerTracker pointerTracker, int i);

    /* JADX INFO: renamed from: a */
    void startKeyRepeatTimerOf(PointerTracker pointerTracker, int i, int i2);

    /* JADX INFO: renamed from: b */
    void mo7107b(PointerTracker pointerTracker);

    /* JADX INFO: renamed from: b */
    void mo7108b(PointerTracker pointerTracker, int i);

    /* JADX INFO: renamed from: c */
    void mo7110c();

    /* JADX INFO: renamed from: d */
    void mo7113d(PointerTracker pointerTracker);

    /* JADX INFO: renamed from: e */
    boolean mo7114e();
}
