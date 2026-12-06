package com.blackberry.inputmethod.keyboard.internal;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.TypedArray;
import android.util.Property;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.v */
/* JADX INFO: loaded from: classes.dex */
public final class KeyPreviewDrawParams {

    /* JADX INFO: renamed from: r */
    private static final AccelerateInterpolator ACCELERATE_INTERPOLATOR = new AccelerateInterpolator();

    /* JADX INFO: renamed from: s */
    private static final DecelerateInterpolator DECELERATE_INTERPOLATOR = new DecelerateInterpolator();

    /* JADX INFO: renamed from: a */
    public final int mPreviewOffset;

    /* JADX INFO: renamed from: b */
    public final int mPreviewHeight;

    /* JADX INFO: renamed from: c */
    public final int mPreviewBackgroundResId;

    /* JADX INFO: renamed from: d */
    private final int mShowUpAnimatorResId;

    /* JADX INFO: renamed from: e */
    private final int mDismissAnimatorResId;

    /* JADX INFO: renamed from: f */
    private boolean mHasCustomAnimationParams;

    /* JADX INFO: renamed from: g */
    private int mShowUpDuration;

    /* JADX INFO: renamed from: h */
    private int mDismissDuration;

    /* JADX INFO: renamed from: i */
    private float mShowUpStartXScale;

    /* JADX INFO: renamed from: j */
    private float mShowUpStartYScale;

    /* JADX INFO: renamed from: k */
    private float mDismissEndXScale;

    /* JADX INFO: renamed from: l */
    private float mDismissEndYScale;

    /* JADX INFO: renamed from: m */
    private int mLingerTimeout;

    /* JADX INFO: renamed from: n */
    private boolean mShowPopup = true;

    /* JADX INFO: renamed from: o */
    private int mVisibleWidth;

    /* JADX INFO: renamed from: p */
    private int mVisibleHeight;

    /* JADX INFO: renamed from: q */
    private int mVisibleOffset;

    public KeyPreviewDrawParams(TypedArray typedArray) {
        this.mPreviewOffset = typedArray.getDimensionPixelOffset(36, 0);
        this.mPreviewHeight = typedArray.getDimensionPixelSize(34, 0);
        this.mPreviewBackgroundResId = typedArray.getResourceId(32, 0);
        this.mLingerTimeout = typedArray.getInt(35, 0);
        this.mShowUpAnimatorResId = typedArray.getResourceId(37, 0);
        this.mDismissAnimatorResId = typedArray.getResourceId(33, 0);
    }

    /* JADX INFO: renamed from: a */
    public void setVisibleOffset(int i) {
        this.mVisibleOffset = i;
    }

    /* JADX INFO: renamed from: a */
    public int getVisibleOffset() {
        return this.mVisibleOffset;
    }

    /* JADX INFO: renamed from: a */
    public void setGeometry(View view) {
        int measuredWidth = view.getMeasuredWidth();
        int i = this.mPreviewHeight;
        this.mVisibleWidth = (measuredWidth - view.getPaddingLeft()) - view.getPaddingRight();
        this.mVisibleHeight = (i - view.getPaddingTop()) - view.getPaddingBottom();
        setVisibleOffset(this.mPreviewOffset - view.getPaddingBottom());
    }

    /* JADX INFO: renamed from: b */
    public int getVisibleWidth() {
        return this.mVisibleWidth;
    }

    /* JADX INFO: renamed from: c */
    public int getVisibleHeight() {
        return this.mVisibleHeight;
    }

    /* JADX INFO: renamed from: a */
    public void setPopupEnabled(boolean z, int i) {
        this.mShowPopup = z;
        this.mLingerTimeout = i;
    }

    /* JADX INFO: renamed from: d */
    public boolean isPopupEnabled() {
        return this.mShowPopup;
    }

    /* JADX INFO: renamed from: e */
    public int getLingerTimeout() {
        return this.mLingerTimeout;
    }

    /* JADX INFO: renamed from: a */
    public void setAnimationParams(boolean z, float f, float f2, int i, float f3, float f4, int i2) {
        this.mHasCustomAnimationParams = z;
        this.mShowUpStartXScale = f;
        this.mShowUpStartYScale = f2;
        this.mShowUpDuration = i;
        this.mDismissEndXScale = f3;
        this.mDismissEndYScale = f4;
        this.mDismissDuration = i2;
    }

    /* JADX INFO: renamed from: b */
    public Animator m7436b(View view) {
        if (this.mHasCustomAnimationParams) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, this.mShowUpStartXScale, 1.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, this.mShowUpStartYScale, 1.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
            animatorSet.setDuration(this.mShowUpDuration);
            animatorSet.setInterpolator(DECELERATE_INTERPOLATOR);
            return animatorSet;
        }
        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(view.getContext(), this.mShowUpAnimatorResId);
        animatorLoadAnimator.setTarget(view);
        animatorLoadAnimator.setInterpolator(DECELERATE_INTERPOLATOR);
        return animatorLoadAnimator;
    }

    /* JADX INFO: renamed from: c */
    public Animator m7438c(View view) {
        if (this.mHasCustomAnimationParams) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, this.mDismissEndXScale);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, this.mDismissEndYScale);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
            animatorSet.setDuration(Math.min(this.mDismissDuration, this.mLingerTimeout));
            animatorSet.setInterpolator(ACCELERATE_INTERPOLATOR);
            return animatorSet;
        }
        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(view.getContext(), this.mDismissAnimatorResId);
        animatorLoadAnimator.setTarget(view);
        animatorLoadAnimator.setInterpolator(ACCELERATE_INTERPOLATOR);
        animatorLoadAnimator.setDuration(this.mLingerTimeout);
        return animatorLoadAnimator;
    }
}
