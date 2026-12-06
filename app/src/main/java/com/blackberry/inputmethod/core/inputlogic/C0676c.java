package com.blackberry.inputmethod.core.inputlogic;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.provider.UserDictionary;
import com.blackberry.inputmethod.core.utils.C0861ab;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.c.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0676c {

    /* JADX INFO: renamed from: a */
    private static final String f3507a = "c";

    private C0676c() {
    }

    /* JADX INFO: renamed from: a */
    private static Intent m4523a() {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.setClassName("com.android.settings", "com.android.settings.LanguageSettings");
        intent.addFlags(268435456);
        intent.addCategory("android.intent.category.DEFAULT");
        return intent;
    }

    /* JADX INFO: renamed from: a */
    static boolean m4524a(Context context) {
        Cursor cursorQuery = context.getContentResolver().query(UserDictionary.Words.CONTENT_URI, new String[]{"locale"}, null, null, null);
        boolean z = false;
        if (m4523a().resolveActivityInfo(context.getPackageManager(), 0) != null && cursorQuery != null) {
            z = true;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        if (!z) {
            C0861ab.m5530b(f3507a, "Input settings not available");
        }
        return z;
    }

    /* JADX INFO: renamed from: b */
    public static void m4525b(Context context) {
        try {
            context.startActivity(m4523a());
        } catch (Exception e) {
            C0861ab.m5531b(f3507a, e, "invokeInputSettings() encountered exception: ");
        }
    }
}
