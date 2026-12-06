package com.blackberry.inputmethod.accessibility;

import android.content.Context;
import android.graphics.Rect;
import android.os.SystemClock;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import com.blackberry.inputmethod.core.utils.SubtypeLocaleUtils;
import com.blackberry.inputmethod.keyboard.Key;
import com.blackberry.inputmethod.keyboard.KeyDetector;
import com.blackberry.inputmethod.keyboard.Keyboard;
import com.blackberry.inputmethod.keyboard.MainKeyboardView;
import com.blackberry.inputmethod.keyboard.PointerTracker;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.a.j */
/* JADX INFO: loaded from: classes.dex */
public final class MainKeyboardAccessibilityDelegate extends KeyboardAccessibilityDelegate<MainKeyboardView> implements HandlerC0613a.a, HandlerC0614b.a, AccessibilityLongPressTimer.LongPressTimerCallback {

    /* JADX INFO: renamed from: c */
    private static final String TAG = "j";

    /* JADX INFO: renamed from: d */
    private static final SparseIntArray KEYBOARD_MODE_RES_IDS = new SparseIntArray();

    /* JADX INFO: renamed from: e */
    private int mLastKeyboardMode;

    /* JADX INFO: renamed from: f */
    private final Rect mBoundsToIgnoreHoverEvent;

    /* JADX INFO: renamed from: g */
    private long f3083g;

    /* JADX INFO: renamed from: h */
    private final int mAccessibilityHoverEventDelay;

    /* JADX INFO: renamed from: i */
    private HandlerC0613a f3085i;

    /* JADX INFO: renamed from: j */
    private final AccessibilityLongPressTimer mAccessibilityLongPressTimer;

    /* JADX INFO: renamed from: k */
    private final HandlerC0614b f3087k;

    static {
        KEYBOARD_MODE_RES_IDS.put(6, R.string.keyboard_mode_date);
        KEYBOARD_MODE_RES_IDS.put(8, R.string.keyboard_mode_date_time);
        KEYBOARD_MODE_RES_IDS.put(2, R.string.keyboard_mode_email);
        KEYBOARD_MODE_RES_IDS.put(3, R.string.keyboard_mode_im);
        KEYBOARD_MODE_RES_IDS.put(5, R.string.keyboard_mode_number);
        KEYBOARD_MODE_RES_IDS.put(4, R.string.keyboard_mode_phone);
        KEYBOARD_MODE_RES_IDS.put(0, R.string.keyboard_mode_text);
        KEYBOARD_MODE_RES_IDS.put(7, R.string.keyboard_mode_time);
        KEYBOARD_MODE_RES_IDS.put(1, R.string.keyboard_mode_url);
    }

    public MainKeyboardAccessibilityDelegate(MainKeyboardView mainKeyboardView, KeyDetector keyDetector) {
        super(mainKeyboardView, keyDetector);
        this.mLastKeyboardMode = -1;
        this.mBoundsToIgnoreHoverEvent = new Rect();
        this.mAccessibilityLongPressTimer = new AccessibilityLongPressTimer(this, mainKeyboardView.getContext());
        this.f3087k = new HandlerC0614b(this, mainKeyboardView.getContext());
        this.f3085i = new HandlerC0613a(this, mainKeyboardView.getContext());
        this.mAccessibilityHoverEventDelay = mainKeyboardView.getContext().getResources().getInteger(R.integer.config_accessibility_hover_event_delay);
    }

    @Override // com.blackberry.inputmethod.accessibility.KeyboardAccessibilityDelegate
    /* JADX INFO: renamed from: a */
    public void setKeyboard(Keyboard keyboard) {
        if (keyboard == null) {
            return;
        }
        Keyboard keyboardB = getKeyboard();
        super.setKeyboard(keyboard);
        int i = this.mLastKeyboardMode;
        this.mLastKeyboardMode = keyboard.mId.mMode;
        if (AccessibilityUtils.getInstance().m3755b()) {
            if (keyboardB == null || !keyboard.mId.mSubtype.equals(keyboardB.mId.mSubtype)) {
                m3816b(keyboard);
            } else if (keyboard.mId.mMode != i) {
                m3817c(keyboard);
            } else if (keyboard.mId.mElementId != keyboardB.mId.mElementId) {
                announceKeyboardType(keyboard, keyboardB);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m3819e() {
        m3818f();
        this.mLastKeyboardMode = -1;
    }

    /* JADX INFO: renamed from: b */
    private void m3816b(Keyboard keyboard) {
        sendWindowStateChanged(SubtypeLocaleUtils.m5613a(keyboard.mId.mSubtype));
    }

    /* JADX INFO: renamed from: c */
    private void m3817c(Keyboard keyboard) {
        Context context = ((MainKeyboardView) this.f3050a).getContext();
        int i = KEYBOARD_MODE_RES_IDS.get(keyboard.mId.mMode);
        if (i == 0) {
            return;
        }
        sendWindowStateChanged(context.getString(R.string.announce_keyboard_mode, context.getString(i)));
    }

    /* JADX INFO: renamed from: a */
    private void announceKeyboardType(Keyboard keyboard, Keyboard keyboard2) {
        int lastElementId = keyboard2.mId.mElementId;
        int resId;
        switch (keyboard.mId.mElementId) {
            case 0:
            case 2:
                if (lastElementId == 0 || lastElementId == 2) {
                    return;
                }
                resId = R.string.spoken_description_mode_alpha;
                break;
            case 1:
                if (lastElementId == 2) {
                    return;
                }
                resId = R.string.spoken_description_shiftmode_on;
                break;
            case 3:
                resId = R.string.spoken_description_shiftmode_locked;
                break;
            case 4:
                if (lastElementId == 3) {
                    return;
                }
                resId = R.string.spoken_description_shiftmode_locked;
                break;
            case 5:
            case 105:
                resId = R.string.spoken_description_mode_symbol;
                break;
            case 6:
            case 7:
            case 106:
            case 107:
                resId = R.string.spoken_description_mode_symbol_shift;
                break;
            case 9:
                resId = R.string.spoken_description_mode_phone;
                break;
            case 10:
                resId = R.string.spoken_description_mode_phone_shift;
                break;
            case 100:
                resId = R.string.spoken_description_mode_alpha;
                break;
            default:
                return;
        }
        sendWindowStateChanged(resId);
    }

    /* JADX INFO: renamed from: f */
    private void m3818f() {
        sendWindowStateChanged(R.string.announce_keyboard_hidden);
    }

    @Override // com.blackberry.inputmethod.accessibility.KeyboardAccessibilityDelegate
    /* JADX INFO: renamed from: e */
    public void mo3786e(Key key) {
        if (this.mBoundsToIgnoreHoverEvent.contains(key.getHitBox().centerX(), key.getHitBox().centerY())) {
            this.mBoundsToIgnoreHoverEvent.setEmpty();
        } else {
            super.mo3786e(key);
        }
    }

    @Override // com.blackberry.inputmethod.accessibility.KeyboardAccessibilityDelegate
    /* JADX INFO: renamed from: c */
    protected void mo3781c(MotionEvent motionEvent) {
        this.f3083g = motionEvent.getEventTime();
        super.mo3781c(motionEvent);
    }

    @Override // com.blackberry.inputmethod.accessibility.KeyboardAccessibilityDelegate
    /* JADX INFO: renamed from: e */
    protected void mo3785e(MotionEvent motionEvent) {
        long eventTime = ((long) this.mAccessibilityHoverEventDelay) - (motionEvent.getEventTime() - this.f3083g);
        if (eventTime <= 0) {
            super.mo3785e(motionEvent);
            return;
        }
        this.mAccessibilityLongPressTimer.cancelLongPress();
        this.f3087k.m3739a();
        Key keyC = getLastHoverKey();
        Key keyA = getHoverKeyOf(motionEvent);
        if (keyA != keyC && keyC != null) {
            mo3789h(keyC);
        }
        if (keyA != null) {
            mo3789h(keyA);
            this.f3085i.m3736a(eventTime);
            this.f3085i.m3737a(keyA);
        }
        m3784d((Key) null);
    }

    @Override // com.blackberry.inputmethod.accessibility.HandlerC0613a.a
    /* JADX INFO: renamed from: a */
    public void mo3738a(Key key) {
        mo3786e(key);
    }

    @Override // com.blackberry.inputmethod.accessibility.KeyboardAccessibilityDelegate
    /* JADX INFO: renamed from: f */
    protected void mo3787f(Key key) {
        int iCenterX = key.getHitBox().centerX();
        int iCenterY = key.getHitBox().centerY();
        this.mAccessibilityLongPressTimer.cancelLongPress();
        this.f3087k.m3739a();
        if (this.mBoundsToIgnoreHoverEvent.contains(iCenterX, iCenterY)) {
            return;
        }
        this.mBoundsToIgnoreHoverEvent.setEmpty();
        super.mo3787f(key);
        if (key.m6260x()) {
            this.mAccessibilityLongPressTimer.startLongPress(key);
        } else if (key.m6257u()) {
            this.f3087k.m3740a(key);
        }
    }

    @Override // com.blackberry.inputmethod.accessibility.KeyboardAccessibilityDelegate
    /* JADX INFO: renamed from: h */
    protected void mo3789h(Key key) {
        this.mAccessibilityLongPressTimer.cancelLongPress();
        this.f3087k.m3739a();
        super.mo3789h(key);
    }

    @Override // com.blackberry.inputmethod.accessibility.KeyboardAccessibilityDelegate, com.blackberry.inputmethod.accessibility.AccessibilityLongPressTimer.LongPressTimerCallback
    /* JADX INFO: renamed from: c */
    public void performLongClickOn(Key key) {
        PointerTracker pointerTracker = PointerTracker.getPointerTracker(0);
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, key.getHitBox().centerX(), key.getHitBox().centerY(), 0);
        pointerTracker.processMotionEvent(motionEventObtain, this.f3051b);
        pointerTracker.m7658u();
        motionEventObtain.recycle();
        ((MainKeyboardView) this.f3050a).mo6315c(pointerTracker);
        if (pointerTracker.m7657t()) {
            this.mBoundsToIgnoreHoverEvent.setEmpty();
            return;
        }
        this.mBoundsToIgnoreHoverEvent.set(key.getHitBox());
        if (key.m6196R()) {
            String strM3770a = KeyCodeDescriptionMapper.getInstance().m3770a(((MainKeyboardView) this.f3050a).getContext(), key.getMoreKeys()[0].m7445b());
            if (strM3770a != null) {
                sendWindowStateChanged(strM3770a);
            }
        }
    }

    @Override // com.blackberry.inputmethod.accessibility.HandlerC0614b.a
    /* JADX INFO: renamed from: b */
    public void mo3742b(Key key) {
        PointerTracker pointerTracker = PointerTracker.getPointerTracker(0);
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, key.getHitBox().centerX(), key.getHitBox().centerY(), 0);
        pointerTracker.processMotionEvent(motionEventObtain, this.f3051b);
        pointerTracker.m7661x();
        motionEventObtain.recycle();
        pointerTracker.onKeyRepeat(key.m6232c(), 1);
        if (pointerTracker.m7657t()) {
            this.mBoundsToIgnoreHoverEvent.setEmpty();
        } else {
            this.mBoundsToIgnoreHoverEvent.set(key.getHitBox());
        }
    }
}
