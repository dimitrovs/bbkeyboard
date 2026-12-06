package com.blackberry.inputmethod.keyboard;

import android.annotation.SuppressLint;
import android.os.SystemClock;
import android.util.Log;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.keyboard.internal.BatchInputArbiter;
import com.blackberry.inputmethod.keyboard.internal.GestureStrokeRecognitionPoints;
import com.blackberry.inputmethod.keyboard.internal.PointerTrackerQueue;
import com.blackberry.inputmethod.p062h.C0940h;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.n */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1072n implements PointerTrackerQueue.Element, BatchInputArbiter.BatchInputArbiterListener, GestureStrokeRecognitionPoints.a {

    /* JADX INFO: renamed from: d */
    @SuppressLint({"StaticFieldLeak"})
    protected static C0940h f6310d = null;

    /* JADX INFO: renamed from: g */
    private static final String f6311g = "n";

    /* JADX INFO: renamed from: a */
    protected boolean f6312a = false;

    /* JADX INFO: renamed from: b */
    protected boolean f6313b = false;

    /* JADX INFO: renamed from: c */
    protected boolean f6314c;

    /* JADX INFO: renamed from: e */
    protected long f6315e;

    /* JADX INFO: renamed from: f */
    public final int f6316f;

    /* JADX INFO: renamed from: a */
    public abstract void mo6396a(long j);

    /* JADX INFO: renamed from: b */
    protected abstract void mo6398b(long j);

    public AbstractC1072n(int i) {
        this.f6316f = i;
    }

    /* JADX INFO: renamed from: k */
    protected boolean m7479k() {
        return this.f6313b;
    }

    /* JADX INFO: renamed from: a */
    protected void mo7477a(int i, int i2, long j) {
        if (C0861ab.m5529a(f6311g, 3)) {
            printTouchEvent("onCancelEvt:", i, i2, j);
        }
        mo6398b(j);
    }

    /* JADX INFO: renamed from: l */
    protected void m7480l() {
        this.f6315e = 0L;
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.GestureStrokeRecognitionPoints.a
    /* JADX INFO: renamed from: b */
    public void mo7390b(int i) {
        this.f6315e += (long) i;
    }

    /* JADX INFO: renamed from: a */
    protected void printTouchEvent(String str, int i, int i2, long j) {
        Log.d(f6311g, String.format("[%d]%s %4d %4d %5d", Integer.valueOf(this.f6316f), str, Integer.valueOf(i), Integer.valueOf(i2), Long.valueOf(j)));
    }

    /* JADX INFO: renamed from: m */
    public void m7481m() {
        mo6398b(SystemClock.uptimeMillis());
    }

    /* JADX INFO: renamed from: a */
    public static void m7476a(C0940h c0940h) {
        f6310d = c0940h;
    }
}
