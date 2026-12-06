package com.blackberry.inputmethod.core.utils;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.at */
/* JADX INFO: loaded from: classes.dex */
public final class C0879at {
    /* JADX INFO: renamed from: a */
    private static boolean m5662a(char c, char c2) {
        return 55296 <= c && c <= 56319 && 56320 <= c2 && c2 <= 57343;
    }

    /* JADX INFO: renamed from: a */
    public static int m5660a(CharSequence charSequence, int i) {
        int i2 = 1;
        if (charSequence == null) {
            return 1;
        }
        int iM5738a = EmojiUtils.m5738a(charSequence, i);
        if (iM5738a != 0 || charSequence.length() <= 0) {
            return iM5738a;
        }
        int length = charSequence.length();
        if (length >= 2 && m5662a(charSequence.charAt(length - 2), charSequence.charAt(length - 1))) {
            return 2;
        }
        while (i2 < length && Character.getType(charSequence.charAt(length - i2)) == 6) {
            i2++;
        }
        return i2;
    }

    /* JADX INFO: renamed from: b */
    public static int m5663b(CharSequence charSequence, int i) {
        int i2 = 1;
        if (charSequence == null) {
            return 1;
        }
        int iM5742b = EmojiUtils.m5742b(charSequence, i);
        if (iM5742b != 0 || charSequence.length() <= 0) {
            return iM5742b;
        }
        int length = charSequence.length();
        if (length >= 2 && m5662a(charSequence.charAt(0), charSequence.charAt(1))) {
            return 2;
        }
        while (i2 < length && Character.getType(charSequence.charAt(i2)) == 6) {
            i2++;
        }
        return i2;
    }

    /* JADX INFO: renamed from: a */
    public static int m5661a(String str) {
        char[] charArray = str.toCharArray();
        if (str.length() != 2 || 55296 > charArray[0] || charArray[0] > 56319 || 56320 > charArray[1] || charArray[1] > 57343) {
            return 0;
        }
        return ((charArray[0] & 1023) << 10) + 65536 + (charArray[1] & 1023);
    }
}
