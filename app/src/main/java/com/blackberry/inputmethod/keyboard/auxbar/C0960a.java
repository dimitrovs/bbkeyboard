package com.blackberry.inputmethod.keyboard.auxbar;

import android.inputmethodservice.KeyboardView;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import com.blackberry.inputmethod.core.BlackBerryIME;
import com.blackberry.inputmethod.core.C0697m;
import com.blackberry.inputmethod.core.C0732s;
import com.blackberry.inputmethod.core.EnumC0690f;
import com.blackberry.inputmethod.core.InterfaceC0842u;
import com.blackberry.inputmethod.core.inputlogic.InputLogic;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.utils.C0860aa;
import com.blackberry.inputmethod.core.utils.StringUtils;
import com.blackberry.inputmethod.p059e.C0914a;
import com.blackberry.inputmethod.tutorial.C1093a;
import com.blackberry.inputmethod.tutorial.C1105m;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.auxbar.a */
/* JADX INFO: loaded from: classes.dex */
public class C0960a implements KeyboardView.OnKeyboardActionListener {

    /* JADX INFO: renamed from: a */
    private static final String f5264a = "a";

    /* JADX INFO: renamed from: b */
    private final BlackBerryIME f5265b;

    /* JADX INFO: renamed from: c */
    private final InputLogic f5266c;

    /* JADX INFO: renamed from: d */
    private final AuxBarView f5267d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC0842u f5268e;

    /* JADX INFO: renamed from: f */
    private int f5269f;

    /* JADX INFO: renamed from: g */
    private int f5270g;

    /* JADX INFO: renamed from: h */
    private long f5271h;

    /* JADX INFO: renamed from: j */
    private String f5273j;

    /* JADX INFO: renamed from: k */
    private String f5274k;

    /* JADX INFO: renamed from: l */
    private boolean f5275l;

    /* JADX INFO: renamed from: m */
    private boolean f5276m;

    /* JADX INFO: renamed from: i */
    private int f5272i = 1;

    /* JADX INFO: renamed from: n */
    private boolean f5277n = false;

    /* JADX INFO: renamed from: c */
    private boolean m6565c(int i) {
        int i2 = i & 15;
        return i2 == 1 || i2 == 0;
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

    public C0960a(BlackBerryIME blackBerryIME, InputLogic inputLogic, AuxBarView auxBarView, InterfaceC0842u interfaceC0842u) {
        this.f5265b = blackBerryIME;
        this.f5266c = inputLogic;
        this.f5267d = auxBarView;
        this.f5268e = interfaceC0842u;
        auxBarView.setOnKeyboardActionListener(this);
    }

    /* JADX INFO: renamed from: a */
    public boolean m6570a() {
        AuxBarView auxBarView = this.f5267d;
        return auxBarView != null && auxBarView.m6558b();
    }

    /* JADX INFO: renamed from: b */
    public int m6573b() {
        AuxBarView auxBarView = this.f5267d;
        if (auxBarView == null || !auxBarView.m6558b()) {
            return 0;
        }
        return this.f5267d.getHeight();
    }

    @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
    public void onPress(int i) {
        this.f5265b.m4051a(i, 0);
    }

    @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
    public void onRelease(int i) {
        C1093a c1093aM7834h = this.f5265b.m4097al().m7834h(this.f5265b);
        if (c1093aM7834h != null) {
            c1093aM7834h.m7739a(this.f5265b);
        }
    }

    @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
    public void onKey(int i, int[] iArr) {
        if (i == -2) {
            m6563b(this.f5267d.m6559c());
        } else if (i == 0) {
            Log.e(f5264a, "onKey() invoked with null (0) codepoint");
        } else {
            m6562b(i);
            this.f5267d.m6556a();
        }
    }

    @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
    public void onText(CharSequence charSequence) {
        this.f5267d.m6556a();
        m6563b(charSequence);
    }

    /* JADX INFO: renamed from: c */
    public void m6574c() {
        if (m6570a()) {
            this.f5267d.m6556a();
        }
        this.f5269f = 0;
        this.f5276m = false;
    }

    /* JADX INFO: renamed from: e */
    private CharSequence m6567e() {
        String str = this.f5275l ? this.f5274k : this.f5273j;
        String[] strArrMo5389a = this.f5268e.mo5389a(str);
        String[] strArrMo5390b = this.f5265b.m4121c() ? this.f5268e.mo5390b(str) : null;
        if (strArrMo5389a == null && strArrMo5390b == null) {
            return this.f5274k;
        }
        ArrayList arrayList = new ArrayList();
        if (this.f5276m) {
            arrayList.add(this.f5274k);
        }
        if (strArrMo5389a != null) {
            arrayList.addAll(Arrays.asList(strArrMo5389a));
        }
        if (strArrMo5390b != null) {
            arrayList.addAll(Arrays.asList(strArrMo5390b));
            this.f5277n = true;
        }
        if (!this.f5276m && !m6566d(this.f5273j.codePointAt(0))) {
            arrayList.add(this.f5273j);
        }
        return this.f5267d.m6554a(arrayList);
    }

    /* JADX INFO: renamed from: a */
    private CharSequence m6560a(KeyEvent keyEvent) {
        int iM4035N = keyEvent.getKeyCode() == this.f5269f ? this.f5270g : this.f5265b.m4035N();
        this.f5275l = iM4035N != 0;
        this.f5273j = new String(Character.toChars(keyEvent.getUnicodeChar(0)));
        this.f5274k = this.f5273j.toUpperCase(this.f5265b.m4135j());
        this.f5276m = !this.f5274k.equals(this.f5273j);
        if (!this.f5276m && (iM4035N & 5) == 1 && !m6561a(this.f5273j)) {
            return new String(Character.toChars(keyEvent.getUnicodeChar(65)));
        }
        return m6567e();
    }

    /* JADX INFO: renamed from: b */
    private boolean m6564b(KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() == 0) {
            this.f5269f = keyEvent.getKeyCode();
            this.f5270g = this.f5265b.m4035N();
            this.f5271h = keyEvent.getDownTime();
        }
        if (this.f5267d.m6558b()) {
            if (keyEvent.getRepeatCount() != 0) {
                return true;
            }
            this.f5267d.m6556a();
            return false;
        }
        if (keyEvent.getRepeatCount() > 1 || this.f5271h != keyEvent.getDownTime() || this.f5269f != keyEvent.getKeyCode()) {
            return true;
        }
        if (keyEvent.getRepeatCount() != 1) {
            return false;
        }
        this.f5272i = 1;
        String strMo5388a = this.f5268e.mo5388a(keyEvent);
        if (strMo5388a != null) {
            m6572a((CharSequence) strMo5388a);
        } else {
            m6563b(m6560a(keyEvent));
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m6571a(KeyEvent keyEvent, int i) {
        if (!m6565c(i) || keyEvent.getDeviceId() != 0) {
            m6574c();
            return false;
        }
        if (keyEvent.getKeyCode() == 7) {
            m6574c();
            return false;
        }
        if (keyEvent.isPrintingKey()) {
            return m6564b(keyEvent);
        }
        if (m6570a()) {
            m6574c();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m6568a(int i) {
        if (i == -1) {
            m6575d();
        } else {
            m6574c();
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m6572a(CharSequence charSequence) {
        int i = 0;
        if (charSequence == null || charSequence.length() < 1) {
            return false;
        }
        m6574c();
        this.f5272i = 1;
        ArrayList arrayList = new ArrayList();
        while (i < charSequence.length()) {
            int i2 = i + 1;
            arrayList.add(charSequence.subSequence(i, i2));
            i = i2;
        }
        m6563b(this.f5267d.m6554a(arrayList));
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m6569a(boolean z) {
        if (m6570a()) {
            CharSequence hoveredText = this.f5267d.getHoveredText();
            CharSequence charSequenceM6555a = this.f5267d.m6555a(z);
            if (hoveredText != charSequenceM6555a) {
                m6563b(charSequenceM6555a);
            }
            C1093a c1093aM7834h = C1105m.m7822a().m7834h(this.f5265b);
            if (c1093aM7834h != null) {
                c1093aM7834h.m7741b(this.f5265b);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m6575d() {
        if (m6570a() && this.f5276m) {
            this.f5275l = !this.f5275l;
            m6563b(m6567e());
        }
    }

    /* JADX INFO: renamed from: b */
    private void m6562b(int i) {
        m6563b(new String(Character.toChars(i)));
    }

    /* JADX INFO: renamed from: b */
    private void m6563b(CharSequence charSequence) {
        CharSequence charSequenceSubSequence;
        if (charSequence == null) {
            return;
        }
        this.f5266c.f3472h.m5816a();
        boolean z = false;
        if (this.f5266c.f3470f.m4354g()) {
            String strM4360m = this.f5266c.f3470f.m4360m();
            C0697m c0697mM4356i = this.f5266c.f3470f.m4356i();
            if (this.f5272i > strM4360m.length()) {
                Log.e(f5264a, "replaceAccentedVariant, cannot delete some characters from a composing word");
                this.f5272i = strM4360m.length();
            }
            if (strM4360m.length() - this.f5272i <= 1 && this.f5266c.f3470f.m4343a()) {
                this.f5265b.m4054a(-1, -5, false);
                if (this.f5266c.f3470f.m4360m().length() == 0) {
                    this.f5266c.f3470f.m4347c();
                }
            } else {
                if (C0860aa.m5516e()) {
                    C0732s.m4875a().clearOneSymbol();
                    charSequenceSubSequence = C0732s.m4875a().buildHangul();
                } else {
                    charSequenceSubSequence = strM4360m.subSequence(0, strM4360m.length() - this.f5272i);
                }
                if (charSequenceSubSequence.length() > 0) {
                    int[] codePointArray = StringUtils.toCodePointArray(charSequenceSubSequence);
                    this.f5266c.f3470f.m4342a(codePointArray, this.f5265b.m4072a(codePointArray), c0697mM4356i.m4704e());
                } else {
                    this.f5266c.f3470f.m4347c();
                }
            }
        } else {
            if (this.f5272i != 1) {
                Log.e(f5264a, "replaceAccentedVariant, tried to delete some committed characters");
            }
            if (!this.f5277n) {
                this.f5265b.m4054a(-1, -5, false);
            } else {
                this.f5277n = false;
            }
            z = true;
        }
        this.f5266c.f3470f.m4336a(C0914a.m5920b(C0914a.m5918a(charSequence, -1)));
        this.f5266c.f3472h.m5833b(this.f5266c.f3470f.m4360m(), 1);
        if (z) {
            this.f5266c.m4459a(Settings.getInstance().getCurrent(), "", EnumC0690f.UNKNOWN);
        }
        this.f5266c.f3472h.m5831b();
        this.f5265b.m4050a(1);
        this.f5272i = charSequence.length();
        this.f5265b.m4066a("com.blackberry.inputmethod.TYPED_ALT_CHAR_CKB", (Bundle) null);
    }

    /* JADX INFO: renamed from: a */
    private boolean m6561a(String str) {
        return m6566d(str.codePointAt(0));
    }

    /* JADX INFO: renamed from: d */
    private boolean m6566d(int i) {
        return Character.getType(i) == 26;
    }
}
