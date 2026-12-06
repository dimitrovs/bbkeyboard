package com.blackberry.inputmethod.core.utils;

import android.view.inputmethod.InputMethodSubtype;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.aj */
/* JADX INFO: loaded from: classes.dex */
public final class C0869aj {
    /* JADX INFO: renamed from: a */
    public static String m5602a(InputMethodSubtype inputMethodSubtype) {
        if (SubtypeLocaleUtils.m5622b(inputMethodSubtype)) {
            return SubtypeLocaleUtils.m5626d(inputMethodSubtype);
        }
        return SubtypeLocaleUtils.m5624c(inputMethodSubtype.getLocale());
    }

    /* JADX INFO: renamed from: b */
    public static String m5603b(InputMethodSubtype inputMethodSubtype) {
        if (SubtypeLocaleUtils.m5622b(inputMethodSubtype)) {
            return SubtypeLocaleUtils.m5626d(inputMethodSubtype);
        }
        return SubtypeLocaleUtils.m5627d(inputMethodSubtype.getLocale());
    }
}
