package com.blackberry.inputmethod.core.settings;

import android.content.SharedPreferences;
import android.content.res.Resources;
import android.media.AudioManager;
import android.os.Bundle;
import android.preference.ListPreference;
import com.blackberry.inputmethod.core.AudioAndHapticFeedbackManager;
import com.blackberry.keyboard.R;

/* JADX INFO: loaded from: classes.dex */
public final class PreferencesSettingsFragment extends SubScreenFragment {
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

    @Override // com.blackberry.inputmethod.core.settings.SubScreenFragment, android.preference.PreferenceFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        addPreferencesFromResource(R.xml.prefs_screen_preferences);
        Resources resources = getResources();
        AudioAndHapticFeedbackManager.init(getActivity());
        if (!AudioAndHapticFeedbackManager.getInstance().m4237b()) {
            m4946a("vibrate_on");
        }
        if (!AudioAndHapticFeedbackManager.getInstance().m4237b()) {
            m4946a("pref_vibration_duration_settings");
        }
        if (!Settings.m4991a(resources)) {
            m4946a("popup_on");
        }
        SharedPreferences sharedPreferences = getPreferenceManager().getSharedPreferences();
        if (!Settings.m4991a(resources)) {
            m4946a("pref_key_preview_popup_dismiss_delay");
        } else {
            ListPreference listPreference = (ListPreference) findPreference("pref_key_preview_popup_dismiss_delay");
            String string = Integer.toString(resources.getInteger(R.integer.config_key_preview_linger_timeout));
            listPreference.setEntries(new String[]{resources.getString(R.string.key_preview_popup_dismiss_no_delay), resources.getString(R.string.key_preview_popup_dismiss_default_delay)});
            listPreference.setEntryValues(new String[]{"0", string});
            if (listPreference.getValue() == null) {
                listPreference.setValue(string);
            }
            listPreference.setEnabled(Settings.m5021h(sharedPreferences, resources));
        }
        m4926c();
        m4927d();
        m4925b();
    }

    @Override // com.blackberry.inputmethod.core.settings.SubScreenFragment, android.app.Fragment
    public void onResume() {
        super.onResume();
        getActivity().getActionBar().setTitle(R.string.settings_screen_preferences);
        m4949b("pref_key_preview_popup_dismiss_delay");
    }

    @Override // com.blackberry.inputmethod.core.settings.SubScreenFragment, android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        Resources resources = getResources();
        if (str.equals("popup_on")) {
            setPreferenceEnabled("pref_key_preview_popup_dismiss_delay", Settings.m5021h(sharedPreferences, resources));
        }
        m4925b();
        m4949b("pref_key_preview_popup_dismiss_delay");
    }

    /* JADX INFO: renamed from: b */
    private void m4925b() {
        SharedPreferences sharedPreferencesA = getSharedPreferences();
        Resources resources = getResources();
        setPreferenceEnabled("pref_vibration_duration_settings", Settings.m4999b(sharedPreferencesA, resources));
        setPreferenceEnabled("pref_keypress_sound_volume", Settings.m4989a(sharedPreferencesA, resources));
    }

    /* JADX INFO: renamed from: c */
    private void m4926c() {
        SeekBarDialogPreference seekBarDialogPreference = (SeekBarDialogPreference) findPreference("pref_vibration_duration_settings");
        if (seekBarDialogPreference == null) {
            return;
        }
        final SharedPreferences sharedPreferencesA = getSharedPreferences();
        final Resources resources = getResources();
        seekBarDialogPreference.setInterface(new SeekBarDialogPreference.ValueProxy() { // from class: com.blackberry.inputmethod.core.settings.PreferencesSettingsFragment.1
            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: a */
            public void writeValue(int i, String str) {
                sharedPreferencesA.edit().putInt(str, i).apply();
            }

            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: a */
            public void writeDefaultValue(String str) {
                sharedPreferencesA.edit().remove(str).apply();
            }

            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: b */
            public int mo4918b(String str) {
                return Settings.m5031m(sharedPreferencesA, resources);
            }

            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: c */
            public int mo4920c(String str) {
                return Settings.m5002c(resources);
            }

            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: b */
            public void feedbackValue(int i) {
                AudioAndHapticFeedbackManager.getInstance().vibrate(i);
            }

            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: a */
            public String getValueText(int i) {
                return i < 0 ? resources.getString(R.string.settings_system_default) : resources.getString(R.string.abbreviation_unit_milliseconds, Integer.valueOf(i));
            }
        });
    }

    /* JADX INFO: renamed from: d */
    private void m4927d() {
        SeekBarDialogPreference seekBarDialogPreference = (SeekBarDialogPreference) findPreference("pref_keypress_sound_volume");
        if (seekBarDialogPreference == null) {
            return;
        }
        final SharedPreferences sharedPreferencesA = getSharedPreferences();
        final Resources resources = getResources();
        final AudioManager audioManager = (AudioManager) getActivity().getSystemService("audio");
        seekBarDialogPreference.setInterface(new SeekBarDialogPreference.ValueProxy() { // from class: com.blackberry.inputmethod.core.settings.PreferencesSettingsFragment.2
            /* JADX INFO: renamed from: a */
            private int m4928a(float f) {
                return (int) (f * 100.0f);
            }

            /* JADX INFO: renamed from: c */
            private float m4929c(int i) {
                return i / 100.0f;
            }

            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: a */
            public void writeValue(int i, String str) {
                sharedPreferencesA.edit().putFloat(str, m4929c(i)).apply();
            }

            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: a */
            public void writeDefaultValue(String str) {
                sharedPreferencesA.edit().remove(str).apply();
            }

            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: b */
            public int mo4918b(String str) {
                return m4928a(Settings.m5028l(sharedPreferencesA, resources));
            }

            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: c */
            public int mo4920c(String str) {
                return m4928a(Settings.readDefaultKeypressSoundVolume(resources));
            }

            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: a */
            public String getValueText(int i) {
                if (i < 0) {
                    return resources.getString(R.string.settings_system_default);
                }
                return Integer.toString(i);
            }

            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: b */
            public void feedbackValue(int i) {
                audioManager.playSoundEffect(5, m4929c(i));
            }
        });
    }
}
