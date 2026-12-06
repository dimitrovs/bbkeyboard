package com.android.inputmethodcommon;

import android.app.Activity;
import android.os.Bundle;
import android.preference.PreferenceFragment;

/* JADX INFO: renamed from: com.android.a.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class InputMethodSettingsFragment extends PreferenceFragment {

    /* JADX INFO: renamed from: a */
    private final InputMethodSettingsImpl f2873a = new InputMethodSettingsImpl();

    @Override // android.preference.PreferenceFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Activity activity = getActivity();
        setPreferenceScreen(getPreferenceManager().createPreferenceScreen(activity));
        this.f2873a.m3580a(activity, getPreferenceScreen());
    }

    /* JADX INFO: renamed from: a */
    public void setInputMethodSettingsCategoryTitle(int i) {
        this.f2873a.m3579a(i);
    }

    /* JADX INFO: renamed from: b */
    public void setSubtypeEnablerTitle(int i) {
        this.f2873a.m3581b(i);
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        this.f2873a.m3578a();
    }
}
