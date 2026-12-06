package com.blackberry.inputmethod.core;

import android.app.Application;

/* JADX INFO: loaded from: classes.dex */
public class ImeApplication extends Application {

    /* JADX INFO: renamed from: a */
    private static ImeApplication f3301a;

    /* JADX INFO: renamed from: a */
    public static ImeApplication m4208a() {
        return f3301a;
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        f3301a = this;
    }
}
