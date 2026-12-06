package com.blackberry.inputmethod.keyboard.slideboard;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.core.utils.ResourceUtils;
import com.blackberry.inputmethod.keyboard.EnumC0963c;
import com.blackberry.inputmethod.keyboard.Key;
import com.blackberry.inputmethod.keyboard.Keyboard;
import com.blackberry.inputmethod.keyboard.PointerTracker;
import com.blackberry.inputmethod.keyboard.SimplifiedKeyboardView;
import com.blackberry.inputmethod.keyboard.internal.C1051j;
import com.blackberry.inputmethod.keyboard.internal.KeySpec;
import com.blackberry.inputmethod.p060f.IMEGestureDetector;
import com.blackberry.keyboard.R;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class NumericSubpanelKeyboardView extends SimplifiedKeyboardView implements InterfaceC1082d {

    /* JADX INFO: renamed from: d */
    private IMEGestureDetector mGestureDetector;

    /* JADX INFO: renamed from: e */
    private final C1051j f6401e;

    /* JADX INFO: renamed from: f */
    private Settings f6402f;

    @Override // com.blackberry.inputmethod.keyboard.slideboard.InterfaceC1082d
    public String getSlideBoardType() {
        return "numeric";
    }

    @Override // com.blackberry.inputmethod.keyboard.slideboard.InterfaceC1082d
    public void setListener(InterfaceC1082d.a aVar) {
    }

    public NumericSubpanelKeyboardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.mainKeyboardViewStyle);
    }

    public NumericSubpanelKeyboardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f6401e = new C1051j();
        this.f6402f = Settings.getInstance();
    }

    public void setGestureDetector(IMEGestureDetector iMEGestureDetector) {
        this.mGestureDetector = iMEGestureDetector;
    }

    @Override // com.blackberry.inputmethod.keyboard.slideboard.InterfaceC1082d
    /* JADX INFO: renamed from: a */
    public boolean mo7542a() {
        return getVisibility() == 0;
    }

    /* JADX INFO: renamed from: a */
    public void m7540a(String str) {
        Key keyM6597a;
        char cCharAt;
        Keyboard keyboard = getKeyboard();
        if (str.isEmpty() || (keyM6597a = keyboard.m6597a("currencyExtendedKeyStyle")) == null || (cCharAt = str.charAt(0)) == keyM6597a.m6232c()) {
            return;
        }
        if (keyboard.m6602a(keyM6597a, new Key(new KeySpec(String.valueOf(cCharAt), 0, cCharAt, String.valueOf(cCharAt)), KeySpec.m7444a(), EnumC0963c.HIDDEN, keyM6597a.m6244h(), 0, 9, keyM6597a.mo6216ab(), keyM6597a.mo6217ac(), keyboard.f5316l + keyM6597a.m6204Z(), keyboard.f5315k + keyM6597a.m6215aa(), keyboard.f5316l, keyboard.f5315k, "currencyExtendedKeyStyle", keyM6597a.getMoreKeys(), keyM6597a.m6249m(), keyM6597a.m6197S(), 8, keyM6597a.m6202X()))) {
            return;
        }
        C0861ab.m5534e("NumSubpanel", "Cannot replace currency key: " + cCharAt + " on keyboard");
    }

    /* JADX INFO: renamed from: a */
    public void m7541a(List<String> list) {
        Keyboard keyboard = getKeyboard();
        if (keyboard != null && list.size() == keyboard.getSortedKeys().size()) {
            List<Key> sortedKeys = keyboard.getSortedKeys();
            for (int i = 0; i < list.size(); i++) {
                Key key = sortedKeys.get(i);
                keyboard.m6602a(key, m7539a(list.get(i), key));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m7544b(List<String> list) {
        Keyboard keyboard = getKeyboard();
        if (keyboard != null && list.size() == keyboard.getSortedKeys().size()) {
            List<Key> sortedKeys = keyboard.getSortedKeys();
            for (int i = 0; i < list.size(); i++) {
                if (i != 8) {
                    Key key = sortedKeys.get(i);
                    keyboard.m6602a(key, m7539a(list.get(i), key));
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private Key m7539a(String str, Key key) {
        Keyboard keyboard = getKeyboard();
        return (keyboard == null || str.length() == 0) ? key : new Key(new KeySpec(str, 0, str.codePointAt(0), str), KeySpec.m7444a(), EnumC0963c.HIDDEN, str, 0, key.getCode(), key.mo6216ab(), key.mo6217ac(), key.m6204Z() + keyboard.f5316l, key.m6215aa() + keyboard.f5315k, keyboard.f5316l, keyboard.f5315k, key.m6243g(), null, key.m6249m(), key.m6197S(), key.m6246j(), key.m6202X());
    }

    @Override // com.blackberry.inputmethod.keyboard.slideboard.InterfaceC1082d
    /* JADX INFO: renamed from: b */
    public void mo7543b() {
        setVisibility(8);
    }

    @Override // com.blackberry.inputmethod.keyboard.slideboard.InterfaceC1082d
    /* JADX INFO: renamed from: c */
    public void mo7545c() {
        if (mo7542a()) {
            return;
        }
        setVisibility(0);
    }

    @Override // com.blackberry.inputmethod.keyboard.slideboard.InterfaceC1082d
    public int getSlideBoardWidth() {
        return ResourceUtils.m5585a(getResources()) / 2;
    }

    @Override // com.blackberry.inputmethod.keyboard.SimplifiedKeyboardView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        IMEGestureDetector iMEGestureDetector;
        PointerTracker pointerTracker = PointerTracker.getPointerTracker(motionEvent.getPointerId(motionEvent.getActionIndex()));
        if ((!this.f6401e.m7361a() || this.f6402f.getCurrent().f4159t) && !pointerTracker.m7656s() && (iMEGestureDetector = this.mGestureDetector) != null && iMEGestureDetector.m6027a(motionEvent)) {
            pointerTracker.m7481m();
            return true;
        }
        pointerTracker.processMotionEvent(motionEvent, this.f5090b);
        return true;
    }

    @Override // com.blackberry.inputmethod.keyboard.slideboard.InterfaceC1082d
    public void setXTranslation(float f) {
        setTranslationX(f);
    }
}
