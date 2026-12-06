package com.blackberry.inputmethod.tutorial;

import android.content.Context;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.tutorial.j */
/* JADX INFO: loaded from: classes.dex */
public class C1102j {

    /* JADX INFO: renamed from: a */
    private C1104l f6562a;

    public C1102j(Context context, C0940h c0940h) {
        this.f6562a = new C1104l(context, "symbols", R.string.tutorial_swipe_down_for_symbols, 6, 1296000000L, 432000000L, 1, 2, c0940h, false);
    }

    /* JADX INFO: renamed from: a */
    public boolean m7779a() {
        return this.f6562a.m7819e();
    }

    /* JADX INFO: renamed from: a */
    public void m7778a(Context context, int i) {
        if (i == -15 || i == -3) {
            this.f6562a.m7807a(context);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m7777a(Context context) {
        this.f6562a.m7807a(context);
    }

    /* JADX INFO: renamed from: b */
    public void m7781b(Context context) {
        this.f6562a.m7812b(context);
    }

    /* JADX INFO: renamed from: b */
    public void m7780b() {
        this.f6562a.m7814c();
    }
}
