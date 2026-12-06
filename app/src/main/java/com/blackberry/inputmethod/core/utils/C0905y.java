package com.blackberry.inputmethod.core.utils;

import android.graphics.Paint;
import android.util.Log;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.y */
/* JADX INFO: loaded from: classes.dex */
public final class C0905y {

    /* JADX INFO: renamed from: a */
    private static final String f4576a = "y";

    private C0905y() {
    }

    /* JADX INFO: renamed from: a */
    public static String m5791a(int i, String str, float f, float f2, Paint paint) {
        if (str == null) {
            return "";
        }
        paint.setTextSize(f);
        float stringWidth = TypefaceUtils.getStringWidth(str, paint);
        float f3 = i;
        if (stringWidth <= f3) {
            return str;
        }
        float f4 = f3 / stringWidth;
        if (f4 > f2) {
            paint.setTextSize(f4 * f);
            float stringWidth2 = TypefaceUtils.getStringWidth(str, paint);
            if (stringWidth2 <= f3) {
                return str;
            }
            do {
                f4 = (f4 * f3) / stringWidth2;
                if (f4 >= f2) {
                    paint.setTextSize(f4 * f);
                    stringWidth2 = TypefaceUtils.getStringWidth(str, paint);
                }
            } while (stringWidth2 > f3);
            return str;
        }
        paint.setTextSize(f2 * f);
        float stringWidth3 = TypefaceUtils.getStringWidth(str + "…", paint);
        int iRound = Math.round(((stringWidth3 - f3) / (stringWidth3 / ((float) str.length()))) + 0.5f);
        float stringWidth4 = TypefaceUtils.getStringWidth(str.substring(0, str.length() - iRound) + "…", paint);
        while (stringWidth4 > f3) {
            iRound++;
            if (iRound >= str.length() + 1) {
                Log.w(f4576a, "No character can be shown on space");
                return "";
            }
            stringWidth4 = TypefaceUtils.getStringWidth(str.substring(0, str.length() - iRound) + "…", paint);
        }
        return str.substring(0, str.length() - iRound) + "…";
    }

    /* JADX INFO: renamed from: b */
    public static boolean m5792b(int i, String str, float f, float f2, Paint paint) {
        if (str == null) {
            return true;
        }
        paint.setTextSize(f);
        float stringWidth = TypefaceUtils.getStringWidth(str, paint);
        float f3 = i;
        if (stringWidth < f3) {
            return true;
        }
        float f4 = f3 / stringWidth;
        if (f4 < f2) {
            return false;
        }
        paint.setTextSize(f4 * f);
        float stringWidth2 = TypefaceUtils.getStringWidth(str, paint);
        if (stringWidth2 <= f3) {
            return true;
        }
        do {
            f4 = (f4 * f3) / stringWidth2;
            if (f4 < f2) {
                return false;
            }
            paint.setTextSize(f4 * f);
            stringWidth2 = TypefaceUtils.getStringWidth(str, paint);
        } while (stringWidth2 > f3);
        return true;
    }
}
