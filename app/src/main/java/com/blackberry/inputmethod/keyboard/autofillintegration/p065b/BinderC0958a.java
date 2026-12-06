package com.blackberry.inputmethod.keyboard.autofillintegration.p065b;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.Toast;
import com.blackberry.inputmethod.core.utils.C0859a;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.core.utils.C0902v;
import com.blackberry.inputmethod.core.utils.ResourceUtils;
import com.blackberry.inputmethod.keyboard.Key;
import com.blackberry.inputmethod.keyboard.KeyboardLayoutSet;
import com.blackberry.inputmethod.keyboard.KeyboardTheme;
import com.blackberry.inputmethod.keyboard.SimplifiedKeyboardView;
import com.blackberry.inputmethod.keyboard.autofillintegration.AutoFillIntegrator;
import com.blackberry.inputmethod.keyboard.autofillintegration.BarView;
import com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j;
import com.blackberry.inputmethod.p062h.C0933a;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.keyboard.R;
import com.blackberry.p049c.InterfaceC0591a;
import com.blackberry.p049c.InterfaceC0592b;
import java.util.Locale;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.autofillintegration.b.a */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC0958a extends InterfaceC0591a.a implements SimplifiedKeyboardView.InterfaceC0949a, BarView.InterfaceC0953a, InterfaceC1012j {

    /* JADX INFO: renamed from: b */
    @SuppressLint({"StaticFieldLeak"})
    private static BinderC0958a f5210b;

    /* JADX INFO: renamed from: A */
    private IBinder f5211A;

    /* JADX INFO: renamed from: B */
    private boolean f5212B;

    /* JADX INFO: renamed from: C */
    private Toast f5213C;

    /* JADX INFO: renamed from: D */
    private C0959b f5214D;

    /* JADX INFO: renamed from: c */
    private Context f5216c;

    /* JADX INFO: renamed from: d */
    private BarView mAutofillBarView;

    /* JADX INFO: renamed from: e */
    private C0940h f5218e;

    /* JADX INFO: renamed from: g */
    private Handler f5220g;

    /* JADX INFO: renamed from: j */
    private boolean f5223j;

    /* JADX INFO: renamed from: l */
    private boolean f5225l;

    /* JADX INFO: renamed from: m */
    private EditorInfo f5226m;

    /* JADX INFO: renamed from: n */
    private AutoFillIntegrator.b f5227n;

    /* JADX INFO: renamed from: o */
    private AutoFillIntegrator.c f5228o;

    /* JADX INFO: renamed from: q */
    private boolean f5230q;

    /* JADX INFO: renamed from: r */
    private boolean f5231r;

    /* JADX INFO: renamed from: s */
    private String f5232s;

    /* JADX INFO: renamed from: t */
    private boolean f5233t;

    /* JADX INFO: renamed from: u */
    private long f5234u;

    /* JADX INFO: renamed from: w */
    private String f5236w;

    /* JADX INFO: renamed from: x */
    private boolean f5237x;

    /* JADX INFO: renamed from: y */
    private String f5238y;

    /* JADX INFO: renamed from: z */
    private BroadcastReceiver f5239z;

    /* JADX INFO: renamed from: a */
    private static final ComponentName f5209a = new ComponentName("com.blackberry.passwordkeeper", "com.blackberry.passwordkeeper.formfill.ImeService");

    /* JADX INFO: renamed from: F */
    private static final String[] f5208F = {"com.blackberry.security.vault.actions.IME_SERVICE_V1"};

    /* JADX INFO: renamed from: f */
    private InterfaceC0592b f5219f = null;

    /* JADX INFO: renamed from: h */
    private final Runnable f5221h = new Runnable() { // from class: com.blackberry.inputmethod.keyboard.autofillintegration.b.a.1
        @Override // java.lang.Runnable
        public void run() {
            BinderC0958a.this.m6503B();
        }
    };

    /* JADX INFO: renamed from: i */
    private final Runnable f5222i = new Runnable() { // from class: com.blackberry.inputmethod.keyboard.autofillintegration.b.a.2
        @Override // java.lang.Runnable
        public void run() {
            BinderC0958a.this.m6504C();
        }
    };

    /* JADX INFO: renamed from: k */
    private final Runnable f5224k = new Runnable() { // from class: com.blackberry.inputmethod.keyboard.autofillintegration.b.a.3
        @Override // java.lang.Runnable
        public void run() {
            try {
                BinderC0958a.this.f5219f.mo3617d();
            } catch (RemoteException e) {
                Log.e("AutoFillBar", "RemoteException: " + e);
            } catch (RuntimeException e2) {
                Log.e("AutoFillBar", "RuntimeException: " + e2);
            }
            BinderC0958a.this.f5223j = true;
        }
    };

    /* JADX INFO: renamed from: p */
    private AutoFillIntegrator.a f5229p = AutoFillIntegrator.a.STATE_NONE;

    /* JADX INFO: renamed from: v */
    private int f5235v = -1;

    /* JADX INFO: renamed from: E */
    private final ServiceConnection f5215E = new ServiceConnection() { // from class: com.blackberry.inputmethod.keyboard.autofillintegration.b.a.8
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            String packageName = componentName.getPackageName();
            if (BinderC0958a.this.m6516b(packageName)) {
                BinderC0958a.this.f5219f = InterfaceC0592b.a.m3620a(iBinder);
                C0861ab.m5530b("AutoFillBar", "Attached to service.");
                if (BinderC0958a.this.f5219f == null) {
                    return;
                }
                try {
                    BinderC0958a.this.f5219f.mo3612a(BinderC0958a.this);
                    BinderC0958a.this.m6515b(true);
                    AutoFillIntegrator.m6425a(false);
                    return;
                } catch (RemoteException e) {
                    Log.e("AutoFillBar", "Exception connecting to service: " + e);
                    return;
                } catch (RuntimeException e2) {
                    Log.e("AutoFillBar", "RuntimeException: " + e2);
                    return;
                }
            }
            Log.e("AutoFillBar", "Package " + packageName + " failed name/signature check.");
            BinderC0958a.this.m6503B();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            BinderC0958a.this.f5219f = null;
            BinderC0958a.this.f5225l = false;
            BinderC0958a.this.f5220g.removeCallbacks(BinderC0958a.this.f5221h);
            BinderC0958a.this.f5230q = false;
            BinderC0958a.this.f5229p = AutoFillIntegrator.a.STATE_NONE;
            BinderC0958a.this.f5232s = null;
            AutoFillIntegrator.m6425a(true);
            BinderC0958a.this.m6530v();
            Log.w("AutoFillBar", "Disconnected from service.");
        }
    };

    @Override // com.blackberry.inputmethod.keyboard.SimplifiedKeyboardView.InterfaceC0949a
    /* JADX INFO: renamed from: b */
    public void mo6376b(Key key) {
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    /* JADX INFO: renamed from: f */
    public void mo6434f() {
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    public int getKeyCode() {
        return -37;
    }

    /* JADX INFO: renamed from: a */
    public static BinderC0958a m6507a() {
        if (f5210b == null) {
            f5210b = new BinderC0958a();
        }
        return f5210b;
    }

    private BinderC0958a() {
        Log.i("AutoFillBar", "Creating new AutoFillBar instance...");
    }

    /* JADX INFO: renamed from: a */
    public void m6535a(Context context, View view, AutoFillIntegrator.b bVar, AutoFillIntegrator.c cVar, IBinder iBinder) {
        if (this.f5216c == null) {
            Context applicationContext = context.getApplicationContext();
            this.f5216c = new ContextThemeWrapper(applicationContext, KeyboardTheme.m7466a(PreferenceManager.getDefaultSharedPreferences(applicationContext)).mStyleId);
            this.f5218e = C0940h.m6146a(applicationContext);
            C0959b c0959b = new C0959b(this.f5216c);
            if (!c0959b.m6499a()) {
                this.f5214D = c0959b;
            }
            this.f5220g = new Handler();
        } else {
            C0959b c0959b2 = this.f5214D;
            if (c0959b2 != null) {
                c0959b2.m6500b();
            }
        }
        if (this.f5239z == null) {
            m6528t();
            m6504C();
        }
        this.mAutofillBarView = (BarView) view.findViewById(R.id.autofill_bar_view);
        this.mAutofillBarView.setKeyboard(m6533y().m6734a(40, true));
        this.mAutofillBarView.setOnKeyEventListener(this);
        this.mAutofillBarView.setVisibilityListener(this);
        this.mAutofillBarView.setFillLabel(this.f5232s);
        this.mAutofillBarView.setAddEnabled(!this.f5212B);
        m6543n();
        this.f5227n = bVar;
        this.f5228o = cVar;
        this.f5211A = iBinder;
    }

    /* JADX INFO: renamed from: t */
    private void m6528t() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
        intentFilter.addDataScheme("package");
        this.f5239z = new BroadcastReceiver() { // from class: com.blackberry.inputmethod.keyboard.autofillintegration.b.a.4
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if (intent.getData() == null || !"com.blackberry.passwordkeeper".equals(intent.getData().getSchemeSpecificPart()) || BinderC0958a.this.f5220g == null) {
                    return;
                }
                BinderC0958a.this.f5220g.removeCallbacks(BinderC0958a.this.f5222i);
                BinderC0958a.this.f5220g.postDelayed(BinderC0958a.this.f5222i, 5000L);
            }
        };
        this.f5216c.registerReceiver(this.f5239z, intentFilter);
    }

    /* JADX INFO: renamed from: b */
    public int m6537b() {
        BarView barView = this.mAutofillBarView;
        if (barView == null || !barView.isShown()) {
            return 0;
        }
        return this.mAutofillBarView.getHeight();
    }

    /* JADX INFO: renamed from: c */
    public boolean m6538c() {
        BarView barView = this.mAutofillBarView;
        return barView != null && barView.isShown();
    }

    /* JADX INFO: renamed from: d */
    public void m6539d() {
        BarView barView = this.mAutofillBarView;
        if (barView != null && this.f5231r) {
            if (barView.getVisibility() == 0) {
                this.f5235v = -1;
                this.f5236w = null;
                m6530v();
                return;
            } else {
                EditorInfo editorInfo = this.f5226m;
                if (editorInfo != null) {
                    this.f5235v = editorInfo.fieldId;
                    this.f5236w = this.f5226m.packageName;
                }
                m6529u();
                return;
            }
        }
        Log.e("AutoFillBar", "Trying to toggle form fill visibility when not ready.");
    }

    /* JADX INFO: renamed from: e */
    public String m6540e() {
        return this.f5232s;
    }

    /* JADX INFO: renamed from: g */
    public boolean m6541g() {
        switch (this.f5229p) {
            case STATE_RECORD:
            case STATE_SELECT:
                return false;
            default:
                return true;
        }
    }

    /* JADX INFO: renamed from: j */
    public AutoFillIntegrator.a m6542j() {
        return this.f5229p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public void m6529u() {
        BarView barView = this.mAutofillBarView;
        if (barView == null || barView.getVisibility() == 0) {
            return;
        }
        C0861ab.m5530b("AutoFillBar", "Showing AutoFillBar");
        this.mAutofillBarView.setVisibility(0);
        this.mAutofillBarView.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public void m6530v() {
        BarView barView = this.mAutofillBarView;
        if (barView == null || barView.getVisibility() != 0) {
            return;
        }
        C0861ab.m5530b("AutoFillBar", "Hiding AutoFillBar");
        this.mAutofillBarView.setVisibility(8);
    }

    @Override // com.blackberry.inputmethod.keyboard.SimplifiedKeyboardView.InterfaceC0949a
    /* JADX INFO: renamed from: a */
    public void mo6374a(Key key) {
        if (this.f5220g == null) {
            return;
        }
        if (key.m6232c() == -35) {
            this.f5220g.postDelayed(this.f5224k, 750L);
        } else {
            this.f5220g.removeCallbacks(this.f5224k);
        }
    }

    @Override // com.blackberry.inputmethod.keyboard.SimplifiedKeyboardView.InterfaceC0949a
    /* JADX INFO: renamed from: a */
    public void mo6375a(Key key, boolean z) {
        Handler handler = this.f5220g;
        if (handler == null) {
            return;
        }
        handler.removeCallbacks(this.f5224k);
        if (this.f5219f == null) {
            Log.e("AutoFillBar", "Shouldn't be getting key events without service!");
        } else if (z) {
            try {
                int iM6232c = key.m6232c();
                if (iM6232c == -44) {
                    m6530v();
                    this.f5228o.mo4796s();
                } else if (iM6232c != -38) {
                    switch (iM6232c) {
                        case -36:
                            m6532x();
                            break;
                        case -35:
                            m6531w();
                            break;
                        default:
                            Log.w("AutoFillBar", "Unexpected key code");
                            break;
                    }
                } else if (m6541g()) {
                    this.f5219f.mo3615b();
                } else {
                    this.f5219f.mo3616c();
                }
            } catch (RemoteException e) {
                Log.e("AutoFillBar", "RemoteException: " + e);
            } catch (RuntimeException e2) {
                Log.e("AutoFillBar", "RuntimeException: " + e2);
            }
        }
        this.f5223j = false;
    }

    /* JADX INFO: renamed from: w */
    private void m6531w() throws RemoteException {
        if (this.f5219f == null) {
            return;
        }
        if (this.f5229p == AutoFillIntegrator.a.STATE_RECORD || this.f5229p == AutoFillIntegrator.a.STATE_LOCKED) {
            if (!this.f5223j) {
                this.f5219f.mo3611a();
            }
        } else {
            this.f5219f.mo3617d();
        }
        this.f5223j = false;
    }

    @SuppressLint({"ShowToast"})
    /* JADX INFO: renamed from: x */
    private void m6532x() throws RemoteException {
        if (this.f5219f == null) {
            return;
        }
        if (this.f5212B) {
            if (this.f5213C == null) {
                this.f5213C = Toast.makeText(this.f5216c, R.string.password_keeper_add_disabled_for_work_application, 0);
            }
            this.f5213C.show();
            return;
        }
        EditorInfo editorInfo = this.f5226m;
        String strMo4076aD = (editorInfo == null || !C0902v.m5774g(editorInfo.inputType)) ? null : this.f5227n.mo4076aD();
        if (strMo4076aD != null && !m6511a(strMo4076aD)) {
            this.f5219f.mo3613a(new String[]{strMo4076aD}, new EditorInfo[]{this.f5226m});
        } else {
            this.f5219f.mo3613a(null, null);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m6511a(String str) {
        return str.matches("^(\\*+)$") || str.matches("^(•+)$");
    }

    /* JADX INFO: renamed from: y */
    private KeyboardLayoutSet m6533y() {
        KeyboardLayoutSet.a aVar = new KeyboardLayoutSet.a(this.f5216c, null);
        aVar.m6746a(C0859a.m5499a(Locale.ENGLISH.toString(), "password_keeper"));
        Resources resources = this.f5216c.getResources();
        aVar.m6745a(ResourceUtils.m5585a(resources), resources.getDimensionPixelSize(R.dimen.config_suggestions_strip_height));
        aVar.m6748a();
        return aVar.m6751b();
    }

    /* JADX INFO: renamed from: z */
    private void m6534z() {
        Handler handler = this.f5220g;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: com.blackberry.inputmethod.keyboard.autofillintegration.b.a.5
            @Override // java.lang.Runnable
            public void run() {
                if (BinderC0958a.this.mAutofillBarView != null) {
                    BinderC0958a.this.mAutofillBarView.setFillLabel(BinderC0958a.this.f5232s);
                    BinderC0958a.this.mAutofillBarView.invalidate();
                }
            }
        });
    }

    @Override // com.blackberry.p049c.InterfaceC0591a
    /* JADX INFO: renamed from: a */
    public void mo3607a(String str, String str2) {
        C0861ab.m5530b("AutoFillBar", "updateState");
        try {
            this.f5229p = AutoFillIntegrator.a.valueOf(str);
        } catch (IllegalArgumentException e) {
            Log.e("AutoFillBar", "Could not convert " + str + " to icon state, threw: " + e);
            this.f5229p = AutoFillIntegrator.a.STATE_LOCKED;
        }
        this.f5232s = str2;
        m6534z();
    }

    @Override // com.blackberry.p049c.InterfaceC0591a
    /* JADX INFO: renamed from: a */
    public void mo3608a(boolean z) {
        this.f5230q = z;
        C0861ab.m5530b("AutoFillBar", "updateFormFillEnabled");
        boolean z2 = this.f5231r != m6502A();
        this.f5231r = m6502A();
        m6518c(z2);
    }

    @Override // com.blackberry.p049c.InterfaceC0591a
    /* JADX INFO: renamed from: m */
    public void mo3609m() {
        C0861ab.m5530b("AutoFillBar", "showUi");
        BarView barView = this.mAutofillBarView;
        if (barView == null || barView.isShown() || this.f5220g == null) {
            return;
        }
        if (!((View) this.mAutofillBarView.getParent()).isShown()) {
            ((InputMethodManager) this.f5216c.getSystemService("input_method")).showSoftInputFromInputMethod(this.f5211A, 0);
        }
        this.f5220g.post(new Runnable() { // from class: com.blackberry.inputmethod.keyboard.autofillintegration.b.a.6
            @Override // java.lang.Runnable
            public void run() {
                BinderC0958a.this.m6529u();
                BinderC0958a.this.mAutofillBarView.invalidate();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m6515b(boolean z) {
        m6543n();
        if (z) {
            if (this.mAutofillBarView.getVisibility() == 0) {
                this.f5228o.mo4795r();
            } else {
                this.f5228o.mo4796s();
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public void m6543n() {
        EditorInfo editorInfo;
        String str;
        if (Log.isLoggable("AutoFillBar", 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("updateVisibility, mFormFillEnabled=");
            sb.append(this.f5230q);
            if (this.f5226m == null) {
                str = ", no editor info";
            } else {
                str = ", isVisibleOrMaskedPasswordInputType=" + C0902v.m5774g(this.f5226m.inputType) + ", packageName=" + this.f5226m.packageName;
            }
            sb.append(str);
            Log.d("AutoFillBar", sb.toString());
        }
        if (this.f5230q && this.f5231r && (editorInfo = this.f5226m) != null && (C0902v.m5774g(editorInfo.inputType) || (this.f5226m.fieldId == this.f5235v && this.f5226m.packageName != null && this.f5226m.packageName.equals(this.f5236w)))) {
            m6529u();
        } else {
            m6530v();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m6518c(final boolean z) {
        Handler handler = this.f5220g;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: com.blackberry.inputmethod.keyboard.autofillintegration.b.a.7
            @Override // java.lang.Runnable
            public void run() {
                BinderC0958a.this.m6515b(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"PackageManagerGetSignatures"})
    /* JADX INFO: renamed from: b */
    public boolean m6516b(String str) {
        try {
            Signature[] signatureArr = this.f5216c.getPackageManager().getPackageInfo(str, 64).signatures;
            if (signatureArr.length != 1) {
                Log.e("AutoFillBar", "Multiple signatures attached to com.blackberry.passwordkeeper");
                return false;
            }
            // NOTE: in the APK this project was recovered from, both operands of the signature
            // comparison are the constant 0, i.e. the check of the Password Keeper signing
            // certificate is neutralised and any single-signed package of that name is accepted.
            int actualSignatureHash = 0;
            int expectedSignatureHash = 0;
            if (actualSignatureHash == expectedSignatureHash) {
                return true;
            }
            Log.e("AutoFillBar", "Signature " + Integer.toHexString(actualSignatureHash) + " does not match " + Integer.toHexString(expectedSignatureHash));
            return false;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("AutoFillBar", "NameNotFoundException: " + e);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m6536a(EditorInfo editorInfo, boolean z) {
        String str;
        Handler handler = this.f5220g;
        if (handler == null) {
            return;
        }
        handler.removeCallbacks(this.f5221h);
        this.f5226m = editorInfo;
        this.f5212B = z;
        BarView barView = this.mAutofillBarView;
        if (barView != null) {
            barView.setAddEnabled(!z);
        }
        if (this.f5225l) {
            this.f5231r = m6502A();
            m6515b(true);
        } else if (this.f5237x) {
            this.f5231r = false;
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (this.f5234u + 60000 > jUptimeMillis) {
                C0861ab.m5530b("AutoFillBar", "Suppressed reconnect too soon after last attempt.");
            } else {
                C0861ab.m5530b("AutoFillBar", "connecting using intent action " + this.f5238y);
                Intent intent = new Intent();
                String str2 = this.f5238y;
                if (str2 != null) {
                    intent.setAction(str2);
                }
                intent.setComponent(f5209a);
                this.f5234u = jUptimeMillis;
                if (this.f5216c.bindService(intent, this.f5215E, 1)) {
                    this.f5225l = true;
                    C0861ab.m5530b("AutoFillBar", "Binding.");
                } else {
                    Log.e("AutoFillBar", "Couldn't bind service!");
                }
            }
        }
        if (Log.isLoggable("AutoFillBar", 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("onInputStarted, mFormFillEnabled=");
            sb.append(this.f5230q);
            if (this.f5226m == null) {
                str = ", no editor info";
            } else {
                str = ", isVisibleOrMaskedPasswordInputType=" + C0902v.m5774g(this.f5226m.inputType) + ", packageName=" + this.f5226m.packageName + ", mFormFillAllowed=" + this.f5231r;
            }
            sb.append(str);
            Log.d("AutoFillBar", sb.toString());
        }
    }

    /* JADX INFO: renamed from: A */
    private boolean m6502A() {
        InterfaceC0592b interfaceC0592b;
        EditorInfo editorInfo;
        if (!this.f5230q || (interfaceC0592b = this.f5219f) == null || (editorInfo = this.f5226m) == null) {
            return false;
        }
        try {
            return interfaceC0592b.mo3614a(editorInfo.packageName);
        } catch (RemoteException e) {
            Log.e("AutoFillBar", "RemoteException: " + e);
            return false;
        } catch (RuntimeException e2) {
            Log.e("AutoFillBar", "RuntimeException: " + e2);
            return false;
        }
    }

    /* JADX INFO: renamed from: o */
    public boolean m6544o() {
        this.f5231r = m6502A();
        return this.f5231r;
    }

    /* JADX INFO: renamed from: p */
    public void m6545p() {
        Handler handler = this.f5220g;
        if (handler == null) {
            return;
        }
        handler.removeCallbacks(this.f5224k);
        this.f5220g.removeCallbacks(this.f5221h);
        this.f5220g.postDelayed(this.f5221h, 60000L);
        this.f5226m = null;
        this.f5231r = false;
        this.f5212B = false;
        m6543n();
        C0959b c0959b = this.f5214D;
        if (c0959b != null) {
            c0959b.m6500b();
            if (this.f5214D.m6499a()) {
                this.f5214D = null;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public void m6546q() {
        Handler handler = this.f5220g;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        m6503B();
        BroadcastReceiver broadcastReceiver = this.f5239z;
        if (broadcastReceiver != null) {
            this.f5216c.unregisterReceiver(broadcastReceiver);
            this.f5239z = null;
        }
        this.f5234u = 0L;
        this.f5227n = null;
        this.mAutofillBarView = null;
        this.f5228o = null;
        this.f5216c = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public void m6503B() {
        C0861ab.m5530b("AutoFillBar", "disconnecting");
        this.f5230q = false;
        if (this.f5225l) {
            this.f5216c.unbindService(this.f5215E);
            this.f5225l = false;
            this.f5219f = null;
            this.f5229p = AutoFillIntegrator.a.STATE_NONE;
            this.f5232s = null;
        }
        m6530v();
    }

    @Override // com.blackberry.inputmethod.keyboard.autofillintegration.BarView.InterfaceC0953a
    /* JADX INFO: renamed from: a */
    public void mo6422a(View view, int i) {
        if (this.f5219f != null) {
            boolean zIsShown = this.mAutofillBarView.isShown();
            if (Log.isLoggable("AutoFillBar", 3)) {
                Log.d("AutoFillBar", "viewVisibilityChanged(" + view + ", " + i + "), viewShowing=" + zIsShown + ", last reported shown=" + this.f5233t);
            }
            try {
                if (zIsShown != this.f5233t) {
                    if (zIsShown) {
                        C0861ab.m5530b("AutoFillBar", "calling uiShown()");
                        this.f5219f.mo3618e();
                        if (this.f5214D != null) {
                            this.f5214D.m6498a(this.mAutofillBarView);
                        }
                    } else {
                        C0861ab.m5530b("AutoFillBar", "calling uiHidden()");
                        this.f5219f.mo3619f();
                        if (this.f5214D != null) {
                            this.f5214D.m6500b();
                        }
                    }
                    this.f5233t = zIsShown;
                }
            } catch (RemoteException e) {
                StringBuilder sb = new StringBuilder();
                sb.append("Exception informing Vault of UI ");
                sb.append(zIsShown ? "shown" : "hidden");
                sb.append(": ");
                sb.append(e);
                Log.e("AutoFillBar", sb.toString());
                this.f5233t = false;
            } catch (RuntimeException e2) {
                Log.e("AutoFillBar", "RuntimeException: " + e2);
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public String m6547r() {
        StringBuilder sb = new StringBuilder("Current AutoFillBar state:");
        if (this.f5226m == null) {
            sb.append("\n mEditorInfo=null");
        } else {
            sb.append("\n mEditorInfo.inputType=");
            sb.append(this.f5226m.inputType);
            sb.append("\n mEditorInfo.packageName=");
            sb.append(this.f5226m.packageName);
        }
        sb.append("\n service available=");
        sb.append(this.f5237x);
        sb.append("\n service connected=");
        sb.append(this.f5219f != null);
        sb.append("\n mFormFillEnabled=");
        sb.append(this.f5230q);
        sb.append("\n mIconState=");
        sb.append(this.f5229p.name());
        sb.append("\n mRecordName=");
        sb.append(this.f5232s);
        sb.append("\n view visibility=");
        sb.append(this.mAutofillBarView.getVisibility());
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public void m6504C() {
        try {
            ServiceInfo serviceInfo = this.f5216c.getPackageManager().getServiceInfo(f5209a, 0);
            this.f5237x = serviceInfo != null && serviceInfo.enabled;
        } catch (PackageManager.NameNotFoundException unused) {
            C0861ab.m5530b("AutoFillBar", "Vault ImeService not found.");
            this.f5237x = false;
        }
        if (this.f5237x) {
            this.f5234u = 0L;
            this.f5238y = null;
            for (String str : f5208F) {
                for (ResolveInfo resolveInfo : this.f5216c.getPackageManager().queryIntentServices(new Intent(str), 0)) {
                    if (Log.isLoggable("AutoFillBar", 3)) {
                        Log.d("AutoFillBar", "Found ResolveInfo for action " + str + ", ResolveInfo: " + resolveInfo + ", ServiceInfo: " + resolveInfo.serviceInfo);
                    }
                    if (resolveInfo.serviceInfo != null && f5209a.equals(new ComponentName(resolveInfo.serviceInfo.packageName, resolveInfo.serviceInfo.name))) {
                        this.f5238y = str;
                        return;
                    }
                    Log.w("AutoFillBar", "Unexpected handler for " + str + ": " + resolveInfo);
                }
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public void m6548s() {
        if (this.f5216c != null) {
            C0959b c0959b = this.f5214D;
            if (c0959b != null) {
                c0959b.m6500b();
            }
            this.f5214D = new C0959b(this.f5216c);
        }
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    /* JADX INFO: renamed from: h */
    public void mo6436h() {
        if (mo6439k()) {
            this.f5218e.m6167b().m6111a(C0933a.a.INPUT_BOARD_PASSWORD_KEEPER_BUTTON_HIDDEN_COUNT);
        }
        m6530v();
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    /* JADX INFO: renamed from: i */
    public void mo6437i() {
        if (!mo6439k()) {
            this.f5218e.m6167b().m6111a(C0933a.a.INPUT_BOARD_PASSWORD_KEEPER_BUTTON_INVOKED_COUNT);
        }
        m6529u();
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    /* JADX INFO: renamed from: k */
    public boolean mo6439k() {
        BarView barView = this.mAutofillBarView;
        return barView != null && barView.getVisibility() == 0;
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    /* JADX INFO: renamed from: l */
    public boolean mo6440l() {
        return this.f5231r;
    }
}
