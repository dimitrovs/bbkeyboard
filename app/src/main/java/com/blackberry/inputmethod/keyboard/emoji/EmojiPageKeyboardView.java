package com.blackberry.inputmethod.keyboard.emoji;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import com.blackberry.inputmethod.accessibility.AccessibilityUtils;
import com.blackberry.inputmethod.accessibility.KeyboardAccessibilityDelegate;
import com.blackberry.inputmethod.core.AudioAndHapticFeedbackManager;
import com.blackberry.inputmethod.core.utils.C0887g;
import com.blackberry.inputmethod.keyboard.Key;
import com.blackberry.inputmethod.keyboard.KeyDetector;
import com.blackberry.inputmethod.keyboard.Keyboard;
import com.blackberry.inputmethod.keyboard.KeyboardSwitcher;
import com.blackberry.inputmethod.keyboard.KeyboardView;
import com.blackberry.inputmethod.keyboard.MoreKeysKeyboard;
import com.blackberry.inputmethod.keyboard.MoreKeysKeyboardView;
import com.blackberry.inputmethod.keyboard.MoreKeysPanel;
import com.blackberry.inputmethod.keyboard.PointerTracker;
import com.blackberry.inputmethod.keyboard.internal.DrawingPreviewPlacerView;
import com.blackberry.inputmethod.keyboard.internal.HandlerC1045d;
import com.blackberry.inputmethod.keyboard.internal.HandlerC1049h;
import com.blackberry.inputmethod.keyboard.internal.KeyPreviewChoreographer;
import com.blackberry.inputmethod.keyboard.internal.KeyPreviewDrawParams;
import com.blackberry.inputmethod.keyboard.internal.TimerHandler;
import com.blackberry.keyboard.C1123a;
import com.blackberry.keyboard.R;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class EmojiPageKeyboardView extends KeyboardView implements GestureDetector.OnGestureListener, TimerHandler.a, HandlerC1049h.a, MoreKeysPanel.Controller, PointerTracker.a, PointerTracker.b {

    /* JADX INFO: renamed from: m */
    private static final OnKeyEventListener EMPTY_LISTENER = new OnKeyEventListener() { // from class: com.blackberry.inputmethod.keyboard.emoji.EmojiPageKeyboardView.1
        @Override // com.blackberry.inputmethod.keyboard.emoji.EmojiPageKeyboardView.OnKeyEventListener
        /* JADX INFO: renamed from: a */
        public void mo6627a(Key key) {
        }

        @Override // com.blackberry.inputmethod.keyboard.emoji.EmojiPageKeyboardView.OnKeyEventListener
        /* JADX INFO: renamed from: b */
        public void mo6628b(Key key) {
        }
    };

    /* JADX INFO: renamed from: b */
    private KeyPreviewDrawParams f5339b;

    /* JADX INFO: renamed from: c */
    private View f5340c;

    /* JADX INFO: renamed from: d */
    private boolean f5341d;

    /* JADX INFO: renamed from: e */
    private final Paint f5342e;

    /* JADX INFO: renamed from: f */
    private final int[] f5343f;

    /* JADX INFO: renamed from: g */
    private TimerHandler f5344g;

    /* JADX INFO: renamed from: h */
    private MoreKeysPanel f5345h;

    /* JADX INFO: renamed from: i */
    private final DrawingPreviewPlacerView f5346i;

    /* JADX INFO: renamed from: j */
    private final HandlerC1045d f5347j;

    /* JADX INFO: renamed from: k */
    private final KeyPreviewChoreographer f5348k;

    /* JADX INFO: renamed from: l */
    private Key f5349l;

    /* JADX INFO: renamed from: n */
    private OnKeyEventListener mListener;

    /* JADX INFO: renamed from: o */
    private final KeyDetector mKeyDetector;

    /* JADX INFO: renamed from: p */
    private final GestureDetector mGestureDetector;

    /* JADX INFO: renamed from: q */
    private KeyboardAccessibilityDelegate<EmojiPageKeyboardView> mAccessibilityDelegate;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.emoji.EmojiPageKeyboardView$a */
    public interface OnKeyEventListener {
        /* JADX INFO: renamed from: a */
        void mo6627a(Key key);

        /* JADX INFO: renamed from: b */
        void mo6628b(Key key);
    }

    @Override // com.blackberry.inputmethod.keyboard.PointerTracker.a
    /* JADX INFO: renamed from: a */
    public void mo6304a(PointerTracker pointerTracker) {
    }

    @Override // com.blackberry.inputmethod.keyboard.PointerTracker.a
    /* JADX INFO: renamed from: b */
    public void mo6311b(PointerTracker pointerTracker) {
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.TimerHandler.a
    /* JADX INFO: renamed from: c */
    public void mo6315c(PointerTracker pointerTracker) {
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return true;
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.TimerHandler.a
    /* JADX INFO: renamed from: g */
    public void mo6321g() {
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.TimerHandler.a
    /* JADX INFO: renamed from: h */
    public void mo6322h() {
    }

    @Override // com.blackberry.inputmethod.keyboard.PointerTracker.a
    /* JADX INFO: renamed from: j */
    public void mo6324j() {
    }

    @Override // com.blackberry.inputmethod.keyboard.PointerTracker.b
    /* JADX INFO: renamed from: k */
    public boolean mo6325k() {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // com.blackberry.inputmethod.keyboard.MoreKeysPanel.Controller
    /* JADX INFO: renamed from: a */
    public void onShowMoreKeysPanel(MoreKeysPanel moreKeysPanel) {
        m6621n();
        moreKeysPanel.showInParent(this.f5346i);
        this.f5345h = moreKeysPanel;
        releaseCurrentKey(true);
    }

    /* JADX INFO: renamed from: c */
    public boolean m6624c() {
        MoreKeysPanel moreKeysPanel = this.f5345h;
        return moreKeysPanel != null && moreKeysPanel.isShowingInParent();
    }

    @Override // com.blackberry.inputmethod.keyboard.MoreKeysPanel.Controller
    /* JADX INFO: renamed from: a */
    public void mo5326a() {
        releaseCurrentKey(false);
        if (m6624c()) {
            this.f5345h.mo6365c();
            this.f5345h = null;
        }
    }

    @Override // com.blackberry.inputmethod.keyboard.MoreKeysPanel.Controller
    /* JADX INFO: renamed from: b */
    public void mo5328b() {
        PointerTracker.m7642n();
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.HandlerC1049h.a
    /* JADX INFO: renamed from: d */
    public void mo6318d(Key key) {
        this.f5348k.dismissKeyPreview(key, false);
        invalidateKey(key);
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.HandlerC1049h.a
    /* JADX INFO: renamed from: i */
    public void mo6323i() {
        this.f5348k.dismissAllKeyPreviews();
        PointerTracker.m7641j();
    }

    @Override // com.blackberry.inputmethod.keyboard.PointerTracker.a
    /* JADX INFO: renamed from: c */
    public void mo6314c(Key key) {
        Keyboard keyboard;
        if (key == null || key.m6258v() || (keyboard = getKeyboard()) == null) {
            return;
        }
        KeyPreviewDrawParams keyPreviewDrawParams = this.f5339b;
        if (!keyPreviewDrawParams.isPopupEnabled()) {
            keyPreviewDrawParams.setVisibleOffset(-keyboard.f5315k);
            return;
        }
        m6621n();
        getLocationInWindow(this.f5343f);
        this.f5348k.placeAndShowKeyPreview(key, keyboard.mIconsSet, this.f4989a_, getWidth(), this.f5343f, this.f5346i, isHardwareAccelerated());
    }

    @Override // com.blackberry.inputmethod.keyboard.PointerTracker.a
    /* JADX INFO: renamed from: e */
    public void mo6320e(Key key) {
        this.f5348k.dismissKeyPreview(key, true);
    }

    public EmojiPageKeyboardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.keyboardViewStyle);
    }

    public EmojiPageKeyboardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f5339b = null;
        this.f5340c = null;
        this.f5342e = new Paint();
        this.f5343f = C0887g.m5687a();
        this.mListener = EMPTY_LISTENER;
        this.mKeyDetector = new KeyDetector();
        this.mGestureDetector = new GestureDetector(context, this);
        this.mGestureDetector.setIsLongpressEnabled(true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1123a.a.MainKeyboardView, i, R.style.MainKeyboardView);
        this.f5339b = new KeyPreviewDrawParams(typedArrayObtainStyledAttributes);
        this.f5340c = LayoutInflater.from(getContext()).inflate(typedArrayObtainStyledAttributes.getResourceId(51, 0), (ViewGroup) null);
        this.f5346i = new DrawingPreviewPlacerView(context, attributeSet);
        int i2 = typedArrayObtainStyledAttributes.getInt(4, 0);
        this.f5342e.setColor(-16777216);
        this.f5344g = new TimerHandler(this, typedArrayObtainStyledAttributes.getInt(29, 0));
        this.f5342e.setAlpha(i2);
        this.f5348k = new KeyPreviewChoreographer(this.f5339b);
        this.f5347j = new HandlerC1045d(typedArrayObtainStyledAttributes.getInt(14, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: n */
    private void m6621n() {
        getLocationInWindow(this.f5343f);
        this.f5346i.setKeyboardViewGeometry(this.f5343f, getWidth(), getHeight());
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m6622o();
    }

    private ViewGroup getWindowContentView() {
        View rootView = getRootView();
        if (rootView != null) {
            return (ViewGroup) rootView.findViewById(android.R.id.content);
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    private void m6622o() {
        ViewGroup windowContentView = getWindowContentView();
        if (windowContentView == null || windowContentView.findViewById(this.f5346i.getId()) == null) {
            return;
        }
        windowContentView.addView(this.f5346i);
    }

    @Override // com.blackberry.inputmethod.keyboard.KeyboardView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getWindowContentView().removeView(this.f5346i);
        this.f5346i.removeAllViews();
        m6625l();
    }

    /* JADX INFO: renamed from: l */
    public void m6625l() {
        m6623p();
        mo6286f();
    }

    /* JADX INFO: renamed from: p */
    private void m6623p() {
        this.f5344g.m7119j();
        this.f5347j.mo7330a();
        mo6323i();
        mo6324j();
        PointerTracker.m7642n();
        PointerTracker.m7597a();
        this.f5344g.removeCallbacksAndMessages(null);
        this.f5347j.removeCallbacksAndMessages(null);
    }

    @Override // com.blackberry.inputmethod.keyboard.KeyboardView
    /* JADX INFO: renamed from: f */
    public void mo6286f() {
        super.mo6286f();
        this.f5346i.deallocateMemory();
    }

    public void setOnKeyEventListener(OnKeyEventListener onKeyEventListener) {
        this.mListener = onKeyEventListener;
    }

    @Override // com.blackberry.inputmethod.keyboard.KeyboardView
    public void setKeyboard(Keyboard keyboard) {
        this.f5344g.m7112d();
        super.setKeyboard(keyboard);
        this.mKeyDetector.setKeyboard(keyboard, 0.0f, 0.0f);
        if (AccessibilityUtils.getInstance().m3755b()) {
            if (this.mAccessibilityDelegate == null) {
                this.mAccessibilityDelegate = new KeyboardAccessibilityDelegate<>(this, this.mKeyDetector);
            }
            this.mAccessibilityDelegate.setKeyboard(keyboard);
            return;
        }
        this.mAccessibilityDelegate = null;
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        KeyboardAccessibilityDelegate<EmojiPageKeyboardView> keyboardAccessibilityDelegate = this.mAccessibilityDelegate;
        if (keyboardAccessibilityDelegate != null && AccessibilityUtils.getInstance().m3756c()) {
            return keyboardAccessibilityDelegate.onHoverEvent(motionEvent);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isShown()) {
            Key key = getKey(motionEvent);
            switch (motionEvent.getActionMasked()) {
                case 0:
                    this.f5349l = key;
                    break;
                case 1:
                    m6626m();
                    break;
                case 2:
                    Key key2 = this.f5349l;
                    if (key2 == null || !key2.equals(key)) {
                        m6626m();
                    }
                    break;
            }
        }
        if (this.mGestureDetector.onTouchEvent(motionEvent)) {
            return true;
        }
        return m6619a(motionEvent);
    }

    /* JADX INFO: renamed from: a */
    private boolean m6619a(MotionEvent motionEvent) {
        GestureDetector gestureDetector;
        PointerTracker pointerTracker = PointerTracker.getPointerTracker(motionEvent.getPointerId(motionEvent.getActionIndex()));
        if (!m6624c() && (gestureDetector = this.mGestureDetector) != null && gestureDetector.onTouchEvent(motionEvent)) {
            pointerTracker.m7481m();
        } else {
            if (m6624c()) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            pointerTracker.processMotionEvent(motionEvent, this.mKeyDetector);
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    private Key getKey(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        return this.mKeyDetector.detectHitKey((int) motionEvent.getX(actionIndex), (int) motionEvent.getY(actionIndex));
    }

    @Override // com.blackberry.inputmethod.keyboard.KeyboardView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f5341d) {
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.f5342e);
        }
    }

    /* JADX INFO: renamed from: a */
    private void releaseCurrentKey(boolean z) {
        boolean z2 = this.f5341d != z;
        this.f5341d = z;
        if (z2) {
            m6285e();
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        Key key = getKey(motionEvent);
        if (key == null) {
            return false;
        }
        this.f5349l = key;
        key.m6220af();
        invalidateKey(key);
        AudioAndHapticFeedbackManager.getInstance().performHapticAndAudioFeedback(key.m6232c(), this);
        this.mListener.mo6627a(key);
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        Key key = getKey(motionEvent);
        if (key == null) {
            return false;
        }
        key.m6221ag();
        invalidateKey(key);
        this.mListener.mo6628b(key);
        m6626m();
        return true;
    }

    /* JADX INFO: renamed from: m */
    public void m6626m() {
        Keyboard keyboard = getKeyboard();
        if (keyboard != null) {
            List<Key> sortedKeys = keyboard.getSortedKeys();
            for (int i = 0; i < sortedKeys.size(); i++) {
                sortedKeys.get(i).m6221ag();
            }
            m6285e();
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        Key key = getKey(motionEvent);
        if (key == null) {
            return;
        }
        MoreKeysKeyboard moreKeysKeyboardBuild = new MoreKeysKeyboard.C0945a(getContext(), key, getKeyboard(), false, this.f5339b.getVisibleWidth(), this.f5339b.getVisibleHeight(), newLabelPaint(key)).build();
        View view = this.f5340c;
        MoreKeysKeyboardView moreKeysKeyboardView = (MoreKeysKeyboardView) view.findViewById(R.id.more_keys_keyboard_view);
        moreKeysKeyboardView.setKeyboard(moreKeysKeyboardBuild);
        view.measure(-2, -2);
        moreKeysKeyboardView.showMoreKeysPanel(this, this, key.mo6216ab() + (key.m6204Z() / 2), key.mo6217ac(), KeyboardSwitcher.getInstance().m6793W());
        PointerTracker.getPointerTracker(motionEvent.getPointerId(motionEvent.getActionIndex())).onShowMoreKeysPanel(moreKeysKeyboardView);
        mo6318d(key);
    }
}
