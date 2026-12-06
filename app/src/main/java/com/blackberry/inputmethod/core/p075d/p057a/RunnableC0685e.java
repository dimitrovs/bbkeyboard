package com.blackberry.inputmethod.core.p075d.p057a;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.SystemClock;
import android.provider.ContactsContract;
import com.blackberry.inputmethod.core.enterprise.C0688a;
import com.blackberry.inputmethod.core.permissions.C0721c;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.core.utils.ExecutorUtils;
import com.blackberry.profile.C1142d;
import com.blackberry.profile.C1144f;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.d.a.e */
/* JADX INFO: loaded from: classes.dex */
public class RunnableC0685e implements Runnable {

    /* JADX INFO: renamed from: a */
    private static final String f3561a = "e";

    /* JADX INFO: renamed from: b */
    private final Context f3562b;

    /* JADX INFO: renamed from: c */
    private final AtomicBoolean f3563c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d */
    private ContentObserver f3564d;

    /* JADX INFO: renamed from: e */
    private C0682b.a f3565e;

    /* JADX INFO: renamed from: f */
    private int f3566f;

    /* JADX INFO: renamed from: g */
    private int f3567g;

    public RunnableC0685e(Context context) {
        this.f3562b = context;
    }

    /* JADX INFO: renamed from: a */
    public void m4597a(C0682b.a aVar) {
        if (!C0721c.m4832b(this.f3562b, "android.permission.READ_CONTACTS")) {
            C0861ab.m5532c(f3561a, "No permission to read contacts. Not registering the observer.");
            return;
        }
        if (this.f3564d != null) {
            C0861ab.m5530b(f3561a, "Content observer already exists, unregister Observer");
            m4596a();
        }
        C0861ab.m5530b(f3561a, "registerObserver()");
        this.f3565e = aVar;
        this.f3564d = new ContentObserver(null) { // from class: com.blackberry.inputmethod.core.d.a.e.1
            @Override // android.database.ContentObserver
            public void onChange(boolean z) {
                ExecutorUtils.getExecutor("Sync Contacts").execute(RunnableC0685e.this);
            }
        };
        Context context = this.f3562b;
        C1142d.m8004a(context, C0688a.m4624c(context).f6833a, ContactsContract.Contacts.CONTENT_URI, true, this.f3564d);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!C0721c.m4832b(this.f3562b, "android.permission.READ_CONTACTS")) {
            C0861ab.m5532c(f3561a, "No permission to read contacts. Not updating the contacts.");
            m4596a();
        } else {
            if (!this.f3563c.compareAndSet(false, true)) {
                C0861ab.m5530b(f3561a, "run() : Already running. Don't waste time checking again.");
                return;
            }
            if (m4593d()) {
                C0861ab.m5530b(f3561a, "run() : Contacts have changed. Notifying listeners.");
                this.f3565e.mo4569a(C0682b.b.WORK);
            }
            this.f3563c.set(false);
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m4593d() {
        if (!C0721c.m4832b(this.f3562b, "android.permission.READ_CONTACTS")) {
            C0861ab.m5532c(f3561a, "No permission to read contacts. Marking contacts as not changed.");
            return false;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        int iM4594e = m4594e();
        if (iM4594e > 10000) {
            return false;
        }
        if (iM4594e != m4599b()) {
            C0861ab.m5530b(f3561a, "haveContentsChanged() : Count changed from " + m4599b() + " to " + iM4594e);
            return true;
        }
        if (m4595a(ContactsContract.Contacts.CONTENT_URI).hashCode() != m4600c()) {
            return true;
        }
        C0861ab.m5530b(f3561a, "haveContentsChanged() : No change detected in " + (SystemClock.uptimeMillis() - jUptimeMillis) + " ms)");
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m4596a() {
        C1144f c1144fM4624c = C0688a.m4624c(this.f3562b);
        if (this.f3564d == null || c1144fM4624c == null) {
            return;
        }
        C1142d.m8003a(this.f3562b, c1144fM4624c.f6833a, this.f3564d);
    }

    /* JADX INFO: renamed from: a */
    void m4598a(ArrayList<String> arrayList) {
        this.f3566f = m4594e();
        this.f3567g = arrayList.hashCode();
    }

    /* JADX INFO: renamed from: a */
    ArrayList<String> m4595a(Uri uri) {
        Context context = this.f3562b;
        Cursor cursorM8000a = C1142d.m8000a(context, C0688a.m4624c(context), uri, C0683c.f3551a, null, null, null);
        try {
            return C0683c.m4580a(cursorM8000a);
        } finally {
            if (cursorM8000a != null) {
                cursorM8000a.close();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    int m4599b() {
        return this.f3566f;
    }

    /* JADX INFO: renamed from: c */
    int m4600c() {
        return this.f3567g;
    }

    /* JADX INFO: renamed from: e */
    private int m4594e() {
        try {
            return C0683c.m4584b(C1142d.m8000a(this.f3562b, C0688a.m4624c(this.f3562b), ContactsContract.Contacts.CONTENT_URI, C0683c.f3552b, null, null, null));
        } catch (SQLiteException e) {
            C0861ab.m5531b(f3561a, e, "SQLiteException in the remote Contacts process.");
            return 0;
        }
    }
}
