package com.blackberry.inputmethod.core.multilanguageinput;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.inputmethod.InputMethodSubtype;
import com.blackberry.inputmethod.core.RichInputMethodManager;
import com.blackberry.inputmethod.core.utils.C0859a;
import com.blackberry.inputmethod.core.utils.C0863ad;
import com.blackberry.inputmethod.core.utils.DialogUtils;
import com.blackberry.inputmethod.core.utils.IntentUtils;
import com.blackberry.keyboard.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.multilanguageinput.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0708c {

    /* JADX INFO: renamed from: a */
    private static final String f3681a = "c";

    private C0708c() {
    }

    /* JADX INFO: renamed from: a */
    private static ArrayList<InputMethodSubtype> m4744a(Resources resources) {
        String strM5503a = C0859a.m5503a(resources.getStringArray(R.array.predefined_subtypes));
        if (C0863ad.m5540a()) {
            String strM5503a2 = C0859a.m5503a(resources.getStringArray(R.array.predefined_builtin_keyboard_subtypes));
            StringBuilder sb = new StringBuilder(strM5503a);
            if (!strM5503a.isEmpty()) {
                sb.append(';');
            }
            sb.append(strM5503a2);
            strM5503a = sb.toString();
        }
        return new ArrayList<>(Arrays.asList(C0859a.m5504a(strM5503a)));
    }

    /* JADX INFO: renamed from: a */
    public static void m4747a(RichInputMethodManager richInputMethodManager, Resources resources, ArrayList<C0710e> arrayList) {
        ArrayList<InputMethodSubtype> arrayListM4745a = m4745a(arrayList);
        arrayListM4745a.addAll(m4744a(resources));
        richInputMethodManager.setAdditionalInputMethodSubtypes((InputMethodSubtype[]) arrayListM4745a.toArray(new InputMethodSubtype[arrayListM4745a.size()]));
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList<InputMethodSubtype> m4743a(SharedPreferences sharedPreferences) {
        return m4745a(m4750b(sharedPreferences));
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList<InputMethodSubtype> m4745a(ArrayList<C0710e> arrayList) {
        ArrayList<InputMethodSubtype> arrayList2 = new ArrayList<>();
        Iterator<C0710e> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next().m4756d());
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: a */
    public static Intent m4740a() {
        return IntentUtils.getInputLanguageSelectionIntent(RichInputMethodManager.getInstance().getInputMethodIdOfThisIme(), 337641472);
    }

    /* JADX INFO: renamed from: b */
    public static ArrayList<C0710e> m4750b(SharedPreferences sharedPreferences) {
        ArrayList<C0710e> arrayList = new ArrayList<>();
        String string = sharedPreferences.getString("multi_lang_input_subtypes", "");
        if (!TextUtils.isEmpty(string)) {
            for (String str : string.split(";")) {
                arrayList.add(m4741a(str));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static void m4746a(SharedPreferences sharedPreferences, Collection<C0710e> collection) {
        StringBuilder sb = new StringBuilder();
        for (C0710e c0710e : collection) {
            if (sb.length() > 0) {
                sb.append(";");
            }
            sb.append(m4742a(c0710e));
        }
        sharedPreferences.edit().putString("multi_lang_input_subtypes", sb.toString()).apply();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4749a(SharedPreferences sharedPreferences, C0710e c0710e) {
        String string = sharedPreferences.getString("multi_lang_input_subtypes", "");
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(string)) {
            sb.append(string);
            sb.append(";");
        }
        sb.append(m4742a(c0710e));
        return sharedPreferences.edit().putString("multi_lang_input_subtypes", sb.toString()).commit();
    }

    /* JADX INFO: renamed from: a */
    public static String m4742a(C0710e c0710e) {
        if (c0710e == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder((String) c0710e.m4753a().first);
        for (C0711f c0711f : c0710e.m4754b()) {
            if (sb.length() > 0) {
                sb.append("/");
            }
            sb.append((String) c0711f.first);
        }
        sb.append(":");
        sb.append(c0710e.m4755c());
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static C0710e m4741a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split(":");
        if (strArrSplit.length > 1) {
            String str2 = strArrSplit[1];
            String[] strArrSplit2 = strArrSplit[0].split("/");
            int length = strArrSplit2.length;
            if (length > 1) {
                C0711f c0711f = new C0711f(strArrSplit2[0]);
                ArrayList arrayList = new ArrayList();
                for (int i = 1; i < length; i++) {
                    arrayList.add(new C0711f(strArrSplit2[i]));
                }
                return new C0710e(c0711f, arrayList, str2);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4748a(Context context) {
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_input_methods");
        if (string == null) {
            return false;
        }
        boolean z = false;
        for (String str : string.split(":")) {
            if (str.startsWith("com.blackberry.keyboard")) {
                z = str.split(";").length < 2;
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: a */
    public static AlertDialog m4739a(final Activity activity) {
        int i = m4748a((Context) activity) ? R.string.multi_language_input_enable_subtype_toggle_use_system_language_dialog_message : R.string.multi_language_input_enable_subtype_dialog_message;
        final Intent inputLanguageSelectionIntent = IntentUtils.getInputLanguageSelectionIntent(RichInputMethodManager.getInstance().getInputMethodIdOfThisIme(), 1073741824);
        AlertDialog.Builder builder = new AlertDialog.Builder(DialogUtils.getPlatformDialogThemeContext(activity));
        builder.setTitle(R.string.multi_language_input_enable_subtype_dialog_title).setMessage(i).setNegativeButton(R.string.multi_language_input_enable_subtype_dialog_negative_button, (DialogInterface.OnClickListener) null).setPositiveButton(R.string.multi_language_input_enable_subtype_dialog_positive_button, new DialogInterface.OnClickListener() { // from class: com.blackberry.inputmethod.core.multilanguageinput.c.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i2) {
                activity.startActivityForResult(inputLanguageSelectionIntent, 0);
            }
        });
        return builder.create();
    }
}
