package com.blackberry.inputmethod.tutorial;

import android.content.Context;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.tutorial.r */
/* JADX INFO: loaded from: classes.dex */
public class C1114r {

    /* JADX INFO: renamed from: a */
    private C1104l f6654a;

    /* JADX INFO: renamed from: b */
    private boolean f6655b;

    public C1114r(Context context, C0940h c0940h) {
        this.f6654a = new C1104l(context, "quick_switch_vkb", R.string.tutorial_vkb_swipe_right_on_space_for_language_quick_switch_ltr, 1, 432000000L, 432000000L, 1, 3, c0940h, false);
        this.f6655b = C1103k.m7782d(context).getBoolean("vkb_has_changed_subtype_via_spacebar_long_press", false);
    }

    /* JADX INFO: renamed from: a */
    public boolean m7899a() {
        return this.f6654a.m7819e();
    }

    /* JADX INFO: renamed from: a */
    public void m7897a(Context context) {
        if (this.f6655b) {
            return;
        }
        this.f6655b = true;
        C1103k.m7782d(context).edit().putBoolean("vkb_has_changed_subtype_via_spacebar_long_press", this.f6655b).apply();
    }

    /* JADX INFO: renamed from: a */
    public void m7898a(Context context, boolean z) {
        if (this.f6655b) {
            this.f6654a.m7806a(z ? R.string.tutorial_vkb_swipe_right_on_space_for_language_quick_switch_rtl : R.string.tutorial_vkb_swipe_right_on_space_for_language_quick_switch_ltr);
            this.f6654a.m7808a(context, 1250);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m7900b(Context context) {
        this.f6654a.m7812b(context);
    }
}
