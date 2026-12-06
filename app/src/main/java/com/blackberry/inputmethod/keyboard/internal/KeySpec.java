package com.blackberry.inputmethod.keyboard.internal;

import android.text.TextUtils;
import com.blackberry.inputmethod.core.Constants;
import com.blackberry.inputmethod.core.utils.StringUtils;
import java.util.Locale;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.x */
/* JADX INFO: loaded from: classes.dex */
public class KeySpec {

    /* JADX INFO: renamed from: e */
    private static KeySpec f6289e;

    /* JADX INFO: renamed from: a */
    private final int f6290a;

    /* JADX INFO: renamed from: b */
    private final String f6291b;

    /* JADX INFO: renamed from: c */
    private final int f6292c;

    /* JADX INFO: renamed from: d */
    private final String f6293d;

    public KeySpec(String str, int i, int i2, String str2) {
        this.f6291b = str;
        this.f6292c = i;
        this.f6290a = i2;
        this.f6293d = str2;
    }

    public KeySpec(String str, boolean z, Locale locale) {
        if (TextUtils.isEmpty(str)) {
            throw new KeySpecParser.a("Empty key spec");
        }
        if (z && locale == null) {
            throw new IllegalArgumentException("Invalid null locale reference");
        }
        this.f6291b = StringUtils.m5466a(KeySpecParser.m7450a(str), z, locale, true);
        int iM5460a = StringUtils.m5460a(KeySpecParser.m7454c(str), z, locale, true);
        String strM5466a = null;
        if (iM5460a != -21) {
            strM5466a = StringUtils.m5466a(KeySpecParser.m7452b(str), z, locale, true);
        } else if (str != null) {
            iM5460a = -4;
            strM5466a = this.f6291b;
        }
        this.f6290a = iM5460a;
        this.f6293d = strM5466a;
        this.f6292c = KeySpecParser.m7456d(str);
    }

    public KeySpec(String str, String str2, int i, boolean z, Locale locale) {
        if (z && locale == null) {
            throw new IllegalArgumentException("Invalid null locale reference");
        }
        this.f6292c = KeySpecParser.m7456d(str);
        int iM7454c = KeySpecParser.m7454c(str);
        if (str2 != null) {
            this.f6291b = str2;
        } else if (iM7454c >= 65536) {
            this.f6291b = new StringBuilder().appendCodePoint(iM7454c).toString();
        } else {
            this.f6291b = StringUtils.toUpperCaseOfStringForLocale(KeySpecParser.m7450a(str), iM7454c != 32 && z, locale);
        }
        String upperCaseOfStringForLocale = StringUtils.toUpperCaseOfStringForLocale(KeySpecParser.m7452b(str), z, locale);
        if (iM7454c == -21 && TextUtils.isEmpty(upperCaseOfStringForLocale) && !TextUtils.isEmpty(this.f6291b)) {
            if (StringUtils.m5461a(this.f6291b) != 1) {
                upperCaseOfStringForLocale = this.f6291b;
                this.f6290a = -4;
            } else if (i != -21) {
                this.f6290a = i;
            } else {
                this.f6290a = this.f6291b.codePointAt(0);
            }
        } else if (iM7454c == -21 && upperCaseOfStringForLocale != null) {
            if (StringUtils.m5461a(upperCaseOfStringForLocale) == 1) {
                this.f6290a = upperCaseOfStringForLocale.codePointAt(0);
                upperCaseOfStringForLocale = null;
            } else {
                this.f6290a = -4;
            }
        } else {
            this.f6290a = StringUtils.toUpperCaseOfCodeForLocale(iM7454c, z, locale);
        }
        this.f6293d = upperCaseOfStringForLocale;
    }

    /* JADX INFO: renamed from: a */
    public static KeySpec m7444a() {
        if (f6289e == null) {
            f6289e = new KeySpec("", 0, -21, "");
        }
        return f6289e;
    }

    public int hashCode() {
        int i = (((this.f6290a + 31) * 31) + this.f6292c) * 31;
        String str = this.f6291b;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f6293d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeySpec)) {
            return false;
        }
        KeySpec c1065x = (KeySpec) obj;
        return this.f6290a == c1065x.f6290a && this.f6292c == c1065x.f6292c && TextUtils.equals(this.f6291b, c1065x.f6291b) && TextUtils.equals(this.f6293d, c1065x.f6293d);
    }

    public String toString() {
        String str;
        if (this.f6292c == 0) {
            str = this.f6291b;
        } else {
            str = "!icon/" + KeyboardIconsSet.getIconName(this.f6292c);
        }
        int i = this.f6290a;
        String strPrintableCode = i == -4 ? this.f6293d : Constants.printableCode(i);
        if (StringUtils.m5461a(str) == 1 && str.codePointAt(0) == this.f6290a) {
            return strPrintableCode;
        }
        return str + "|" + strPrintableCode;
    }

    /* JADX INFO: renamed from: b */
    public int m7445b() {
        return this.f6290a;
    }

    /* JADX INFO: renamed from: c */
    public int m7446c() {
        return this.f6292c;
    }

    /* JADX INFO: renamed from: d */
    public String m7447d() {
        return this.f6291b;
    }

    /* JADX INFO: renamed from: e */
    public String m7448e() {
        return this.f6293d;
    }
}
