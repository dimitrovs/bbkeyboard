package com.blackberry.inputmethod.core.userdictionary;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.preference.Preference;
import android.preference.PreferenceFragment;
import android.preference.PreferenceGroup;
import com.blackberry.inputmethod.annotations.UsedForTelemetry;
import com.blackberry.inputmethod.core.utils.C0860aa;
import com.blackberry.inputmethod.p051b.C0624a;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.keyboard.R;
import java.util.Iterator;
import java.util.Locale;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
@UsedForTelemetry
public class UserDictionaryList extends PreferenceFragment {
    @Override // android.preference.PreferenceFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Activity activity = getActivity();
        setPreferenceScreen(getPreferenceManager().createPreferenceScreen(activity));
        C0624a.m3825a();
        C0624a.m3831b().m3848a(activity, C0858h.m5457b(activity));
    }

    /* JADX INFO: renamed from: a */
    protected void createUserDictSettings(PreferenceGroup preferenceGroup) {
        Activity activity = getActivity();
        preferenceGroup.removeAll();
        TreeSet<String> treeSetM5456a = C0858h.m5456a(activity);
        if (treeSetM5456a.size() > 1) {
            treeSetM5456a.add("");
        }
        if (treeSetM5456a.isEmpty()) {
            preferenceGroup.addPreference(createUserDictionaryPreference((String) null));
            return;
        }
        Iterator<String> it = treeSetM5456a.iterator();
        while (it.hasNext()) {
            preferenceGroup.addPreference(createUserDictionaryPreference(it.next()));
        }
    }

    /* JADX INFO: renamed from: a */
    protected Preference createUserDictionaryPreference(String str) {
        Preference preference = new Preference(getActivity());
        Intent intent = new Intent("android.settings.USER_DICTIONARY_SETTINGS");
        if (str == null) {
            preference.setTitle(Locale.getDefault().getDisplayName());
        } else {
            if ("".equals(str)) {
                preference.setTitle(getString(R.string.user_dict_settings_all_languages));
            } else {
                preference.setTitle(C0860aa.m5507a(str).getDisplayName());
            }
            intent.putExtra("locale", str);
            preference.getExtras().putString("locale", str);
        }
        preference.getExtras().putBoolean("isWordSubstitution", m5410a());
        preference.setIntent(intent);
        preference.setFragment(ListFragmentC0856f.class.getName());
        return preference;
    }

    /* JADX INFO: renamed from: a */
    private boolean m5410a() {
        Intent intent = getActivity().getIntent();
        boolean booleanExtra = intent == null ? false : intent.getBooleanExtra("isWordSubstitution", false);
        Bundle arguments = getArguments();
        return booleanExtra | (arguments != null ? arguments.getBoolean("isWordSubstitution") : false);
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        C0940h.m6148a(this);
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        getActivity().getActionBar().setTitle(R.string.edit_word_substitutions);
        getActivity().getActionBar().setSubtitle((CharSequence) null);
        createUserDictSettings(getPreferenceScreen());
        C0940h.m6151b(this);
    }
}
