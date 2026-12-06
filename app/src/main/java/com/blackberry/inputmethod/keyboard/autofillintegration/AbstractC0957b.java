package com.blackberry.inputmethod.keyboard.autofillintegration;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.WindowManager;
import com.blackberry.keyboard.R;
import com.blackberry.widget.p068b.C1162a;
import com.blackberry.widget.p068b.InterfaceC1166e;
import com.blackberry.widget.p068b.ViewOnKeyListenerC1164c;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.autofillintegration.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0957b implements InterfaceC1166e {

    /* JADX INFO: renamed from: a */
    private static final String f5203a = "b";

    /* JADX INFO: renamed from: b */
    private final Context f5204b;

    /* JADX INFO: renamed from: c */
    private boolean f5205c;

    /* JADX INFO: renamed from: d */
    private ViewOnKeyListenerC1164c f5206d;

    /* JADX INFO: renamed from: e */
    private WindowManager f5207e;

    /* JADX INFO: renamed from: d */
    protected abstract String mo6496d();

    protected AbstractC0957b(Context context) {
        this.f5204b = context;
        this.f5205c = m6497a(context).getBoolean(mo6496d(), false);
    }

    /* JADX INFO: renamed from: a */
    public boolean m6499a() {
        return this.f5205c;
    }

    /* JADX INFO: renamed from: a */
    public void m6498a(View view) {
        if (this.f5206d != null) {
            return;
        }
        this.f5206d = new ViewOnKeyListenerC1164c(this.f5204b);
        C1162a c1162aM8158a = new C1162a.a(view).m8157a(this.f5204b.getString(R.string.hint_formfill)).m8158a();
        c1162aM8158a.m8155a(this);
        this.f5207e = (WindowManager) this.f5204b.getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2005, 8, -3);
        layoutParams.gravity = 17;
        layoutParams.horizontalWeight = 1.0f;
        this.f5207e.addView(this.f5206d, layoutParams);
        this.f5206d.m8173a(c1162aM8158a);
    }

    /* JADX INFO: renamed from: b */
    public void m6500b() {
        ViewOnKeyListenerC1164c viewOnKeyListenerC1164c = this.f5206d;
        if (viewOnKeyListenerC1164c != null) {
            viewOnKeyListenerC1164c.m8172a();
        }
    }

    @Override // com.blackberry.widget.p068b.InterfaceC1166e
    /* JADX INFO: renamed from: c */
    public void mo6501c() {
        ViewOnKeyListenerC1164c viewOnKeyListenerC1164c = this.f5206d;
        if (viewOnKeyListenerC1164c != null) {
            this.f5207e.removeView(viewOnKeyListenerC1164c);
            this.f5206d = null;
            this.f5207e = null;
        }
        if (this.f5205c) {
            return;
        }
        m6497a(this.f5204b).edit().putBoolean(mo6496d(), true).apply();
        this.f5205c = true;
    }

    /* JADX INFO: renamed from: a */
    private static SharedPreferences m6497a(Context context) {
        return context.getSharedPreferences("shared_pref", 0);
    }
}
