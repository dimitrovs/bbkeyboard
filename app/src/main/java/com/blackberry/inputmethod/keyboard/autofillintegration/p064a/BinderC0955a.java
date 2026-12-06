package com.blackberry.inputmethod.keyboard.autofillintegration.p064a;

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

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.autofillintegration.a.a */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC0955a extends InterfaceC0591a.a implements SimplifiedKeyboardView.InterfaceC0949a, BarView.InterfaceC0953a, InterfaceC1012j {

    /* JADX INFO: renamed from: b */
    @SuppressLint({"StaticFieldLeak"})
    private static BinderC0955a f5163b;

    /* JADX INFO: renamed from: A */
    private IBinder f5164A;

    /* JADX INFO: renamed from: B */
    private boolean f5165B;

    /* JADX INFO: renamed from: C */
    private Toast f5166C;

    /* JADX INFO: renamed from: D */
    private C0956b f5167D;

    /* JADX INFO: renamed from: c */
    private Context f5169c;

    /* JADX INFO: renamed from: d */
    private BarView mAutofillBarView;

    /* JADX INFO: renamed from: e */
    private C0940h f5171e;

    /* JADX INFO: renamed from: g */
    private Handler f5173g;

    /* JADX INFO: renamed from: j */
    private boolean f5176j;

    /* JADX INFO: renamed from: l */
    private boolean f5178l;

    /* JADX INFO: renamed from: m */
    private EditorInfo f5179m;

    /* JADX INFO: renamed from: n */
    private AutoFillIntegrator.b f5180n;

    /* JADX INFO: renamed from: o */
    private AutoFillIntegrator.c f5181o;

    /* JADX INFO: renamed from: q */
    private boolean f5183q;

    /* JADX INFO: renamed from: r */
    private boolean f5184r;

    /* JADX INFO: renamed from: s */
    private String f5185s;

    /* JADX INFO: renamed from: t */
    private boolean f5186t;

    /* JADX INFO: renamed from: u */
    private long f5187u;

    /* JADX INFO: renamed from: w */
    private String f5189w;

    /* JADX INFO: renamed from: x */
    private boolean f5190x;

    /* JADX INFO: renamed from: y */
    private String f5191y;

    /* JADX INFO: renamed from: z */
    private BroadcastReceiver f5192z;

    /* JADX INFO: renamed from: a */
    private static final ComponentName f5162a = new ComponentName("com.blackberry.passwordkeeper", "com.blackberry.passwordkeeper.formfill.ImeService");

    /* JADX INFO: renamed from: F */
    private static final String[] f5161F = {"com.blackberry.passwordkeeper.actions.IME_SERVICE_V2", "com.blackberry.passwordkeeper.actions.IME_SERVICE_V1"};

    /* JADX INFO: renamed from: f */
    private InterfaceC0592b f5172f = null;

    /* JADX INFO: renamed from: h */
    private final Runnable f5174h = new Runnable() { // from class: com.blackberry.inputmethod.keyboard.autofillintegration.a.a.1
        @Override // java.lang.Runnable
        public void run() {
            BinderC0955a.this.m6450B();
        }
    };

    /* JADX INFO: renamed from: i */
    private final Runnable f5175i = new Runnable() { // from class: com.blackberry.inputmethod.keyboard.autofillintegration.a.a.2
        @Override // java.lang.Runnable
        public void run() {
            BinderC0955a.this.m6451C();
        }
    };

    /* JADX INFO: renamed from: k */
    private final Runnable f5177k = new Runnable() { // from class: com.blackberry.inputmethod.keyboard.autofillintegration.a.a.3
        @Override // java.lang.Runnable
        public void run() {
            try {
                BinderC0955a.this.f5172f.mo3617d();
            } catch (RemoteException e) {
                Log.e("AutoFillBar", "RemoteException: " + e);
            } catch (RuntimeException e2) {
                Log.e("AutoFillBar", "RuntimeException: " + e2);
            }
            BinderC0955a.this.f5176j = true;
        }
    };

    /* JADX INFO: renamed from: p */
    private AutoFillIntegrator.a f5182p = AutoFillIntegrator.a.STATE_NONE;

    /* JADX INFO: renamed from: v */
    private int f5188v = -1;

    /* JADX INFO: renamed from: E */
    private final ServiceConnection f5168E = new ServiceConnection() { // from class: com.blackberry.inputmethod.keyboard.autofillintegration.a.a.8
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            String packageName = componentName.getPackageName();
            if (BinderC0955a.this.m6463b(packageName)) {
                BinderC0955a.this.f5172f = InterfaceC0592b.a.m3620a(iBinder);
                C0861ab.m5530b("AutoFillBar", "Attached to service.");
                if (BinderC0955a.this.f5172f == null) {
                    return;
                }
                try {
                    BinderC0955a.this.f5172f.mo3612a(BinderC0955a.this);
                    BinderC0955a.this.m6462b(true);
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
            BinderC0955a.this.m6450B();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            BinderC0955a.this.f5172f = null;
            BinderC0955a.this.f5178l = false;
            BinderC0955a.this.f5173g.removeCallbacks(BinderC0955a.this.f5174h);
            BinderC0955a.this.f5183q = false;
            BinderC0955a.this.f5182p = AutoFillIntegrator.a.STATE_NONE;
            BinderC0955a.this.f5185s = null;
            AutoFillIntegrator.m6425a(true);
            BinderC0955a.this.m6477v();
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
    public static BinderC0955a m6454a() {
        if (f5163b == null) {
            f5163b = new BinderC0955a();
        }
        return f5163b;
    }

    private BinderC0955a() {
        Log.i("AutoFillBar", "Creating new PasswordKeeperBar instance...");
    }

    /* JADX INFO: renamed from: a */
    public void m6482a(Context context, View view, AutoFillIntegrator.b bVar, AutoFillIntegrator.c cVar, IBinder iBinder) {
        if (this.f5169c == null) {
            Context applicationContext = context.getApplicationContext();
            this.f5169c = new ContextThemeWrapper(applicationContext, KeyboardTheme.m7466a(PreferenceManager.getDefaultSharedPreferences(applicationContext)).mStyleId);
            this.f5171e = C0940h.m6146a(applicationContext);
            C0956b c0956b = new C0956b(this.f5169c);
            if (!c0956b.m6499a()) {
                this.f5167D = c0956b;
            }
            this.f5173g = new Handler();
        } else {
            C0956b c0956b2 = this.f5167D;
            if (c0956b2 != null) {
                c0956b2.m6500b();
            }
        }
        if (this.f5192z == null) {
            m6475t();
            m6451C();
        }
        this.mAutofillBarView = (BarView) view.findViewById(R.id.autofill_bar_view);
        this.mAutofillBarView.setKeyboard(m6480y().m6734a(40, true));
        this.mAutofillBarView.setOnKeyEventListener(this);
        this.mAutofillBarView.setVisibilityListener(this);
        this.mAutofillBarView.setFillLabel(this.f5185s);
        this.mAutofillBarView.setAddEnabled(!this.f5165B);
        this.mAutofillBarView.setLockedIconDrawable(R.drawable.ic_pk_locked_icon);
        this.mAutofillBarView.setUnlockedIconDrawable(R.drawable.ic_pk_unlocked_icon);
        m6490n();
        this.f5180n = bVar;
        this.f5181o = cVar;
        this.f5164A = iBinder;
    }

    /* JADX INFO: renamed from: t */
    private void m6475t() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
        intentFilter.addDataScheme("package");
        this.f5192z = new BroadcastReceiver() { // from class: com.blackberry.inputmethod.keyboard.autofillintegration.a.a.4
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if (intent.getData() == null || !"com.blackberry.passwordkeeper".equals(intent.getData().getSchemeSpecificPart()) || BinderC0955a.this.f5173g == null) {
                    return;
                }
                BinderC0955a.this.f5173g.removeCallbacks(BinderC0955a.this.f5175i);
                BinderC0955a.this.f5173g.postDelayed(BinderC0955a.this.f5175i, 5000L);
            }
        };
        this.f5169c.registerReceiver(this.f5192z, intentFilter);
    }

    /* JADX INFO: renamed from: b */
    public int m6484b() {
        BarView barView = this.mAutofillBarView;
        if (barView == null || !barView.isShown()) {
            return 0;
        }
        return this.mAutofillBarView.getHeight();
    }

    /* JADX INFO: renamed from: c */
    public boolean m6485c() {
        BarView barView = this.mAutofillBarView;
        return barView != null && barView.isShown();
    }

    /* JADX INFO: renamed from: d */
    public void m6486d() {
        BarView barView = this.mAutofillBarView;
        if (barView != null && this.f5184r) {
            if (barView.getVisibility() == 0) {
                this.f5188v = -1;
                this.f5189w = null;
                m6477v();
                return;
            } else {
                EditorInfo editorInfo = this.f5179m;
                if (editorInfo != null) {
                    this.f5188v = editorInfo.fieldId;
                    this.f5189w = this.f5179m.packageName;
                }
                m6476u();
                return;
            }
        }
        Log.e("AutoFillBar", "Trying to toggle form fill visibility when not ready.");
    }

    /* JADX INFO: renamed from: e */
    public String m6487e() {
        return this.f5185s;
    }

    /* JADX INFO: renamed from: g */
    public boolean m6488g() {
        switch (this.f5182p) {
            case STATE_RECORD:
            case STATE_SELECT:
                return false;
            default:
                return true;
        }
    }

    /* JADX INFO: renamed from: j */
    public AutoFillIntegrator.a m6489j() {
        return this.f5182p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public void m6476u() {
        BarView barView = this.mAutofillBarView;
        if (barView == null || barView.getVisibility() == 0) {
            return;
        }
        C0861ab.m5530b("AutoFillBar", "Showing PasswordKeeperBar");
        this.mAutofillBarView.setVisibility(0);
        this.mAutofillBarView.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public void m6477v() {
        BarView barView = this.mAutofillBarView;
        if (barView == null || barView.getVisibility() != 0) {
            return;
        }
        C0861ab.m5530b("AutoFillBar", "Hiding PasswordKeeperBar");
        this.mAutofillBarView.setVisibility(8);
    }

    @Override // com.blackberry.inputmethod.keyboard.SimplifiedKeyboardView.InterfaceC0949a
    /* JADX INFO: renamed from: a */
    public void mo6374a(Key key) {
        if (this.f5173g == null) {
            return;
        }
        if (key.m6232c() == -35) {
            this.f5173g.postDelayed(this.f5177k, 750L);
        } else {
            this.f5173g.removeCallbacks(this.f5177k);
        }
    }

    @Override // com.blackberry.inputmethod.keyboard.SimplifiedKeyboardView.InterfaceC0949a
    /* JADX INFO: renamed from: a */
    public void mo6375a(Key key, boolean z) {
        Handler handler = this.f5173g;
        if (handler == null) {
            return;
        }
        handler.removeCallbacks(this.f5177k);
        if (this.f5172f == null) {
            Log.e("AutoFillBar", "Shouldn't be getting key events without service!");
        } else if (z) {
            try {
                int iM6232c = key.m6232c();
                if (iM6232c == -44) {
                    m6477v();
                    this.f5181o.mo4796s();
                } else if (iM6232c != -38) {
                    switch (iM6232c) {
                        case -36:
                            m6479x();
                            break;
                        case -35:
                            m6478w();
                            break;
                        default:
                            Log.w("AutoFillBar", "Unexpected key code");
                            break;
                    }
                } else if (m6488g()) {
                    this.f5172f.mo3615b();
                } else {
                    this.f5172f.mo3616c();
                }
            } catch (RemoteException e) {
                Log.e("AutoFillBar", "RemoteException: " + e);
            } catch (RuntimeException e2) {
                Log.e("AutoFillBar", "RuntimeException: " + e2);
            }
        }
        this.f5176j = false;
    }

    /* JADX INFO: renamed from: w */
    private void m6478w() throws RemoteException {
        if (this.f5172f == null) {
            return;
        }
        if (this.f5182p == AutoFillIntegrator.a.STATE_RECORD || this.f5182p == AutoFillIntegrator.a.STATE_LOCKED) {
            if (!this.f5176j) {
                this.f5172f.mo3611a();
            }
        } else {
            this.f5172f.mo3617d();
        }
        this.f5176j = false;
    }

    @SuppressLint({"ShowToast"})
    /* JADX INFO: renamed from: x */
    private void m6479x() throws RemoteException {
        if (this.f5172f == null) {
            return;
        }
        if (this.f5165B) {
            if (this.f5166C == null) {
                this.f5166C = Toast.makeText(this.f5169c, R.string.password_keeper_add_disabled_for_work_application, 0);
            }
            this.f5166C.show();
            return;
        }
        EditorInfo editorInfo = this.f5179m;
        String strMo4076aD = (editorInfo == null || !C0902v.m5774g(editorInfo.inputType)) ? null : this.f5180n.mo4076aD();
        if (strMo4076aD != null && !m6458a(strMo4076aD)) {
            this.f5172f.mo3613a(new String[]{strMo4076aD}, new EditorInfo[]{this.f5179m});
        } else {
            this.f5172f.mo3613a(null, null);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m6458a(String str) {
        return str.matches("^(\\*+)$") || str.matches("^(•+)$");
    }

    /* JADX INFO: renamed from: y */
    private KeyboardLayoutSet m6480y() {
        KeyboardLayoutSet.a aVar = new KeyboardLayoutSet.a(this.f5169c, null);
        aVar.m6746a(C0859a.m5499a(Locale.ENGLISH.toString(), "password_keeper"));
        Resources resources = this.f5169c.getResources();
        aVar.m6745a(ResourceUtils.m5585a(resources), resources.getDimensionPixelSize(R.dimen.config_suggestions_strip_height));
        aVar.m6748a();
        return aVar.m6751b();
    }

    /* JADX INFO: renamed from: z */
    private void m6481z() {
        Handler handler = this.f5173g;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: com.blackberry.inputmethod.keyboard.autofillintegration.a.a.5
            @Override // java.lang.Runnable
            public void run() {
                if (BinderC0955a.this.mAutofillBarView != null) {
                    BinderC0955a.this.mAutofillBarView.setFillLabel(BinderC0955a.this.f5185s);
                    BinderC0955a.this.mAutofillBarView.invalidate();
                }
            }
        });
    }

    @Override // com.blackberry.p049c.InterfaceC0591a
    /* JADX INFO: renamed from: a */
    public void mo3607a(String str, String str2) {
        C0861ab.m5530b("AutoFillBar", "updateState");
        try {
            this.f5182p = AutoFillIntegrator.a.valueOf(str);
        } catch (IllegalArgumentException e) {
            Log.e("AutoFillBar", "Could not convert " + str + " to icon state, threw: " + e);
            this.f5182p = AutoFillIntegrator.a.STATE_LOCKED;
        }
        this.f5185s = str2;
        m6481z();
    }

    @Override // com.blackberry.p049c.InterfaceC0591a
    /* JADX INFO: renamed from: a */
    public void mo3608a(boolean z) {
        this.f5183q = z;
        boolean z2 = this.f5184r != m6449A();
        this.f5184r = m6449A();
        m6465c(z2);
    }

    @Override // com.blackberry.p049c.InterfaceC0591a
    /* JADX INFO: renamed from: m */
    public void mo3609m() {
        C0861ab.m5530b("AutoFillBar", "showUi");
        BarView barView = this.mAutofillBarView;
        if (barView == null || barView.isShown() || this.f5173g == null) {
            return;
        }
        if (!((View) this.mAutofillBarView.getParent()).isShown()) {
            ((InputMethodManager) this.f5169c.getSystemService("input_method")).showSoftInputFromInputMethod(this.f5164A, 0);
        }
        this.f5173g.post(new Runnable() { // from class: com.blackberry.inputmethod.keyboard.autofillintegration.a.a.6
            @Override // java.lang.Runnable
            public void run() {
                BinderC0955a.this.m6476u();
                BinderC0955a.this.mAutofillBarView.invalidate();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m6462b(boolean z) {
        m6490n();
        if (z) {
            if (this.mAutofillBarView.getVisibility() == 0) {
                this.f5181o.mo4795r();
            } else {
                this.f5181o.mo4796s();
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public void m6490n() {
        EditorInfo editorInfo;
        String str;
        if (Log.isLoggable("AutoFillBar", 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("updateVisibility, mFormFillEnabled=");
            sb.append(this.f5183q);
            if (this.f5179m == null) {
                str = ", no editor info";
            } else {
                str = ", isVisibleOrMaskedPasswordInputType=" + C0902v.m5774g(this.f5179m.inputType) + ", packageName=" + this.f5179m.packageName;
            }
            sb.append(str);
            Log.d("AutoFillBar", sb.toString());
        }
        if (this.f5183q && this.f5184r && (editorInfo = this.f5179m) != null && (C0902v.m5774g(editorInfo.inputType) || (this.f5179m.fieldId == this.f5188v && this.f5179m.packageName != null && this.f5179m.packageName.equals(this.f5189w)))) {
            m6476u();
        } else {
            m6477v();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m6465c(final boolean z) {
        Handler handler = this.f5173g;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: com.blackberry.inputmethod.keyboard.autofillintegration.a.a.7
            @Override // java.lang.Runnable
            public void run() {
                BinderC0955a.this.m6462b(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"PackageManagerGetSignatures"})
    /* JADX INFO: renamed from: b */
    public boolean m6463b(String str) {
        try {
            Signature[] signatureArr = this.f5169c.getPackageManager().getPackageInfo(str, 64).signatures;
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
    public void m6483a(EditorInfo editorInfo, boolean z) {
        String str;
        Handler handler = this.f5173g;
        if (handler == null) {
            return;
        }
        handler.removeCallbacks(this.f5174h);
        this.f5179m = editorInfo;
        this.f5165B = z;
        BarView barView = this.mAutofillBarView;
        if (barView != null) {
            barView.setAddEnabled(!z);
        }
        if (this.f5178l) {
            this.f5184r = m6449A();
            m6462b(true);
        } else if (this.f5190x) {
            this.f5184r = false;
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (this.f5187u + 60000 > jUptimeMillis) {
                C0861ab.m5530b("AutoFillBar", "Suppressed reconnect too soon after last attempt.");
            } else {
                C0861ab.m5530b("AutoFillBar", "connecting using intent action " + this.f5191y);
                Intent intent = new Intent();
                String str2 = this.f5191y;
                if (str2 != null) {
                    intent.setAction(str2);
                }
                intent.setComponent(f5162a);
                this.f5187u = jUptimeMillis;
                if (this.f5169c.bindService(intent, this.f5168E, 1)) {
                    this.f5178l = true;
                    C0861ab.m5530b("AutoFillBar", "Binding.");
                } else {
                    Log.e("AutoFillBar", "Couldn't bind service!");
                }
            }
        }
        if (Log.isLoggable("AutoFillBar", 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("onInputStarted, mFormFillEnabled=");
            sb.append(this.f5183q);
            if (this.f5179m == null) {
                str = ", no editor info";
            } else {
                str = ", isVisibleOrMaskedPasswordInputType=" + C0902v.m5774g(this.f5179m.inputType) + ", packageName=" + this.f5179m.packageName + ", mFormFillAllowed=" + this.f5184r;
            }
            sb.append(str);
            Log.d("AutoFillBar", sb.toString());
        }
    }

    /* JADX INFO: renamed from: A */
    private boolean m6449A() {
        InterfaceC0592b interfaceC0592b;
        EditorInfo editorInfo;
        if (!this.f5183q || (interfaceC0592b = this.f5172f) == null || (editorInfo = this.f5179m) == null) {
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
    public boolean m6491o() {
        this.f5184r = m6449A();
        return this.f5184r;
    }

    /* JADX INFO: renamed from: p */
    public void m6492p() {
        Handler handler = this.f5173g;
        if (handler == null) {
            return;
        }
        handler.removeCallbacks(this.f5177k);
        this.f5173g.removeCallbacks(this.f5174h);
        this.f5173g.postDelayed(this.f5174h, 60000L);
        this.f5179m = null;
        this.f5184r = false;
        this.f5165B = false;
        m6490n();
        C0956b c0956b = this.f5167D;
        if (c0956b != null) {
            c0956b.m6500b();
            if (this.f5167D.m6499a()) {
                this.f5167D = null;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public void m6493q() {
        Handler handler = this.f5173g;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        m6450B();
        BroadcastReceiver broadcastReceiver = this.f5192z;
        if (broadcastReceiver != null) {
            this.f5169c.unregisterReceiver(broadcastReceiver);
            this.f5192z = null;
        }
        this.f5187u = 0L;
        this.f5180n = null;
        this.mAutofillBarView = null;
        this.f5181o = null;
        this.f5169c = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public void m6450B() {
        C0861ab.m5530b("AutoFillBar", "disconnecting");
        this.f5183q = false;
        if (this.f5178l) {
            this.f5169c.unbindService(this.f5168E);
            this.f5178l = false;
            this.f5172f = null;
            this.f5182p = AutoFillIntegrator.a.STATE_NONE;
            this.f5185s = null;
        }
        m6477v();
    }

    @Override // com.blackberry.inputmethod.keyboard.autofillintegration.BarView.InterfaceC0953a
    /* JADX INFO: renamed from: a */
    public void mo6422a(View view, int i) {
        if (this.f5172f != null) {
            boolean zIsShown = this.mAutofillBarView.isShown();
            if (Log.isLoggable("AutoFillBar", 3)) {
                Log.d("AutoFillBar", "viewVisibilityChanged(" + view + ", " + i + "), viewShowing=" + zIsShown + ", last reported shown=" + this.f5186t);
            }
            try {
                if (zIsShown != this.f5186t) {
                    if (zIsShown) {
                        C0861ab.m5530b("AutoFillBar", "calling uiShown()");
                        this.f5172f.mo3618e();
                        if (this.f5167D != null) {
                            this.f5167D.m6498a(this.mAutofillBarView);
                        }
                    } else {
                        C0861ab.m5530b("AutoFillBar", "calling uiHidden()");
                        this.f5172f.mo3619f();
                        if (this.f5167D != null) {
                            this.f5167D.m6500b();
                        }
                    }
                    this.f5186t = zIsShown;
                }
            } catch (RemoteException e) {
                StringBuilder sb = new StringBuilder();
                sb.append("Exception informing PasswordKeeper of UI ");
                sb.append(zIsShown ? "shown" : "hidden");
                sb.append(": ");
                sb.append(e);
                Log.e("AutoFillBar", sb.toString());
                this.f5186t = false;
            } catch (RuntimeException e2) {
                Log.e("AutoFillBar", "RuntimeException: " + e2);
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public String m6494r() {
        StringBuilder sb = new StringBuilder("Current PasswordKeeperBar state:");
        if (this.f5179m == null) {
            sb.append("\n mEditorInfo=null");
        } else {
            sb.append("\n mEditorInfo.inputType=");
            sb.append(this.f5179m.inputType);
            sb.append("\n mEditorInfo.packageName=");
            sb.append(this.f5179m.packageName);
        }
        sb.append("\n service available=");
        sb.append(this.f5190x);
        sb.append("\n service connected=");
        sb.append(this.f5172f != null);
        sb.append("\n mFormFillEnabled=");
        sb.append(this.f5183q);
        sb.append("\n mIconState=");
        sb.append(this.f5182p.name());
        sb.append("\n mRecordName=");
        sb.append(this.f5185s);
        sb.append("\n view visibility=");
        sb.append(this.mAutofillBarView.getVisibility());
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public void m6451C() {
        try {
            ServiceInfo serviceInfo = this.f5169c.getPackageManager().getServiceInfo(f5162a, 0);
            this.f5190x = serviceInfo != null && serviceInfo.enabled;
        } catch (PackageManager.NameNotFoundException unused) {
            C0861ab.m5530b("AutoFillBar", "PasswordKeeper ImeService not found.");
            this.f5190x = false;
        }
        if (this.f5190x) {
            this.f5187u = 0L;
            this.f5191y = null;
            for (String str : f5161F) {
                for (ResolveInfo resolveInfo : this.f5169c.getPackageManager().queryIntentServices(new Intent(str), 0)) {
                    if (Log.isLoggable("AutoFillBar", 3)) {
                        Log.d("AutoFillBar", "Found ResolveInfo for action " + str + ", ResolveInfo: " + resolveInfo + ", ServiceInfo: " + resolveInfo.serviceInfo);
                    }
                    if (resolveInfo.serviceInfo != null && f5162a.equals(new ComponentName(resolveInfo.serviceInfo.packageName, resolveInfo.serviceInfo.name))) {
                        this.f5191y = str;
                        return;
                    }
                    Log.w("AutoFillBar", "Unexpected handler for " + str + ": " + resolveInfo);
                }
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public void m6495s() {
        if (this.f5169c != null) {
            C0956b c0956b = this.f5167D;
            if (c0956b != null) {
                c0956b.m6500b();
            }
            this.f5167D = new C0956b(this.f5169c);
        }
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    /* JADX INFO: renamed from: h */
    public void mo6436h() {
        if (mo6439k()) {
            this.f5171e.m6167b().m6111a(C0933a.a.INPUT_BOARD_PASSWORD_KEEPER_BUTTON_HIDDEN_COUNT);
        }
        m6477v();
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    /* JADX INFO: renamed from: i */
    public void mo6437i() {
        if (!mo6439k()) {
            this.f5171e.m6167b().m6111a(C0933a.a.INPUT_BOARD_PASSWORD_KEEPER_BUTTON_INVOKED_COUNT);
        }
        m6476u();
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
        return this.f5184r;
    }
}
