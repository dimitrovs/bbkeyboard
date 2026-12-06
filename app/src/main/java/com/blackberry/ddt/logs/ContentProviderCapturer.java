package com.blackberry.ddt.logs;

import android.app.ActivityManagerNative;
import android.app.IActivityManager;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.ServiceManager;
import android.util.Log;
import com.blackberry.ddt.config.ConfigConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ContentProviderCapturer extends Capturer<String> {

    /* JADX INFO: renamed from: a */
    private static final String f2936a = "com.blackberry.ddt.logs.ContentProviderCapturer";

    public ContentProviderCapturer(String str) {
        super(str);
    }

    @Override // com.blackberry.ddt.logs.Capturer, java.lang.Runnable
    public void run() {
        Uri uri = Uri.parse(this.schema + "://" + this.args);
        Log.d(f2936a, "URI: " + uri.toString());
        try (ParcelFileDescriptor parcelFileDescriptor = m3642a(uri)) {
            if (parcelFileDescriptor != null) {
                List<String> pathSegments = uri.getPathSegments();
                String str = pathSegments.get(pathSegments.size() - 1);
                if (pathSegments.size() > 2) {
                    str = pathSegments.get(pathSegments.size() - 2) + "/" + str;
                }
                File file = new File(new File(ConfigConstants.DDT_BUGREPORTS_STORAGE), str);
                String absolutePath = file.getAbsolutePath();
                file.getParentFile().mkdirs();
                Log.d(f2936a, "Copying bugreport's " + uri.getLastPathSegment() + " file to " + absolutePath);
                try (FileOutputStream fileOutputStream = new FileOutputStream(file);
                     FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptor.getFileDescriptor())) {
                    FileChannel channel = fileOutputStream.getChannel();
                    FileChannel channel2 = fileInputStream.getChannel();
                    channel2.transferTo(0L, channel2.size(), channel);
                    Log.d(f2936a, "write completed....");
                    setResult(absolutePath);
                } catch (IOException e) {
                    Log.e(f2936a, "Cannot copy file.", e);
                }
            }
        } catch (Exception e) {
            Log.e(f2936a, "Cannot copy URI.", e);
        }
    }

    /* JADX INFO: renamed from: a */
    private static ParcelFileDescriptor m3642a(Uri uri) {
        try {
            return m3641a().openContentUri(uri);
        } catch (Exception e) {
            Log.e(f2936a, "Failed to get a file descriptor.", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static IActivityManager m3641a() {
        return ActivityManagerNative.asInterface(ServiceManager.getService("activity"));
    }
}
