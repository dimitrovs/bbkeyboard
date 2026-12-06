package com.blackberry.inputmethod.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Process;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.inputmethod.InputMethodManager;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.utils.UncachedInputMethodManagerUtils;
import com.blackberry.inputmethod.keyboard.KeyboardLayoutSet;
import com.blackberry.inputmethod.languagepack.C1086b;

/* JADX INFO: loaded from: classes.dex */
public final class SystemBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    private static final String f3343a = "SystemBroadcastReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        boolean z = false;
        if ("android.intent.action.MY_PACKAGE_REPLACED".equals(action)) {
            Log.i(f3343a, "Package has been replaced: " + context.getPackageName());
            Settings.m5007d(PreferenceManager.getDefaultSharedPreferences(context), 0);
            if (RichInputMethodManager.m5870b()) {
                RichInputMethodManager richInputMethodManager = RichInputMethodManager.getInstance();
                richInputMethodManager.setAdditionalInputMethodSubtypes(richInputMethodManager.getAdditionalSubtypes(context));
            }
            C1086b.m7667a(context).m7677a();
        } else if ("android.intent.action.BOOT_COMPLETED".equals(action)) {
            Log.i(f3343a, "Boot has been completed");
            C1086b.m7667a(context).m7687d(context);
        } else if ("android.intent.action.LOCALE_CHANGED".equals(action)) {
            Log.i(f3343a, "System locale changed");
            KeyboardLayoutSet.m6723a();
        }
        InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService("input_method");
        if ((!inputMethodManager.getInputMethodList().isEmpty()) && UncachedInputMethodManagerUtils.m5659a(context, inputMethodManager)) {
            z = true;
        }
        if (z) {
            return;
        }
        int iMyPid = Process.myPid();
        Log.i(f3343a, "Killing my process: pid=" + iMyPid);
        Process.killProcess(iMyPid);
    }
}
