package com.blackberry.widget.p068b;

import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: com.blackberry.widget.b.c */
/* JADX INFO: loaded from: classes.dex */
public class ViewOnKeyListenerC1164c extends FrameLayout implements View.OnKeyListener {

    /* JADX INFO: renamed from: a */
    private int f6990a;

    /* JADX INFO: renamed from: b */
    private int f6991b;

    /* JADX INFO: renamed from: c */
    private C1162a mVisibleCallout;

    /* JADX INFO: renamed from: d */
    private C1168g mVisibleOverlay;

    /* JADX INFO: renamed from: e */
    private b f6994e;

    /* JADX INFO: renamed from: f */
    private a f6995f;

    public ViewOnKeyListenerC1164c(Context context) {
        super(context);
        this.mVisibleCallout = null;
        this.mVisibleOverlay = null;
        this.f6994e = null;
        this.f6995f = new a();
        m8169a(context);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        measureChildren(i, i2);
        setMeasuredDimension(this.f6990a, this.f6991b);
    }

    /* JADX INFO: renamed from: a */
    private void m8169a(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        this.f6990a = point.x;
        this.f6991b = point.y;
        this.f6994e = new b();
        setWillNotDraw(false);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        C1162a c1162a = this.mVisibleCallout;
        if (c1162a != null) {
            c1162a.m8154a(iArr[1]);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m8172a() {
        C1162a c1162a = this.mVisibleCallout;
        if (c1162a != null) {
            c1162a.m8153a();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m8174b() {
        C1168g c1168g = this.mVisibleOverlay;
        if (c1168g != null) {
            ViewOnClickListenerC1169h viewOnClickListenerC1169hM8205a = c1168g.m8205a();
            if (viewOnClickListenerC1169hM8205a != null) {
                viewOnClickListenerC1169hM8205a.m8211b();
                removeView(viewOnClickListenerC1169hM8205a);
            }
            this.mVisibleOverlay = null;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        m8172a();
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        m8172a();
        clearFocus();
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m8173a(C1162a c1162a) {
        m8172a();
        if (c1162a == null) {
            m8172a();
            return;
        }
        if (c1162a.m8156b() == null || c1162a.m8156b().length() == 0) {
            throw new IllegalStateException("Callout text cannot be null or empty string.");
        }
        this.mVisibleCallout = c1162a;
        ViewTreeObserverOnGlobalLayoutListenerC1165d viewTreeObserverOnGlobalLayoutListenerC1165dM8152a = c1162a.m8152a(getContext());
        viewTreeObserverOnGlobalLayoutListenerC1165dM8152a.m8189a(this.f6995f);
        addView(viewTreeObserverOnGlobalLayoutListenerC1165dM8152a);
        viewTreeObserverOnGlobalLayoutListenerC1165dM8152a.m8196c();
        getViewTreeObserver().addOnGlobalLayoutListener(this.f6994e);
        if (!hasFocus()) {
            setFocusable(true);
            requestFocus();
        }
        setOnKeyListener(this);
    }

    public C1162a getVisibleCallout() {
        return this.mVisibleCallout;
    }

    public C1168g getVisibleOverlay() {
        return this.mVisibleOverlay;
    }

    /* JADX INFO: renamed from: com.blackberry.widget.b.c$b */
    private class b implements ViewTreeObserver.OnGlobalLayoutListener {
        private b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (ViewOnKeyListenerC1164c.this.mVisibleCallout == null || ViewOnKeyListenerC1164c.this.mVisibleCallout.m8152a(ViewOnKeyListenerC1164c.this.getContext()).getVisibility() == 0) {
                return;
            }
            ViewOnKeyListenerC1164c.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            ViewOnKeyListenerC1164c.this.m8172a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mVisibleCallout != null) {
            getViewTreeObserver().addOnGlobalLayoutListener(this.f6994e);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        m8172a();
        m8174b();
        super.onDetachedFromWindow();
    }

    /* JADX INFO: renamed from: com.blackberry.widget.b.c$a */
    private class a implements InterfaceC1166e {
        private a() {
        }

        @Override // com.blackberry.widget.p068b.InterfaceC1166e
        /* JADX INFO: renamed from: c */
        public void mo6501c() {
            ViewTreeObserverOnGlobalLayoutListenerC1165d viewTreeObserverOnGlobalLayoutListenerC1165dM8152a = ViewOnKeyListenerC1164c.this.mVisibleCallout.m8152a(ViewOnKeyListenerC1164c.this.getContext());
            ViewOnKeyListenerC1164c.this.getViewTreeObserver().removeOnGlobalLayoutListener(ViewOnKeyListenerC1164c.this.f6994e);
            ViewOnKeyListenerC1164c.this.mVisibleCallout = null;
            ViewOnKeyListenerC1164c.this.removeView(viewTreeObserverOnGlobalLayoutListenerC1165dM8152a);
            viewTreeObserverOnGlobalLayoutListenerC1165dM8152a.m8195b(ViewOnKeyListenerC1164c.this.f6995f);
        }
    }
}
