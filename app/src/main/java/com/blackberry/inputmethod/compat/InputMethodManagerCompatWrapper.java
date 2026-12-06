package com.blackberry.inputmethod.compat;

import android.content.Context;
import android.os.IBinder;
import android.view.inputmethod.InputMethodManager;
import com.blackberry.inputmethod.core.utils.C0896p;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.blackberry.inputmethod.compat.g */
/* JADX INFO: loaded from: classes.dex */
public final class InputMethodManagerCompatWrapper {

    /* JADX INFO: renamed from: c */
    private static final Method METHOD_switchToNextInputMethod;

    /* JADX INFO: renamed from: d */
    private static final Method METHOD_shouldOfferSwitchingToNextInputMethod;

    /* JADX INFO: renamed from: a */
    public InputMethodManager f3172a;

    /* JADX INFO: renamed from: b */
    public final InputMethodManager f3173b;

    static {
        if (C0896p.m5749a()) {
            METHOD_switchToNextInputMethod = CompatUtils.getMethod((Class<?>) InputMethodManager.class, "switchToNextInputMethod", (Class<?>[]) new Class[]{IBinder.class, Boolean.TYPE});
            METHOD_shouldOfferSwitchingToNextInputMethod = CompatUtils.getMethod((Class<?>) InputMethodManager.class, "shouldOfferSwitchingToNextInputMethod", (Class<?>[]) new Class[]{IBinder.class});
        } else {
            METHOD_switchToNextInputMethod = null;
            METHOD_shouldOfferSwitchingToNextInputMethod = null;
        }
    }

    public InputMethodManagerCompatWrapper(Context context) {
        InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService("input_method");
        this.f3172a = inputMethodManager;
        this.f3173b = inputMethodManager;
    }

    /* JADX INFO: renamed from: a */
    public boolean switchToNextInputMethod(IBinder iBinder, boolean z) {
        return ((Boolean) CompatUtils.invoke(this.f3172a, false, METHOD_switchToNextInputMethod, iBinder, Boolean.valueOf(z))).booleanValue();
    }

    /* JADX INFO: renamed from: a */
    public boolean shouldOfferSwitchingToNextInputMethod(IBinder iBinder) {
        return ((Boolean) CompatUtils.invoke(this.f3172a, false, METHOD_shouldOfferSwitchingToNextInputMethod, iBinder)).booleanValue();
    }
}
