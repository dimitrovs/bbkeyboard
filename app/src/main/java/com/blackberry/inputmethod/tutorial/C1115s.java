package com.blackberry.inputmethod.tutorial;

import android.content.Context;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.tutorial.s */
/* JADX INFO: loaded from: classes.dex */
public class C1115s {

    /* JADX INFO: renamed from: a */
    private C1104l f6656a;

    public C1115s(Context context, C0940h c0940h) {
        this.f6656a = new C1104l(context, "symbols_vkb", R.string.tutorial_vkb_swipe_down_for_symbols, 6, 1382400000L, 432000000L, 1, 2, c0940h, false);
    }

    /* JADX INFO: renamed from: a */
    public boolean m7903a() {
        return this.f6656a.m7819e();
    }

    /* JADX INFO: renamed from: a */
    public void m7902a(Context context, int i) {
        if (i == -15 || i == -3) {
            this.f6656a.m7807a(context);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m7901a(Context context) {
        this.f6656a.m7812b(context);
    }

    /* JADX INFO: renamed from: b */
    public void m7904b() {
        this.f6656a.m7814c();
    }
}
