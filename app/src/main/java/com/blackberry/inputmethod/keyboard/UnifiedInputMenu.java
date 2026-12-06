package com.blackberry.inputmethod.keyboard;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.util.Log;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import com.blackberry.inputmethod.core.DraggableFocusLinearLayout;
import com.blackberry.inputmethod.core.inputlogic.C0678e;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.core.utils.C0863ad;
import com.blackberry.keyboard.R;
import java.util.HashMap;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.s */
/* JADX INFO: loaded from: classes.dex */
public class UnifiedInputMenu implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a */
    private final Context f6362a;

    /* JADX INFO: renamed from: b */
    private KeyboardActionListener f6363b;

    /* JADX INFO: renamed from: c */
    private final ViewGroup f6364c;

    /* JADX INFO: renamed from: d */
    private final DraggableFocusLinearLayout mUimButtons;

    /* JADX INFO: renamed from: e */
    private final View mActiveEdgeView;

    /* JADX INFO: renamed from: f */
    private final Region f6367f;

    /* JADX INFO: renamed from: g */
    private final HashMap<Integer, b> f6368g;

    /* JADX INFO: renamed from: h */
    private final View.OnClickListener f6369h;

    /* JADX INFO: renamed from: i */
    private e f6370i;

    /* JADX INFO: renamed from: j */
    private g f6371j;

    /* JADX INFO: renamed from: k */
    private c f6372k;

    /* JADX INFO: renamed from: l */
    private final c f6373l;

    /* JADX INFO: renamed from: m */
    private final f f6374m;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.s$c */
    private interface c {
        /* JADX INFO: renamed from: a */
        void mo7538a(int i);
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.s$g */
    private enum g {
        NONE,
        SHOW,
        HIDE
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.s$e */
    private enum e {
        STATIONARY("|"),
        INWARD(">"),
        OUTWARD("<");


        /* JADX INFO: renamed from: d */
        private String f6389d;

        e(String str) {
            this.f6389d = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f6389d;
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.s$f */
    private static class f implements c {
        @Override // com.blackberry.inputmethod.keyboard.UnifiedInputMenu.c
        /* JADX INFO: renamed from: a */
        public void mo7538a(int i) {
        }

        private f() {
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.s$b */
    private static class b {

        /* JADX INFO: renamed from: a */
        public View.OnClickListener f6382a;

        /* JADX INFO: renamed from: b */
        public int f6383b;

        public b(View.OnClickListener onClickListener, int i) {
            this.f6382a = onClickListener;
            this.f6383b = i;
        }
    }

    public UnifiedInputMenu(Context context, KeyboardActionListener keyboardActionListener, ViewGroup viewGroup) {
        if (context == null || keyboardActionListener == null || viewGroup == null) {
            throw new IllegalArgumentException("Invalid null argument");
        }
        this.f6370i = e.STATIONARY;
        this.f6371j = g.NONE;
        this.f6373l = new d();
        this.f6374m = new f();
        this.f6372k = this.f6374m;
        this.f6362a = context.getApplicationContext();
        this.f6363b = keyboardActionListener;
        this.f6364c = viewGroup;
        ViewGroup viewGroup2 = this.f6364c;
        if (viewGroup2 == null) {
            throw new IllegalArgumentException("Invalid null UIM root");
        }
        viewGroup2.addOnLayoutChangeListener(new h());
        this.mUimButtons = (DraggableFocusLinearLayout) viewGroup.findViewById(R.id.uim_buttons);
        DraggableFocusLinearLayout draggableFocusLinearLayout = this.mUimButtons;
        if (draggableFocusLinearLayout == null) {
            throw new IllegalStateException("Unable to find uim_buttons in UIM");
        }
        draggableFocusLinearLayout.setFocusMoveDelayProvider(new DraggableFocusLinearLayout.InterfaceC0655a() { // from class: com.blackberry.inputmethod.keyboard.s.1
            @Override // com.blackberry.inputmethod.core.DraggableFocusLinearLayout.InterfaceC0655a
            /* JADX INFO: renamed from: a */
            public int mo4207a() {
                if (UnifiedInputMenu.this.m7533c()) {
                    return 0;
                }
                return Settings.getInstance().getCurrent().f4118ba;
            }
        });
        ViewGroup viewGroup3 = (ViewGroup) viewGroup.findViewById(R.id.active_edge);
        if (viewGroup3 == null) {
            throw new IllegalStateException("Unable to find active_edge in UIM");
        }
        viewGroup3.setOnTouchListener(new a());
        this.mActiveEdgeView = viewGroup.findViewById(R.id.active_edge_view);
        this.mActiveEdgeView.setOnTouchListener(new View.OnTouchListener() { // from class: com.blackberry.inputmethod.keyboard.s.2
            @Override // android.view.View.OnTouchListener
            @SuppressLint({"ClickableViewAccessibility"})
            public boolean onTouch(View view, MotionEvent motionEvent) {
                Log.d("UnifiedInputMenu", "onTouch: acitveEdgeView: " + MotionEvent.actionToString(motionEvent.getAction()) + ", x " + motionEvent.getX() + ", y " + motionEvent.getY());
                return false;
            }
        });
        this.f6368g = new HashMap<>();
        View.OnClickListener onClickListenerM7507a = m7507a("show emojis", -11);
        this.f6368g.put(Integer.valueOf(R.id.uim_button_emoji), new b(onClickListenerM7507a, R.drawable.ic_uim_emoji_enabled_24dp));
        this.f6369h = m7507a("show alpha keyboard", -14);
        m7510a(this.mUimButtons, R.id.uim_button_settings, "show settings", -26);
        m7509a(this.mUimButtons, R.id.uim_button_emoji, onClickListenerM7507a);
        m7510a(this.mUimButtons, R.id.uim_button_paste, "clipboard", -25);
        m7510a(this.mUimButtons, R.id.uim_button_voice, "show voice dictation", -27);
        this.f6367f = new Region();
    }

    /* JADX INFO: renamed from: a */
    public void m7529a() {
        this.f6363b = null;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m7520b() {
        return Settings.getInstance().getCurrent().mUimUseScreenEdgeMenu;
    }

    /* JADX INFO: renamed from: g */
    private static boolean m7524g() {
        return Settings.getInstance().getCurrent().mUimExtendActiveEdgeAboveKeyboard;
    }

    /* JADX INFO: renamed from: b */
    private ImageButton m7517b(int i) {
        return (ImageButton) this.mUimButtons.findViewById(i);
    }

    /* JADX INFO: renamed from: a */
    private View.OnClickListener m7507a(final String str, final int i) {
        return new View.OnClickListener() { // from class: com.blackberry.inputmethod.keyboard.s.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Log.i("UnifiedInputMenu", "onClick: " + str);
                if (!UnifiedInputMenu.this.m7528k()) {
                    Log.i("UnifiedInputMenu", "Either window not shown enough or UIM is hiding. Ignoring click");
                    UnifiedInputMenu.this.m7535e();
                } else {
                    UnifiedInputMenu.this.f6363b.mo4052a(i, -1, -1, System.currentTimeMillis(), false);
                }
            }
        };
    }

    /* JADX INFO: renamed from: a */
    private void m7510a(View view, int i, String str, int i2) {
        View viewFindViewById = view.findViewById(i);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(m7507a(str, i2));
        }
    }

    /* JADX INFO: renamed from: a */
    private void m7509a(View view, int i, View.OnClickListener onClickListener) {
        View viewFindViewById = view.findViewById(i);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m7512a(e eVar) {
        this.f6370i = eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public e m7525h() {
        return this.f6370i;
    }

    /* JADX INFO: renamed from: a */
    private void m7511a(ImageButton imageButton, boolean z, boolean z2) {
        imageButton.setEnabled(z);
        if (z2) {
            imageButton.setClickable(z);
        } else {
            imageButton.setClickable(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m7519b(boolean z) {
        C0678e c0678eM4539a = C0678e.m4539a();
        m7511a(m7517b(R.id.uim_button_settings), c0678eM4539a.m4548d(), z);
        m7511a(m7517b(R.id.uim_button_paste), c0678eM4539a.m4549f(), z);
        m7511a(m7517b(R.id.uim_button_emoji), c0678eM4539a.m4550g(), z);
        m7511a(m7517b(R.id.uim_button_voice), C0678e.m4542b(), z);
    }

    /* JADX INFO: renamed from: a */
    public void m7531a(Keyboard keyboard) {
        if (C0861ab.m5529a("UnifiedInputMenu", 3)) {
            Log.d("UnifiedInputMenu", "newKeyboardLayoutLoaded: w " + this.f6364c.getWidth() + ", h " + this.f6364c.getHeight());
        }
        int i = 8;
        if (m7520b() && !C0863ad.m5546b(this.f6362a)) {
            i = 0;
            m7535e();
            this.mActiveEdgeView.setAlpha(Settings.getInstance().getCurrent().f4088aX);
            this.mActiveEdgeView.setLayoutParams(new LinearLayout.LayoutParams(Settings.getInstance().getCurrent().f4089aY, (m7524g() || keyboard == null) ? -1 : keyboard.f5308d));
            m7508a(R.id.uim_button_emoji, KeyboardSwitcher.getInstance().m6786P());
        }
        this.f6364c.setVisibility(i);
    }

    /* JADX INFO: renamed from: a */
    private void m7508a(int i, boolean z) {
        ImageButton imageButton = (ImageButton) this.mUimButtons.findViewById(i);
        b bVar = this.f6368g.get(Integer.valueOf(i));
        imageButton.setOnClickListener(z ? this.f6369h : bVar.f6382a);
        imageButton.setImageDrawable(this.f6362a.getResources().getDrawable(z ? R.drawable.ic_uim_keyboard_enabled_24dp : bVar.f6383b));
    }

    /* JADX INFO: renamed from: i */
    private boolean m7526i() {
        float width = this.mUimButtons.getWidth();
        return this.mUimButtons.getX() >= (-(width - (Settings.getInstance().getCurrent().f4090aZ * width)));
    }

    /* JADX INFO: renamed from: j */
    private boolean m7527j() {
        return this.f6370i != e.OUTWARD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public boolean m7528k() {
        return m7526i() && m7527j();
    }

    /* JADX INFO: renamed from: c */
    public boolean m7533c() {
        return this.mUimButtons.getX() >= 0.0f;
    }

    /* JADX INFO: renamed from: d */
    public final Region m7534d() {
        if (m7520b() && (m7524g() || m7533c())) {
            int y = (int) this.f6364c.getY();
            int width = m7533c() ? this.mUimButtons.getWidth() : this.mActiveEdgeView.getWidth();
            this.f6367f.set(0, y, width, this.f6364c.getHeight() + y);
            if (C0861ab.m5529a("UnifiedInputMenu", 3)) {
                Log.d("UnifiedInputMenu", "getRegion: l 0, t " + y + ", r " + width + ", b " + (y + this.f6364c.getHeight()));
            }
        } else {
            this.f6367f.set(0, 0, 0, 0);
        }
        return this.f6367f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f6371j = g.NONE;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f6371j = g.NONE;
    }

    /* JADX INFO: renamed from: a */
    private void m7515a(boolean z, boolean z2) {
        float f2;
        boolean z3 = true;
        if (z2 && ((!z || this.f6371j == g.SHOW) && (z || this.f6371j == g.HIDE))) {
            z3 = false;
        }
        if (z3) {
            if (C0861ab.m5529a("UnifiedInputMenu", 3)) {
                Log.d("UnifiedInputMenu", "setVisibility: show " + z + ", animate " + z2);
            }
            float width = this.mUimButtons.getWidth();
            float x = this.mUimButtons.getX();
            if (z && x < 0.0f) {
                m7519b(false);
                this.f6372k = this.f6373l;
                f2 = -x;
            } else if (z || x <= (-width)) {
                f2 = 0.0f;
            } else {
                f2 = -(width + Math.abs(x));
                this.f6372k = this.f6374m;
            }
            if (Math.abs(f2) > 0.0f) {
                this.f6371j = z ? g.SHOW : g.HIDE;
                Log.i("UnifiedInputMenu", "setVisibility: translateX " + f2);
                if (z2) {
                    ViewPropertyAnimator viewPropertyAnimatorAnimate = this.mUimButtons.animate();
                    DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
                    viewPropertyAnimatorAnimate.setListener(this);
                    viewPropertyAnimatorAnimate.setInterpolator(decelerateInterpolator);
                    viewPropertyAnimatorAnimate.translationXBy(f2);
                    viewPropertyAnimatorAnimate.setDuration(250L);
                    viewPropertyAnimatorAnimate.start();
                    return;
                }
                this.mUimButtons.setTranslationX(f2);
                this.f6371j = g.NONE;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m7532a(boolean z) {
        if (C0861ab.m5529a("UnifiedInputMenu", 3)) {
            Log.d("UnifiedInputMenu", "hide: animateTransition " + z);
        }
        m7515a(false, z);
    }

    /* JADX INFO: renamed from: e */
    public void m7535e() {
        Log.d("UnifiedInputMenu", "hide");
        m7515a(false, true);
    }

    /* JADX INFO: renamed from: f */
    public void m7536f() {
        Log.d("UnifiedInputMenu", "show");
        if (m7533c()) {
            Log.i("UnifiedInputMenu", "show: already shown. ignoring call");
        } else {
            m7515a(true, true);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m7530a(int i) {
        this.f6372k.mo7538a(i);
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.s$d */
    private class d implements c {
        private d() {
        }

        @Override // com.blackberry.inputmethod.keyboard.UnifiedInputMenu.c
        /* JADX INFO: renamed from: a */
        public void mo7538a(int i) {
            if (UnifiedInputMenu.this.f6364c.getVisibility() != 0 || i == -23) {
                return;
            }
            UnifiedInputMenu.this.m7535e();
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.s$a */
    private class a implements View.OnTouchListener {

        /* JADX INFO: renamed from: b */
        private float f6381b;

        private a() {
        }

        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouch(View view, MotionEvent motionEvent) {
            float x;
            if (motionEvent.getAction() == 0) {
                this.f6381b = motionEvent.getX();
                UnifiedInputMenu.this.m7519b(true);
            }
            float x2 = motionEvent.getX() - this.f6381b;
            this.f6381b = motionEvent.getX();
            float width = UnifiedInputMenu.this.mUimButtons.getWidth();
            if (motionEvent.getX() <= width) {
                x = motionEvent.getX() - width;
            } else {
                x = UnifiedInputMenu.this.mUimButtons.getX() < 0.0f ? 0.0f : Float.MAX_VALUE;
            }
            if (x != Float.MAX_VALUE) {
                UnifiedInputMenu.this.mUimButtons.setX(x);
            }
            if (motionEvent.getAction() == 2) {
                UnifiedInputMenu.this.m7512a(m7537a(x2));
            }
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.setLocation(0.0f, motionEvent.getY());
            if (C0861ab.m5529a("UnifiedInputMenu", 3)) {
                Log.d("UnifiedInputMenu", "onTouch: active edge: " + UnifiedInputMenu.this.m7525h() + " " + MotionEvent.actionToString(motionEventObtain.getAction()) + ", x " + motionEvent.getX() + ", y " + motionEvent.getY() + ", x' " + motionEventObtain.getX() + ", y' " + motionEventObtain.getY());
            }
            if (!UnifiedInputMenu.this.mUimButtons.dispatchTouchEvent(motionEventObtain) && motionEvent.getAction() == 1) {
                C0861ab.m5530b("UnifiedInputMenu", "onTouch: active edge: no element selected");
                UnifiedInputMenu.this.m7535e();
                UnifiedInputMenu.this.m7512a(e.STATIONARY);
            }
            return true;
        }

        /* JADX INFO: renamed from: a */
        private e m7537a(float f) {
            if (f > 0.0f) {
                return e.INWARD;
            }
            if (f < 0.0f) {
                return e.OUTWARD;
            }
            return e.STATIONARY;
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.s$h */
    private class h implements View.OnLayoutChangeListener {
        private h() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (C0861ab.m5529a("UnifiedInputMenu", 3)) {
                Log.d("UnifiedInputMenu", "onLayoutChange: l " + i + ", t " + i2 + ", r " + i3 + ", b " + i4 + ", ol " + i5 + ", ot " + i6 + ", or " + i7 + " ob " + i8);
                StringBuilder sb = new StringBuilder();
                sb.append("onLayoutChange: w ");
                sb.append(UnifiedInputMenu.this.f6364c.getWidth());
                sb.append(", h ");
                sb.append(UnifiedInputMenu.this.f6364c.getHeight());
                Log.d("UnifiedInputMenu", sb.toString());
            }
            if (i == i5 && i2 == i6 && i3 == i7 && i4 == i8) {
                return;
            }
            int childCount = UnifiedInputMenu.this.mUimButtons.getChildCount();
            if (C0861ab.m5529a("UnifiedInputMenu", 3)) {
                Log.d("UnifiedInputMenu", "onLayoutChange: root x " + UnifiedInputMenu.this.f6364c.getX() + ", y " + UnifiedInputMenu.this.f6364c.getY() + ", w " + UnifiedInputMenu.this.f6364c.getWidth() + ", h " + UnifiedInputMenu.this.f6364c.getHeight());
                Log.d("UnifiedInputMenu", "onLayoutChange: buttons group x " + UnifiedInputMenu.this.mUimButtons.getX() + ", y " + UnifiedInputMenu.this.mUimButtons.getY() + ", w " + UnifiedInputMenu.this.mUimButtons.getWidth() + ", h " + UnifiedInputMenu.this.mUimButtons.getHeight());
            }
            for (int index = 0; index < childCount; index++) {
                final int i9 = index;
                ViewGroup viewGroup = (ViewGroup) UnifiedInputMenu.this.mUimButtons.getChildAt(i9);
                if (C0861ab.m5529a("UnifiedInputMenu", 3)) {
                    Log.d("UnifiedInputMenu", "onLayoutChange: child " + i9 + ", x " + viewGroup.getX() + ", y " + viewGroup.getY() + ", w " + viewGroup.getWidth() + ", h " + viewGroup.getHeight());
                }
                if (viewGroup.getChildCount() != 1) {
                    throw new IllegalStateException("Invalid button layout more than one child: " + i9);
                }
                View childAt = viewGroup.getChildAt(0);
                if (i9 == 0) {
                    childAt.setPressed(true);
                    childAt.setPressed(false);
                }
                TouchDelegate touchDelegate = new TouchDelegate(new Rect((int) viewGroup.getX(), (int) viewGroup.getY(), ((int) viewGroup.getX()) + viewGroup.getWidth(), ((int) viewGroup.getY()) + viewGroup.getHeight()), childAt);
                if (C0861ab.m5529a("UnifiedInputMenu", 3)) {
                    Log.d("UnifiedInputMenu", "onLayoutChange:   button x " + childAt.getX() + ", y " + childAt.getY() + ", w " + childAt.getWidth() + ", h " + childAt.getHeight());
                }
                viewGroup.setTouchDelegate(touchDelegate);
                viewGroup.setOnTouchListener(new View.OnTouchListener() { // from class: com.blackberry.inputmethod.keyboard.s.h.1
                    @Override // android.view.View.OnTouchListener
                    @SuppressLint({"ClickableViewAccessibility"})
                    public boolean onTouch(View view2, MotionEvent motionEvent) {
                        if (!C0861ab.m5529a("UnifiedInputMenu", 3)) {
                            return false;
                        }
                        Log.d("UnifiedInputMenu", "onTouch: button layout: index " + i9);
                        return false;
                    }
                });
                childAt.setOnTouchListener(new View.OnTouchListener() { // from class: com.blackberry.inputmethod.keyboard.s.h.2
                    @Override // android.view.View.OnTouchListener
                    @SuppressLint({"ClickableViewAccessibility"})
                    public boolean onTouch(View view2, MotionEvent motionEvent) {
                        if (!C0861ab.m5529a("UnifiedInputMenu", 3)) {
                            return false;
                        }
                        Log.d("UnifiedInputMenu", "onTouch: button:  index " + i9 + ", " + MotionEvent.actionToString(motionEvent.getAction()) + ", x " + motionEvent.getX() + ", y " + motionEvent.getY());
                        return false;
                    }
                });
            }
            UnifiedInputMenu.this.f6364c.setOnTouchListener(new View.OnTouchListener() { // from class: com.blackberry.inputmethod.keyboard.s.h.3
                @Override // android.view.View.OnTouchListener
                @SuppressLint({"ClickableViewAccessibility"})
                public boolean onTouch(View view2, MotionEvent motionEvent) {
                    if (!C0861ab.m5529a("UnifiedInputMenu", 3)) {
                        return false;
                    }
                    Log.d("UnifiedInputMenu", "onTouch: root: " + MotionEvent.actionToString(motionEvent.getAction()) + ", x " + motionEvent.getX() + ", y " + motionEvent.getY());
                    return false;
                }
            });
            UnifiedInputMenu.this.m7532a(false);
        }
    }
}
