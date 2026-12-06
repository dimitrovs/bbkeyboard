package com.blackberry.inputmethod.core.enterprise;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.support.v4.content.LocalBroadcastManager;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.profile.C1142d;
import com.blackberry.profile.InterfaceC1140b;
import java.io.File;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.enterprise.b */
/* JADX INFO: loaded from: classes.dex */
public class C0689b extends BroadcastReceiver implements InterfaceC1140b {

    /* JADX INFO: renamed from: a */
    private static final String f3578a = "b";

    /* JADX INFO: renamed from: b */
    private final LocalBroadcastManager f3579b;

    /* JADX INFO: renamed from: c */
    private final d f3580c;

    /* JADX INFO: renamed from: d */
    private c f3581d;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.enterprise.b$a */
    public enum a {
        ENABLED,
        DISABLED
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.enterprise.b$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo4634a(b bVar, String str);
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.enterprise.b$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo4635a(a aVar);
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.enterprise.b$b */
    public enum b {
        RESULT_OK,
        RESULT_ERROR,
        RESULT_DISABLED,
        RESULT_FILE_NOT_FOUND;


        /* JADX INFO: renamed from: e */
        private static final String f3589e = b.class.getName();

        /* JADX INFO: renamed from: a */
        public void m4633a(Intent intent) {
            intent.putExtra(f3589e, ordinal());
        }

        /* JADX INFO: renamed from: b */
        public static b m4632b(Intent intent) {
            if (!intent.hasExtra(f3589e)) {
                throw new IllegalStateException();
            }
            return values()[intent.getIntExtra(f3589e, -1)];
        }
    }

    public C0689b(Context context, d dVar) {
        this.f3579b = LocalBroadcastManager.getInstance(context);
        this.f3580c = dVar;
        C1142d.m8006a("com.blackberry.inputmethod.core.enterprise.ManagedProfileHandler", this, (Object) null);
    }

    @Override // com.blackberry.profile.InterfaceC1140b
    /* JADX INFO: renamed from: a */
    public void mo4577a(int i, Object obj) {
        d dVar = this.f3580c;
        if (dVar == null) {
        }
        switch (i) {
            case 1:
                dVar.mo4635a(a.ENABLED);
                break;
            case 2:
                dVar.mo4635a(a.DISABLED);
                break;
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals("com.blackberry.inputmethod.core.enterprise.ManagedProfileHandler")) {
            this.f3581d.mo4634a(b.m4632b(intent), intent.getStringExtra("enterprise.ManagedProfileHandler.file.share.action"));
        }
        this.f3579b.unregisterReceiver(this);
    }

    /* JADX INFO: renamed from: a */
    public void m4630a(Context context, String str, String[] strArr, c cVar) {
        this.f3581d = cVar;
        File file = new File(context.getFilesDir(), str);
        if (!file.isDirectory()) {
            this.f3581d.mo4634a(b.RESULT_ERROR, "com.blackberry.keyboard.file.share.save.to.work");
            return;
        }
        String[] list = file.list();
        if (list != null && list.length > 0) {
            if (m4628a(context, "com.blackberry.keyboard.file.share.save.to.work", str, strArr)) {
                return;
            }
            cVar.mo4634a(b.RESULT_DISABLED, "com.blackberry.keyboard.file.share.save.to.work");
            return;
        }
        this.f3581d.mo4634a(b.RESULT_ERROR, "com.blackberry.keyboard.file.share.save.to.work");
    }

    /* JADX INFO: renamed from: b */
    public void m4631b(Context context, String str, String[] strArr, c cVar) {
        this.f3581d = cVar;
        if (m4628a(context, "com.blackberry.keyboard.file.share.copy.from.work", str, strArr)) {
            return;
        }
        cVar.mo4634a(b.RESULT_DISABLED, "com.blackberry.keyboard.file.share.copy.from.work");
    }

    /* JADX INFO: renamed from: a */
    private boolean m4628a(Context context, String str, String str2, String[] strArr) {
        if (C0688a.m4619a(context) && C0688a.m4623b(context)) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.blackberry.inputmethod.core.enterprise.ManagedProfileHandler");
            this.f3579b.registerReceiver(this, intentFilter);
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.blackberry.keyboard", "com.blackberry.inputmethod.core.enterprise.MainProfileFileProvider"));
            intent.setAction(str);
            intent.putExtra("com.blackberry.keyboard.fileprovider.path", str2);
            intent.putExtra("com.blackberry.keyboard.fileprovider.filename", strArr);
            try {
                context.startService(intent);
                return true;
            } catch (Exception e) {
                C0861ab.m5531b(f3578a, e, e.getMessage());
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m4629a() {
        C1142d.m8005a("com.blackberry.inputmethod.core.enterprise.ManagedProfileHandler");
    }
}
