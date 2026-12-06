package com.blackberry.inputmethod.tutorial;

import android.content.Context;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.tutorial.t */
/* JADX INFO: loaded from: classes.dex */
public class C1116t {

    /* JADX INFO: renamed from: a */
    private C1104l f6657a;

    public C1116t(Context context, C0940h c0940h) {
        this.f6657a = new C1104l(context, "word_completion", R.string.tutorial_swipe_up_for_word_completion, 3, 0L, 432000000L, 3, 5, c0940h, false);
    }

    /* JADX INFO: renamed from: a */
    public boolean m7906a() {
        return this.f6657a.m7819e();
    }

    /* JADX INFO: renamed from: a */
    public void m7905a(Context context) {
        this.f6657a.m7807a(context);
    }

    /* JADX INFO: renamed from: b */
    public void m7908b(Context context) {
        this.f6657a.m7812b(context);
    }

    /* JADX INFO: renamed from: b */
    public void m7907b() {
        this.f6657a.m7814c();
    }
}
