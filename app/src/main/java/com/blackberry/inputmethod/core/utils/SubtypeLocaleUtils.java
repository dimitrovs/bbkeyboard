package com.blackberry.inputmethod.core.utils;

import android.content.Context;
import android.content.res.Resources;
import android.view.inputmethod.InputMethodSubtype;
import com.blackberry.keyboard.R;
import com.blackberry.nuanceshim.NuanceSDK;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.am */
/* JADX INFO: loaded from: classes.dex */
public final class SubtypeLocaleUtils {

    /* JADX INFO: renamed from: a */
    private static final String f4494a = "am";

    /* JADX INFO: renamed from: b */
    private static volatile boolean sInitialized = false;

    /* JADX INFO: renamed from: d */
    private static Resources sResources;

    /* JADX INFO: renamed from: e */
    private static String[] sPredefinedKeyboardLayoutSet;

    /* JADX INFO: renamed from: l */
    private static final String[] f4505l;

    /* JADX INFO: renamed from: c */
    private static final Object sInitializeLock = new Object();

    /* JADX INFO: renamed from: f */
    private static final HashMap<String, String> sKeyboardLayoutToDisplayNameMap = new HashMap<>();

    /* JADX INFO: renamed from: g */
    private static final HashMap<String, Integer> sKeyboardLayoutToNameIdsMap = new HashMap<>();

    /* JADX INFO: renamed from: h */
    private static final HashMap<String, Integer> sExceptionalLocaleToNameIdsMap = new HashMap<>();

    /* JADX INFO: renamed from: i */
    private static final HashMap<String, Integer> sExceptionalLocaleToWithLayoutNameIdsMap = new HashMap<>();

    /* JADX INFO: renamed from: j */
    private static final HashMap<String, String> sLocaleAndExtraValueToKeyboardLayoutSetMap = new HashMap<>();

    /* JADX INFO: renamed from: k */
    private static final String[] f4504k = {"ja", NuanceSDK.CHINESE_LOCALE};

    static {
        Arrays.sort(f4504k);
        f4505l = new String[]{"ar", "fa", "iw"};
        Arrays.sort(f4505l);
    }

    private SubtypeLocaleUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static void m5616a(Context context) {
        synchronized (sInitializeLock) {
            if (!sInitialized) {
                m5621b(context);
                sInitialized = true;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m5621b(Context context) {
        Resources resources = context.getResources();
        sResources = resources;
        String[] stringArray = resources.getStringArray(R.array.predefined_layouts);
        sPredefinedKeyboardLayoutSet = stringArray;
        String[] stringArray2 = resources.getStringArray(R.array.predefined_layout_display_names);
        int i = 0;
        for (int i2 = 0; i2 < stringArray.length; i2++) {
            String str = stringArray[i2];
            sKeyboardLayoutToDisplayNameMap.put(str, stringArray2[i2]);
            sKeyboardLayoutToNameIdsMap.put(str, Integer.valueOf(resources.getIdentifier("string/subtype_generic_" + str, null, "com.blackberry.keyboard")));
            sKeyboardLayoutToNameIdsMap.put(m5630f(str), Integer.valueOf(resources.getIdentifier("string/subtype_no_language_" + str, null, "com.blackberry.keyboard")));
        }
        sKeyboardLayoutToNameIdsMap.put("translit", Integer.valueOf(R.string.subtype_generic_translit));
        for (String str2 : resources.getStringArray(R.array.subtype_locale_exception_keys)) {
            sExceptionalLocaleToNameIdsMap.put(str2, Integer.valueOf(resources.getIdentifier("string/subtype_" + str2, null, "com.blackberry.keyboard")));
            sExceptionalLocaleToWithLayoutNameIdsMap.put(str2, Integer.valueOf(resources.getIdentifier("string/subtype_with_layout_" + str2, null, "com.blackberry.keyboard")));
        }
        String[] stringArray3 = resources.getStringArray(R.array.locale_and_extra_value_to_keyboard_layout_set_map);
        while (true) {
            int i3 = i + 1;
            if (i3 >= stringArray3.length) {
                return;
            }
            sLocaleAndExtraValueToKeyboardLayoutSetMap.put(stringArray3[i], stringArray3[i3]);
            i += 2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean isExceptionalLocale(String str) {
        return sExceptionalLocaleToNameIdsMap.containsKey(str);
    }

    /* JADX INFO: renamed from: f */
    private static final String m5630f(String str) {
        return "zz_" + str;
    }

    /* JADX INFO: renamed from: a */
    public static int getSubtypeNameId(String str, String str2) {
        if (isExceptionalLocale(str)) {
            return sExceptionalLocaleToWithLayoutNameIdsMap.get(str).intValue();
        }
        if ("zz".equals(str)) {
            str2 = m5630f(str2);
        }
        Integer num = sKeyboardLayoutToNameIdsMap.get(str2);
        return num == null ? R.string.subtype_generic : num.intValue();
    }

    /* JADX INFO: renamed from: g */
    private static Locale getDisplayLocaleOfSubtypeLocale(String str) {
        if ("zz".equals(str)) {
            return sResources.getConfiguration().locale;
        }
        return C0860aa.m5507a(str);
    }

    /* JADX INFO: renamed from: b */
    public static String m5620b(String str) {
        return getSubtypeLocaleDisplayNameInternal(str, sResources.getConfiguration().locale);
    }

    /* JADX INFO: renamed from: c */
    public static String m5624c(String str) {
        return getSubtypeLocaleDisplayNameInternal(str, getDisplayLocaleOfSubtypeLocale(str));
    }

    /* JADX INFO: renamed from: d */
    public static String m5627d(String str) {
        Locale localeM5507a = C0860aa.m5507a(str);
        return getSubtypeLocaleDisplayNameInternal(localeM5507a.getLanguage(), getDisplayLocaleOfSubtypeLocale(str));
    }

    /* JADX INFO: renamed from: a */
    private static String getSubtypeLocaleDisplayNameInternal(String str, Locale locale) {
        String displayName;
        if ("zz".equals(str)) {
            return sResources.getString(R.string.subtype_no_language);
        }
        final Integer num = sExceptionalLocaleToNameIdsMap.get(str);
        if (num != null && num.intValue() != 0) {
            displayName = new RunInLocale<String>() { // from class: com.blackberry.inputmethod.core.utils.am.1
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.blackberry.inputmethod.core.utils.RunInLocale
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public String job(Resources resources) {
                    return resources.getString(num.intValue());
                }
            }.runInLocale(sResources, locale);
        } else {
            displayName = C0860aa.m5507a(str).getDisplayName(locale);
        }
        return StringUtils.m5464a(displayName, locale);
    }

    /* JADX INFO: renamed from: a */
    private static String m5614a(InputMethodSubtype inputMethodSubtype, Locale locale) {
        if (inputMethodSubtype.containsExtraValueKey("UntranslatableReplacementStringInSubtypeName")) {
            return inputMethodSubtype.getExtraValueOf("UntranslatableReplacementStringInSubtypeName");
        }
        return getSubtypeLocaleDisplayNameInternal(inputMethodSubtype.getLocale(), locale);
    }

    /* JADX INFO: renamed from: a */
    public static String m5613a(InputMethodSubtype inputMethodSubtype) {
        return m5619b(inputMethodSubtype, sResources.getConfiguration().locale);
    }

    /* JADX INFO: renamed from: b */
    private static String m5619b(final InputMethodSubtype inputMethodSubtype, Locale locale) {
        final String strM5614a = m5614a(inputMethodSubtype, locale);
        final int nameResId = inputMethodSubtype.getNameResId();
        return StringUtils.m5464a(new RunInLocale<String>() { // from class: com.blackberry.inputmethod.core.utils.am.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.blackberry.inputmethod.core.utils.RunInLocale
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public String job(Resources resources) {
                try {
                    return resources.getString(nameResId, strM5614a);
                } catch (Resources.NotFoundException unused) {
                    C0861ab.m5533d(SubtypeLocaleUtils.f4494a, "Unknown subtype: mode=" + inputMethodSubtype.getMode() + " nameResId=" + inputMethodSubtype.getNameResId() + " locale=" + inputMethodSubtype.getLocale() + " extra=" + inputMethodSubtype.getExtraValue() + "\n" + DebugLogUtils.getStackTrace());
                    return "";
                }
            }
        }.runInLocale(sResources, locale), locale);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m5622b(InputMethodSubtype inputMethodSubtype) {
        return "zz".equals(inputMethodSubtype.getLocale());
    }

    /* JADX INFO: renamed from: a */
    public static boolean isNoLanguage(Locale locale) {
        if (locale == null) {
            return false;
        }
        return "zz".equals(locale.getLanguage());
    }

    /* JADX INFO: renamed from: c */
    public static Locale getSubtypeLocale(InputMethodSubtype inputMethodSubtype) {
        return C0860aa.m5507a(inputMethodSubtype.getLocale());
    }

    /* JADX INFO: renamed from: d */
    public static String m5626d(InputMethodSubtype inputMethodSubtype) {
        return m5629e(m5628e(inputMethodSubtype));
    }

    /* JADX INFO: renamed from: e */
    public static String m5629e(String str) {
        return sKeyboardLayoutToDisplayNameMap.get(str);
    }

    /* JADX INFO: renamed from: e */
    public static String m5628e(InputMethodSubtype inputMethodSubtype) {
        String extraValueOf = inputMethodSubtype.getExtraValueOf("KeyboardLayoutSet");
        if (extraValueOf == null) {
            extraValueOf = sLocaleAndExtraValueToKeyboardLayoutSetMap.get(inputMethodSubtype.getLocale() + ":" + inputMethodSubtype.getExtraValue());
        }
        if (extraValueOf != null) {
            return extraValueOf;
        }
        C0861ab.m5530b(f4494a, "KeyboardLayoutSet not found, use keypadVariant: locale=" + inputMethodSubtype.getLocale() + " extraValue=" + inputMethodSubtype.getExtraValue());
        return C0863ad.m5551f();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m5623b(Locale locale) {
        return Arrays.binarySearch(f4505l, locale.getLanguage()) >= 0;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m5631f(InputMethodSubtype inputMethodSubtype) {
        return m5623b(getSubtypeLocale(inputMethodSubtype));
    }

    /* JADX INFO: renamed from: g */
    public static String m5632g(InputMethodSubtype inputMethodSubtype) {
        return inputMethodSubtype.getExtraValueOf("ConverterDescriptor");
    }

    /* JADX INFO: renamed from: h */
    public static Set<Locale> getAdditionalLocalesFromSubtype(InputMethodSubtype inputMethodSubtype) {
        String extraValueOf;
        if (inputMethodSubtype == null || (extraValueOf = inputMethodSubtype.getExtraValueOf("AdditionalLocales")) == null) {
            return null;
        }
        TreeSet treeSet = new TreeSet(new Comparator<Locale>() { // from class: com.blackberry.inputmethod.core.utils.am.3
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(Locale locale, Locale locale2) {
                return locale.toString().compareTo(locale2.toString());
            }
        });
        for (String str : extraValueOf.split("/")) {
            treeSet.add(C0860aa.m5507a(str));
        }
        return treeSet;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m5635i(InputMethodSubtype inputMethodSubtype) {
        if (inputMethodSubtype == null) {
            return false;
        }
        return Arrays.binarySearch(f4504k, getSubtypeLocale(inputMethodSubtype).getLanguage()) < 0;
    }
}
