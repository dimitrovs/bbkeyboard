package com.blackberry.inputmethod.core.permissions;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Message;
import android.preference.PreferenceManager;
import android.support.v4.content.LocalBroadcastManager;
import android.util.Log;
import com.blackberry.inputmethod.core.utils.LeakGuardHandlerWrapper;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.permissions.a */
/* JADX INFO: loaded from: classes.dex */
public class C0719a extends BroadcastReceiver implements C0720b.a {

    /* JADX INFO: renamed from: a */
    private final Context f3738a;

    /* JADX INFO: renamed from: b */
    private b f3739b;

    /* JADX INFO: renamed from: c */
    private final a f3740c = new a(this);

    /* JADX INFO: renamed from: d */
    private String f3741d;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.permissions.a$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo3865a(String str, c cVar);
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.permissions.a$c */
    public enum c {
        PERMISSION_GRANTED,
        PERMISSION_DENIED,
        PERMISSION_BLOCKED,
        OTHER
    }

    public C0719a(Context context, b bVar) {
        this.f3738a = context;
        this.f3739b = bVar;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m4819a(String str, String str2) {
        this.f3741d = str;
        if (!C0721c.m4832b(this.f3738a, str)) {
            LocalBroadcastManager localBroadcastManager = LocalBroadcastManager.getInstance(this.f3738a);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.blackberry.rational.result.receiver");
            localBroadcastManager.registerReceiver(this, intentFilter);
            C0721c.m4829a(this.f3738a, str2, str, "com.blackberry.rational.result.receiver");
        }
    }

    @Override // com.blackberry.inputmethod.core.permissions.C0720b.a
    /* JADX INFO: renamed from: a */
    public synchronized void mo4820a(boolean z, boolean z2) {
        c cVar;
        try {
            if (z) {
                cVar = c.PERMISSION_GRANTED;
            } else if (!z2) {
                cVar = c.PERMISSION_BLOCKED;
                m4818a(this.f3741d);
            } else {
                cVar = c.PERMISSION_DENIED;
            }
            this.f3739b.mo3865a(this.f3741d, cVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.BroadcastReceiver
    public synchronized void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals("com.blackberry.rational.result.receiver")) {
            RationaleDialog.EnumC0718a enumC0718aM4814b = RationaleDialog.EnumC0718a.m4814b(intent);
            String stringExtra = intent.getStringExtra("permission");
            switch (enumC0718aM4814b) {
                case ASK:
                    this.f3740c.m4821a(stringExtra);
                    break;
                case DENY:
                    this.f3739b.mo3865a(this.f3741d, c.PERMISSION_DENIED);
                    break;
                case BLOCKED:
                    this.f3739b.mo3865a(this.f3741d, c.PERMISSION_BLOCKED);
                    break;
                case OTHER:
                    this.f3739b.mo3865a(this.f3741d, c.OTHER);
                    break;
            }
            m4817a();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m4817a() {
        LocalBroadcastManager.getInstance(this.f3738a).unregisterReceiver(this);
    }

    /* JADX INFO: renamed from: a */
    private void m4818a(String str) {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(this.f3738a).edit();
        editorEdit.putBoolean(str, true);
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.permissions.a$a */
    public static final class a extends LeakGuardHandlerWrapper<C0719a> {
        public a(C0719a c0719a) {
            super(c0719a);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            C0719a c0719aV = getOwnerInstance();
            if (c0719aV != null && message.what == 0) {
                Log.i("PRH", "Asking for permission");
                C0720b.m4823a(c0719aV.f3738a).m4825a(c0719aV, null, (String) message.obj);
            }
        }

        /* JADX INFO: renamed from: a */
        public void m4821a(String str) {
            sendMessage(obtainMessage(0, str));
        }
    }
}
