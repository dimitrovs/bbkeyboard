package com.blackberry.inputmethod.core.quicksubtypeswitcher;

import android.text.TextUtils;
import android.view.inputmethod.InputMethodInfo;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.quicksubtypeswitcher.c */
/* JADX INFO: loaded from: classes.dex */
public class C0730c implements Comparable<C0730c> {

    /* JADX INFO: renamed from: a */
    public final CharSequence f3798a;

    /* JADX INFO: renamed from: b */
    public final CharSequence f3799b;

    /* JADX INFO: renamed from: c */
    public final InputMethodInfo f3800c;

    /* JADX INFO: renamed from: d */
    public final int f3801d;

    /* JADX INFO: renamed from: e */
    private final boolean f3802e;

    /* JADX INFO: renamed from: f */
    private final boolean f3803f;

    public C0730c(CharSequence charSequence, CharSequence charSequence2, InputMethodInfo inputMethodInfo, int i, String str, String str2) {
        this.f3798a = charSequence2;
        this.f3799b = charSequence;
        this.f3800c = inputMethodInfo;
        this.f3801d = i;
        if (TextUtils.isEmpty(str)) {
            this.f3802e = false;
            this.f3803f = false;
        } else {
            this.f3802e = str.equals(str2);
            this.f3803f = this.f3802e || str.startsWith(str2.substring(0, 2));
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C0730c c0730c) {
        if (TextUtils.equals(this.f3799b, c0730c.f3799b) || this.f3801d == c0730c.f3801d) {
            return 0;
        }
        if (this.f3802e) {
            return -1;
        }
        if (c0730c.f3802e) {
            return 1;
        }
        if (this.f3803f) {
            return -1;
        }
        if (c0730c.f3803f || TextUtils.isEmpty(this.f3799b)) {
            return 1;
        }
        if (TextUtils.isEmpty(c0730c.f3799b)) {
            return -1;
        }
        return this.f3799b.toString().compareTo(c0730c.f3799b.toString());
    }
}
