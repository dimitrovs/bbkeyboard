package com.blackberry.ddt.logs;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class CrashTask extends Capturer<String> {

    /* JADX INFO: renamed from: a */
    private static final String f2937a = "com.blackberry.ddt.logs.CrashTask";

    public CrashTask(String str) {
        super(str);
    }

    @Override // com.blackberry.ddt.logs.Capturer, java.lang.Runnable
    public void run() {
        String[] strArrSplit = this.args.split("/");
        if (strArrSplit.length != 2) {
            Log.e(f2937a, "Incorrect parameters for crash capture.");
            return;
        }
        String str = strArrSplit[0];
        String str2 = strArrSplit[1];
        if (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) {
            Log.e(f2937a, "Incorrect parameters for crash capture.");
        } else {
            setResult(null);
            Log.d(f2937a, String.format("App Crash occured in package [%s].\nDetails will be provided later in file [%s]", str, str2));
        }
    }
}
