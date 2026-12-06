package com.blackberry.widget.p068b;

import android.R;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.animation.OvershootInterpolator;

/* JADX INFO: renamed from: com.blackberry.widget.b.b */
/* JADX INFO: loaded from: classes.dex */
class C1163b extends View {
    // Restored for compilation: removed from the released build as unused.
    C1163b(android.content.Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: a */
    private Rect f6985a;

    /* JADX INFO: renamed from: b */
    private ShapeDrawable f6986b;

    /* JADX INFO: renamed from: c */
    private Point f6987c;

    /* JADX INFO: renamed from: d */
    private float f6988d;

    /* JADX INFO: renamed from: b */
    public void m8164b() {
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(this.f6985a.width(), this.f6985a.height());
    }

    /* JADX INFO: renamed from: a */
    protected final void m8162a(int i, int i2, int i3, int i4) {
        this.f6985a.set(i, i2, i3, i4);
        this.f6986b.setBounds(this.f6985a);
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            m8162a(i, i2, i3, i4);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m8161a(int i) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(getResources().getInteger(R.integer.config_mediumAnimTime));
        valueAnimatorOfFloat.setInterpolator(new OvershootInterpolator());
        valueAnimatorOfFloat.setStartDelay(i);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.blackberry.widget.b.b.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                C1163b.this.f6988d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((View) C1163b.this.getParent()).invalidate();
            }
        });
        valueAnimatorOfFloat.start();
    }

    /* JADX INFO: renamed from: a */
    public float m8160a() {
        return this.f6988d;
    }

    /* JADX INFO: renamed from: c */
    public Rect m8165c() {
        return this.f6985a;
    }

    /* JADX INFO: renamed from: d */
    public final Point m8166d() {
        return this.f6987c;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        this.f6986b.draw(canvas);
    }

    /* JADX INFO: renamed from: a */
    boolean m8163a(int i, int i2) {
        return this.f6985a.contains(i - this.f6987c.x, i2 - this.f6987c.y);
    }
}
