package com.blackberry.inputmethod.keyboard;

import android.animation.AnimatorInflater;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.preference.PreferenceManager;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodSubtype;
import com.blackberry.inputmethod.accessibility.AccessibilityUtils;
import com.blackberry.inputmethod.accessibility.MainKeyboardAccessibilityDelegate;
import com.blackberry.inputmethod.annotations.ExternallyReferenced;
import com.blackberry.inputmethod.core.C0732s;
import com.blackberry.inputmethod.core.Constants;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.utils.C0869aj;
import com.blackberry.inputmethod.core.utils.C0884d;
import com.blackberry.inputmethod.core.utils.C0887g;
import com.blackberry.inputmethod.core.utils.C0905y;
import com.blackberry.inputmethod.keyboard.internal.C1051j;
import com.blackberry.inputmethod.keyboard.internal.DrawingPreviewPlacerView;
import com.blackberry.inputmethod.keyboard.internal.GestureTrailsDrawingPreview;
import com.blackberry.inputmethod.keyboard.internal.HandlerC1045d;
import com.blackberry.inputmethod.keyboard.internal.HandlerC1049h;
import com.blackberry.inputmethod.keyboard.internal.KeyDrawParams;
import com.blackberry.inputmethod.keyboard.internal.KeyPreviewChoreographer;
import com.blackberry.inputmethod.keyboard.internal.KeyPreviewDrawParams;
import com.blackberry.inputmethod.keyboard.internal.MoreKeySpec;
import com.blackberry.inputmethod.keyboard.internal.NonDistinctMultitouchHelper;
import com.blackberry.inputmethod.keyboard.internal.SlidingKeyInputDrawingPreview;
import com.blackberry.inputmethod.keyboard.internal.TimerHandler;
import com.blackberry.inputmethod.keyboard.slideboard.C1083e;
import com.blackberry.inputmethod.p060f.IMEGestureDetector;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.keyboard.C1123a;
import com.blackberry.keyboard.R;
import java.util.HashSet;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class MainKeyboardView extends KeyboardView implements C0950a.a, TimerHandler.a, HandlerC1049h.a, MoreKeysPanel.Controller, PointerTracker.a, PointerTracker.b, PointerTracker.DrawingProxy {

    /* JADX INFO: renamed from: c */
    private static final String TAG = "MainKeyboardView";

    /* JADX INFO: renamed from: A */
    private final ObjectAnimator mAltCodeKeyWhileTypingFadeinAnimator;

    /* JADX INFO: renamed from: B */
    private int mAltCodeKeyWhileTypingAnimAlpha;

    /* JADX INFO: renamed from: C */
    private final DrawingPreviewPlacerView mDrawingPreviewPlacerView;

    /* JADX INFO: renamed from: D */
    private final int[] mOriginCoords;

    /* JADX INFO: renamed from: E */
    private final GestureTrailsDrawingPreview mGestureTrailsDrawingPreview;

    /* JADX INFO: renamed from: F */
    private final SlidingKeyInputDrawingPreview mSlidingKeyInputDrawingPreview;

    /* JADX INFO: renamed from: G */
    private final KeyPreviewDrawParams mKeyPreviewDrawParams;

    /* JADX INFO: renamed from: H */
    private final KeyPreviewChoreographer mKeyPreviewChoreographer;

    /* JADX INFO: renamed from: I */
    private final Paint mBackgroundDimAlphaPaint;

    /* JADX INFO: renamed from: J */
    private boolean mNeedsToDimEntireKeyboard;

    /* JADX INFO: renamed from: K */
    private final View mMoreKeysKeyboardContainer;

    /* JADX INFO: renamed from: L */
    private final View mMoreKeysKeyboardForActionContainer;

    /* JADX INFO: renamed from: M */
    private final WeakHashMap<Key, Keyboard> mMoreKeysKeyboardCache;

    /* JADX INFO: renamed from: N */
    private final boolean mConfigShowMoreKeysKeyboardAtTouchedPoint;

    /* JADX INFO: renamed from: O */
    private MoreKeysPanel mMoreKeysPanel;

    /* JADX INFO: renamed from: P */
    private final KeyDetector mKeyDetector;

    /* JADX INFO: renamed from: Q */
    private final NonDistinctMultitouchHelper mNonDistinctMultitouchHelper;

    /* JADX INFO: renamed from: R */
    private final TimerHandler mKeyTimerHandler;

    /* JADX INFO: renamed from: S */
    private final HandlerC1045d f5034S;

    /* JADX INFO: renamed from: T */
    private final int mLanguageOnSpacebarHorizontalMargin;

    /* JADX INFO: renamed from: U */
    private final HandlerC1049h f5036U;

    /* JADX INFO: renamed from: V */
    private final C1051j f5037V;

    /* JADX INFO: renamed from: W */
    private final Settings f5038W;

    /* JADX INFO: renamed from: aa */
    private MainKeyboardAccessibilityDelegate mAccessibilityDelegate;

    /* JADX INFO: renamed from: ab */
    private final HashSet<Key> f5040ab;

    /* JADX INFO: renamed from: ac */
    private IMEGestureDetector mGestureDetector;

    /* JADX INFO: renamed from: ad */
    private C1083e mSlideBoardViewManager;

    /* JADX INFO: renamed from: b */
    private String f5043b;

    /* JADX INFO: renamed from: d */
    private KeyboardActionListener mKeyboardActionListener;

    /* JADX INFO: renamed from: e */
    private boolean f5045e;

    /* JADX INFO: renamed from: f */
    private Key f5046f;

    /* JADX INFO: renamed from: g */
    private Drawable[] f5047g;

    /* JADX INFO: renamed from: h */
    private boolean f5048h;

    /* JADX INFO: renamed from: i */
    private Key f5049i;

    /* JADX INFO: renamed from: j */
    private Drawable[] f5050j;

    /* JADX INFO: renamed from: k */
    private Key f5051k;

    /* JADX INFO: renamed from: l */
    private final int mLanguageOnSpacebarFinalAlpha;

    /* JADX INFO: renamed from: m */
    private ObjectAnimator mLanguageOnSpacebarFadeoutAnimator;

    /* JADX INFO: renamed from: n */
    private int mLanguageOnSpacebarFormatType;

    /* JADX INFO: renamed from: o */
    private boolean mHasMultipleEnabledIMEsOrSubtypes;

    /* JADX INFO: renamed from: p */
    private int mLanguageOnSpacebarAnimAlpha;

    /* JADX INFO: renamed from: q */
    private final float f5057q;

    /* JADX INFO: renamed from: r */
    private float f5058r;

    /* JADX INFO: renamed from: s */
    private final int f5059s;

    /* JADX INFO: renamed from: t */
    private final float f5060t;

    /* JADX INFO: renamed from: u */
    private final int f5061u;

    /* JADX INFO: renamed from: v */
    private final float f5062v;

    /* JADX INFO: renamed from: w */
    private float f5063w;

    /* JADX INFO: renamed from: x */
    private final int f5064x;

    /* JADX INFO: renamed from: y */
    private final float f5065y;

    /* JADX INFO: renamed from: z */
    private final ObjectAnimator mAltCodeKeyWhileTypingFadeoutAnimator;

    public Settings getmSettings() {
        return this.f5038W;
    }

    public MainKeyboardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.mainKeyboardViewStyle);
    }

    public MainKeyboardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f5043b = "";
        this.f5048h = false;
        this.mLanguageOnSpacebarAnimAlpha = 255;
        this.mAltCodeKeyWhileTypingAnimAlpha = 255;
        this.mOriginCoords = C0887g.m5687a();
        this.mBackgroundDimAlphaPaint = new Paint();
        this.mMoreKeysKeyboardCache = new WeakHashMap<>();
        this.f5036U = new HandlerC1049h(this);
        this.f5037V = new C1051j();
        this.f5040ab = new HashSet<>();
        this.mDrawingPreviewPlacerView = new DrawingPreviewPlacerView(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1123a.a.MainKeyboardView, i, R.style.MainKeyboardView);
        int i2 = typedArrayObtainStyledAttributes.getInt(29, 0);
        int i3 = typedArrayObtainStyledAttributes.getInt(14, 0);
        this.mKeyTimerHandler = new TimerHandler(this, i2);
        this.f5034S = new HandlerC1045d(i3);
        this.mKeyDetector = new KeyDetector(typedArrayObtainStyledAttributes.getDimension(30, 0.0f), typedArrayObtainStyledAttributes.getDimension(31, 0.0f));
        PointerTracker.m7601a(typedArrayObtainStyledAttributes, this.mKeyTimerHandler, this.f5034S, this, this, this);
        C0950a.m6382a(typedArrayObtainStyledAttributes, this.f5034S, this);
        this.mNonDistinctMultitouchHelper = context.getPackageManager().hasSystemFeature("android.hardware.touchscreen.multitouch.distinct") && !PreferenceManager.getDefaultSharedPreferences(context).getBoolean("force_non_distinct_multitouch", false) ? null : new NonDistinctMultitouchHelper(getContext());
        int i4 = typedArrayObtainStyledAttributes.getInt(4, 0);
        this.mBackgroundDimAlphaPaint.setColor(-16777216);
        this.mBackgroundDimAlphaPaint.setAlpha(i4);
        this.f5057q = typedArrayObtainStyledAttributes.getFraction(44, 1, 1, 1.0f);
        this.f5059s = typedArrayObtainStyledAttributes.getColor(43, 0);
        this.f5060t = typedArrayObtainStyledAttributes.getFloat(46, -1.0f);
        this.f5061u = typedArrayObtainStyledAttributes.getColor(45, 0);
        this.mLanguageOnSpacebarFinalAlpha = typedArrayObtainStyledAttributes.getInt(42, 255);
        this.f5062v = typedArrayObtainStyledAttributes.getFraction(3, 1, 1, 1.0f);
        this.f5064x = typedArrayObtainStyledAttributes.getColor(2, 0);
        this.f5065y = typedArrayObtainStyledAttributes.getFraction(49, 1, 1, 0.5f);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(41, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        this.mKeyPreviewDrawParams = new KeyPreviewDrawParams(typedArrayObtainStyledAttributes);
        this.mKeyPreviewChoreographer = new KeyPreviewChoreographer(this.mKeyPreviewDrawParams);
        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(51, 0);
        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(50, resourceId4);
        this.mConfigShowMoreKeysKeyboardAtTouchedPoint = typedArrayObtainStyledAttributes.getBoolean(52, false);
        this.mGestureTrailsDrawingPreview = new GestureTrailsDrawingPreview(typedArrayObtainStyledAttributes);
        this.mGestureTrailsDrawingPreview.setDrawingView(this.mDrawingPreviewPlacerView);
        this.mSlidingKeyInputDrawingPreview = new SlidingKeyInputDrawingPreview(typedArrayObtainStyledAttributes);
        this.mSlidingKeyInputDrawingPreview.setDrawingView(this.mDrawingPreviewPlacerView);
        typedArrayObtainStyledAttributes.recycle();
        this.f5038W = Settings.getInstance();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        this.mMoreKeysKeyboardContainer = layoutInflaterFrom.inflate(resourceId4, (ViewGroup) null);
        this.mMoreKeysKeyboardForActionContainer = layoutInflaterFrom.inflate(resourceId5, (ViewGroup) null);
        this.mLanguageOnSpacebarFadeoutAnimator = loadObjectAnimator(resourceId, this);
        this.mAltCodeKeyWhileTypingFadeoutAnimator = loadObjectAnimator(resourceId2, this);
        this.mAltCodeKeyWhileTypingFadeinAnimator = loadObjectAnimator(resourceId3, this);
        this.mKeyboardActionListener = KeyboardActionListener.f5539f;
        this.mLanguageOnSpacebarHorizontalMargin = (int) getResources().getDimension(R.dimen.config_language_on_spacebar_horizontal_margin);
    }

    @Override // com.blackberry.inputmethod.keyboard.KeyboardView
    public void setHardwareAcceleratedDrawingEnabled(boolean z) {
        super.setHardwareAcceleratedDrawingEnabled(z);
        this.mDrawingPreviewPlacerView.setHardwareAcceleratedDrawingEnabled(z);
    }

    /* JADX INFO: renamed from: a */
    private ObjectAnimator loadObjectAnimator(int i, Object obj) {
        if (i == 0) {
            return null;
        }
        ObjectAnimator objectAnimator = (ObjectAnimator) AnimatorInflater.loadAnimator(getContext(), i);
        if (objectAnimator != null) {
            objectAnimator.setTarget(obj);
        }
        return objectAnimator;
    }

    /* JADX INFO: renamed from: a */
    private static void cancelAndStartAnimators(ObjectAnimator objectAnimator, ObjectAnimator objectAnimator2) {
        if (objectAnimator == null || objectAnimator2 == null) {
            return;
        }
        float animatedFraction = 0.0f;
        if (objectAnimator.isStarted()) {
            objectAnimator.cancel();
            animatedFraction = 1.0f - objectAnimator.getAnimatedFraction();
        }
        long duration = (long) (objectAnimator2.getDuration() * animatedFraction);
        objectAnimator2.start();
        objectAnimator2.setCurrentPlayTime(duration);
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.TimerHandler.a
    /* JADX INFO: renamed from: g */
    public void mo6321g() {
        cancelAndStartAnimators(this.mAltCodeKeyWhileTypingFadeoutAnimator, this.mAltCodeKeyWhileTypingFadeinAnimator);
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.TimerHandler.a
    /* JADX INFO: renamed from: h */
    public void mo6322h() {
        cancelAndStartAnimators(this.mAltCodeKeyWhileTypingFadeinAnimator, this.mAltCodeKeyWhileTypingFadeoutAnimator);
    }

    @ExternallyReferenced
    public void setLanguageOnSpacebarAnimAlpha(int i) {
        this.mLanguageOnSpacebarAnimAlpha = i;
        invalidateKey(this.f5051k);
    }

    public void setKeyboardActionListener(KeyboardActionListener keyboardActionListener) {
        this.mKeyboardActionListener = keyboardActionListener;
        PointerTracker.setKeyboardActionListener(keyboardActionListener);
        C0950a.m6384a(keyboardActionListener);
    }

    public void setTelemetry(C0940h c0940h) {
        PointerTracker.m7476a(c0940h);
        C0950a.m7476a(c0940h);
    }

    public void setGestureDetector(IMEGestureDetector iMEGestureDetector) {
        this.mGestureDetector = iMEGestureDetector;
    }

    /* JADX INFO: renamed from: a */
    public int m6300a(int i) {
        return Constants.m4374a(i) ? this.mKeyDetector.m6588a(i) : i;
    }

    /* JADX INFO: renamed from: c */
    public int m6313c(int i) {
        return Constants.m4374a(i) ? this.mKeyDetector.m6593b(i) : i;
    }

    @Override // com.blackberry.inputmethod.keyboard.KeyboardView
    public void setKeyboard(Keyboard keyboard) {
        this.mKeyTimerHandler.m7112d();
        super.setKeyboard(keyboard);
        this.mKeyDetector.setKeyboard(keyboard, -getPaddingLeft(), (-getPaddingTop()) + getVerticalCorrection());
        PointerTracker.setKeyDetector(this.mKeyDetector);
        if (keyboard != null) {
            this.f5037V.m7365d(keyboard.mId.m6714f());
        }
        this.mMoreKeysKeyboardCache.clear();
        m6339y();
        this.f5051k = keyboard.getKey(32);
        float f = keyboard.mMostCommonKeyHeight - keyboard.f5315k;
        this.f5058r = this.f5057q * f;
        this.f5063w = f * this.f5062v;
        this.f5046f = keyboard.getKey(-1);
        if (this.f5046f != null) {
            this.f5047g = new Drawable[10];
            for (int i = 0; i < 10; i++) {
                this.f5047g[i] = this.f5046f.m6209a(keyboard.mIconsSet, 255, i);
            }
        }
        this.f5049i = keyboard.getKey(-16);
        if (this.f5049i != null) {
            this.f5050j = new Drawable[10];
            for (int i2 = 0; i2 < 10; i2++) {
                this.f5050j[i2] = this.f5049i.m6209a(keyboard.mIconsSet, 255, i2);
            }
        }
        if (this.mAccessibilityDelegate == null) {
            this.mAccessibilityDelegate = new MainKeyboardAccessibilityDelegate(this, this.mKeyDetector);
        }
        this.mAccessibilityDelegate.setKeyboard(keyboard);
    }

    /* JADX INFO: renamed from: a */
    public void setKeyPreviewPopupEnabled(boolean z, int i) {
        this.mKeyPreviewDrawParams.setPopupEnabled(z, i);
    }

    /* JADX INFO: renamed from: a */
    public void setKeyPreviewAnimationParams(boolean z, float f, float f2, int i, float f3, float f4, int i2) {
        this.mKeyPreviewDrawParams.setAnimationParams(z, f, f2, i, f3, f4, i2);
    }

    /* JADX INFO: renamed from: z */
    private void m6299z() {
        getLocationInWindow(this.mOriginCoords);
        this.mDrawingPreviewPlacerView.setKeyboardViewGeometry(this.mOriginCoords, getWidth(), getHeight());
    }

    /* JADX INFO: renamed from: A */
    private void m6287A() {
        View rootView = getRootView();
        if (rootView == null) {
            Log.w(TAG, "Cannot find root view");
            return;
        }
        ViewGroup viewGroup = (ViewGroup) rootView.findViewById(android.R.id.content);
        if (viewGroup == null) {
            Log.w(TAG, "Cannot find android.R.id.content view to add DrawingPreviewPlacerView");
        } else {
            viewGroup.addView(this.mDrawingPreviewPlacerView);
        }
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.HandlerC1049h.a
    /* JADX INFO: renamed from: i */
    public void mo6323i() {
        this.mKeyPreviewChoreographer.dismissAllKeyPreviews();
        PointerTracker.m7641j();
    }

    @Override // com.blackberry.inputmethod.keyboard.PointerTracker.a
    /* JADX INFO: renamed from: c */
    public void mo6314c(Key key) {
        Keyboard keyboard;
        if (key == null || key.m6258v() || (keyboard = getKeyboard()) == null) {
            return;
        }
        KeyPreviewDrawParams keyPreviewDrawParams = this.mKeyPreviewDrawParams;
        if (!keyPreviewDrawParams.isPopupEnabled()) {
            keyPreviewDrawParams.setVisibleOffset(-keyboard.f5315k);
            return;
        }
        m6299z();
        getLocationInWindow(this.mOriginCoords);
        this.mKeyPreviewChoreographer.placeAndShowKeyPreview(key, keyboard.mIconsSet, this.f4989a_, getWidth(), this.mOriginCoords, this.mDrawingPreviewPlacerView, isHardwareAccelerated());
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.HandlerC1049h.a
    /* JADX INFO: renamed from: d */
    public void mo6318d(Key key) {
        this.mKeyPreviewChoreographer.dismissKeyPreview(key, false);
        invalidateKey(key);
    }

    @Override // com.blackberry.inputmethod.keyboard.PointerTracker.a
    /* JADX INFO: renamed from: e */
    public void mo6320e(Key key) {
        if (!isHardwareAccelerated()) {
            this.f5036U.m7353a(this.mKeyPreviewDrawParams.getLingerTimeout(), key);
        } else {
            this.mKeyPreviewChoreographer.dismissKeyPreview(key, true);
        }
    }

    public void setSlidingKeyInputPreviewEnabled(boolean z) {
        this.mSlidingKeyInputDrawingPreview.setPreviewEnabled(z);
    }

    @Override // com.blackberry.inputmethod.keyboard.PointerTracker.a
    /* JADX INFO: renamed from: a */
    public void mo6304a(PointerTracker pointerTracker) {
        m6299z();
        this.mSlidingKeyInputDrawingPreview.setPreviewPosition(pointerTracker);
    }

    @Override // com.blackberry.inputmethod.keyboard.PointerTracker.a
    /* JADX INFO: renamed from: j */
    public void mo6324j() {
        this.mSlidingKeyInputDrawingPreview.m7304d();
    }

    private void setVkbGesturePreviewMode(boolean z) {
        this.mGestureTrailsDrawingPreview.setPreviewEnabled(z);
    }

    @Override // com.blackberry.inputmethod.keyboard.PointerTracker.a
    /* JADX INFO: renamed from: b */
    public void mo6311b(PointerTracker pointerTracker) {
        m6299z();
        this.mGestureTrailsDrawingPreview.setPreviewPosition(pointerTracker);
    }

    public void setVkbGestureHandlingEnabledByUser(boolean z) {
        this.f5037V.m7362b(z);
        setVkbGesturePreviewMode(z);
    }

    public void setCkbGestureHandlingEnabledByUser(boolean z) {
        this.f5037V.m7364c(z);
    }

    public void setMainDictionaryAvailability(boolean z) {
        this.f5037V.m7360a(z);
    }

    @Override // com.blackberry.inputmethod.keyboard.PointerTracker.b
    /* JADX INFO: renamed from: k */
    public boolean mo6325k() {
        return this.f5037V.m7361a();
    }

    @Override // com.blackberry.inputmethod.keyboard.C0950a.a
    /* JADX INFO: renamed from: c */
    public boolean mo6317c() {
        return this.f5037V.m7363b();
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m6287A();
    }

    @Override // com.blackberry.inputmethod.keyboard.KeyboardView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mDrawingPreviewPlacerView.removeAllViews();
    }

    /* JADX INFO: renamed from: a */
    private MoreKeysPanel onCreateMoreKeysPanel(Key key, Context context) {
        MoreKeySpec[] moreKeys = key.getMoreKeys();
        if (moreKeys == null) {
            return null;
        }
        Keyboard keyboardBuild = this.mMoreKeysKeyboardCache.get(key);
        if (keyboardBuild == null) {
            keyboardBuild = new MoreKeysKeyboard.C0945a(context, key, getKeyboard(), this.mKeyPreviewDrawParams.isPopupEnabled() && !key.m6258v() && moreKeys.length == 1 && this.mKeyPreviewDrawParams.getVisibleWidth() > 0, this.mKeyPreviewDrawParams.getVisibleWidth(), this.mKeyPreviewDrawParams.getVisibleHeight(), newLabelPaint(key)).build();
            this.mMoreKeysKeyboardCache.put(key, keyboardBuild);
        }
        View view = key.m6252p() ? this.mMoreKeysKeyboardForActionContainer : this.mMoreKeysKeyboardContainer;
        MoreKeysKeyboardView moreKeysKeyboardView = (MoreKeysKeyboardView) view.findViewById(R.id.more_keys_keyboard_view);
        moreKeysKeyboardView.setKeyboard(keyboardBuild);
        view.measure(-2, -2);
        return moreKeysKeyboardView;
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.TimerHandler.a
    /* JADX INFO: renamed from: c */
    public void mo6315c(PointerTracker pointerTracker) {
        Key key;
        if (m6327m() || (key = pointerTracker.getKey()) == null) {
            return;
        }
        KeyboardActionListener keyboardActionListener = this.mKeyboardActionListener;
        if (key.m6196R()) {
            int iB = key.getMoreKeys()[0].m7445b();
            pointerTracker.m7659v();
            keyboardActionListener.onPressKey(iB, 0, true);
            keyboardActionListener.mo4052a(iB, -1, -1, pointerTracker.m7651c(key.m6232c()), false);
            keyboardActionListener.onReleaseKey(iB, false);
            return;
        }
        int iM6232c = key.m6232c();
        if ((iM6232c == -10 || iM6232c == 32) && keyboardActionListener.onCustomRequest(1)) {
            pointerTracker.m7659v();
            keyboardActionListener.onReleaseKey(iM6232c, false);
        } else {
            if (key.m6181C()) {
                if (key.m6235d() != -34) {
                    pointerTracker.m7659v();
                }
                int iM6235d = key.m6235d();
                keyboardActionListener.onPressKey(iM6235d, 0, true);
                keyboardActionListener.mo4052a(iM6235d, -1, -1, pointerTracker.m7651c(key.m6232c()), false);
                keyboardActionListener.onReleaseKey(iM6235d, false);
                return;
            }
            openMoreKeysPanel(key, pointerTracker);
        }
    }

    /* JADX INFO: renamed from: a */
    private void openMoreKeysPanel(Key key, PointerTracker pointerTracker) {
        int iMo6216ab;
        MoreKeysPanel moreKeysPanelOnCreateMoreKeysPanel = onCreateMoreKeysPanel(key, getContext());
        if (moreKeysPanelOnCreateMoreKeysPanel == null) {
            return;
        }
        int[] iArrM5687a = C0887g.m5687a();
        pointerTracker.m7648a(iArrM5687a);
        boolean z = this.mKeyPreviewDrawParams.isPopupEnabled() && !key.m6258v();
        if (this.mConfigShowMoreKeysKeyboardAtTouchedPoint && !z) {
            iMo6216ab = C0887g.m5682a(iArrM5687a);
        } else {
            iMo6216ab = key.mo6216ab() + (key.m6204Z() / 2);
        }
        moreKeysPanelOnCreateMoreKeysPanel.showMoreKeysPanel(this, this, iMo6216ab, key.mo6217ac() + this.mKeyPreviewDrawParams.getVisibleOffset(), this.mKeyboardActionListener);
        pointerTracker.onShowMoreKeysPanel(moreKeysPanelOnCreateMoreKeysPanel);
        mo6318d(key);
    }

    /* JADX INFO: renamed from: l */
    public boolean m6326l() {
        if (m6327m()) {
            return true;
        }
        return PointerTracker.isAnyInDraggingFinger();
    }

    @Override // com.blackberry.inputmethod.keyboard.MoreKeysPanel.Controller
    /* JADX INFO: renamed from: a */
    public void onShowMoreKeysPanel(MoreKeysPanel moreKeysPanel) {
        m6299z();
        moreKeysPanel.showInParent(this.mDrawingPreviewPlacerView);
        this.mMoreKeysPanel = moreKeysPanel;
        m6298e(true);
    }

    /* JADX INFO: renamed from: m */
    public boolean m6327m() {
        MoreKeysPanel moreKeysPanel = this.mMoreKeysPanel;
        return moreKeysPanel != null && moreKeysPanel.isShowingInParent();
    }

    @Override // com.blackberry.inputmethod.keyboard.MoreKeysPanel.Controller
    /* JADX INFO: renamed from: b */
    public void mo5328b() {
        PointerTracker.m7642n();
    }

    @Override // com.blackberry.inputmethod.keyboard.MoreKeysPanel.Controller
    /* JADX INFO: renamed from: a */
    public void mo5326a() {
        m6298e(false);
        if (m6327m()) {
            this.mMoreKeysPanel.mo6365c();
            this.mMoreKeysPanel = null;
        }
    }

    /* JADX INFO: renamed from: n */
    public void m6328n() {
        this.mKeyTimerHandler.m7115f();
    }

    /* JADX INFO: renamed from: o */
    public void m6329o() {
        this.mKeyTimerHandler.m7116g();
    }

    /* JADX INFO: renamed from: p */
    public void m6330p() {
        this.mKeyTimerHandler.mo7110c();
    }

    /* JADX INFO: renamed from: q */
    public boolean m6331q() {
        return this.mKeyTimerHandler.m7117h();
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (getKeyboard() == null) {
            return false;
        }
        if (this.mNonDistinctMultitouchHelper != null) {
            if (motionEvent.getPointerCount() > 1 && this.mKeyTimerHandler.m7109b()) {
                this.mKeyTimerHandler.m7102a();
            }
            this.mNonDistinctMultitouchHelper.processMotionEvent(motionEvent, this.mKeyDetector);
            return true;
        }
        return processMotionEvent(motionEvent);
    }

    /* JADX INFO: renamed from: r */
    public void m6332r() {
        C0950a.m6386b();
    }

    /* JADX INFO: renamed from: a */
    public void m6302a(KeyEvent keyEvent) {
        C0950a.m6383a(keyEvent);
    }

    /* JADX INFO: renamed from: b */
    public void m6310b(KeyEvent keyEvent) {
        C0950a.m6388b(keyEvent);
    }

    /* JADX INFO: renamed from: a */
    public void m6306a(boolean z) {
        C0950a.m6385a(z);
    }

    /* JADX INFO: renamed from: s */
    public boolean m6333s() {
        return C0950a.m6393j();
    }

    public void setGestureInputStartsBeforeRunningShift(boolean z) {
        C0950a.m6389b(z);
    }

    public void setSlideBoardViewManager(C1083e c1083e) {
        this.mSlideBoardViewManager = c1083e;
    }

    @Override // com.blackberry.inputmethod.keyboard.PointerTracker.DrawingProxy
    /* JADX INFO: renamed from: a */
    public void mo6301a(float f, boolean z) {
        C1083e c1083e = this.mSlideBoardViewManager;
        if (c1083e != null) {
            c1083e.m7574a(f, z);
        } else {
            Log.e(TAG, "no input board bar");
        }
    }

    public PointerTracker.DrawingProxy.a getSlideBoardState() {
        int translationX = (int) getTranslationX();
        int width = getWidth() / 2;
        if (translationX == 0) {
            return PointerTracker.DrawingProxy.a.CLOSED;
        }
        if (translationX == width) {
            return PointerTracker.DrawingProxy.a.OPEN_LEFT;
        }
        if (translationX == (-width)) {
            return PointerTracker.DrawingProxy.a.OPEN_RIGHT;
        }
        return PointerTracker.DrawingProxy.a.SLIDING;
    }

    @Override // com.blackberry.inputmethod.keyboard.PointerTracker.DrawingProxy
    /* JADX INFO: renamed from: t */
    public void dismissSlidingKeyInputPreview() {
        IMEGestureDetector iMEGestureDetector = this.mGestureDetector;
        if (iMEGestureDetector != null) {
            iMEGestureDetector.m6024a();
        }
        C1083e c1083e = this.mSlideBoardViewManager;
        if (c1083e != null) {
            c1083e.m7583f();
        } else {
            Log.e(TAG, "no input board bar");
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean processMotionEvent(MotionEvent motionEvent) {
        IMEGestureDetector iMEGestureDetector;
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        PointerTracker pointerTracker = PointerTracker.getPointerTracker(pointerId);
        if ((!this.f5037V.m7361a() || this.f5038W.getCurrent().f4159t) && !m6327m() && !pointerTracker.m7656s() && (iMEGestureDetector = this.mGestureDetector) != null && iMEGestureDetector.m6027a(motionEvent)) {
            C0732s.m4875a().touchCancel(pointerId);
            pointerTracker.m7481m();
            return true;
        }
        pointerTracker.processMotionEvent(motionEvent, this.mKeyDetector);
        return true;
    }

    /* JADX INFO: renamed from: u */
    public void m6335u() {
        this.mKeyTimerHandler.m7119j();
        this.f5034S.mo7330a();
        this.f5036U.m7352a();
        mo6323i();
        mo6324j();
        PointerTracker.m7642n();
        PointerTracker.m7597a();
        m6339y();
    }

    /* JADX INFO: renamed from: v */
    public void m6336v() {
        m6335u();
        this.mMoreKeysKeyboardCache.clear();
    }

    /* JADX INFO: renamed from: w */
    public void m6337w() {
        mo5326a();
        MainKeyboardAccessibilityDelegate mainKeyboardAccessibilityDelegate = this.mAccessibilityDelegate;
        if (mainKeyboardAccessibilityDelegate == null || !AccessibilityUtils.getInstance().m3755b()) {
            return;
        }
        mainKeyboardAccessibilityDelegate.m3819e();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        MainKeyboardAccessibilityDelegate mainKeyboardAccessibilityDelegate = this.mAccessibilityDelegate;
        if (mainKeyboardAccessibilityDelegate != null && AccessibilityUtils.getInstance().m3756c()) {
            return mainKeyboardAccessibilityDelegate.onHoverEvent(motionEvent);
        }
        return super.onHoverEvent(motionEvent);
    }

    /* JADX INFO: renamed from: b */
    public void m6312b(boolean z) {
        this.f5045e = z;
        invalidateKey(this.f5046f);
    }

    /* JADX INFO: renamed from: c */
    public void m6316c(boolean z) {
        this.f5048h = z;
        invalidateKey(this.f5049i);
    }

    /* JADX INFO: renamed from: d */
    public void m6319d(boolean z) {
        Key keyM6604b;
        Keyboard keyboard = getKeyboard();
        if (keyboard == null || (keyM6604b = keyboard.getKey(-7)) == null) {
            return;
        }
        keyM6604b.m6212a(z);
        invalidateKey(keyM6604b);
    }

    /* JADX INFO: renamed from: a */
    public void m6305a(String str) {
        if (this.f5043b.equals(str)) {
            return;
        }
        this.f5043b = str;
        invalidateKey(this.f5051k);
    }

    /* JADX INFO: renamed from: e */
    private void m6298e(boolean z) {
        boolean z2 = this.mNeedsToDimEntireKeyboard != z;
        this.mNeedsToDimEntireKeyboard = z;
        if (z2) {
            m6285e();
        }
    }

    // Not in the original app: a faint grey hat-and-glasses mark behind the key labels while incognito
    // mode is on (see IncognitoMode).
    private static final int PRIVATE_MARK_COLOR = 0x2A808080;
    private final Paint mPrivateMarkFillPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint mPrivateMarkStrokePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Path mPrivateMarkHat = new Path();
    private final Path mPrivateMarkGlasses = new Path();
    private int mPrivateMarkWidth = -1;
    private int mPrivateMarkHeight = -1;

    private void updatePrivateMark(int width, int height) {
        this.mPrivateMarkWidth = width;
        this.mPrivateMarkHeight = height;
        // The mark is described on a 100 x 100 grid, then scaled and centred in the view.
        Path hat = this.mPrivateMarkHat;
        hat.rewind();
        hat.moveTo(29.0f, 47.0f);
        hat.lineTo(37.0f, 17.0f);
        hat.quadTo(50.0f, 10.0f, 63.0f, 17.0f);
        hat.lineTo(71.0f, 47.0f);
        hat.close();
        hat.addRoundRect(new RectF(6.0f, 46.0f, 94.0f, 54.0f), 4.0f, 4.0f, Path.Direction.CW);
        Path glasses = this.mPrivateMarkGlasses;
        glasses.rewind();
        glasses.addCircle(31.0f, 75.0f, 12.0f, Path.Direction.CW);
        glasses.addCircle(69.0f, 75.0f, 12.0f, Path.Direction.CW);
        glasses.moveTo(43.0f, 73.0f);
        glasses.quadTo(50.0f, 67.0f, 57.0f, 73.0f);
        float size = Math.min(width * 0.5f, height * 0.8f);
        float scale = size / 100.0f;
        Matrix matrix = new Matrix();
        matrix.setScale(scale, scale);
        matrix.postTranslate((width - size) / 2.0f, (height - size) / 2.0f);
        hat.transform(matrix);
        glasses.transform(matrix);
        this.mPrivateMarkFillPaint.setStyle(Paint.Style.FILL);
        this.mPrivateMarkFillPaint.setColor(PRIVATE_MARK_COLOR);
        this.mPrivateMarkStrokePaint.setStyle(Paint.Style.STROKE);
        this.mPrivateMarkStrokePaint.setStrokeWidth(5.0f * scale);
        this.mPrivateMarkStrokePaint.setColor(PRIVATE_MARK_COLOR);
    }

    @Override // com.blackberry.inputmethod.keyboard.KeyboardView
    protected void onDrawKeyUnderlay(Key key, Canvas canvas, int keyLeft, int keyTop) {
        Keyboard keyboard = getKeyboard();
        if (keyboard == null || !(keyboard.mId.isNoPersonalizedLearning() || com.blackberry.inputmethod.core.IncognitoMode.isManualOn())) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        if (width != this.mPrivateMarkWidth || height != this.mPrivateMarkHeight) {
            updatePrivateMark(width, height);
        }
        // Each key paints its own slice of the mark, so it stays under the labels and survives
        // single-key redraws.
        canvas.save();
        canvas.clipRect(0, 0, key.m6219ae(), key.m6215aa());
        canvas.translate(-keyLeft, -keyTop);
        canvas.drawPath(this.mPrivateMarkHat, this.mPrivateMarkFillPaint);
        canvas.drawPath(this.mPrivateMarkGlasses, this.mPrivateMarkStrokePaint);
        canvas.restore();
    }

    @Override // com.blackberry.inputmethod.keyboard.KeyboardView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.mNeedsToDimEntireKeyboard) {
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.mBackgroundDimAlphaPaint);
        }
    }

    @Override // com.blackberry.inputmethod.keyboard.KeyboardView
    /* JADX INFO: renamed from: a */
    protected void mo6278a(Key key, Canvas canvas, Paint paint, KeyDrawParams keyDrawParams, boolean z) {
        boolean z2;
        if (key.m6259w() && key.m6222ah()) {
            keyDrawParams.mAnimAlpha = this.mAltCodeKeyWhileTypingAnimAlpha;
        }
        int iM6232c = key.m6232c();
        boolean z3 = false;
        if (iM6232c == 32) {
            if (this.mLanguageOnSpacebarFormatType != 0) {
                m6297b(key, canvas, paint);
            } else if (this.f5043b.length() > 0) {
                z3 = true;
                m6294a(key, canvas, paint);
            }
            if (key.m6260x() && this.mHasMultipleEnabledIMEsOrSubtypes) {
                m6283b(key, canvas, paint, keyDrawParams);
            }
            z2 = z3;
        } else {
            if (iM6232c == -10) {
                m6283b(key, canvas, paint, keyDrawParams);
            } else if (iM6232c == -1) {
                m6293a(key, canvas);
            } else if (iM6232c == -16) {
                m6296b(key, canvas);
            }
            z2 = false;
        }
        super.mo6278a(key, canvas, paint, keyDrawParams, z2);
    }

    /* JADX INFO: renamed from: a */
    private String m6290a(Paint paint, int i) {
        return C0905y.m5791a(i - (this.mLanguageOnSpacebarHorizontalMargin * 2), C0884d.m5676a(this.f5043b.toString()), this.f5063w, this.f5065y, paint);
    }

    /* JADX INFO: renamed from: a */
    private void m6294a(Key key, Canvas canvas, Paint paint) {
        int iM6204Z = key.m6204Z();
        int iM6215aa = key.m6215aa();
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTypeface(Typeface.DEFAULT);
        paint.setTextSize(this.f5063w);
        String strM6290a = m6290a(paint, iM6204Z);
        float fDescent = paint.descent();
        float f = (iM6215aa / 2) + (((-paint.ascent()) + fDescent) / 2.0f);
        paint.setColor(this.f5064x);
        canvas.drawText(strM6290a, iM6204Z / 2, f - fDescent, paint);
        paint.setTextSize(this.f5063w);
    }

    /* JADX INFO: renamed from: a */
    private String layoutLanguageOnSpacebar(Paint paint, InputMethodSubtype inputMethodSubtype, int i) {
        int i2 = i - (this.mLanguageOnSpacebarHorizontalMargin * 2);
        if (this.mLanguageOnSpacebarFormatType == 2) {
            String strM5602a = C0869aj.m5602a(inputMethodSubtype);
            if (C0905y.m5792b(i2, strM5602a, this.f5063w, this.f5065y, paint)) {
                return strM5602a;
            }
        }
        return C0905y.m5791a(i2, C0869aj.m5603b(inputMethodSubtype), this.f5063w, this.f5065y, paint);
    }

    /* JADX INFO: renamed from: b */
    private void m6297b(Key key, Canvas canvas, Paint paint) {
        int iM6204Z = key.m6204Z();
        int iM6215aa = key.m6215aa();
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTypeface(Typeface.DEFAULT);
        paint.setTextSize(this.f5058r);
        String strLayoutLanguageOnSpacebar = layoutLanguageOnSpacebar(paint, getKeyboard().mId.mSubtype, iM6204Z);
        float fDescent = paint.descent();
        float f = (iM6215aa / 2) + (((-paint.ascent()) + fDescent) / 2.0f);
        float f2 = this.f5060t;
        if (f2 > 0.0f) {
            paint.setShadowLayer(f2, 0.0f, 0.0f, this.f5061u);
        } else {
            paint.clearShadowLayer();
        }
        paint.setColor(this.f5059s);
        paint.setAlpha(this.mLanguageOnSpacebarAnimAlpha);
        canvas.drawText(strLayoutLanguageOnSpacebar, iM6204Z / 2, f - fDescent, paint);
        paint.clearShadowLayer();
        paint.setTextSize(this.f5063w);
    }

    /* JADX INFO: renamed from: a */
    private void m6293a(Key key, Canvas canvas) {
        Drawable drawable = this.f5045e ? this.f5047g[3] : this.f5047g[1];
        if (drawable != null) {
            drawIcon(canvas, drawable, (key.m6204Z() - drawable.getIntrinsicWidth()) / 2, (key.m6215aa() - drawable.getIntrinsicHeight()) / 2, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        }
    }

    /* JADX INFO: renamed from: b */
    private void m6296b(Key key, Canvas canvas) {
        Drawable drawable = this.f5048h ? this.f5050j[3] : this.f5050j[4];
        if (drawable != null) {
            drawIcon(canvas, drawable, (key.m6204Z() - drawable.getIntrinsicWidth()) / 2, (key.m6215aa() / 3) - (drawable.getIntrinsicHeight() / 2), drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        }
    }

    @Override // com.blackberry.inputmethod.keyboard.KeyboardView
    /* JADX INFO: renamed from: f */
    public void mo6286f() {
        super.mo6286f();
        this.mDrawingPreviewPlacerView.deallocateMemory();
    }

    /* JADX INFO: renamed from: x */
    public void m6338x() {
        m6335u();
        mo6286f();
        setKeyboardActionListener(KeyboardActionListener.f5539f);
        this.mGestureDetector = null;
    }

    /* JADX INFO: renamed from: a */
    public void m6303a(Key key, boolean z) {
        synchronized (this.f5040ab) {
            try {
                if (z) {
                    key.m6220af();
                    this.f5040ab.add(key);
                } else {
                    key.m6221ag();
                    this.f5040ab.remove(key);
                }
                invalidateKey(key);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public void m6339y() {
        synchronized (this.f5040ab) {
            for (Key key : this.f5040ab) {
                if (!PointerTracker.m7612a(key)) {
                    key.m6221ag();
                }
            }
            this.f5040ab.clear();
        }
    }
}
