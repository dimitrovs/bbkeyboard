package com.blackberry.inputmethod.p060f;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.blackberry.inputmethod.core.BlackBerryIME;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.core.utils.C0863ad;
import java.util.Arrays;

/* JADX INFO: renamed from: com.blackberry.inputmethod.f.a */
/* JADX INFO: loaded from: classes.dex */
public class IMEGestureDetector {

    /* JADX INFO: renamed from: f */
    private static final int f4674f = ViewConfiguration.getLongPressTimeout();

    /* JADX INFO: renamed from: g */
    private static final int f4675g = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: h */
    private static final int f4676h = ViewConfiguration.getDoubleTapTimeout();

    /* JADX INFO: renamed from: i */
    private static final double f4677i = Math.pow(Math.cos(0.436d), 2.0d);

    /* JADX INFO: renamed from: A */
    private boolean f4678A;

    /* JADX INFO: renamed from: C */
    private VelocityTracker f4680C;

    /* JADX INFO: renamed from: D */
    private int f4681D;

    /* JADX INFO: renamed from: E */
    private final BlackBerryIME f4682E;

    /* JADX INFO: renamed from: a */
    private int f4683a;

    /* JADX INFO: renamed from: b */
    private int f4684b;

    /* JADX INFO: renamed from: c */
    private int f4685c;

    /* JADX INFO: renamed from: d */
    private int f4686d;

    /* JADX INFO: renamed from: e */
    private int f4687e;

    /* JADX INFO: renamed from: j */
    private final Handler f4688j;

    /* JADX INFO: renamed from: k */
    private final c f4689k;

    /* JADX INFO: renamed from: l */
    private b f4690l;

    /* JADX INFO: renamed from: p */
    private MotionEvent f4694p;

    /* JADX INFO: renamed from: q */
    private boolean f4695q;

    /* JADX INFO: renamed from: r */
    private int f4696r;

    /* JADX INFO: renamed from: t */
    private boolean f4698t;

    /* JADX INFO: renamed from: y */
    private float f4703y;

    /* JADX INFO: renamed from: z */
    private float f4704z;

    /* JADX INFO: renamed from: m */
    private final SparseBooleanArray f4691m = new SparseBooleanArray(2);

    /* JADX INFO: renamed from: n */
    private final SparseBooleanArray f4692n = new SparseBooleanArray(2);

    /* JADX INFO: renamed from: o */
    private final SparseBooleanArray f4693o = new SparseBooleanArray(2);

    /* JADX INFO: renamed from: s */
    private final SparseBooleanArray f4697s = new SparseBooleanArray(2);

    /* JADX INFO: renamed from: u */
    private final SparseBooleanArray f4699u = new SparseBooleanArray(2);

    /* JADX INFO: renamed from: v */
    private final SparseArray<MotionEvent> f4700v = new SparseArray<>(2);

    /* JADX INFO: renamed from: w */
    private final SparseArray<MotionEvent> f4701w = new SparseArray<>(2);

    /* JADX INFO: renamed from: x */
    private int f4702x = -1;

    /* JADX INFO: renamed from: B */
    private Rect f4679B = new Rect(0, 0, 1080, 450);

    /* JADX INFO: renamed from: com.blackberry.inputmethod.f.a$b */
    public interface b {
        /* JADX INFO: renamed from: e */
        boolean mo4682e(MotionEvent motionEvent);

        /* JADX INFO: renamed from: f */
        boolean mo4683f(MotionEvent motionEvent);

        /* JADX INFO: renamed from: g */
        boolean mo4684g(MotionEvent motionEvent);
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.f.a$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo4673a(MotionEvent motionEvent);

        /* JADX INFO: renamed from: a */
        boolean mo4676a(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2);

        /* JADX INFO: renamed from: b */
        boolean mo4678b(MotionEvent motionEvent);

        /* JADX INFO: renamed from: b */
        boolean mo4679b(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2);

        /* JADX INFO: renamed from: c */
        boolean mo4680c(MotionEvent motionEvent);

        /* JADX INFO: renamed from: d */
        void mo4681d(MotionEvent motionEvent);
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.f.a$d */
    public static class d implements b, c {
        /* JADX INFO: renamed from: a */
        public void mo4673a(MotionEvent motionEvent) {
        }

        /* JADX INFO: renamed from: a */
        public boolean mo4676a(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            return false;
        }

        /* JADX INFO: renamed from: b */
        public boolean mo4678b(MotionEvent motionEvent) {
            return false;
        }

        /* JADX INFO: renamed from: b */
        public boolean mo4679b(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            return false;
        }

        /* JADX INFO: renamed from: c */
        public boolean mo4680c(MotionEvent motionEvent) {
            return false;
        }

        /* JADX INFO: renamed from: d */
        public void mo4681d(MotionEvent motionEvent) {
        }

        @Override // com.blackberry.inputmethod.p060f.IMEGestureDetector.b
        /* JADX INFO: renamed from: e */
        public boolean mo4682e(MotionEvent motionEvent) {
            return false;
        }

        @Override // com.blackberry.inputmethod.p060f.IMEGestureDetector.b
        /* JADX INFO: renamed from: f */
        public boolean mo4683f(MotionEvent motionEvent) {
            return false;
        }

        @Override // com.blackberry.inputmethod.p060f.IMEGestureDetector.b
        /* JADX INFO: renamed from: g */
        public boolean mo4684g(MotionEvent motionEvent) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.f.a$a */
    private class a extends Handler {
        a() {
        }

        a(Handler handler) {
            super(handler.getLooper());
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    IMEGestureDetector.this.f4689k.mo4681d((MotionEvent) IMEGestureDetector.this.f4700v.get(message.arg1));
                    return;
                case 2:
                    IMEGestureDetector.this.m6018c();
                    return;
                case 3:
                    int i = message.arg1;
                    if (IMEGestureDetector.this.f4690l != null) {
                        if (!IMEGestureDetector.this.f4691m.get(i)) {
                            IMEGestureDetector.this.f4690l.mo4684g((MotionEvent) IMEGestureDetector.this.f4700v.get(i));
                            return;
                        } else {
                            IMEGestureDetector.this.f4692n.put(i, true);
                            return;
                        }
                    }
                    return;
                default:
                    throw new RuntimeException("Unknown message " + message);
            }
        }
    }

    public IMEGestureDetector(Context context, c cVar, Handler handler, BlackBerryIME blackBerryIME) {
        if (handler != null) {
            this.f4688j = new a(handler);
        } else {
            this.f4688j = new a();
        }
        this.f4689k = cVar;
        if (cVar instanceof b) {
            m6025a((b) cVar);
        }
        m6012a(context);
        this.f4682E = blackBerryIME;
    }

    /* JADX INFO: renamed from: a */
    private void m6012a(Context context) {
        if (this.f4689k == null) {
            throw new NullPointerException("OnGestureListener must not be null");
        }
        if (context == null) {
            throw new NullPointerException("context must not be null");
        }
        this.f4678A = true;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
        int scaledDoubleTapSlop = viewConfiguration.getScaledDoubleTapSlop();
        this.f4686d = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f4687e = viewConfiguration.getScaledMaximumFlingVelocity();
        int i = scaledTouchSlop * scaledTouchSlop;
        this.f4683a = i;
        this.f4684b = i;
        this.f4685c = scaledDoubleTapSlop * scaledDoubleTapSlop;
    }

    /* JADX INFO: renamed from: a */
    public void m6025a(b bVar) {
        this.f4690l = bVar;
    }

    /* JADX INFO: renamed from: a */
    public void m6026a(boolean z) {
        this.f4678A = z;
    }

    /* JADX INFO: renamed from: a */
    public boolean m6027a(MotionEvent motionEvent) {
        if (this.f4681D != motionEvent.getDeviceId()) {
            if (this.f4680C != null) {
                m6024a();
            }
            this.f4681D = motionEvent.getDeviceId();
        }
        if (this.f4680C == null) {
            this.f4680C = VelocityTracker.obtain();
        }
        this.f4680C.addMovement(motionEvent);
        final int action = motionEvent.getActionMasked();
        final int actionIndex = motionEvent.getActionIndex();
        // Index of the pointer going up (excluded from the focal point), or -1.
        final int skipIndex;
        final int pointerId;
        if (action == 1 || action == 5) {
            skipIndex = -1;
            pointerId = motionEvent.getPointerId(actionIndex);
        } else if (action == 6) {
            skipIndex = actionIndex;
            pointerId = motionEvent.getPointerId(actionIndex);
        } else {
            skipIndex = -1;
            pointerId = 0;
        }
        final int pointerCount = motionEvent.getPointerCount();
        float sumX = 0.0f;
        float sumY = 0.0f;
        for (int i = 0; i < pointerCount; i++) {
            if (skipIndex != i) {
                sumX += motionEvent.getX(i);
                sumY += motionEvent.getY(i);
            }
        }
        final float divisor = skipIndex != -1 ? pointerCount - 1 : pointerCount;
        final float focusX = sumX / divisor;
        final float focusY = sumY / divisor;
        switch (action) {
            case 0:
                this.f4698t = false;
                // fall through
            case 5: {
                boolean handled = false;
                if (this.f4696r != pointerId) {
                    if (this.f4702x != -1) {
                        handled = m6017b(motionEvent);
                    }
                    m6015b();
                    this.f4696r = pointerId;
                }
                MotionEvent previousDown = this.f4700v.get(pointerId);
                if (this.f4690l != null) {
                    boolean hadTapMessage = this.f4688j.hasMessages(3);
                    if (hadTapMessage) {
                        this.f4688j.removeMessages(3);
                    }
                    MotionEvent previousUp = this.f4701w.get(pointerId);
                    if (previousDown != null && previousUp != null && hadTapMessage && m6013a(previousDown, previousUp, motionEvent, pointerId)) {
                        this.f4702x = pointerId;
                        handled |= this.f4690l.mo4682e(previousDown);
                        handled |= this.f4690l.mo4683f(motionEvent);
                    } else {
                        this.f4688j.sendMessageDelayed(Message.obtain(this.f4688j, 3, pointerId, 0), (long) f4676h);
                    }
                }
                this.f4703y = focusX;
                this.f4704z = focusY;
                if (previousDown != null) {
                    previousDown.recycle();
                }
                MotionEvent currentDown = MotionEvent.obtain(motionEvent);
                this.f4700v.put(pointerId, currentDown);
                this.f4697s.put(pointerId, true);
                this.f4699u.put(pointerId, true);
                this.f4691m.put(pointerId, true);
                this.f4695q = false;
                this.f4692n.put(pointerId, false);
                this.f4693o.put(pointerId, true);
                if (this.f4678A) {
                    this.f4688j.removeMessages(2);
                    if (action == 0) {
                        this.f4688j.sendEmptyMessageAtTime(2, currentDown.getEventTime() + ((long) f4675g) + ((long) f4674f));
                    }
                }
                this.f4688j.sendMessageAtTime(Message.obtain(this.f4688j, 1, pointerId, 0), currentDown.getEventTime() + ((long) f4675g));
                return handled | this.f4689k.mo4678b(motionEvent);
            }
            case 6:
                this.f4703y = focusX;
                this.f4704z = focusY;
                // fall through
            case 1: {
                if (!this.f4691m.get(pointerId)) {
                    Log.w("IMEGestureDetector", "No matching down event for event:" + motionEvent);
                    return false;
                }
                MotionEvent currentUp = MotionEvent.obtain(motionEvent);
                m6016b(pointerId, currentUp, actionIndex);
                boolean handled;
                int doubleTapPointerId = this.f4702x;
                if (doubleTapPointerId != -1) {
                    if (doubleTapPointerId == pointerId && this.f4699u.get(doubleTapPointerId)) {
                        handled = this.f4690l.mo4683f(motionEvent);
                        this.f4702x = -1;
                    } else {
                        handled = m6017b(motionEvent);
                    }
                } else if (this.f4695q) {
                    this.f4688j.removeMessages(3);
                    this.f4695q = false;
                    handled = false;
                } else if (this.f4697s.get(pointerId) && motionEvent.getEventTime() - this.f4700v.get(pointerId).getEventTime() < ((long) f4675g)) {
                    handled = this.f4689k.mo4680c(motionEvent);
                    if (this.f4692n.get(pointerId)) {
                        b doubleTapListener = this.f4690l;
                        if (doubleTapListener != null) {
                            handled |= doubleTapListener.mo4684g(this.f4700v.get(pointerId));
                        }
                    }
                } else {
                    BlackBerryIME blackBerryIME = this.f4682E;
                    if (blackBerryIME != null && blackBerryIME.m4070a(motionEvent)) {
                        handled = this.f4693o.get(pointerId) && m6020c(motionEvent);
                    } else {
                        handled = m6020c(motionEvent);
                    }
                }
                MotionEvent previousUp = this.f4701w.get(pointerId);
                if (previousUp != null) {
                    previousUp.recycle();
                }
                this.f4701w.put(pointerId, currentUp);
                this.f4691m.put(pointerId, false);
                this.f4692n.put(pointerId, false);
                if (action == 1) {
                    VelocityTracker velocityTracker = this.f4680C;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                        this.f4680C = null;
                    }
                }
                this.f4688j.removeMessages(1);
                this.f4688j.removeMessages(2);
                this.f4694p = null;
                return handled;
            }
            case 2: {
                if (this.f4695q || this.f4700v.get(pointerId) == null) {
                    return false;
                }
                float scrollX = this.f4703y - focusX;
                float scrollY = this.f4704z - focusY;
                for (int i = 0; i < pointerCount; i++) {
                    int id = motionEvent.getPointerId(i);
                    m6016b(id, motionEvent, i);
                    BlackBerryIME blackBerryIME = this.f4682E;
                    if (blackBerryIME != null && blackBerryIME.m4070a(motionEvent)) {
                        MotionEvent previousMove = this.f4694p;
                        if (previousMove != null && i < previousMove.getPointerCount() && this.f4694p.findPointerIndex(id) > -1) {
                            m6011a(id, motionEvent, i);
                        }
                    }
                }
                boolean handled = false;
                int doubleTapPointerId = this.f4702x;
                if (doubleTapPointerId != -1) {
                    if (this.f4699u.get(doubleTapPointerId)) {
                        handled = this.f4690l.mo4683f(motionEvent);
                    } else {
                        handled = m6017b(motionEvent);
                        this.f4703y = focusX;
                        this.f4704z = focusY;
                    }
                } else if (this.f4698t && (Math.abs(scrollX) >= 1.0f || Math.abs(scrollY) >= 1.0f)) {
                    handled = this.f4689k.mo4679b(this.f4700v.get(pointerId), motionEvent, scrollX, scrollY);
                    this.f4703y = focusX;
                    this.f4704z = focusY;
                }
                this.f4694p = MotionEvent.obtain(motionEvent);
                return handled;
            }
            case 3:
                m6024a();
                return false;
            default:
                Log.w("IMEGestureDetector", "Unexpected action in event:" + motionEvent);
                return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private static float m6009a(float f, float f2, float f3, float f4) {
        return (float) (Math.pow(f - f3, 2.0d) + Math.pow(f2 - f4, 2.0d));
    }

    /* JADX INFO: renamed from: a */
    private void m6011a(int i, MotionEvent motionEvent, int i2) {
        MotionEvent motionEvent2 = this.f4700v.get(i);
        if (motionEvent2 == null || !this.f4693o.get(i) || this.f4697s.get(i)) {
            return;
        }
        int actionIndex = motionEvent2.getActionIndex();
        float x = motionEvent2.getX(actionIndex);
        float y = motionEvent2.getY(actionIndex);
        float x2 = motionEvent.getX(i2);
        float y2 = motionEvent.getY(i2);
        MotionEvent motionEvent3 = this.f4694p;
        float x3 = motionEvent3.getX(motionEvent3.findPointerIndex(i));
        MotionEvent motionEvent4 = this.f4694p;
        float y3 = motionEvent4.getY(motionEvent4.findPointerIndex(i));
        float fM6009a = m6009a(x2, y2, x, y);
        float fM6009a2 = m6009a(x3, y3, x, y);
        float f = ((x2 - x) * (x3 - x2)) + ((y2 - y) * (y3 - y2));
        this.f4693o.put(i, fM6009a > fM6009a2 && ((double) ((f * f) / (fM6009a * m6009a(x2, y2, x3, y3)))) > f4677i);
    }

    /* JADX INFO: renamed from: b */
    private void m6016b(int i, MotionEvent motionEvent, int i2) {
        MotionEvent motionEvent2;
        if (!this.f4699u.get(i) || (motionEvent2 = this.f4700v.get(i)) == null) {
            return;
        }
        int actionIndex = motionEvent2.getActionIndex();
        int x = (int) (motionEvent.getX(i2) - motionEvent2.getX(actionIndex));
        int y = (int) (motionEvent.getY(i2) - motionEvent2.getY(actionIndex));
        int i3 = (x * x) + (y * y);
        if (this.f4697s.get(i) && i3 > this.f4683a) {
            this.f4697s.put(i, false);
            this.f4688j.removeMessages(3);
            this.f4688j.removeMessages(1);
            this.f4688j.removeMessages(2);
            if (!this.f4698t) {
                this.f4698t = true;
            }
        }
        if (!this.f4699u.get(i) || i3 <= this.f4684b) {
            return;
        }
        this.f4699u.put(i, false);
    }

    /* JADX INFO: renamed from: b */
    private boolean m6017b(MotionEvent motionEvent) {
        this.f4702x = -1;
        MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
        motionEventObtainNoHistory.setAction(3);
        return this.f4690l.mo4683f(motionEventObtainNoHistory);
    }

    /* JADX INFO: renamed from: c */
    private boolean m6020c(MotionEvent motionEvent) {
        this.f4680C.computeCurrentVelocity(1000, this.f4687e);
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        float xVelocity = this.f4680C.getXVelocity(pointerId);
        float yVelocity = this.f4680C.getYVelocity(pointerId);
        MotionEvent motionEvent2 = this.f4700v.get(pointerId);
        long eventTime = motionEvent.getEventTime() - motionEvent2.getEventTime();
        if (eventTime > 0) {
            float f = eventTime;
            float x = ((motionEvent.getX() - motionEvent2.getX()) * 1000.0f) / f;
            float y = ((motionEvent.getY() - motionEvent2.getY()) * 1000.0f) / f;
            if (Math.abs(x) > Math.abs(xVelocity)) {
                C0861ab.m5527a("IMEGestureDetector", "checkFling using simple X velocity " + x + " instead of " + xVelocity);
                xVelocity = x;
            }
            if (Math.abs(y) > Math.abs(yVelocity)) {
                C0861ab.m5527a("IMEGestureDetector", "checkFling using simple Y velocity " + y + " instead of " + yVelocity);
                yVelocity = y;
            }
        }
        if (Math.abs(yVelocity) <= this.f4686d && Math.abs(xVelocity) <= this.f4686d) {
            return false;
        }
        C0861ab.m5529a("IMEGestureDetector", 3);
        C0861ab.m5532c("IMEGestureDetector", "Fling vxy=" + xVelocity + "," + yVelocity);
        return this.f4689k.mo4676a(this.f4700v.get(pointerId), motionEvent, xVelocity, yVelocity);
    }

    /* JADX INFO: renamed from: a */
    public void m6024a() {
        m6015b();
        VelocityTracker velocityTracker = this.f4680C;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f4680C = null;
        }
        this.f4691m.clear();
        for (SparseArray sparseArray : Arrays.asList(this.f4700v, this.f4701w)) {
            for (int size = sparseArray.size() - 1; size >= 0; size--) {
                MotionEvent motionEvent = (MotionEvent) sparseArray.valueAt(size);
                if (motionEvent != null) {
                    motionEvent.recycle();
                }
            }
            sparseArray.clear();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m6015b() {
        this.f4688j.removeMessages(1);
        this.f4688j.removeMessages(2);
        this.f4688j.removeMessages(3);
        this.f4702x = -1;
        this.f4697s.clear();
        this.f4699u.clear();
        this.f4692n.clear();
        if (this.f4695q) {
            this.f4695q = false;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m6013a(MotionEvent motionEvent, MotionEvent motionEvent2, MotionEvent motionEvent3, int i) {
        if (!this.f4699u.get(i)) {
            return false;
        }
        long eventTime = motionEvent3.getEventTime() - motionEvent2.getEventTime();
        if (eventTime > f4676h || eventTime < 40) {
            return false;
        }
        int actionIndex = motionEvent.getActionIndex();
        int actionIndex2 = motionEvent3.getActionIndex();
        Point point = new Point((int) motionEvent.getX(actionIndex), (int) motionEvent.getY(actionIndex));
        Point point2 = new Point((int) motionEvent3.getX(actionIndex2), (int) motionEvent3.getY(actionIndex2));
        if (C0863ad.m5542a(motionEvent) && (!this.f4679B.contains(point.x, point.y) || !this.f4679B.contains(point2.x, point2.y))) {
            return false;
        }
        int i2 = point.x - point2.x;
        int i3 = point.y - point2.y;
        boolean z = (i2 * i2) + (i3 * i3) < this.f4685c;
        if (z) {
            C0861ab.m5532c("IMEGestureDetector", "DoubleTap " + i + " t=" + motionEvent.getEventTime() + "," + motionEvent2.getEventTime() + "," + motionEvent3.getEventTime() + " p1d=" + point.x + "," + point.y + " p2d=" + point2.x + "," + point2.y);
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m6018c() {
        this.f4688j.removeMessages(3);
        this.f4692n.put(0, false);
        this.f4695q = true;
        this.f4689k.mo4673a(this.f4700v.get(0));
    }
}
