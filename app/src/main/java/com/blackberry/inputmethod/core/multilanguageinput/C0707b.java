package com.blackberry.inputmethod.core.multilanguageinput;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodSubtype;
import com.blackberry.inputmethod.compat.InputMethodSubtypeCompatUtils;
import com.blackberry.inputmethod.core.RichInputMethodManager;
import com.blackberry.inputmethod.core.utils.C0859a;
import com.blackberry.inputmethod.core.utils.SubtypeLocaleUtils;
import java.util.ArrayList;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.multilanguageinput.b */
/* JADX INFO: loaded from: classes.dex */
public class C0707b {

    /* JADX INFO: renamed from: a */
    private static C0707b f3677a;

    /* JADX INFO: renamed from: b */
    private final Context f3678b;

    /* JADX INFO: renamed from: c */
    private final TreeMap<C0711f, String> f3679c = new TreeMap<>(C0711f.f3691b);

    /* JADX INFO: renamed from: d */
    private final TreeSet<C0710e> f3680d = new TreeSet<>();

    C0707b(Context context, InputMethodInfo inputMethodInfo) {
        this.f3678b = context;
        m4732a(inputMethodInfo);
    }

    /* JADX INFO: renamed from: a */
    public static C0707b m4730a(Context context) {
        if (f3677a == null) {
            RichInputMethodManager.init(context);
            f3677a = new C0707b(context, RichInputMethodManager.getInstance().getInputMethodInfoOfThisIme());
        }
        return f3677a;
    }

    /* JADX INFO: renamed from: a */
    public static void m4731a() {
        f3677a = null;
    }

    /* JADX INFO: renamed from: a */
    private void m4732a(InputMethodInfo inputMethodInfo) {
        int subtypeCount = inputMethodInfo.getSubtypeCount();
        for (int i = 0; i < subtypeCount; i++) {
            InputMethodSubtype subtypeAt = inputMethodInfo.getSubtypeAt(i);
            if (InputMethodSubtypeCompatUtils.isAsciiCapable(subtypeAt)) {
                String locale = subtypeAt.getLocale();
                if (!locale.equals("zz") && !C0859a.isAdditionalSubtype(subtypeAt)) {
                    this.f3679c.put(new C0711f(locale), SubtypeLocaleUtils.m5628e(subtypeAt));
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public String m4733a(C0711f c0711f) {
        return this.f3679c.get(c0711f);
    }

    /* JADX INFO: renamed from: b */
    public ArrayList<C0711f> m4736b() {
        return new ArrayList<>(this.f3679c.keySet());
    }

    /* JADX INFO: renamed from: c */
    public ArrayList<C0710e> m4738c() {
        return new ArrayList<>(this.f3680d);
    }

    /* JADX INFO: renamed from: a */
    public boolean m4734a(C0710e c0710e) {
        if (c0710e == null) {
            return false;
        }
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.f3678b);
        boolean zAdd = this.f3680d.add(c0710e);
        C0708c.m4746a(defaultSharedPreferences, this.f3680d);
        return zAdd;
    }

    /* JADX INFO: renamed from: a */
    public boolean m4735a(ArrayList<C0710e> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        this.f3680d.clear();
        return this.f3680d.addAll(arrayList);
    }

    /* JADX INFO: renamed from: b */
    public boolean m4737b(C0710e c0710e) {
        if (c0710e == null) {
            return false;
        }
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.f3678b);
        boolean zRemove = this.f3680d.remove(c0710e);
        C0708c.m4746a(defaultSharedPreferences, this.f3680d);
        return zRemove;
    }
}
