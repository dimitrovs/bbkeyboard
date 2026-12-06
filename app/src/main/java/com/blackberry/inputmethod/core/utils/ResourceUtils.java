package com.blackberry.inputmethod.core.utils;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import com.blackberry.keyboard.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.ag */
/* JADX INFO: loaded from: classes.dex */
public final class ResourceUtils {

    /* JADX INFO: renamed from: a */
    private static final String TAG = "ag";

    /* JADX INFO: renamed from: b */
    private static final HashMap<String, String> sDeviceOverrideValueMap = new HashMap<>();

    /* JADX INFO: renamed from: c */
    private static final String[] BUILD_KEYS_AND_VALUES = {"HARDWARE", Build.HARDWARE, "MODEL", Build.MODEL, "BRAND", Build.BRAND, "MANUFACTURER", Build.MANUFACTURER};

    /* JADX INFO: renamed from: d */
    private static final HashMap<String, String> sBuildKeyValues = new HashMap<>();

    /* JADX INFO: renamed from: e */
    private static final String sBuildKeyValuesDebugString;

    /* JADX INFO: renamed from: a */
    public static boolean isValidFraction(float f) {
        return f >= 0.0f;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m5589a(int i) {
        return i > 0;
    }

    private ResourceUtils() {
    }

    static {
        ArrayList arrayList = new ArrayList();
        int length = BUILD_KEYS_AND_VALUES.length / 2;
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            String[] strArr = BUILD_KEYS_AND_VALUES;
            String str = strArr[i2];
            String str2 = strArr[i2 + 1];
            sBuildKeyValues.put(str, str2);
            arrayList.add(str + '=' + str2);
        }
        sBuildKeyValuesDebugString = "[" + TextUtils.join(" ", arrayList) + "]";
    }

    /* JADX INFO: renamed from: a */
    public static String getDeviceOverrideValue(Resources resources, int i, String str) {
        String str2 = i + "-" + resources.getConfiguration().orientation;
        if (sDeviceOverrideValueMap.containsKey(str2)) {
            return sDeviceOverrideValueMap.get(str2);
        }
        String strFindConstantForKeyValuePairs = findConstantForKeyValuePairs(sBuildKeyValues, resources.getStringArray(i));
        if (strFindConstantForKeyValuePairs != null) {
            Log.i(TAG, "Find override value: resource=" + resources.getResourceEntryName(i) + " build=" + sBuildKeyValuesDebugString + " override=" + strFindConstantForKeyValuePairs);
            sDeviceOverrideValueMap.put(str2, strFindConstantForKeyValuePairs);
            return strFindConstantForKeyValuePairs;
        }
        sDeviceOverrideValueMap.put(str2, str);
        return str;
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.ag$a */
    static class a extends Exception {
        public a(String str, String str2) {
            this(str, str2, null);
        }

        public a(String str, String str2, Throwable th) {
            super(str + ": " + str2, th);
        }
    }

    @UsedForTesting
    static String findConstantForKeyValuePairs(HashMap<String, String> map, String[] strArr) {
        if (strArr == null || map == null) {
            return null;
        }
        String strSubstring = null;
        for (String str : strArr) {
            int iIndexOf = str.indexOf(44);
            if (iIndexOf < 0) {
                Log.w(TAG, "Array element has no comma: " + str);
            } else {
                String strSubstring2 = str.substring(0, iIndexOf);
                if (strSubstring2.isEmpty()) {
                    Log.w(TAG, "Array element has no condition: " + str);
                } else {
                    try {
                        if (fulfillsCondition(map, strSubstring2) && strSubstring == null) {
                            strSubstring = str.substring(iIndexOf + 1);
                        }
                    } catch (a e) {
                        Log.w(TAG, "Syntax error, ignored", e);
                    }
                }
            }
        }
        return strSubstring;
    }

    /* JADX INFO: renamed from: a */
    private static boolean fulfillsCondition(HashMap<String, String> map, String str) throws a {
        boolean z = true;
        for (String str2 : str.split(":")) {
            int iIndexOf = str2.indexOf(61);
            if (iIndexOf < 0) {
                throw new a("Pattern has no '='", str);
            }
            String str3 = map.get(str2.substring(0, iIndexOf));
            if (str3 == null) {
                throw new a("Unknown key", str);
            }
            try {
                if (!str3.matches(str2.substring(iIndexOf + 1))) {
                    z = false;
                }
            } catch (PatternSyntaxException e) {
                throw new a("Syntax error", str, e);
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: a */
    public static int m5585a(Resources resources) {
        return resources.getDisplayMetrics().widthPixels;
    }

    /* JADX INFO: renamed from: b */
    public static int m5592b(Resources resources) {
        float dimension;
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        if (C0863ad.m5540a() && resources.getConfiguration().orientation == 1 && displayMetrics.heightPixels - ((int) resources.getDimension(R.dimen.config_mercury_max_screen_height)) <= 0) {
            return (int) resources.getDimension(R.dimen.config_default_mercury_keyboard_height);
        }
        String deviceOverrideValue = getDeviceOverrideValue(resources, R.array.keyboard_heights, (String) null);
        if (TextUtils.isEmpty(deviceOverrideValue)) {
            dimension = resources.getDimension(R.dimen.config_default_keyboard_height);
        } else {
            dimension = Float.parseFloat(deviceOverrideValue) * displayMetrics.density;
        }
        float fraction = resources.getFraction(R.fraction.config_max_keyboard_height, displayMetrics.heightPixels, displayMetrics.heightPixels);
        float fraction2 = resources.getFraction(R.fraction.config_min_keyboard_height, displayMetrics.heightPixels, displayMetrics.heightPixels);
        if (fraction2 < 0.0f) {
            fraction2 = -resources.getFraction(R.fraction.config_min_keyboard_height, displayMetrics.widthPixels, displayMetrics.widthPixels);
        }
        return (int) Math.max(Math.min(dimension, fraction), fraction2);
    }

    /* JADX INFO: renamed from: c */
    public static int m5595c(Resources resources) {
        int iM5592b = m5592b(resources);
        int fraction = (int) resources.getFraction(R.fraction.config_key_vertical_gap_holo, iM5592b, iM5592b);
        int fraction2 = (int) resources.getFraction(R.fraction.config_keyboard_bottom_padding_holo, iM5592b, iM5592b);
        int fraction3 = (int) resources.getFraction(R.fraction.config_keyboard_top_padding_holo, iM5592b, iM5592b);
        return (((((((iM5592b - fraction2) - fraction3) + fraction) / 4) * 4) + fraction3) + fraction2) - fraction;
    }

    /* JADX INFO: renamed from: a */
    public static float getFloatFromFraction(Resources resources, int i) {
        return resources.getFraction(i, 1, 1);
    }

    /* JADX INFO: renamed from: a */
    public static float getFraction(TypedArray typedArray, int i, float f) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        return (typedValuePeekValue == null || !m5590a(typedValuePeekValue)) ? f : typedArray.getFraction(i, 1, 1, f);
    }

    /* JADX INFO: renamed from: a */
    public static float getFraction(TypedArray typedArray, int i) {
        return getFraction(typedArray, i, -1.0f);
    }

    /* JADX INFO: renamed from: b */
    public static int getDimensionPixelSize(TypedArray typedArray, int i) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue == null || !m5594b(typedValuePeekValue)) {
            return -1;
        }
        return typedArray.getDimensionPixelSize(i, -1);
    }

    /* JADX INFO: renamed from: a */
    public static float getDimensionOrFraction(TypedArray typedArray, int i, int i2, float f) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue == null) {
            return f;
        }
        if (m5590a(typedValuePeekValue)) {
            return typedArray.getFraction(i, i2, i2, f);
        }
        return m5594b(typedValuePeekValue) ? typedArray.getDimension(i, f) : f;
    }

    /* JADX INFO: renamed from: a */
    public static int getEnumValue(TypedArray typedArray, int i, int i2) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        return (typedValuePeekValue != null && m5596c(typedValuePeekValue)) ? typedArray.getInt(i, i2) : i2;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m5590a(TypedValue typedValue) {
        return typedValue.type == 6;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m5594b(TypedValue typedValue) {
        return typedValue.type == 5;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m5596c(TypedValue typedValue) {
        return typedValue.type >= 16 && typedValue.type <= 31;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m5597d(TypedValue typedValue) {
        return typedValue.type == 3;
    }
}
