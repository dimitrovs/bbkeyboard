package com.blackberry.inputmethod.tutorial;

import android.content.Context;
import android.content.Intent;
import android.preference.PreferenceManager;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.inputmethod.tutorial.onboarding.OnboardingActivity;

/* JADX INFO: renamed from: com.blackberry.inputmethod.tutorial.g */
/* JADX INFO: loaded from: classes.dex */
public class C1099g {

    /* JADX INFO: renamed from: a */
    private C1104l f6557a;

    public C1099g(Context context, C0940h c0940h) {
        Intent intent = new Intent(context, (Class<?>) OnboardingActivity.class);
        intent.addFlags(268435456);
        intent.addCategory("android.intent.category.DEFAULT");
        this.f6557a = new C1104l(context, "OnboardingWithSlideBoard", 0, 1, 1000L, 259200000L, 1, 3, false, c0940h, intent, 0);
    }

    /* JADX INFO: renamed from: a */
    public void m7765a(Context context, int i) {
        if (Settings.m5033n(PreferenceManager.getDefaultSharedPreferences(context)) || this.f6557a.m7819e() || !this.f6557a.m7818d()) {
            return;
        }
        this.f6557a.m7813b(context, i);
    }

    /* JADX INFO: renamed from: a */
    public void m7763a() {
        if (this.f6557a.f6576b != null) {
            this.f6557a.f6576b.m7858f();
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m7766b() {
        if (this.f6557a.f6576b != null) {
            return this.f6557a.f6576b.m7855c();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m7764a(int i, boolean z) {
        if (this.f6557a.f6576b != null) {
            this.f6557a.f6576b.m7848a(i, z);
        }
    }
}
