package com.blackberry.inputmethod.p059e;

import com.blackberry.inputmethod.core.SuggestedWords;
import com.blackberry.inputmethod.core.utils.StringUtils;

/* JADX INFO: renamed from: com.blackberry.inputmethod.e.a */
/* JADX INFO: loaded from: classes.dex */
public class C0914a {

    /* JADX INFO: renamed from: a */
    public final int f4623a;

    /* JADX INFO: renamed from: b */
    public final CharSequence f4624b;

    /* JADX INFO: renamed from: c */
    public final int f4625c;

    /* JADX INFO: renamed from: d */
    public final int f4626d;

    /* JADX INFO: renamed from: e */
    public final int f4627e;

    /* JADX INFO: renamed from: f */
    public final SuggestedWords.SuggestedWordInfo f4628f;

    /* JADX INFO: renamed from: g */
    public final C0914a f4629g;

    /* JADX INFO: renamed from: h */
    public final boolean f4630h;

    /* JADX INFO: renamed from: i */
    private final int f4631i;

    /* JADX INFO: renamed from: j */
    private final long f4632j;

    /* JADX INFO: renamed from: k */
    private final int f4633k;

    private C0914a(int i, CharSequence charSequence, int i2, int i3, int i4, int i5, SuggestedWords.SuggestedWordInfo suggestedWordInfo, int i6, C0914a c0914a, long j, boolean z) {
        this.f4631i = i;
        this.f4624b = charSequence;
        this.f4623a = i2;
        this.f4625c = i3;
        this.f4626d = i4;
        this.f4627e = i5;
        this.f4632j = j;
        this.f4628f = suggestedWordInfo;
        this.f4633k = i6;
        this.f4629g = c0914a;
        this.f4630h = z;
        if (5 == this.f4631i) {
            if (this.f4628f == null) {
                throw new RuntimeException("Wrong event: SUGGESTION_PICKED event must have a non-null SuggestedWordInfo");
            }
        } else if (this.f4628f != null) {
            throw new RuntimeException("Wrong event: only SUGGESTION_PICKED events may have a non-null SuggestedWordInfo");
        }
    }

    /* JADX INFO: renamed from: a */
    public static C0914a m5906a(int i, int i2, int i3, int i4, long j, boolean z) {
        return new C0914a(1, null, i, i2, i3, i4, null, z ? 2 : 0, null, j, false);
    }

    /* JADX INFO: renamed from: a */
    public static C0914a m5912a(int i, int i2, C0914a c0914a, boolean z, long j, boolean z2) {
        return new C0914a(1, null, i, i2, -4, -4, null, z ? 2 : 0, c0914a, j, z2);
    }

    /* JADX INFO: renamed from: a */
    public static C0914a m5914a(int i, CharSequence charSequence, int i2, C0914a c0914a, boolean z, long j, boolean z2) {
        return new C0914a(6, charSequence, i, i2, -4, -4, null, z ? 2 : 0, c0914a, j, z2);
    }

    /* JADX INFO: renamed from: a */
    public static C0914a m5911a(int i, int i2, C0914a c0914a, boolean z, long j) {
        return m5912a(i, i2, c0914a, z, j, false);
    }

    /* JADX INFO: renamed from: a */
    public static C0914a m5913a(int i, int i2, C0914a c0914a, boolean z, boolean z2, long j) {
        return new C0914a(1, null, i, i2, -4, -4, null, (z ? 2 : 0) | 16 | (z2 ? 32 : 0), c0914a, j, false);
    }

    /* JADX INFO: renamed from: a */
    public static C0914a m5910a(int i, int i2, C0914a c0914a) {
        return new C0914a(1, null, i, i2, -4, -4, null, 1, c0914a, -1L, false);
    }

    /* JADX INFO: renamed from: a */
    public static C0914a m5909a(int i, int i2, long j, C0914a c0914a) {
        return new C0914a(1, null, i, i2, -1, -1, null, 0, c0914a, j, false);
    }

    /* JADX INFO: renamed from: a */
    public static C0914a m5907a(int i, int i2, int i3, int i4, long j, boolean z, boolean z2) {
        return new C0914a(1, null, i, i2, i3, i4, null, (z ? 2 : 0) | 16 | (z2 ? 32 : 0), null, j, false);
    }

    /* JADX INFO: renamed from: a */
    public static C0914a m5908a(int i, int i2, int i3, boolean z) {
        return new C0914a(1, null, i, 0, i2, i3, null, 0, null, -1L, z);
    }

    /* JADX INFO: renamed from: a */
    public static C0914a m5915a(SuggestedWords.SuggestedWordInfo suggestedWordInfo) {
        return new C0914a(5, suggestedWordInfo.mWord, -1, 0, -2, -2, suggestedWordInfo, 0, null, -1L, false);
    }

    /* JADX INFO: renamed from: a */
    public static C0914a m5918a(CharSequence charSequence, int i) {
        return new C0914a(6, charSequence, -1, i, -1, -1, null, 0, null, -1L, false);
    }

    /* JADX INFO: renamed from: b */
    public static C0914a m5919b(SuggestedWords.SuggestedWordInfo suggestedWordInfo) {
        return new C0914a(5, suggestedWordInfo.mWord, suggestedWordInfo.mWord.charAt(0), 0, -2, -2, suggestedWordInfo, 0, null, -1L, false);
    }

    /* JADX INFO: renamed from: a */
    public static C0914a m5916a(C0914a c0914a) {
        return new C0914a(c0914a.f4631i, c0914a.f4624b, c0914a.f4623a, c0914a.f4625c, c0914a.f4626d, c0914a.f4627e, c0914a.f4628f, c0914a.f4633k | 4, c0914a.f4629g, c0914a.f4632j, false);
    }

    /* JADX INFO: renamed from: a */
    public static C0914a m5905a() {
        return new C0914a(0, null, -1, 0, -1, -1, null, 0, null, -1L, false);
    }

    /* JADX INFO: renamed from: b */
    public long m5921b() {
        return this.f4632j;
    }

    /* JADX INFO: renamed from: a */
    public static C0914a m5917a(C0914a c0914a, C0914a c0914a2) {
        int i = 0;
        C0914a c0914a3 = c0914a;
        while (true) {
            c0914a3 = c0914a3.f4629g;
            if (c0914a3 == null) {
                break;
            }
            i++;
        }
        C0914a[] c0914aArr = new C0914a[i + 1];
        C0914a c0914a4 = c0914a;
        for (int i2 = 0; i2 <= i; i2++) {
            c0914aArr[i2] = c0914a4;
            c0914a4 = c0914a4.f4629g;
        }
        C0914a c0914a5 = c0914aArr[i];
        c0914aArr[i] = new C0914a(c0914a5.f4631i, c0914a5.f4624b, c0914a5.f4623a, c0914a5.f4625c, c0914a5.f4626d, c0914a5.f4627e, c0914a5.f4628f, c0914a5.f4633k, c0914a2, c0914a5.f4632j, c0914a5.f4630h);
        for (int i3 = i - 1; i3 >= 0; i3--) {
            C0914a c0914a6 = c0914aArr[i3];
            c0914aArr[i3] = new C0914a(c0914a6.f4631i, c0914a6.f4624b, c0914a6.f4623a, c0914a6.f4625c, c0914a6.f4626d, c0914a6.f4627e, c0914a6.f4628f, c0914a6.f4633k, c0914aArr[i3 + 1], c0914a6.f4632j, c0914a6.f4630h);
        }
        return c0914aArr[0];
    }

    /* JADX INFO: renamed from: c */
    public boolean m5922c() {
        return -1 == this.f4623a;
    }

    /* JADX INFO: renamed from: d */
    public boolean m5923d() {
        return (this.f4633k & 2) != 0;
    }

    /* JADX INFO: renamed from: e */
    public boolean m5924e() {
        return (this.f4633k & 4) != 0;
    }

    /* JADX INFO: renamed from: f */
    public boolean m5925f() {
        return 4 == this.f4631i;
    }

    /* JADX INFO: renamed from: g */
    public boolean m5926g() {
        return 1 == this.f4631i;
    }

    /* JADX INFO: renamed from: h */
    public boolean m5927h() {
        return (this.f4633k & 16) != 0;
    }

    /* JADX INFO: renamed from: i */
    public boolean m5928i() {
        return (this.f4633k & 32) != 0;
    }

    /* JADX INFO: renamed from: j */
    public boolean m5929j() {
        return 5 == this.f4631i;
    }

    /* JADX INFO: renamed from: k */
    public boolean m5930k() {
        return this.f4631i != 0;
    }

    /* JADX INFO: renamed from: l */
    public boolean m5931l() {
        return this.f4630h;
    }

    /* JADX INFO: renamed from: m */
    public boolean m5932m() {
        return this.f4626d == -4;
    }

    /* JADX INFO: renamed from: n */
    public CharSequence m5933n() {
        if (m5924e()) {
            return "";
        }
        switch (this.f4631i) {
            case 0:
            case 2:
            case 3:
                return "";
            case 1:
                return StringUtils.newSingleCodePointString(this.f4623a);
            case 4:
            case 5:
            case 6:
                return this.f4624b;
            default:
                throw new RuntimeException("Unknown event type: " + this.f4631i);
        }
    }

    /* JADX INFO: renamed from: b */
    public static C0914a m5920b(C0914a c0914a) {
        return new C0914a(c0914a.f4631i, c0914a.f4624b, c0914a.f4623a, c0914a.f4625c, c0914a.f4626d, c0914a.f4627e, c0914a.f4628f, c0914a.f4633k, c0914a.f4629g, c0914a.f4632j, true);
    }
}
