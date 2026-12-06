package com.blackberry.inputmethod.tutorial;

import android.content.Context;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.tutorial.p */
/* JADX INFO: loaded from: classes.dex */
public class C1112p {

    /* JADX INFO: renamed from: a */
    private C1104l f6652a;

    public C1112p(Context context, C0940h c0940h) {
        this.f6652a = new C1104l(context, "word_completion_vkb", R.string.tutorial_vkb_swipe_up_in_column_for_word_completion, 3, 0L, 432000000L, 1, 4, c0940h, false);
    }

    /* JADX INFO: renamed from: a */
    public boolean m7890a() {
        return this.f6652a.m7819e();
    }

    /* JADX INFO: renamed from: a */
    public void m7889a(Context context) {
        this.f6652a.m7807a(context);
    }

    /* JADX INFO: renamed from: b */
    public void m7892b(Context context) {
        this.f6652a.m7812b(context);
    }

    /* JADX INFO: renamed from: b */
    public void m7891b() {
        this.f6652a.m7814c();
    }
}
