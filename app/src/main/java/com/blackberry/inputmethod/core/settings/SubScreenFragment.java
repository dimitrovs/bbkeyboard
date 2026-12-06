package com.blackberry.inputmethod.core.settings;

import android.app.Activity;
import android.app.backup.BackupManager;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Bundle;
import android.preference.ListPreference;
import android.preference.Preference;
import android.preference.PreferenceFragment;
import android.preference.PreferenceScreen;
import android.util.Log;
import com.blackberry.inputmethod.annotations.UsedForTelemetry;
import com.blackberry.inputmethod.p062h.C0940h;

/* JADX INFO: loaded from: classes.dex */
@UsedForTelemetry
abstract class SubScreenFragment extends PreferenceFragment implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: a */
    private SharedPreferences.OnSharedPreferenceChangeListener f3895a;

    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
    }

    SubScreenFragment() {
    }

    /* JADX INFO: renamed from: a */
    static void setPreferenceEnabled(String str, boolean z, PreferenceScreen preferenceScreen) {
        Preference preferenceFindPreference = preferenceScreen.findPreference(str);
        if (preferenceFindPreference != null) {
            preferenceFindPreference.setEnabled(z);
        }
    }

    /* JADX INFO: renamed from: a */
    static void m4942a(String str, PreferenceScreen preferenceScreen) {
        Preference preferenceFindPreference = preferenceScreen.findPreference(str);
        if (preferenceFindPreference != null) {
            preferenceScreen.removePreference(preferenceFindPreference);
        }
    }

    /* JADX INFO: renamed from: b */
    static void m4944b(String str, PreferenceScreen preferenceScreen) {
        ListPreference listPreference = (ListPreference) preferenceScreen.findPreference(str);
        if (listPreference == null) {
            return;
        }
        CharSequence[] entries = listPreference.getEntries();
        int iFindIndexOfValue = listPreference.findIndexOfValue(listPreference.getValue());
        listPreference.setSummary(iFindIndexOfValue < 0 ? null : entries[iFindIndexOfValue]);
    }

    /* JADX INFO: renamed from: a */
    final void setPreferenceEnabled(String str, boolean z) {
        setPreferenceEnabled(str, z, getPreferenceScreen());
    }

    /* JADX INFO: renamed from: a */
    final void m4946a(String str) {
        m4942a(str, getPreferenceScreen());
    }

    /* JADX INFO: renamed from: b */
    final void m4949b(String str) {
        m4944b(str, getPreferenceScreen());
    }

    /* JADX INFO: renamed from: a */
    final SharedPreferences getSharedPreferences() {
        return getPreferenceManager().getSharedPreferences();
    }

    @Override // android.preference.PreferenceFragment
    public void addPreferencesFromResource(int i) {
        super.addPreferencesFromResource(i);
        TwoStatePreferenceHelper.m5216a(getPreferenceScreen());
    }

    @Override // android.preference.PreferenceFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f3895a = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.blackberry.inputmethod.core.settings.SubScreenFragment.1
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                SubScreenFragment subScreenFragment = SubScreenFragment.this;
                Activity activity = subScreenFragment.getActivity();
                if (activity == null || subScreenFragment.getPreferenceScreen() == null) {
                    Log.w(subScreenFragment.getClass().getSimpleName(), "onSharedPreferenceChanged called before activity starts.");
                } else {
                    new BackupManager(activity).dataChanged();
                    subScreenFragment.onSharedPreferenceChanged(sharedPreferences, str);
                }
            }
        };
        getSharedPreferences().registerOnSharedPreferenceChangeListener(this.f3895a);
    }

    @Override // android.preference.PreferenceFragment, android.app.Fragment
    public void onDestroy() {
        getSharedPreferences().unregisterOnSharedPreferenceChangeListener(this.f3895a);
        super.onDestroy();
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        C0940h.m6148a(this);
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        C0940h.m6151b(this);
    }

    /* JADX INFO: renamed from: a */
    protected void m4947a(final String str, final int i, final int i2) {
        final SharedPreferences sharedPreferences = getSharedPreferences();
        final Resources resources = getResources();
        SeekBarDialogPreference seekBarDialogPreference = (SeekBarDialogPreference) findPreference(str);
        if (seekBarDialogPreference == null) {
            return;
        }
        seekBarDialogPreference.setInterface(new SeekBarDialogPreference.ValueProxy() { // from class: com.blackberry.inputmethod.core.settings.SubScreenFragment.2
            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: b */
            public void feedbackValue(int i3) {
            }

            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: a */
            public void writeValue(int i3, String str2) {
                sharedPreferences.edit().putInt(str2, i3).apply();
            }

            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: a */
            public void writeDefaultValue(String str2) {
                sharedPreferences.edit().remove(str2).apply();
            }

            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: b */
            public int mo4918b(String str2) {
                return sharedPreferences.getInt(str, resources.getInteger(i));
            }

            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: c */
            public int mo4920c(String str2) {
                return resources.getInteger(i);
            }

            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: a */
            public String getValueText(int i3) {
                return resources.getString(i2, Integer.valueOf(i3));
            }
        });
    }
}
