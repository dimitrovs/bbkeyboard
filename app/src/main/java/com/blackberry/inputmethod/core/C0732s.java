package com.blackberry.inputmethod.core;

import com.blackberry.inputmethod.p062h.C0935c;
import com.blackberry.nuanceshim.NuanceSDK;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.s */
/* JADX INFO: loaded from: classes.dex */
public final class C0732s {

    /* JADX INFO: renamed from: a */
    private static NuanceSDK f3811a;

    /* JADX INFO: renamed from: b */
    private static NuanceSDK f3812b;

    /* JADX INFO: renamed from: a */
    public static NuanceSDK m4875a() {
        NuanceSDK nuanceSDK;
        synchronized (C0732s.class) {
            if (f3811a == null) {
                C0935c c0935c = new C0935c("SDKInit");
                f3811a = new NuanceSDK(ImeApplication.m4208a());
                c0935c.m6086a();
            }
            nuanceSDK = f3811a;
        }
        return nuanceSDK;
    }

    /* JADX INFO: renamed from: b */
    public static void m4876b() {
        synchronized (C0732s.class) {
            if (f3811a != null) {
                f3811a.dispose();
                f3811a = null;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static NuanceSDK m4877c() {
        NuanceSDK nuanceSDK;
        synchronized (C0732s.class) {
            if (f3812b == null) {
                f3812b = new NuanceSDK(ImeApplication.m4208a());
            }
            nuanceSDK = f3812b;
        }
        return nuanceSDK;
    }

    private C0732s() {
    }
}
