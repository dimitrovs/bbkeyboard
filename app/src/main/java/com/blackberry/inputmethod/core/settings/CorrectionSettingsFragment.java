package com.blackberry.inputmethod.core.settings;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.preference.Preference;
import android.preference.SwitchPreference;
import android.text.Html;
import android.text.TextUtils;
import android.widget.Button;
import com.blackberry.inputmethod.core.C0732s;
import com.blackberry.inputmethod.core.permissions.C0719a;
import com.blackberry.inputmethod.core.permissions.C0721c;
import com.blackberry.inputmethod.core.userdictionary.C0858h;
import com.blackberry.inputmethod.core.userdictionary.ListFragmentC0856f;
import com.blackberry.inputmethod.core.userdictionary.UserDictionaryList;
import com.blackberry.inputmethod.core.utils.C0863ad;
import com.blackberry.keyboard.R;
import com.blackberry.nuanceshim.NuanceSDK;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
public final class CorrectionSettingsFragment extends SubScreenFragment implements C0719a.b {

    /* JADX INFO: renamed from: a */
    private SwitchPreference f3838a;

    /* JADX INFO: renamed from: b */
    private SwitchPreference f3839b;

    /* JADX INFO: renamed from: c */
    private C0719a f3840c;

    /* JADX INFO: renamed from: d */
    private NuanceSDK f3841d;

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
        addPreferencesFromResource(R.xml.prefs_screen_correction);
        PackageManager packageManager = getActivity().getPackageManager();
        this.f3841d = C0732s.m4875a();
        m4896c();
        Preference preferenceFindPreference = findPreference("edit_personal_dictionary");
        if (packageManager.resolveActivity(preferenceFindPreference.getIntent(), 65536) == null) {
            overwriteUserDictionaryPreference(preferenceFindPreference);
        }
        Preference preferenceFindPreference2 = findPreference("edit_word_substitutions");
        overwriteUserDictionaryPreference(preferenceFindPreference2);
        Intent intent = new Intent();
        intent.putExtra("isWordSubstitution", true);
        preferenceFindPreference2.setIntent(intent);
        preferenceFindPreference2.getExtras().putBoolean("isWordSubstitution", true);
        this.f3840c = new C0719a(getActivity(), this);
        this.f3838a = (SwitchPreference) findPreference("pref_key_use_personalized_dicts");
        this.f3839b = (SwitchPreference) findPreference("pref_key_use_contacts_dict");
        m4895b();
        boolean zM5009d = Settings.m5009d(getSharedPreferences(), getResources());
        SwitchPreference switchPreference = (SwitchPreference) findPreference("on_key_predictions");
        if (switchPreference != null) {
            switchPreference.setEnabled(!zM5009d);
        }
    }

    @Override // com.blackberry.inputmethod.core.settings.SubScreenFragment, android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        m4896c();
        if (TextUtils.equals(str, "pref_key_use_personalized_dicts")) {
            if (sharedPreferences.getBoolean(str, false)) {
                this.f3840c.m4819a("com.blackberry.pim.permission.READ_MESSAGES", getString(R.string.OOBL_read_messages_permission_rationale));
            }
        } else {
            if (TextUtils.equals(str, "pref_key_use_contacts_dict")) {
                if (!sharedPreferences.getBoolean(str, false)) {
                    this.f3841d.setContactsCategoryState(false);
                    return;
                } else {
                    this.f3841d.setContactsCategoryState(true);
                    this.f3840c.m4819a("android.permission.READ_CONTACTS", getString(R.string.contact_permission_rationale));
                    return;
                }
            }
            if (TextUtils.equals(str, "emoji_predictions")) {
                this.f3841d.setEmojiPredictionEnabled(sharedPreferences.getBoolean(str, false));
            }
        }
    }

    @Override // com.blackberry.inputmethod.core.permissions.C0719a.b
    /* JADX INFO: renamed from: a */
    public void mo3865a(String str, C0719a.c cVar) {
        if (cVar == C0719a.c.PERMISSION_BLOCKED) {
            if (TextUtils.equals(str, "com.blackberry.pim.permission.READ_MESSAGES")) {
                m4894a(str, getResources().getString(R.string.additional_permission_setting_path));
            } else if (TextUtils.equals(str, "android.permission.READ_CONTACTS")) {
                m4894a(str, getResources().getString(R.string.permission_setting_path));
            }
        }
        m4895b();
    }

    /* JADX INFO: renamed from: a */
    private void m4894a(String str, String str2) {
        final AlertDialog alertDialogCreate = new AlertDialog.Builder(getActivity()).setTitle(R.string.rationale_dialog_header).setMessage(Html.fromHtml(String.format(getResources().getString(R.string.permission_blocked_message), str, str2))).setPositiveButton(R.string.go_to_app_detail_settings, new DialogInterface.OnClickListener() { // from class: com.blackberry.inputmethod.core.settings.CorrectionSettingsFragment.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                C0721c.m4828a(CorrectionSettingsFragment.this.getActivity());
            }
        }).setNegativeButton(R.string.exit, new DialogInterface.OnClickListener() { // from class: com.blackberry.inputmethod.core.settings.CorrectionSettingsFragment.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
            }
        }).setIcon(R.mipmap.ic_launcher_round).setCancelable(false).create();
        alertDialogCreate.setCanceledOnTouchOutside(false);
        alertDialogCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.blackberry.inputmethod.core.settings.CorrectionSettingsFragment.3
            @Override // android.content.DialogInterface.OnShowListener
            public void onShow(DialogInterface dialogInterface) {
                alertDialogCreate.getButton(-2).clearFocus();
                Button button = alertDialogCreate.getButton(-1);
                button.setFocusable(true);
                button.setFocusableInTouchMode(true);
                button.requestFocus();
            }
        });
        alertDialogCreate.show();
    }

    /* JADX INFO: renamed from: b */
    private void m4895b() {
        boolean z = false;
        this.f3838a.setChecked(C0721c.m4832b(getActivity(), "com.blackberry.pim.permission.READ_MESSAGES") && getSharedPreferences().getBoolean("pref_key_use_personalized_dicts", true));
        SwitchPreference switchPreference = this.f3839b;
        if (C0721c.m4832b(getActivity(), "android.permission.READ_CONTACTS") && getSharedPreferences().getBoolean("pref_key_use_contacts_dict", true)) {
            z = true;
        }
        switchPreference.setChecked(z);
    }

    /* JADX INFO: renamed from: c */
    private void m4896c() {
        CorrectionPreference correctionPreference = (CorrectionPreference) findPreference("auto_correction");
        int iM4889a = correctionPreference.m4889a((CharSequence) "auto_correction_mode_VKB");
        boolean z = false;
        if (C0863ad.m5540a()) {
            int iM4889a2 = correctionPreference.m4889a((CharSequence) "auto_correction_mode_PKB");
            if (iM4889a == 0 && iM4889a2 == 0) {
                z = true;
            }
        } else {
            correctionPreference.m4890a("auto_correction_mode_PKB", false);
            if (iM4889a == 0) {
                z = true;
            }
        }
        setPreferenceEnabled("next_word_prediction", !z);
    }

    @Override // com.blackberry.inputmethod.core.settings.SubScreenFragment, android.app.Fragment
    public void onResume() {
        super.onResume();
        getActivity().getActionBar().setTitle(R.string.settings_screen_correction);
    }

    /* JADX INFO: renamed from: a */
    private void overwriteUserDictionaryPreference(Preference preference) {
        TreeSet<String> treeSetM5456a = C0858h.m5456a(getActivity());
        if (treeSetM5456a.size() <= 1) {
            preference.setFragment(ListFragmentC0856f.class.getName());
            if (treeSetM5456a.size() == 1) {
                preference.getExtras().putString("locale", (String) treeSetM5456a.toArray()[0]);
                return;
            }
            return;
        }
        preference.setFragment(UserDictionaryList.class.getName());
    }
}
