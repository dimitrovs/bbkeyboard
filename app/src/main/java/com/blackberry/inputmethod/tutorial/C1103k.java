package com.blackberry.inputmethod.tutorial;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.blackberry.inputmethod.tutorial.k */
/* JADX INFO: loaded from: classes.dex */
class C1103k {

    /* JADX INFO: renamed from: a */
    private String f6563a;

    /* JADX INFO: renamed from: b */
    private int f6564b;

    /* JADX INFO: renamed from: c */
    private int f6565c = 0;

    /* JADX INFO: renamed from: d */
    private long f6566d;

    /* JADX INFO: renamed from: e */
    private long f6567e;

    /* JADX INFO: renamed from: f */
    private long f6568f;

    /* JADX INFO: renamed from: g */
    private int f6569g;

    /* JADX INFO: renamed from: h */
    private int f6570h;

    /* JADX INFO: renamed from: i */
    private int f6571i;

    /* JADX INFO: renamed from: j */
    private int f6572j;

    /* JADX INFO: renamed from: k */
    private boolean f6573k;

    C1103k(Context context, String str, int i, long j, long j2, int i2, int i3, boolean z) {
        this.f6563a = str;
        this.f6564b = i;
        this.f6566d = j;
        this.f6567e = j2;
        this.f6569g = i2;
        this.f6572j = i3;
        this.f6573k = z;
        SharedPreferences sharedPreferencesM7782d = m7782d(context);
        this.f6570h = sharedPreferencesM7782d.getInt(this.f6563a + "defuse", 0);
        this.f6571i = sharedPreferencesM7782d.getInt(this.f6563a + "fired", 0);
        if (this.f6566d <= 0 || m7798l()) {
            return;
        }
        this.f6568f = sharedPreferencesM7782d.getLong(this.f6563a + "firstUse", System.currentTimeMillis());
        m7785a(sharedPreferencesM7782d, this.f6568f);
    }

    /* JADX INFO: renamed from: a */
    int m7783a() {
        return this.f6564b;
    }

    /* JADX INFO: renamed from: b */
    int m7786b() {
        return this.f6565c;
    }

    /* JADX INFO: renamed from: c */
    void m7788c() {
        this.f6565c++;
    }

    /* JADX INFO: renamed from: d */
    void m7790d() {
        int i = this.f6565c;
        if (i > 0) {
            this.f6565c = i - 1;
        }
    }

    /* JADX INFO: renamed from: e */
    void m7791e() {
        this.f6565c = 0;
    }

    /* JADX INFO: renamed from: f */
    String m7792f() {
        return this.f6563a;
    }

    /* JADX INFO: renamed from: g */
    long m7793g() {
        return this.f6566d;
    }

    /* JADX INFO: renamed from: h */
    long m7794h() {
        return this.f6567e;
    }

    /* JADX INFO: renamed from: i */
    long m7795i() {
        return this.f6568f;
    }

    /* JADX INFO: renamed from: a */
    void m7785a(SharedPreferences sharedPreferences, long j) {
        this.f6568f = j;
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putLong(this.f6563a + "firstUse", this.f6568f);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: a */
    void m7784a(Context context) {
        m7785a(m7782d(context), System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: j */
    int m7796j() {
        return this.f6569g;
    }

    /* JADX INFO: renamed from: k */
    int m7797k() {
        return this.f6570h;
    }

    /* JADX INFO: renamed from: b */
    void m7787b(Context context) {
        this.f6570h++;
        SharedPreferences.Editor editorEdit = m7782d(context).edit();
        editorEdit.putInt(this.f6563a + "defuse", this.f6570h);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: l */
    boolean m7798l() {
        return this.f6570h >= this.f6569g;
    }

    /* JADX INFO: renamed from: m */
    int m7799m() {
        return this.f6571i;
    }

    /* JADX INFO: renamed from: c */
    void m7789c(Context context) {
        this.f6571i++;
        SharedPreferences.Editor editorEdit = m7782d(context).edit();
        editorEdit.putInt(this.f6563a + "fired", this.f6571i);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: n */
    int m7800n() {
        return this.f6572j;
    }

    /* JADX INFO: renamed from: d */
    static SharedPreferences m7782d(Context context) {
        return context.getSharedPreferences("shared_pref", 0);
    }

    /* JADX INFO: renamed from: o */
    void m7801o() {
        this.f6573k = !this.f6573k;
    }

    /* JADX INFO: renamed from: p */
    boolean m7802p() {
        return this.f6573k;
    }
}
