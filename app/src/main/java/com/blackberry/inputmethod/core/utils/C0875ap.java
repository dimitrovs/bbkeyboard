package com.blackberry.inputmethod.core.utils;

import android.text.Spanned;
import android.text.style.SuggestionSpan;
import java.util.Arrays;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.ap */
/* JADX INFO: loaded from: classes.dex */
public final class C0875ap {

    /* JADX INFO: renamed from: a */
    public final CharSequence f4518a;

    /* JADX INFO: renamed from: b */
    public final boolean f4519b;

    /* JADX INFO: renamed from: c */
    private final CharSequence f4520c;

    /* JADX INFO: renamed from: d */
    private final int f4521d;

    /* JADX INFO: renamed from: e */
    private final int f4522e;

    /* JADX INFO: renamed from: f */
    private final int f4523f;

    /* JADX INFO: renamed from: a */
    public int m5646a() {
        return this.f4523f - this.f4521d;
    }

    /* JADX INFO: renamed from: b */
    public int m5647b() {
        return this.f4522e - this.f4523f;
    }

    /* JADX INFO: renamed from: c */
    public int m5648c() {
        return this.f4518a.length();
    }

    /* JADX INFO: renamed from: d */
    public SuggestionSpan[] m5649d() {
        CharSequence charSequence = this.f4520c;
        if (!(charSequence instanceof Spanned) || !(this.f4518a instanceof Spanned)) {
            return new SuggestionSpan[0];
        }
        Spanned spanned = (Spanned) charSequence;
        SuggestionSpan[] suggestionSpanArr = (SuggestionSpan[]) spanned.getSpans(this.f4521d - 1, this.f4522e + 1, SuggestionSpan.class);
        int i = 0;
        int i2 = 0;
        while (i < suggestionSpanArr.length) {
            SuggestionSpan suggestionSpan = suggestionSpanArr[i];
            if (suggestionSpan != null) {
                int spanStart = spanned.getSpanStart(suggestionSpan);
                int spanEnd = spanned.getSpanEnd(suggestionSpan);
                for (int i3 = i + 1; i3 < suggestionSpanArr.length; i3++) {
                    if (suggestionSpan.equals(suggestionSpanArr[i3])) {
                        spanStart = Math.min(spanStart, spanned.getSpanStart(suggestionSpanArr[i3]));
                        spanEnd = Math.max(spanEnd, spanned.getSpanEnd(suggestionSpanArr[i3]));
                        suggestionSpanArr[i3] = null;
                    }
                }
                if (spanStart == this.f4521d && spanEnd == this.f4522e) {
                    suggestionSpanArr[i2] = suggestionSpanArr[i];
                    i2++;
                }
            }
            i++;
        }
        return i2 == i ? suggestionSpanArr : (SuggestionSpan[]) Arrays.copyOfRange(suggestionSpanArr, 0, i2);
    }

    public C0875ap(CharSequence charSequence, int i, int i2, int i3, boolean z) {
        if (i < 0 || i3 < i || i3 > i2 || i2 > charSequence.length()) {
            throw new IndexOutOfBoundsException();
        }
        this.f4520c = charSequence;
        this.f4521d = i;
        this.f4522e = i2;
        this.f4523f = i3;
        this.f4519b = z;
        this.f4518a = this.f4520c.subSequence(this.f4521d, this.f4522e);
    }
}
