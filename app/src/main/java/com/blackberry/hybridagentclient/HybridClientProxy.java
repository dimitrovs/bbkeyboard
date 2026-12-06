package com.blackberry.hybridagentclient;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Process;
import android.os.RemoteException;
import android.util.Log;
import com.blackberry.p048b.InterfaceC0575a;

/* JADX INFO: renamed from: com.blackberry.hybridagentclient.c */
/* JADX INFO: loaded from: classes.dex */
public class HybridClientProxy {

    /* JADX INFO: renamed from: a */
    private Context f3022a;

    /* JADX INFO: renamed from: b */
    private InterfaceC0575a f3023b;

    /* JADX INFO: renamed from: c */
    private InterfaceC0611f f3024c;

    /* JADX INFO: renamed from: d */
    private b f3025d;

    /* JADX INFO: renamed from: f */
    public boolean m3721f(Intent intent, int i, int i2) {
        return false;
    }

    public HybridClientProxy(Context context, InterfaceC0611f interfaceC0611f) throws RemoteException {
        this.f3022a = context.getApplicationContext();
        this.f3024c = interfaceC0611f;
        Intent intent = new Intent("com.blackberry.hybridagent.client.service");
        intent.setPackage("com.blackberry.infrastructure");
        this.f3025d = new b();
        try {
            if (this.f3022a.bindService(intent, this.f3025d, 1)) {
                return;
            }
            Log.i("HybridClientProxy", "Failed to connect to service.");
            throw new RemoteException("Failed to connect to Hybrid Service.");
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: com.blackberry.hybridagentclient.c$b */
    private class b implements ServiceConnection {
        private b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            HybridClientProxy.this.f3023b = InterfaceC0575a.a.m3601a(iBinder);
            HybridClientProxy.this.f3024c.mo3734a();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Log.e("HybridClientProxy", "Hybrid Agent is dead.");
            HybridClientProxy.this.f3024c.mo3735b();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m3711a() {
        this.f3022a.unbindService(this.f3025d);
    }

    /* JADX INFO: renamed from: a */
    public void m3712a(Intent intent, int i, int i2) {
        try {
            this.f3023b.mo3589a(intent, i, i2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m3717b(Intent intent, int i, int i2) {
        try {
            this.f3023b.mo3599e(intent, i, i2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m3713a(Intent intent, int i, int i2, String str) {
        try {
            this.f3023b.mo3590a(intent, i, i2, str);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m3715a(InterfaceC0610e interfaceC0610e, Intent intent, int i, Bundle bundle, int i2) {
        m3716a(interfaceC0610e, intent, i, bundle, C0607b.m3707a(this.f3022a), i2);
    }

    /* JADX INFO: renamed from: a */
    public void m3716a(InterfaceC0610e interfaceC0610e, Intent intent, int i, Bundle bundle, int i2, int i3) {
        Bundle bundle2 = new Bundle(1);
        bundle2.putBinder("com.blackberry.HybridAgent.startRemoteActivityForResult.callbackBinder", new a(interfaceC0610e));
        intent.putExtra("com.blackberry.HybridAgent.startRemoteActivityForResult.callbackBinder", bundle2);
        intent.putExtra("com.blackberry.HybridAgent.startRemoteActivityForResult.requestCode", i);
        if (bundle != null) {
            intent.putExtra("com.blackberry.HybridAgent.startRemoteActivityForResult.options", bundle);
        }
        try {
            this.f3023b.mo3598d(intent, i2, i3);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: com.blackberry.hybridagentclient.c$a */
    private class a extends InterfaceC0612g.a {

        /* JADX INFO: renamed from: b */
        private final InterfaceC0610e f3027b;

        private a(InterfaceC0610e interfaceC0610e) {
            this.f3027b = interfaceC0610e;
        }

        @Override // com.blackberry.hybridagentclient.InterfaceC0612g
        /* JADX INFO: renamed from: a */
        public void mo3724a(int i, int i2, Intent intent) {
            this.f3027b.mo3733a(i, i2, intent);
        }

        @Override // com.blackberry.hybridagentclient.InterfaceC0612g
        /* JADX INFO: renamed from: a */
        public int mo3723a() {
            return Process.myPid();
        }

        @Override // com.blackberry.hybridagentclient.InterfaceC0612g
        /* JADX INFO: renamed from: b */
        public int mo3725b() {
            return Process.myUid();
        }
    }

    /* JADX INFO: renamed from: c */
    public C0606a m3718c(Intent intent, int i, int i2) {
        Binder binder = new Binder();
        try {
            IBinder iBinderMo3588a = this.f3023b.mo3588a(intent, i, binder, i2);
            if (iBinderMo3588a == null) {
                return null;
            }
            return new C0606a(iBinderMo3588a, binder);
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m3714a(C0606a c0606a, int i) {
        if (c0606a != null) {
            try {
                this.f3023b.mo3592a(c0606a.m3706b(), c0606a.m3705a(), i);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: d */
    public ComponentName m3719d(Intent intent, int i, int i2) {
        try {
            return this.f3023b.mo3594b(intent, i, i2);
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public ComponentName m3720e(Intent intent, int i, int i2) {
        try {
            return this.f3023b.mo3600f(intent, i, i2);
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m3722g(Intent intent, int i, int i2) {
        try {
            return this.f3023b.mo3597c(intent, i, i2);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }
}
