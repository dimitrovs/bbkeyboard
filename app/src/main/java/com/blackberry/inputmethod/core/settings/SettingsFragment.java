package com.blackberry.inputmethod.core.settings;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.preference.Preference;
import android.preference.PreferenceScreen;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import com.android.inputmethodcommon.InputMethodSettingsFragment;
import com.blackberry.inputmethod.annotations.UsedForTelemetry;
import com.blackberry.inputmethod.core.utils.ApplicationUtils;
import com.blackberry.inputmethod.core.utils.C0863ad;
import com.blackberry.inputmethod.core.utils.C0898r;
import com.blackberry.inputmethod.keyboard.KeyboardSwitcher;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.keyboard.R;

/* JADX INFO: loaded from: classes.dex */
@UsedForTelemetry
public final class SettingsFragment extends InputMethodSettingsFragment {
    @Override // com.android.inputmethodcommon.InputMethodSettingsFragment, android.preference.PreferenceFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(true);
        setInputMethodSettingsCategoryTitle(R.string.language_selection_title);
        setSubtypeEnablerTitle(R.string.select_language);
        m4937b();
        m4938c();
    }

    /* JADX INFO: renamed from: b */
    private void m4937b() {
        addPreferencesFromResource(R.xml.prefs);
        PreferenceScreen preferenceScreen = getPreferenceScreen();
        preferenceScreen.setTitle(ApplicationUtils.getActivityTitleResId(getActivity(), SettingsActivity.class));
        if (Settings.SHOW_MULTILINGUAL_SETTINGS) {
            return;
        }
        preferenceScreen.removePreference(findPreference("screen_multilingual"));
    }

    /* JADX INFO: renamed from: c */
    private void m4938c() {
        boolean z = C0863ad.m5540a() && C0863ad.m5547c() && !Settings.m4975W(getPreferenceManager().getSharedPreferences(), getActivity().getResources());
        Preference preferenceFindPreference = findPreference("screen_CKB_gesture");
        if (!z) {
            if (preferenceFindPreference != null) {
                getPreferenceScreen().removePreference(preferenceFindPreference);
            }
        } else if (z && preferenceFindPreference == null) {
            setPreferenceScreen(null);
            m4937b();
        }
    }

    @Override // android.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        if (C0898r.m5753a()) {
            menu.add(0, 2, 2, R.string.help_and_feedback);
        }
        int iM5754b = C0898r.m5754b();
        if (iM5754b != 0) {
            menu.add(0, 1, 1, iM5754b);
        }
    }

    @Override // android.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        Intent intentM5755b;
        Activity activity = getActivity();
        if (android.provider.Settings.Secure.getInt(activity.getContentResolver(), "user_setup_complete", 0) == 0) {
            return true;
        }
        int itemId = menuItem.getItemId();
        if (itemId == 2) {
            C0898r.m5752a(activity);
            return true;
        }
        if (itemId == 1 && (intentM5755b = C0898r.m5755b(activity)) != null) {
            startActivity(intentM5755b);
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // android.preference.PreferenceFragment, android.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        C0940h.m6148a(this);
        m4939a();
    }

    @Override // com.android.inputmethodcommon.InputMethodSettingsFragment, android.app.Fragment
    public void onResume() {
        super.onResume();
        getActivity().getActionBar().setTitle(R.string.english_ime_settings);
        C0940h.m6151b(this);
        m4939a();
        m4938c();
    }

    /* JADX INFO: renamed from: a */
    public void m4939a() {
        KeyboardSwitcher.getInstance().m6817aj();
    }
}
