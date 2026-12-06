package com.blackberry.inputmethod.compat;

import android.view.inputmethod.EditorInfo;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: com.blackberry.inputmethod.compat.e */
/* JADX INFO: loaded from: classes.dex */
public final class EditorInfoCompatUtils {

    /* JADX INFO: renamed from: a */
    private static final Field FIELD_IME_FLAG_FORCE_ASCII = CompatUtils.getField((Class<?>) EditorInfo.class, "IME_FLAG_FORCE_ASCII");

    /* JADX INFO: renamed from: b */
    private static final Integer OBJ_IME_FLAG_FORCE_ASCII = (Integer) CompatUtils.getFieldValue((Object) null, (Object) null, FIELD_IME_FLAG_FORCE_ASCII);

    /* JADX INFO: renamed from: a */
    public static boolean hasFlagForceAscii(int i) {
        Integer num = OBJ_IME_FLAG_FORCE_ASCII;
        return (num == null || (i & num.intValue()) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public static String m3922b(int i) {
        int i2 = i & 255;
        switch (i2) {
            case 0:
                return "actionUnspecified";
            case 1:
                return "actionNone";
            case 2:
                return "actionGo";
            case 3:
                return "actionSearch";
            case 4:
                return "actionSend";
            case 5:
                return "actionNext";
            case 6:
                return "actionDone";
            case 7:
                return "actionPrevious";
            default:
                return "actionUnknown(" + i2 + ")";
        }
    }
}
