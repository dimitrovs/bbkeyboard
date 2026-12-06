package com.blackberry.inputmethod.core.utils;

import android.text.TextUtils;
import com.blackberry.inputmethod.core.SubtypeSwitcher;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.nuanceshim.NuanceSDK;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.aa */
/* JADX INFO: loaded from: classes.dex */
public final class C0860aa {

    /* JADX INFO: renamed from: a */
    private static final HashMap<String, Locale> f4459a = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public static Locale m5507a(String str) {
        if (str == null) {
            return null;
        }
        synchronized (f4459a) {
            Locale locale = f4459a.get(str);
            if (locale != null) {
                return locale;
            }
            String[] strArrSplit = str.split("_", 3);
            if (strArrSplit.length == 1 && strArrSplit[0].equals(str)) {
                strArrSplit = str.split("-", 3);
            }
            if (strArrSplit.length >= 1 && "tl".equals(strArrSplit[0])) {
                strArrSplit[0] = "fil";
            }
            if (strArrSplit.length == 1) {
                locale = new Locale(strArrSplit[0]);
            } else if (strArrSplit.length == 2) {
                locale = new Locale(strArrSplit[0], strArrSplit[1]);
            } else if (strArrSplit.length == 3) {
                locale = new Locale(strArrSplit[0], strArrSplit[1], strArrSplit[2]);
            }
            if (locale != null) {
                f4459a.put(str, locale);
            }
            return locale;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m5509a(Locale locale) {
        return locale != null && locale.getLanguage().equals("zz");
    }

    /* JADX INFO: renamed from: b */
    public static boolean m5511b(Locale locale) {
        return locale != null && locale.getLanguage().equals(NuanceSDK.CHINESE_LOCALE);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m5508a() {
        return m5511b(SubtypeSwitcher.getInstance().getCurrentSubtypeLocale());
    }

    /* JADX INFO: renamed from: c */
    public static boolean m5513c(Locale locale) {
        return locale != null && m5511b(locale) && locale.getVariant().equals("pinyin");
    }

    /* JADX INFO: renamed from: b */
    public static boolean m5510b() {
        return m5513c(SubtypeSwitcher.getInstance().getCurrentSubtypeLocale());
    }

    /* JADX INFO: renamed from: d */
    public static boolean m5515d(Locale locale) {
        return locale != null && m5511b(locale) && locale.getVariant().equals("stroke");
    }

    /* JADX INFO: renamed from: e */
    public static boolean m5517e(Locale locale) {
        return locale != null && m5511b(locale) && locale.getVariant().equals("zhuyin");
    }

    /* JADX INFO: renamed from: f */
    public static boolean m5519f(Locale locale) {
        return locale != null && m5511b(locale) && locale.getVariant().equals(NuanceSDK.CANGJIE_VARIANT);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m5512c() {
        return m5519f(SubtypeSwitcher.getInstance().getCurrentSubtypeLocale());
    }

    /* JADX INFO: renamed from: g */
    public static boolean m5521g(Locale locale) {
        return locale != null && (locale.getLanguage().equals(NuanceSDK.CHINESE_LOCALE) || locale.getLanguage().equals("ja"));
    }

    /* JADX INFO: renamed from: d */
    public static boolean m5514d() {
        return m5522h(SubtypeSwitcher.getInstance().getCurrentSubtypeLocale());
    }

    /* JADX INFO: renamed from: h */
    public static boolean m5522h(Locale locale) {
        return locale != null && locale.getLanguage().equals("ja");
    }

    /* JADX INFO: renamed from: e */
    public static boolean m5516e() {
        return m5524j(SubtypeSwitcher.getInstance().getCurrentSubtypeLocale());
    }

    /* JADX INFO: renamed from: j */
    private static boolean m5524j(Locale locale) {
        return locale != null && locale.getLanguage().equals("ko");
    }

    /* JADX INFO: renamed from: f */
    public static boolean m5518f() {
        return m5525k(SubtypeSwitcher.getInstance().getCurrentSubtypeLocale());
    }

    /* JADX INFO: renamed from: k */
    private static boolean m5525k(Locale locale) {
        return locale != null && locale.getLanguage().equals("hi");
    }

    /* JADX INFO: renamed from: g */
    public static boolean m5520g() {
        return m5526l(SubtypeSwitcher.getInstance().getCurrentSubtypeLocale());
    }

    /* JADX INFO: renamed from: l */
    private static boolean m5526l(Locale locale) {
        return (locale == null || !TextUtils.equals(locale.getLanguage(), "fr") || TextUtils.equals(locale.getCountry(), "CA")) ? false : true;
    }

    /* JADX INFO: renamed from: i */
    public static String m5523i(Locale locale) {
        if (m5519f(locale)) {
            return Settings.getInstance().getCurrent().f4124bg == 0 ? NuanceSDK.CANGJIE_VARIANT : NuanceSDK.QUICK_CANGJIE_VARIANT;
        }
        return locale.getVariant();
    }
}
