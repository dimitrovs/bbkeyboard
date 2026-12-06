package com.blackberry.inputmethod.core.enterprise;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.UserHandle;
import android.os.UserManager;
import android.support.v4.app.NotificationCompat;
import android.support.v4.content.FileProvider;
import android.util.Log;
import android.view.inputmethod.InputBinding;
import com.blackberry.keyboard.R;
import com.blackberry.nuanceshim.NuanceSDK;
import com.blackberry.profile.C1142d;
import com.blackberry.profile.C1144f;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.enterprise.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0688a {

    /* JADX INFO: renamed from: a */
    private static final String f3577a = "a";

    private C0688a() {
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4621a(InputBinding inputBinding) {
        return ((Process.myUid() & 16711680) == 0) && !((inputBinding.getUid() & 16711680) == 0);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4619a(Context context) {
        return m4624c(context) != null;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m4623b(Context context) {
        C1144f c1144fM4624c = m4624c(context);
        if (c1144fM4624c == null) {
            return false;
        }
        return C1142d.m8013b(context, c1144fM4624c);
    }

    /* JADX INFO: renamed from: c */
    public static C1144f m4624c(Context context) {
        for (C1144f c1144f : C1142d.m8015b(context)) {
            if (C1142d.m8016c(context, c1144f)) {
                return c1144f;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m4625d(Context context) {
        try {
            return m4619a(context) && m4623b(context);
        } catch (Exception e) {
            Log.e(f3577a, "Hybrid Agent is not accessible " + e.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    private static ParcelFileDescriptor m4622b(Context context, Uri uri, C1144f c1144f) throws FileNotFoundException {
        try {
            AssetFileDescriptor assetFileDescriptorM7999a = C1142d.m7999a(context, c1144f.f6833a, uri, "*/*", (Bundle) null);
            if (assetFileDescriptorM7999a == null) {
                return null;
            }
            if (assetFileDescriptorM7999a.getDeclaredLength() < 0) {
                return assetFileDescriptorM7999a.getParcelFileDescriptor();
            }
            try {
                assetFileDescriptorM7999a.close();
            } catch (IOException e) {
                Log.e(f3577a, "IOException: ", e);
            }
            throw new FileNotFoundException("Not a whole file");
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
            Log.e(f3577a, "File not found " + e2.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Uri m4617a(Context context, String str, String str2) {
        Uri uriForFile;
        File file = new File(new File(context.getFilesDir(), str), str2);
        try {
            uriForFile = FileProvider.getUriForFile(context, "com.blackberry.keyboard.fileprovider", file);
        } catch (IllegalArgumentException unused) {
            Log.e(f3577a, "Profile:" + C1142d.m8001a(context).f6833a + " the selected file can't be shared: " + file.getAbsolutePath());
            uriForFile = null;
        }
        if (uriForFile != null) {
            context.getApplicationContext().grantUriPermission("com.blackberry.infrastructure", uriForFile, 1);
        }
        return uriForFile;
    }

    /* JADX INFO: renamed from: a */
    static ParcelFileDescriptor m4618a(Context context, Uri uri, C1144f c1144f) {
        try {
            return m4622b(context, uri, c1144f);
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(f3577a, "Profile:" + C1142d.m8001a(context).f6833a + " the file specified by Uri:" + uri.toString() + " is not found.");
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m4626e(Context context) {
        UserManager userManager = (UserManager) context.getSystemService("user");
        Iterator<UserHandle> it = userManager.getUserProfiles().iterator();
        while (it.hasNext()) {
            if (userManager.getUserRestrictions(it.next()).getBoolean("no_cross_profile_copy_paste", false)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public static Notification m4627f(Context context) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
        if (notificationManager.getNotificationChannel("background_service") == null) {
            notificationManager.createNotificationChannel(new NotificationChannel("background_service", context.getString(R.string.channel_name_background_service), 2));
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("com.blackberry.hideable", true);
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, "background_service");
        builder.setContentTitle((CharSequence) context.getString(R.string.background_service_notification_title)).setContentText(context.getString(R.string.background_service_notification_content)).setSmallIcon(R.drawable.ic_inputboard_keyboard_icon_24dp).addExtras(bundle);
        return builder.build();
    }

    /* JADX INFO: renamed from: a */
    static boolean m4620a(Context context, ParcelFileDescriptor parcelFileDescriptor, String str, String str2) {
        FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptor.getFileDescriptor());
        File file = new File(context.getFilesDir(), str);
        File file2 = new File(file, str2);
        try {
            if (!file.exists()) {
                boolean zMkdirs = file.mkdirs();
                Log.i(f3577a, "Profile:" + C1142d.m8001a(context).f6833a + "create directory " + file.getAbsolutePath() + " " + zMkdirs);
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            byte[] bArr = new byte[NuanceSDK.MAX_CONTEXT_LENGTH];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i <= 0) {
                    break;
                }
                fileOutputStream.write(bArr, 0, i);
            }
            fileOutputStream.flush();
            fileOutputStream.close();
            return true;
        } catch (IOException e) {
            Log.e(f3577a, "Profile:" + C1142d.m8001a(context).f6833a + "IO exception writing " + file2.getAbsolutePath() + " to disk " + e.getMessage());
            return false;
        } finally {
            try {
                fileInputStream.close();
            } catch (IOException e3) {
                Log.e(f3577a, "Profile:" + C1142d.m8001a(context).f6833a + "IO exception, cleaning up resources " + file2.getAbsolutePath() + e3.getMessage());
            }
        }
    }
}
