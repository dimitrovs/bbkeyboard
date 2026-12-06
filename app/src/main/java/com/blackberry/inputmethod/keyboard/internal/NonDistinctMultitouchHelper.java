package com.blackberry.inputmethod.keyboard.internal;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import com.blackberry.inputmethod.core.utils.C0887g;
import com.blackberry.inputmethod.keyboard.Key;
import com.blackberry.inputmethod.keyboard.KeyDetector;
import com.blackberry.inputmethod.keyboard.PointerTracker;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.ar */
/* JADX INFO: loaded from: classes.dex */
public final class NonDistinctMultitouchHelper {

    /* JADX INFO: renamed from: a */
    private static final String TAG = "ar";

    /* JADX INFO: renamed from: c */
    private Key mOldKey;

    /* JADX INFO: renamed from: e */
    private Context f6086e;

    /* JADX INFO: renamed from: b */
    private int mOldPointerCount = 1;

    /* JADX INFO: renamed from: d */
    private int[] mLastCoords = C0887g.m5687a();

    public NonDistinctMultitouchHelper(Context context) {
        this.f6086e = context;
    }

    /* JADX INFO: renamed from: a */
    public void processMotionEvent(MotionEvent motionEvent, KeyDetector keyDetector) {
        int pointerCount = motionEvent.getPointerCount();
        int i = this.mOldPointerCount;
        this.mOldPointerCount = pointerCount;
        if (pointerCount <= 1 || i <= 1) {
            PointerTracker pointerTracker = PointerTracker.getPointerTracker(0);
            int actionMasked = motionEvent.getActionMasked();
            int actionIndex = motionEvent.getActionIndex();
            long eventTime = motionEvent.getEventTime();
            long downTime = motionEvent.getDownTime();
            if (i == 1 && pointerCount == 1) {
                if (motionEvent.getPointerId(actionIndex) == pointerTracker.f6316f) {
                    pointerTracker.processMotionEvent(motionEvent, keyDetector);
                    return;
                } else {
                    injectMotionEvent(actionMasked, motionEvent.getX(actionIndex), motionEvent.getY(actionIndex), downTime, eventTime, pointerTracker, keyDetector);
                    return;
                }
            }
            if (i == 1 && pointerCount == 2) {
                pointerTracker.m7648a(this.mLastCoords);
                int iM5682a = C0887g.m5682a(this.mLastCoords);
                int iM5690b = C0887g.m5690b(this.mLastCoords);
                this.mOldKey = pointerTracker.m7645a(iM5682a, iM5690b);
                injectMotionEvent(1, iM5682a, iM5690b, downTime, eventTime, pointerTracker, keyDetector);
                return;
            }
            if (i == 2 && pointerCount == 1) {
                int x = (int) motionEvent.getX(actionIndex);
                int y = (int) motionEvent.getY(actionIndex);
                if (this.mOldKey != pointerTracker.m7645a(x, y)) {
                    float f = x;
                    float f2 = y;
                    injectMotionEvent(0, f, f2, downTime, eventTime, pointerTracker, keyDetector);
                    if (actionMasked == 1) {
                        injectMotionEvent(1, f, f2, downTime, eventTime, pointerTracker, keyDetector);
                        return;
                    }
                    return;
                }
                return;
            }
            Log.w(TAG, "Unknown touch panel behavior: pointer count is " + pointerCount + " (previously " + i + ")");
        }
    }

    /* JADX INFO: renamed from: a */
    private static void injectMotionEvent(int i, float f, float f2, long j, long j2, PointerTracker pointerTracker, KeyDetector keyDetector) {
        MotionEvent motionEventObtain = MotionEvent.obtain(j, j2, i, f, f2, 0);
        try {
            pointerTracker.processMotionEvent(motionEventObtain, keyDetector);
        } finally {
            motionEventObtain.recycle();
        }
    }
}
