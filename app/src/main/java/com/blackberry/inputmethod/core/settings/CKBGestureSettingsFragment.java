package com.blackberry.inputmethod.core.settings;

import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Bundle;
import android.preference.Preference;
import android.preference.PreferenceManager;
import android.preference.SwitchPreference;
import com.blackberry.keyboard.R;

/* JADX INFO: loaded from: classes.dex */
public class CKBGestureSettingsFragment extends SubScreenFragment {
    @Override // com.blackberry.inputmethod.core.settings.SubScreenFragment, android.preference.PreferenceFragment
    public /* bridge */ /* synthetic */ void addPreferencesFromResource(int i) {
        super.addPreferencesFromResource(i);
    }

    @Override // com.blackberry.inputmethod.core.settings.SubScreenFragment, android.preference.PreferenceFragment, android.app.Fragment
    public /* bridge */ /* synthetic */ void onDestroy() {
        super.onDestroy();
    }

    @Override // com.blackberry.inputmethod.core.settings.SubScreenFragment, android.app.Fragment
    public /* bridge */ /* synthetic */ void onPause() {
        super.onPause();
    }

    @Override // com.blackberry.inputmethod.core.settings.SubScreenFragment, android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public /* bridge */ /* synthetic */ void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        super.onSharedPreferenceChanged(sharedPreferences, str);
    }

    @Override // com.blackberry.inputmethod.core.settings.SubScreenFragment, android.preference.PreferenceFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        addPreferencesFromResource(R.xml.prefs_screen_ckbgesture);
        m4881b();
    }

    @Override // com.blackberry.inputmethod.core.settings.SubScreenFragment, android.app.Fragment
    public void onResume() {
        super.onResume();
        getActivity().getActionBar().setTitle(R.string.settings_screen_CKB_gesture);
    }

    /* JADX INFO: renamed from: b */
    private void m4881b() {
        SwitchPreference switchPreference = (SwitchPreference) findPreference("swipe_down_ckb");
        SwitchPreference switchPreference2 = (SwitchPreference) findPreference("double_tap_ckb");
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(getActivity());
        Resources resources = getResources();
        if (switchPreference != null) {
            switchPreference.setChecked(Settings.m4974V(defaultSharedPreferences, resources));
        }
        if (switchPreference2 != null) {
            switchPreference2.setChecked(Settings.m4973U(defaultSharedPreferences, resources));
        }
        m4880a(switchPreference, "swipe_down_ckb");
        m4880a(switchPreference2, "double_tap_ckb");
    }

    /* JADX INFO: renamed from: a */
    private void m4880a(SwitchPreference switchPreference, final String str) {
        if (switchPreference != null) {
            switchPreference.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.blackberry.inputmethod.core.settings.CKBGestureSettingsFragment.1
                @Override // android.preference.Preference.OnPreferenceChangeListener
                public boolean onPreferenceChange(Preference preference, Object obj) {
                    Settings.m4984a(CKBGestureSettingsFragment.this.getSharedPreferences(), str, ((Boolean) obj).booleanValue());
                    return true;
                }
            });
        }
    }
}
