package com.blackberry.inputmethod.core.settings;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.blackberry.inputmethod.core.enterprise.C0688a;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.keyboard.R;

/* JADX INFO: loaded from: classes.dex */
public class WordListSettingsFragment extends SubScreenFragment {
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
        boolean zM4625d;
        super.onCreate(bundle);
        addPreferencesFromResource(R.xml.prefs_screen_word_list);
        try {
            zM4625d = C0688a.m4625d(getActivity().getApplicationContext());
        } catch (Exception e) {
            C0861ab.m5531b("WordListSettings", e, "Error checking HA status");
            zM4625d = false;
        }
        if (zM4625d) {
            return;
        }
        m4946a("work_edit_learned_words");
        m4946a("unify_learned_words");
    }

    @Override // com.blackberry.inputmethod.core.settings.SubScreenFragment, android.app.Fragment
    public void onResume() {
        super.onResume();
        getActivity().getActionBar().setTitle(R.string.user_dict_settings_learned_words_title);
    }
}
