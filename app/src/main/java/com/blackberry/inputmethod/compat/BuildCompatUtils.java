package com.blackberry.inputmethod.compat;

import android.os.Build;
import com.blackberry.inputmethod.core.utils.C0896p;

/* JADX INFO: renamed from: com.blackberry.inputmethod.compat.c */
/* JADX INFO: loaded from: classes.dex */
public final class BuildCompatUtils {

    /* JADX INFO: renamed from: a */
    public static final int f3154a;

    /* JADX INFO: renamed from: b */
    private static final boolean f3155b;

    static {
        f3155b = C0896p.m5750b() || Build.VERSION.CODENAME.equals("REL");
        f3154a = f3155b ? Build.VERSION.SDK_INT : Build.VERSION.SDK_INT + 1;
    }
}
