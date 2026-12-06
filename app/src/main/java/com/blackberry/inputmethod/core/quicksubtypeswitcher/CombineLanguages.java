package com.blackberry.inputmethod.core.quicksubtypeswitcher;

import android.R;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.inputmethod.InputMethodSubtype;
import android.widget.FrameLayout;
import com.blackberry.inputmethod.core.RichInputMethodManager;
import com.blackberry.inputmethod.core.multilanguageinput.C0708c;
import com.blackberry.inputmethod.core.multilanguageinput.C0710e;
import com.blackberry.inputmethod.core.multilanguageinput.SubtypeWizard;

/* JADX INFO: loaded from: classes.dex */
public class CombineLanguages extends Activity implements SubtypeWizard.InterfaceC0705a {

    /* JADX INFO: renamed from: a */
    private static final String f3756a = "com.blackberry.inputmethod.core.quicksubtypeswitcher.CombineLanguages";

    /* JADX INFO: renamed from: b */
    private String mLocales = "";

    /* JADX INFO: renamed from: c */
    private boolean f3758c = false;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(new FrameLayout(this), new FrameLayout.LayoutParams(-1, -1));
        if (bundle == null) {
            SubtypeWizard subtypeWizard = new SubtypeWizard();
            Bundle bundleExtra = getIntent().getBundleExtra("fragment_args");
            this.mLocales = bundleExtra.getString("locales");
            subtypeWizard.setArguments(bundleExtra);
            getFragmentManager().beginTransaction().add(R.id.content, subtypeWizard).commit();
        }
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Intent intent2 = new Intent();
        intent2.putExtra("fragment_res", this.mLocales);
        setResult(-1, intent2);
        finish();
    }

    @Override // android.app.Activity
    protected void onUserLeaveHint() {
        super.onUserLeaveHint();
        if (this.f3758c) {
            return;
        }
        setResult(0, null);
        finish();
    }

    @Override // com.blackberry.inputmethod.core.multilanguageinput.SubtypeWizard.InterfaceC0705a
    /* JADX INFO: renamed from: a */
    public void mo4722a(String str) {
        C0710e c0710eM4741a = C0708c.m4741a(str);
        if (c0710eM4741a == null || QuickSubtypeSwitchHandler.getEnabledInputMethodSubtypeList().contains(c0710eM4741a.m4756d())) {
            setResult(0, null);
            finish();
        } else {
            if (!this.mLocales.equals(str)) {
                Log.d(f3756a, "User chose a different combination");
            }
            this.mLocales = str;
            m4840a(c0710eM4741a);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m4840a(C0710e c0710e) {
        InputMethodSubtype inputMethodSubtypeM4756d = c0710e.m4756d();
        boolean z = false;
        for (InputMethodSubtype inputMethodSubtype : RichInputMethodManager.getInstance().getAdditionalSubtypes(this)) {
            if (inputMethodSubtype.equals(inputMethodSubtypeM4756d)) {
                z = true;
                break;
            }
        }
        if (!z) {
            C0708c.m4749a(PreferenceManager.getDefaultSharedPreferences(this), c0710e);
            RichInputMethodManager.getInstance().setAdditionalInputMethodSubtypes(RichInputMethodManager.getInstance().getAdditionalSubtypes(this));
        }
        Intent intent = new Intent();
        intent.putExtra("fragment_res", this.mLocales);
        setResult(-1, intent);
        C0708c.m4739a((Activity) this).show();
        this.f3758c = true;
    }
}
