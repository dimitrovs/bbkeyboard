package com.blackberry.inputmethod.core.multilanguageinput;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import com.blackberry.keyboard.R;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.multilanguageinput.a */
/* JADX INFO: loaded from: classes.dex */
public class C0706a implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: a */
    private final int mMode;

    /* JADX INFO: renamed from: b */
    private final Context f3671b;

    /* JADX INFO: renamed from: c */
    private Spinner mPrimaryLocaleSpinner;

    /* JADX INFO: renamed from: d */
    private Spinner mSupportingLocalesSpinner;

    /* JADX INFO: renamed from: e */
    private ArrayAdapter<C0711f> f3674e;

    /* JADX INFO: renamed from: f */
    private final C0707b f3675f;

    /* JADX INFO: renamed from: g */
    private C0710e f3676g;

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    C0706a(View view, Bundle bundle, Context context, C0707b c0707b) {
        this.f3671b = context;
        this.mMode = bundle.getInt("mode");
        this.f3676g = C0708c.m4741a(bundle.getString("locales"));
        this.f3675f = c0707b;
        this.mPrimaryLocaleSpinner = (Spinner) view.findViewById(R.id.primary_locale_spinner);
        this.mSupportingLocalesSpinner = (Spinner) view.findViewById(R.id.supporting_locales_spinner);
    }

    C0706a(View view, C0706a c0706a, Context context, C0707b c0707b) {
        this.f3671b = context;
        this.mMode = c0706a.mMode;
        this.f3676g = c0706a.f3676g;
        this.f3675f = c0707b;
        this.mPrimaryLocaleSpinner = (Spinner) view.findViewById(R.id.primary_locale_spinner);
        this.mSupportingLocalesSpinner = (Spinner) view.findViewById(R.id.supporting_locales_spinner);
    }

    /* JADX INFO: renamed from: a */
    public void m4724a() {
        this.mPrimaryLocaleSpinner.setOnItemSelectedListener(this);
        ArrayAdapter arrayAdapter = new ArrayAdapter(this.f3671b, R.layout.multi_language_spinner_item);
        arrayAdapter.setDropDownViewResource(R.layout.multi_language_spinner_dropdown_item);
        arrayAdapter.addAll(this.f3675f.m4736b());
        this.f3674e = new ArrayAdapter<>(this.f3671b, R.layout.multi_language_spinner_item);
        this.f3674e.setDropDownViewResource(R.layout.multi_language_spinner_dropdown_item);
        this.f3674e.addAll(this.f3675f.m4736b());
        this.mPrimaryLocaleSpinner.setAdapter((SpinnerAdapter) arrayAdapter);
        this.mSupportingLocalesSpinner.setAdapter((SpinnerAdapter) this.f3674e);
        C0710e c0710e = this.f3676g;
        if (c0710e != null) {
            m4723a(this.mPrimaryLocaleSpinner, c0710e.m4753a());
            m4723a(this.mSupportingLocalesSpinner, this.f3676g.m4754b().get(0));
        } else {
            m4723a(this.mPrimaryLocaleSpinner, new C0711f(Locale.getDefault().toString()));
        }
        if (m4725b()) {
            this.mPrimaryLocaleSpinner.setEnabled(false);
            this.mSupportingLocalesSpinner.setEnabled(false);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m4723a(Spinner spinner, C0711f c0711f) {
        int count = spinner.getAdapter().getCount();
        for (int i = 0; i < count; i++) {
            if (((C0711f) spinner.getItemAtPosition(i)).compareTo(c0711f) == 0) {
                spinner.setSelection(i);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    boolean m4725b() {
        return this.mMode == 0;
    }

    /* JADX INFO: renamed from: c */
    int m4726c() {
        C0711f c0711f = (C0711f) this.mPrimaryLocaleSpinner.getSelectedItem();
        ArrayList arrayList = new ArrayList();
        if (this.mSupportingLocalesSpinner.getSelectedItem() != null) {
            arrayList.add((C0711f) this.mSupportingLocalesSpinner.getSelectedItem());
        }
        if (arrayList.size() == 0) {
            return 11;
        }
        this.f3676g = new C0710e(c0711f, arrayList, this.f3675f.m4733a(c0711f));
        return this.f3675f.m4734a(this.f3676g) ? 10 : 12;
    }

    /* JADX INFO: renamed from: d */
    boolean m4727d() {
        return this.mSupportingLocalesSpinner.getSelectedItem() != null;
    }

    /* JADX INFO: renamed from: e */
    boolean m4728e() {
        if (this.mMode == 0) {
            return this.f3675f.m4737b(this.f3676g);
        }
        return false;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
        if (m4725b()) {
            return;
        }
        C0711f c0711f = (C0711f) this.mPrimaryLocaleSpinner.getSelectedItem();
        ArrayList arrayList = new ArrayList(this.f3675f.m4736b());
        arrayList.remove(c0711f);
        this.f3674e.clear();
        this.f3674e.addAll(arrayList);
    }

    /* JADX INFO: renamed from: f */
    C0710e m4729f() {
        return this.f3676g;
    }
}
