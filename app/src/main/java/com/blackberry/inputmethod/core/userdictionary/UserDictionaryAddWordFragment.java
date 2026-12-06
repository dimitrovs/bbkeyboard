package com.blackberry.inputmethod.core.userdictionary;

import android.app.ActionBar;
import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceActivity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.userdictionary.d */
/* JADX INFO: loaded from: classes.dex */
public class UserDictionaryAddWordFragment extends Fragment implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: a */
    private UserDictionaryAddWordContents mContents;

    /* JADX INFO: renamed from: b */
    private View mRootView;

    /* JADX INFO: renamed from: c */
    private boolean mIsDeleting = false;

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        setHasOptionsMenu(true);
        setRetainInstance(true);
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mRootView = layoutInflater.inflate(R.layout.user_dictionary_add_word_fullscreen, (ViewGroup) null);
        this.mIsDeleting = false;
        Activity activity = getActivity();
        UserDictionaryAddWordContents userDictionaryAddWordContents = this.mContents;
        if (userDictionaryAddWordContents == null) {
            this.mContents = new UserDictionaryAddWordContents(this.mRootView, getArguments(), activity.getApplicationContext());
        } else {
            this.mContents = new UserDictionaryAddWordContents(this.mRootView, userDictionaryAddWordContents, getActivity().getApplicationContext());
        }
        ActionBar actionBar = activity.getActionBar();
        if (this.mContents.m5444a()) {
            actionBar.setTitle(R.string.user_dict_settings_add_shortcut_hint);
        } else {
            actionBar.setTitle(R.string.edit_personal_dictionary);
        }
        actionBar.setSubtitle(UserDictionarySettingsUtils.getLocaleDisplayName(activity, this.mContents.getCurrentUserDictionaryLocale()));
        return this.mRootView;
    }

    @Override // android.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        menu.add(0, 1, 0, R.string.user_dict_settings_delete).setIcon(R.drawable.ic_delete_white_24dp).setShowAsAction(5);
    }

    @Override // android.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 1) {
            return false;
        }
        this.mContents.m5445b();
        this.mIsDeleting = true;
        getActivity().onBackPressed();
        return true;
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        if (this.mIsDeleting || Build.VERSION.SDK_INT >= 26) {
            return;
        }
        this.mContents.m5446c();
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
        C0851a c0851a = (C0851a) adapterView.getItemAtPosition(i);
        if (c0851a.m5426b()) {
            ((PreferenceActivity) getActivity()).startPreferenceFragment(new UserDictionaryLocalePicker(), true);
        } else {
            this.mContents.updateLocale(c0851a.m5425a());
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
        this.mContents.updateLocale(getArguments().getString("locale"));
    }

    /* JADX INFO: renamed from: a */
    public void m5449a() {
        if (this.mIsDeleting) {
            return;
        }
        this.mContents.m5446c();
    }
}
