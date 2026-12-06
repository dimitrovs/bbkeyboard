package com.blackberry.inputmethod.keyboard;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.blackberry.inputmethod.accessibility.AccessibilityUtils;
import com.blackberry.inputmethod.accessibility.MoreKeysKeyboardAccessibilityDelegate;
import com.blackberry.inputmethod.core.utils.C0887g;
import com.blackberry.inputmethod.keyboard.internal.KeyDrawParams;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.keyboard.C1123a;
import com.blackberry.keyboard.R;

/* JADX INFO: loaded from: classes.dex */
public class MoreKeysKeyboardView extends KeyboardView implements MoreKeysPanel {

    /* JADX INFO: renamed from: b */
    protected final KeyDetector f5078b;

    /* JADX INFO: renamed from: c */
    protected KeyboardActionListener f5079c;

    /* JADX INFO: renamed from: d */
    protected MoreKeysKeyboardAccessibilityDelegate f5080d;

    /* JADX INFO: renamed from: e */
    private final int[] mCoordinates;

    /* JADX INFO: renamed from: f */
    private final Drawable mDivider;

    /* JADX INFO: renamed from: g */
    private MoreKeysPanel.Controller mController;

    /* JADX INFO: renamed from: h */
    private int mOriginX;

    /* JADX INFO: renamed from: i */
    private int mOriginY;

    /* JADX INFO: renamed from: j */
    private Key mCurrentKey;

    /* JADX INFO: renamed from: k */
    private C0940h f5087k;

    /* JADX INFO: renamed from: l */
    private int mActivePointerId;

    public MoreKeysKeyboardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.moreKeysKeyboardViewStyle);
    }

    public MoreKeysKeyboardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mCoordinates = C0887g.m5687a();
        this.mController = f6309a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1123a.a.MoreKeysKeyboardView, i, R.style.MoreKeysKeyboardView);
        this.mDivider = typedArrayObtainStyledAttributes.getDrawable(0);
        Drawable drawable = this.mDivider;
        if (drawable != null) {
            drawable.setAlpha(128);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.f5078b = new C1070l(getResources().getDimension(R.dimen.config_more_keys_keyboard_slide_allowance));
        this.f5087k = C0940h.m6146a(context.getApplicationContext());
    }

    @Override // com.blackberry.inputmethod.keyboard.KeyboardView, android.view.View
    protected void onMeasure(int i, int i2) {
        Keyboard keyboard = getKeyboard();
        if (keyboard != null) {
            setMeasuredDimension(keyboard.f5309e + getPaddingLeft() + getPaddingRight(), keyboard.f5308d + getPaddingTop() + getPaddingBottom());
        } else {
            super.onMeasure(i, i2);
        }
    }

    @Override // com.blackberry.inputmethod.keyboard.KeyboardView
    /* JADX INFO: renamed from: a */
    protected void mo6278a(Key key, Canvas canvas, Paint paint, KeyDrawParams keyDrawParams, boolean z) {
        if (key.m6250n() && (key instanceof MoreKeysKeyboard.C0946b) && this.mDivider != null) {
            int iM6219ae = key.m6219ae();
            int iM6215aa = key.m6215aa();
            int iMin = Math.min(this.mDivider.getIntrinsicWidth(), iM6219ae);
            int intrinsicHeight = this.mDivider.getIntrinsicHeight();
            drawIcon(canvas, this.mDivider, (iM6219ae - iMin) / 2, (iM6215aa - intrinsicHeight) / 2, iMin, intrinsicHeight);
            return;
        }
        super.mo6278a(key, canvas, paint, keyDrawParams, false);
    }

    @Override // com.blackberry.inputmethod.keyboard.KeyboardView
    public void setKeyboard(Keyboard keyboard) {
        super.setKeyboard(keyboard);
        this.f5078b.setKeyboard(keyboard, -getPaddingLeft(), (-getPaddingTop()) + getVerticalCorrection());
        if (AccessibilityUtils.getInstance().m3755b()) {
            if (this.f5080d == null) {
                this.f5080d = new MoreKeysKeyboardAccessibilityDelegate(this, this.f5078b);
                this.f5080d.m3820b(R.string.spoken_open_more_keys_keyboard);
                this.f5080d.m3821c(R.string.spoken_close_more_keys_keyboard);
            }
            this.f5080d.setKeyboard(keyboard);
            return;
        }
        this.f5080d = null;
    }

    @Override // com.blackberry.inputmethod.keyboard.MoreKeysPanel
    /* JADX INFO: renamed from: a */
    public void showMoreKeysPanel(View view, MoreKeysPanel.Controller controller, int i, int i2, KeyboardActionListener keyboardActionListener) {
        this.mController = controller;
        this.f5079c = keyboardActionListener;
        View containerView = getContainerView();
        int defaultCoordX = ((i - getDefaultCoordX()) - containerView.getPaddingLeft()) - getPaddingLeft();
        int measuredHeight = (i2 - containerView.getMeasuredHeight()) + containerView.getPaddingBottom() + getPaddingBottom();
        view.getLocationInWindow(this.mCoordinates);
        int iMax = Math.max(0, Math.min(view.getMeasuredWidth() - containerView.getMeasuredWidth(), defaultCoordX)) + C0887g.m5682a(this.mCoordinates);
        int iM5690b = C0887g.m5690b(this.mCoordinates) + measuredHeight;
        containerView.setX(iMax);
        containerView.setY(iM5690b);
        this.mOriginX = defaultCoordX + containerView.getPaddingLeft();
        this.mOriginY = measuredHeight + containerView.getPaddingTop();
        controller.onShowMoreKeysPanel(this);
        MoreKeysKeyboardAccessibilityDelegate moreKeysKeyboardAccessibilityDelegate = this.f5080d;
        if (moreKeysKeyboardAccessibilityDelegate == null || !AccessibilityUtils.getInstance().m3755b()) {
            return;
        }
        moreKeysKeyboardAccessibilityDelegate.m3822e();
    }

    protected int getDefaultCoordX() {
        return ((MoreKeysKeyboard) getKeyboard()).getDefaultCoordX();
    }

    @Override // com.blackberry.inputmethod.keyboard.MoreKeysPanel
    /* JADX INFO: renamed from: a */
    public void mo6359a(int i, int i2, int i3, long j) {
        this.mActivePointerId = i3;
        this.mCurrentKey = detectKey(i, i2);
    }

    @Override // com.blackberry.inputmethod.keyboard.MoreKeysPanel
    /* JADX INFO: renamed from: b */
    public void mo6363b(int i, int i2, int i3, long j) {
        if (this.mActivePointerId != i3) {
            return;
        }
        boolean z = this.mCurrentKey != null;
        this.mCurrentKey = detectKey(i, i2);
        if (z && this.mCurrentKey == null) {
            this.mController.mo5328b();
        }
    }

    @Override // com.blackberry.inputmethod.keyboard.MoreKeysPanel
    /* JADX INFO: renamed from: c */
    public void mo6366c(int i, int i2, int i3, long j) {
        if (this.mActivePointerId != i3) {
            return;
        }
        this.mCurrentKey = detectKey(i, i2);
        Key key = this.mCurrentKey;
        if (key != null) {
            m6357c(key);
            mo5306a(this.mCurrentKey, i, i2, j);
            this.mCurrentKey = null;
        }
    }

    /* JADX INFO: renamed from: a */
    protected void mo5306a(Key key, int i, int i2, long j) {
        this.f5087k.m6169b(key.m6239e());
        int iM6232c = key.m6232c();
        if (iM6232c == -4) {
            this.f5079c.mo4065a(this.mCurrentKey.m6198T(), j);
        } else if (iM6232c != -21) {
            if (getKeyboard().hasProximityCharsCorrection(iM6232c)) {
                this.f5079c.mo4052a(iM6232c, i, i2, j, false);
            } else {
                this.f5079c.mo4052a(iM6232c, -1, -1, j, false);
            }
        }
        this.f5079c.mo4046Y();
    }

    /* JADX INFO: renamed from: a */
    private Key detectKey(int i, int i2) {
        Key key = this.mCurrentKey;
        Key keyDetectHitKey = this.f5078b.detectHitKey(i, i2);
        if (keyDetectHitKey == key) {
            return keyDetectHitKey;
        }
        if (key != null) {
            m6357c(key);
            invalidateKey(key);
        }
        if (keyDetectHitKey != null) {
            m6358d(keyDetectHitKey);
            invalidateKey(keyDetectHitKey);
        }
        return keyDetectHitKey;
    }

    /* JADX INFO: renamed from: c */
    private void m6357c(Key key) {
        key.m6221ag();
        invalidateKey(key);
    }

    /* JADX INFO: renamed from: d */
    private void m6358d(Key key) {
        key.m6220af();
        invalidateKey(key);
    }

    @Override // com.blackberry.inputmethod.keyboard.MoreKeysPanel
    /* JADX INFO: renamed from: b */
    public void mo6362b() {
        if (isShowingInParent()) {
            MoreKeysKeyboardAccessibilityDelegate moreKeysKeyboardAccessibilityDelegate = this.f5080d;
            if (moreKeysKeyboardAccessibilityDelegate != null && AccessibilityUtils.getInstance().m3755b()) {
                moreKeysKeyboardAccessibilityDelegate.m3823f();
            }
            this.mController.mo5326a();
        }
    }

    @Override // com.blackberry.inputmethod.keyboard.MoreKeysPanel
    /* JADX INFO: renamed from: c */
    public int mo6364c(int i) {
        return i - this.mOriginX;
    }

    @Override // com.blackberry.inputmethod.keyboard.MoreKeysPanel
    /* JADX INFO: renamed from: d */
    public int mo6367d(int i) {
        return i - this.mOriginY;
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        long eventTime = motionEvent.getEventTime();
        int actionIndex = motionEvent.getActionIndex();
        int x = (int) motionEvent.getX(actionIndex);
        int y = (int) motionEvent.getY(actionIndex);
        int pointerId = motionEvent.getPointerId(actionIndex);
        switch (actionMasked) {
            case 0:
            case 5:
                mo6359a(x, y, pointerId, eventTime);
                break;
            case 1:
            case 6:
                mo6366c(x, y, pointerId, eventTime);
                break;
            case 2:
                mo6363b(x, y, pointerId, eventTime);
                break;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        MoreKeysKeyboardAccessibilityDelegate moreKeysKeyboardAccessibilityDelegate = this.f5080d;
        if (moreKeysKeyboardAccessibilityDelegate != null && AccessibilityUtils.getInstance().m3756c()) {
            return moreKeysKeyboardAccessibilityDelegate.onHoverEvent(motionEvent);
        }
        return super.onHoverEvent(motionEvent);
    }

    private View getContainerView() {
        return (View) getParent();
    }

    @Override // com.blackberry.inputmethod.keyboard.MoreKeysPanel
    /* JADX INFO: renamed from: a */
    public void showInParent(ViewGroup viewGroup) {
        mo6365c();
        viewGroup.addView(getContainerView());
    }

    @Override // com.blackberry.inputmethod.keyboard.MoreKeysPanel
    /* JADX INFO: renamed from: c */
    public void mo6365c() {
        View containerView = getContainerView();
        ViewGroup viewGroup = (ViewGroup) containerView.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(containerView);
        }
    }

    @Override // com.blackberry.inputmethod.keyboard.MoreKeysPanel
    /* JADX INFO: renamed from: g */
    public boolean isShowingInParent() {
        return getContainerView().getParent() != null;
    }
}
