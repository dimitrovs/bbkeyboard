package com.blackberry.inputmethod.core;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.blackberry.inputmethod.accessibility.AccessibilityUtils;
import com.blackberry.inputmethod.core.suggestions.SuggestionStripView;
import com.blackberry.inputmethod.keyboard.MainKeyboardView;
import com.blackberry.keyboard.R;

/* JADX INFO: loaded from: classes.dex */
public final class InputView extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    private final Rect mInputViewRect;

    /* JADX INFO: renamed from: b */
    private MainKeyboardView mMainKeyboardView;

    /* JADX INFO: renamed from: c */
    private KeyboardTopPaddingForwarder mKeyboardTopPaddingForwarder;

    /* JADX INFO: renamed from: d */
    private MoreSuggestionsViewCanceler mMoreSuggestionsViewCanceler;

    /* JADX INFO: renamed from: e */
    private MotionEventForwarder<?, ?> mActiveForwarder;

    public InputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.mInputViewRect = new Rect();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        SuggestionStripView suggestionStripView = (SuggestionStripView) findViewById(R.id.suggestion_strip_view);
        this.mMainKeyboardView = (MainKeyboardView) findViewById(R.id.keyboard_view);
        this.mKeyboardTopPaddingForwarder = new KeyboardTopPaddingForwarder(this.mMainKeyboardView, suggestionStripView);
        this.mMoreSuggestionsViewCanceler = new MoreSuggestionsViewCanceler(this.mMainKeyboardView, suggestionStripView);
    }

    public void setKeyboardTopPadding(int i) {
        this.mKeyboardTopPaddingForwarder.setKeyboardTopPadding(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (AccessibilityUtils.getInstance().m3756c() && this.mMainKeyboardView.m6327m()) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Rect rect = this.mInputViewRect;
        getGlobalVisibleRect(rect);
        int actionIndex = motionEvent.getActionIndex();
        int x = ((int) motionEvent.getX(actionIndex)) + rect.left;
        int y = ((int) motionEvent.getY(actionIndex)) + rect.top;
        if (this.mKeyboardTopPaddingForwarder.m4214a(x, y, motionEvent)) {
            this.mActiveForwarder = this.mKeyboardTopPaddingForwarder;
            return true;
        }
        if (this.mMoreSuggestionsViewCanceler.m4214a(x, y, motionEvent)) {
            this.mActiveForwarder = this.mMoreSuggestionsViewCanceler;
            return true;
        }
        this.mActiveForwarder = null;
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.mActiveForwarder == null) {
            return super.onTouchEvent(motionEvent);
        }
        Rect rect = this.mInputViewRect;
        getGlobalVisibleRect(rect);
        int actionIndex = motionEvent.getActionIndex();
        return this.mActiveForwarder.m4215b(((int) motionEvent.getX(actionIndex)) + rect.left, ((int) motionEvent.getY(actionIndex)) + rect.top, motionEvent);
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.InputView$c */
    private static abstract class MotionEventForwarder<SenderView extends View, ReceiverView extends View> {

        /* JADX INFO: renamed from: a */
        protected final SenderView f3308a;

        /* JADX INFO: renamed from: b */
        protected final ReceiverView f3309b;

        /* JADX INFO: renamed from: c */
        protected final Rect mEventSendingRect = new Rect();

        /* JADX INFO: renamed from: d */
        protected final Rect mEventReceivingRect = new Rect();

        /* JADX INFO: renamed from: a */
        protected void onForwardingEvent(MotionEvent motionEvent) {
        }

        /* JADX INFO: renamed from: a */
        protected abstract boolean needsToForward(int i, int i2);

        public MotionEventForwarder(SenderView senderview, ReceiverView receiverview) {
            this.f3308a = senderview;
            this.f3309b = receiverview;
        }

        /* JADX INFO: renamed from: c */
        protected int m4216c(int i) {
            return i - this.mEventReceivingRect.left;
        }

        /* JADX INFO: renamed from: b */
        protected int translateY(int i) {
            return i - this.mEventReceivingRect.top;
        }

        /* JADX INFO: renamed from: a */
        public boolean m4214a(int i, int i2, MotionEvent motionEvent) {
            if (this.f3308a.getVisibility() != 0 || this.f3309b.getVisibility() != 0) {
                return false;
            }
            this.f3308a.getGlobalVisibleRect(this.mEventSendingRect);
            return this.mEventSendingRect.contains(i, i2) && motionEvent.getActionMasked() == 0 && needsToForward(i, i2);
        }

        /* JADX INFO: renamed from: b */
        public boolean m4215b(int i, int i2, MotionEvent motionEvent) {
            this.f3309b.getGlobalVisibleRect(this.mEventReceivingRect);
            motionEvent.setLocation(m4216c(i), translateY(i2));
            this.f3309b.dispatchTouchEvent(motionEvent);
            onForwardingEvent(motionEvent);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.InputView$a */
    private static class KeyboardTopPaddingForwarder extends MotionEventForwarder<MainKeyboardView, SuggestionStripView> {

        /* JADX INFO: renamed from: e */
        private int mKeyboardTopPadding;

        public KeyboardTopPaddingForwarder(MainKeyboardView mainKeyboardView, SuggestionStripView suggestionStripView) {
            super(mainKeyboardView, suggestionStripView);
        }

        /* JADX INFO: renamed from: a */
        public void setKeyboardTopPadding(int i) {
            this.mKeyboardTopPadding = i;
        }

        /* JADX INFO: renamed from: d */
        private boolean isInKeyboardTopPadding(int i) {
            return i < this.mEventSendingRect.top + this.mKeyboardTopPadding;
        }

        @Override // com.blackberry.inputmethod.core.InputView.MotionEventForwarder
        /* JADX INFO: renamed from: a */
        protected boolean needsToForward(int i, int i2) {
            return ((View) ((MainKeyboardView) this.f3308a).getParent()).getVisibility() == 0 && isInKeyboardTopPadding(i2);
        }

        @Override // com.blackberry.inputmethod.core.InputView.MotionEventForwarder
        /* JADX INFO: renamed from: b */
        protected int translateY(int i) {
            int iTranslateY = super.translateY(i);
            return isInKeyboardTopPadding(i) ? Math.min(iTranslateY, this.mEventReceivingRect.height() - 1) : iTranslateY;
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.InputView$b */
    private static class MoreSuggestionsViewCanceler extends MotionEventForwarder<MainKeyboardView, SuggestionStripView> {
        public MoreSuggestionsViewCanceler(MainKeyboardView mainKeyboardView, SuggestionStripView suggestionStripView) {
            super(mainKeyboardView, suggestionStripView);
        }

        @Override // com.blackberry.inputmethod.core.InputView.MotionEventForwarder
        /* JADX INFO: renamed from: a */
        protected boolean needsToForward(int i, int i2) {
            return ((SuggestionStripView) this.f3309b).m5323e() && this.mEventSendingRect.contains(i, i2);
        }

        @Override // com.blackberry.inputmethod.core.InputView.MotionEventForwarder
        /* JADX INFO: renamed from: a */
        protected void onForwardingEvent(MotionEvent motionEvent) {
            if (motionEvent.getActionMasked() == 0) {
                ((SuggestionStripView) this.f3309b).m5324f();
            }
        }
    }
}
