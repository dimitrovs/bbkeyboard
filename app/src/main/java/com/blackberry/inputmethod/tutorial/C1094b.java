package com.blackberry.inputmethod.tutorial;

import android.content.Context;
import android.view.KeyEvent;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.tutorial.b */
/* JADX INFO: loaded from: classes.dex */
public class C1094b {

    /* JADX INFO: renamed from: a */
    private C1104l f6540a;

    public C1094b(Context context, C0940h c0940h) {
        this.f6540a = new C1104l(context, "capitalization", R.string.tutorial_hold_for_capitalization, 1, 2160000000L, 2160000000L, 1, 3, c0940h, false);
    }

    /* JADX INFO: renamed from: a */
    public boolean m7744a() {
        return this.f6540a.m7819e();
    }

    /* JADX INFO: renamed from: a */
    public void m7743a(Context context, boolean z, KeyEvent keyEvent) {
        int keyCode;
        if (this.f6540a.m7819e() || !this.f6540a.m7818d() || (keyCode = keyEvent.getKeyCode()) < 29 || keyCode > 54) {
            return;
        }
        if (z) {
            this.f6540a.m7807a(context);
        } else {
            keyEvent.startTracking();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m7742a(Context context, KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyCode < 29 || keyCode > 54) {
            return;
        }
        this.f6540a.m7812b(context);
    }
}
