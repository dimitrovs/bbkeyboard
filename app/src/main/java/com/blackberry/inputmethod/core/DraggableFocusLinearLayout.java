package com.blackberry.inputmethod.core;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.blackberry.inputmethod.core.utils.C0861ab;

/* JADX INFO: loaded from: classes.dex */
public class DraggableFocusLinearLayout extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private View f3297a;

    /* JADX INFO: renamed from: b */
    private MotionEvent f3298b;

    /* JADX INFO: renamed from: c */
    private int f3299c;

    /* JADX INFO: renamed from: d */
    private InterfaceC0655a f3300d;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.DraggableFocusLinearLayout$a */
    public interface InterfaceC0655a {
        /* JADX INFO: renamed from: a */
        int mo4207a();
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.DraggableFocusLinearLayout$b */
    public static class C0656b implements InterfaceC0655a {
        @Override // com.blackberry.inputmethod.core.DraggableFocusLinearLayout.InterfaceC0655a
        /* JADX INFO: renamed from: a */
        public int mo4207a() {
            return 0;
        }
    }

    public DraggableFocusLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3300d = new C0656b();
    }

    public void setFocusMoveDelayProvider(InterfaceC0655a interfaceC0655a) {
        if (interfaceC0655a == null) {
            throw new IllegalArgumentException("Invalid null provider");
        }
        this.f3300d = interfaceC0655a;
    }

    /* JADX INFO: renamed from: a */
    private boolean m4206a(View view, MotionEvent motionEvent) {
        float x = view.getX();
        float y = view.getY();
        float width = view.getWidth() + x;
        float height = view.getHeight() + y;
        float x2 = motionEvent.getX();
        float y2 = motionEvent.getY();
        return x2 >= x && x2 <= width && y2 >= y && y2 <= height;
    }

    /* JADX INFO: renamed from: a */
    private View m4205a(MotionEvent motionEvent) {
        for (int i = 0; i < getChildCount(); i++) {
            if (m4206a(getChildAt(i), motionEvent)) {
                return getChildAt(i);
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        MotionEvent motionEventObtain;
        boolean zDispatchTouchEvent;
        long eventTime = motionEvent.getEventTime() - motionEvent.getDownTime();
        if (C0861ab.m5529a("DragableLinearLayout", 3)) {
            Log.d("DragableLinearLayout", "dispatchTouchEvent: " + MotionEvent.actionToString(motionEvent.getAction()) + ", x " + motionEvent.getX() + ", y " + motionEvent.getY() + ", dt " + eventTime);
        }
        if (motionEvent.getAction() == 0) {
            this.f3298b = MotionEvent.obtain(motionEvent);
            this.f3299c = this.f3300d.mo4207a();
        }
        boolean z = this.f3297a == null;
        if (z) {
            motionEventObtain = motionEvent;
        } else if (eventTime == 0) {
            motionEventObtain = motionEvent;
            z = true;
        } else if (eventTime >= this.f3299c) {
            z = !m4206a(this.f3297a, motionEvent);
            motionEventObtain = motionEvent;
        } else if (this.f3298b != null) {
            Log.d("DragableLinearLayout", "dispatchTouchEvent: Retaining focus. Using cached event");
            motionEventObtain = MotionEvent.obtain(this.f3298b);
            motionEventObtain.setAction(motionEvent.getAction());
        } else {
            motionEventObtain = motionEvent;
        }
        if (z) {
            View view = this.f3297a;
            this.f3297a = m4205a(motionEvent);
            if (view != this.f3297a) {
                if (view != null) {
                    MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
                    motionEventObtain2.setAction(3);
                    view.dispatchTouchEvent(motionEventObtain2);
                }
                if (this.f3297a != null && motionEvent.getAction() == 2) {
                    motionEvent.setAction(0);
                }
            }
        }
        View view2 = this.f3297a;
        if (view2 != null) {
            try {
                zDispatchTouchEvent = view2.dispatchTouchEvent(motionEventObtain);
            } catch (IllegalArgumentException e) {
                Log.e("DragableLinearLayout", "Event pointerIndex out of range", e);
                zDispatchTouchEvent = false;
            }
        } else {
            zDispatchTouchEvent = false;
        }
        int action = motionEventObtain.getAction();
        if (action == 1 || action == 3) {
            this.f3297a = null;
            this.f3298b = null;
            this.f3299c = 0;
        }
        return zDispatchTouchEvent;
    }
}
