package com.blackberry.inputmethod.core.settings;

import android.app.ActionBar;
import android.app.Fragment;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceActivity;
import android.support.v4.content.LocalBroadcastManager;
import android.view.MenuItem;
import com.blackberry.inputmethod.core.multilanguageinput.SubtypeWizard;
import com.blackberry.inputmethod.core.userdictionary.UserDictionaryAddWordFragment;
import com.blackberry.inputmethod.core.utils.FragmentUtils;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.keyboard.R;
import com.blackberry.util.C1146b;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class SettingsActivity extends PreferenceActivity {

    /* JADX INFO: renamed from: a */
    private static final String DEFAULT_FRAGMENT = SettingsFragment.class.getName();

    /* JADX INFO: renamed from: b */
    private boolean mShowHomeAsUp;

    /* JADX INFO: renamed from: c */
    private ComponentName f3886c;

    /* JADX INFO: renamed from: d */
    private String f3887d;

    @Override // android.preference.PreferenceActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActionBar actionBar = getActionBar();
        if (actionBar != null) {
            this.mShowHomeAsUp = getIntent().getBooleanExtra("show_home_as_up", true);
            actionBar.setDisplayHomeAsUpEnabled(this.mShowHomeAsUp);
            actionBar.setHomeButtonEnabled(this.mShowHomeAsUp);
        }
        String stringExtra = getIntent().getStringExtra("fragment");
        int intExtra = getIntent().getIntExtra("titleResId", R.string.english_ime_settings);
        C0940h.m6146a(getApplicationContext());
        if (stringExtra != null && isValidFragment(stringExtra)) {
            startPreferencePanel(stringExtra, null, intExtra, null, null, 0);
        }
        m4936a();
    }

    @Override // android.preference.PreferenceActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (this.mShowHomeAsUp && menuItem.getItemId() == 16908332) {
            String str = this.f3887d;
            if (str != null && str.equals(this.f3886c.getClassName().toString())) {
                return super.onOptionsItemSelected(menuItem);
            }
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // android.app.Activity
    public Intent getIntent() {
        Intent intent = super.getIntent();
        if (intent.getStringExtra(":android:show_fragment") == null) {
            intent.putExtra(":android:show_fragment", DEFAULT_FRAGMENT);
        }
        intent.putExtra(":android:no_headers", true);
        return intent;
    }

    @Override // android.preference.PreferenceActivity
    public boolean isValidFragment(String str) {
        return FragmentUtils.isValidFragment(str);
    }

    @Override // android.preference.PreferenceActivity, android.app.Activity
    public void onBackPressed() {
        Fragment fragmentM4935b;
        String str = this.f3887d;
        if (str != null && str.equals(this.f3886c.getClassName().toString())) {
            C1146b.m8054c("Subtype", " LocalBroadcastManager sendBroadcast in OnBackpressed");
            Intent intent = new Intent();
            intent.setAction("BACK_PRESSED");
            LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
            return;
        }
        if (Build.VERSION.SDK_INT >= 26 && (fragmentM4935b = m4935b()) != null && (fragmentM4935b instanceof UserDictionaryAddWordFragment)) {
            ((UserDictionaryAddWordFragment) fragmentM4935b).m5449a();
        }
        super.onBackPressed();
    }

    /* JADX INFO: renamed from: b */
    private Fragment m4935b() {
        List<Fragment> fragments = getFragmentManager().getFragments();
        if (fragments == null) {
            return null;
        }
        for (Fragment fragment : fragments) {
            if (fragment != null && fragment.isVisible()) {
                return fragment;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m4936a() {
        this.f3886c = new ComponentName(getPackageName(), SubtypeWizard.class.getName());
        this.f3887d = getIntent().getStringExtra(":android:show_fragment");
    }
}
