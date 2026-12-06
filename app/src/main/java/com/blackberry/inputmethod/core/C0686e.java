package com.blackberry.inputmethod.core;

import android.view.KeyEvent;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.p059e.InterfaceC0915b;
import com.blackberry.inputmethod.p059e.InterfaceC0922i;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0686e implements InterfaceC0922i {
    /* JADX INFO: renamed from: a */
    public InterfaceC0922i m4602a() {
        return this;
    }

    @Override // com.blackberry.inputmethod.p059e.InterfaceC0922i
    /* JADX INFO: renamed from: a */
    public InterfaceC0915b.a mo4601a(KeyEvent keyEvent, int i) {
        if (keyEvent.getKeyCode() != 11) {
            return null;
        }
        if ((Character.getType(keyEvent.getUnicodeChar()) == 26 || (KeyEvent.normalizeMetaState(i) & 4) != 0) && Settings.getInstance().getCurrent().f4051N.length() > 0) {
            return new InterfaceC0915b.a(Settings.getInstance().getCurrent().f4051N.charAt(0));
        }
        return null;
    }
}
