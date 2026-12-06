package com.blackberry.inputmethod.core.utils;

import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.SparseArray;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.aq */
/* JADX INFO: loaded from: classes.dex */
public final class TypefaceUtils {

    /* JADX INFO: renamed from: a */
    private static final char[] KEY_LABEL_REFERENCE_CHAR = {'M'};

    /* JADX INFO: renamed from: b */
    private static final char[] KEY_NUMERIC_HINT_LABEL_REFERENCE_CHAR = {'8'};

    /* JADX INFO: renamed from: c */
    private static final SparseArray<Float> sTextHeightCache = new SparseArray<>();

    /* JADX INFO: renamed from: d */
    private static final Rect sTextHeightBounds = new Rect();

    /* JADX INFO: renamed from: e */
    private static final SparseArray<Float> sTextWidthCache = new SparseArray<>();

    /* JADX INFO: renamed from: f */
    private static final Rect sTextWidthBounds = new Rect();

    /* JADX INFO: renamed from: g */
    private static final Rect sStringWidthBounds = new Rect();

    /* JADX INFO: renamed from: a */
    private static float m5652a(char[] cArr, Paint paint) {
        int charGeometryCacheKey = getCharGeometryCacheKey(cArr[0], paint);
        synchronized (sTextHeightCache) {
            Float f = sTextHeightCache.get(charGeometryCacheKey);
            if (f != null) {
                return f.floatValue();
            }
            paint.getTextBounds(cArr, 0, 1, sTextHeightBounds);
            float fHeight = sTextHeightBounds.height();
            sTextHeightCache.put(charGeometryCacheKey, Float.valueOf(fHeight));
            return fHeight;
        }
    }

    /* JADX INFO: renamed from: b */
    private static float m5655b(char[] cArr, Paint paint) {
        int charGeometryCacheKey = getCharGeometryCacheKey(cArr[0], paint);
        synchronized (sTextWidthCache) {
            Float f = sTextWidthCache.get(charGeometryCacheKey);
            if (f != null) {
                return f.floatValue();
            }
            paint.getTextBounds(cArr, 0, 1, sTextWidthBounds);
            float fWidth = sTextWidthBounds.width();
            sTextWidthCache.put(charGeometryCacheKey, Float.valueOf(fWidth));
            return fWidth;
        }
    }

    /* JADX INFO: renamed from: a */
    private static int getCharGeometryCacheKey(char c, Paint paint) {
        int textSize = (int) paint.getTextSize();
        Typeface typeface = paint.getTypeface();
        int i = c << 15;
        if (typeface == Typeface.DEFAULT) {
            return i + textSize;
        }
        if (typeface == Typeface.DEFAULT_BOLD) {
            return i + textSize + 4096;
        }
        return typeface == Typeface.MONOSPACE ? i + textSize + 8192 : i + textSize;
    }

    /* JADX INFO: renamed from: a */
    public static float m5650a(Paint paint) {
        return m5652a(KEY_LABEL_REFERENCE_CHAR, paint);
    }

    /* JADX INFO: renamed from: b */
    public static float m5654b(Paint paint) {
        return m5655b(KEY_LABEL_REFERENCE_CHAR, paint);
    }

    /* JADX INFO: renamed from: c */
    public static float m5656c(Paint paint) {
        return m5655b(KEY_NUMERIC_HINT_LABEL_REFERENCE_CHAR, paint);
    }

    /* JADX INFO: renamed from: a */
    public static float getStringWidth(String str, Paint paint) {
        float fWidth;
        synchronized (sStringWidthBounds) {
            paint.getTextBounds(str, 0, str.length(), sStringWidthBounds);
            fWidth = sStringWidthBounds.width();
        }
        return fWidth;
    }
}
