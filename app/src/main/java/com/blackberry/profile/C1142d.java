package com.blackberry.profile;

import android.annotation.TargetApi;
import android.app.admin.DevicePolicyManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.AssetFileDescriptor;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.os.UserHandle;
import android.os.UserManager;
import android.util.Log;
import com.blackberry.hybridagentclient.C0607b;
import com.blackberry.hybridagentclient.CrossProfileState;
import com.blackberry.hybridagentclient.HybridContentResolver;
import com.blackberry.p074a.p047a.C0574b;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.blackberry.profile.d */
/* JADX INFO: loaded from: classes.dex */
@TargetApi(21)
public final class C1142d {

    /* JADX INFO: renamed from: a */
    private static Map<String, a> f6799a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b */
    private static C1144f f6800b = null;

    /* JADX INFO: renamed from: c */
    private static CrossProfileState f6801c = CrossProfileState.UNKNOWN;

    /* JADX INFO: renamed from: d */
    private static long f6802d = 0;

    /* JADX INFO: renamed from: e */
    private static final Executor f6803e = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: f */
    private static final Object f6804f = new Object();

    /* JADX INFO: renamed from: g */
    private static C1144f[] f6805g;

    /* JADX INFO: renamed from: h */
    private static BroadcastReceiver f6806h;

    /* JADX INFO: renamed from: i */
    private static byte f6807i;

    /* JADX INFO: renamed from: com.blackberry.profile.d$a */
    private static class a {

        /* JADX INFO: renamed from: a */
        public InterfaceC1140b f6809a;

        /* JADX INFO: renamed from: b */
        public Object f6810b;

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C1144f m8001a(Context context) {
        if (f6800b == null) {
            UserManager userManager = (UserManager) context.getSystemService("user");
            if (userManager != null) {
                f6800b = C1144f.m8042a(userManager.getSerialNumberForUser(Process.myUserHandle()));
            } else {
                Log.e("ProfileManager", "Could not access user service");
            }
        }
        if (f6800b == null || f6800b.f6833a == -1) {
            Log.e("ProfileManager", "The current profile is not valid: " + f6800b);
        }
        return f6800b;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m8007a(Context context, C1144f c1144f) {
        C1144f c1144fM8001a = m8001a(context);
        return c1144fM8001a != null && c1144fM8001a.equals(c1144f);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m8013b(Context context, C1144f c1144f) {
        return m8007a(context, c1144f) || (m8016c(context, c1144f) && m8021f(context));
    }

    /* JADX INFO: renamed from: b */
    public static C1144f[] m8015b(Context context) {
        synchronized (f6804f) {
            if (m8023h(context)) {
                C1144f[] c1144fArrM8022g = f6805g;
                if (c1144fArrM8022g == null) {
                    m8024i(context);
                    c1144fArrM8022g = m8022g(context);
                    f6805g = c1144fArrM8022g;
                }
                if (c1144fArrM8022g == null) {
                    return null;
                }
                C1144f[] c1144fArr = (C1144f[]) c1144fArrM8022g.clone();
                int length = c1144fArrM8022g.length;
                int i = 0;
                int i2 = 0;
                while (i < length) {
                    c1144fArr[i2] = C1144f.m8042a(c1144fArrM8022g[i].f6833a);
                    i++;
                    i2++;
                }
                return c1144fArr;
            }
            return m8022g(context);
        }
    }

    /* JADX INFO: renamed from: g */
    private static C1144f[] m8022g(Context context) {
        ArrayList arrayList = new ArrayList();
        UserHandle userHandleMyUserHandle = Process.myUserHandle();
        UserManager userManager = (UserManager) context.getSystemService("user");
        if (userManager != null) {
            for (UserHandle userHandle : userManager.getUserProfiles()) {
                if (userHandleMyUserHandle.equals(userHandle) || !m8009a(userHandle)) {
                    arrayList.add(C1144f.m8042a(userManager.getSerialNumberForUser(userHandle)));
                } else {
                    C0574b.m3583a("ProfileManager", "User profile excluded from enumeration: %s", userHandle);
                }
            }
        }
        return (C1144f[]) arrayList.toArray(new C1144f[arrayList.size()]);
    }

    /* JADX INFO: renamed from: h */
    private static boolean m8023h(Context context) {
        if (f6807i == 0) {
            f6807i = (byte) (m8019d(context) ? -1 : 1);
        }
        return f6807i == 1;
    }

    /* JADX INFO: renamed from: i */
    private static void m8024i(Context context) {
        if (f6806h != null) {
            return;
        }
        f6806h = new BroadcastReceiver() { // from class: com.blackberry.profile.d.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                Log.i("ProfileManager", "onReceive: profiles changed; " + intent);
                C1144f[] unused = C1142d.f6805g = null;
            }
        };
        Context applicationContext = context.getApplicationContext();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.MANAGED_PROFILE_ADDED");
        intentFilter.addAction("android.intent.action.MANAGED_PROFILE_REMOVED");
        applicationContext.registerReceiver(f6806h, intentFilter);
    }

    /* JADX INFO: renamed from: c */
    public static C1144f[] m8017c(Context context) {
        if (!m8021f(context)) {
            return new C1144f[]{m8001a(context)};
        }
        C1144f[] c1144fArrM8015b = m8015b(context);
        ArrayList arrayList = new ArrayList();
        C1144f c1144fM8001a = m8001a(context);
        for (C1144f c1144f : c1144fArrM8015b) {
            if (c1144f.equals(c1144fM8001a) || m8016c(context, c1144f)) {
                arrayList.add(c1144f);
            }
        }
        return (C1144f[]) arrayList.toArray(new C1144f[arrayList.size()]);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m8009a(UserHandle userHandle) {
        return userHandle.hashCode() >= 100;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m8016c(Context context, C1144f c1144f) {
        DevicePolicyManager devicePolicyManager = (DevicePolicyManager) context.getSystemService("device_policy");
        boolean zM8007a = m8007a(context, c1144f);
        List<ComponentName> activeAdmins = devicePolicyManager.getActiveAdmins();
        if (activeAdmins != null) {
            Iterator<ComponentName> it = activeAdmins.iterator();
            while (it.hasNext()) {
                String packageName = it.next().getPackageName();
                if (devicePolicyManager.isDeviceOwnerApp(packageName)) {
                    return true;
                }
                if (zM8007a && devicePolicyManager.isProfileOwnerApp(packageName)) {
                    return true;
                }
            }
        }
        C1144f[] c1144fArrM8015b = m8015b(context);
        if (Arrays.asList(c1144fArrM8015b).contains(c1144f)) {
            long jMax = c1144f.f6833a;
            for (C1144f c1144f2 : c1144fArrM8015b) {
                jMax = Math.max(jMax, c1144f2.f6833a);
            }
            return c1144fArrM8015b.length > 1 && c1144f.f6833a == jMax;
        }
        Log.e("ProfileManager", "Cannot determine managed state for profile: " + c1144f);
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m8019d(Context context) {
        List<ComponentName> activeAdmins;
        DevicePolicyManager devicePolicyManager = (DevicePolicyManager) context.getSystemService("device_policy");
        if (devicePolicyManager != null && (activeAdmins = devicePolicyManager.getActiveAdmins()) != null) {
            Iterator<ComponentName> it = activeAdmins.iterator();
            while (it.hasNext()) {
                String packageName = it.next().getPackageName();
                if (devicePolicyManager.isDeviceOwnerApp(packageName) || devicePolicyManager.isProfileOwnerApp(packageName)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static C1144f m8020e(Context context) {
        C1144f c1144f = null;
        long j = Long.MAX_VALUE;
        for (C1144f c1144f2 : m8015b(context)) {
            if (Math.min(j, c1144f2.f6833a) != j) {
                j = c1144f2.f6833a;
                c1144f = c1144f2;
            }
        }
        return c1144f;
    }

    /* JADX INFO: renamed from: a */
    public static Cursor[] m8010a(Context context, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Cursor cursorM8000a;
        C1144f[] c1144fArrM8017c = m8017c(context);
        ArrayList arrayList = new ArrayList();
        if (c1144fArrM8017c != null) {
            RuntimeException runtimeException = null;
            int i = 0;
            for (C1144f c1144f : c1144fArrM8017c) {
                try {
                    cursorM8000a = m8000a(context, c1144f, uri, strArr, str, strArr2, str2);
                } catch (RuntimeException e) {
                    Log.w("ProfileManager", "Query failed on profile " + c1144f.toString(), e);
                    if (i == 0) {
                        runtimeException = e;
                    }
                    i++;
                    cursorM8000a = null;
                }
                if (cursorM8000a != null) {
                    arrayList.add(new ProfileCursor(context, cursorM8000a, c1144f));
                }
            }
            if (i >= c1144fArrM8017c.length) {
                throw runtimeException;
            }
        }
        return (Cursor[]) arrayList.toArray(new Cursor[arrayList.size()]);
    }

    /* JADX INFO: renamed from: a */
    public static Cursor m8000a(Context context, C1144f c1144f, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Cursor cursorM3728a;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (m8007a(context, c1144f)) {
            cursorM3728a = context.getContentResolver().query(uri, strArr, str, strArr2, str2);
        } else if (m8021f(context)) {
            try {
                cursorM3728a = HybridContentResolver.m3728a(uri, strArr, str, strArr2, str2, context, Binder.getCallingUid());
            } catch (SecurityException unused) {
                cursorM3728a = null;
            }
        } else {
            cursorM3728a = null;
        }
        if (Log.isLoggable("ProfileManager", 3)) {
            Log.d("ProfileManager", "(profile " + c1144f.f6833a + ") QUERY " + uri);
        }
        if (cursorM3728a != null && Log.isLoggable("ProfileManager", 3)) {
            int count = cursorM3728a.getCount();
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            if (uri.toString().contains("com.blackberry.datagraph.provider/entity_w_sep")) {
                Log.d("ProfileManager", "Perf: Category: NonUI-Single-" + c1144f.f6833a + " Time: " + (jUptimeMillis2 - jUptimeMillis) + " Count: " + count + " Uri: " + uri);
            }
        }
        return cursorM3728a;
    }

    /* JADX INFO: renamed from: a */
    public static AssetFileDescriptor m7999a(Context context, long j, Uri uri, String str, Bundle bundle) throws FileNotFoundException {
        AssetFileDescriptor assetFileDescriptorM3726a;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (m8007a(context, C1144f.m8042a(j))) {
            assetFileDescriptorM3726a = context.getContentResolver().openTypedAssetFileDescriptor(uri, str, bundle);
        } else {
            assetFileDescriptorM3726a = HybridContentResolver.m3726a(context, uri, str, bundle, C0607b.m3707a(context), Binder.getCallingUid());
        }
        if (assetFileDescriptorM3726a != null && Log.isLoggable("ProfileManager", 3)) {
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            StringBuilder sb = new StringBuilder();
            sb.append("Elapsed time to get " + uri);
            sb.append(" from profile ");
            sb.append(j);
            sb.append(" in milliseconds ");
            sb.append(jUptimeMillis2 - jUptimeMillis);
            Log.d("ProfileManager", sb.toString());
        }
        Log.i("ProfileManager", "(profile " + j + ") OPEN_TYPED_ASSET_FILE" + uri);
        return assetFileDescriptorM3726a;
    }

    /* JADX INFO: renamed from: a */
    public static void m8004a(Context context, long j, Uri uri, boolean z, ContentObserver contentObserver) {
        if (m8007a(context, C1144f.m8042a(j))) {
            context.getContentResolver().registerContentObserver(uri, z, contentObserver);
        } else if (m8021f(context)) {
            try {
                HybridContentResolver.m3732a(contentObserver, uri, z, context, Binder.getCallingUid());
            } catch (SecurityException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m8003a(Context context, long j, ContentObserver contentObserver) {
        if (m8007a(context, C1144f.m8042a(j))) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        } else if (m8021f(context)) {
            try {
                HybridContentResolver.m3730a(contentObserver, context, Binder.getCallingUid());
            } catch (SecurityException unused) {
            }
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static boolean m8008a(Context context, C1144f c1144f, Intent intent) {
        boolean zM8039a;
        if (m8007a(context, c1144f)) {
            zM8039a = context.startService(intent) != null;
        } else {
            zM8039a = C1143e.f6811a.m8039a(context, c1144f, intent);
        }
        Log.i("ProfileManager", "(profile " + c1144f.f6833a + ") START_SERVICE " + intent + "; result: " + zM8039a);
        return zM8039a;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m8014b(Context context, C1144f c1144f, Intent intent) {
        boolean zM8041b;
        if (Build.VERSION.SDK_INT >= 26) {
            if (m8007a(context, c1144f)) {
                zM8041b = context.startForegroundService(intent) != null;
            } else {
                zM8041b = C1143e.f6811a.m8041b(context, c1144f, intent);
            }
            Log.i("ProfileManager", "(profile " + c1144f.f6833a + ") START_FOREGROUND_SERVICE " + intent + "; result: " + zM8041b);
            return zM8041b;
        }
        return m8008a(context, c1144f, intent);
    }

    /* JADX INFO: renamed from: a */
    public static void m8006a(String str, InterfaceC1140b interfaceC1140b, Object obj) {
        a aVar = new a();
        aVar.f6809a = interfaceC1140b;
        aVar.f6810b = obj;
        f6799a.put(str, aVar);
        Log.d("ProfileManager", "register profile communication observer: " + str);
    }

    /* JADX INFO: renamed from: a */
    public static void m8005a(String str) {
        f6799a.remove(str);
        Log.d("ProfileManager", "unregister profile communication observer: " + str);
    }

    /* JADX INFO: renamed from: d */
    static int m8018d(Context context, C1144f c1144f) {
        UserHandle userForSerialNumber;
        UserManager userManager = (UserManager) context.getSystemService("user");
        if (userManager == null || (userForSerialNumber = userManager.getUserForSerialNumber(c1144f.f6833a)) == null) {
            return -1;
        }
        return userForSerialNumber.hashCode();
    }

    /* JADX INFO: renamed from: f */
    public static boolean m8021f(Context context) {
        return m8025j(context) == CrossProfileState.ENABLED;
    }

    /* JADX INFO: renamed from: a */
    static void m8002a() {
        synchronized (C1142d.class) {
            Log.i("ProfileManager", "Reset cross-profile state");
            f6801c = CrossProfileState.UNKNOWN;
        }
    }

    /* JADX INFO: renamed from: j */
    private static CrossProfileState m8025j(Context context) {
        CrossProfileState crossProfileStateM3729a;
        boolean z;
        synchronized (C1142d.class) {
            crossProfileStateM3729a = f6801c;
            long jCurrentTimeMillis = System.currentTimeMillis();
            z = false;
            if (crossProfileStateM3729a == CrossProfileState.UNKNOWN || (crossProfileStateM3729a == CrossProfileState.DISABLED_RECHECK && jCurrentTimeMillis - f6802d > 1000)) {
                int iM3707a = C0607b.m3707a(context);
                int callingUid = Binder.getCallingUid();
                Log.i("ProfileManager", "Updating cross-profile state");
                crossProfileStateM3729a = HybridContentResolver.m3729a(iM3707a, context, callingUid);
                if (crossProfileStateM3729a != f6801c) {
                    f6801c = crossProfileStateM3729a;
                    Log.i("ProfileManager", "Cross-profile state changed to " + f6801c);
                    z = true;
                }
                f6802d = System.currentTimeMillis();
            }
        }
        if (z) {
            final int i = crossProfileStateM3729a != CrossProfileState.ENABLED ? 2 : 1;
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.blackberry.profile.d.2
                @Override // java.lang.Runnable
                public void run() {
                    for (Map.Entry entry : C1142d.f6799a.entrySet()) {
                        Log.d("ProfileManager", "communicationChanged observer: " + ((String) entry.getKey()));
                        a aVar = (a) entry.getValue();
                        try {
                            aVar.f6809a.mo4577a(i, aVar.f6810b);
                        } catch (Throwable th) {
                            Log.w("ProfileManager", "ProfileCommunicationObserver error, identity:" + ((String) entry.getKey()), th);
                        }
                    }
                }
            });
        }
        return crossProfileStateM3729a;
    }

    private C1142d() {
    }
}
