package com.blackberry.inputmethod.keyboard.internal;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.c */
/* JADX INFO: loaded from: classes.dex */
public class BatchInputArbiter {

    /* JADX INFO: renamed from: a */
    private long f6114a;

    /* JADX INFO: renamed from: b */
    private int f6115b = 0;

    /* JADX INFO: renamed from: c */
    private long f6116c = 0;

    /* JADX INFO: renamed from: d */
    private final GestureStrokeRecognitionPoints f6117d;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.c$a */
    public interface BatchInputArbiterListener {
        /* JADX INFO: renamed from: c */
        void mo6399c();

        /* JADX INFO: renamed from: c */
        void mo6400c(long j);

        /* JADX INFO: renamed from: d */
        void mo6401d();

        /* JADX INFO: renamed from: d */
        void mo6402d(long j);
    }

    public BatchInputArbiter(int i, GestureStrokeRecognitionParams gestureStrokeRecognitionParams) {
        this.f6117d = new GestureStrokeRecognitionPoints(i, gestureStrokeRecognitionParams);
    }

    /* JADX INFO: renamed from: a */
    public void setKeyboardGeometry(int i, int i2) {
        this.f6117d.setKeyboardGeometry(i, i2);
    }

    /* JADX INFO: renamed from: a */
    public int getElapsedTimeSinceFirstDown(long j) {
        return (int) (j - this.f6114a);
    }

    /* JADX INFO: renamed from: a */
    public void addDownEventPoint(int i, int i2, long j, long j2, int i3) {
        if (i3 == 1) {
            this.f6114a = j;
        }
        this.f6117d.addDownEventPoint(i, i2, getElapsedTimeSinceFirstDown(j), (int) (j - j2));
    }

    /* JADX INFO: renamed from: a */
    public boolean m7327a(boolean z, int i, int i2, long j, boolean z2, BatchInputArbiterListener batchInputArbiterListener, GestureStrokeRecognitionPoints.a aVar) {
        int iM7383a = this.f6117d.m7383a();
        boolean zM7387a = this.f6117d.m7387a(i, i2, getElapsedTimeSinceFirstDown(j), z2, aVar);
        if (z && this.f6117d.m7383a() > iM7383a) {
            batchInputArbiterListener.mo6401d();
        }
        return zM7387a;
    }

    /* JADX INFO: renamed from: a */
    public boolean mayStartBatchInput(BatchInputArbiterListener batchInputArbiterListener) {
        if (!this.f6117d.m7388b()) {
            return false;
        }
        this.f6115b = 0;
        this.f6116c = 0L;
        batchInputArbiterListener.mo6399c();
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m7325a(long j, BatchInputArbiterListener batchInputArbiterListener) {
        this.f6117d.duplicateLastPointWith(getElapsedTimeSinceFirstDown(j));
        m7328b(j, batchInputArbiterListener);
    }

    /* JADX INFO: renamed from: b */
    public void m7328b(long j, BatchInputArbiterListener batchInputArbiterListener) {
        int lastIncrementalBatchSize = this.f6117d.getLastIncrementalBatchSize();
        batchInputArbiterListener.mo6400c(j);
        batchInputArbiterListener.mo6401d();
        this.f6115b = lastIncrementalBatchSize;
        this.f6116c = j;
    }

    /* JADX INFO: renamed from: c */
    public void m7329c(long j, BatchInputArbiterListener batchInputArbiterListener) {
        batchInputArbiterListener.mo6402d(j);
        this.f6115b = this.f6117d.getLastIncrementalBatchSize();
        this.f6116c = j;
    }
}
