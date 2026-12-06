package com.blackberry.inputmethod.keyboard.internal;

import com.blackberry.inputmethod.core.utils.StringUtils;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.y */
/* JADX INFO: loaded from: classes.dex */
public final class KeySpecParser {
    /* JADX INFO: renamed from: e */
    private static boolean hasIcon(String str) {
        return str.startsWith("!icon/");
    }

    /* JADX INFO: renamed from: b */
    private static boolean hasCode(String str, int i) {
        int i2;
        if (i <= 0 || (i2 = i + 1) >= str.length()) {
            return false;
        }
        return str.startsWith("!code/", i2) || str.startsWith("0x", i2);
    }

    /* JADX INFO: renamed from: f */
    private static String m7460f(String str) {
        int i;
        if (str.indexOf(92) < 0) {
            return str;
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '\\' && (i = i2 + 1) < length) {
                sb.append(str.charAt(i));
                i2 = i;
            } else {
                sb.append(cCharAt);
            }
            i2++;
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: g */
    private static int m7462g(String str) {
        int i;
        int length = str.length();
        if (str.indexOf(92) < 0) {
            int iIndexOf = str.indexOf(124);
            if (iIndexOf != 0) {
                return iIndexOf;
            }
            if (length == 1) {
                return -1;
            }
            throw new a("Empty label");
        }
        int i2 = 0;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '\\' && (i = i2 + 1) < length) {
                i2 = i;
            } else if (cCharAt == '|') {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    private static String m7455c(String str, int i) {
        return i < 0 ? str : str.substring(0, i);
    }

    /* JADX INFO: renamed from: d */
    private static String m7457d(String str, int i) {
        return str.substring(i + 1);
    }

    /* JADX INFO: renamed from: e */
    private static void checkDoubleLabelEnd(String str, int i) {
        if (m7462g(m7457d(str, i)) < 0) {
            return;
        }
        throw new a("Multiple |: " + str);
    }

    /* JADX INFO: renamed from: a */
    public static String m7450a(String str) {
        if (str == null || hasIcon(str)) {
            return null;
        }
        String strM7460f = m7460f(m7455c(str, m7462g(str)));
        if (!strM7460f.isEmpty()) {
            return strM7460f;
        }
        throw new a("Empty label: " + str);
    }

    /* JADX INFO: renamed from: f */
    private static String m7461f(String str, int i) {
        if (i <= 0) {
            return null;
        }
        checkDoubleLabelEnd(str, i);
        return m7460f(m7457d(str, i));
    }

    /* JADX INFO: renamed from: b */
    public static String m7452b(String str) {
        if (str == null) {
            return null;
        }
        int iM7462g = m7462g(str);
        if (hasCode(str, iM7462g)) {
            return null;
        }
        String strM7461f = m7461f(str, iM7462g);
        if (strM7461f != null) {
            if (StringUtils.m5461a(strM7461f) == 1) {
                return null;
            }
            if (!strM7461f.isEmpty()) {
                return strM7461f;
            }
            throw new a("Empty outputText: " + str);
        }
        String strM7450a = m7450a(str);
        if (strM7450a == null) {
            throw new a("Empty label: " + str);
        }
        if (StringUtils.m5461a(strM7450a) == 1) {
            return null;
        }
        return strM7450a;
    }

    /* JADX INFO: renamed from: c */
    public static int m7454c(String str) {
        if (str == null) {
            return -21;
        }
        int iM7462g = m7462g(str);
        if (hasCode(str, iM7462g)) {
            checkDoubleLabelEnd(str, iM7462g);
            return parseCode(m7457d(str, iM7462g), -21);
        }
        String strM7461f = m7461f(str, iM7462g);
        if (strM7461f != null) {
            if (StringUtils.m5461a(strM7461f) == 1) {
                return strM7461f.codePointAt(0);
            }
            return -4;
        }
        String strM7450a = m7450a(str);
        if (strM7450a == null) {
            throw new a("Empty label: " + str);
        }
        if (StringUtils.m5461a(strM7450a) == 1) {
            return strM7450a.codePointAt(0);
        }
        return -4;
    }

    /* JADX INFO: renamed from: a */
    public static int parseCode(String str, int i) {
        if (str == null) {
            return i;
        }
        if (str.startsWith("!code/")) {
            return KeyboardCodesSet.getCode(str.substring(6));
        }
        return str.startsWith("0x") ? Integer.parseInt(str.substring(2), 16) : i;
    }

    /* JADX INFO: renamed from: a */
    public static int[] m7451a(String[] strArr) {
        int[] iArr = new int[strArr == null ? 0 : strArr.length];
        int i = 0;
        while (true) {
            if (i >= (strArr == null ? 0 : strArr.length)) {
                return iArr;
            }
            iArr[i] = m7456d(strArr[i]);
            i++;
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m7456d(String str) {
        if (str != null && hasIcon(str)) {
            return KeyboardIconsSet.getIconId(m7455c(str, m7462g(str)).substring(6));
        }
        return 0;
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.y$a */
    public static final class a extends RuntimeException {
        public a(String str) {
            super(str);
        }
    }
}
