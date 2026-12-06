package com.blackberry.inputmethod.p061g;

import com.blackberry.inputmethod.core.settings.SettingsValues;
import com.blackberry.inputmethod.core.utils.StringUtils;
import com.blackberry.inputmethod.p059e.C0914a;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.blackberry.inputmethod.g.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0932e {

    /* JADX INFO: renamed from: a */
    private static final String f4762a = "e";

    /* JADX INFO: renamed from: b */
    private boolean f4763b = false;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.g.e$a */
    private enum a {
        BACKSPACE,
        INS_SPACE,
        INS_FOCUS,
        DUMB_MODE
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.g.e$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final C0914a f4770a;

        /* JADX INFO: renamed from: b */
        public final boolean f4771b;

        /* JADX INFO: renamed from: c */
        public final boolean f4772c;

        /* JADX INFO: renamed from: d */
        public final boolean f4773d;

        private b(C0914a c0914a, boolean z, boolean z2, boolean z3) {
            this.f4770a = c0914a;
            this.f4771b = z;
            this.f4772c = z2;
            this.f4773d = z3;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m6073a() {
        return this.f4763b;
    }

    /* JADX INFO: renamed from: b */
    public void m6074b() {
        this.f4763b = false;
    }

    /* JADX INFO: renamed from: a */
    public b m6072a(String str, C0914a c0914a, boolean z, SettingsValues settingsValues, boolean z2) {
        boolean z3;
        boolean z4;
        C0914a c0914aM5917a;
        boolean z5;
        boolean z6;
        boolean z7 = settingsValues.mSpacingAndPunctuations.mCurrentLanguageHasSpaces;
        if (!c0914a.m5926g()) {
            return new b(c0914a, false, false, false);
        }
        int length = str.length();
        if (length > 0 && str.charAt(length - 1) == ' ' && !z) {
            return new b(c0914a, false, false, false);
        }
        a[] aVarArrM6071a = m6071a(str, c0914a.f4623a, settingsValues, c0914a);
        int length2 = aVarArrM6071a.length - 1;
        if (Arrays.asList(aVarArrM6071a).contains(a.DUMB_MODE)) {
            this.f4763b = true;
            return new b(c0914a, false, false, false);
        }
        boolean z8 = false;
        if (length2 > 0 || (length2 == 0 && aVarArrM6071a[0] != a.INS_FOCUS)) {
            if (aVarArrM6071a[length2] != a.INS_SPACE) {
                z3 = false;
            } else if (!z || z2) {
                length2--;
                z3 = false;
            } else {
                z3 = true;
            }
            C0914a c0914aM5909a = c0914a;
            int i = length2;
            boolean z9 = false;
            boolean z10 = false;
            while (i >= 0) {
                switch (aVarArrM6071a[i]) {
                    case BACKSPACE:
                        z6 = z3;
                        long jM5921b = c0914a.m5921b();
                        if (i == length2) {
                            c0914aM5909a = null;
                        }
                        c0914aM5909a = C0914a.m5909a(-1, -5, jM5921b, c0914aM5909a);
                        z9 = true;
                        z10 = true;
                        break;
                    case INS_SPACE:
                        z6 = z3;
                        if (z7) {
                            long jM5921b2 = c0914a.m5921b();
                            if (i == length2) {
                                c0914aM5909a = null;
                            }
                            c0914aM5909a = C0914a.m5909a(32, 0, jM5921b2, c0914aM5909a);
                            z9 = true;
                        }
                        break;
                    case INS_FOCUS:
                        int i2 = c0914a.f4623a;
                        z6 = z3;
                        long jM5921b3 = c0914a.m5921b();
                        if (i == length2) {
                            c0914aM5909a = null;
                        }
                        c0914aM5909a = C0914a.m5909a(i2, 0, jM5921b3, c0914aM5909a);
                        z9 = true;
                        break;
                    default:
                        z6 = z3;
                        break;
                }
                i--;
                z3 = z6;
            }
            boolean z11 = z3;
            if (c0914a.f4629g != null) {
                z4 = z11;
                c0914aM5917a = C0914a.m5917a(c0914aM5909a, c0914a.f4629g);
                z8 = z9;
                z5 = z10;
            } else {
                z4 = z11;
                c0914aM5917a = c0914aM5909a;
                z8 = z9;
                z5 = z10;
            }
        } else {
            c0914aM5917a = c0914a;
            z5 = false;
            z4 = false;
        }
        return new b(c0914aM5917a, z5, z8, z4);
    }

    /* JADX INFO: renamed from: a */
    private a[] m6071a(String str, int i, SettingsValues settingsValues, C0914a c0914a) {
        ArrayList arrayList = new ArrayList();
        boolean zM5184f = settingsValues.m5184f(i);
        boolean zM5186g = settingsValues.m5186g(i);
        if (c0914a.f4629g != null && !this.f4763b) {
            if (StringUtils.m5479b(c0914a.f4629g.f4623a)) {
                arrayList.add(a.INS_FOCUS);
                arrayList.add(a.DUMB_MODE);
            }
        } else {
            if (zM5184f && (str.length() - 1 == 0 || (str.length() - 1 > 0 && !Character.isWhitespace(str.charAt(str.length() - 1))))) {
                arrayList.add(a.INS_SPACE);
            } else if (zM5186g && str.length() - 1 > 0 && Character.isWhitespace(str.charAt(str.length() - 1)) && str.charAt(str.length() - 1) != '\n') {
                arrayList.add(a.BACKSPACE);
            }
            arrayList.add(a.INS_FOCUS);
            if (!StringUtils.m5485c((CharSequence) (str + i))) {
                if (StringUtils.m5480b((CharSequence) (str + i))) {
                    arrayList.add(a.DUMB_MODE);
                } else if (zM5186g) {
                    arrayList.add(a.INS_SPACE);
                }
            } else {
                arrayList.add(a.DUMB_MODE);
            }
        }
        return (a[]) arrayList.toArray(new a[0]);
    }
}
