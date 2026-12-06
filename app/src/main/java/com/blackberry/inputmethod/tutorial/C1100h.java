package com.blackberry.inputmethod.tutorial;

import android.content.Context;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.tutorial.h */
/* JADX INFO: loaded from: classes.dex */
public class C1100h {

    /* JADX INFO: renamed from: a */
    private C1104l f6558a;

    /* JADX INFO: renamed from: b */
    private boolean f6559b = false;

    public C1100h(Context context, C0940h c0940h) {
        this.f6558a = new C1104l(context, "ckb", R.string.tutorial_ckb, 500, 864000000L, 1209600000L, 10, 2, c0940h, false);
    }

    /* JADX INFO: renamed from: a */
    public boolean m7768a() {
        return this.f6558a.m7819e();
    }

    /* JADX INFO: renamed from: b */
    public void m7769b() {
        this.f6559b = true;
    }

    /* JADX INFO: renamed from: c */
    public void m7771c() {
        this.f6559b = true;
    }

    /* JADX INFO: renamed from: a */
    public void m7767a(Context context) {
        this.f6558a.m7807a(context);
    }

    /* JADX INFO: renamed from: b */
    public void m7770b(Context context) {
        if (this.f6559b) {
            this.f6558a.m7812b(context);
        }
        this.f6558a.m7814c();
    }
}
