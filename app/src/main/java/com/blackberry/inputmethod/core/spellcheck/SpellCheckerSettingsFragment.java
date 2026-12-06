package com.blackberry.inputmethod.core.spellcheck;

import android.os.Bundle;
import android.preference.PreferenceFragment;
import android.preference.PreferenceScreen;
import android.preference.SwitchPreference;
import com.blackberry.inputmethod.core.permissions.C0721c;
import com.blackberry.inputmethod.core.settings.TwoStatePreferenceHelper;
import com.blackberry.inputmethod.core.utils.ApplicationUtils;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.spellcheck.e */
/* JADX INFO: loaded from: classes.dex */
public final class SpellCheckerSettingsFragment extends PreferenceFragment {
    @Override // android.preference.PreferenceFragment, android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        addPreferencesFromResource(R.xml.spell_checker_settings);
        PreferenceScreen preferenceScreen = getPreferenceScreen();
        preferenceScreen.setTitle(ApplicationUtils.getActivityTitleResId(getActivity(), SpellCheckerSettingsActivity.class));
        TwoStatePreferenceHelper.m5216a(preferenceScreen);
        ((SwitchPreference) findPreference("pref_spellcheck_use_contacts")).setChecked(C0721c.m4832b(getActivity(), "android.permission.READ_CONTACTS") && getPreferenceManager().getSharedPreferences().getBoolean("pref_spellcheck_use_contacts", true));
    }
}
