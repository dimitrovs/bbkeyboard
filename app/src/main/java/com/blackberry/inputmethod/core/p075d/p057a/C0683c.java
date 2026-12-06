package com.blackberry.inputmethod.core.p075d.p057a;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.view.inputmethod.EditorInfo;
import com.blackberry.inputmethod.core.utils.C0902v;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.d.a.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0683c {

    /* JADX INFO: renamed from: a */
    static final String[] f3551a = {"_id", "display_name", "times_contacted", "last_time_contacted", "in_visible_group"};

    /* JADX INFO: renamed from: b */
    static final String[] f3552b = {"_id"};

    /* JADX INFO: renamed from: a */
    static boolean m4582a(EditorInfo editorInfo) {
        String str;
        if (editorInfo == null || (str = editorInfo.packageName) == null) {
            return false;
        }
        int i = editorInfo.inputType;
        if (str.equals("com.blackberry.hub") || str.equals("com.google.android.apps.messaging") || str.equals("com.google.android.gm")) {
            return C0902v.m5767a(i & 4080);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4581a(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context).getBoolean("pref_spellcheck_use_contacts", true);
    }

    /* JADX INFO: renamed from: a */
    static boolean m4583a(String str) {
        if (TextUtils.isEmpty(str) || str.indexOf(64) != -1) {
            return false;
        }
        return (str.indexOf(32) != -1) || str.indexOf(45) == -1;
    }

    /* JADX INFO: renamed from: a */
    static ArrayList<String> m4580a(Cursor cursor) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (cursor != null && cursor.moveToFirst()) {
            while (!cursor.isAfterLast()) {
                String string = cursor.getString(1);
                if (m4583a(string)) {
                    arrayList.add(string);
                }
                cursor.moveToNext();
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    static int m4584b(Cursor cursor) {
        try {
            if (cursor == null) {
                return 0;
            }
            try {
                int count = cursor.getCount();
                if (cursor != null) {
                    cursor.close();
                }
                return count;
            } catch (SQLiteException e) {
                throw e;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }
}
