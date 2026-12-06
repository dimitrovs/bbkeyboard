package com.blackberry.inputmethod.core.quicksubtypeswitcher;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.IBinder;
import android.os.SystemClock;
import android.support.v4.content.LocalBroadcastManager;
import android.view.inputmethod.InputMethodSubtype;
import com.blackberry.inputmethod.core.BlackBerryIME;
import com.blackberry.inputmethod.core.EnumC0690f;
import com.blackberry.inputmethod.core.RichInputMethodManager;
import com.blackberry.inputmethod.core.SubtypeSwitcher;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.inputmethod.tutorial.C1101i;
import com.blackberry.inputmethod.tutorial.C1105m;
import com.blackberry.inputmethod.tutorial.C1114r;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.quicksubtypeswitcher.a */
/* JADX INFO: loaded from: classes.dex */
public class QuickSubtypeSwitchHandler extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    private final LocalBroadcastManager f3787a;

    /* JADX INFO: renamed from: b */
    private IBinder f3788b = null;

    /* JADX INFO: renamed from: c */
    private final BlackBerryIME.HandlerC0650c f3789c;

    /* JADX INFO: renamed from: d */
    private final C0940h f3790d;

    /* JADX INFO: renamed from: e */
    private long f3791e;

    /* JADX INFO: renamed from: f */
    private List<InputMethodSubtype> f3792f;

    /* JADX INFO: renamed from: g */
    private EnumC0690f f3793g;

    public QuickSubtypeSwitchHandler(Context context, BlackBerryIME.HandlerC0650c handlerC0650c, C0940h c0940h) {
        this.f3787a = LocalBroadcastManager.getInstance(context);
        this.f3789c = handlerC0650c;
        this.f3790d = c0940h;
    }

    /* JADX INFO: renamed from: a */
    public boolean m4861a(Context context, IBinder iBinder, EnumC0690f enumC0690f) {
        this.f3788b = iBinder;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.blackberry.quick.subtype.switch.result.receiver");
        this.f3787a.registerReceiver(this, intentFilter);
        Intent intent = new Intent();
        intent.setClass(context, SubtypeSwitcherDialog.class);
        intent.addFlags(813694976);
        context.startActivity(intent);
        this.f3790d.m6167b().m6133g(enumC0690f);
        this.f3791e = SystemClock.uptimeMillis();
        this.f3792f = getEnabledInputMethodSubtypeList();
        this.f3793g = enumC0690f;
        return true;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        InputMethodSubtype inputMethodSubtype;
        C1101i c1101iM7837k;
        if (intent.getAction().equals("com.blackberry.quick.subtype.switch.result.receiver")) {
            int intExtra = intent.getIntExtra("subtype.switcher.dialog.result", 0);
            InputMethodSubtype inputMethodSubtypeM4261j = SubtypeSwitcher.getInstance().m4261j();
            long jUptimeMillis = SystemClock.uptimeMillis() - this.f3791e;
            List<InputMethodSubtype> listM4860a = getEnabledInputMethodSubtypeList();
            if (this.f3788b == null || intExtra < 0) {
                if (intExtra == -2) {
                    this.f3789c.m4169b();
                }
                inputMethodSubtype = inputMethodSubtypeM4261j;
            } else {
                InputMethodSubtype inputMethodSubtype2 = listM4860a.get(intExtra);
                RichInputMethodManager.getInstance().setInputMethodAndSubtype(this.f3788b, inputMethodSubtype2);
                if (!inputMethodSubtype2.equals(inputMethodSubtypeM4261j)) {
                    if (this.f3793g == EnumC0690f.SOFTWARE) {
                        C1114r c1114rM7842p = C1105m.m7822a().m7842p(context);
                        if (c1114rM7842p != null) {
                            c1114rM7842p.m7897a(context);
                        }
                    } else if (this.f3793g == EnumC0690f.HARDWARE && (c1101iM7837k = C1105m.m7822a().m7837k(context)) != null) {
                        c1101iM7837k.m7772a(context);
                    }
                }
                inputMethodSubtype = inputMethodSubtype2;
            }
            this.f3790d.m6156a(intExtra, inputMethodSubtype, inputMethodSubtypeM4261j, new HashSet(this.f3792f), new HashSet(listM4860a), jUptimeMillis, this.f3793g);
        }
        this.f3787a.unregisterReceiver(this);
    }

    /* JADX INFO: renamed from: a */
    public static List<InputMethodSubtype> getEnabledInputMethodSubtypeList() {
        RichInputMethodManager richInputMethodManager = RichInputMethodManager.getInstance();
        return richInputMethodManager.getInputMethodManager().getEnabledInputMethodSubtypeList(richInputMethodManager.getInputMethodInfoOfThisIme(), true);
    }
}
