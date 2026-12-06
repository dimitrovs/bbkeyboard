package com.blackberry.inputmethod.compat;

import android.provider.Settings;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: com.blackberry.inputmethod.compat.j */
/* JADX INFO: loaded from: classes.dex */
public final class SettingsSecureCompatUtils {

    /* JADX INFO: renamed from: b */
    private static final Field f3179b = CompatUtils.getField((Class<?>) Settings.Secure.class, "ACCESSIBILITY_SPEAK_PASSWORD");

    /* JADX INFO: renamed from: a */
    public static final String f3178a = (String) CompatUtils.getFieldValue((Object) null, (Object) null, f3179b);
}
