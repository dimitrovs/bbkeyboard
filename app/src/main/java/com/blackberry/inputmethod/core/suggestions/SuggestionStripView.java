package com.blackberry.inputmethod.core.suggestions;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.SystemClock;
import android.support.v4.view.ViewCompat;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.blackberry.inputmethod.accessibility.AccessibilityUtils;
import com.blackberry.inputmethod.core.AudioAndHapticFeedbackManager;
import com.blackberry.inputmethod.core.EnumC0690f;
import com.blackberry.inputmethod.core.SubtypeSwitcher;
import com.blackberry.inputmethod.core.SuggestedWords;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.utils.ImportantNoticeUtils;
import com.blackberry.inputmethod.keyboard.Keyboard;
import com.blackberry.inputmethod.keyboard.MainKeyboardView;
import com.blackberry.inputmethod.keyboard.MoreKeysPanel;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.inputmethod.tutorial.C1105m;
import com.blackberry.inputmethod.tutorial.C1112p;
import com.blackberry.inputmethod.tutorial.C1116t;
import com.blackberry.keyboard.C1123a;
import com.blackberry.keyboard.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class SuggestionStripView extends RelativeLayout implements View.OnClickListener, View.OnLongClickListener {

    /* JADX INFO: renamed from: b */
    private static final String f4296b = "SuggestionStripView";

    /* JADX INFO: renamed from: A */
    private int mOriginX;

    /* JADX INFO: renamed from: B */
    private int mOriginY;

    /* JADX INFO: renamed from: C */
    private final int mMoreSuggestionsModalTolerance;

    /* JADX INFO: renamed from: D */
    private boolean mNeedsToTransformTouchEventToHoverEvent;

    /* JADX INFO: renamed from: E */
    private boolean mIsDispatchingHoverEventToMoreSuggestions;

    /* JADX INFO: renamed from: F */
    private final GestureDetector mMoreSuggestionsSlidingDetector;

    /* JADX INFO: renamed from: G */
    private final GestureDetector.OnGestureListener mMoreSuggestionsSlidingListener;

    /* JADX INFO: renamed from: H */
    private long f4304H;

    /* JADX INFO: renamed from: a */
    MainKeyboardView f4305a;

    /* JADX INFO: renamed from: c */
    private final ViewGroup mSuggestionsStrip;

    /* JADX INFO: renamed from: d */
    private final ViewGroup mAddToDictionaryStrip;

    /* JADX INFO: renamed from: e */
    private final View mImportantNoticeStrip;

    /* JADX INFO: renamed from: f */
    private final View mMoreSuggestionsContainer;

    /* JADX INFO: renamed from: g */
    private final MoreSuggestionsView mMoreSuggestionsView;

    /* JADX INFO: renamed from: h */
    private final MoreSuggestions.a f4311h;

    /* JADX INFO: renamed from: i */
    private final ArrayList<TextView> mWordViews;

    /* JADX INFO: renamed from: j */
    private final ArrayList<TextView> mDebugInfoViews;

    /* JADX INFO: renamed from: k */
    private final ArrayList<View> mDividerViews;

    /* JADX INFO: renamed from: l */
    private InterfaceC0833a f4315l;

    /* JADX INFO: renamed from: m */
    private InterfaceC0835c f4316m;

    /* JADX INFO: renamed from: n */
    private boolean f4317n;

    /* JADX INFO: renamed from: o */
    private SuggestedWords mSuggestedWords;

    /* JADX INFO: renamed from: p */
    private int mStartIndexOfMoreSuggestions;

    /* JADX INFO: renamed from: q */
    private ImageButton mSuggestionsBackButton;

    /* JADX INFO: renamed from: r */
    private final SuggestionStripLayoutHelper mLayoutHelper;

    /* JADX INFO: renamed from: s */
    private final C0834b f4322s;

    /* JADX INFO: renamed from: t */
    private GestureDetector mGestureDetector;

    /* JADX INFO: renamed from: u */
    private C0838c f4324u;

    /* JADX INFO: renamed from: v */
    private C0940h f4325v;

    /* JADX INFO: renamed from: w */
    private final MoreSuggestionsView.AbstractC0827a f4326w;

    /* JADX INFO: renamed from: x */
    private final MoreKeysPanel.Controller mMoreSuggestionsController;

    /* JADX INFO: renamed from: y */
    private int mLastX;

    /* JADX INFO: renamed from: z */
    private int mLastY;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.suggestions.SuggestionStripView$a */
    public interface InterfaceC0833a {
        /* JADX INFO: renamed from: a */
        void mo4060a(SuggestedWords.SuggestedWordInfo suggestedWordInfo, EnumC0690f enumC0690f);

        /* JADX INFO: renamed from: a */
        void mo4064a(String str);

        /* JADX INFO: renamed from: k */
        void mo4136k();
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.suggestions.SuggestionStripView$c */
    public interface InterfaceC0835c {
        /* JADX INFO: renamed from: e */
        void mo4782e();

        /* JADX INFO: renamed from: g */
        void mo4784g();

        /* JADX INFO: renamed from: i */
        void mo4786i();
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return true;
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.suggestions.SuggestionStripView$b */
    private static class C0834b {

        /* JADX INFO: renamed from: a */
        private final View f4335a;

        /* JADX INFO: renamed from: b */
        private final View f4336b;

        /* JADX INFO: renamed from: c */
        private final View f4337c;

        /* JADX INFO: renamed from: d */
        private final View f4338d;

        /* JADX INFO: renamed from: e */
        private boolean f4339e = false;

        public C0834b(View view, ViewGroup viewGroup, ViewGroup viewGroup2, View view2) {
            this.f4335a = view;
            this.f4336b = viewGroup;
            this.f4337c = viewGroup2;
            this.f4338d = view2;
            m5329a();
        }

        /* JADX INFO: renamed from: a */
        public void m5330a(boolean z) {
            this.f4339e = z;
            ViewCompat.setLayoutDirection(this.f4335a, z ? 1 : 0);
            ViewCompat.setLayoutDirection(this.f4336b, z ? 1 : 0);
            ViewCompat.setLayoutDirection(this.f4337c, z ? 1 : 0);
            ViewCompat.setLayoutDirection(this.f4338d, z ? 1 : 0);
        }

        /* JADX INFO: renamed from: a */
        public void m5329a() {
            this.f4336b.setVisibility(0);
            this.f4337c.setVisibility(8);
            this.f4338d.setVisibility(8);
        }

        /* JADX INFO: renamed from: b */
        public void m5331b() {
            this.f4336b.setVisibility(8);
            this.f4337c.setVisibility(0);
            this.f4338d.setVisibility(8);
        }

        /* JADX INFO: renamed from: c */
        public void m5332c() {
            this.f4336b.setVisibility(8);
            this.f4337c.setVisibility(8);
            this.f4338d.setVisibility(0);
        }

        /* JADX INFO: renamed from: d */
        public boolean m5333d() {
            return this.f4337c.getVisibility() == 0;
        }

        /* JADX INFO: renamed from: e */
        public boolean m5334e() {
            return this.f4339e;
        }
    }

    public SuggestionStripView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.suggestionStripViewStyle);
    }

    public SuggestionStripView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mWordViews = new ArrayList<>();
        this.mDebugInfoViews = new ArrayList<>();
        this.mDividerViews = new ArrayList<>();
        this.f4317n = true;
        this.mSuggestedWords = SuggestedWords.EMPTY;
        this.f4326w = new MoreSuggestionsView.AbstractC0827a() { // from class: com.blackberry.inputmethod.core.suggestions.SuggestionStripView.3
            @Override // com.blackberry.inputmethod.core.suggestions.MoreSuggestionsView.AbstractC0827a
            /* JADX INFO: renamed from: a */
            public void mo5307a(SuggestedWords.SuggestedWordInfo suggestedWordInfo) {
                SuggestionStripView.this.f4315l.mo4060a(suggestedWordInfo, EnumC0690f.UNKNOWN);
                SuggestionStripView.this.m5324f();
            }

            @Override // com.blackberry.inputmethod.keyboard.KeyboardActionListener.a, com.blackberry.inputmethod.keyboard.KeyboardActionListener
            /* JADX INFO: renamed from: q */
            public void mo4142q() {
                SuggestionStripView.this.m5324f();
            }
        };
        this.mMoreSuggestionsController = new MoreKeysPanel.Controller() { // from class: com.blackberry.inputmethod.core.suggestions.SuggestionStripView.4
            @Override // com.blackberry.inputmethod.keyboard.MoreKeysPanel.Controller
            /* JADX INFO: renamed from: a */
            public void mo5326a() {
                SuggestionStripView.this.f4305a.mo5326a();
            }

            @Override // com.blackberry.inputmethod.keyboard.MoreKeysPanel.Controller
            /* JADX INFO: renamed from: a */
            public void onShowMoreKeysPanel(MoreKeysPanel moreKeysPanel) {
                SuggestionStripView.this.f4305a.onShowMoreKeysPanel(moreKeysPanel);
            }

            @Override // com.blackberry.inputmethod.keyboard.MoreKeysPanel.Controller
            /* JADX INFO: renamed from: b */
            public void mo5328b() {
                SuggestionStripView.this.m5324f();
            }
        };
        this.mMoreSuggestionsSlidingListener = new GestureDetector.SimpleOnGestureListener() { // from class: com.blackberry.inputmethod.core.suggestions.SuggestionStripView.5
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                float y = motionEvent2.getY() - motionEvent.getY();
                if (f2 <= 0.0f || y >= (-SuggestionStripView.this.getHeight()) / 2.0f) {
                    return false;
                }
                return SuggestionStripView.this.m5325g();
            }
        };
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        layoutInflaterFrom.inflate(R.layout.suggestions_strip, this);
        this.mSuggestionsStrip = (ViewGroup) findViewById(R.id.suggestions_strip_view);
        this.mAddToDictionaryStrip = (ViewGroup) findViewById(R.id.add_to_dictionary_strip);
        this.mImportantNoticeStrip = findViewById(R.id.important_notice_strip);
        this.f4322s = new C0834b(this, this.mSuggestionsStrip, this.mAddToDictionaryStrip, this.mImportantNoticeStrip);
        this.mSuggestionsBackButton = (ImageButton) findViewById(R.id.suggestions_back_button);
        this.mSuggestionsBackButton.setClickable(true);
        this.mSuggestionsBackButton.setOnClickListener(new View.OnClickListener() { // from class: com.blackberry.inputmethod.core.suggestions.SuggestionStripView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SuggestionStripView.this.f4316m.mo4782e();
            }
        });
        this.mSuggestionsBackButton.setContentDescription(getResources().getString(R.string.spoken_description_password_keeper_uim_hide));
        int iM4282g = SuggestedWords.m4282g();
        for (int i2 = 0; i2 < iM4282g; i2++) {
            TextView textView = new TextView(context, null, R.attr.suggestionWordStyle);
            textView.setOnClickListener(this);
            textView.setOnLongClickListener(this);
            this.mWordViews.add(textView);
            this.mDividerViews.add(layoutInflaterFrom.inflate(R.layout.suggestion_divider, (ViewGroup) null));
            TextView textView2 = new TextView(context, null, R.attr.suggestionWordStyle);
            textView2.setTextColor(-1);
            textView2.setTextSize(1, 6.0f);
            this.mDebugInfoViews.add(textView2);
        }
        this.mLayoutHelper = new SuggestionStripLayoutHelper(context, attributeSet, i, this.mWordViews, this.mDividerViews, this.mDebugInfoViews);
        this.mMoreSuggestionsContainer = layoutInflaterFrom.inflate(R.layout.more_suggestions, (ViewGroup) null);
        this.mMoreSuggestionsView = (MoreSuggestionsView) this.mMoreSuggestionsContainer.findViewById(R.id.more_suggestions_view);
        this.f4311h = new MoreSuggestions.a(context, this.mMoreSuggestionsView);
        this.mMoreSuggestionsModalTolerance = context.getResources().getDimensionPixelOffset(R.dimen.config_more_suggestions_modal_tolerance);
        this.mMoreSuggestionsSlidingDetector = new GestureDetector(context, this.mMoreSuggestionsSlidingListener);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1123a.a.Keyboard, i, R.style.SuggestionStripView);
        SubtypeSwitcher.getInstance();
        typedArrayObtainStyledAttributes.recycle();
        this.f4324u = new C0838c(context, attributeSet);
        this.f4325v = C0940h.m6146a(context.getApplicationContext());
    }

    /* JADX INFO: renamed from: a */
    public void m5314a(InterfaceC0833a interfaceC0833a, InterfaceC0835c interfaceC0835c, MainKeyboardView mainKeyboardView) {
        this.f4315l = interfaceC0833a;
        this.f4316m = interfaceC0835c;
        this.f4305a = mainKeyboardView;
    }

    /* JADX INFO: renamed from: a */
    public void m5317a(boolean z, boolean z2, boolean z3) {
        m5311i();
        this.f4317n = z3;
        setVisibility(z ? 0 : 8);
    }

    /* JADX INFO: renamed from: a */
    public void setSuggestions(SuggestedWords suggestedWords, boolean z) {
        m5322d();
        this.f4322s.m5330a(z);
        this.mSuggestedWords = suggestedWords;
        this.mStartIndexOfMoreSuggestions = this.mLayoutHelper.layoutAndReturnStartIndexOfMoreSuggestions(this.mSuggestedWords, this.mSuggestionsStrip, this);
        this.f4322s.m5329a();
    }

    /* JADX INFO: renamed from: a */
    public void m5313a(SuggestedWords suggestedWords, boolean z, boolean z2) {
        m5322d();
        this.f4322s.m5330a(z);
        this.mSuggestedWords = suggestedWords;
        this.mLayoutHelper.m5383a(this.mSuggestedWords, this.mSuggestionsStrip, this, z2);
        this.f4322s.m5329a();
    }

    public void setMoreSuggestionsHeight(int i) {
        this.mLayoutHelper.m5381a(i);
    }

    /* JADX INFO: renamed from: a */
    public boolean m5318a() {
        return this.f4322s.m5333d();
    }

    /* JADX INFO: renamed from: a */
    public void showAddToDictionaryHint(String str) {
        this.mLayoutHelper.layoutAddToDictionaryHint(str, this.mAddToDictionaryStrip);
        this.mAddToDictionaryStrip.setTag(str);
        this.mAddToDictionaryStrip.setOnClickListener(this);
        this.f4322s.m5331b();
    }

    /* JADX INFO: renamed from: b */
    public boolean m5320b() {
        if (!m5318a()) {
            return false;
        }
        m5322d();
        return true;
    }

    /* JADX INFO: renamed from: c */
    public boolean m5321c() {
        if (!ImportantNoticeUtils.m5760b(getContext()) || getWidth() <= 0) {
            return false;
        }
        String strM5762d = ImportantNoticeUtils.m5762d(getContext());
        if (TextUtils.isEmpty(strM5762d)) {
            return false;
        }
        if (m5323e()) {
            m5324f();
        }
        this.mLayoutHelper.layoutImportantNotice(this.mImportantNoticeStrip, strM5762d);
        this.f4322s.m5332c();
        this.mImportantNoticeStrip.setOnClickListener(this);
        return true;
    }

    /* JADX INFO: renamed from: d */
    public void m5322d() {
        this.mSuggestionsStrip.removeAllViews();
        m5310h();
        this.f4322s.m5329a();
        m5324f();
    }

    /* JADX INFO: renamed from: a */
    public void m5316a(boolean z, boolean z2, float f, int i) {
        m5317a(true, z, z2);
        setAlpha(0.0f);
        setTranslationX(-f);
        setTranslationY(0.0f);
        animate().translationXBy(f).setDuration(i).setInterpolator(new AccelerateDecelerateInterpolator()).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: com.blackberry.inputmethod.core.suggestions.SuggestionStripView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                SuggestionStripView.this.f4316m.mo4784g();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                SuggestionStripView.this.f4316m.mo4786i();
            }
        });
    }

    /* JADX INFO: renamed from: h */
    private void m5310h() {
        for (TextView textView : this.mDebugInfoViews) {
            ViewParent parent = textView.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(textView);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m5323e() {
        return this.mMoreSuggestionsView.isShowingInParent();
    }

    /* JADX INFO: renamed from: f */
    public void m5324f() {
        this.mMoreSuggestionsView.mo6362b();
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        AudioAndHapticFeedbackManager.getInstance().performHapticAndAudioFeedback(-1, this);
        return m5325g();
    }

    /* JADX INFO: renamed from: g */
    boolean m5325g() {
        Keyboard keyboard = this.f4305a.getKeyboard();
        if (keyboard == null) {
            return false;
        }
        SuggestionStripLayoutHelper suggestionStripLayoutHelper = this.mLayoutHelper;
        if (this.mSuggestedWords.size() <= this.mStartIndexOfMoreSuggestions) {
            return false;
        }
        this.f4305a.mo5326a();
        this.f4305a.mo6323i();
        this.f4305a.mo6324j();
        int width = getWidth();
        View view = this.mMoreSuggestionsContainer;
        int paddingLeft = (width - view.getPaddingLeft()) - view.getPaddingRight();
        MoreSuggestions.a aVar = this.f4311h;
        aVar.m5336a(this.mSuggestedWords, this.mStartIndexOfMoreSuggestions, paddingLeft, (int) (paddingLeft * suggestionStripLayoutHelper.f4373f), suggestionStripLayoutHelper.m5379a(), keyboard);
        this.mMoreSuggestionsView.setKeyboard(aVar.build());
        view.measure(-2, -2);
        this.mMoreSuggestionsView.showMoreKeysPanel(this, this.mMoreSuggestionsController, width / 2, -suggestionStripLayoutHelper.mMoreSuggestionsBottomGap, this.f4326w);
        this.mOriginX = this.mLastX;
        this.mOriginY = this.mLastY;
        for (int i = 0; i < this.mStartIndexOfMoreSuggestions; i++) {
            this.mWordViews.get(i).setPressed(false);
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        GestureDetector gestureDetector = this.mGestureDetector;
        if (gestureDetector != null && gestureDetector.onTouchEvent(motionEvent)) {
            return true;
        }
        if (!this.mMoreSuggestionsView.isShowingInParent()) {
            if (motionEvent.getAction() == 0) {
                AudioAndHapticFeedbackManager.getInstance().performHapticAndAudioFeedback(-1, this);
            }
            this.mLastX = (int) motionEvent.getX();
            this.mLastY = (int) motionEvent.getY();
            return this.mMoreSuggestionsSlidingDetector.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        int actionIndex = motionEvent.getActionIndex();
        int x = (int) motionEvent.getX(actionIndex);
        int y = (int) motionEvent.getY(actionIndex);
        int iAbs = Math.abs(x - this.mOriginX);
        int i = this.mMoreSuggestionsModalTolerance;
        if (iAbs >= i || this.mOriginY - y >= i) {
            this.mNeedsToTransformTouchEventToHoverEvent = AccessibilityUtils.getInstance().m3756c();
            this.mIsDispatchingHoverEventToMoreSuggestions = false;
            return true;
        }
        if (action == 1 || action == 6) {
            this.mMoreSuggestionsView.adjustVerticalCorrectionForModalMode();
        }
        return false;
    }

    public void setGestureDetector(GestureDetector gestureDetector) {
        this.mGestureDetector = gestureDetector;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        GestureDetector gestureDetector = this.mGestureDetector;
        if (gestureDetector != null && gestureDetector.onTouchEvent(motionEvent)) {
            return true;
        }
        int actionIndex = motionEvent.getActionIndex();
        int iC = this.mMoreSuggestionsView.mo6364c((int) motionEvent.getX(actionIndex));
        int iD = this.mMoreSuggestionsView.mo6367d((int) motionEvent.getY(actionIndex));
        motionEvent.setLocation(iC, iD);
        if (!this.mNeedsToTransformTouchEventToHoverEvent && m5323e()) {
            this.mMoreSuggestionsView.onTouchEvent(motionEvent);
            return true;
        }
        boolean z = iC >= 0 && iC < this.mMoreSuggestionsView.getWidth() && iD >= 0 && iD < this.mMoreSuggestionsView.getHeight();
        if (!z && !this.mIsDispatchingHoverEventToMoreSuggestions) {
            return true;
        }
        if (z && !this.mIsDispatchingHoverEventToMoreSuggestions) {
            this.mIsDispatchingHoverEventToMoreSuggestions = true;
            i = 9;
        } else if (motionEvent.getActionMasked() == 1) {
            this.mIsDispatchingHoverEventToMoreSuggestions = false;
            this.mNeedsToTransformTouchEventToHoverEvent = false;
            i = 10;
        } else {
            i = 7;
        }
        motionEvent.setAction(i);
        this.mMoreSuggestionsView.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iIntValue;
        C1116t c1116tM7836j;
        C1112p c1112pM7838l;
        if (view == this.mImportantNoticeStrip) {
            this.f4315l.mo4136k();
            return;
        }
        Object tag = view.getTag();
        if (tag instanceof String) {
            this.f4315l.mo4064a((String) tag);
            m5322d();
            return;
        }
        if (!(tag instanceof Integer) || (iIntValue = ((Integer) tag).intValue()) >= this.mSuggestedWords.size()) {
            return;
        }
        SuggestedWords.SuggestedWordInfo info = this.mSuggestedWords.getInfo(iIntValue);
        EnumC0690f enumC0690f = Settings.getInstance().getCurrent().mHasHardwareKeyboard ? EnumC0690f.HARDWARE : EnumC0690f.SOFTWARE;
        this.f4315l.mo4060a(info, enumC0690f);
        this.f4325v.m6167b().m6107a(enumC0690f);
        if (this.f4317n) {
            if (this.f4305a.mo6325k() || (c1112pM7838l = C1105m.m7822a().m7838l(getContext())) == null) {
                return;
            }
            c1112pM7838l.m7889a(getContext());
            return;
        }
        if (this.f4305a.mo6317c() || (c1116tM7836j = C1105m.m7822a().m7836j(getContext())) == null) {
            return;
        }
        c1116tM7836j.m7905a(getContext());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m5324f();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i3 > 0 || i <= 0) {
            return;
        }
        m5321c();
    }

    /* JADX INFO: renamed from: a */
    public boolean m5319a(float f) {
        if (this.mLayoutHelper.m5385b() == 0) {
            return false;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (jUptimeMillis < this.f4304H + 200 || m5318a()) {
            return false;
        }
        if (this.f4322s.m5334e()) {
            f = 1.0f - f;
        }
        int iM5385b = (int) (this.mLayoutHelper.f4371d * f);
        if (this.mLayoutHelper.m5385b() == 1 || iM5385b >= this.mLayoutHelper.m5385b()) {
            iM5385b = this.mLayoutHelper.m5385b() == 1 ? this.mLayoutHelper.f4371d / 2 : this.mLayoutHelper.m5385b() - 1;
        }
        Object tag = this.mWordViews.get(iM5385b).getTag();
        if (!(tag instanceof Integer)) {
            Log.w(f4296b, "View doesn't have tag for index.");
            return false;
        }
        int iIntValue = ((Integer) tag).intValue();
        if (iIntValue >= this.mSuggestedWords.size()) {
            return false;
        }
        this.f4304H = jUptimeMillis;
        this.f4315l.mo4060a(this.mSuggestedWords.getInfo(iIntValue), Settings.getInstance().getCurrent().mHasHardwareKeyboard ? EnumC0690f.HARDWARE : EnumC0690f.SOFTWARE);
        this.f4324u.m5356a(this.mWordViews.get(iM5385b), this.mWordViews.get(iM5385b).getCurrentTextColor(), getParent());
        if (this.f4317n) {
            C1112p c1112pM7838l = C1105m.m7822a().m7838l(getContext());
            if (c1112pM7838l != null) {
                c1112pM7838l.m7892b(getContext());
            }
        } else {
            C1116t c1116tM7836j = C1105m.m7822a().m7836j(getContext());
            if (c1116tM7836j != null) {
                c1116tM7836j.m7908b(getContext());
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    private void m5311i() {
        this.mSuggestionsBackButton.setVisibility(Settings.getInstance().getCurrent().f4135br ? 0 : 8);
    }
}
