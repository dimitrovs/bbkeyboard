package com.blackberry.inputmethod.core;

import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import com.blackberry.inputmethod.core.utils.StringUtils;
import com.blackberry.inputmethod.p059e.C0914a;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.q */
/* JADX INFO: loaded from: classes.dex */
public class C0722q {

    /* JADX INFO: renamed from: a */
    private boolean f3752a = false;

    /* JADX INFO: renamed from: b */
    private String f3753b;

    /* JADX INFO: renamed from: c */
    private boolean f3754c;

    /* JADX INFO: renamed from: d */
    private int f3755d;

    /* JADX INFO: renamed from: a */
    public boolean m4834a() {
        return this.f3752a;
    }

    /* JADX INFO: renamed from: a */
    public boolean m4835a(C0914a c0914a, int i) {
        if (c0914a.m5927h()) {
            boolean z = false;
            if (c0914a.m5928i() && !this.f3752a) {
                return false;
            }
            if (this.f3752a && !c0914a.m5928i()) {
                z = true;
            }
            this.f3754c = z;
            this.f3752a = true;
            this.f3753b = StringUtils.newSingleCodePointString(c0914a.f4623a);
            this.f3755d = i;
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public String m4836b() {
        this.f3752a = false;
        this.f3754c = false;
        return this.f3753b;
    }

    /* JADX INFO: renamed from: c */
    public void m4837c() {
        this.f3752a = false;
        this.f3754c = false;
    }

    /* JADX INFO: renamed from: d */
    public boolean m4838d() {
        return this.f3754c;
    }

    /* JADX INFO: renamed from: a */
    public CharSequence m4833a(String str) {
        if (!this.f3752a) {
            return str;
        }
        if (TextUtils.isEmpty(str)) {
            str = this.f3753b;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new BackgroundColorSpan(this.f3755d), spannableString.length() - 1, spannableString.length(), 289);
        return spannableString;
    }

    /* JADX INFO: renamed from: e */
    public int m4839e() {
        String str = this.f3753b;
        if (str == null) {
            return 0;
        }
        return str.length();
    }
}
