package com.blackberry.inputmethod.tutorial;

import android.content.Context;
import android.content.Intent;
import com.blackberry.inputmethod.core.settings.SettingsActivity;
import com.blackberry.inputmethod.core.settings.SymbolCustomizationFragment;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.tutorial.d */
/* JADX INFO: loaded from: classes.dex */
public class C1096d {

    /* JADX INFO: renamed from: b */
    private static final String f6542b = SymbolCustomizationFragment.class.getName();

    /* JADX INFO: renamed from: a */
    private C1104l f6543a;

    /* JADX INFO: renamed from: c */
    private int f6544c = 0;

    public C1096d(Context context, C0940h c0940h) {
        Intent intent = new Intent(context.getApplicationContext(), (Class<?>) SettingsActivity.class);
        intent.addFlags(268435456);
        intent.addCategory("android.intent.category.DEFAULT");
        intent.putExtra("fragment", f6542b);
        intent.putExtra("titleResId", f6542b);
        this.f6543a = new C1104l(context, "customize_symbol_layout", R.string.tutorial_custom_symbols, 3, 777600000L, 604800000L, 1, 3, false, c0940h, intent, R.string.tutorial_settings_link);
    }

    /* JADX INFO: renamed from: a */
    public boolean m7748a() {
        return this.f6543a.m7819e();
    }

    /* JADX INFO: renamed from: a */
    public void m7747a(Context context, int i) {
        if (this.f6543a.m7819e() || !this.f6543a.m7818d()) {
            return;
        }
        int i2 = this.f6544c;
        if (i2 != 0 && i2 != i) {
            this.f6543a.m7807a(context);
        }
        this.f6544c = i;
    }

    /* JADX INFO: renamed from: b */
    public void m7749b() {
        this.f6543a.m7814c();
        this.f6544c = 0;
    }

    /* JADX INFO: renamed from: a */
    public void m7746a(Context context) {
        this.f6543a.m7812b(context);
    }
}
