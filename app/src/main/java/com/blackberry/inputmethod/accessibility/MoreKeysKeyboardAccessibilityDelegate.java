package com.blackberry.inputmethod.accessibility;

import android.graphics.Rect;
import android.view.MotionEvent;
import com.blackberry.inputmethod.keyboard.Key;
import com.blackberry.inputmethod.keyboard.KeyDetector;
import com.blackberry.inputmethod.keyboard.MoreKeysKeyboardView;
import com.blackberry.inputmethod.keyboard.PointerTracker;

/* JADX INFO: renamed from: com.blackberry.inputmethod.a.k */
/* JADX INFO: loaded from: classes.dex */
public class MoreKeysKeyboardAccessibilityDelegate extends KeyboardAccessibilityDelegate<MoreKeysKeyboardView> {

    /* JADX INFO: renamed from: c */
    private static final String TAG = "k";

    /* JADX INFO: renamed from: d */
    private final Rect mMoreKeysKeyboardValidBounds;

    /* JADX INFO: renamed from: e */
    private int mOpenAnnounceResId;

    /* JADX INFO: renamed from: f */
    private int mCloseAnnounceResId;

    public MoreKeysKeyboardAccessibilityDelegate(MoreKeysKeyboardView moreKeysKeyboardView, KeyDetector keyDetector) {
        super(moreKeysKeyboardView, keyDetector);
        this.mMoreKeysKeyboardValidBounds = new Rect();
    }

    /* JADX INFO: renamed from: b */
    public void m3820b(int i) {
        this.mOpenAnnounceResId = i;
    }

    /* JADX INFO: renamed from: c */
    public void m3821c(int i) {
        this.mCloseAnnounceResId = i;
    }

    /* JADX INFO: renamed from: e */
    public void m3822e() {
        sendWindowStateChanged(this.mOpenAnnounceResId);
    }

    /* JADX INFO: renamed from: f */
    public void m3823f() {
        sendWindowStateChanged(this.mCloseAnnounceResId);
    }

    @Override // com.blackberry.inputmethod.accessibility.KeyboardAccessibilityDelegate
    /* JADX INFO: renamed from: c */
    protected void mo3781c(MotionEvent motionEvent) {
        super.mo3781c(motionEvent);
        int actionIndex = motionEvent.getActionIndex();
        ((MoreKeysKeyboardView) this.f3050a).mo6359a((int) motionEvent.getX(actionIndex), (int) motionEvent.getY(actionIndex), motionEvent.getPointerId(actionIndex), motionEvent.getEventTime());
    }

    @Override // com.blackberry.inputmethod.accessibility.KeyboardAccessibilityDelegate
    /* JADX INFO: renamed from: d */
    protected void mo3783d(MotionEvent motionEvent) {
        super.mo3783d(motionEvent);
        int actionIndex = motionEvent.getActionIndex();
        ((MoreKeysKeyboardView) this.f3050a).mo6363b((int) motionEvent.getX(actionIndex), (int) motionEvent.getY(actionIndex), motionEvent.getPointerId(actionIndex), motionEvent.getEventTime());
    }

    @Override // com.blackberry.inputmethod.accessibility.KeyboardAccessibilityDelegate
    /* JADX INFO: renamed from: e */
    protected void mo3785e(MotionEvent motionEvent) {
        Key keyC = getLastHoverKey();
        if (keyC != null) {
            super.mo3789h(keyC);
        }
        m3784d((Key) null);
        int actionIndex = motionEvent.getActionIndex();
        int x = (int) motionEvent.getX(actionIndex);
        int y = (int) motionEvent.getY(actionIndex);
        int pointerId = motionEvent.getPointerId(actionIndex);
        long eventTime = motionEvent.getEventTime();
        this.mMoreKeysKeyboardValidBounds.set(0, 0, ((MoreKeysKeyboardView) this.f3050a).getWidth(), ((MoreKeysKeyboardView) this.f3050a).getHeight());
        this.mMoreKeysKeyboardValidBounds.inset(1, 1);
        if (this.mMoreKeysKeyboardValidBounds.contains(x, y)) {
            ((MoreKeysKeyboardView) this.f3050a).mo6366c(x, y, pointerId, eventTime);
            PointerTracker.m7642n();
        } else {
            PointerTracker.m7642n();
        }
    }
}
