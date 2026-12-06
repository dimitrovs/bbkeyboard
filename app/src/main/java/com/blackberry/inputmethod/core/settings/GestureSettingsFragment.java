package com.blackberry.inputmethod.core.settings;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.Preference;
import android.preference.PreferenceCategory;
import android.preference.SwitchPreference;
import com.blackberry.inputmethod.core.SubtypeSwitcher;
import com.blackberry.inputmethod.core.utils.C0860aa;
import com.blackberry.inputmethod.core.utils.C0863ad;
import com.blackberry.inputmethod.core.utils.C0896p;
import com.blackberry.inputmethod.core.utils.C0900t;
import com.blackberry.inputmethod.llama.LlamaSettings;
import com.blackberry.keyboard.R;

/* JADX INFO: loaded from: classes.dex */
public final class GestureSettingsFragment extends SubScreenFragment {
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
        addPreferencesFromResource(R.xml.prefs_screen_gesture);
        if (!C0896p.m5750b()) {
            SubtypeSwitcher.m4242b(getActivity().getApplicationContext());
        }
        if (C0860aa.m5508a()) {
            m4924c();
            SwitchPreference switchPreference = (SwitchPreference) findPreference("type_by_swiping_vkb");
            SwitchPreference switchPreference2 = (SwitchPreference) findPreference("type_by_swiping_ckb");
            if (switchPreference != null) {
                switchPreference.setEnabled(false);
            }
            if (switchPreference2 != null) {
                switchPreference2.setEnabled(false);
            }
        }
        if ((C0863ad.m5540a() && C0863ad.m5547c()) ? false : true) {
            if (!C0863ad.m5540a()) {
                ((PreferenceCategory) findPreference("swipe_type_heading_vkb")).setTitle("");
            }
            m4946a("swipe_type_heading_ckb");
            m4946a("type_by_swiping_ckb");
            m4946a("swipe_gesture_ckb");
        }
        m4922b();
        LlamaSettings.disableSwipeSwitches(this, "type_by_swiping_vkb", "type_by_swiping_ckb");
    }

    /* JADX INFO: renamed from: a */
    private void m4921a(SwitchPreference switchPreference, SwitchPreference switchPreference2) {
        if (switchPreference == null || switchPreference.isChecked()) {
            return;
        }
        switchPreference2.setEnabled(false);
    }

    @Override // com.blackberry.inputmethod.core.settings.SubScreenFragment, android.app.Fragment
    public void onResume() {
        super.onResume();
        getActivity().getActionBar().setTitle(R.string.settings_screen_type_by_swiping);
    }

    /* JADX INFO: renamed from: b */
    private void m4923b(SwitchPreference switchPreference, final SwitchPreference switchPreference2) {
        if (switchPreference != null) {
            switchPreference.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.blackberry.inputmethod.core.settings.GestureSettingsFragment.1
                @Override // android.preference.Preference.OnPreferenceChangeListener
                public boolean onPreferenceChange(Preference preference, Object obj) {
                    switchPreference2.setEnabled(((Boolean) obj).booleanValue());
                    return true;
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    private void m4922b() {
        SwitchPreference switchPreference = (SwitchPreference) findPreference("type_by_swiping_vkb");
        SwitchPreference switchPreference2 = (SwitchPreference) findPreference("type_by_swiping_ckb");
        SwitchPreference switchPreference3 = (SwitchPreference) findPreference("swipe_gesture_vkb");
        SwitchPreference switchPreference4 = (SwitchPreference) findPreference("swipe_gesture_ckb");
        if (C0900t.m5758b() && switchPreference4 != null) {
            switchPreference4.setSummary(getResources().getString(R.string.swipe_gesture_summary_ckb_mercury));
        }
        m4921a(switchPreference, switchPreference3);
        m4921a(switchPreference2, switchPreference4);
        m4923b(switchPreference, switchPreference3);
        m4923b(switchPreference2, switchPreference4);
    }

    /* JADX INFO: renamed from: c */
    private void m4924c() {
        if (getActivity() != null) {
            AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
            builder.setCancelable(false);
            builder.setMessage(R.string.settings_screen_type_by_swiping_unavailable);
            builder.setPositiveButton(R.string.user_dict_settings_add_dialog_confirm, new DialogInterface.OnClickListener() { // from class: com.blackberry.inputmethod.core.settings.GestureSettingsFragment.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            });
            builder.create().show();
        }
    }
}
