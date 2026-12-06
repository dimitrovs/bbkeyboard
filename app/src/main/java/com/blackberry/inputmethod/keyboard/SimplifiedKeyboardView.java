package com.blackberry.inputmethod.keyboard;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.blackberry.inputmethod.accessibility.AccessibilityUtils;
import com.blackberry.inputmethod.accessibility.KeyboardAccessibilityDelegate;
import com.blackberry.inputmethod.core.AudioAndHapticFeedbackManager;
import com.blackberry.keyboard.R;

/* JADX INFO: loaded from: classes.dex */
public class SimplifiedKeyboardView extends KeyboardView {

    /* JADX INFO: renamed from: e */
    private static final InterfaceC0949a f5089e = new InterfaceC0949a() { // from class: com.blackberry.inputmethod.keyboard.SimplifiedKeyboardView.1
        @Override // com.blackberry.inputmethod.keyboard.SimplifiedKeyboardView.InterfaceC0949a
        /* JADX INFO: renamed from: a */
        public void mo6374a(Key key) {
        }

        @Override // com.blackberry.inputmethod.keyboard.SimplifiedKeyboardView.InterfaceC0949a
        /* JADX INFO: renamed from: a */
        public void mo6375a(Key key, boolean z) {
        }

        @Override // com.blackberry.inputmethod.keyboard.SimplifiedKeyboardView.InterfaceC0949a
        /* JADX INFO: renamed from: b */
        public void mo6376b(Key key) {
        }
    };

    /* JADX INFO: renamed from: b */
    protected final KeyDetector f5090b;

    /* JADX INFO: renamed from: c */
    protected KeyboardAccessibilityDelegate<SimplifiedKeyboardView> f5091c;

    /* JADX INFO: renamed from: d */
    private C1069k f5092d;

    /* JADX INFO: renamed from: f */
    private InterfaceC0949a f5093f;

    /* JADX INFO: renamed from: g */
    private Key f5094g;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.SimplifiedKeyboardView$a */
    public interface InterfaceC0949a {
        /* JADX INFO: renamed from: a */
        void mo6374a(Key key);

        /* JADX INFO: renamed from: a */
        void mo6375a(Key key, boolean z);

        /* JADX INFO: renamed from: b */
        void mo6376b(Key key);
    }

    public SimplifiedKeyboardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.mainKeyboardViewStyle);
    }

    public SimplifiedKeyboardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f5090b = new KeyDetector();
        this.f5092d = new C1069k();
        this.f5093f = f5089e;
    }

    @Override // com.blackberry.inputmethod.keyboard.KeyboardView
    public void setKeyboard(Keyboard keyboard) {
        super.setKeyboard(keyboard);
        this.f5090b.setKeyboard(keyboard, 0.0f, 0.0f);
        if (AccessibilityUtils.getInstance().m3755b()) {
            if (this.f5091c == null) {
                this.f5091c = new KeyboardAccessibilityDelegate<>(this, this.f5090b);
            }
            this.f5091c.setKeyboard(keyboard);
            return;
        }
        this.f5091c = null;
    }

    public void setOnKeyEventListener(InterfaceC0949a interfaceC0949a) {
        if (interfaceC0949a != null) {
            this.f5093f = interfaceC0949a;
        } else {
            this.f5093f = f5089e;
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        KeyboardAccessibilityDelegate<SimplifiedKeyboardView> keyboardAccessibilityDelegate = this.f5091c;
        if (keyboardAccessibilityDelegate != null && AccessibilityUtils.getInstance().m3756c()) {
            return keyboardAccessibilityDelegate.onHoverEvent(motionEvent);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isShown()) {
            return true;
        }
        final Key keyM6369a = m6369a(motionEvent);
        Key key = this.f5094g;
        if (key != null && !key.equals(keyM6369a)) {
            m6371a(false);
        }
        switch (motionEvent.getActionMasked()) {
            case 0:
                this.f5092d.m7474b();
                if (keyM6369a != null && keyM6369a.m6181C()) {
                    this.f5092d.m7473a(new C1069k.a() { // from class: com.blackberry.inputmethod.keyboard.SimplifiedKeyboardView.2
                        @Override // com.blackberry.inputmethod.keyboard.C1069k.a
                        /* JADX INFO: renamed from: a */
                        public void mo6377a() {
                            SimplifiedKeyboardView.this.m6372c(keyM6369a);
                        }
                    });
                    this.f5092d.m7471a();
                }
                m6373d(keyM6369a);
                break;
            case 1:
                this.f5092d.m7474b();
                m6372c(keyM6369a);
                break;
            case 2:
                break;
            default:
                m6371a(false);
                break;
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    private Key m6369a(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        Key keyDetectHitKey = this.f5090b.detectHitKey((int) motionEvent.getX(actionIndex), (int) motionEvent.getY(actionIndex));
        if (keyDetectHitKey == null || keyDetectHitKey.m6222ah() || isIncognitoToggleKey(keyDetectHitKey)) {
            return keyDetectHitKey;
        }
        return null;
    }

    // Not in the original app: the key whose long press toggles incognito mode keeps receiving
    // touches while it is disabled, so the long press works even when its own action is unavailable.
    // Listeners must ignore a plain tap on a disabled key.
    private static boolean isIncognitoToggleKey(Key key) {
        return key.m6181C() && key.m6235d() == com.blackberry.inputmethod.core.IncognitoMode.CODE_TOGGLE;
    }

    /* JADX INFO: renamed from: a */
    private boolean m6371a(boolean z) {
        Key key = this.f5094g;
        if (key == null) {
            return false;
        }
        key.m6221ag();
        invalidateKey(this.f5094g);
        if (this.f5092d.m7475c() == 2 && z) {
            this.f5093f.mo6376b(this.f5094g);
        } else {
            this.f5093f.mo6375a(this.f5094g, z);
        }
        this.f5094g = null;
        return true;
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        if (i != 0) {
            m6371a(false);
        }
        super.onVisibilityChanged(view, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m6372c(Key key) {
        Key key2 = this.f5094g;
        if (key2 != null) {
            m6371a(key2.equals(key));
        }
    }

    /* JADX INFO: renamed from: d */
    private void m6373d(Key key) {
        this.f5094g = key;
        if (key != null && !key.m6222ah()) {
            // Disabled key tracked only for its long press: no pressed look, sound or vibration.
            return;
        }
        if (key != null) {
            key.m6220af();
            invalidateKey(key);
            AudioAndHapticFeedbackManager.getInstance().performHapticAndAudioFeedback(key.m6232c(), this);
            this.f5093f.mo6374a(key);
        }
    }
}
