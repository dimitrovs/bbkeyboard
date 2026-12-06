package com.blackberry.inputmethod.core.multilanguageinput;

import android.app.ActionBar;
import android.app.AlertDialog;
import android.app.ListFragment;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
import android.preference.PreferenceActivity;
import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ListView;
import android.widget.TextView;
import com.blackberry.inputmethod.annotations.UsedForTelemetry;
import com.blackberry.inputmethod.core.RichInputMethodManager;
import com.blackberry.inputmethod.core.utils.DialogUtils;
import com.blackberry.inputmethod.core.utils.LeakGuardHandlerWrapper;
import com.blackberry.inputmethod.core.utils.SubtypeLocaleUtils;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.keyboard.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@UsedForTelemetry
public class MultiLanguageInputSettings extends ListFragment {

    /* JADX INFO: renamed from: a */
    private C0709d f3654a;

    /* JADX INFO: renamed from: b */
    private C0707b f3655b;

    /* JADX INFO: renamed from: c */
    private boolean f3656c;

    /* JADX INFO: renamed from: d */
    private final HandlerC0700a f3657d = new HandlerC0700a(this);

    @Override // android.app.ListFragment, android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.multi_language_input_main, viewGroup, false);
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        SubtypeLocaleUtils.m5616a(getActivity());
        this.f3655b = C0707b.m4730a(getActivity());
        setHasOptionsMenu(true);
        TextView textView = (TextView) getView().findViewById(android.R.id.empty);
        textView.setText(R.string.multi_language_input_empty_screen);
        ListView listView = getListView();
        ActionBar actionBar = getActivity().getActionBar();
        actionBar.setTitle(R.string.multi_language_input_settings_screen_title);
        actionBar.setHomeAsUpIndicator((Drawable) null);
        this.f3654a = new C0709d(getActivity());
        listView.setAdapter(this.f3654a);
        listView.setFastScrollEnabled(true);
        listView.setEmptyView(textView);
        ArrayList<C0710e> arrayListM4750b = C0708c.m4750b(PreferenceManager.getDefaultSharedPreferences(getActivity()));
        m4709a(arrayListM4750b);
        this.f3655b.m4735a(arrayListM4750b);
        this.f3656c = false;
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        m4709a(this.f3655b.m4738c());
        if (this.f3656c) {
            m4705a().show();
            this.f3656c = false;
        }
        C0940h.m6151b(this);
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        C0940h.m6148a(this);
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C0707b.m4731a();
    }

    @Override // android.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i2 == 10) {
            m4706a(C0708c.m4748a((Context) getActivity()) ? R.string.multi_language_input_enable_subtype_toggle_use_system_language_dialog_message : R.string.multi_language_input_enable_subtype_dialog_message).show();
            ArrayList<C0710e> arrayListM4738c = this.f3655b.m4738c();
            C0708c.m4747a(RichInputMethodManager.getInstance(), getActivity().getResources(), arrayListM4738c);
            m4709a(arrayListM4738c);
            return;
        }
        if (i2 == 13) {
            ArrayList<C0710e> arrayListM4738c2 = this.f3655b.m4738c();
            C0708c.m4747a(RichInputMethodManager.getInstance(), getActivity().getResources(), arrayListM4738c2);
            m4709a(arrayListM4738c2);
        }
    }

    @Override // android.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        menu.add(0, 1, 0, R.string.user_dict_settings_add_menu_title).setIcon(R.drawable.ic_menu_add_white).setShowAsAction(5);
    }

    @Override // android.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 1) {
            return false;
        }
        m4708a((C0710e) null);
        return true;
    }

    @Override // android.app.ListFragment
    public void onListItemClick(ListView listView, View view, int i, long j) {
        Object itemAtPosition = listView.getItemAtPosition(i);
        if (itemAtPosition == null) {
            return;
        }
        m4708a((C0710e) itemAtPosition);
    }

    /* JADX INFO: renamed from: a */
    private void m4708a(C0710e c0710e) {
        Bundle bundle = new Bundle();
        bundle.putInt("mode", c0710e == null ? 1 : 0);
        bundle.putString("locales", C0708c.m4742a(c0710e));
        ((PreferenceActivity) getActivity()).startPreferencePanel(SubtypeWizard.class.getName(), bundle, R.string.user_dict_settings_add_dialog_title, null, this, 0);
    }

    /* JADX INFO: renamed from: a */
    private void m4709a(List<C0710e> list) {
        this.f3654a.clear();
        this.f3654a.addAll(list);
    }

    /* JADX INFO: renamed from: a */
    private AlertDialog m4706a(int i) {
        AlertDialog.Builder builder = new AlertDialog.Builder(DialogUtils.getPlatformDialogThemeContext(getActivity()));
        builder.setTitle(R.string.multi_language_input_enable_subtype_dialog_title).setMessage(i).setNegativeButton(R.string.multi_language_input_enable_subtype_dialog_negative_button, (DialogInterface.OnClickListener) null).setPositiveButton(R.string.multi_language_input_enable_subtype_dialog_positive_button, new DialogInterface.OnClickListener() { // from class: com.blackberry.inputmethod.core.multilanguageinput.MultiLanguageInputSettings.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i2) {
                MultiLanguageInputSettings.this.startActivity(C0708c.m4740a());
                MultiLanguageInputSettings.this.f3656c = true;
            }
        });
        return builder.create();
    }

    /* JADX INFO: renamed from: a */
    private AlertDialog m4705a() {
        AlertDialog.Builder builder = new AlertDialog.Builder(DialogUtils.getPlatformDialogThemeContext(getActivity()));
        builder.setTitle(R.string.multi_language_input_activate_subtype_dialog_title).setMessage(R.string.multi_language_input_activate_subtype_dialog_message).setNegativeButton(R.string.multi_language_input_enable_subtype_dialog_negative_button, (DialogInterface.OnClickListener) null).setPositiveButton(R.string.multi_language_input_activate_subtype_dialog_positive_button, new DialogInterface.OnClickListener() { // from class: com.blackberry.inputmethod.core.multilanguageinput.MultiLanguageInputSettings.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
                MultiLanguageInputSettings.this.f3657d.m4713a();
            }
        });
        return builder.create();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m4711b() {
        ((InputMethodManager) getActivity().getSystemService("input_method")).showInputMethodPicker();
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.multilanguageinput.MultiLanguageInputSettings$a */
    public static final class HandlerC0700a extends LeakGuardHandlerWrapper<MultiLanguageInputSettings> {

        /* JADX INFO: renamed from: a */
        private final int f3660a;

        public HandlerC0700a(MultiLanguageInputSettings multiLanguageInputSettings) {
            super(multiLanguageInputSettings);
            this.f3660a = 50;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            MultiLanguageInputSettings multiLanguageInputSettingsV = getOwnerInstance();
            if (multiLanguageInputSettingsV != null && message.what == 0) {
                multiLanguageInputSettingsV.m4711b();
            }
        }

        /* JADX INFO: renamed from: a */
        public void m4713a() {
            sendMessageDelayed(obtainMessage(0), 50L);
        }
    }
}
