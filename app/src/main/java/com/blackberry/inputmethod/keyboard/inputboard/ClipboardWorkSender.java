package com.blackberry.inputmethod.keyboard.inputboard;

import android.app.IntentService;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.blackberry.inputmethod.core.enterprise.C0688a;
import com.blackberry.inputmethod.core.utils.C0861ab;

/* JADX INFO: loaded from: classes.dex */
public class ClipboardWorkSender extends IntentService implements ClipboardManager.OnPrimaryClipChangedListener {

    /* JADX INFO: renamed from: a */
    private Messenger f5618a;

    @Override // android.app.IntentService
    protected void onHandleIntent(Intent intent) {
    }

    public ClipboardWorkSender() {
        super("ClipboardWorkSender");
    }

    @Override // android.app.IntentService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        if (intent == null) {
            return 1;
        }
        this.f5618a = (Messenger) intent.getParcelableExtra("messenger");
        Messenger messenger = this.f5618a;
        if (messenger == null) {
            C0861ab.m5534e("ClipboardWorkSender", "Started with null messenger");
            return 1;
        }
        try {
            messenger.getBinder().linkToDeath(new IBinder.DeathRecipient() { // from class: com.blackberry.inputmethod.keyboard.inputboard.ClipboardWorkSender.1
                @Override // android.os.IBinder.DeathRecipient
                public void binderDied() {
                    C0861ab.m5532c("ClipboardWorkSender", "Parent process died.  Waiting for new messenger.");
                    ClipboardWorkSender.this.f5618a = null;
                }
            }, 0);
            return 1;
        } catch (RemoteException unused) {
            C0861ab.m5532c("ClipboardWorkSender", "Exception while creating death listener.  Discarding messenger.");
            this.f5618a = null;
            return 1;
        }
    }

    @Override // android.app.IntentService, android.app.Service
    public void onCreate() {
        ((ClipboardManager) getSystemService("clipboard")).addPrimaryClipChangedListener(this);
        C0861ab.m5532c("ClipboardWorkSender", "Up and running");
        if (Build.VERSION.SDK_INT >= 26) {
            startForeground(2, C0688a.m4627f(this));
        }
        super.onCreate();
    }

    @Override // android.app.IntentService, android.app.Service
    public void onDestroy() {
        ((ClipboardManager) getSystemService("clipboard")).removePrimaryClipChangedListener(this);
        if (Build.VERSION.SDK_INT >= 26) {
            stopForeground(false);
        }
        super.onDestroy();
    }

    @Override // android.content.ClipboardManager.OnPrimaryClipChangedListener
    public void onPrimaryClipChanged() {
        ClipData primaryClip = ((ClipboardManager) getSystemService("clipboard")).getPrimaryClip();
        if (primaryClip == null || this.f5618a == null) {
            return;
        }
        C0861ab.m5530b("ClipboardWorkSender", "Bouncing clip data");
        Message messageObtain = Message.obtain();
        Bundle bundle = new Bundle();
        bundle.putParcelable("clipdata", primaryClip);
        messageObtain.setData(bundle);
        try {
            this.f5618a.send(messageObtain);
        } catch (RemoteException unused) {
            this.f5618a = null;
            C0861ab.m5534e("ClipboardWorkSender", "Remote connection failed");
        }
    }
}
