package com.blackberry.inputmethod.core.settings;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.preference.ListPreference;
import android.preference.Preference;
import android.preference.TwoStatePreference;
import android.widget.Toast;
import com.blackberry.inputmethod.core.utils.C0900t;
import com.blackberry.inputmethod.core.utils.DialogUtils;
import com.blackberry.inputmethod.core.utils.SubtypeLocaleUtils;
import com.blackberry.inputmethod.voice.VoiceInput;
import com.blackberry.keyboard.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class VoiceInputSettingsFragment extends SubScreenFragment {

    /* JADX INFO: renamed from: a */
    CharSequence[] f3903a;

    /* JADX INFO: renamed from: b */
    CharSequence[] f3904b;

    /* JADX INFO: renamed from: c */
    SharedPreferences f3905c;

    /* JADX INFO: renamed from: d */
    TwoStatePreference f3906d;

    /* JADX INFO: renamed from: e */
    ListPreference f3907e;

    /* JADX INFO: renamed from: f */
    TwoStatePreference f3908f;

    /* JADX INFO: renamed from: g */
    Preference f3909g;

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
        addPreferencesFromResource(R.xml.prefs_screen_voice_input);
        this.f3905c = getPreferenceManager().getSharedPreferences();
        this.f3906d = (TwoStatePreference) findPreference("voice_input_use_input_language");
        this.f3907e = (ListPreference) findPreference("voice_input_language_list");
        this.f3908f = (TwoStatePreference) findPreference("voice_input_prefer_offline");
        this.f3909g = findPreference("voice_input_offline_management");
        if (C0900t.m5757a()) {
            m4951c();
            this.f3906d.setEnabled(false);
            this.f3907e.setEnabled(false);
            this.f3908f.setEnabled(false);
            this.f3909g.setEnabled(false);
            return;
        }
        this.f3906d.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.blackberry.inputmethod.core.settings.VoiceInputSettingsFragment.1
            @Override // android.preference.Preference.OnPreferenceChangeListener
            public boolean onPreferenceChange(Preference preference, Object obj) {
                VoiceInputSettingsFragment.this.f3907e.setEnabled(!((Boolean) obj).booleanValue());
                return true;
            }
        });
        this.f3907e.setEnabled(!Settings.m5025j(this.f3905c));
        if (bundle != null) {
            CharSequence[] charSequenceArray = bundle.getCharSequenceArray("list_preference_key_entries");
            CharSequence[] charSequenceArray2 = bundle.getCharSequenceArray("list_preference_key_entry_values");
            if (charSequenceArray != null && charSequenceArray2 != null) {
                this.f3903a = charSequenceArray;
                this.f3904b = charSequenceArray2;
            }
        }
        m4950b();
        if (this.f3907e.isEnabled()) {
            ListPreference listPreference = this.f3907e;
            listPreference.setSummary(listPreference.getEntry());
            this.f3907e.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.blackberry.inputmethod.core.settings.VoiceInputSettingsFragment.2
                @Override // android.preference.Preference.OnPreferenceChangeListener
                public boolean onPreferenceChange(Preference preference, Object obj) {
                    preference.setSummary(SubtypeLocaleUtils.m5620b((String) obj));
                    return true;
                }
            });
        }
        this.f3908f.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.blackberry.inputmethod.core.settings.VoiceInputSettingsFragment.3
            @Override // android.preference.Preference.OnPreferenceChangeListener
            public boolean onPreferenceChange(Preference preference, Object obj) {
                VoiceInputSettingsFragment.this.f3909g.setEnabled(((Boolean) obj).booleanValue());
                return true;
            }
        });
        this.f3909g.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.blackberry.inputmethod.core.settings.VoiceInputSettingsFragment.4
            @Override // android.preference.Preference.OnPreferenceClickListener
            public boolean onPreferenceClick(Preference preference) {
                Intent intent = new Intent("android.intent.action.MAIN");
                intent.setComponent(VoiceInput.f6683a);
                try {
                    VoiceInputSettingsFragment.this.startActivity(intent);
                    return true;
                } catch (ActivityNotFoundException unused) {
                    Toast.makeText(VoiceInputSettingsFragment.this.getActivity(), R.string.voice_input_offline_speech_recognition_google_assistant_disabled, 0).show();
                    return true;
                }
            }
        });
        if (Build.VERSION.SDK_INT < 23) {
            m4946a("voice_input_prefer_offline");
            this.f3909g.setEnabled(true);
        } else {
            this.f3909g.setEnabled(Settings.m5027k(getPreferenceManager().getSharedPreferences()));
        }
    }

    /* JADX INFO: renamed from: b */
    private void m4950b() {
        CharSequence[] charSequenceArr = this.f3903a;
        if (charSequenceArr != null && this.f3904b != null) {
            this.f3907e.setEntries(charSequenceArr);
            this.f3907e.setEntryValues(this.f3904b);
        } else {
            Intent intent = new Intent("android.speech.action.GET_LANGUAGE_DETAILS");
            intent.setPackage("com.google.android.googlequicksearchbox");
            getActivity().sendOrderedBroadcast(intent, null, new BroadcastReceiver() { // from class: com.blackberry.inputmethod.core.settings.VoiceInputSettingsFragment.5
                @Override // android.content.BroadcastReceiver
                @SuppressLint({"NewApi"})
                public void onReceive(Context context, Intent intent2) {
                    SubtypeLocaleUtils.m5616a(VoiceInputSettingsFragment.this.getActivity());
                    ArrayList<String> stringArrayList = getResultExtras(true).getStringArrayList("android.speech.extra.SUPPORTED_LANGUAGES");
                    if (stringArrayList != null) {
                        CharSequence[] charSequenceArr2 = new CharSequence[stringArrayList.size()];
                        for (int i = 0; i < stringArrayList.size(); i++) {
                            charSequenceArr2[i] = SubtypeLocaleUtils.m5620b(stringArrayList.get(i));
                        }
                        CharSequence[] charSequenceArr3 = new CharSequence[stringArrayList.size()];
                        stringArrayList.toArray(charSequenceArr3);
                        VoiceInputSettingsFragment.this.f3907e.setEntries(charSequenceArr2);
                        VoiceInputSettingsFragment.this.f3907e.setEntryValues(charSequenceArr3);
                        VoiceInputSettingsFragment voiceInputSettingsFragment = VoiceInputSettingsFragment.this;
                        voiceInputSettingsFragment.f3903a = charSequenceArr2;
                        voiceInputSettingsFragment.f3904b = charSequenceArr3;
                        return;
                    }
                    VoiceInputSettingsFragment.this.f3907e.setEntries(new CharSequence[0]);
                    VoiceInputSettingsFragment.this.f3907e.setEntryValues(new CharSequence[0]);
                }
            }, null, -1, null, null);
        }
    }

    @Override // com.blackberry.inputmethod.core.settings.SubScreenFragment, android.app.Fragment
    public void onResume() {
        super.onResume();
        getActivity().getActionBar().setTitle(R.string.voice_input_settings_title);
        this.f3905c = getPreferenceManager().getSharedPreferences();
        this.f3907e.setEnabled(!Settings.m5025j(this.f3905c));
        if (Build.VERSION.SDK_INT < 23) {
            m4946a("voice_input_prefer_offline");
            this.f3909g.setEnabled(true);
        } else {
            this.f3909g.setEnabled(Settings.m5027k(this.f3905c));
        }
    }

    /* JADX INFO: renamed from: c */
    private void m4951c() {
        new AlertDialog.Builder(DialogUtils.getPlatformDialogThemeContext(getActivity())).setMessage(R.string.voice_input_not_support_in_china).setNegativeButton(R.string.user_dict_settings_add_dialog_confirm, new DialogInterface.OnClickListener() { // from class: com.blackberry.inputmethod.core.settings.VoiceInputSettingsFragment.6
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).create().show();
    }

    @Override // android.preference.PreferenceFragment, android.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putCharSequenceArray("list_preference_key_entries", this.f3903a);
        bundle.putCharSequenceArray("list_preference_key_entry_values", this.f3904b);
        super.onSaveInstanceState(bundle);
    }
}
