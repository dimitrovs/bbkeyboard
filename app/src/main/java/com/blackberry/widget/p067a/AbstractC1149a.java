package com.blackberry.widget.p067a;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: com.blackberry.widget.a.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1149a extends FrameLayout implements ViewOnClickListenerC1151c.a {

    /* JADX INFO: renamed from: a */
    private static final String f6841a = "a";

    /* JADX INFO: renamed from: b */
    private AbstractC1150b mCurrentAlert;

    /* JADX INFO: renamed from: c */
    private View mCurrentView;

    /* JADX INFO: renamed from: d */
    private boolean f6844d;

    /* JADX INFO: renamed from: e */
    private ViewOnClickListenerC1151c mRouter;

    /* JADX INFO: renamed from: f */
    private InterfaceC1155g mGlobalListener;

    /* JADX INFO: renamed from: g */
    private int[] mStyles;

    AbstractC1149a(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f6844d = true;
    }

    View getCurrentView() {
        return this.mCurrentView;
    }

    ViewOnClickListenerC1151c getRouter() {
        return this.mRouter;
    }

    InterfaceC1155g getGlobalListener() {
        return this.mGlobalListener;
    }

    void setStyles(int[] iArr) {
        this.mStyles = iArr;
    }

    /* JADX INFO: renamed from: a */
    void mo8068a(TypedArray typedArray) {
        EnumC1152d[] enumC1152dArrValues = EnumC1152d.values();
        this.mStyles = new int[enumC1152dArrValues.length - 1];
        int i = 0;
        while (true) {
            int[] iArr = this.mStyles;
            if (i >= iArr.length) {
                return;
            }
            iArr[i] = typedArray.getResourceId(enumC1152dArrValues[i].m8095a(), enumC1152dArrValues[i].m8096b());
            i++;
        }
    }

    @Override // com.blackberry.widget.p067a.ViewOnClickListenerC1151c.a
    /* JADX INFO: renamed from: a */
    public void mo8071a(AbstractC1150b abstractC1150b) {
        if (abstractC1150b.equals(this.mCurrentAlert)) {
            this.mCurrentAlert = null;
            m8070a(null, null, null, InterfaceC1155g.a.DISMISSED);
        }
    }

    /* JADX INFO: renamed from: a */
    void m8069a(View view) {
        view.setVisibility(8);
        removeView(view);
        view.setVisibility(0);
        view.setAlpha(1.0f);
    }

    /* JADX INFO: renamed from: a */
    void m8070a(View view, InterfaceC1154f interfaceC1154f, ViewOnClickListenerC1151c viewOnClickListenerC1151c, InterfaceC1155g.a aVar) {
        View view2 = this.mCurrentView;
        if (view2 != null) {
            if (this.f6844d) {
                float translationY = getTranslationY();
                if (translationY == 0.0f) {
                    translationY = 1.0f;
                }
                ValueAnimator duration = ValueAnimator.ofFloat(translationY, 0.0f).setDuration(getResources().getInteger(R.integer.config_longAnimTime) * 2);
                duration.addUpdateListener(new a(this.mCurrentView, interfaceC1154f));
                duration.setInterpolator(new DecelerateInterpolator(4.0f));
                duration.addListener(new b(this.mCurrentView));
                duration.start();
            } else {
                m8069a(view2);
            }
            ViewOnClickListenerC1151c viewOnClickListenerC1151c2 = this.mRouter;
            if (viewOnClickListenerC1151c2 != null) {
                viewOnClickListenerC1151c2.m8087a(aVar);
            }
        }
        setTranslationY(0.0f);
        this.mCurrentView = view;
        this.mRouter = viewOnClickListenerC1151c;
        View view3 = this.mCurrentView;
        if (view3 != null) {
            addView(view3, new FrameLayout.LayoutParams(-1, -2));
            if (this.f6844d && isLaidOut()) {
                ValueAnimator duration2 = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(getResources().getInteger(R.integer.config_longAnimTime) * 2);
                duration2.addUpdateListener(new a(this.mCurrentView, interfaceC1154f));
                duration2.setInterpolator(new DecelerateInterpolator(4.0f));
                duration2.start();
            }
            ViewOnClickListenerC1151c viewOnClickListenerC1151c3 = this.mRouter;
            if (viewOnClickListenerC1151c3 != null) {
                viewOnClickListenerC1151c3.m8089b();
            }
        }
    }

    public void setGlobalAlertListener(InterfaceC1155g interfaceC1155g) {
        this.mGlobalListener = interfaceC1155g;
        ViewOnClickListenerC1151c viewOnClickListenerC1151c = this.mRouter;
        if (viewOnClickListenerC1151c != null) {
            viewOnClickListenerC1151c.m8088a(interfaceC1155g);
        }
    }

    public AbstractC1150b getCurrentAlert() {
        return this.mCurrentAlert;
    }

    public void setCurrentAlert(AbstractC1150b abstractC1150b) {
        if (abstractC1150b == null) {
            mo8067a();
            return;
        }
        if (abstractC1150b.equals(this.mCurrentAlert)) {
            this.f6844d = false;
        } else {
            this.f6844d = true;
        }
        this.mCurrentAlert = abstractC1150b;
        ViewOnClickListenerC1151c viewOnClickListenerC1151c = new ViewOnClickListenerC1151c(abstractC1150b, this);
        viewOnClickListenerC1151c.m8088a(this.mGlobalListener);
        View viewMo8073a = abstractC1150b.mo8073a(getContext(), this, viewOnClickListenerC1151c, this.mStyles);
        if (viewMo8073a == null) {
            throw new IllegalArgumentException("Alert did not create a view");
        }
        m8070a(viewMo8073a, abstractC1150b.mo8079e(), viewOnClickListenerC1151c, InterfaceC1155g.a.REPLACED);
        this.f6844d = true;
    }

    /* JADX INFO: renamed from: a */
    public void mo8067a() {
        this.mCurrentAlert = null;
        m8070a(null, null, null, InterfaceC1155g.a.REPLACED);
    }

    /* JADX INFO: renamed from: com.blackberry.widget.a.a$b */
    private class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final View f6854a;

        public b(View view) {
            this.f6854a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            AbstractC1149a.this.m8069a(this.f6854a);
        }
    }

    /* JADX INFO: renamed from: com.blackberry.widget.a.a$a */
    private class a extends ViewOutlineProvider implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: b */
        private InterfaceC1154f f6849b;

        /* JADX INFO: renamed from: c */
        private InterfaceC1154f.a f6850c;

        /* JADX INFO: renamed from: d */
        private final View f6851d;

        /* JADX INFO: renamed from: e */
        private int f6852e;

        /* JADX INFO: renamed from: f */
        private int f6853f;

        a(View view, InterfaceC1154f interfaceC1154f) {
            this.f6851d = view;
            if (interfaceC1154f != null) {
                this.f6849b = interfaceC1154f;
                this.f6850c = new InterfaceC1154f.a();
            }
            this.f6852e = 0;
            this.f6853f = 0;
            this.f6851d.setOutlineProvider(this);
            this.f6851d.setClipToOutline(true);
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int i;
            if (this.f6851d.isLayoutRequested()) {
                this.f6852e = 0;
            } else if (this.f6852e == 0) {
                this.f6852e = this.f6851d.getMeasuredHeight();
            }
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (this.f6849b != null) {
                this.f6850c.m8101a(fFloatValue);
                this.f6849b.mo8099a(this.f6850c);
            } else {
                this.f6851d.setAlpha(fFloatValue);
            }
            int i2 = this.f6852e;
            if (i2 == 0 || (i = (int) (fFloatValue * i2)) == this.f6853f) {
                return;
            }
            this.f6853f = i;
            this.f6851d.invalidateOutline();
            this.f6851d.invalidate();
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRect(0, 0, view.getWidth(), this.f6853f);
        }
    }
}
