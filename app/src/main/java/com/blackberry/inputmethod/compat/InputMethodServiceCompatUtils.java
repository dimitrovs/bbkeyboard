package com.blackberry.inputmethod.compat;

import android.inputmethodservice.InputMethodService;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.blackberry.inputmethod.compat.h */
/* JADX INFO: loaded from: classes.dex */
public final class InputMethodServiceCompatUtils {

    /* JADX INFO: renamed from: a */
    private static final Method f3174a = CompatUtils.getMethod((Class<?>) InputMethodService.class, "enableHardwareAcceleration", (Class<?>[]) new Class[0]);

    /* JADX INFO: renamed from: a */
    public static boolean enableHardwareAcceleration(InputMethodService inputMethodService) {
        return ((Boolean) CompatUtils.invoke(inputMethodService, false, f3174a, new Object[0])).booleanValue();
    }
}
