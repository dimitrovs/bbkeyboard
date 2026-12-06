package com.blackberry.inputmethod.core.p075d;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import android.util.Patterns;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.d.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0680a {
    /* JADX INFO: renamed from: b */
    private static Account[] m4553b(Context context) {
        return AccountManager.get(context).getAccounts();
    }

    /* JADX INFO: renamed from: a */
    public static List<String> m4552a(Context context) {
        ArrayList arrayList = new ArrayList();
        for (Account account : m4553b(context)) {
            String str = account.name;
            if (Patterns.EMAIL_ADDRESS.matcher(str).matches()) {
                arrayList.add(str);
                arrayList.add(str.split("@")[0]);
            }
        }
        return arrayList;
    }
}
