package com.blackberry.hybridagentclient;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.Uri;
import android.os.Process;
import android.os.UserHandle;
import android.os.UserManager;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* JADX INFO: renamed from: com.blackberry.hybridagentclient.b */
/* JADX INFO: loaded from: classes.dex */
@TargetApi(21)
public class C0607b {

    /* JADX INFO: renamed from: a */
    private static String f3021a = "content://hybridclientcontentprovide1/query?content://";

    /* JADX INFO: renamed from: a */
    public static int m3707a(Context context) {
        UserManager userManager = (UserManager) context.getSystemService("user");
        UserHandle userHandleMyUserHandle = Process.myUserHandle();
        if (userManager != null) {
            for (UserHandle userHandle : userManager.getUserProfiles()) {
                if (!userHandleMyUserHandle.equals(userHandle)) {
                    return userHandle.hashCode();
                }
            }
        }
        return userHandleMyUserHandle.hashCode();
    }

    /* JADX INFO: renamed from: a */
    public static Uri m3708a(Uri uri, int i, int i2) {
        try {
            Uri.Builder builderBuildUpon = Uri.parse(f3021a + i + "@" + URLEncoder.encode(uri.toString(), "UTF-8")).buildUpon();
            builderBuildUpon.fragment(Integer.toString(i2));
            return builderBuildUpon.build();
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return null;
        }
    }
}
