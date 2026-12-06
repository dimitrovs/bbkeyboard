package com.blackberry.inputmethod.languagepack;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import com.blackberry.inputmethod.core.ImeApplication;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.core.utils.SubtypeLocaleUtils;
import com.blackberry.nuanceshim.C1136c;
import com.blackberry.nuanceshim.C1137d;
import com.blackberry.nuanceshim.NuanceSDK;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: com.blackberry.inputmethod.languagepack.b */
/* JADX INFO: loaded from: classes.dex */
public class C1086b {

    /* JADX INFO: renamed from: f */
    private static C1086b f6509f;

    /* JADX INFO: renamed from: a */
    private C1136c f6510a;

    /* JADX INFO: renamed from: b */
    private final Context f6511b;

    /* JADX INFO: renamed from: c */
    private boolean f6512c;

    /* JADX INFO: renamed from: d */
    private boolean f6513d = false;

    /* JADX INFO: renamed from: e */
    private final BroadcastReceiver f6514e = new BroadcastReceiver() { // from class: com.blackberry.inputmethod.languagepack.b.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C1086b.this.m7676f(context);
        }
    };

    /* JADX INFO: renamed from: a */
    public static synchronized C1086b m7667a(Context context) {
        if (f6509f == null) {
            f6509f = new C1086b(context.getApplicationContext());
        }
        return f6509f;
    }

    C1086b(Context context) {
        this.f6511b = context;
        m7675e(context);
    }

    /* JADX INFO: renamed from: e */
    private void m7675e(Context context) {
        try {
            this.f6510a = C1137d.m7993a(context);
        } catch (IOException | NullPointerException e) {
            C0861ab.m5531b("LPM", e, "Failed to read LDB manifest");
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m7683b(Context context) {
        boolean z;
        synchronized (this.f6514e) {
            z = false;
            if (!this.f6512c) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                context.registerReceiver(this.f6514e, intentFilter);
                this.f6512c = true;
                z = true;
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: c */
    public void m7686c(Context context) {
        synchronized (this.f6514e) {
            context.unregisterReceiver(this.f6514e);
            this.f6512c = false;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m7680a(Locale locale) {
        if (this.f6510a == null) {
            C0861ab.m5533d("LPM", "downloadLanguage called with uninitialized metadata");
            return false;
        }
        return m7685c(locale).m7731b(this.f6511b);
    }

    /* JADX INFO: renamed from: b */
    public boolean m7684b(Locale locale) {
        return m7685c(locale).m7730b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m7676f(Context context) {
        if (this.f6513d) {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null ? false : activeNetworkInfo.isConnected()) {
                C0861ab.m5532c("LPM", "Network connected, pinging listeners");
                C1087c.m7692a(context);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public C1089e m7685c(Locale locale) {
        C1136c c1136c = this.f6510a;
        if (c1136c == null) {
            C0861ab.m5533d("LPM", "Can't lookup language with null manifest");
            return null;
        }
        return C1089e.m7721a(this.f6511b, locale, c1136c);
    }

    /* JADX INFO: renamed from: a */
    public void m7677a() {
        if (this.f6513d) {
            return;
        }
        C0861ab.m5532c("LPM", "Forcing boot complete from packageReplaced");
        m7687d(this.f6511b);
    }

    /* JADX INFO: renamed from: d */
    public synchronized void m7687d(Context context) {
        if (this.f6513d) {
            C0861ab.m5532c("LPM", "Second BOOT_COMPLETED action received - ignoring");
            return;
        }
        C0861ab.m5532c("LPM", "BOOT_COMPLETED received");
        this.f6513d = true;
        m7676f(context);
        C1087c.m7691a();
        m7674d();
    }

    /* JADX INFO: renamed from: b */
    public boolean m7682b() {
        return this.f6513d;
    }

    /* JADX INFO: renamed from: a */
    public void m7678a(Set<Locale> set) {
        Iterator<Locale> it = set.iterator();
        while (it.hasNext()) {
            m7685c(it.next()).m7732c(this.f6511b);
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m7688d(Locale locale) {
        return m7685c(locale).m7728a();
    }

    /* JADX INFO: renamed from: e */
    public boolean m7689e(Locale locale) {
        return m7685c(locale).m7733c();
    }

    /* JADX INFO: renamed from: b */
    void m7681b(Set<String> set) {
        C0861ab.m5532c("LPM", "Removing " + set.size() + " unused locales: " + set);
        for (String str : set) {
            C1089e c1089eM7685c = m7685c(new Locale(str));
            if (c1089eM7685c.m7733c()) {
                c1089eM7685c.m7734d();
            } else {
                C1089e.m7724a(this.f6511b, str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public Set<Locale> m7673c() {
        HashSet hashSet = new HashSet();
        ImeApplication imeApplicationM4208a = ImeApplication.m4208a();
        InputMethodManager inputMethodManager = (InputMethodManager) imeApplicationM4208a.getSystemService("input_method");
        for (InputMethodInfo inputMethodInfo : inputMethodManager.getEnabledInputMethodList()) {
            if (imeApplicationM4208a.getPackageName().equals(inputMethodInfo.getPackageName())) {
                for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(inputMethodInfo, true)) {
                    hashSet.add(SubtypeLocaleUtils.getSubtypeLocale(inputMethodSubtype));
                    Set<Locale> setM5634h = SubtypeLocaleUtils.getAdditionalLocalesFromSubtype(inputMethodSubtype);
                    if (setM5634h != null) {
                        hashSet.addAll(setM5634h);
                    }
                }
            }
        }
        return hashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m7671a(Set<String> set, Set<Locale> set2) {
        Log.i("LPM", "Found enabled locales " + set2.toString());
        Iterator<Locale> it = set2.iterator();
        while (it.hasNext()) {
            String strM7735e = m7685c(it.next()).m7735e();
            if (strM7735e != null) {
                Log.i("LPM", "Marking locale " + strM7735e + " in-use");
                set.remove(strM7735e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m7674d() {
        final Set<String> setM7722a = C1089e.m7722a(this.f6511b);
        C0861ab.m5532c("LPM", "Found installed locales: " + setM7722a.toString());
        m7671a(setM7722a, m7673c());
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.blackberry.inputmethod.languagepack.b.2
            @Override // java.lang.Runnable
            public void run() {
                C1086b.this.m7671a((Set<String>) setM7722a, (Set<Locale>) C1086b.this.m7673c());
                C1086b.this.m7681b(setM7722a);
                C1086b.this.m7674d();
            }
        }, 3600000L);
    }

    /* JADX INFO: renamed from: a */
    public synchronized boolean m7679a(NuanceSDK nuanceSDK, Locale[] localeArr) {
        C1089e[] c1089eArr;
        c1089eArr = new C1089e[localeArr.length];
        for (int i = 0; i < localeArr.length; i++) {
            c1089eArr[i] = m7685c(localeArr[i]);
        }
        return C1089e.m7727a(nuanceSDK, c1089eArr);
    }
}
