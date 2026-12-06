package com.blackberry.inputmethod.core.enterprise;

import android.app.IntentService;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Messenger;
import android.os.ParcelFileDescriptor;
import android.support.v4.content.LocalBroadcastManager;
import android.util.Log;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.nuanceshim.NuanceSDK;
import com.blackberry.profile.C1142d;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class MainProfileFileProvider extends IntentService {

    /* JADX INFO: renamed from: a */
    private static final String f3569a = "MainProfileFileProvider";

    /* JADX INFO: renamed from: b */
    private C0687a f3570b;

    public MainProfileFileProvider() {
        super(f3569a);
    }

    @Override // android.app.IntentService, android.app.Service
    public void onDestroy() {
        C0687a c0687a = this.f3570b;
        if (c0687a != null) {
            c0687a.m4611b();
            this.f3570b = null;
        }
    }

    @Override // android.app.IntentService
    protected void onHandleIntent(Intent intent) {
        if (C1142d.m8016c(this, C1142d.m8001a(this))) {
            C0861ab.m5534e(f3569a, "Called from the wrong profile " + C1142d.m8001a(this).f6833a);
            return;
        }
        String action = intent.getAction();
        if (action.equals("com.blackberry.keyboard.file.share.save.to.work")) {
            m4606b(intent.getStringExtra("com.blackberry.keyboard.fileprovider.path"), intent.getStringArrayExtra("com.blackberry.keyboard.fileprovider.filename"));
        } else if (action.equals("com.blackberry.keyboard.file.share.copy.from.work")) {
            m4607a(intent.getStringExtra("com.blackberry.keyboard.fileprovider.path"), intent.getStringArrayExtra("com.blackberry.keyboard.fileprovider.filename"));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m4607a(String str, String[] strArr) {
        C0861ab.m5532c(f3569a, "Requesting file from work profile " + str + "/*");
        this.f3570b = new C0687a(getApplicationContext());
        Messenger messenger = new Messenger(this.f3570b.m4610a());
        Intent intent = new Intent();
        intent.setAction("com.blackberry.keyboard.file.share.copy.from.work");
        intent.setComponent(new ComponentName("com.blackberry.keyboard", "com.blackberry.inputmethod.core.enterprise.WorkProfileFileProvider"));
        intent.putExtra("com.blackberry.keyboard.fileprovider.path", str);
        intent.putExtra("com.blackberry.keyboard.fileprovider.filename", strArr);
        intent.putExtra("messenger", messenger);
        C1142d.m8014b(this, C0688a.m4624c(this), intent);
    }

    /* JADX INFO: renamed from: b */
    private void m4606b(String str, String[] strArr) {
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
            C0861ab.m5532c(f3569a, "Saving file to work profile nuance/" + Arrays.toString(strArr));
            Messenger messenger = new Messenger(new C0687a(getApplicationContext()).m4610a());
            Intent intent = new Intent();
            intent.setAction("com.blackberry.keyboard.file.share.save.to.work");
            intent.setComponent(new ComponentName("com.blackberry.keyboard", "com.blackberry.inputmethod.core.enterprise.WorkProfileFileProvider"));
            intent.addFlags(1);
            intent.setClipData(clipDataNewRawUri);
            intent.putExtra("com.blackberry.keyboard.fileprovider.path", NuanceSDK.DYNAMIC_MODEL_ABSTRACT_DIR);
            intent.putExtra("com.blackberry.keyboard.fileprovider.filename", strArr);
            intent.putExtra("messenger", messenger);
            C1142d.m8014b(this, C0688a.m4624c(this), intent);
            return;
        }
        Log.e(f3569a, "Files not found " + str + File.pathSeparator + Arrays.toString(strArr));
        m4604a(getApplicationContext(), C0689b.b.RESULT_ERROR, "com.blackberry.keyboard.file.share.save.to.work");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m4604a(Context context, C0689b.b bVar, String str) {
        Intent intent = new Intent("com.blackberry.inputmethod.core.enterprise.ManagedProfileHandler");
        bVar.m4633a(intent);
        intent.putExtra("enterprise.ManagedProfileHandler.file.share.action", str);
        LocalBroadcastManager.getInstance(context).sendBroadcast(intent);
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.enterprise.MainProfileFileProvider$a */
    private class C0687a implements Handler.Callback {

        /* JADX INFO: renamed from: b */
        private final HandlerThread f3572b = new HandlerThread(MainProfileFileProvider.f3569a);

        /* JADX INFO: renamed from: c */
        private final Handler f3573c;

        /* JADX INFO: renamed from: d */
        private final Context f3574d;

        public C0687a(Context context) {
            this.f3572b.start();
            this.f3573c = new Handler(this.f3572b.getLooper(), this);
            this.f3574d = context;
        }

        /* JADX INFO: renamed from: a */
        public Handler m4610a() {
            return this.f3573c;
        }

        /* JADX INFO: renamed from: b */
        public void m4611b() {
            this.f3572b.quitSafely();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    m4608a(message.arg1, (Intent) message.obj);
                    break;
                case 2:
                    switch (message.arg1) {
                        case -1:
                            C0861ab.m5532c(MainProfileFileProvider.f3569a, "Saving file to work profile failed");
                            MainProfileFileProvider.this.m4604a(this.f3574d, C0689b.b.RESULT_ERROR, "com.blackberry.keyboard.file.share.save.to.work");
                            break;
                        case 0:
                            C0861ab.m5532c(MainProfileFileProvider.f3569a, "Saving file to work profile completed");
                            MainProfileFileProvider.this.m4604a(this.f3574d, C0689b.b.RESULT_OK, "com.blackberry.keyboard.file.share.save.to.work");
                            break;
                    }
                    break;
            }
            return true;
        }

        /* JADX INFO: renamed from: a */
        private void m4608a(int i, Intent intent) {
            switch (i) {
                case -2:
                    MainProfileFileProvider.this.m4604a(this.f3574d, C0689b.b.RESULT_FILE_NOT_FOUND, "com.blackberry.keyboard.file.share.copy.from.work");
                    break;
                case -1:
                    C0861ab.m5532c(MainProfileFileProvider.f3569a, "Copying file from managed profile failed");
                    MainProfileFileProvider.this.m4604a(this.f3574d, C0689b.b.RESULT_ERROR, "com.blackberry.keyboard.file.share.copy.from.work");
                    break;
                case 0:
                    m4609a(intent);
                    break;
            }
        }

        /* JADX INFO: renamed from: a */
        private void m4609a(Intent intent) {
            ClipData clipData = intent.getClipData();
            String stringExtra = intent.getStringExtra("com.blackberry.keyboard.fileprovider.path");
            String[] stringArrayExtra = intent.getStringArrayExtra("com.blackberry.keyboard.fileprovider.filename");
            C0861ab.m5532c(MainProfileFileProvider.f3569a, "Imported file from work profile " + stringExtra + "/*");
            boolean zM4620a = true;
            for (int i = 0; i < clipData.getItemCount(); i++) {
                Uri uri = clipData.getItemAt(i).getUri();
                Context context = this.f3574d;
                ParcelFileDescriptor parcelFileDescriptorM4618a = C0688a.m4618a(context, uri, C0688a.m4624c(context));
                if (parcelFileDescriptorM4618a != null) {
                    zM4620a &= C0688a.m4620a(this.f3574d, parcelFileDescriptorM4618a, stringExtra, stringArrayExtra[i]);
                    try {
                        parcelFileDescriptorM4618a.close();
                    } catch (IOException unused) {
                        C0861ab.m5534e(MainProfileFileProvider.f3569a, "Error closing FD");
                    }
                } else {
                    zM4620a = false;
                }
            }
            if (zM4620a) {
                MainProfileFileProvider.this.m4604a(this.f3574d, C0689b.b.RESULT_OK, "com.blackberry.keyboard.file.share.copy.from.work");
            } else {
                MainProfileFileProvider.this.m4604a(this.f3574d, C0689b.b.RESULT_ERROR, "com.blackberry.keyboard.file.share.copy.from.work");
            }
        }
    }
}
