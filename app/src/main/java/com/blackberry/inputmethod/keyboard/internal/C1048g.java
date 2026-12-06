package com.blackberry.inputmethod.keyboard.internal;

import android.text.TextUtils;
import com.blackberry.inputmethod.core.utils.StringUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1048g {

    /* JADX INFO: renamed from: a */
    private static final String f6127a = StringUtils.newSingleCodePointString(59);

    /* JADX INFO: renamed from: b */
    private static final String f6128b = StringUtils.newSingleCodePointString(44);

    /* JADX INFO: renamed from: c */
    private static final String f6129c = "\\|";

    /* JADX INFO: renamed from: g */
    private static String m7349g(String str) {
        String[] strArrSplit = str.split(f6129c, -1);
        return strArrSplit.length <= 1 ? str : strArrSplit[0];
    }

    /* JADX INFO: renamed from: a */
    public static String m7343a(String str) {
        String strM7349g = m7349g(str);
        StringBuilder sb = new StringBuilder();
        for (String str2 : strM7349g.split(f6128b)) {
            sb.appendCodePoint(Integer.parseInt(str2, 16));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    public static String m7344b(String str) {
        return str.split(f6127a, -1)[0];
    }

    /* JADX INFO: renamed from: c */
    public static List<String> m7345c(String str) {
        String[] strArrSplit = str.split(f6127a, -1);
        ArrayList arrayList = new ArrayList();
        for (String str2 : strArrSplit) {
            arrayList.add(m7343a(str2));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    private static String m7350h(String str) {
        String[] strArrSplit = str.split(f6129c, -1);
        if (strArrSplit.length <= 1) {
            return str;
        }
        return TextUtils.isEmpty(strArrSplit[1]) ? strArrSplit[0] : strArrSplit[1];
    }

    /* JADX INFO: renamed from: d */
    public static int m7346d(String str) {
        String[] strArrSplit = str.split(f6129c, -1);
        if (strArrSplit.length <= 2) {
            return 0;
        }
        try {
            return Integer.parseInt(strArrSplit[2]);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: e */
    public static int m7347e(String str) {
        String strM7350h = m7350h(str);
        if (strM7350h.indexOf(44) < 0) {
            return Integer.parseInt(strM7350h, 16);
        }
        return -4;
    }

    /* JADX INFO: renamed from: f */
    public static String m7348f(String str) {
        String strM7350h = m7350h(str);
        if (strM7350h.indexOf(44) < 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String str2 : strM7350h.split(f6128b)) {
            sb.appendCodePoint(Integer.parseInt(str2, 16));
        }
        return sb.toString();
    }
}
