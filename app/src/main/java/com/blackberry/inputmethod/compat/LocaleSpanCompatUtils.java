package com.blackberry.inputmethod.compat;

import android.text.Spannable;
import android.util.Log;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@UsedForTesting
public final class LocaleSpanCompatUtils {

    /* JADX INFO: renamed from: a */
    private static final String TAG = "LocaleSpanCompatUtils";

    /* JADX INFO: renamed from: b */
    private static final Class<?> LOCALE_SPAN_TYPE = getLocaleSpanClass();

    /* JADX INFO: renamed from: c */
    private static final Constructor<?> LOCALE_SPAN_CONSTRUCTOR = CompatUtils.getConstructor(LOCALE_SPAN_TYPE, (Class<?>[]) new Class[]{Locale.class});

    /* JADX INFO: renamed from: d */
    private static final Method LOCALE_SPAN_GET_LOCALE = CompatUtils.getMethod(LOCALE_SPAN_TYPE, "getLocale", (Class<?>[]) new Class[0]);

    /* JADX INFO: renamed from: a */
    private static int getSpanPointMarkFlag(boolean z, boolean z2) {
        if (z) {
            return z2 ? 33 : 34;
        }
        return z2 ? 17 : 18;
    }

    /* JADX INFO: renamed from: a */
    private static Class<?> getLocaleSpanClass() {
        try {
            return Class.forName("android.text.style.LocaleSpan");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    @UsedForTesting
    public static boolean isLocaleSpanAvailable() {
        return (LOCALE_SPAN_CONSTRUCTOR == null || LOCALE_SPAN_GET_LOCALE == null) ? false : true;
    }

    @UsedForTesting
    public static Object newLocaleSpan(Locale locale) {
        return CompatUtils.newInstance(LOCALE_SPAN_CONSTRUCTOR, locale);
    }

    @UsedForTesting
    public static Locale getLocaleFromLocaleSpan(Object obj) {
        return (Locale) CompatUtils.invoke(obj, null, LOCALE_SPAN_GET_LOCALE, new Object[0]);
    }

    @UsedForTesting
    public static void updateLocaleSpan(Spannable spannable, int i, int i2, Locale locale) {
        Object objNewLocaleSpan;
        int spanFlags;
        Object[] objArr;
        if (i2 < i) {
            Log.e(TAG, "Invalid range: start=" + i + " end=" + i2);
            return;
        }
        if (isLocaleSpanAvailable()) {
            Object[] spans = spannable.getSpans(Math.max(i - 1, 0), Math.min(i2 + 1, spannable.length()), LOCALE_SPAN_TYPE);
            ArrayList arrayList = new ArrayList();
            int length = spans.length;
            int i3 = i;
            int i4 = i2;
            int i5 = 0;
            boolean z = true;
            boolean z2 = true;
            while (i5 < length) {
                Object obj = spans[i5];
                if (!locale.equals(getLocaleFromLocaleSpan(obj))) {
                    removeLocaleSpanFromRange(obj, spannable, i, i2);
                    objArr = spans;
                } else {
                    int spanStart = spannable.getSpanStart(obj);
                    int spanEnd = spannable.getSpanEnd(obj);
                    if (spanEnd < spanStart) {
                        String str = TAG;
                        StringBuilder sb = new StringBuilder();
                        objArr = spans;
                        sb.append("Invalid span: spanStart=");
                        sb.append(spanStart);
                        sb.append(" spanEnd=");
                        sb.append(spanEnd);
                        Log.e(str, sb.toString());
                    } else {
                        objArr = spans;
                        if (spanEnd >= i && i2 >= spanStart) {
                            int spanFlags2 = spannable.getSpanFlags(obj);
                            if (spanStart < i3) {
                                z = (spanFlags2 & 33) == 33;
                            } else {
                                spanStart = i3;
                            }
                            if (i4 < spanEnd) {
                                z2 = (spanFlags2 & 33) == 33;
                                i4 = spanEnd;
                            }
                            arrayList.add(obj);
                            i3 = spanStart;
                        }
                    }
                }
                i5++;
                spans = objArr;
            }
            if (arrayList.isEmpty()) {
                objNewLocaleSpan = newLocaleSpan(locale);
                spanFlags = 0;
            } else {
                objNewLocaleSpan = arrayList.get(0);
                spanFlags = spannable.getSpanFlags(objNewLocaleSpan);
                for (int i6 = 1; i6 < arrayList.size(); i6++) {
                    spannable.removeSpan(arrayList.get(i6));
                }
            }
            spannable.setSpan(objNewLocaleSpan, i3, i4, getSpanFlag(spanFlags, z, z2));
        }
    }

    /* JADX INFO: renamed from: a */
    private static void removeLocaleSpanFromRange(Object obj, Spannable spannable, int i, int i2) {
        if (isLocaleSpanAvailable()) {
            int spanStart = spannable.getSpanStart(obj);
            int spanEnd = spannable.getSpanEnd(obj);
            if (spanStart > spanEnd) {
                Log.e(TAG, "Invalid span: spanStart=" + spanStart + " spanEnd=" + spanEnd);
                return;
            }
            if (spanEnd >= i && i2 >= spanStart) {
                int spanFlags = spannable.getSpanFlags(obj);
                if (spanStart >= i) {
                    if (i2 < spanEnd) {
                        spannable.setSpan(obj, i2, spanEnd, spanFlags);
                        return;
                    } else {
                        spannable.removeSpan(obj);
                        return;
                    }
                }
                if (i2 < spanEnd) {
                    Locale localeFromLocaleSpan = getLocaleFromLocaleSpan(obj);
                    spannable.setSpan(obj, spanStart, i, spanFlags);
                    spannable.setSpan(newLocaleSpan(localeFromLocaleSpan), i2, spanEnd, spanFlags);
                    return;
                }
                spannable.setSpan(obj, spanStart, i, spanFlags);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static int getSpanFlag(int i, boolean z, boolean z2) {
        return (i & (-52)) | getSpanPointMarkFlag(z, z2);
    }
}
