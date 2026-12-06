package com.blackberry.inputmethod.core.p075d.p057a;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.preference.PreferenceManager;
import android.provider.ContactsContract;
import android.view.inputmethod.EditorInfo;
import com.blackberry.inputmethod.core.BlackBerryIME;
import com.blackberry.inputmethod.core.p075d.C0680a;
import com.blackberry.inputmethod.core.permissions.C0719a;
import com.blackberry.inputmethod.core.permissions.C0721c;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.core.utils.ExecutorUtils;
import com.blackberry.keyboard.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.d.a.a */
/* JADX INFO: loaded from: classes.dex */
public class C0681a implements C0682b.a {

    /* JADX INFO: renamed from: a */
    private static final String f3527a = "a";

    /* JADX INFO: renamed from: b */
    private final Context f3528b;

    /* JADX INFO: renamed from: c */
    private final C0682b f3529c;

    /* JADX INFO: renamed from: d */
    private boolean f3530d = false;

    /* JADX INFO: renamed from: e */
    private boolean f3531e = false;

    public C0681a(Context context) {
        this.f3528b = context;
        this.f3529c = new C0682b(context);
    }

    /* JADX INFO: renamed from: a */
    public void m4568a(EditorInfo editorInfo) {
        if (C0721c.m4832b(this.f3528b, "android.permission.READ_CONTACTS")) {
            m4564c();
            return;
        }
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.f3528b);
        if (Settings.m5016f(defaultSharedPreferences) || !C0683c.m4582a(editorInfo)) {
            return;
        }
        Settings.m4985a(defaultSharedPreferences, true);
        new C0719a(this.f3528b, new C0719a.b() { // from class: com.blackberry.inputmethod.core.d.a.a.1
            @Override // com.blackberry.inputmethod.core.permissions.C0719a.b
            /* JADX INFO: renamed from: a */
            public void mo3865a(String str, C0719a.c cVar) {
                SharedPreferences defaultSharedPreferences2 = PreferenceManager.getDefaultSharedPreferences(C0681a.this.f3528b);
                if (cVar == C0719a.c.PERMISSION_GRANTED) {
                    Settings.m5013e(defaultSharedPreferences2);
                    C0681a.this.f3530d = true;
                    C0681a.this.f3531e = false;
                    C0681a.this.m4564c();
                }
                Settings.m4985a(defaultSharedPreferences2, cVar != C0719a.c.OTHER);
            }
        }).m4819a("android.permission.READ_CONTACTS", this.f3528b.getString(R.string.contact_permission_rationale));
    }

    /* JADX INFO: renamed from: a */
    public void m4567a() {
        this.f3529c.m4576a();
    }

    /* JADX INFO: renamed from: a */
    public void m4571a(boolean z) {
        if (this.f3530d != z) {
            this.f3530d = z;
            if (this.f3530d) {
                if (C0721c.m4832b(this.f3528b, "android.permission.READ_CONTACTS")) {
                    m4557a(C0682b.b.ALL, this);
                    return;
                }
                return;
            }
            m4565d();
        }
    }

    @Override // com.blackberry.inputmethod.core.p075d.p057a.C0682b.a
    /* JADX INFO: renamed from: a */
    public void mo4569a(C0682b.b bVar) {
        if (this.f3530d) {
            m4557a(bVar, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public synchronized void m4564c() {
        if (this.f3530d && !this.f3531e) {
            m4557a(C0682b.b.ALL, this);
            this.f3531e = true;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m4557a(final C0682b.b bVar, final C0682b.a aVar) {
        ExecutorUtils.getExecutor("Sync Contacts").execute(new Runnable() { // from class: com.blackberry.inputmethod.core.d.a.a.2
            @Override // java.lang.Runnable
            public void run() {
                C0861ab.m5532c(C0681a.f3527a, "Started contacts learning");
                C0681a.this.f3529c.m4578a(aVar);
                C0681a.this.m4561b(bVar);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    private void m4565d() {
        ExecutorUtils.getExecutor("Sync Contacts").execute(new Runnable() { // from class: com.blackberry.inputmethod.core.d.a.a.3
            @Override // java.lang.Runnable
            public void run() {
                C0861ab.m5532c(C0681a.f3527a, "Stopped contacts learning");
                C0681a.this.f3529c.m4576a();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m4561b(C0682b.b bVar) {
        m4566e();
        m4556a(bVar, ContactsContract.Profile.CONTENT_URI);
        m4556a(bVar, ContactsContract.Contacts.CONTENT_URI);
    }

    /* JADX INFO: renamed from: e */
    private void m4566e() {
        List<String> listM4552a = C0680a.m4552a(this.f3528b);
        if (listM4552a == null || listM4552a.isEmpty()) {
            return;
        }
        m4570a(listM4552a, C0682b.b.ALL);
    }

    /* JADX INFO: renamed from: a */
    private void m4556a(C0682b.b bVar, Uri uri) {
        if (!C0721c.m4832b(this.f3528b, "android.permission.READ_CONTACTS")) {
            C0861ab.m5532c(f3527a, "No permission to read contacts. Not adding to dynamic model");
        }
        ArrayList<String> arrayList = new ArrayList<>();
        ArrayList<String> arrayList2 = new ArrayList<>();
        switch (bVar) {
            case PERSONAL:
                arrayList.addAll(this.f3529c.m4575a(C0682b.b.PERSONAL, uri));
                break;
            case WORK:
                arrayList2.addAll(this.f3529c.m4575a(C0682b.b.WORK, uri));
                break;
            case ALL:
                arrayList.addAll(this.f3529c.m4575a(C0682b.b.PERSONAL, uri));
                arrayList2.addAll(this.f3529c.m4575a(C0682b.b.WORK, uri));
                break;
        }
        m4570a(arrayList, C0682b.b.PERSONAL);
        m4570a(arrayList2, C0682b.b.WORK);
        if (uri.equals(ContactsContract.Contacts.CONTENT_URI)) {
            this.f3529c.m4579a(C0682b.b.PERSONAL, arrayList);
            this.f3529c.m4579a(C0682b.b.WORK, arrayList2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m4570a(List<String> list, C0682b.b bVar) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.addAll(Arrays.asList(it.next().split("\\s*(,|\\s+)\\s*")));
        }
        if (arrayList.size() > 0) {
            Context context = this.f3528b;
            if (context instanceof BlackBerryIME) {
                ((BlackBerryIME) context).m4079aG().m6065a((String[]) arrayList.toArray(new String[0]), bVar);
            }
        }
    }
}
