package com.blackberry.inputmethod.keyboard.internal;

import android.util.Log;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.core.utils.ResizableIntArray;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.n */
/* JADX INFO: loaded from: classes.dex */
public final class GestureStrokeRecognitionPoints {

    /* JADX INFO: renamed from: a */
    private final int mPointerId;

    /* JADX INFO: renamed from: b */
    private final ResizableIntArray mEventTimes = new ResizableIntArray(128);

    /* JADX INFO: renamed from: c */
    private final ResizableIntArray mXCoordinates = new ResizableIntArray(128);

    /* JADX INFO: renamed from: d */
    private final ResizableIntArray mYCoordinates = new ResizableIntArray(128);

    /* JADX INFO: renamed from: e */
    private final GestureStrokeRecognitionParams mRecognitionParams;

    /* JADX INFO: renamed from: f */
    private int mKeyWidth;

    /* JADX INFO: renamed from: g */
    private int mMinYCoordinate;

    /* JADX INFO: renamed from: h */
    private int mMaxYCoordinate;

    /* JADX INFO: renamed from: i */
    private int mDetectFastMoveSpeedThreshold;

    /* JADX INFO: renamed from: j */
    private int mDetectFastMoveTime;

    /* JADX INFO: renamed from: k */
    private int mDetectFastMoveX;

    /* JADX INFO: renamed from: l */
    private int mDetectFastMoveY;

    /* JADX INFO: renamed from: m */
    private boolean mAfterFastTyping;

    /* JADX INFO: renamed from: n */
    private int mGestureDynamicDistanceThresholdFrom;

    /* JADX INFO: renamed from: o */
    private int mGestureDynamicDistanceThresholdTo;

    /* JADX INFO: renamed from: p */
    private int mGestureSamplingMinimumDistance;

    /* JADX INFO: renamed from: q */
    private long mLastMajorEventTime;

    /* JADX INFO: renamed from: r */
    private int mLastMajorEventX;

    /* JADX INFO: renamed from: s */
    private int mLastMajorEventY;

    /* JADX INFO: renamed from: t */
    private int mGestureRecognitionSpeedThreshold;

    /* JADX INFO: renamed from: u */
    private int mIncrementalRecognitionSize;

    /* JADX INFO: renamed from: v */
    private int mLastIncrementalBatchSize;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.n$a */
    public interface a {
        /* JADX INFO: renamed from: b */
        void mo7390b(int i);
    }

    public GestureStrokeRecognitionPoints(int i, GestureStrokeRecognitionParams gestureStrokeRecognitionParams) {
        this.mPointerId = i;
        this.mRecognitionParams = gestureStrokeRecognitionParams;
    }

    /* JADX INFO: renamed from: a */
    public void setKeyboardGeometry(int i, int i2) {
        this.mKeyWidth = i;
        this.mMinYCoordinate = -((int) (i2 * 0.25f));
        this.mMaxYCoordinate = i2;
        float f = i;
        this.mDetectFastMoveSpeedThreshold = (int) (this.mRecognitionParams.mDetectFastMoveSpeedThreshold * f);
        this.mGestureDynamicDistanceThresholdFrom = (int) (this.mRecognitionParams.mDynamicDistanceThresholdFrom * f);
        this.mGestureDynamicDistanceThresholdTo = (int) (this.mRecognitionParams.mDynamicDistanceThresholdTo * f);
        this.mGestureSamplingMinimumDistance = (int) (this.mRecognitionParams.mSamplingMinimumDistance * f);
        this.mGestureRecognitionSpeedThreshold = (int) (f * this.mRecognitionParams.mRecognitionSpeedThreshold);
    }

    /* JADX INFO: renamed from: a */
    public int m7383a() {
        return this.mEventTimes.m5570a();
    }

    /* JADX INFO: renamed from: a */
    public void addDownEventPoint(int i, int i2, int i3, int i4) {
        reset();
        if (i4 < this.mRecognitionParams.mStaticTimeThresholdAfterFastTyping) {
            this.mAfterFastTyping = true;
        }
        m7387a(i, i2, i3, true, null);
    }

    /* JADX INFO: renamed from: b */
    private int m7375b(int i) {
        if (!this.mAfterFastTyping || i >= this.mRecognitionParams.mDynamicThresholdDecayDuration) {
            return this.mGestureDynamicDistanceThresholdTo;
        }
        return this.mGestureDynamicDistanceThresholdFrom - (((this.mGestureDynamicDistanceThresholdFrom - this.mGestureDynamicDistanceThresholdTo) * i) / this.mRecognitionParams.mDynamicThresholdDecayDuration);
    }

    /* JADX INFO: renamed from: c */
    private int m7378c(int i) {
        if (!this.mAfterFastTyping || i >= this.mRecognitionParams.mDynamicThresholdDecayDuration) {
            return this.mRecognitionParams.mDynamicTimeThresholdTo;
        }
        return this.mRecognitionParams.mDynamicTimeThresholdFrom - (((this.mRecognitionParams.mDynamicTimeThresholdFrom - this.mRecognitionParams.mDynamicTimeThresholdTo) * i) / this.mRecognitionParams.mDynamicThresholdDecayDuration);
    }

    /* JADX INFO: renamed from: b */
    public boolean m7388b() {
        int iM7383a;
        if (!m7382e() || (iM7383a = m7383a()) <= 0) {
            return false;
        }
        int i = iM7383a - 1;
        int iM5571a = this.mEventTimes.m5571a(i) - this.mDetectFastMoveTime;
        if (iM5571a < 0) {
            return false;
        }
        return iM5571a >= m7378c(iM5571a) && getDistance(this.mXCoordinates.m5571a(i), this.mYCoordinates.m5571a(i), this.mDetectFastMoveX, this.mDetectFastMoveY) >= m7375b(iM5571a);
    }

    /* JADX INFO: renamed from: a */
    public void duplicateLastPointWith(int i) {
        int iM7383a = m7383a() - 1;
        if (iM7383a >= 0) {
            int iM5571a = this.mXCoordinates.m5571a(iM7383a);
            int iM5571a2 = this.mYCoordinates.m5571a(iM7383a);
            m7374a(iM5571a, iM5571a2, i);
            m7381d(iM5571a, iM5571a2, i);
        }
    }

    /* JADX INFO: renamed from: d */
    private void reset() {
        this.mIncrementalRecognitionSize = 0;
        this.mLastIncrementalBatchSize = 0;
        this.mEventTimes.m5578c(0);
        this.mXCoordinates.m5578c(0);
        this.mYCoordinates.m5578c(0);
        this.mLastMajorEventTime = 0L;
        this.mDetectFastMoveTime = 0;
        this.mAfterFastTyping = false;
    }

    /* JADX INFO: renamed from: a */
    private void m7374a(int i, int i2, int i3) {
        int iM7383a = m7383a();
        int i4 = iM7383a - 1;
        if ((i4 >= 0 && this.mEventTimes.m5571a(i4) > i3) || iM7383a == 800) {
            if (C0861ab.m5529a("StrokeRecPoints", 3)) {
                Log.d("StrokeRecPoints", String.format("[%d] drop stale event: %d,%d|%d last: %d,%d|%d", Integer.valueOf(this.mPointerId), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(this.mXCoordinates.m5571a(i4)), Integer.valueOf(this.mYCoordinates.m5571a(i4)), Integer.valueOf(this.mEventTimes.m5571a(i4))));
            }
        } else {
            this.mEventTimes.m5575b(i3);
            this.mXCoordinates.m5575b(i);
            this.mYCoordinates.m5575b(i2);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m7377b(int i, int i2, int i3) {
        this.mLastMajorEventTime = i3;
        this.mLastMajorEventX = i;
        this.mLastMajorEventY = i2;
    }

    /* JADX INFO: renamed from: e */
    private final boolean m7382e() {
        return this.mDetectFastMoveTime > 0;
    }

    /* JADX INFO: renamed from: c */
    private int detectFastMove(int i, int i2, int i3) {
        int iM7383a = m7383a() - 1;
        int distance = getDistance(this.mXCoordinates.m5571a(iM7383a), this.mYCoordinates.m5571a(iM7383a), i, i2);
        int iM5571a = i3 - this.mEventTimes.m5571a(iM7383a);
        if (iM5571a > 0) {
            int i4 = distance * 1000;
            if (!m7382e() && i4 > this.mDetectFastMoveSpeedThreshold * iM5571a) {
                this.mDetectFastMoveTime = i3;
                this.mDetectFastMoveX = i;
                this.mDetectFastMoveY = i2;
            }
        }
        return distance;
    }

    /* JADX INFO: renamed from: a */
    public boolean m7387a(int i, int i2, int i3, boolean z, a aVar) {
        if (m7383a() <= 0) {
            m7374a(i, i2, i3);
            m7377b(i, i2, i3);
        } else {
            int iDetectFastMove = detectFastMove(i, i2, i3);
            if (aVar != null) {
                aVar.mo7390b(iDetectFastMove);
            }
            if (iDetectFastMove > this.mGestureSamplingMinimumDistance) {
                m7374a(i, i2, i3);
            }
        }
        if (z) {
            m7381d(i, i2, i3);
            m7377b(i, i2, i3);
        }
        return i2 >= this.mMinYCoordinate && i2 < this.mMaxYCoordinate;
    }

    /* JADX INFO: renamed from: d */
    private void m7381d(int i, int i2, int i3) {
        int i4 = (int) (((long) i3) - this.mLastMajorEventTime);
        if (i4 > 0 && getDistance(this.mLastMajorEventX, this.mLastMajorEventY, i, i2) * 1000 < this.mGestureRecognitionSpeedThreshold * i4) {
            this.mIncrementalRecognitionSize = m7383a();
        }
    }

    /* JADX INFO: renamed from: c */
    public int getLastIncrementalBatchSize() {
        return this.mLastIncrementalBatchSize;
    }

    /* JADX INFO: renamed from: b */
    private static int getDistance(int i, int i2, int i3, int i4) {
        return (int) Math.hypot(i - i3, i2 - i4);
    }
}
