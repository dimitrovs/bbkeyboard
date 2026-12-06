package com.blackberry.inputmethod.tutorial;

import android.content.Context;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.tutorial.q */
/* JADX INFO: loaded from: classes.dex */
public class C1113q {

    /* JADX INFO: renamed from: a */
    private C1104l f6653a;

    public C1113q(Context context, C0940h c0940h) {
        this.f6653a = new C1104l(context, "word_completion_vkb", R.string.tutorial_vkb_swipe_up_on_key_for_word_completion, 3, 0L, 432000000L, 1, 4, c0940h, false);
    }

    /* JADX INFO: renamed from: a */
    public boolean m7894a() {
        return this.f6653a.m7819e();
    }

    /* JADX INFO: renamed from: a */
    public void m7893a(Context context) {
        this.f6653a.m7807a(context);
    }

    /* JADX INFO: renamed from: b */
    public void m7896b(Context context) {
        this.f6653a.m7812b(context);
    }

    /* JADX INFO: renamed from: b */
    public void m7895b() {
        this.f6653a.m7814c();
    }
}
