package com.blackberry.inputmethod.core.enterprise;

import android.app.IntentService;
import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Message;
import android.os.Messenger;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.profile.C1142d;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class WorkProfileFileProvider extends IntentService {

    /* JADX INFO: renamed from: a */
    private static final String f3575a = "WorkProfileFileProvider";

    /* JADX INFO: renamed from: b */
    private Messenger f3576b;

    public WorkProfileFileProvider() {
        super(f3575a);
    }

    @Override // android.app.IntentService
    protected void onHandleIntent(Intent intent) {
        if (Build.VERSION.SDK_INT >= 26) {
            startForeground(2, C0688a.m4627f(this));
        }
        if (!C1142d.m8016c(this, C1142d.m8001a(this))) {
            C0861ab.m5534e(f3575a, "Called from the wrong profile " + C1142d.m8001a(this).f6833a);
        } else {
            this.f3576b = (Messenger) intent.getParcelableExtra("messenger");
            String action = intent.getAction();
            if (action.equals("com.blackberry.keyboard.file.share.save.to.work")) {
                m4615a(intent);
            } else if (action.equals("com.blackberry.keyboard.file.share.copy.from.work")) {
                m4616a(intent.getStringExtra("com.blackberry.keyboard.fileprovider.path"), intent.getStringArrayExtra("com.blackberry.keyboard.fileprovider.filename"));
            }
        }
        if (Build.VERSION.SDK_INT >= 26) {
            stopForeground(false);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m4616a(String str, String[] strArr) {
        File file = new File(getFilesDir(), str);
        if (!file.exists()) {
            m4614a(1, -2, null);
            return;
        }
        ClipData clipDataNewRawUri = null;
        boolean z = true;
        for (String str2 : strArr) {
            Uri uriM4617a = C0688a.m4617a(this, str, str2);
            if (clipDataNewRawUri == null) {
                clipDataNewRawUri = ClipData.newRawUri(null, uriM4617a);
            } else {
                clipDataNewRawUri.addItem(new ClipData.Item(uriM4617a));
            }
            z &= uriM4617a != null;
        }
        if (z) {
            Intent intent = new Intent();
            intent.putExtra("com.blackberry.keyboard.fileprovider.path", str);
            intent.putExtra("com.blackberry.keyboard.fileprovider.filename", strArr);
            intent.addFlags(1);
            intent.setClipData(clipDataNewRawUri);
            m4614a(1, 0, intent);
            return;
        }
        C0861ab.m5534e(f3575a, "The selected file can't be shared: " + file.getAbsolutePath() + " file uri is null");
        m4614a(1, -1, null);
    }

    /* JADX INFO: renamed from: a */
    private void m4615a(Intent intent) {
        boolean zM4620a;
        ClipData clipData = intent.getClipData();
        String[] stringArrayExtra = intent.getStringArrayExtra("com.blackberry.keyboard.fileprovider.filename");
        File file = new File(intent.getStringExtra("com.blackberry.keyboard.fileprovider.path"));
        if (clipData == null) {
            zM4620a = false;
        } else {
            zM4620a = true;
            for (int i = 0; i < clipData.getItemCount(); i++) {
                ParcelFileDescriptor parcelFileDescriptorM4618a = C0688a.m4618a(this, clipData.getItemAt(i).getUri(), C1142d.m8020e(this));
                if (parcelFileDescriptorM4618a != null) {
                    zM4620a &= C0688a.m4620a(this, parcelFileDescriptorM4618a, file.getName(), stringArrayExtra[i]);
                    try {
                        parcelFileDescriptorM4618a.close();
                    } catch (IOException unused) {
                        C0861ab.m5534e(f3575a, "Error closing FD");
                    }
                } else {
                    zM4620a = false;
                }
            }
        }
        if (zM4620a) {
            m4614a(2, 0, null);
        } else {
            m4614a(2, -1, null);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m4614a(int i, int i2, Intent intent) {
        Messenger messenger = this.f3576b;
        if (messenger != null) {
            try {
                messenger.send(Message.obtain(null, i, i2, 0, intent));
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }
}
