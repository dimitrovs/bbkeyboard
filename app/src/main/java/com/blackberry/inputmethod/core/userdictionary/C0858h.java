package com.blackberry.inputmethod.core.userdictionary;

import android.content.Context;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import com.blackberry.inputmethod.core.utils.C0860aa;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.userdictionary.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0858h {
    /* JADX INFO: renamed from: a */
    public static TreeSet<String> m5456a(Context context) {
        TreeSet<String> treeSet = new TreeSet<>();
        String strM5458c = m5458c(context);
        if (strM5458c != null) {
            treeSet.add("");
            treeSet.add(strM5458c);
        }
        return treeSet;
    }

    /* JADX INFO: renamed from: b */
    public static List<Locale> m5457b(Context context) {
        ArrayList arrayList = new ArrayList();
        String strM5458c = m5458c(context);
        if (strM5458c != null) {
            arrayList.add(C0860aa.m5507a(strM5458c));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    private static String m5458c(Context context) {
        InputMethodSubtype currentInputMethodSubtype;
        InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService("input_method");
        if (inputMethodManager == null || (currentInputMethodSubtype = inputMethodManager.getCurrentInputMethodSubtype()) == null) {
            return null;
        }
        return currentInputMethodSubtype.getLocale();
    }
}
