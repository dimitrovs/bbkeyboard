package com.blackberry.ddt.uapi;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.provider.Settings;
import com.blackberry.ddt.ITelemetryService;
import com.blackberry.ddt.telemetry.TelemetryConstants;
import com.blackberry.ddt.util.FIFOConcurrentLinkedQueue;
import java.util.LinkedHashMap;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public class TelemetryAgent extends ContextWrapper {

    /* JADX INFO: renamed from: a */
    final Lock f2992a;

    /* JADX INFO: renamed from: b */
    final Condition f2993b;

    /* JADX INFO: renamed from: c */
    private ITelemetryService f2994c;

    /* JADX INFO: renamed from: d */
    private FIFOConcurrentLinkedQueue<Runnable> f2995d;

    /* JADX INFO: renamed from: e */
    private final ThreadPoolExecutor f2996e;

    /* JADX INFO: renamed from: f */
    private boolean f2997f;

    /* JADX INFO: renamed from: g */
    private Context f2998g;

    /* JADX INFO: renamed from: h */
    private boolean f2999h;

    /* JADX INFO: renamed from: i */
    private boolean f3000i;

    /* JADX INFO: renamed from: j */
    private boolean f3001j;

    /* JADX INFO: renamed from: k */
    private BroadcastReceiver f3002k;

    /* JADX INFO: renamed from: l */
    private BroadcastReceiver f3003l;

    /* JADX INFO: renamed from: m */
    private volatile BindState f3004m;

    /* JADX INFO: renamed from: n */
    private boolean mIsManaged;

    /* JADX INFO: renamed from: o */
    private final ServiceConnection mServiceConnection;

    enum BindState {
        UNBOUND,
        BINDING,
        BOUND;

        @Override // java.lang.Enum
        public String toString() {
            switch (this) {
                case BINDING:
                    return "Binding";
                case BOUND:
                    return "Bound";
                default:
                    return "Unbound";
            }
        }
    }

    public TelemetryAgent(Context context) {
        this(context, true);
    }

    public TelemetryAgent(Context context, boolean z) {
        super(context);
        this.f2994c = null;
        this.f2992a = new ReentrantLock();
        this.f2993b = this.f2992a.newCondition();
        this.f2997f = true;
        this.f2999h = false;
        this.f3000i = false;
        this.f3001j = true;
        this.f3004m = BindState.UNBOUND;
        this.mServiceConnection = new ServiceConnection() { // from class: com.blackberry.ddt.uapi.TelemetryAgent.3
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                try {
                    TelemetryAgent.this.f2992a.lock();
                    TelemetryAgent.this.f2994c = ITelemetryService.Stub.asInterface(iBinder);
                    if (TelemetryAgent.this.f2994c != null) {
                        Logger.m3678i(Logger.LOG_TAG, "onServiceConnected: " + TelemetryAgent.this.m3686a(BindState.BOUND) + " " + TelemetryAgent.this.f2994c);
                        TelemetryAgent.this.f3004m = BindState.BOUND;
                        TelemetryAgent.this.f2993b.signalAll();
                    } else {
                        Logger.m3676e(Logger.LOG_TAG, "onServiceConnected: Service is null! This should never happen!");
                        TelemetryAgent.this.f3004m = BindState.UNBOUND;
                    }
                } finally {
                    TelemetryAgent.this.f2992a.unlock();
                }
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                try {
                    TelemetryAgent.this.f2992a.lock();
                    Logger.m3678i(Logger.LOG_TAG, "onServiceDisconnected: " + TelemetryAgent.this.m3686a(BindState.UNBOUND));
                    TelemetryAgent.this.f3004m = BindState.UNBOUND;
                } finally {
                    TelemetryAgent.this.f2992a.unlock();
                }
            }
        };
        this.f2998g = context;
        this.mIsManaged = z;
        this.f2995d = new FIFOConcurrentLinkedQueue<>(100);
        this.f2996e = new ThreadPoolExecutor(1, 2, 1L, TimeUnit.SECONDS, this.f2995d);
    }

    public void init() {
        if (Settings.Secure.getInt(this.f2998g.getContentResolver(), "bbry_telemetry_consent", 0) > 0 || !"blackberry".equals(Build.BRAND)) {
            this.f3000i = true;
        } else {
            this.f3000i = false;
        }
        this.f3002k = new BroadcastReceiver() { // from class: com.blackberry.ddt.uapi.TelemetryAgent.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                switch (intent.getAction()) {
                    case "com.blackberry.ddt.intent.TELEMETRY_ACCEPTANCE":
                        TelemetryAgent.this.f3000i = true;
                        break;
                    case "com.blackberry.ddt.intent.TELEMETRY_DECLINED":
                        TelemetryAgent.this.f3000i = false;
                        break;
                }
                Logger.m3678i(Logger.LOG_TAG, "Telemetry consent has been changed.  Consent granted: " + TelemetryAgent.this.f3000i);
            }
        };
        this.f3003l = new BroadcastReceiver() { // from class: com.blackberry.ddt.uapi.TelemetryAgent.2
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Logger.m3674d(Logger.LOG_TAG, "The app restrictions have been changed");
                switch (intent.getAction()) {
                    case "com.blackberry.ddt.intent.TELEMETRY_RESTRICTION_ALLOW":
                        TelemetryAgent.this.f3001j = true;
                        break;
                    case "com.blackberry.ddt.intent.TELEMETRY_RESTRICTION_DENY":
                        TelemetryAgent.this.f3001j = false;
                        break;
                }
                Logger.m3678i(Logger.LOG_TAG, "The app restrictions have been changed.  Allow Managed Profile Events: " + TelemetryAgent.this.f3001j);
            }
        };
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.blackberry.ddt.intent.TELEMETRY_ACCEPTANCE");
        intentFilter.addAction("com.blackberry.ddt.intent.TELEMETRY_DECLINED");
        intentFilter.addCategory("android.intent.category.DEFAULT");
        this.f2998g.registerReceiver(this.f3002k, intentFilter, "com.blackberry.ddt.permission.SET_TELEMETRY_CONSENT", null);
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("com.blackberry.ddt.intent.TELEMETRY_RESTRICTION_ALLOW");
        intentFilter2.addAction("com.blackberry.ddt.intent.TELEMETRY_RESTRICTION_DENY");
        this.f2998g.registerReceiver(this.f3003l, intentFilter2);
    }

    public ServiceConnection getServiceConnection() {
        return this.mServiceConnection;
    }

    public boolean isManaged() {
        return this.mIsManaged;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public String m3686a(BindState bindState) {
        return this.f3004m + "->" + bindState;
    }

    private class BindRunnable implements Runnable {

        /* JADX INFO: renamed from: b */
        private Intent f3014b;

        /* JADX INFO: renamed from: c */
        private ServiceConnection f3015c;

        /* JADX INFO: renamed from: d */
        private TelemetryAgent f3016d;

        BindRunnable(Intent intent, ServiceConnection serviceConnection, TelemetryAgent telemetryAgent) {
            this.f3014b = intent;
            this.f3015c = serviceConnection;
            this.f3016d = telemetryAgent;
        }

        @Override // java.lang.Runnable
        public void run() {
            Logger.m3674d(Logger.LOG_TAG, "BindRunnable thread: " + Thread.currentThread().getId());
            try {
                TelemetryAgent.this.f2992a.lock();
                if (TelemetryAgent.this.f3004m == BindState.UNBOUND) {
                    Logger.m3678i(Logger.LOG_TAG, "BindService: " + TelemetryAgent.this.m3686a(BindState.BINDING));
                    try {
                        if (!this.f3016d.bindService(this.f3014b, this.f3015c, 1)) {
                            Logger.m3676e(Logger.LOG_TAG, "Could not bind to TelemetryService");
                        } else {
                            TelemetryAgent.this.f3004m = BindState.BINDING;
                            Logger.m3678i(Logger.LOG_TAG, "Successfully bound to TelemetryService");
                        }
                    } catch (SecurityException unused) {
                        Logger.m3676e(Logger.LOG_TAG, "SecurityException binding to TelemetryService - require permission");
                    }
                } else {
                    Logger.m3676e(Logger.LOG_TAG, "Not binding, service is in " + TelemetryAgent.this.f3004m + " state");
                }
                TelemetryAgent.this.f2992a.unlock();
            } catch (Throwable th) {
                TelemetryAgent.this.f2992a.unlock();
                throw th;
            }
        }
    }

    public static Intent getTelemetryServiceIntent() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.blackberry.infrastructure", "com.blackberry.ddt.telemetry.service.TelemetryService"));
        intent.addFlags(32);
        return intent;
    }

    public boolean setBinding() {
        if (this.mIsManaged) {
            throw new IllegalStateException("Managed agents cannot set binding");
        }
        if (this.f3004m != BindState.UNBOUND) {
            Logger.m3678i(Logger.LOG_TAG, "setBinding, attempting to bind when not unbound");
            return false;
        }
        Logger.m3674d(Logger.LOG_TAG, "setBinding: " + m3686a(BindState.BINDING));
        this.f3004m = BindState.BINDING;
        return true;
    }

    /* JADX INFO: renamed from: a */
    private ComponentName m3684a(Intent intent) {
        if (Build.VERSION.SDK_INT >= 26) {
            Logger.m3678i(Logger.LOG_TAG, "Start foreground service: " + intent.toString());
            return startForegroundService(intent);
        }
        Logger.m3674d(Logger.LOG_TAG, "Start service: " + intent.toString());
        return startService(intent);
    }

    /* JADX INFO: renamed from: a */
    boolean m3699a() {
        if (!this.mIsManaged) {
            throw new IllegalStateException("unmanaged agents should not call bind() directly");
        }
        Intent telemetryServiceIntent = getTelemetryServiceIntent();
        boolean z = false;
        try {
            if (m3684a(telemetryServiceIntent) != null) {
                z = true;
            } else {
                Logger.m3676e(Logger.LOG_TAG, "Could not start telemetry service");
            }
        } catch (SecurityException unused) {
            Logger.m3676e(Logger.LOG_TAG, "Could not startService, com.blackberry.ddt.permission.SEND_TELEMETRY_EVENTS permission needed");
        }
        if (z) {
            if (this.f3004m == BindState.UNBOUND) {
                Logger.m3678i(Logger.LOG_TAG, "TelemetryService is started, Binding to Service");
                new Thread(new BindRunnable(telemetryServiceIntent, this.mServiceConnection, this)).start();
            } else {
                Logger.m3678i(Logger.LOG_TAG, "Not binding , current state is " + this.f3004m);
            }
        }
        return z;
    }

    protected void unbind() {
        this.f2996e.shutdown();
        try {
            this.f2996e.awaitTermination(3L, TimeUnit.SECONDS);
        } catch (InterruptedException unused) {
            Logger.m3678i(Logger.LOG_TAG, "Interruted waiting for events to send");
        }
        try {
            this.f2992a.lock();
            Logger.m3678i(Logger.LOG_TAG, "unbind: " + m3686a(BindState.UNBOUND));
            if (this.f3004m == BindState.BOUND) {
                try {
                    unbindService(this.mServiceConnection);
                } catch (RuntimeException unused2) {
                    Logger.m3678i(Logger.LOG_TAG, "Could not unbind, likely already unbound");
                }
                this.f3004m = BindState.UNBOUND;
            } else {
                Logger.m3678i(Logger.LOG_TAG, "Attempting to unbind while bindstate is " + this.f3004m);
            }
        } finally {
            this.f2992a.unlock();
        }
        m3704f();
    }

    /* JADX INFO: renamed from: b */
    boolean m3700b() {
        return this.f2997f;
    }

    /* JADX INFO: renamed from: a */
    DDTError m3698a(Event event) {
        try {
            this.f2992a.lock();
            if (this.f3004m == BindState.UNBOUND) {
                if (!this.mIsManaged) {
                    return DDTError.BIND_TO_SERVICE_ERROR;
                }
                if (!m3699a()) {
                    Logger.m3676e(Logger.LOG_TAG, "Could not send event due to unbound service");
                    return DDTError.BIND_TO_SERVICE_ERROR;
                }
            }
            if (this.f3004m == BindState.BINDING) {
                Logger.m3678i(Logger.LOG_TAG, "Queue event, client is binding");
            }
        } finally {
            this.f2992a.unlock();
        }
        final Bundle bundleM3690b = m3690b(event);
        Logger.m3674d(Logger.LOG_TAG, "About to send Event with appname:" + bundleM3690b.getString(TelemetryConstants.APPNAME) + " appversion:" + bundleM3690b.getString(TelemetryConstants.APPVER));
        this.f2996e.execute(new Runnable() { // from class: com.blackberry.ddt.uapi.TelemetryAgent.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    try {
                        try {
                            TelemetryAgent.this.f2992a.lock();
                            if (TelemetryAgent.this.f3004m != BindState.BOUND) {
                                Logger.m3678i(Logger.LOG_TAG, "Agent is not bound, waiting...");
                                TelemetryAgent.this.f2993b.await();
                                Logger.m3678i(Logger.LOG_TAG, "Agent is bound, executing!");
                            }
                            long jSendEvent = TelemetryAgent.this.f2994c.sendEvent(bundleM3690b);
                            if (jSendEvent == -3) {
                                TelemetryAgent.this.f3001j = false;
                            } else if (jSendEvent == -2) {
                                TelemetryAgent.this.f3000i = false;
                            } else if (jSendEvent == -4) {
                                TelemetryAgent.this.f2999h = true;
                            }
                            Logger.m3674d(Logger.LOG_TAG, "Sent Event with appname:" + bundleM3690b.getString(TelemetryConstants.APPNAME) + " Result: " + jSendEvent);
                        } catch (SecurityException unused) {
                            Logger.m3676e(Logger.LOG_TAG, "Could not sendEvent, check com.blackberry.ddt.permission.SEND_TELEMETRY_EVENTS permission");
                            TelemetryAgent.this.f2997f = false;
                            TelemetryAgent.this.unbind();
                        }
                    } catch (RemoteException e) {
                        Logger.m3676e(Logger.LOG_TAG, "Failed to send event with appname:" + bundleM3690b.getString(TelemetryConstants.APPNAME) + " Reason:" + e.getMessage());
                    } catch (InterruptedException unused2) {
                        Logger.m3678i(Logger.LOG_TAG, "Interrupted waiting to bind");
                    }
                } finally {
                    TelemetryAgent.this.f2992a.unlock();
                }
            }
        });
        return DDTError.NO_ERROR;
    }

    /* JADX INFO: renamed from: b */
    private Bundle m3690b(Event event) {
        Bundle bundle = new Bundle();
        bundle.putString(TelemetryConstants.APPNAME, (String) event.getAttribute(TelemetryConstants.APPNAME));
        bundle.putString(TelemetryConstants.APPVER, (String) event.getAttribute(TelemetryConstants.APPVER));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(event.getSerializableAttrs());
        linkedHashMap.remove(TelemetryConstants.APPNAME);
        linkedHashMap.remove(TelemetryConstants.APPVER);
        bundle.putSerializable(TelemetryConstants.EVENT_DATA, linkedHashMap);
        return bundle;
    }

    /* JADX INFO: renamed from: c */
    boolean m3701c() {
        return this.f3000i;
    }

    /* JADX INFO: renamed from: d */
    boolean m3702d() {
        return this.f2999h;
    }

    /* JADX INFO: renamed from: e */
    boolean m3703e() {
        return this.f3001j;
    }

    /* JADX INFO: renamed from: f */
    void m3704f() {
        Context context = this.f2998g;
        if (context == null || !this.mIsManaged) {
            return;
        }
        try {
            context.unregisterReceiver(this.f3002k);
        } catch (IllegalArgumentException unused) {
            Logger.m3674d(Logger.LOG_TAG, "Could not unregister a the telemetry consent receiver, likely not registered");
        }
        try {
            this.f2998g.unregisterReceiver(this.f3003l);
        } catch (IllegalArgumentException unused2) {
            Logger.m3674d(Logger.LOG_TAG, "Could not unregister a the telemetry restrictions receiver, likely not registered");
        }
    }
}
