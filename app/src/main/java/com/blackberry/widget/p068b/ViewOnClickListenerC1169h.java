package com.blackberry.widget.p068b;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.widget.Button;
import android.widget.RelativeLayout;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.blackberry.widget.b.h */
/* JADX INFO: loaded from: classes.dex */
class ViewOnClickListenerC1169h extends RelativeLayout implements View.OnClickListener, View.OnHoverListener, View.OnKeyListener {
    // Restored for compilation: removed from the released build as unused.
    ViewOnClickListenerC1169h(android.content.Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: h */
    private static final C1168g.a f7030h = C1168g.a.CIRCLE;

    /* JADX INFO: renamed from: a */
    ViewTreeObserverOnGlobalLayoutListenerC1165d f7031a;

    /* JADX INFO: renamed from: b */
    int f7032b;

    /* JADX INFO: renamed from: c */
    Point f7033c;

    /* JADX INFO: renamed from: d */
    ArrayList<C1163b> f7034d;

    /* JADX INFO: renamed from: e */
    Bitmap f7035e;

    /* JADX INFO: renamed from: f */
    Paint f7036f;

    /* JADX INFO: renamed from: g */
    Paint f7037g;

    /* JADX INFO: renamed from: i */
    private Button f7038i;

    /* JADX INFO: renamed from: j */
    private a f7039j;

    /* JADX INFO: renamed from: k */
    private boolean f7040k;

    /* JADX INFO: renamed from: l */
    private int[] f7041l;

    /* JADX INFO: renamed from: com.blackberry.widget.b.h$a */
    interface a {
        /* JADX INFO: renamed from: a */
        void m8212a(InterfaceC1167f.a aVar);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            Iterator<C1163b> it = this.f7034d.iterator();
            while (it.hasNext()) {
                it.next().m8164b();
            }
            getLocationOnScreen(this.f7041l);
            ViewTreeObserverOnGlobalLayoutListenerC1165d viewTreeObserverOnGlobalLayoutListenerC1165d = this.f7031a;
            if (viewTreeObserverOnGlobalLayoutListenerC1165d != null) {
                viewTreeObserverOnGlobalLayoutListenerC1165d.m8194b(this.f7041l[1]);
            }
            m8210a();
            if (this.f7040k) {
                return;
            }
            m8207c();
            this.f7040k = true;
        }
    }

    /* JADX INFO: renamed from: a */
    protected void m8210a() {
        int i;
        if (this.f7033c == null || (i = this.f7032b) <= -1 || i >= this.f7034d.size()) {
            return;
        }
        C1163b c1163b = this.f7034d.get(this.f7032b);
        Point pointM8166d = c1163b.m8166d();
        Rect rectM8165c = c1163b.m8165c();
        this.f7033c.set((pointM8166d.x - this.f7041l[0]) + rectM8165c.centerX(), (pointM8166d.y - this.f7041l[1]) + rectM8165c.centerY());
        this.f7031a.m8188a(this.f7033c.x, this.f7033c.y);
        this.f7031a.m8187a((c1163b.m8165c().height() / 2) + ((int) ((getResources().getDisplayMetrics().scaledDensity * 7.0f) + 0.5f)));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i == i3 && i2 == i4) {
            return;
        }
        Bitmap bitmap = this.f7035e;
        if (bitmap != null) {
            bitmap.recycle();
            this.f7035e = null;
        }
        this.f7035e = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        this.f7035e.eraseColor(0);
    }

    /* JADX INFO: renamed from: c */
    private void m8207c() {
        int measuredWidth;
        int measuredHeight;
        if (this.f7034d.size() > 0) {
            C1163b c1163b = this.f7034d.get(this.f7032b);
            measuredWidth = (c1163b.m8166d().x + c1163b.m8165c().centerX()) - this.f7041l[0];
            measuredHeight = (c1163b.m8166d().y + c1163b.m8165c().centerY()) - this.f7041l[1];
        } else {
            measuredWidth = getMeasuredWidth() / 2;
            measuredHeight = getMeasuredHeight() / 2;
            this.f7031a.m8191a(false);
        }
        Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(this, measuredWidth, measuredHeight, 0.0f, m8206b(measuredWidth, measuredHeight));
        animatorCreateCircularReveal.setDuration(getResources().getInteger(R.integer.config_mediumAnimTime));
        animatorCreateCircularReveal.addListener(new AnimatorListenerAdapter() { // from class: com.blackberry.widget.b.h.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                ViewOnClickListenerC1169h.this.f7031a.m8197c(ViewOnClickListenerC1169h.this.getResources().getInteger(R.integer.config_shortAnimTime));
                ViewOnClickListenerC1169h.this.m8210a();
                ViewOnClickListenerC1169h.this.f7031a.bringToFront();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                super.onAnimationRepeat(animator);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
            public void onAnimationPause(Animator animator) {
                super.onAnimationPause(animator);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
            public void onAnimationResume(Animator animator) {
                super.onAnimationResume(animator);
            }
        });
        Iterator<C1163b> it = this.f7034d.iterator();
        while (it.hasNext()) {
            it.next().m8161a(300);
        }
        animatorCreateCircularReveal.start();
    }

    /* JADX INFO: renamed from: b */
    private int m8206b(int i, int i2) {
        int i3 = getResources().getDisplayMetrics().widthPixels;
        double d = i;
        double d2 = i2;
        double d3 = i3 - i;
        double d4 = getResources().getDisplayMetrics().heightPixels - i2;
        return (int) Math.round(Math.sqrt(Math.max(Math.max(Math.pow(d, 2.0d) + Math.pow(d2, 2.0d), Math.pow(d3, 2.0d) + Math.pow(d2, 2.0d)), Math.max(Math.pow(d, 2.0d) + Math.pow(d4, 2.0d), Math.pow(d3, 2.0d) + Math.pow(d4, 2.0d)))));
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.f7035e;
        if (bitmap != null) {
            Canvas canvas2 = new Canvas(bitmap);
            canvas2.drawPaint(this.f7036f);
            canvas2.drawPaint(this.f7037g);
            int[] iArr = this.f7041l;
            canvas2.translate(-iArr[0], -iArr[1]);
            if (this.f7034d.size() > 0) {
                for (C1163b c1163b : this.f7034d) {
                    int iSave = canvas2.save();
                    canvas2.translate(c1163b.getX(), c1163b.getY());
                    canvas2.scale(c1163b.m8160a(), c1163b.m8160a(), c1163b.m8165c().centerX(), c1163b.m8165c().centerY());
                    c1163b.draw(canvas2);
                    canvas2.restoreToCount(iSave);
                }
            }
            canvas.drawBitmap(this.f7035e, 0.0f, 0.0f, (Paint) null);
        }
        drawChild(canvas, this.f7031a, 0L);
        drawChild(canvas, this.f7038i, 0L);
    }

    /* JADX INFO: renamed from: a */
    protected int m8209a(int i, int i2) {
        Iterator<C1163b> it = this.f7034d.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            if (it.next().m8163a(i, i2)) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    private void m8208d() {
        setVisibility(8);
        this.f7031a.m8198d();
        this.f7033c = null;
        Bitmap bitmap = this.f7035e;
        if (bitmap != null) {
            bitmap.recycle();
            this.f7035e = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m8211b() {
        m8208d();
        a aVar = this.f7039j;
        if (aVar != null) {
            aVar.m8212a(InterfaceC1167f.a.PROGRAMMATIC);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (m8209a((int) motionEvent.getRawX(), (int) motionEvent.getRawY()) == -1) {
            return true;
        }
        m8208d();
        a aVar = this.f7039j;
        if (aVar == null) {
            return false;
        }
        aVar.m8212a(InterfaceC1167f.a.HIGHLIGHT_INTERACTION);
        return false;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (i != 66 && i != 111) {
            return true;
        }
        m8208d();
        a aVar = this.f7039j;
        if (aVar == null) {
            return false;
        }
        aVar.m8212a(InterfaceC1167f.a.DISMISS_BUTTON);
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        m8208d();
        a aVar = this.f7039j;
        if (aVar != null) {
            aVar.m8212a(InterfaceC1167f.a.DISMISS_BUTTON);
        }
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        return !new Rect(this.f7038i.getLeft(), this.f7038i.getTop(), this.f7038i.getRight(), this.f7038i.getBottom()).contains((int) motionEvent.getX(), (int) motionEvent.getY());
    }
}
