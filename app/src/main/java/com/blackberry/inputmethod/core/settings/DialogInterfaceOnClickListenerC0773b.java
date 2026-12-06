package com.blackberry.inputmethod.core.settings;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.preference.Preference;
import android.preference.TwoStatePreference;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import com.blackberry.inputmethod.core.C0732s;
import com.blackberry.inputmethod.p051b.C0624a;
import com.blackberry.keyboard.R;
import com.blackberry.nuanceshim.NuanceSDK;
import com.blackberry.profile.C1142d;
import java.util.Iterator;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.settings.b */
/* JADX INFO: loaded from: classes.dex */
public class DialogInterfaceOnClickListenerC0773b implements DialogInterface.OnClickListener, Preference.OnPreferenceChangeListener {

    /* JADX INFO: renamed from: a */
    private static final String f3916a = "b";

    /* JADX INFO: renamed from: b */
    private final Context f3917b;

    /* JADX INFO: renamed from: c */
    private TwoStatePreference f3918c;

    /* JADX INFO: renamed from: d */
    private boolean f3919d;

    /* JADX INFO: renamed from: e */
    private View f3920e;

    public DialogInterfaceOnClickListenerC0773b(Context context) {
        this.f3917b = context;
    }

    @Override // android.preference.Preference.OnPreferenceChangeListener
    public boolean onPreferenceChange(Preference preference, Object obj) {
        this.f3918c = (TwoStatePreference) preference;
        this.f3919d = ((Boolean) obj).booleanValue();
        if (!this.f3919d) {
            this.f3920e = LayoutInflater.from(this.f3917b).inflate(R.layout.dynamic_learning_dialog, (ViewGroup) null);
            AlertDialog.Builder builder = new AlertDialog.Builder(this.f3917b);
            builder.setTitle(R.string.dynamic_learning_title);
            builder.setPositiveButton(android.R.string.ok, this);
            builder.setNegativeButton(android.R.string.cancel, this);
            builder.setView(this.f3920e);
            builder.show();
        }
        C0624a.m3831b().m3852a(this.f3919d);
        return true;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        CheckBox checkBox;
        if (i == -2) {
            this.f3918c.setChecked(!this.f3919d);
            return;
        }
        if (i == -1 && (checkBox = (CheckBox) this.f3920e.findViewById(R.id.delete_dynamic_model_checkbox)) != null && checkBox.isChecked()) {
            NuanceSDK nuanceSDKM4875a = C0732s.m4875a();
            Iterator<String> it = nuanceSDKM4875a.getDLMWords().iterator();
            while (it.hasNext()) {
                nuanceSDKM4875a.deleteDLMWord(it.next());
            }
            if (C1142d.m8021f(this.f3917b)) {
                nuanceSDKM4875a.clearWorkDLMWordsExplicitly();
            }
        }
    }
}
