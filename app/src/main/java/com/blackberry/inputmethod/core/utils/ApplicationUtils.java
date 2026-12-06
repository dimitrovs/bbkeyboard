package com.blackberry.inputmethod.core.utils;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.util.Log;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.b */
/* JADX INFO: loaded from: classes.dex */
public final class ApplicationUtils {

    /* JADX INFO: renamed from: a */
    private static final String f4531a = "b";

    private ApplicationUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static int getActivityTitleResId(Context context, Class<? extends Activity> cls) {
        try {
            ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(new ComponentName(context, cls), 0);
            if (activityInfo != null) {
                return activityInfo.labelRes;
            }
        } catch (PackageManager.NameNotFoundException e) {
            Log.e(f4531a, "Failed to get settings activity title res id.", e);
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static String getVersionName(Context context) {
        if (context == null) {
            return "";
        }
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e(f4531a, "Could not find version info.", e);
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static int getVersionCode(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e(f4531a, "Could not find version info.", e);
            return 0;
        }
    }
}
