package com.blackberry.inputmethod.tutorial;

import android.content.Context;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.tutorial.a */
/* JADX INFO: loaded from: classes.dex */
public class C1093a {

    /* JADX INFO: renamed from: a */
    private C1104l f6539a;

    public C1093a(Context context, C0940h c0940h) {
        this.f6539a = new C1104l(context, "accents", R.string.tutorial_swipe_accents, 3, 518400000L, 432000000L, 3, 4, c0940h, false);
    }

    /* JADX INFO: renamed from: a */
    public boolean m7740a() {
        return this.f6539a.m7819e();
    }

    /* JADX INFO: renamed from: a */
    public void m7739a(Context context) {
        this.f6539a.m7807a(context);
    }

    /* JADX INFO: renamed from: b */
    public void m7741b(Context context) {
        this.f6539a.m7812b(context);
    }
}
