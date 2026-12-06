package com.blackberry.inputmethod.p059e;

import com.blackberry.inputmethod.core.EnumC0690f;
import com.blackberry.inputmethod.core.settings.SettingsValues;

/* JADX INFO: renamed from: com.blackberry.inputmethod.e.g */
/* JADX INFO: loaded from: classes.dex */
public class C0920g {

    /* JADX INFO: renamed from: a */
    public final SettingsValues f4656a;

    /* JADX INFO: renamed from: b */
    public final C0914a f4657b;

    /* JADX INFO: renamed from: c */
    public final long f4658c;

    /* JADX INFO: renamed from: d */
    public final int f4659d;

    /* JADX INFO: renamed from: e */
    public final int f4660e;

    /* JADX INFO: renamed from: f */
    private int f4661f = 0;

    /* JADX INFO: renamed from: g */
    private boolean f4662g = false;

    /* JADX INFO: renamed from: h */
    private boolean f4663h = false;

    /* JADX INFO: renamed from: i */
    private boolean f4664i = false;

    /* JADX INFO: renamed from: j */
    private boolean f4665j = false;

    /* JADX INFO: renamed from: k */
    private EnumC0690f f4666k = EnumC0690f.UNKNOWN;

    /* JADX INFO: renamed from: l */
    private boolean f4667l = false;

    public C0920g(SettingsValues settingsValues, C0914a c0914a, long j, int i, int i2) {
        this.f4656a = settingsValues;
        this.f4657b = c0914a;
        this.f4658c = j;
        this.f4659d = i;
        this.f4660e = i2;
    }

    /* JADX INFO: renamed from: a */
    public void m5995a(EnumC0690f enumC0690f) {
        this.f4666k = enumC0690f;
    }

    /* JADX INFO: renamed from: a */
    public void m5996a(boolean z) {
        this.f4667l = z;
    }

    /* JADX INFO: renamed from: a */
    public boolean m5997a() {
        return this.f4667l;
    }

    /* JADX INFO: renamed from: b */
    public EnumC0690f m5998b() {
        return this.f4666k;
    }

    /* JADX INFO: renamed from: b */
    public void m5999b(boolean z) {
        this.f4665j = z;
    }

    /* JADX INFO: renamed from: c */
    public boolean m6000c() {
        return this.f4665j;
    }

    /* JADX INFO: renamed from: a */
    public void m5994a(int i) {
        this.f4661f = Math.max(this.f4661f, i);
    }

    /* JADX INFO: renamed from: d */
    public int m6001d() {
        return this.f4661f;
    }

    /* JADX INFO: renamed from: e */
    public void m6002e() {
        this.f4662g = true;
    }

    /* JADX INFO: renamed from: f */
    public boolean m6003f() {
        return this.f4662g;
    }

    /* JADX INFO: renamed from: g */
    public void m6004g() {
        this.f4663h = true;
    }

    /* JADX INFO: renamed from: h */
    public boolean m6005h() {
        return this.f4663h;
    }

    /* JADX INFO: renamed from: i */
    public void m6006i() {
        this.f4664i = true;
    }

    /* JADX INFO: renamed from: j */
    public boolean m6007j() {
        return this.f4664i;
    }
}
