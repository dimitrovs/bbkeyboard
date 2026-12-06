package com.blackberry.inputmethod.p059e;

import android.view.KeyEvent;
import com.blackberry.inputmethod.core.C0732s;
import com.blackberry.inputmethod.core.inputlogic.C0678e;
import com.blackberry.inputmethod.core.utils.C0860aa;
import com.blackberry.inputmethod.core.utils.C0863ad;
import com.blackberry.inputmethod.core.utils.C0902v;

/* JADX INFO: renamed from: com.blackberry.inputmethod.e.d */
/* JADX INFO: loaded from: classes.dex */
public class C0917d implements InterfaceC0916c {

    /* JADX INFO: renamed from: a */
    final int f4637a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC0922i f4638b;

    /* JADX INFO: renamed from: c */
    private boolean f4639c = false;

    /* JADX INFO: renamed from: a */
    private boolean m5938a(int i) {
        int i2 = i & 15;
        return i2 == 2 || i2 == 4 || i2 == 3;
    }

    /* JADX INFO: renamed from: b */
    private boolean m5940b(int i) {
        int i2 = i & 15;
        return i2 == 2 || (i2 == 4 && (i & 4080) != 0);
    }

    public C0917d(int i, InterfaceC0922i interfaceC0922i) {
        this.f4637a = i;
        this.f4638b = interfaceC0922i;
    }

    @Override // com.blackberry.inputmethod.p059e.InterfaceC0916c
    /* JADX INFO: renamed from: a */
    public C0914a mo5937a(KeyEvent keyEvent, int i, int i2) {
        CharSequence charSequence;
        int unicodeChar;
        boolean zM5934a;
        boolean zM5936c;
        boolean z;
        InterfaceC0915b.a aVarMo4601a = this.f4638b.mo4601a(keyEvent, i);
        if (aVarMo4601a != null) {
            int i3 = aVarMo4601a.f4634a;
            zM5934a = aVarMo4601a.m5934a();
            boolean zM5935b = aVarMo4601a.m5935b();
            zM5936c = aVarMo4601a.m5936c();
            charSequence = aVarMo4601a.f4635b;
            unicodeChar = i3;
            z = zM5935b;
        } else if (m5938a(i2) && (C0860aa.m5510b() || C0860aa.m5512c() || C0860aa.m5514d())) {
            charSequence = null;
            unicodeChar = keyEvent.getNumber();
            zM5934a = false;
            zM5936c = false;
            z = false;
        } else {
            int i4 = 55;
            if (m5939a(keyEvent, i)) {
                String strM5551f = C0863ad.m5551f();
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 29) {
                    if (keyCode != 45) {
                        if (keyCode != 51) {
                            switch (keyCode) {
                                case 53:
                                    if (!strM5551f.equals("qwertz")) {
                                        i4 = 0;
                                    }
                                    break;
                                case 54:
                                    if (strM5551f.equals("qwertz")) {
                                        i4 = 41;
                                    } else if (!strM5551f.equals("azerty")) {
                                        i4 = 0;
                                    } else {
                                        i4 = 49;
                                    }
                                    break;
                                default:
                                    i4 = 0;
                                    break;
                            }
                        } else if (!strM5551f.equals("azerty")) {
                            i4 = 0;
                        }
                    } else if (strM5551f.equals("azerty")) {
                        i4 = 42;
                    } else {
                        i4 = 0;
                    }
                } else if (strM5551f.equals("azerty")) {
                    i4 = 35;
                } else {
                    i4 = 0;
                }
            } else {
                i4 = 0;
            }
            if (i4 != 0) {
                charSequence = null;
                unicodeChar = i4;
                zM5934a = false;
                zM5936c = false;
                z = false;
            } else if (C0902v.m5774g(i2) && m5939a(keyEvent, i) && (C0860aa.m5510b() || C0860aa.m5512c() || C0860aa.m5516e() || C0860aa.m5514d())) {
                char number = keyEvent.getNumber();
                if (number == 0) {
                    charSequence = null;
                    unicodeChar = keyEvent.getUnicodeChar(i);
                    zM5934a = false;
                    zM5936c = false;
                    z = false;
                } else {
                    charSequence = null;
                    unicodeChar = number;
                    zM5934a = false;
                    zM5936c = false;
                    z = false;
                }
            } else {
                int unicodeChar2 = keyEvent.getUnicodeChar(i);
                if (keyEvent.getKeyCode() == 54 && unicodeChar2 == 37325 && C0732s.m4875a().isChineseCangjieMode()) {
                    charSequence = null;
                    zM5934a = false;
                    zM5936c = false;
                    unicodeChar = 39;
                    z = false;
                } else {
                    charSequence = null;
                    unicodeChar = unicodeChar2;
                    zM5934a = false;
                    zM5936c = false;
                    z = false;
                }
            }
        }
        int keyCode2 = keyEvent.getKeyCode();
        boolean z2 = keyEvent.getRepeatCount() != 0;
        if (zM5936c && charSequence != null) {
            return C0914a.m5914a(unicodeChar, charSequence, keyCode2, (C0914a) null, z2, keyEvent.getEventTime(), false);
        }
        if (7 == keyCode2) {
            C0678e c0678eM4539a = C0678e.m4539a();
            switch (keyEvent.getRepeatCount()) {
                case 0:
                    this.f4639c = (KeyEvent.normalizeMetaState(i) & 2) == 0;
                    if (this.f4639c && C0678e.m4543c()) {
                        c0678eM4539a.f3521a = true;
                        return C0914a.m5916a(C0914a.m5905a());
                    }
                    c0678eM4539a.f3521a = false;
                    break;
                case 1:
                    if (this.f4639c) {
                        if (c0678eM4539a.f3521a) {
                            c0678eM4539a.f3521a = false;
                            return C0914a.m5916a(C0914a.m5911a(-23, 0, null, false, -1L));
                        }
                        return C0914a.m5911a(-1, -5, C0914a.m5916a(C0914a.m5911a(-23, 0, null, false, -1L)), false, -1L);
                    }
                    break;
                default:
                    if (this.f4639c) {
                        return C0914a.m5916a(C0914a.m5905a());
                    }
                    break;
            }
        }
        if (62 == keyCode2 && keyEvent.getRepeatCount() == 1) {
            if (!m5940b(i2)) {
                return C0914a.m5911a(-1, -5, C0914a.m5911a(-1, -10, null, false, -1L), false, -1L);
            }
            return C0914a.m5911a(-1, -10, null, false, -1L);
        }
        if (67 == keyCode2) {
            return C0914a.m5911a(-1, -5, null, z2, keyEvent.getEventTime());
        }
        if (63 == keyCode2 && keyEvent.getDeviceId() == 0) {
            return C0914a.m5911a(-1, -22, null, z2, keyEvent.getEventTime());
        }
        if ((60 == keyCode2 || 59 == keyCode2) && keyEvent.getDeviceId() == 0) {
            return C0914a.m5911a(-1, -1, null, z2, keyEvent.getEventTime());
        }
        if ((57 == keyCode2 || 58 == keyCode2) && keyEvent.getDeviceId() == 0) {
            return C0914a.m5911a(-1, -28, null, z2, keyEvent.getEventTime());
        }
        if (!keyEvent.isPrintingKey() && 62 != keyCode2 && 66 != keyCode2) {
            return C0914a.m5905a();
        }
        if ((Integer.MIN_VALUE & unicodeChar) != 0) {
            return C0914a.m5910a(Integer.MAX_VALUE & unicodeChar, keyCode2, null);
        }
        if (66 == keyCode2) {
            return C0914a.m5911a(-1, 10, null, z2, keyEvent.getEventTime());
        }
        if (zM5934a) {
            return C0914a.m5913a(unicodeChar, keyCode2, (C0914a) null, z2, z, keyEvent.getEventTime());
        }
        return C0914a.m5912a(unicodeChar, keyCode2, (C0914a) null, z2, keyEvent.getEventTime(), (i & 514) != 0);
    }

    /* JADX INFO: renamed from: a */
    private boolean m5939a(KeyEvent keyEvent, int i) {
        return keyEvent.isAltPressed() || (i & 2) == 2 || (i & 512) == 512;
    }
}
