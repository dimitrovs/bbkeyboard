package com.blackberry.inputmethod.keyboard.inputboard;

import android.os.Handler;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.inputboard.g */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnTouchListenerC1009g implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    private final FccView f5777a;

    /* JADX INFO: renamed from: b */
    private final FccView.InterfaceC0993b f5778b;

    /* JADX INFO: renamed from: c */
    private final Handler f5779c;

    /* JADX INFO: renamed from: d */
    private final ImageView f5780d;

    /* JADX INFO: renamed from: e */
    private final ImageView f5781e;

    /* JADX INFO: renamed from: f */
    private final ImageView f5782f;

    /* JADX INFO: renamed from: g */
    private final ImageView f5783g;

    /* JADX INFO: renamed from: h */
    private final ImageView f5784h;

    /* JADX INFO: renamed from: i */
    private final float f5785i;

    /* JADX INFO: renamed from: j */
    private final float f5786j;

    /* JADX INFO: renamed from: k */
    private float f5787k;

    /* JADX INFO: renamed from: l */
    private float f5788l;

    /* JADX INFO: renamed from: m */
    private final float f5789m;

    /* JADX INFO: renamed from: n */
    private final float f5790n;

    /* JADX INFO: renamed from: o */
    private boolean f5791o;

    /* JADX INFO: renamed from: p */
    private FccView.EnumC0992a f5792p;

    /* JADX INFO: renamed from: q */
    private long f5793q;

    /* JADX INFO: renamed from: r */
    private final float f5794r;

    /* JADX INFO: renamed from: s */
    private final float f5795s;

    public ViewOnTouchListenerC1009g(FccView fccView) {
        this.f5777a = fccView;
        this.f5779c = this.f5777a.getHandler();
        this.f5778b = this.f5777a.getListener();
        this.f5784h = this.f5777a.getFccNub();
        this.f5783g = this.f5777a.getDownFccArrow();
        this.f5781e = this.f5777a.getRightFccArrow();
        this.f5780d = this.f5777a.getLeftFccArrow();
        this.f5782f = this.f5777a.getUpFccArrow();
        this.f5785i = this.f5777a.getFccNubOriginalX();
        this.f5786j = this.f5777a.getFccNubOriginalY();
        this.f5794r = TypedValue.applyDimension(1, 12.0f, this.f5777a.getContext().getResources().getDisplayMetrics());
        float width = (this.f5784h.getWidth() / 2) * 0.39999998f;
        this.f5789m = (this.f5781e.getLeft() - this.f5784h.getRight()) + width;
        this.f5790n = (this.f5783g.getTop() - this.f5784h.getBottom()) + width;
        this.f5795s = this.f5790n * 0.333333f;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        switch (motionEvent.getAction()) {
            case 0:
                this.f5791o = true;
                this.f5777a.setNubDepressed(this.f5791o);
                this.f5787k = motionEvent.getRawX();
                this.f5788l = motionEvent.getRawY();
                this.f5777a.m6909k();
                return true;
            case 1:
            case 3:
            case 5:
            case 6:
                if (this.f5791o) {
                    this.f5791o = false;
                    this.f5777a.setNubDepressed(this.f5791o);
                    this.f5777a.m6910l();
                    m7014a(this.f5784h);
                    m7012a();
                    view.performClick();
                }
                return true;
            case 2:
                if (this.f5791o && this.f5777a.m6906h()) {
                    m7013a(motionEvent);
                    m7018b();
                } else if (this.f5791o) {
                    this.f5791o = false;
                    this.f5777a.setNubDepressed(this.f5791o);
                    this.f5777a.m6910l();
                    m7014a(this.f5784h);
                    m7012a();
                    view.performClick();
                }
                return true;
            case 4:
            default:
                return true;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m7012a() {
        this.f5784h.animate().x(this.f5785i).y(this.f5786j).setDuration(150L);
    }

    /* JADX INFO: renamed from: a */
    private void m7014a(View view) {
        m7015a(view, 1.0f, 300);
    }

    /* JADX INFO: renamed from: a */
    private void m7015a(View view, float f, int i) {
        view.animate().scaleX(f).scaleY(f).setDuration(i);
    }

    /* JADX INFO: renamed from: a */
    private void m7013a(MotionEvent motionEvent) {
        float fM7009a;
        float fM7009a2;
        float rawX = motionEvent.getRawX() - this.f5787k;
        float rawY = motionEvent.getRawY() - this.f5788l;
        boolean z = Math.abs(rawX) > this.f5794r && Math.abs(rawX) > Math.abs(rawY);
        boolean z2 = Math.abs(rawY) > this.f5794r && Math.abs(rawY) > Math.abs(rawX);
        ImageView imageView = this.f5784h;
        if (z2) {
            fM7009a = this.f5785i;
        } else {
            fM7009a = m7009a(rawX, true) + this.f5785i;
        }
        imageView.setX(fM7009a);
        ImageView imageView2 = this.f5784h;
        if (z) {
            fM7009a2 = this.f5786j;
        } else {
            fM7009a2 = m7009a(rawY, false) + this.f5786j;
        }
        imageView2.setY(fM7009a2);
    }

    /* JADX INFO: renamed from: a */
    private float m7009a(float f, boolean z) {
        float f2 = z ? this.f5789m : this.f5790n;
        if (f > f2) {
            return f2;
        }
        float f3 = -f2;
        return f < f3 ? f3 : f;
    }

    /* JADX INFO: renamed from: b */
    private void m7018b() {
        float x = this.f5784h.getX() - this.f5785i;
        float y = this.f5786j - this.f5784h.getY();
        float f = this.f5794r;
        boolean z = x > f || x < (-f);
        float f2 = this.f5794r;
        if (x > f2) {
            this.f5793q = m7010a(150L, z, x);
            m7016a(FccView.EnumC0992a.RIGHT);
            m7019b(x, z);
            return;
        }
        if (x < (-f2)) {
            this.f5793q = m7010a(150L, z, x);
            m7016a(FccView.EnumC0992a.LEFT);
            m7019b(x, z);
        } else if (y > f2) {
            this.f5793q = m7010a(300L, z, y);
            m7016a(FccView.EnumC0992a.UP);
            m7019b(y, z);
        } else if (y < (-f2)) {
            this.f5793q = m7010a(300L, z, y);
            m7016a(FccView.EnumC0992a.DOWN);
            m7019b(y, z);
        } else {
            this.f5777a.m6910l();
            this.f5792p = null;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m7019b(float f, boolean z) {
        m7015a(this.f5784h, 1.0f - (m7020c(f, z) * 0.39999998f), 0);
    }

    /* JADX INFO: renamed from: c */
    private float m7020c(float f, boolean z) {
        float f2 = z ? this.f5789m : this.f5790n;
        float fAbs = Math.abs(f);
        float f3 = this.f5794r;
        return (fAbs - f3) / (f2 - f3);
    }

    /* JADX INFO: renamed from: a */
    private long m7010a(long j, boolean z, float f) {
        float f2 = j;
        return Math.max((long) (f2 - ((Math.abs(f) / (z ? this.f5789m : this.f5790n + this.f5795s)) * f2)), 5L);
    }

    /* JADX INFO: renamed from: a */
    private void m7016a(final FccView.EnumC0992a enumC0992a) {
        if (this.f5777a.getRepeatRunnable() == null || this.f5792p != enumC0992a) {
            this.f5777a.m6910l();
            this.f5792p = enumC0992a;
            this.f5777a.setRepeatRunnable(new Runnable() { // from class: com.blackberry.inputmethod.keyboard.inputboard.g.1
                @Override // java.lang.Runnable
                public void run() {
                    if (ViewOnTouchListenerC1009g.this.f5778b != null) {
                        ViewOnTouchListenerC1009g.this.f5778b.mo6919a(enumC0992a);
                    }
                    ViewOnTouchListenerC1009g.this.f5779c.postDelayed(this, ViewOnTouchListenerC1009g.this.f5793q);
                }
            });
            this.f5779c.postDelayed(this.f5777a.getRepeatRunnable(), 0L);
        }
    }
}
