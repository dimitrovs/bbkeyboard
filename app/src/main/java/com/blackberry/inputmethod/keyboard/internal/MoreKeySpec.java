package com.blackberry.inputmethod.keyboard.internal;

import android.text.TextUtils;
import com.blackberry.inputmethod.core.utils.C0886f;
import com.blackberry.inputmethod.core.utils.StringUtils;
import com.blackberry.inputmethod.keyboard.EnumC0963c;
import com.blackberry.inputmethod.keyboard.Key;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.aq */
/* JADX INFO: loaded from: classes.dex */
public final class MoreKeySpec extends KeySpec {

    /* JADX INFO: renamed from: a */
    private static final String ADDITIONAL_MORE_KEY_MARKER = StringUtils.newSingleCodePointString(37);

    /* JADX INFO: renamed from: b */
    private static final String[] EMPTY_STRING_ARRAY = new String[0];

    public MoreKeySpec(String str, boolean z, Locale locale) {
        super(str, z, locale);
    }

    /* JADX INFO: renamed from: a */
    public Key buildKey(int i, int i2, int i3, KeyboardParams keyboardParams) {
        return new Key(this, KeySpec.m7444a(), EnumC0963c.HIDDEN, null, i3, 1, i, i2, keyboardParams.f5920v, keyboardParams.f5919u, keyboardParams.f5922x, keyboardParams.f5923y, null, null, null, 0, 2, -1);
    }

    /* JADX INFO: renamed from: a */
    public static String[] splitKeySpecs(String str) {
        return m7281a(str, false);
    }

    /* JADX INFO: renamed from: a */
    public static String[] m7281a(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int length = str.length();
        if (length == 1) {
            return new String[]{str};
        }
        ArrayList arrayList = null;
        HashSet hashSet = null;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt == ',') {
                if (i - i2 > 0) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        if (z) {
                            hashSet = new HashSet();
                        }
                    }
                    String strSubstring = str.substring(i2, i);
                    if (hashSet == null || !hashSet.contains(strSubstring)) {
                        arrayList.add(strSubstring);
                        if (hashSet != null) {
                            hashSet.add(strSubstring);
                        }
                    }
                }
                i2 = i + 1;
            } else if (cCharAt == '\\') {
                i++;
            }
            i++;
        }
        String strSubstring2 = length - i2 > 0 ? str.substring(i2) : null;
        if (arrayList == null) {
            if (strSubstring2 != null) {
                return new String[]{strSubstring2};
            }
            return null;
        }
        if (strSubstring2 != null && (hashSet == null || !hashSet.contains(strSubstring2))) {
            arrayList.add(strSubstring2);
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* JADX INFO: renamed from: a */
    private static String[] filterOutEmptyString(String[] strArr) {
        if (strArr == null) {
            return EMPTY_STRING_ARRAY;
        }
        ArrayList arrayListM5681a = null;
        for (int i = 0; i < strArr.length; i++) {
            String str = strArr[i];
            if (TextUtils.isEmpty(str)) {
                if (arrayListM5681a == null) {
                    arrayListM5681a = C0886f.m5681a(strArr, 0, i);
                }
            } else if (arrayListM5681a != null) {
                arrayListM5681a.add(str);
            }
        }
        return arrayListM5681a == null ? strArr : (String[]) arrayListM5681a.toArray(new String[arrayListM5681a.size()]);
    }

    /* JADX INFO: renamed from: a */
    public static String[] insertAdditionalMoreKeys(String[] strArr, String[] strArr2) {
        String[] strArrFilterOutEmptyString = filterOutEmptyString(strArr);
        String[] strArrFilterOutEmptyString2 = filterOutEmptyString(strArr2);
        int length = strArrFilterOutEmptyString.length;
        int length2 = strArrFilterOutEmptyString2.length;
        ArrayList arrayListM5681a = null;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            String str = strArrFilterOutEmptyString[i2];
            if (str.equals(ADDITIONAL_MORE_KEY_MARKER)) {
                if (i < length2) {
                    String str2 = strArrFilterOutEmptyString2[i];
                    if (arrayListM5681a != null) {
                        arrayListM5681a.add(str2);
                    } else {
                        strArrFilterOutEmptyString[i2] = str2;
                    }
                    i++;
                } else if (arrayListM5681a == null) {
                    arrayListM5681a = C0886f.m5681a(strArrFilterOutEmptyString, 0, i2);
                }
            } else if (arrayListM5681a != null) {
                arrayListM5681a.add(str);
            }
        }
        if (length2 > 0 && i == 0) {
            arrayListM5681a = C0886f.m5681a(strArrFilterOutEmptyString2, i, length2);
            for (String str3 : strArrFilterOutEmptyString) {
                arrayListM5681a.add(str3);
            }
        } else if (i < length2) {
            arrayListM5681a = C0886f.m5681a(strArrFilterOutEmptyString, 0, length);
            for (int i3 = i; i3 < length2; i3++) {
                arrayListM5681a.add(strArrFilterOutEmptyString2[i]);
            }
        }
        if (arrayListM5681a == null && length > 0) {
            return strArrFilterOutEmptyString;
        }
        if (arrayListM5681a == null || arrayListM5681a.size() <= 0) {
            return null;
        }
        return (String[]) arrayListM5681a.toArray(new String[arrayListM5681a.size()]);
    }

    /* JADX INFO: renamed from: a */
    public static int getIntValue(String[] strArr, String str, int i) {
        if (strArr == null) {
            return i;
        }
        int length = str.length();
        boolean z = false;
        for (int i2 = 0; i2 < strArr.length; i2++) {
            String str2 = strArr[i2];
            if (str2 != null && str2.startsWith(str)) {
                strArr[i2] = null;
                if (z) {
                    continue;
                } else {
                    try {
                        i = Integer.parseInt(str2.substring(length));
                        z = true;
                    } catch (NumberFormatException unused) {
                        throw new RuntimeException("integer should follow after " + str + ": " + str2);
                    }
                }
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: a */
    public static boolean getBooleanValue(String[] strArr, String str) {
        if (strArr == null) {
            return false;
        }
        boolean z = false;
        for (int i = 0; i < strArr.length; i++) {
            String str2 = strArr[i];
            if (str2 != null && str2.equals(str)) {
                strArr[i] = null;
                z = true;
            }
        }
        return z;
    }
}
