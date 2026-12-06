package com.blackberry.util;

import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.ServiceConnection;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class ContextDebugger extends ContextWrapper {
    // Restored for compilation: removed from the released build as unused.
    public ContextDebugger(Context base) {
        super(base);
    }

    /* JADX INFO: renamed from: a */
    public static final String f6834a = "com.blackberry.util.ContextDebugger";

    @Override // android.content.ContextWrapper
    public Context getBaseContext() {
        Log.d(f6834a, "getBaseContext()");
        return super.getBaseContext();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public String getPackageName() {
        Log.d(f6834a, "getPackageName()");
        return super.getPackageName();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public ComponentName startService(Intent intent) {
        Log.d(f6834a, "startService()");
        return super.startService(intent);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public boolean stopService(Intent intent) {
        Log.d(f6834a, "stopService()");
        return super.stopService(intent);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public boolean bindService(Intent intent, ServiceConnection serviceConnection, int i) {
        Log.d(f6834a, "bindService()");
        return super.bindService(intent, serviceConnection, i);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public int checkCallingOrSelfPermission(String str) {
        Log.d(f6834a, "checkCallingOrSelfPermission()");
        return super.checkCallingOrSelfPermission(str);
    }
}
