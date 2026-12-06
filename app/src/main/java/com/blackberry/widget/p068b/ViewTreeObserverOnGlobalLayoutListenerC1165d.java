package com.blackberry.widget.p068b;

import android.R;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.OvershootInterpolator;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.blackberry.widget.b.d */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
class ViewTreeObserverOnGlobalLayoutListenerC1165d extends FrameLayout implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: q */
    private static float f6998q = 4.0f;

    /* JADX INFO: renamed from: a */
    private int f6999a;

    /* JADX INFO: renamed from: b */
    private int f7000b;

    /* JADX INFO: renamed from: c */
    private a f7001c;

    /* JADX INFO: renamed from: d */
    private TextView f7002d;

    /* JADX INFO: renamed from: e */
    private LinearLayout f7003e;

    /* JADX INFO: renamed from: f */
    private Paint f7004f;

    /* JADX INFO: renamed from: g */
    private int f7005g;

    /* JADX INFO: renamed from: h */
    private View f7006h;

    /* JADX INFO: renamed from: i */
    private int f7007i;

    /* JADX INFO: renamed from: j */
    private ArrayList<InterfaceC1166e> f7008j;

    /* JADX INFO: renamed from: k */
    private TextView f7009k;

    /* JADX INFO: renamed from: l */
    private boolean f7010l;

    /* JADX INFO: renamed from: m */
    private boolean f7011m;

    /* JADX INFO: renamed from: n */
    private LinearLayout f7012n;

    /* JADX INFO: renamed from: o */
    private boolean f7013o;

    /* JADX INFO: renamed from: p */
    private int f7014p;

    private ViewTreeObserverOnGlobalLayoutListenerC1165d(Context context, CharSequence charSequence, CharSequence charSequence2, ArrayList<InterfaceC1166e> arrayList) {
        super(context);
        this.f6999a = 0;
        this.f7000b = 0;
        this.f7001c = null;
        this.f7002d = null;
        this.f7003e = null;
        this.f7004f = null;
        this.f7005g = 0;
        this.f7006h = null;
        this.f7007i = 0;
        this.f7008j = null;
        this.f7009k = null;
        this.f7010l = true;
        this.f7012n = null;
        this.f7013o = false;
        this.f7014p = 0;
        setClipChildren(false);
        this.f7008j = arrayList;
        this.f7011m = true;
        this.f7001c = new a(context);
        addView(this.f7001c);
        int color = context.getResources().getColor(C1170i.a.sulphur_yellow);
        this.f7004f = new Paint();
        this.f7004f.setColor(color);
        this.f7003e = new LinearLayout(context);
        this.f7003e.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        this.f7003e.setOrientation(1);
        int dimension = (int) getResources().getDimension(C1170i.b.callout_top_padding);
        int dimension2 = (int) getResources().getDimension(C1170i.b.callout_bottom_padding);
        int dimension3 = (int) getResources().getDimension(C1170i.b.callout_right_padding);
        int dimension4 = (int) getResources().getDimension(C1170i.b.callout_left_padding);
        this.f7012n = new LinearLayout(getContext());
        this.f7012n.setOrientation(1);
        this.f7003e.setBackgroundColor(color);
        this.f7003e.setPadding(dimension4, dimension, dimension3, dimension2);
        addView(this.f7003e);
        this.f7003e.addView(this.f7012n);
        this.f7009k = new TextView(context);
        this.f7009k.setTextSize(22.0f);
        this.f7009k.setTypeface(Typeface.DEFAULT_BOLD);
        this.f7009k.setTextColor(context.getResources().getColor(C1170i.a.font_dark_primary));
        this.f7012n.addView(this.f7009k);
        if (charSequence.length() > 0) {
            this.f7009k.setText(charSequence);
        } else {
            this.f7009k.setVisibility(8);
        }
        m8186a();
        setVisibility(8);
        this.f7002d = new TextView(context);
        this.f7002d.setText(charSequence2);
        this.f7002d.setTextColor(context.getResources().getColor(C1170i.a.font_bright_primary));
        this.f7002d.setLineSpacing(0.0f, 1.2f);
        this.f7012n.addView(this.f7002d);
        bringToFront();
        setOnTouchListener(new View.OnTouchListener() { // from class: com.blackberry.widget.b.d.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (!ViewTreeObserverOnGlobalLayoutListenerC1165d.this.f7010l) {
                    return false;
                }
                ViewTreeObserverOnGlobalLayoutListenerC1165d.this.m8198d();
                return true;
            }
        });
        m8185h();
    }

    public ViewTreeObserverOnGlobalLayoutListenerC1165d(Context context, View view, CharSequence charSequence, ArrayList<InterfaceC1166e> arrayList) {
        this(context, "", charSequence, arrayList);
        this.f7006h = view;
    }

    public ViewTreeObserverOnGlobalLayoutListenerC1165d(Context context, int i, int i2, CharSequence charSequence, ArrayList<InterfaceC1166e> arrayList) {
        this(context, "", charSequence, arrayList);
        this.f6999a = i;
        this.f7000b = i2;
    }

    /* JADX INFO: renamed from: a */
    public void m8188a(int i, int i2) {
        this.f7006h = null;
        this.f7005g = 0;
        this.f6999a = i;
        this.f7000b = i2;
    }

    /* JADX INFO: renamed from: a */
    public void m8187a(int i) {
        this.f7005g = i;
    }

    /* JADX INFO: renamed from: a */
    public void m8186a() {
        this.f7005g = (int) ((getResources().getDisplayMetrics().scaledDensity * 6.0f) + 0.5f);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        int i;
        int i2;
        int measuredWidth;
        m8193b();
        this.f7003e.setY(this.f7001c.getMeasuredHeight());
        if (this.f7011m) {
            this.f7001c.setVisibility(0);
        } else {
            this.f7001c.setVisibility(8);
        }
        View view = (View) getParent();
        if (this.f7006h != null && !m8192a(view, (int) getY())) {
            int[] iArr = new int[2];
            this.f7006h.getLocationOnScreen(iArr);
            i = iArr[0];
            i2 = iArr[1] - this.f7007i;
            measuredWidth = this.f7006h.getMeasuredWidth();
        } else {
            i = this.f6999a;
            i2 = this.f7000b;
            measuredWidth = 0;
        }
        if (i2 <= getY()) {
            this.f7001c.setY(this.f7003e.getY());
            if (this.f7001c.m8202c()) {
                this.f7001c.m8203d();
            }
        } else {
            this.f7001c.setY(this.f7003e.getY() + this.f7003e.getMeasuredHeight() + this.f7001c.getHeight());
            if (!this.f7001c.m8202c()) {
                this.f7001c.m8203d();
            }
        }
        this.f7001c.setX(i + (measuredWidth / 2));
        invalidateOutline();
        if (this.f7013o) {
            this.f7013o = false;
            m8183f();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredHeight = this.f7003e.getMeasuredHeight() + (this.f7001c.getMeasuredHeight() * 2);
        measureChildren(i, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), measuredHeight);
    }

    /* JADX INFO: renamed from: a */
    void m8190a(ArrayList<InterfaceC1166e> arrayList) {
        this.f7008j = arrayList;
    }

    /* JADX INFO: renamed from: b */
    public void m8193b() {
        int i;
        int i2;
        View view = this.f7006h;
        if (view != null) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            i = iArr[1] - this.f7007i;
            i2 = this.f7005g;
        } else {
            i = this.f7000b;
            i2 = this.f7005g;
        }
        int height = i - getHeight();
        View view2 = (View) getParent();
        if (height - i2 < 0) {
            int measuredHeight = i + i2;
            View view3 = this.f7006h;
            if (view3 != null) {
                measuredHeight += view3.getMeasuredHeight();
                if (m8192a(view2, measuredHeight)) {
                    this.f7000b = (view2.getMeasuredHeight() / 2) - getHeight();
                    this.f6999a = view2.getMeasuredWidth() / 2;
                    measuredHeight = this.f7000b;
                }
            }
            setY(measuredHeight);
            return;
        }
        int height2 = i - (getHeight() + i2);
        if (m8192a(view2, height2)) {
            this.f7000b = (view2.getMeasuredHeight() / 2) - getHeight();
            this.f6999a = view2.getMeasuredWidth() / 2;
            setY(this.f7000b);
            return;
        }
        setY(height2);
    }

    /* JADX INFO: renamed from: a */
    boolean m8192a(View view, int i) {
        return this.f7005g + getHeight() > view.getMeasuredHeight() || i < 0;
    }

    /* JADX INFO: renamed from: b */
    void m8194b(int i) {
        this.f7007i = i;
    }

    /* JADX INFO: renamed from: c */
    void m8197c(int i) {
        setVisibility(0);
        this.f7013o = true;
        this.f7014p = i;
        m8184g();
    }

    /* JADX INFO: renamed from: f */
    private void m8183f() {
        TranslateAnimation translateAnimation;
        clearAnimation();
        this.f7003e.clearAnimation();
        this.f7001c.clearAnimation();
        int integer = getResources().getInteger(R.integer.config_mediumAnimTime);
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 0.5f);
        long j = integer;
        scaleAnimation.setDuration(j);
        scaleAnimation.setStartOffset(this.f7014p);
        scaleAnimation.setInterpolator(new OvershootInterpolator());
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(j);
        alphaAnimation.setStartOffset(this.f7014p + Math.round(integer * 0.8f));
        if (this.f7011m) {
            if (this.f7001c.m8202c()) {
                translateAnimation = new TranslateAnimation(0.0f, 0.0f, -this.f7001c.m8200a(), 0.0f);
            } else {
                translateAnimation = new TranslateAnimation(0.0f, 0.0f, this.f7001c.m8200a(), 0.0f);
            }
            translateAnimation.setDuration(getResources().getInteger(R.integer.config_shortAnimTime));
            translateAnimation.setStartOffset(Math.round(alphaAnimation.getStartOffset() * 0.7f));
            AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation2.setDuration(1L);
            alphaAnimation2.setStartOffset(translateAnimation.getStartOffset());
            AnimationSet animationSet = new AnimationSet(true);
            animationSet.addAnimation(alphaAnimation2);
            animationSet.addAnimation(translateAnimation);
            this.f7001c.startAnimation(animationSet);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, m8175a(f6998q));
        valueAnimatorOfFloat.setDuration(getResources().getInteger(R.integer.config_shortAnimTime));
        valueAnimatorOfFloat.setStartDelay(scaleAnimation.getStartOffset() + scaleAnimation.getDuration());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.blackberry.widget.b.d.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                ViewTreeObserverOnGlobalLayoutListenerC1165d.this.setElevation(((Float) valueAnimator.getAnimatedValue()).floatValue());
                ViewTreeObserverOnGlobalLayoutListenerC1165d.this.f7003e.setElevation(((Float) valueAnimator.getAnimatedValue()).floatValue());
                ViewTreeObserverOnGlobalLayoutListenerC1165d.this.f7001c.setElevation(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        this.f7003e.startAnimation(scaleAnimation);
        this.f7012n.startAnimation(alphaAnimation);
        valueAnimatorOfFloat.start();
    }

    /* JADX INFO: renamed from: c */
    void m8196c() {
        m8197c(0);
    }

    /* JADX INFO: renamed from: d */
    public void m8198d() {
        setVisibility(8);
        setOnClickListener(null);
        getRootView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
        clearAnimation();
        AlphaAnimation alphaAnimation = new AlphaAnimation(getAlpha(), 0.0f);
        alphaAnimation.setDuration(getResources().getInteger(R.integer.config_mediumAnimTime));
        this.f7003e.startAnimation(alphaAnimation);
        Iterator it = new ArrayList(this.f7008j).iterator();
        while (it.hasNext()) {
            ((InterfaceC1166e) it.next()).mo6501c();
        }
    }

    /* JADX INFO: renamed from: a */
    void m8191a(boolean z) {
        this.f7011m = z;
    }

    /* JADX INFO: renamed from: g */
    private void m8184g() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16384);
        accessibilityEventObtain.getText().add(getContext().getString(R.string.dialog_alert_title) + ((Object) this.f7009k.getText()) + ((Object) this.f7002d.getText()));
        accessibilityEventObtain.setSource(this);
        accessibilityEventObtain.setClassName(getClass().getName());
        accessibilityEventObtain.setPackageName(getContext().getPackageName());
        accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setText(getContext().getText(R.string.dialog_alert_title));
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence text = this.f7002d.getText();
        if (TextUtils.isEmpty(text)) {
            return;
        }
        accessibilityEvent.getText().add(text);
    }

    /* JADX INFO: renamed from: a */
    public void m8189a(InterfaceC1166e interfaceC1166e) {
        ArrayList<InterfaceC1166e> arrayList = this.f7008j;
        if (arrayList != null) {
            arrayList.add(interfaceC1166e);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m8195b(InterfaceC1166e interfaceC1166e) {
        ArrayList<InterfaceC1166e> arrayList = this.f7008j;
        if (arrayList != null) {
            arrayList.remove(interfaceC1166e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public float m8175a(float f) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.density * f;
    }

    /* JADX INFO: renamed from: com.blackberry.widget.b.d$a */
    private class a extends FrameLayout {

        /* JADX INFO: renamed from: b */
        private final int f7018b;

        /* JADX INFO: renamed from: c */
        private final int f7019c;

        /* JADX INFO: renamed from: d */
        private boolean f7020d;

        /* JADX INFO: renamed from: a */
        public int m8200a() {
            return 30;
        }

        /* JADX INFO: renamed from: b */
        public int m8201b() {
            return 40;
        }

        private a(Context context) {
            super(context);
            this.f7018b = 40;
            this.f7019c = 30;
            this.f7020d = true;
            setWillNotDraw(false);
        }

        @Override // android.widget.FrameLayout, android.view.View
        protected void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            measureChildren(i, i2);
            setMeasuredDimension(40, 30);
        }

        /* JADX INFO: renamed from: e */
        private Path m8199e() {
            Path path = new Path();
            path.lineTo(40.0f, 0.0f);
            path.lineTo(20.0f, 30.0f);
            path.lineTo(0.0f, 0.0f);
            path.close();
            return path;
        }

        @Override // android.view.View
        public void setY(float f) {
            super.setY(f - 30.0f);
        }

        @Override // android.view.View
        public void setX(float f) {
            super.setX(f - 20.0f);
        }

        /* JADX INFO: renamed from: c */
        public boolean m8202c() {
            return this.f7020d;
        }

        /* JADX INFO: renamed from: d */
        public void m8203d() {
            setRotation(180.0f);
            this.f7020d = !this.f7020d;
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            canvas.drawPath(m8199e(), ViewTreeObserverOnGlobalLayoutListenerC1165d.this.f7004f);
        }
    }

    /* JADX INFO: renamed from: h */
    private void m8185h() {
        b bVar = new b();
        this.f7003e.setOutlineProvider(bVar);
        setOutlineProvider(bVar);
    }

    /* JADX INFO: renamed from: com.blackberry.widget.b.d$b */
    private class b extends ViewOutlineProvider {
        private b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (view == ViewTreeObserverOnGlobalLayoutListenerC1165d.this.f7003e) {
                outline.setRect(new Rect(0, ViewTreeObserverOnGlobalLayoutListenerC1165d.this.f7003e.getTop(), ViewTreeObserverOnGlobalLayoutListenerC1165d.this.f7003e.getMeasuredWidth(), ViewTreeObserverOnGlobalLayoutListenerC1165d.this.f7003e.getBottom()));
            } else if (view == ViewTreeObserverOnGlobalLayoutListenerC1165d.this) {
                Path pathM8204a = m8204a();
                if (pathM8204a.isConvex()) {
                    outline.setConvexPath(pathM8204a);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        private Path m8204a() {
            PointF pointF;
            Path path = new Path();
            if (ViewTreeObserverOnGlobalLayoutListenerC1165d.this.f7011m) {
                float fM8200a = ViewTreeObserverOnGlobalLayoutListenerC1165d.this.f7001c.m8200a();
                float fM8201b = ViewTreeObserverOnGlobalLayoutListenerC1165d.this.f7001c.m8201b() / 2;
                if (ViewTreeObserverOnGlobalLayoutListenerC1165d.this.f7001c.m8202c()) {
                    float f = fM8201b / fM8200a;
                    float fM8175a = ViewTreeObserverOnGlobalLayoutListenerC1165d.this.m8175a(ViewTreeObserverOnGlobalLayoutListenerC1165d.f6998q) * 0.6f;
                    float f2 = fM8200a - fM8175a;
                    float f3 = f * f2;
                    fM8200a = -f2;
                    pointF = new PointF(ViewTreeObserverOnGlobalLayoutListenerC1165d.this.f7001c.getX() + (fM8201b - f3), ViewTreeObserverOnGlobalLayoutListenerC1165d.this.f7001c.getY() + fM8175a);
                    fM8201b = f3;
                } else {
                    pointF = new PointF(ViewTreeObserverOnGlobalLayoutListenerC1165d.this.f7001c.getX(), ViewTreeObserverOnGlobalLayoutListenerC1165d.this.f7001c.getY() + fM8200a);
                }
                path.moveTo(pointF.x, pointF.y);
                path.rLineTo(fM8201b, -fM8200a);
                path.rLineTo(fM8201b, fM8200a);
                path.close();
            }
            return path;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getRootView().getViewTreeObserver().addOnGlobalLayoutListener(this);
    }
}
