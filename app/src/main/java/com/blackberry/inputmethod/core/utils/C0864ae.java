package com.blackberry.inputmethod.core.utils;

import java.util.Locale;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.ae */
/* JADX INFO: loaded from: classes.dex */
public class C0864ae {

    /* JADX INFO: renamed from: a */
    private static final int[] f4472a = {0, 1, 2, 3};

    /* JADX INFO: renamed from: m */
    private static final int[] f4473m = new int[0];

    /* JADX INFO: renamed from: b */
    private int f4474b;

    /* JADX INFO: renamed from: c */
    private String f4475c;

    /* JADX INFO: renamed from: d */
    private int f4476d;

    /* JADX INFO: renamed from: e */
    private int f4477e;

    /* JADX INFO: renamed from: f */
    private int f4478f;

    /* JADX INFO: renamed from: g */
    private boolean f4479g;

    /* JADX INFO: renamed from: h */
    private Locale f4480h;

    /* JADX INFO: renamed from: i */
    private int[] f4481i;

    /* JADX INFO: renamed from: j */
    private String f4482j;

    /* JADX INFO: renamed from: k */
    private boolean f4483k;

    /* JADX INFO: renamed from: l */
    private boolean f4484l = true;

    /* JADX INFO: renamed from: a */
    private static final int m5561a(String str, int[] iArr) {
        if (StringUtils.m5487d(str)) {
            return 3;
        }
        if (StringUtils.m5489e(str)) {
            return 1;
        }
        return StringUtils.isIdenticalAfterCapitalizeEachWord(str, iArr) ? 2 : 0;
    }

    public C0864ae() {
        m5563a(-1, -1, "", Locale.getDefault(), f4473m);
        m5562a();
    }

    /* JADX INFO: renamed from: a */
    public void m5563a(int i, int i2, String str, Locale locale, int[] iArr) {
        if (this.f4484l) {
            this.f4474b = i;
            this.f4475c = str;
            this.f4476d = i;
            this.f4477e = i2;
            this.f4482j = str;
            int iM5561a = m5561a(this.f4475c, iArr);
            this.f4480h = locale;
            this.f4481i = iArr;
            if (iM5561a == 0) {
                this.f4478f = 0;
                this.f4479g = false;
            } else {
                int length = f4472a.length - 1;
                while (length > 0 && f4472a[length] != iM5561a) {
                    length--;
                }
                this.f4478f = length;
                this.f4479g = true;
            }
            this.f4483k = true;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m5562a() {
        this.f4483k = false;
    }

    /* JADX INFO: renamed from: b */
    public boolean m5565b() {
        return this.f4483k;
    }

    /* JADX INFO: renamed from: c */
    public void m5566c() {
        this.f4484l = false;
    }

    /* JADX INFO: renamed from: a */
    public boolean m5564a(int i, int i2) {
        return i == this.f4476d && i2 == this.f4477e;
    }

    /* JADX INFO: renamed from: d */
    public int m5567d() {
        return f4472a[this.f4478f];
    }
}
