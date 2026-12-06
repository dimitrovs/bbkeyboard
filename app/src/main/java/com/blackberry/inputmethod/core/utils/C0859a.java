package com.blackberry.inputmethod.core.utils;

import android.text.TextUtils;
import android.util.Log;
import android.view.inputmethod.InputMethodSubtype;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import com.blackberry.inputmethod.compat.InputMethodSubtypeCompatUtils;
import com.blackberry.keyboard.R;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0859a {

    /* JADX INFO: renamed from: a */
    private static final String f4457a = "a";

    /* JADX INFO: renamed from: b */
    private static final InputMethodSubtype[] f4458b = new InputMethodSubtype[0];

    private C0859a() {
    }

    @UsedForTesting
    public static boolean isAdditionalSubtype(InputMethodSubtype inputMethodSubtype) {
        return inputMethodSubtype.containsExtraValueKey("isAdditionalSubtype");
    }

    /* JADX INFO: renamed from: a */
    private static InputMethodSubtype m5500a(String str, String str2, boolean z, boolean z2) {
        return InputMethodSubtypeCompatUtils.newInputMethodSubtype(SubtypeLocaleUtils.getSubtypeNameId(str, str2), R.drawable.ic_ime_switcher_dark, str, "keyboard", m5505b(str, str2, z, z2), false, false, m5506c(str, str2, z, z2));
    }

    /* JADX INFO: renamed from: a */
    public static InputMethodSubtype m5499a(String str, String str2) {
        return m5500a(str, str2, false, false);
    }

    /* JADX INFO: renamed from: a */
    public static String m5502a(InputMethodSubtype inputMethodSubtype) {
        String locale = inputMethodSubtype.getLocale();
        String strM5628e = SubtypeLocaleUtils.m5628e(inputMethodSubtype);
        String strRemoveFromCommaSplittableTextIfExists = StringUtils.removeFromCommaSplittableTextIfExists("KeyboardLayoutSet=" + strM5628e, StringUtils.removeFromCommaSplittableTextIfExists("isAdditionalSubtype", inputMethodSubtype.getExtraValue()));
        String str = locale + ":" + strM5628e;
        if (strRemoveFromCommaSplittableTextIfExists.isEmpty()) {
            return str;
        }
        return str + ":" + strRemoveFromCommaSplittableTextIfExists;
    }

    /* JADX INFO: renamed from: a */
    public static InputMethodSubtype[] m5504a(String str) {
        if (TextUtils.isEmpty(str)) {
            return f4458b;
        }
        String[] strArrSplit = str.split(";");
        ArrayList arrayList = new ArrayList(strArrSplit.length);
        for (String str2 : strArrSplit) {
            String[] strArrSplit2 = str2.split(":");
            if (strArrSplit2.length != 2 && strArrSplit2.length != 3) {
                Log.w(f4457a, "Unknown additional subtype specified: " + str2 + " in " + str);
            } else {
                InputMethodSubtype inputMethodSubtypeM5500a = m5500a(strArrSplit2[0], strArrSplit2[1], strArrSplit2.length == 3 ? "AsciiCapable".equals(strArrSplit2[2]) : false, true);
                if (inputMethodSubtypeM5500a.getNameResId() != R.string.subtype_generic) {
                    arrayList.add(inputMethodSubtypeM5500a);
                }
            }
        }
        return (InputMethodSubtype[]) arrayList.toArray(new InputMethodSubtype[arrayList.size()]);
    }

    /* JADX INFO: renamed from: a */
    public static String m5503a(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            if (sb.length() > 0) {
                sb.append(";");
            }
            sb.append(str);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    private static String m5505b(String str, String str2, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("KeyboardLayoutSet=" + str2);
        if (z) {
            arrayList.add("AsciiCapable");
        }
        if (SubtypeLocaleUtils.isExceptionalLocale(str)) {
            arrayList.add("UntranslatableReplacementStringInSubtypeName=" + SubtypeLocaleUtils.m5629e(str2));
        }
        if (z2) {
            arrayList.add("EmojiCapable");
        }
        arrayList.add("isAdditionalSubtype");
        return TextUtils.join(",", arrayList);
    }

    /* JADX INFO: renamed from: c */
    private static int m5506c(String str, String str2, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("KeyboardLayoutSet=" + str2);
        if (z) {
            arrayList.add("AsciiCapable");
        }
        if (SubtypeLocaleUtils.isExceptionalLocale(str)) {
            arrayList.add("UntranslatableReplacementStringInSubtypeName=" + SubtypeLocaleUtils.m5629e(str2));
        }
        if (z2) {
            arrayList.add("EmojiCapable");
        }
        arrayList.add("isAdditionalSubtype");
        return Arrays.hashCode(new Object[]{str, "keyboard", TextUtils.join(",", arrayList), false, false});
    }

    /* JADX INFO: renamed from: a */
    public static InputMethodSubtype m5501a(String str, ArrayList<String> arrayList, String str2) {
        if (TextUtils.isEmpty(str) || arrayList.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder(m5505b(str, str2, true, true));
        if (str.equals("nl") || str.equals("fr_CA") || str.equals("bs") || str.equals("sr")) {
            sb.append(",");
            sb.append("collisionHack");
            sb.append("=");
            sb.append(Integer.toHexString(31));
        } else if (str.equals("tr") || str.equals("sl") || str.equals("en_CA") || str.equals("it")) {
            sb.append(",");
            sb.append("collisionHack");
            sb.append("=");
            sb.append(Integer.toHexString(17));
        } else if (str.equals("pl") || str.equals("is") || str.equals("en_ZA") || str.equals("jv") || str.equals("gl_ES")) {
            sb.append(",");
            sb.append("collisionHack");
            sb.append("=");
            sb.append(Integer.toHexString(7));
        }
        sb.append(",");
        sb.append("AdditionalLocales");
        sb.append("=");
        StringBuilder sb2 = new StringBuilder();
        for (String str3 : arrayList) {
            if (sb2.length() > 0) {
                sb2.append("/");
            }
            sb2.append(str3);
        }
        sb.append(sb2.toString());
        return new InputMethodSubtype.InputMethodSubtypeBuilder().setSubtypeNameResId(0).setSubtypeIconResId(R.drawable.ic_ime_switcher_dark).setSubtypeLocale(str).setSubtypeMode("keyboard").setSubtypeExtraValue(sb.toString()).setIsAuxiliary(false).build();
    }
}
