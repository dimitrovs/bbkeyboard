package com.blackberry.inputmethod.keyboard.slideboard;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.preference.PreferenceManager;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.blackberry.inputmethod.core.BlackBerryIME;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.settings.SettingsValues;
import com.blackberry.inputmethod.core.utils.ResourceUtils;
import com.blackberry.inputmethod.keyboard.Keyboard;
import com.blackberry.inputmethod.keyboard.KeyboardSwitcher;
import com.blackberry.inputmethod.keyboard.KeyboardTheme;
import com.blackberry.inputmethod.keyboard.MainKeyboardView;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.slideboard.e */
/* JADX INFO: loaded from: classes.dex */
public class C1083e implements Settings.a, InterfaceC1082d.a {

    /* JADX INFO: renamed from: a */
    private final Context f6426a;

    /* JADX INFO: renamed from: b */
    private final BlackBerryIME f6427b;

    /* JADX INFO: renamed from: d */
    private C1081c f6429d;

    /* JADX INFO: renamed from: e */
    private C1079a f6430e;

    /* JADX INFO: renamed from: f */
    private ImageView mSubpanelDividerVertical;

    /* JADX INFO: renamed from: g */
    private InterfaceC1082d f6432g;

    /* JADX INFO: renamed from: h */
    private InterfaceC1082d f6433h;

    /* JADX INFO: renamed from: i */
    private FrameLayout mKeyboardFrame;

    /* JADX INFO: renamed from: j */
    private NumericSubpanelKeyboardView f6435j;

    /* JADX INFO: renamed from: k */
    private QuickPhrasesView f6436k;

    /* JADX INFO: renamed from: l */
    private int f6437l;

    /* JADX INFO: renamed from: m */
    private int f6438m;

    /* JADX INFO: renamed from: n */
    private float f6439n = 0.0f;

    /* JADX INFO: renamed from: c */
    private final KeyboardSwitcher f6428c = KeyboardSwitcher.getInstance();

    public C1083e(Context context, View view, BlackBerryIME blackBerryIME) {
        this.f6426a = new ContextThemeWrapper(context, KeyboardTheme.m7466a(PreferenceManager.getDefaultSharedPreferences(context)).mStyleId);
        this.f6427b = blackBerryIME;
        this.f6429d = this.f6427b.m4110ay();
        this.f6430e = this.f6427b.m4111az();
        Settings.getInstance().m5047a(this);
        m7576a(view);
    }

    /* JADX INFO: renamed from: a */
    public void m7576a(View view) {
        this.mSubpanelDividerVertical = (ImageView) view.findViewById(R.id.subpanel_divider_vertical);
        this.mKeyboardFrame = (FrameLayout) view.findViewById(R.id.keyboard_frame);
        this.f6437l = ResourceUtils.m5585a(this.f6426a.getResources());
        this.f6438m = this.f6437l / 2;
    }

    /* JADX INFO: renamed from: b */
    public void m7579b() {
        Settings.getInstance().m5049b(this);
        InterfaceC1082d interfaceC1082d = this.f6432g;
        if (interfaceC1082d != null) {
            interfaceC1082d.setListener(null);
            this.f6432g = null;
        }
        InterfaceC1082d interfaceC1082d2 = this.f6433h;
        if (interfaceC1082d2 != null) {
            interfaceC1082d2.setListener(null);
            this.f6433h = null;
        }
        this.f6435j = null;
        this.f6436k = null;
    }

    /* JADX INFO: renamed from: a */
    public void m7577a(Keyboard keyboard) {
        if (keyboard != null && keyboard.m6599a()) {
            InterfaceC1082d interfaceC1082d = this.f6432g;
            if (interfaceC1082d == null || interfaceC1082d.mo7542a()) {
                return;
            }
            m7574a(0.0f, false);
            return;
        }
        m7575a(0.0f, true, true, true);
    }

    @Override // com.blackberry.inputmethod.core.settings.Settings.a
    /* JADX INFO: renamed from: a */
    public void mo4062a(SettingsValues settingsValues) {
        m7572b(settingsValues);
        m7574a(this.f6439n, false);
        this.f6429d.m7563a(settingsValues);
        this.f6430e.m7552a(settingsValues);
    }

    /* JADX INFO: renamed from: b */
    private void m7572b(SettingsValues settingsValues) {
        if (settingsValues.mKeypressVibrationDuration == 0) {
            this.f6432g = this.f6435j;
            this.f6433h = this.f6436k;
        } else {
            this.f6433h = this.f6435j;
            this.f6432g = this.f6436k;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m7578a(InterfaceC1082d interfaceC1082d) {
        if (interfaceC1082d instanceof NumericSubpanelKeyboardView) {
            this.f6435j = (NumericSubpanelKeyboardView) interfaceC1082d;
            this.f6435j.setGestureDetector(this.f6427b.m4073aA());
            this.f6430e.m7553a(this.f6435j);
        } else if (interfaceC1082d instanceof QuickPhrasesView) {
            this.f6436k = (QuickPhrasesView) interfaceC1082d;
            this.f6429d.m7564a(this.f6436k);
        }
        this.mKeyboardFrame.addView((View) interfaceC1082d, 0);
        interfaceC1082d.setListener(this);
        m7572b(Settings.getInstance().getCurrent());
    }

    /* JADX INFO: renamed from: c */
    public void m7580c() {
        InterfaceC1082d interfaceC1082d = this.f6432g;
        if (interfaceC1082d != null) {
            interfaceC1082d.mo7543b();
        }
        InterfaceC1082d interfaceC1082d2 = this.f6433h;
        if (interfaceC1082d2 != null) {
            interfaceC1082d2.mo7543b();
        }
        ImageView imageView = this.mSubpanelDividerVertical;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m7581d() {
        InterfaceC1082d interfaceC1082d = this.f6432g;
        if (interfaceC1082d != null) {
            interfaceC1082d.mo7545c();
        }
        InterfaceC1082d interfaceC1082d2 = this.f6433h;
        if (interfaceC1082d2 != null) {
            interfaceC1082d2.mo7545c();
        }
        this.mSubpanelDividerVertical.setMaxWidth(this.f6438m);
        this.mSubpanelDividerVertical.setMinimumWidth(this.f6438m);
    }

    /* JADX INFO: renamed from: e */
    public boolean m7582e() {
        InterfaceC1082d interfaceC1082d = this.f6432g;
        if (interfaceC1082d != null && interfaceC1082d.mo7542a()) {
            return true;
        }
        InterfaceC1082d interfaceC1082d2 = this.f6433h;
        return interfaceC1082d2 != null && interfaceC1082d2.mo7542a();
    }

    /* JADX INFO: renamed from: f */
    public void m7583f() {
        int i = this.f6437l / 4;
        float f = this.f6439n;
        float f2 = i;
        if (f < f2 && f > (-i)) {
            m7574a(0.0f, true);
            return;
        }
        float f3 = this.f6439n;
        if (f3 >= f2) {
            m7574a(this.f6438m, true);
        } else if (f3 <= (-i)) {
            m7574a(-this.f6438m, true);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m7574a(float f, boolean z) {
        m7575a(f, z, false, false);
    }

    /* JADX INFO: renamed from: a */
    public void m7575a(float f, boolean z, boolean z2, boolean z3) {
        int i = this.f6438m;
        if (f > i || f < (-i) || f == this.f6439n) {
            return;
        }
        MainKeyboardView mainKeyboardView = this.f6428c.getMainKeyboardView();
        if (z2 || (mainKeyboardView.getKeyboard() != null && mainKeyboardView.getKeyboard().m6599a())) {
            if (this.f6439n == 0.0f && f != 0.0f) {
                this.f6427b.m4026E();
                // Not in the original app: phrases from the language model, if that engine is in use.
                this.f6429d.onSlideStarted();
            }
            this.f6439n = f;
            if (this.f6439n == (-this.f6438m)) {
                this.f6427b.m4031J().m6164a(this.f6433h.getSlideBoardType(), "right");
                KeyboardSwitcher.getInstance().m6838p().m7057n();
            }
            if (this.f6439n == this.f6438m) {
                this.f6427b.m4031J().m6164a(this.f6432g.getSlideBoardType(), "left");
                KeyboardSwitcher.getInstance().m6838p().m7057n();
            }
            if (this.f6439n == 0.0f) {
                KeyboardSwitcher.getInstance().m6838p().m7057n();
            }
            if (!z) {
                mainKeyboardView.setTranslationX(f);
                if (this.f6432g != null) {
                    if (Settings.getInstance().getCurrent().mAutoCorrectEnabled) {
                        this.f6432g.setXTranslation(0.0f);
                    } else {
                        this.f6432g.setXTranslation(f - this.f6432g.getSlideBoardWidth());
                    }
                }
                if (this.f6433h != null) {
                    if (Settings.getInstance().getCurrent().mAutoCorrectEnabled) {
                        this.f6433h.setXTranslation(this.f6437l / 2.0f);
                    } else {
                        this.f6433h.setXTranslation(this.f6437l + f);
                    }
                }
                if (f < 0.0f) {
                    this.mSubpanelDividerVertical.setVisibility(0);
                    this.mSubpanelDividerVertical.setScaleX(1.0f);
                    this.mSubpanelDividerVertical.setTranslationX(f + this.f6437l);
                    return;
                } else {
                    if (f > 0.0f) {
                        this.mSubpanelDividerVertical.setVisibility(0);
                        this.mSubpanelDividerVertical.setScaleX(-1.0f);
                        ImageView imageView = this.mSubpanelDividerVertical;
                        imageView.setTranslationX(f - imageView.getWidth());
                        return;
                    }
                    this.mSubpanelDividerVertical.setVisibility(8);
                    return;
                }
            }
            new a(this.f6432g, mainKeyboardView, this.f6433h, f, this.f6432g.getSlideBoardWidth(), this.f6437l, z3).m7585a();
        }
    }

    /* JADX INFO: renamed from: g */
    public float m7584g() {
        return this.f6439n;
    }

    @Override // com.blackberry.inputmethod.keyboard.slideboard.InterfaceC1082d.a
    /* JADX INFO: renamed from: a */
    public void mo7569a() {
        m7574a(0.0f, true);
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.slideboard.e$a */
    private class a implements Animator.AnimatorListener, ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: b */
        private ValueAnimator f6441b;

        /* JADX INFO: renamed from: c */
        private View f6442c;

        /* JADX INFO: renamed from: d */
        private InterfaceC1082d f6443d;

        /* JADX INFO: renamed from: e */
        private InterfaceC1082d f6444e;

        /* JADX INFO: renamed from: f */
        private DecelerateInterpolator f6445f = new DecelerateInterpolator(2.0f);

        /* JADX INFO: renamed from: g */
        private int f6446g;

        /* JADX INFO: renamed from: h */
        private int f6447h;

        /* JADX INFO: renamed from: i */
        private float f6448i;

        /* JADX INFO: renamed from: j */
        private boolean f6449j;

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        a(InterfaceC1082d interfaceC1082d, View view, InterfaceC1082d interfaceC1082d2, float f, int i, int i2, boolean z) {
            this.f6444e = interfaceC1082d;
            this.f6442c = view;
            this.f6443d = interfaceC1082d2;
            this.f6448i = f;
            this.f6446g = i;
            this.f6447h = i2;
            this.f6449j = z;
        }

        /* JADX INFO: renamed from: a */
        void m7585a() {
            this.f6441b = ValueAnimator.ofFloat(this.f6442c.getTranslationX(), this.f6448i);
            this.f6441b.setInterpolator(this.f6445f);
            this.f6441b.setDuration(C1083e.this.f6426a.getResources().getInteger(R.integer.config_slideboard_snap_animation));
            this.f6441b.addUpdateListener(this);
            this.f6441b.addListener(this);
            this.f6441b.start();
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            this.f6442c.setTranslationX(fFloatValue);
            if (this.f6444e != null) {
                if (Settings.getInstance().getCurrent().mAutoCorrectEnabled) {
                    this.f6444e.setXTranslation(0.0f);
                } else {
                    this.f6444e.setXTranslation(fFloatValue - this.f6446g);
                }
            }
            if (this.f6443d != null) {
                if (Settings.getInstance().getCurrent().mAutoCorrectEnabled) {
                    this.f6443d.setXTranslation(this.f6447h / 2.0f);
                } else {
                    this.f6443d.setXTranslation(this.f6447h + fFloatValue);
                }
            }
            if (fFloatValue < 0.0f) {
                C1083e.this.mSubpanelDividerVertical.setScaleX(1.0f);
                C1083e.this.mSubpanelDividerVertical.setTranslationX(fFloatValue + this.f6447h);
            } else if (fFloatValue > 0.0f) {
                C1083e.this.mSubpanelDividerVertical.setScaleX(-1.0f);
                C1083e.this.mSubpanelDividerVertical.setTranslationX(fFloatValue - C1083e.this.mSubpanelDividerVertical.getWidth());
            } else {
                C1083e.this.mSubpanelDividerVertical.setVisibility(8);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f6449j) {
                C1083e.this.m7580c();
            }
            if (this.f6448i == 0.0f) {
                C1083e.this.f6427b.m4027F();
            }
        }
    }
}
