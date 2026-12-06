package com.blackberry.inputmethod.core.spellcheck;

import android.content.Intent;
import android.os.Bundle;
import android.preference.PreferenceActivity;
import com.blackberry.inputmethod.core.utils.FragmentUtils;

/* JADX INFO: loaded from: classes.dex */
public final class SpellCheckerSettingsActivity extends PreferenceActivity {

    /* JADX INFO: renamed from: a */
    private static final String f4224a = SpellCheckerSettingsFragment.class.getName();

    @Override // android.preference.PreferenceActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // android.app.Activity
    public Intent getIntent() {
        Intent intent = new Intent(super.getIntent());
        intent.putExtra(":android:show_fragment", f4224a);
        intent.putExtra(":android:no_headers", true);
        return intent;
    }

    @Override // android.preference.PreferenceActivity
    public boolean isValidFragment(String str) {
        return FragmentUtils.isValidFragment(str);
    }
}
