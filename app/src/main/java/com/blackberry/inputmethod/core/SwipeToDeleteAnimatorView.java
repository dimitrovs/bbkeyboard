package com.blackberry.inputmethod.core;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.support.v7.widget.AppCompatImageView;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import com.blackberry.keyboard.R;

/* JADX INFO: loaded from: classes.dex */
public class SwipeToDeleteAnimatorView extends AppCompatImageView implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a */
    private static final String f3322a = "SwipeToDeleteAnimatorView";

    /* JADX INFO: renamed from: b */
    private final float mDeleteAnimationMinIconScale;

    /* JADX INFO: renamed from: c */
    private final float mDeleteAnimationMaxIconScale;

    /* JADX INFO: renamed from: d */
    private final int f3325d;

    /* JADX INFO: renamed from: e */
    private final int f3326e;

    /* JADX INFO: renamed from: f */
    private final float mDeleteAnimationFadeInRatio;

    /* JADX INFO: renamed from: g */
    private final int mDeleteAnimationMaxDurationMs;

    /* JADX INFO: renamed from: h */
    private final int mDeleteAnimationMinDurationMs;

    /* JADX INFO: renamed from: i */
    private final int f3330i;

    /* JADX INFO: renamed from: j */
    private AnimatorSet f3331j;

    /* JADX INFO: renamed from: k */
    private float f3332k;

    /* JADX INFO: renamed from: l */
    private float f3333l;

    /* JADX INFO: renamed from: m */
    private float f3334m;

    /* JADX INFO: renamed from: n */
    private int mCurrentKeyboardHeight;

    /* JADX INFO: renamed from: o */
    private int mCurrentKeyboardWidth;

    /* JADX INFO: renamed from: p */
    private float f3337p;

    /* JADX INFO: renamed from: q */
    private boolean mSuggestionStripShown;

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    public SwipeToDeleteAnimatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setVisibility(4);
        Resources resources = context.getResources();
        this.mDeleteAnimationFadeInRatio = resources.getFraction(R.fraction.config_delete_animation_fade_in_ratio, 1, 1);
        this.mDeleteAnimationMaxDurationMs = resources.getInteger(R.integer.config_delete_animation_max_duration_ms);
        this.mDeleteAnimationMinDurationMs = resources.getInteger(R.integer.config_delete_animation_min_duration_ms);
        this.mDeleteAnimationMinIconScale = resources.getFraction(R.fraction.config_delete_animation_min_icon_scale, 1, 1);
        this.mDeleteAnimationMaxIconScale = resources.getFraction(R.fraction.config_delete_animation_max_icon_scale, 1, 1);
        this.f3325d = (int) resources.getFraction(R.fraction.config_delete_animation_max_alpha, 255, 255);
        this.f3326e = (int) resources.getFraction(R.fraction.config_delete_animation_min_alpha, 255, 255);
        this.f3330i = (int) resources.getDimension(R.dimen.config_suggestions_strip_height);
    }

    /* JADX INFO: renamed from: a */
    public void m4223a(float f, float f2, float f3) {
        float f4;
        if (this.mCurrentKeyboardHeight > this.f3330i || this.mSuggestionStripShown) {
            AnimatorSet animatorSet = this.f3331j;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            this.f3331j = new AnimatorSet();
            this.f3331j.addListener(this);
            this.f3332k = f;
            this.f3333l = f2;
            this.f3334m = f3;
            this.f3337p = getHeight();
            int iAbs = (int) (this.mDeleteAnimationMaxDurationMs * (Math.abs(this.f3334m - this.f3332k) / this.mCurrentKeyboardWidth));
            int i = this.mDeleteAnimationMinDurationMs;
            if (iAbs < i) {
                iAbs = i;
            }
            int i2 = this.mCurrentKeyboardHeight;
            int i3 = this.f3330i;
            if (i2 <= i3 && this.mSuggestionStripShown) {
                f4 = (float) ((((double) (i3 - this.f3337p)) / 2.0d) * (-1.0d));
            } else {
                float f5 = this.f3333l;
                float f6 = this.f3337p;
                if (f5 <= f6) {
                    f4 = f6 - this.mCurrentKeyboardHeight;
                } else {
                    f4 = f5 - this.mCurrentKeyboardHeight;
                }
            }
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, "alpha", this.f3326e, this.f3325d);
            objectAnimatorOfInt.setInterpolator(new InterpolatorC0661a(this.mDeleteAnimationFadeInRatio));
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "translationX", this.f3332k, this.f3334m);
            objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            this.f3331j.setDuration(iAbs).playTogether(objectAnimatorOfInt, objectAnimatorOfFloat, ObjectAnimator.ofFloat(this, "scaleX", this.mDeleteAnimationMinIconScale, this.mDeleteAnimationMaxIconScale), ObjectAnimator.ofFloat(this, "scaleY", this.mDeleteAnimationMinIconScale, this.mDeleteAnimationMaxIconScale), ObjectAnimator.ofFloat(this, "translationY", f4, f4));
            this.f3331j.start();
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m4224a() {
        AnimatorSet animatorSet = this.f3331j;
        if (animatorSet != null) {
            return animatorSet.isStarted();
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public void m4225b() {
        AnimatorSet animatorSet = this.f3331j;
        if (animatorSet != null) {
            animatorSet.end();
        }
    }

    public void setCurrentKeyboardHeight(int i) {
        this.mCurrentKeyboardHeight = i;
    }

    public void setSuggestionStripShown(boolean z) {
        this.mSuggestionStripShown = z;
    }

    public void setCurrentKeyboardWidth(int i) {
        this.mCurrentKeyboardWidth = i;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        setVisibility(0);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        setVisibility(4);
        AnimatorSet animatorSet = this.f3331j;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.f3331j = null;
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.SwipeToDeleteAnimatorView$a */
    class InterpolatorC0661a implements Interpolator {

        /* JADX INFO: renamed from: a */
        final float f3339a;

        /* JADX INFO: renamed from: b */
        final float f3340b;

        /* JADX INFO: renamed from: c */
        final float f3341c;

        InterpolatorC0661a(float f) {
            this.f3341c = f;
            this.f3339a = 1.0f / f;
            this.f3340b = 1.0f / (1.0f - SwipeToDeleteAnimatorView.this.mDeleteAnimationFadeInRatio);
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = this.f3341c;
            if (f2 >= 1.0f || f2 == 0.0f) {
                return 1.0f;
            }
            if (f <= f2) {
                return f * this.f3339a;
            }
            float f3 = this.f3340b;
            return ((-f3) * f) + f3;
        }
    }
}
