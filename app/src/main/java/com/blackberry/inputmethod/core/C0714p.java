package com.blackberry.inputmethod.core;

import android.app.Dialog;
import android.os.IBinder;
import android.util.Log;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import com.blackberry.inputmethod.core.utils.C0863ad;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.p */
/* JADX INFO: loaded from: classes.dex */
public class C0714p {

    /* JADX INFO: renamed from: a */
    private static final String f3721a = "p";

    /* JADX INFO: renamed from: b */
    private final BlackBerryIME f3722b;

    /* JADX INFO: renamed from: c */
    private InputMethodManager f3723c;

    /* JADX INFO: renamed from: d */
    private int f3724d = 0;

    /* JADX INFO: renamed from: a */
    private int m4806a(int i) {
        int i2 = i & 512;
        boolean z = i2 != 0;
        boolean z2 = i2 == 0 && (i & 2) != 0;
        int i3 = i & 256;
        boolean z3 = i3 != 0;
        boolean z4 = i3 == 0 && (i & 1) != 0;
        if (z && z3) {
            return R.drawable.phy_keyboard_alt_locked_shift_locked_white_18dp;
        }
        if (z && z4) {
            return R.drawable.phy_keyboard_alt_locked_shift_white_18dp;
        }
        if (z2 && z3) {
            return R.drawable.phy_keyboard_alt_shift_locked_white_18dp;
        }
        if (z2 && z4) {
            return R.drawable.phy_keyboard_alt_shift_white_18dp;
        }
        if (z) {
            return R.drawable.phy_keyboard_alt_locked_white_18dp;
        }
        if (z3) {
            return R.drawable.phy_keyboard_shift_locked_white_18dp;
        }
        if (z2) {
            return R.drawable.phy_keyboard_alt_white_18dp;
        }
        if (z4) {
            return R.drawable.phy_keyboard_shift_white_18dp;
        }
        return 0;
    }

    public C0714p(BlackBerryIME blackBerryIME) {
        this.f3722b = blackBerryIME;
    }

    /* JADX INFO: renamed from: a */
    public void m4808a(int i, boolean z) {
        if ((z || C0863ad.m5541a(this.f3722b)) && this.f3724d != i) {
            int iM4806a = m4806a(i);
            if (iM4806a != 0) {
                m4807a(true, iM4806a);
            } else {
                m4807a(false, 0);
            }
            this.f3724d = i;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m4807a(boolean z, int i) {
        Window window;
        if (this.f3723c == null) {
            this.f3723c = (InputMethodManager) this.f3722b.getSystemService("input_method");
        }
        Dialog window2 = this.f3722b.getWindow();
        IBinder iBinder = (window2 == null || (window = window2.getWindow()) == null) ? null : window.getAttributes().token;
        if (iBinder == null) {
            Log.e(f3721a, "Failed to get current window token, cannot update status bar icons ");
        } else if (z) {
            this.f3723c.showStatusIcon(iBinder, this.f3722b.getPackageName(), i);
        } else {
            this.f3723c.hideStatusIcon(iBinder);
        }
    }
}
