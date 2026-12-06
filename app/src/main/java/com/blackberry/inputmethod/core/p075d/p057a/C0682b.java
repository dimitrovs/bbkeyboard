package com.blackberry.inputmethod.core.p075d.p057a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import com.blackberry.inputmethod.core.enterprise.C0688a;
import com.blackberry.profile.C1142d;
import com.blackberry.profile.InterfaceC1140b;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.d.a.b */
/* JADX INFO: loaded from: classes.dex */
public class C0682b implements InterfaceC1140b {

    /* JADX INFO: renamed from: a */
    private static final String f3538a = "b";

    /* JADX INFO: renamed from: b */
    private static final String f3539b = C0682b.class.getPackage().getName() + f3538a;

    /* JADX INFO: renamed from: d */
    private final Context f3541d;

    /* JADX INFO: renamed from: e */
    private final RunnableC0684d f3542e;

    /* JADX INFO: renamed from: f */
    private volatile RunnableC0685e f3543f;

    /* JADX INFO: renamed from: c */
    private BroadcastReceiver f3540c = null;

    /* JADX INFO: renamed from: g */
    private a f3544g = null;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.d.a.b$a */
    interface a {
        /* JADX INFO: renamed from: a */
        void mo4569a(b bVar);
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.d.a.b$b */
    public enum b {
        PERSONAL,
        WORK,
        ALL
    }

    public C0682b(Context context) {
        this.f3541d = context;
        this.f3542e = new RunnableC0684d(context);
        this.f3543f = C0688a.m4625d(context) ? new RunnableC0685e(context) : null;
        C1142d.m8006a(f3539b, this, (Object) null);
        m4574b();
    }

    @Override // com.blackberry.profile.InterfaceC1140b
    /* JADX INFO: renamed from: a */
    public void mo4577a(int i, Object obj) {
        switch (i) {
            case 1:
                if (C0688a.m4625d(this.f3541d)) {
                    synchronized (this) {
                        if (this.f3543f == null) {
                            this.f3543f = new RunnableC0685e(this.f3541d);
                        }
                        if (this.f3544g != null) {
                            this.f3543f.m4597a(this.f3544g);
                            this.f3544g.mo4569a(b.WORK);
                        }
                    }
                    return;
                }
                return;
            case 2:
                synchronized (this) {
                    if (this.f3543f != null) {
                        this.f3543f = null;
                    }
                }
                return;
            default:
                return;
        }
    }

    /* JADX INFO: renamed from: a */
    ArrayList<String> m4575a(b bVar, Uri uri) {
        ArrayList<String> arrayList = new ArrayList<>();
        synchronized (this) {
            switch (bVar) {
                case PERSONAL:
                    arrayList.addAll(this.f3542e.m4587a(uri));
                    break;
                case WORK:
                    if (this.f3543f != null) {
                        arrayList.addAll(this.f3543f.m4595a(uri));
                    }
                    break;
                case ALL:
                    arrayList.addAll(this.f3542e.m4587a(uri));
                    if (this.f3543f != null) {
                        arrayList.addAll(this.f3543f.m4595a(uri));
                    }
                    break;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    void m4578a(a aVar) {
        synchronized (this) {
            this.f3544g = aVar;
            this.f3542e.m4589a(aVar);
            if (C0688a.m4625d(this.f3541d) && this.f3543f == null) {
                this.f3543f = new RunnableC0685e(this.f3541d);
            }
            if (this.f3543f != null && C0688a.m4623b(this.f3541d)) {
                this.f3543f.m4597a(aVar);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    void m4579a(b bVar, ArrayList<String> arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        synchronized (this) {
            switch (bVar) {
                case PERSONAL:
                    this.f3542e.m4590a(arrayList);
                    break;
                case WORK:
                    if (this.f3543f != null) {
                        this.f3543f.m4598a(arrayList);
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    void m4576a() {
        synchronized (this) {
            if (this.f3542e != null) {
                this.f3542e.m4588a();
            }
            if (this.f3543f != null && C0688a.m4623b(this.f3541d)) {
                this.f3543f.m4596a();
            }
            if (this.f3540c != null) {
                this.f3541d.unregisterReceiver(this.f3540c);
                this.f3540c = null;
            }
        }
        C1142d.m8005a(f3539b);
    }

    /* JADX INFO: renamed from: b */
    private void m4574b() {
        synchronized (this) {
            if (this.f3540c != null) {
                return;
            }
            this.f3540c = new BroadcastReceiver() { // from class: com.blackberry.inputmethod.core.d.a.b.1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    if (intent.getAction().equals("android.intent.action.MANAGED_PROFILE_REMOVED")) {
                        synchronized (C0682b.this) {
                            if (C0682b.this.f3543f != null) {
                                C0682b.this.f3543f = null;
                            }
                        }
                    }
                }
            };
            this.f3541d.registerReceiver(this.f3540c, new IntentFilter("android.intent.action.MANAGED_PROFILE_REMOVED"));
        }
    }
}
