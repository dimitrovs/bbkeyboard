package com.blackberry.inputmethod.core;

import android.text.TextUtils;
import com.blackberry.inputmethod.core.utils.C0860aa;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.o */
/* JADX INFO: loaded from: classes.dex */
public final class C0713o {

    /* JADX INFO: renamed from: i */
    public static final C0713o f3704i = new C0713o(null, "", "", "", null, 0, a.UNSET, false);

    /* JADX INFO: renamed from: a */
    public final String f3705a;

    /* JADX INFO: renamed from: b */
    public final CharSequence f3706b;

    /* JADX INFO: renamed from: c */
    public final String f3707c;

    /* JADX INFO: renamed from: d */
    public final PrevWordsInfo f3708d;

    /* JADX INFO: renamed from: e */
    public final int f3709e;

    /* JADX INFO: renamed from: f */
    public final C0697m f3710f = new C0697m(48);

    /* JADX INFO: renamed from: g */
    public final a f3711g;

    /* JADX INFO: renamed from: h */
    public boolean f3712h;

    /* JADX INFO: renamed from: j */
    private boolean f3713j;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.o$a */
    public enum a {
        UNSET,
        USER_TYPED_WORD,
        MANUAL_PICK,
        DECIDED_WORD,
        CANCEL_AUTO_CORRECT,
        BATCH_INPUT_WORD
    }

    public C0713o(C0697m c0697m, String str, CharSequence charSequence, String str2, PrevWordsInfo prevWordsInfo, int i, a aVar, boolean z) {
        if (c0697m != null) {
            this.f3710f.m4700b(c0697m);
        }
        this.f3705a = str;
        this.f3706b = charSequence;
        this.f3707c = str2;
        this.f3713j = true;
        this.f3712h = z;
        this.f3708d = prevWordsInfo;
        this.f3709e = i;
        this.f3711g = aVar;
    }

    /* JADX INFO: renamed from: a */
    public void m4803a() {
        this.f3713j = false;
    }

    /* JADX INFO: renamed from: b */
    public boolean m4804b() {
        return (!this.f3713j || TextUtils.isEmpty(this.f3706b) || m4802d() || C0860aa.m5508a() || C0860aa.m5514d()) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    private boolean m4802d() {
        return TextUtils.equals(this.f3705a, this.f3706b);
    }

    /* JADX INFO: renamed from: c */
    public boolean m4805c() {
        return this.f3711g == a.BATCH_INPUT_WORD;
    }
}
