package com.blackberry.profile;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.blackberry.hybridagentclient.C0606a;
import com.blackberry.hybridagentclient.HybridClientProxy;
import com.blackberry.hybridagentclient.InterfaceC0611f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.blackberry.profile.e */
/* JADX INFO: loaded from: classes.dex */
public class C1143e implements InterfaceC0611f {

    /* JADX INFO: renamed from: a */
    public static final C1143e f6811a = new C1143e();

    /* JADX INFO: renamed from: b */
    private HybridClientProxy f6812b;

    /* JADX INFO: renamed from: c */
    private boolean f6813c = false;

    /* JADX INFO: renamed from: d */
    private List<a> f6814d = new ArrayList();

    /* JADX INFO: renamed from: e */
    private List<b> f6815e = new ArrayList();

    /* JADX INFO: renamed from: f */
    private List<b> f6816f = new ArrayList();

    /* JADX INFO: renamed from: g */
    private List<b> f6817g = new ArrayList();

    /* JADX INFO: renamed from: h */
    private List<b> f6818h = new ArrayList();

    /* JADX INFO: renamed from: i */
    private List<b> f6819i = new ArrayList();

    /* JADX INFO: renamed from: j */
    private List<b> f6820j = new ArrayList();

    /* JADX INFO: renamed from: k */
    private List<b> f6821k = new ArrayList();

    /* JADX INFO: renamed from: l */
    private Map<a, C0606a> f6822l = new HashMap();

    /* JADX INFO: renamed from: com.blackberry.profile.e$a */
    private static class a extends b {

        /* JADX INFO: renamed from: a */
        public final ServiceConnection f6825a;

        /* JADX INFO: renamed from: b */
        public IBinder.DeathRecipient f6826b;

        // Restored for compilation: removed from the released build as unused.
        a(Context context, C1144f c1144f, Intent intent, ServiceConnection serviceConnection) {
            super(context, c1144f, intent);
            this.f6825a = serviceConnection;
        }
    }

    /* JADX INFO: renamed from: com.blackberry.profile.e$b */
    private static class b {

        /* JADX INFO: renamed from: c */
        public final Context f6827c;

        /* JADX INFO: renamed from: d */
        public final C1144f f6828d;

        /* JADX INFO: renamed from: e */
        public final Intent f6829e;

        /* JADX INFO: renamed from: f */
        public final int f6830f;

        /* JADX INFO: renamed from: g */
        public final Bundle f6831g;

        /* JADX INFO: renamed from: h */
        public final String f6832h;

        public b(Context context, C1144f c1144f, Intent intent) {
            this(context, c1144f, intent, 0, null, null);
        }

        public b(Context context, C1144f c1144f, Intent intent, int i, Bundle bundle, String str) {
            this.f6827c = context;
            this.f6828d = c1144f;
            this.f6829e = intent;
            this.f6830f = i;
            this.f6831g = bundle;
            this.f6832h = str;
        }
    }

    private C1143e() {
    }

    /* JADX INFO: renamed from: a */
    protected boolean m8038a(Context context) {
        return C1142d.m8021f(context);
    }

    @Override // com.blackberry.hybridagentclient.InterfaceC0611f
    /* JADX INFO: renamed from: a */
    public synchronized void mo3734a() {
        this.f6813c = true;
        try {
            Iterator<b> it = this.f6815e.iterator();
            while (it.hasNext()) {
                m8029b(it.next());
            }
            this.f6815e.clear();
            Iterator<b> it2 = this.f6816f.iterator();
            while (it2.hasNext()) {
                m8028a(it2.next());
            }
            this.f6816f.clear();
            Iterator<b> it3 = this.f6821k.iterator();
            while (it3.hasNext()) {
                m8031c(it3.next());
            }
            this.f6821k.clear();
            Iterator<b> it4 = this.f6819i.iterator();
            while (it4.hasNext()) {
                m8033d(it4.next());
            }
            this.f6819i.clear();
            if (Build.VERSION.SDK_INT >= 26) {
                Iterator<b> it5 = this.f6818h.iterator();
                while (it5.hasNext()) {
                    m8034e(it5.next());
                }
                this.f6818h.clear();
            }
            Iterator<b> it6 = this.f6817g.iterator();
            while (it6.hasNext()) {
                m8035f(it6.next());
            }
            this.f6817g.clear();
            Iterator<b> it7 = this.f6820j.iterator();
            while (it7.hasNext()) {
                m8036g(it7.next());
            }
            this.f6820j.clear();
            Iterator<a> it8 = this.f6814d.iterator();
            while (it8.hasNext()) {
                m8027a(it8.next());
            }
            this.f6814d.clear();
        } catch (Exception e) {
            Log.w("PSC", e.toString());
        }
    }

    @Override // com.blackberry.hybridagentclient.InterfaceC0611f
    /* JADX INFO: renamed from: b */
    public synchronized void mo3735b() {
        this.f6813c = false;
        m8030b(null, null);
    }

    /* JADX INFO: renamed from: a */
    private void m8028a(b bVar) {
        if (this.f6812b != null) {
            int iM8018d = C1142d.m8018d(bVar.f6827c, bVar.f6828d);
            int callingUid = Binder.getCallingUid();
            if (iM8018d == -1 || !m8038a(bVar.f6827c)) {
                return;
            }
            try {
                if (TextUtils.isEmpty(bVar.f6832h)) {
                    this.f6812b.m3717b(bVar.f6829e, iM8018d, callingUid);
                } else {
                    this.f6812b.m3713a(bVar.f6829e, iM8018d, callingUid, bVar.f6832h);
                }
            } catch (SecurityException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m8029b(b bVar) {
        if (this.f6812b != null) {
            int iM8018d = C1142d.m8018d(bVar.f6827c, bVar.f6828d);
            int callingUid = Binder.getCallingUid();
            if (iM8018d == -1 || !m8038a(bVar.f6827c)) {
                return;
            }
            try {
                this.f6812b.m3712a(bVar.f6829e, iM8018d, callingUid);
            } catch (SecurityException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m8031c(b bVar) {
        if (this.f6812b != null) {
            int iM8018d = C1142d.m8018d(bVar.f6827c, bVar.f6828d);
            int callingUid = Binder.getCallingUid();
            if (iM8018d == -1 || !m8038a(bVar.f6827c)) {
                return;
            }
            try {
                this.f6812b.m3715a(new C1139a(bVar.f6827c), bVar.f6829e, bVar.f6830f, bVar.f6831g, callingUid);
            } catch (SecurityException unused) {
            }
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public synchronized boolean m8039a(Context context, C1144f c1144f, Intent intent) {
        boolean zM8032c;
        b bVar = new b(context, c1144f, intent);
        if (this.f6813c) {
            zM8032c = m8033d(bVar) != null;
        } else {
            this.f6819i.add(bVar);
            zM8032c = m8032c(context);
        }
        return zM8032c;
    }

    /* JADX INFO: renamed from: d */
    private ComponentName m8033d(b bVar) {
        if (this.f6812b != null) {
            int iM8018d = C1142d.m8018d(bVar.f6827c, bVar.f6828d);
            int callingUid = Binder.getCallingUid();
            if (iM8018d != -1 && m8038a(bVar.f6827c)) {
                try {
                    return this.f6812b.m3719d(bVar.f6829e, iM8018d, callingUid);
                } catch (SecurityException unused) {
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public synchronized boolean m8041b(Context context, C1144f c1144f, Intent intent) {
        boolean zM8032c;
        b bVar = new b(context, c1144f, intent);
        if (this.f6813c) {
            zM8032c = m8034e(bVar) != null;
        } else {
            this.f6818h.add(bVar);
            zM8032c = m8032c(context);
        }
        return zM8032c;
    }

    /* JADX INFO: renamed from: e */
    private ComponentName m8034e(b bVar) {
        if (this.f6812b != null) {
            int iM8018d = C1142d.m8018d(bVar.f6827c, bVar.f6828d);
            int callingUid = Binder.getCallingUid();
            if (iM8018d != -1 && m8038a(bVar.f6827c)) {
                try {
                    return this.f6812b.m3720e(bVar.f6829e, iM8018d, callingUid);
                } catch (SecurityException unused) {
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    private boolean m8035f(b bVar) {
        if (this.f6812b != null) {
            int iM8018d = C1142d.m8018d(bVar.f6827c, bVar.f6828d);
            int callingUid = Binder.getCallingUid();
            if (iM8018d != -1 && m8038a(bVar.f6827c)) {
                try {
                    return this.f6812b.m3721f(bVar.f6829e, iM8018d, callingUid);
                } catch (SecurityException unused) {
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    private boolean m8036g(b bVar) {
        if (this.f6812b != null) {
            int iM8018d = C1142d.m8018d(bVar.f6827c, bVar.f6828d);
            int callingUid = Binder.getCallingUid();
            if (iM8018d != -1 && m8038a(bVar.f6827c)) {
                try {
                    return this.f6812b.m3722g(bVar.f6829e, iM8018d, callingUid);
                } catch (SecurityException unused) {
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    private boolean m8032c(Context context) {
        if (this.f6812b == null) {
            this.f6812b = m8040b(context);
        }
        return this.f6812b != null;
    }

    /* JADX INFO: renamed from: b */
    protected HybridClientProxy m8040b(Context context) {
        try {
            return new HybridClientProxy(context, this);
        } catch (RemoteException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m8027a(final a aVar) {
        int iM8018d = C1142d.m8018d(aVar.f6827c, aVar.f6828d);
        int callingUid = Binder.getCallingUid();
        ComponentName component = aVar.f6829e.getComponent();
        if (iM8018d != -1 && m8038a(aVar.f6827c)) {
            C0606a c0606aM3718c = null;
            try {
                c0606aM3718c = this.f6812b.m3718c(aVar.f6829e, iM8018d, callingUid);
            } catch (SecurityException unused) {
            }
            if (c0606aM3718c != null) {
                IBinder iBinderM3706b = c0606aM3718c.m3706b();
                aVar.f6825a.onServiceConnected(component, iBinderM3706b);
                try {
                    IBinder.DeathRecipient deathRecipient = new IBinder.DeathRecipient() { // from class: com.blackberry.profile.e.1
                        @Override // android.os.IBinder.DeathRecipient
                        public void binderDied() {
                            C1143e.this.m8037a(aVar.f6828d, aVar.f6825a);
                        }
                    };
                    iBinderM3706b.linkToDeath(deathRecipient, 0);
                    aVar.f6826b = deathRecipient;
                } catch (RemoteException e) {
                    Log.e("PSC", "failed to link to binder death", e);
                }
                this.f6822l.put(aVar, c0606aM3718c);
                return;
            }
            aVar.f6825a.onServiceDisconnected(component);
            return;
        }
        aVar.f6825a.onServiceDisconnected(component);
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m8037a(C1144f c1144f, ServiceConnection serviceConnection) {
        if (c1144f == null || serviceConnection == null) {
            return;
        }
        m8030b(c1144f, serviceConnection);
    }

    /* JADX INFO: renamed from: b */
    private void m8030b(C1144f c1144f, ServiceConnection serviceConnection) {
        if (this.f6812b != null) {
            Iterator<Map.Entry<a, C0606a>> it = this.f6822l.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<a, C0606a> next = it.next();
                a key = next.getKey();
                if (c1144f == null || key.f6828d.f6833a == c1144f.f6833a) {
                    if (serviceConnection == null || key.f6825a == serviceConnection) {
                        C0606a value = next.getValue();
                        m8026a(value.m3706b(), key);
                        try {
                            this.f6812b.m3714a(value, Binder.getCallingUid());
                        } catch (SecurityException unused) {
                        }
                        key.f6825a.onServiceDisconnected(key.f6829e.getComponent());
                        it.remove();
                    }
                }
            }
            if (this.f6822l.isEmpty()) {
                try {
                    this.f6812b.m3711a();
                } catch (SecurityException unused2) {
                }
                this.f6812b = null;
                this.f6813c = false;
                C1142d.m8002a();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m8026a(IBinder iBinder, a aVar) {
        IBinder.DeathRecipient deathRecipient;
        if (iBinder == null || (deathRecipient = aVar.f6826b) == null) {
            return;
        }
        iBinder.unlinkToDeath(deathRecipient, 0);
    }
}
