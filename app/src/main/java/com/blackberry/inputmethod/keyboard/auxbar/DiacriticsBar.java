package com.blackberry.inputmethod.keyboard.auxbar;

import android.inputmethodservice.KeyboardView;
import android.util.Log;
import com.blackberry.inputmethod.core.BlackBerryIME;
import com.blackberry.inputmethod.core.inputlogic.InputLogic;
import com.blackberry.inputmethod.p059e.C0914a;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.auxbar.b */
/* JADX INFO: loaded from: classes.dex */
public class DiacriticsBar implements KeyboardView.OnKeyboardActionListener {

    /* JADX INFO: renamed from: a */
    private final AuxBarView f5278a;

    /* JADX INFO: renamed from: b */
    private final BlackBerryIME f5279b;

    /* JADX INFO: renamed from: c */
    private final InputLogic f5280c;

    @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
    public void onKey(int i, int[] iArr) {
    }

    @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
    public void onPress(int i) {
    }

    @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
    public void onRelease(int i) {
    }

    @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
    public void swipeDown() {
    }

    @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
    public void swipeLeft() {
    }

    @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
    public void swipeRight() {
    }

    @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
    public void swipeUp() {
    }

    public DiacriticsBar(BlackBerryIME blackBerryIME, InputLogic inputLogic, AuxBarView auxBarView) {
        this.f5279b = blackBerryIME;
        this.f5280c = inputLogic;
        this.f5278a = auxBarView;
        auxBarView.setOnKeyboardActionListener(this);
    }

    /* JADX INFO: renamed from: a */
    public boolean m6578a() {
        AuxBarView auxBarView = this.f5278a;
        return auxBarView != null && auxBarView.m6558b();
    }

    /* JADX INFO: renamed from: b */
    public int m6579b() {
        AuxBarView auxBarView = this.f5278a;
        if (auxBarView == null || !auxBarView.m6558b()) {
            return 0;
        }
        return this.f5278a.getHeight();
    }

    /* JADX INFO: renamed from: c */
    public void m6580c() {
        AuxBarView auxBarView = this.f5278a;
        if (auxBarView == null) {
            Log.e("DiacriticsBar", "Diacritics view is null");
        } else if (auxBarView.m6558b()) {
            m6581d();
        } else {
            m6582e();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m6581d() {
        if (m6578a()) {
            this.f5278a.m6556a();
            m6576f();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m6582e() {
        AuxBarView auxBarView = this.f5278a;
        if (auxBarView != null) {
            auxBarView.m6557a(new int[]{R.xml.diacritics_arabic});
            m6576f();
        } else {
            Log.e("DiacriticsBar", "Diacritics view is null");
        }
    }

    /* JADX INFO: renamed from: f */
    private void m6576f() {
        this.f5279b.m4088ac().getMainKeyboardView().m6316c(this.f5278a.m6558b());
    }

    @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
    public void onText(CharSequence charSequence) {
        this.f5280c.f3472h.m5816a();
        if (this.f5280c.f3470f.m4354g()) {
            this.f5280c.f3470f.m4336a(C0914a.m5918a(charSequence, 0));
            this.f5280c.f3472h.m5833b(this.f5280c.f3470f.m4360m(), 1);
            this.f5279b.f3244b.m4161a(1);
        } else {
            for (int i = 0; i < charSequence.length(); i++) {
                this.f5279b.m4054a((int) charSequence.charAt(i), -1, false);
            }
        }
        this.f5280c.f3472h.m5831b();
        m6581d();
    }

    /* JADX INFO: renamed from: a */
    public void m6577a(int i) {
        if (i == -16) {
            m6580c();
        } else {
            m6581d();
        }
    }
}
