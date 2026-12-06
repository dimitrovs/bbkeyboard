package com.blackberry.inputmethod.core.permissions;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.support.v4.app.ActivityCompat;
import android.support.v4.content.ContextCompat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.permissions.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0721c {
    /* JADX INFO: renamed from: a */
    public static List<String> m4826a(Context context, String... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (ContextCompat.checkSelfPermission(context, str) != 0) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static void m4827a(Activity activity, int i, String[] strArr) {
        ActivityCompat.requestPermissions(activity, strArr, i);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4831a(int[] iArr) {
        for (int i : iArr) {
            if (i != 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m4832b(Context context, String... strArr) {
        if (Build.VERSION.SDK_INT <= 22) {
            return true;
        }
        for (String str : strArr) {
            if (ContextCompat.checkSelfPermission(context, str) != 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static void m4829a(Context context, String str, String str2, String str3) {
        if (Build.VERSION.SDK_INT <= 22) {
            return;
        }
        Intent intent = new Intent();
        intent.setClass(context, RationaleDialog.class);
        intent.addFlags(813694976);
        intent.putExtra("permission", str2);
        intent.putExtra("explanation_text", str);
        intent.putExtra("result_receiver", str3);
        context.startActivity(intent);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4830a(Activity activity, String str) {
        return ActivityCompat.shouldShowRequestPermissionRationale(activity, str);
    }

    /* JADX INFO: renamed from: a */
    public static void m4828a(Context context) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setData(Uri.parse("package:" + context.getPackageName()));
        intent.addFlags(268435456);
        intent.addFlags(1073741824);
        intent.addFlags(8388608);
        context.startActivity(intent);
    }
}
