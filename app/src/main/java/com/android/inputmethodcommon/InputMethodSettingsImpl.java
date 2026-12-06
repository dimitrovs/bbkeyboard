package com.android.inputmethodcommon;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.preference.Preference;
import android.preference.PreferenceScreen;
import android.text.TextUtils;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import java.util.List;

/* JADX INFO: renamed from: com.android.a.b */
/* JADX INFO: loaded from: classes.dex */
class InputMethodSettingsImpl {

    /* JADX INFO: renamed from: a */
    private Preference f2874a;

    /* JADX INFO: renamed from: b */
    private int f2875b;

    /* JADX INFO: renamed from: c */
    private int f2876c;

    /* JADX INFO: renamed from: d */
    private CharSequence f2877d;

    /* JADX INFO: renamed from: e */
    private int f2878e;

    /* JADX INFO: renamed from: f */
    private Drawable f2879f;

    /* JADX INFO: renamed from: g */
    private InputMethodManager f2880g;

    /* JADX INFO: renamed from: h */
    private InputMethodInfo f2881h;

    InputMethodSettingsImpl() {
    }

    /* JADX INFO: renamed from: a */
    public boolean m3580a(Context context, PreferenceScreen preferenceScreen) {
        this.f2880g = (InputMethodManager) context.getSystemService("input_method");
        this.f2881h = m3576a(context, this.f2880g);
        InputMethodInfo inputMethodInfo = this.f2881h;
        if (inputMethodInfo == null || inputMethodInfo.getSubtypeCount() <= 1) {
            return false;
        }
        Intent intent = new Intent("android.settings.INPUT_METHOD_SUBTYPE_SETTINGS");
        intent.putExtra("input_method_id", this.f2881h.getId());
        intent.setFlags(337641472);
        this.f2874a = new Preference(context);
        this.f2874a.setIntent(intent);
        preferenceScreen.addPreference(this.f2874a);
        m3578a();
        return true;
    }

    /* JADX INFO: renamed from: a */
    private static InputMethodInfo m3576a(Context context, InputMethodManager inputMethodManager) {
        List<InputMethodInfo> inputMethodList = inputMethodManager.getInputMethodList();
        for (int i = 0; i < inputMethodList.size(); i++) {
            InputMethodInfo inputMethodInfo = inputMethodList.get(i);
            if (inputMethodList.get(i).getPackageName().equals(context.getPackageName())) {
                return inputMethodInfo;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static String m3577a(Context context, InputMethodManager inputMethodManager, InputMethodInfo inputMethodInfo) {
        if (context == null || inputMethodManager == null || inputMethodInfo == null) {
            return null;
        }
        List<InputMethodSubtype> enabledInputMethodSubtypeList = inputMethodManager.getEnabledInputMethodSubtypeList(inputMethodInfo, true);
        StringBuilder sb = new StringBuilder();
        int size = enabledInputMethodSubtypeList.size();
        for (int i = 0; i < size; i++) {
            InputMethodSubtype inputMethodSubtype = enabledInputMethodSubtypeList.get(i);
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(inputMethodSubtype.getDisplayName(context, inputMethodInfo.getPackageName(), inputMethodInfo.getServiceInfo().applicationInfo));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public void m3579a(int i) {
        this.f2875b = i;
        m3578a();
    }

    /* JADX INFO: renamed from: b */
    public void m3581b(int i) {
        this.f2876c = i;
        m3578a();
    }

    /* JADX INFO: renamed from: a */
    public void m3578a() {
        CharSequence string;
        Preference preference = this.f2874a;
        if (preference == null) {
            return;
        }
        Context context = preference.getContext();
        int i = this.f2876c;
        if (i != 0) {
            string = context.getString(i);
        } else {
            string = this.f2877d;
        }
        preference.setTitle(string);
        Intent intent = preference.getIntent();
        if (intent != null) {
            intent.putExtra("android.intent.extra.TITLE", string);
        }
        String strM3577a = m3577a(context, this.f2880g, this.f2881h);
        if (!TextUtils.isEmpty(strM3577a)) {
            preference.setSummary(strM3577a);
        }
        int i2 = this.f2878e;
        if (i2 != 0) {
            preference.setIcon(i2);
        } else {
            preference.setIcon(this.f2879f);
        }
    }
}
