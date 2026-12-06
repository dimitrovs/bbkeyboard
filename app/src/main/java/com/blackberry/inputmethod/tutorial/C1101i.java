package com.blackberry.inputmethod.tutorial;

import android.content.Context;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.tutorial.i */
/* JADX INFO: loaded from: classes.dex */
public class C1101i {

    /* JADX INFO: renamed from: a */
    private C1104l f6560a;

    /* JADX INFO: renamed from: b */
    private boolean f6561b;

    public C1101i(Context context, C0940h c0940h) {
        this.f6560a = new C1104l(context, "quick_switch", R.string.tutorial_shortcut_for_language_quick_switch, 1, 0L, 432000000L, 1, 3, c0940h, false);
        this.f6561b = C1103k.m7782d(context).getBoolean("ckb_has_changed_subtype_via_spacebar_long_press", false);
    }

    /* JADX INFO: renamed from: a */
    public boolean m7773a() {
        return this.f6560a.m7819e();
    }

    /* JADX INFO: renamed from: a */
    public void m7772a(Context context) {
        if (this.f6561b) {
            return;
        }
        this.f6561b = true;
        C1103k.m7782d(context).edit().putBoolean("ckb_has_changed_subtype_via_spacebar_long_press", this.f6561b).apply();
    }

    /* JADX INFO: renamed from: b */
    public void m7774b(Context context) {
        if (this.f6561b) {
            this.f6560a.m7808a(context, 1250);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m7775c(Context context) {
        this.f6560a.m7812b(context);
        if (this.f6560a.f6575a.m7802p()) {
            C1104l c1104l = this.f6560a;
            c1104l.m7809a(c1104l.f6576b);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m7776d(Context context) {
        if (this.f6560a.m7819e() || !this.f6560a.m7818d()) {
            return;
        }
        this.f6560a.m7807a(context);
    }
}
