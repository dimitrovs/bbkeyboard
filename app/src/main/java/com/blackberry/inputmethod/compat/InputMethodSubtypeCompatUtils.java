package com.blackberry.inputmethod.compat;

import android.util.Log;
import android.view.inputmethod.InputMethodSubtype;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.blackberry.inputmethod.compat.i */
/* JADX INFO: loaded from: classes.dex */
public final class InputMethodSubtypeCompatUtils {

    /* JADX INFO: renamed from: a */
    private static final String TAG = "i";

    /* JADX INFO: renamed from: b */
    private static final Constructor<?> CONSTRUCTOR_INPUT_METHOD_SUBTYPE = CompatUtils.getConstructor((Class<?>) InputMethodSubtype.class, (Class<?>[]) new Class[]{Integer.TYPE, Integer.TYPE, String.class, String.class, String.class, Boolean.TYPE, Boolean.TYPE, Integer.TYPE});

    /* JADX INFO: renamed from: c */
    private static final Method METHOD_isAsciiCapable;

    static {
        if (CONSTRUCTOR_INPUT_METHOD_SUBTYPE == null) {
            Log.w(TAG, "Warning!!! Constructor is not defined.");
        }
        METHOD_isAsciiCapable = CompatUtils.getMethod((Class<?>) InputMethodSubtype.class, "isAsciiCapable", (Class<?>[]) new Class[0]);
    }

    private InputMethodSubtypeCompatUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static InputMethodSubtype newInputMethodSubtype(int i, int i2, String str, String str2, String str3, boolean z, boolean z2, int i3) {
        Constructor<?> constructor = CONSTRUCTOR_INPUT_METHOD_SUBTYPE;
        if (constructor == null) {
            return new InputMethodSubtype(i, i2, str, str2, str3, z, z2);
        }
        return (InputMethodSubtype) CompatUtils.newInstance(constructor, Integer.valueOf(i), Integer.valueOf(i2), str, str2, str3, Boolean.valueOf(z), Boolean.valueOf(z2), Integer.valueOf(i3));
    }

    /* JADX INFO: renamed from: a */
    public static boolean isAsciiCapable(InputMethodSubtype inputMethodSubtype) {
        return isAsciiCapableWithAPI(inputMethodSubtype) || inputMethodSubtype.containsExtraValueKey("AsciiCapable");
    }

    @UsedForTesting
    public static boolean isAsciiCapableWithAPI(InputMethodSubtype inputMethodSubtype) {
        return ((Boolean) CompatUtils.invoke(inputMethodSubtype, false, METHOD_isAsciiCapable, new Object[0])).booleanValue();
    }
}
