package com.blackberry.inputmethod.core.multilanguageinput;

import android.app.ActionBar;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Fragment;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.preference.PreferenceActivity;
import android.support.v4.content.LocalBroadcastManager;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import com.blackberry.inputmethod.annotations.UsedForTelemetry;
import com.blackberry.inputmethod.core.utils.DialogUtils;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.keyboard.R;

/* JADX INFO: loaded from: classes.dex */
@UsedForTelemetry
public class SubtypeWizard extends Fragment {

    /* JADX INFO: renamed from: a */
    public static final String f3661a = "com.blackberry.inputmethod.core.multilanguageinput.SubtypeWizard";

    /* JADX INFO: renamed from: c */
    private View f3663c;

    /* JADX INFO: renamed from: e */
    private C0706a f3665e;

    /* JADX INFO: renamed from: d */
    private boolean f3664d = false;

    /* JADX INFO: renamed from: b */
    BroadcastReceiver f3662b = new BroadcastReceiver() { // from class: com.blackberry.inputmethod.core.multilanguageinput.SubtypeWizard.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            SubtypeWizard.this.m4720e();
        }
    };

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.multilanguageinput.SubtypeWizard$a */
    public interface InterfaceC0705a {
        /* JADX INFO: renamed from: a */
        void mo4722a(String str);
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(true);
        LocalBroadcastManager.getInstance(getActivity()).registerReceiver(this.f3662b, new IntentFilter("BACK_PRESSED"));
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f3663c = layoutInflater.inflate(R.layout.multi_language_setup_wizard, (ViewGroup) null);
        this.f3665e = m4716a();
        this.f3664d = false;
        Activity activity = getActivity();
        this.f3665e.m4724a();
        ActionBar actionBar = activity.getActionBar();
        actionBar.setTitle(R.string.multi_language_input_subtype_wizard_title);
        actionBar.setDisplayHomeAsUpEnabled(true);
        actionBar.setHomeButtonEnabled(true);
        Drawable drawable = getResources().getDrawable(R.drawable.ic_item_delete);
        drawable.setColorFilter(getResources().getColor(android.R.color.white), PorterDuff.Mode.SRC_ATOP);
        actionBar.setHomeAsUpIndicator(drawable);
        return this.f3663c;
    }

    /* JADX INFO: renamed from: a */
    C0706a m4716a() {
        Activity activity = getActivity();
        C0706a c0706a = this.f3665e;
        if (c0706a == null) {
            return new C0706a(this.f3663c, getArguments(), activity.getApplicationContext(), C0707b.m4730a(activity));
        }
        return new C0706a(this.f3663c, c0706a, activity.getApplicationContext(), C0707b.m4730a(activity));
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        setHasOptionsMenu(true);
        setRetainInstance(true);
    }

    @Override // android.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        C0706a c0706a = this.f3665e;
        if (c0706a != null && c0706a.m4725b()) {
            menu.add(0, 1, 0, R.string.user_dict_settings_delete).setIcon(R.drawable.ic_delete_white_24dp).setShowAsAction(5);
        } else {
            menu.add(0, 1, 0, R.string.save).setShowAsAction(5);
        }
    }

    @Override // android.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 1) {
            if (this.f3665e.m4725b()) {
                if (this.f3665e.m4728e()) {
                    m4714a(13);
                } else {
                    getActivity().onBackPressed();
                }
            } else {
                m4721f();
            }
            return true;
        }
        if (menuItem.getItemId() != 16908332) {
            return false;
        }
        if (!(getActivity() instanceof PreferenceActivity)) {
            m4715a("");
            return true;
        }
        m4720e();
        return false;
    }

    /* JADX INFO: renamed from: a */
    private void m4714a(int i) {
        if (getActivity() instanceof PreferenceActivity) {
            ((PreferenceActivity) getActivity()).finishPreferencePanel(this, i, null);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m4715a(String str) {
        if (getActivity() instanceof PreferenceActivity) {
            return;
        }
        ((InterfaceC0705a) getActivity()).mo4722a(str);
    }

    /* JADX INFO: renamed from: b */
    void m4717b() {
        Toast.makeText(getActivity(), getActivity().getResources().getString(R.string.multi_language_input_already_exist_toast), 0).show();
    }

    /* JADX INFO: renamed from: c */
    void m4718c() {
        Toast.makeText(getActivity(), getActivity().getResources().getString(R.string.multi_language_input_invalid_selection_toast), 0).show();
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        C0940h.m6148a(this);
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        C0940h.m6151b(this);
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        LocalBroadcastManager.getInstance(getActivity()).unregisterReceiver(this.f3662b);
        Log.i("Subtype", " LocalBroadcastManager unregister in OnDestroy");
        super.onDestroy();
    }

    /* JADX INFO: renamed from: d */
    public AlertDialog m4719d() {
        AlertDialog.Builder builder = new AlertDialog.Builder(DialogUtils.getPlatformDialogThemeContext(getActivity()));
        builder.setMessage(R.string.discard_event_changes).setNeutralButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.blackberry.inputmethod.core.multilanguageinput.SubtypeWizard.4
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).setNegativeButton(R.string.discard, new DialogInterface.OnClickListener() { // from class: com.blackberry.inputmethod.core.multilanguageinput.SubtypeWizard.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                SubtypeWizard.this.getActivity().finish();
            }
        }).setPositiveButton(R.string.save, new DialogInterface.OnClickListener() { // from class: com.blackberry.inputmethod.core.multilanguageinput.SubtypeWizard.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                SubtypeWizard.this.m4721f();
            }
        });
        return builder.create();
    }

    /* JADX INFO: renamed from: e */
    public void m4720e() {
        if (!this.f3665e.m4727d()) {
            if (getActivity().isFinishing()) {
                return;
            }
            getActivity().finish();
            return;
        }
        m4719d().show();
    }

    /* JADX INFO: renamed from: f */
    public void m4721f() {
        int iM4726c = this.f3665e.m4726c();
        if (iM4726c == 10) {
            m4714a(10);
            m4715a(C0708c.m4742a(this.f3665e.m4729f()));
        } else if (iM4726c == 12) {
            m4717b();
            m4715a("");
        } else if (iM4726c == 11) {
            m4718c();
            m4715a("");
        }
    }
}
