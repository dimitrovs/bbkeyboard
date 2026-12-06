package com.blackberry.inputmethod.core.suggestions;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.support.v7.widget.AppCompatTextView;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.suggestions.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0838c extends AppCompatTextView implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: b */
    private static final String f4359b = "c";

    /* JADX INFO: renamed from: c */
    private AnimatorSet f4360c;

    /* JADX INFO: renamed from: d */
    private final float mSuggestionAnimateDistance;

    /* JADX INFO: renamed from: e */
    private float f4362e;

    /* JADX INFO: renamed from: f */
    private float f4363f;

    /* JADX INFO: renamed from: g */
    private final float mFlickPredictionShadowRadius;

    /* JADX INFO: renamed from: h */
    private final int mFlickSuggestionShadowColor;

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    protected C0838c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Resources resources = context.getResources();
        this.mSuggestionAnimateDistance = resources.getDimension(R.dimen.config_suggestion_animate_distance);
        this.mFlickPredictionShadowRadius = resources.getDimension(R.dimen.config_flick_prediction_shadow_radius);
        this.mFlickSuggestionShadowColor = resources.getColor(R.color.flick_suggestion_shadow_color);
        setBackgroundColor(0);
    }

    /* JADX INFO: renamed from: a */
    protected void m5356a(TextView textView, int i, ViewParent viewParent) {
        if (viewParent == null) {
            return;
        }
        AnimatorSet animatorSet = this.f4360c;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.f4360c = new AnimatorSet();
        this.f4360c.addListener(this);
        int[] iArr = new int[2];
        textView.getLocationInWindow(iArr);
        setX(iArr[0]);
        this.f4362e = iArr[1];
        this.f4363f = iArr[1] + this.mSuggestionAnimateDistance;
        setLayoutParams(new ViewGroup.LayoutParams(textView.getWidth(), textView.getHeight()));
        setText(textView.getText());
        setTextSize(0, textView.getTextSize());
        setTextScaleX(textView.getTextScaleX());
        setTextColor(i);
        setShadowLayer(this.mFlickPredictionShadowRadius, 0.0f, 0.0f, this.mFlickSuggestionShadowColor);
        setGravity(17);
        float alpha = textView.getAlpha();
        this.f4360c.setDuration(1000L).playTogether(ObjectAnimator.ofFloat(this, "alpha", alpha, alpha * 0.5f), ObjectAnimator.ofFloat(this, "translationY", this.f4362e, this.f4363f));
        this.f4360c.start();
        ViewGroup viewGroup = (ViewGroup) viewParent;
        viewGroup.removeView(this);
        viewGroup.addView(this);
    }

    /* JADX INFO: renamed from: a */
    public void m5357a(String str, int i, View view, ViewParent viewParent) {
        if (viewParent == null || view == null) {
            return;
        }
        AnimatorSet animatorSet = this.f4360c;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.f4360c = new AnimatorSet();
        this.f4360c.addListener(this);
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        setX(iArr[0]);
        this.f4362e = iArr[1];
        this.f4363f = iArr[1] + this.mSuggestionAnimateDistance;
        setLayoutParams(new ViewGroup.LayoutParams(view.getWidth(), view.getHeight()));
        setText(str);
        setTextSize(0, getResources().getDimensionPixelSize(R.dimen.config_cjk_strip_horizontal_margin));
        setTextColor(i);
        setShadowLayer(this.mFlickPredictionShadowRadius, 0.0f, 0.0f, this.mFlickSuggestionShadowColor);
        setGravity(17);
        float alpha = view.getAlpha();
        this.f4360c.setDuration(1000L).playTogether(ObjectAnimator.ofFloat(this, "alpha", alpha, alpha * 0.5f), ObjectAnimator.ofFloat(this, "translationY", this.f4362e, this.f4363f));
        this.f4360c.start();
        ViewGroup viewGroup = (ViewGroup) viewParent;
        viewGroup.removeView(this);
        viewGroup.addView(this);
    }

    /* JADX INFO: renamed from: a */
    protected void m5355a() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this);
        }
    }

    /* JADX INFO: renamed from: b */
    protected boolean m5358b() {
        AnimatorSet animatorSet = this.f4360c;
        if (animatorSet != null) {
            return animatorSet.isStarted();
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    protected void m5359c() {
        AnimatorSet animatorSet = this.f4360c;
        if (animatorSet != null) {
            animatorSet.end();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        setVisibility(0);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        setVisibility(4);
        AnimatorSet animatorSet = this.f4360c;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.f4360c = null;
        }
        m5355a();
    }
}
