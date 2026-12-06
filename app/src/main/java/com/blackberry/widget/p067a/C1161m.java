package com.blackberry.widget.p067a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import android.widget.ImageButton;

/* JADX INFO: renamed from: com.blackberry.widget.a.m */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
class C1161m extends ImageButton {

    /* JADX INFO: renamed from: a */
    private final ValueAnimator f6964a;

    /* JADX INFO: renamed from: b */
    private final a f6965b;

    /* JADX INFO: renamed from: c */
    private boolean f6966c;

    /* JADX INFO: renamed from: d */
    private boolean f6967d;

    /* JADX INFO: renamed from: e */
    private boolean f6968e;

    C1161m(Context context, int i, long j, boolean z) {
        super(context);
        this.f6965b = new a(i);
        getOverlay().add(this.f6965b);
        this.f6964a = ValueAnimator.ofFloat(0.0f, 360.0f);
        this.f6964a.setDuration(j);
        this.f6964a.setInterpolator(new LinearInterpolator());
        this.f6964a.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.blackberry.widget.a.m.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                C1161m.this.f6965b.m8149a(((Float) C1161m.this.f6964a.getAnimatedValue()).floatValue());
            }
        });
        this.f6964a.addListener(new AnimatorListenerAdapter() { // from class: com.blackberry.widget.a.m.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                C1161m.this.f6966c = true;
                C1161m.this.performClick();
            }
        });
        this.f6967d = z;
    }

    /* JADX INFO: renamed from: a */
    public boolean m8146a() {
        return this.f6966c;
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            this.f6965b.setBounds(i, i2, i3, i4);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f6964a.start();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m8145c();
    }

    /* JADX INFO: renamed from: com.blackberry.widget.a.m$a */
    private static class a extends Drawable {

        /* JADX INFO: renamed from: c */
        private final RectF f6973c;

        /* JADX INFO: renamed from: d */
        private float f6974d = 0.0f;

        /* JADX INFO: renamed from: e */
        private boolean f6975e = false;

        /* JADX INFO: renamed from: a */
        private final int f6971a = 8;

        /* JADX INFO: renamed from: b */
        private final Paint f6972b = new Paint(1);

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -2;
        }

        a(int i) {
            this.f6972b.setColor(i);
            this.f6972b.setStyle(Paint.Style.STROKE);
            this.f6972b.setStrokeWidth(this.f6971a);
            this.f6973c = new RectF();
        }

        /* JADX INFO: renamed from: a */
        void m8149a(float f) {
            this.f6974d = f;
            invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable
        protected void onBoundsChange(Rect rect) {
            super.onBoundsChange(rect);
            int iMin = Math.min(rect.width(), rect.height());
            int iWidth = rect.width() - iMin;
            int iHeight = (rect.height() - iMin) / 2;
            int i = iWidth / 2;
            int iWidth2 = rect.width();
            int iHeight2 = rect.height();
            RectF rectF = this.f6973c;
            int i2 = this.f6971a;
            rectF.set(i + i2, iHeight + i2, (iWidth2 - i) - i2, (iHeight2 - iHeight) - i2);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.f6975e) {
                return;
            }
            int alpha = this.f6972b.getAlpha();
            this.f6972b.setAlpha(alpha / 10);
            canvas.drawArc(this.f6973c, -90.0f, 360.0f, false, this.f6972b);
            this.f6972b.setAlpha(alpha);
            canvas.drawArc(this.f6973c, -90.0f, this.f6974d, false, this.f6972b);
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            this.f6972b.setAlpha(i);
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            this.f6972b.setColorFilter(colorFilter);
        }

        /* JADX INFO: renamed from: a */
        public void m8148a() {
            this.f6975e = true;
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m8147b() {
        if (this.f6967d) {
            this.f6968e = true;
            this.f6965b.m8148a();
            m8145c();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m8145c() {
        this.f6964a.removeAllListeners();
        this.f6964a.removeAllUpdateListeners();
        this.f6964a.cancel();
    }
}
