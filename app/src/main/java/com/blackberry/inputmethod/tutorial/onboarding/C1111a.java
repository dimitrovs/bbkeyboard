package com.blackberry.inputmethod.tutorial.onboarding;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.preference.PreferenceManager;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.blackberry.inputmethod.keyboard.KeyboardSwitcher;
import com.blackberry.inputmethod.keyboard.KeyboardTheme;
import com.blackberry.inputmethod.keyboard.KeyboardView;
import com.blackberry.inputmethod.keyboard.slideboard.C1079a;
import com.blackberry.inputmethod.keyboard.slideboard.C1081c;
import com.blackberry.inputmethod.keyboard.slideboard.NumericSubpanelKeyboardView;
import com.blackberry.inputmethod.keyboard.slideboard.QuickPhrasesView;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.tutorial.onboarding.a */
/* JADX INFO: loaded from: classes.dex */
public class C1111a {

    /* JADX INFO: renamed from: a */
    private c f6639a;

    /* JADX INFO: renamed from: b */
    private a f6640b;

    /* JADX INFO: renamed from: c */
    private View f6641c;

    public C1111a(Context context, ViewGroup viewGroup, C1081c c1081c, C1079a c1079a) {
        this.f6641c = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.introductory_slide_slideboard, viewGroup, false);
        TextView textView = (TextView) this.f6641c.findViewById(R.id.introductory_slide_body_title);
        TextView textView2 = (TextView) this.f6641c.findViewById(R.id.introductory_slide_body_content);
        ImageView imageView = (ImageView) this.f6641c.findViewById(R.id.introductory_slide_touch_pointer);
        ImageView imageView2 = (ImageView) this.f6641c.findViewById(R.id.introductory_slide_touch_pointer_shadow);
        ImageView imageView3 = (ImageView) this.f6641c.findViewById(R.id.introductory_slide_quickphrases_image);
        ImageView imageView4 = (ImageView) this.f6641c.findViewById(R.id.introductory_slide_numeric_image);
        ImageView imageView5 = (ImageView) this.f6641c.findViewById(R.id.introductory_slide_keyboard_image);
        textView.setText(context.getString(R.string.onboarding_slide5_title));
        textView2.setText(context.getString(R.string.onboarding_slide5_text));
        View viewM7881a = m7881a(context);
        QuickPhrasesView quickPhrasesView = (QuickPhrasesView) viewM7881a.findViewById(R.id.quick_phrases_subpanel);
        NumericSubpanelKeyboardView numericSubpanelKeyboardView = (NumericSubpanelKeyboardView) viewM7881a.findViewById(R.id.numeric_subpanel);
        KeyboardView keyboardView = (KeyboardView) viewM7881a.findViewById(R.id.keyboard_view);
        c1081c.m7566b(quickPhrasesView);
        c1079a.m7554b(numericSubpanelKeyboardView);
        keyboardView.setKeyboard(KeyboardSwitcher.getInstance().m6836n());
        m7882a(quickPhrasesView, imageView3, context);
        m7882a(numericSubpanelKeyboardView, imageView4, context);
        m7882a(keyboardView, imageView5, context);
        int i = context.getResources().getDisplayMetrics().widthPixels;
        this.f6640b = new a(imageView5, i);
        this.f6639a = new c(imageView, imageView2, i);
    }

    /* JADX INFO: renamed from: a */
    public void m7883a() {
        this.f6640b.m7888b();
        this.f6639a.m7888b();
    }

    /* JADX INFO: renamed from: b */
    public void m7884b() {
        this.f6640b.mo7886a();
        this.f6639a.mo7886a();
    }

    /* JADX INFO: renamed from: c */
    public View m7885c() {
        return this.f6641c;
    }

    @SuppressLint({"InflateParams"})
    /* JADX INFO: renamed from: a */
    private View m7881a(Context context) {
        return LayoutInflater.from(new ContextThemeWrapper(context.getApplicationContext(), KeyboardTheme.m7466a(PreferenceManager.getDefaultSharedPreferences(context)).mStyleId)).inflate(R.layout.mock_input_view, (ViewGroup) null);
    }

    /* JADX INFO: renamed from: a */
    private void m7882a(View view, ImageView imageView, Context context) {
        view.measure(0, 0);
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        view.draw(new Canvas(bitmapCreateBitmap));
        imageView.setImageDrawable(new BitmapDrawable(context.getResources(), bitmapCreateBitmap));
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.tutorial.onboarding.a$a */
    private class a extends b {
        public a(View view, int i) {
            super(view);
            int i2 = i / 2;
            float f = i2;
            this.f6645c[0] = m7887a(0.0f, f);
            this.f6645c[1] = m7887a(f, 0.0f);
            float f2 = -i2;
            this.f6645c[2] = m7887a(0.0f, f2);
            this.f6645c[3] = m7887a(f2, 0.0f);
        }

        @Override // com.blackberry.inputmethod.tutorial.onboarding.C1111a.b
        /* JADX INFO: renamed from: a */
        public void mo7886a() {
            super.mo7886a();
            this.f6644b.setTranslationX(0.0f);
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.tutorial.onboarding.a$c */
    private class c extends b {

        /* JADX INFO: renamed from: f */
        private View f6649f;

        /* JADX INFO: renamed from: g */
        private int f6650g;

        /* JADX INFO: renamed from: h */
        private int f6651h;

        public c(View view, View view2, int i) {
            super(view);
            this.f6650g = i / 16;
            this.f6651h = i - (i / 3);
            ValueAnimator valueAnimatorA = m7887a(this.f6650g, this.f6651h);
            ValueAnimator valueAnimatorA2 = m7887a(this.f6651h, this.f6650g);
            this.f6649f = view2;
            this.f6645c[0] = valueAnimatorA;
            this.f6645c[1] = valueAnimatorA2;
            this.f6645c[2] = valueAnimatorA2;
            this.f6645c[3] = valueAnimatorA;
        }

        @Override // com.blackberry.inputmethod.tutorial.onboarding.C1111a.b
        /* JADX INFO: renamed from: a */
        public void mo7886a() {
            super.mo7886a();
            this.f6644b.setVisibility(8);
            this.f6649f.setVisibility(8);
        }

        @Override // com.blackberry.inputmethod.tutorial.onboarding.C1111a.b, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            this.f6644b.setVisibility(0);
            switch (this.f6646d) {
                case 0:
                case 3:
                    this.f6649f.setTranslationX(this.f6650g);
                    this.f6649f.setScaleX(1.0f);
                    break;
                case 1:
                case 2:
                    this.f6649f.setTranslationX(this.f6651h);
                    this.f6649f.setScaleX(-1.0f);
                    break;
            }
            this.f6649f.setVisibility(0);
            this.f6649f.getLayoutParams().width = 0;
            this.f6649f.requestLayout();
        }

        @Override // com.blackberry.inputmethod.tutorial.onboarding.C1111a.b, android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            super.onAnimationUpdate(valueAnimator);
            int iFloatValue = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
            int width = this.f6644b.getWidth() / 2;
            ViewGroup.LayoutParams layoutParams = this.f6649f.getLayoutParams();
            switch (this.f6646d) {
                case 0:
                case 3:
                    layoutParams.width = (iFloatValue - this.f6650g) + width;
                    break;
                case 1:
                case 2:
                    layoutParams.width = (this.f6651h - iFloatValue) - width;
                    this.f6649f.setTranslationX(iFloatValue + width);
                    break;
            }
            this.f6649f.requestLayout();
        }

        @Override // com.blackberry.inputmethod.tutorial.onboarding.C1111a.b, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            this.f6644b.setVisibility(8);
            this.f6649f.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.tutorial.onboarding.a$b */
    private abstract class b implements Animator.AnimatorListener, ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: b */
        protected View f6644b;

        /* JADX INFO: renamed from: d */
        protected int f6646d;

        /* JADX INFO: renamed from: c */
        protected ValueAnimator[] f6645c = new ValueAnimator[4];

        /* JADX INFO: renamed from: a */
        private DecelerateInterpolator f6643a = new DecelerateInterpolator(2.0f);

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        protected b(View view) {
            this.f6644b = view;
        }

        /* JADX INFO: renamed from: a */
        protected ValueAnimator m7887a(float f, float f2) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
            valueAnimatorOfFloat.setInterpolator(this.f6643a);
            valueAnimatorOfFloat.setDuration(1000L);
            valueAnimatorOfFloat.addUpdateListener(this);
            valueAnimatorOfFloat.addListener(this);
            return valueAnimatorOfFloat;
        }

        /* JADX INFO: renamed from: b */
        public void m7888b() {
            this.f6645c[0].setStartDelay(1000L);
            this.f6645c[0].start();
        }

        /* JADX INFO: renamed from: a */
        public void mo7886a() {
            for (ValueAnimator valueAnimator : this.f6645c) {
                valueAnimator.cancel();
            }
            this.f6646d = 0;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f6644b.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            int i = this.f6646d;
            if (i == -1) {
                return;
            }
            this.f6646d = i + 1;
            if (this.f6646d >= 4) {
                this.f6646d = 0;
            }
            this.f6645c[this.f6646d].setStartDelay(1000L);
            this.f6645c[this.f6646d].start();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f6646d = -1;
        }
    }
}
