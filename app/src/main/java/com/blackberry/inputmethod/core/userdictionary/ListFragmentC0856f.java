package com.blackberry.inputmethod.core.userdictionary;

import android.app.ActionBar;
import android.app.Activity;
import android.app.ListFragment;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.preference.PreferenceActivity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.blackberry.inputmethod.p051b.C0624a;
import com.blackberry.keyboard.R;
import java.util.Locale;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.userdictionary.f */
/* JADX INFO: loaded from: classes.dex */
public class ListFragmentC0856f extends ListFragment {

    /* JADX INFO: renamed from: a */
    protected String mLocale;

    /* JADX INFO: renamed from: b */
    private boolean f4450b;

    /* JADX INFO: renamed from: c */
    private a f4451c;

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // android.app.ListFragment, android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.user_dictionary_words_list_fragment, viewGroup, false);
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        m5453b();
        setHasOptionsMenu(true);
        getActivity().getActionBar().setSubtitle(UserDictionarySettingsUtils.getLocaleDisplayName(getActivity(), this.mLocale));
        TextView textView = (TextView) getView().findViewById(android.R.id.empty);
        textView.setText(R.string.user_dict_settings_empty_text);
        ListView listView = getListView();
        Activity activity = getActivity();
        ActionBar actionBar = activity.getActionBar();
        TextView textView2 = new TextView(activity);
        if (this.f4450b) {
            actionBar.setTitle(R.string.edit_word_substitutions);
            textView2.setText(getString(R.string.user_dict_settings_word_substitution_list_title));
        } else {
            actionBar.setTitle(R.string.edit_personal_dictionary);
            textView2.setText(getString(R.string.user_dict_settings_personal_words_list_title));
        }
        textView2.setPaddingRelative(getResources().getDimensionPixelSize(R.dimen.settings_subtitle_horizontal_padding), textView2.getPaddingTop(), textView2.getPaddingEnd(), textView2.getPaddingBottom());
        textView2.setTextColor(getResources().getColor(R.color.font_bright_tertiary));
        listView.addHeaderView(textView2);
        this.f4451c = new a(getActivity(), android.R.layout.simple_list_item_1);
        listView.setAdapter((ListAdapter) this.f4451c);
        listView.setFastScrollEnabled(true);
        listView.setEmptyView(textView);
        TextView textView3 = (TextView) getView().findViewById(R.id.explanation_text);
        if (this.f4450b) {
            textView3.setText(getString(R.string.user_dict_settings_word_substitutions_global_explain));
        } else {
            textView3.setText(getString(R.string.user_dict_settings_personal_words_global_explain));
        }
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        m5451a(this.f4450b);
    }

    /* JADX INFO: renamed from: b */
    private void m5453b() {
        Bundle arguments = getArguments();
        Intent intent = getActivity().getIntent();
        if (arguments != null) {
            this.mLocale = arguments.getString("locale");
            this.f4450b = arguments.getBoolean("isWordSubstitution");
        } else if (intent != null) {
            this.mLocale = intent.getStringExtra("locale");
            this.f4450b = intent.getBooleanExtra("isWordSubstitution", false);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m5451a(boolean z) {
        C0624a c0624aM3831b = C0624a.m3831b();
        this.f4451c.clear();
        this.f4451c.addAll(c0624aM3831b.m3846a(this.mLocale, z));
    }

    @Override // android.app.ListFragment
    public void onListItemClick(ListView listView, View view, int i, long j) {
        C0624a c0624aM3831b = C0624a.m3831b();
        Object itemAtPosition = listView.getItemAtPosition(i);
        if (itemAtPosition == null) {
            return;
        }
        String strM3856b = c0624aM3831b.m3856b(itemAtPosition);
        String strM3857c = c0624aM3831b.m3857c(itemAtPosition);
        boolean z = !c0624aM3831b.m3844a(itemAtPosition).isAutoCapsEnabled();
        if (strM3856b != null) {
            m5450a(strM3856b, strM3857c, z);
        }
    }

    @Override // android.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        if (!m5454a()) {
            Locale locale = getResources().getConfiguration().locale;
            if (!TextUtils.isEmpty(this.mLocale) && !this.mLocale.equals(locale.toString())) {
                return;
            }
        }
        menu.add(0, 1, 0, R.string.user_dict_settings_add_menu_title).setIcon(R.drawable.ic_add_white_24dp).setShowAsAction(5);
    }

    @Override // android.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 1) {
            return false;
        }
        m5450a(null, null, false);
        return true;
    }

    /* JADX INFO: renamed from: a */
    private void m5450a(String str, String str2, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putInt("mode", str == null ? 1 : 0);
        bundle.putString("word", str);
        bundle.putString("shortcut", str2);
        bundle.putString("locale", this.mLocale);
        bundle.putBoolean("fixedCase", z);
        bundle.putBoolean("isWordSubstitution", this.f4450b);
        ((PreferenceActivity) getActivity()).startPreferencePanel(UserDictionaryAddWordFragment.class.getName(), bundle, R.string.user_dict_settings_add_dialog_title, null, null, 0);
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.userdictionary.f$a */
    private class a<T> extends ArrayAdapter<T> {
        a(Context context, int i) {
            super(context, i, R.id.word_sub_layout);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            C0624a c0624aM3831b = C0624a.m3831b();
            if (view == null) {
                view = ListFragmentC0856f.this.getActivity().getLayoutInflater().inflate(ListFragmentC0856f.this.f4450b ? R.layout.user_dictionary_item : R.layout.user_dictionary_item_no_shortcut, viewGroup, false);
            }
            ((TextView) view.findViewById(R.id.word_sub_item)).setText(c0624aM3831b.m3856b(getItem(i)));
            if (ListFragmentC0856f.this.f4450b) {
                ((TextView) view.findViewById(R.id.word_sub_item_shortcut)).setText(c0624aM3831b.m3857c(getItem(i)));
            }
            return view;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m5454a() {
        return this.f4450b;
    }
}
