package com.blackberry.util;

/* JADX INFO: renamed from: com.blackberry.util.c */
/* JADX INFO: loaded from: classes.dex */
public class C1147c {
    /* JADX INFO: renamed from: a */
    public static String m8057a(String str) {
        return str.replace(" ", "_");
    }

    /* JADX INFO: renamed from: a */
    public static String m8058a(String str, String str2) {
        if (str == null && (str2 == null || str2.isEmpty())) {
            throw new NullPointerException("Incorrect parameter: can not be empty or null.");
        }
        return str == null ? str2 : str;
    }
}
