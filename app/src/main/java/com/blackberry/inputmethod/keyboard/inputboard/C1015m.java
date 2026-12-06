package com.blackberry.inputmethod.keyboard.inputboard;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.inputboard.m */
/* JADX INFO: loaded from: classes.dex */
public final class C1015m {

    /* JADX INFO: renamed from: a */
    private static final Pattern f5826a = Pattern.compile("([^\\s]+(\\.(?i)(jpg|png|gif|bmp))$)");

    /* JADX INFO: renamed from: a */
    public static boolean m7077a(String str) {
        return f5826a.matcher(str).matches();
    }

    /* JADX INFO: renamed from: b */
    public static String m7078b(String str) {
        if (m7079c(str)) {
            return str;
        }
        return "https://" + str;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m7079c(String str) {
        try {
            new URL(str);
            return true;
        } catch (MalformedURLException unused) {
            return false;
        }
    }
}
