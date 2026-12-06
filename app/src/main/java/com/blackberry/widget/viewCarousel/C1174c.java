package com.blackberry.widget.viewCarousel;

import android.view.GestureDetector;
import android.view.MotionEvent;

/* JADX INFO: renamed from: com.blackberry.widget.viewCarousel.c */
/* JADX INFO: loaded from: classes.dex */
public class C1174c extends GestureDetector.SimpleOnGestureListener {

    /* JADX INFO: renamed from: a */
    private int f7071a = 0;

    C1174c() {
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (motionEvent == null || motionEvent2 == null) {
            return true;
        }
        if (Math.abs(motionEvent2.getY() - motionEvent.getY()) > Math.abs(motionEvent2.getX() - motionEvent.getX())) {
            if (motionEvent.getY() > motionEvent2.getY()) {
                this.f7071a = 1;
            } else {
                this.f7071a = 2;
            }
        } else if (motionEvent.getX() > motionEvent2.getX()) {
            this.f7071a = 3;
        } else {
            this.f7071a = 4;
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public int m8226a() {
        return this.f7071a;
    }
}
