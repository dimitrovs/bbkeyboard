package com.blackberry.inputmethod.core.p075d.p057a;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.SystemClock;
import android.provider.ContactsContract;
import com.blackberry.inputmethod.core.permissions.C0721c;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.core.utils.ExecutorUtils;
import com.blackberry.util.C1146b;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.d.a.d */
/* JADX INFO: loaded from: classes.dex */
public class RunnableC0684d implements Runnable {

    /* JADX INFO: renamed from: a */
    private static final String f3553a = "d";

    /* JADX INFO: renamed from: b */
    private final Context f3554b;

    /* JADX INFO: renamed from: c */
    private final AtomicBoolean f3555c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d */
    private ContentObserver f3556d;

    /* JADX INFO: renamed from: e */
    private C0682b.a f3557e;

    /* JADX INFO: renamed from: f */
    private int f3558f;

    /* JADX INFO: renamed from: g */
    private int f3559g;

    public RunnableC0684d(Context context) {
        this.f3554b = context;
    }

    /* JADX INFO: renamed from: a */
    public void m4589a(C0682b.a aVar) {
        if (!C0721c.m4832b(this.f3554b, "android.permission.READ_CONTACTS")) {
            C0861ab.m5532c(f3553a, "No permission to read contacts. Not registering the observer.");
            return;
        }
        if (this.f3556d != null) {
            C0861ab.m5530b(f3553a, "Content observer already exists, unregister Observer");
            m4588a();
        }
        C0861ab.m5530b(f3553a, "registerObserver()");
        this.f3557e = aVar;
        this.f3556d = new ContentObserver(null) { // from class: com.blackberry.inputmethod.core.d.a.d.1
            @Override // android.database.ContentObserver
            public void onChange(boolean z) {
                ExecutorUtils.getExecutor("Sync Contacts").execute(RunnableC0684d.this);
            }
        };
        this.f3554b.getContentResolver().registerContentObserver(ContactsContract.Contacts.CONTENT_URI, true, this.f3556d);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!C0721c.m4832b(this.f3554b, "android.permission.READ_CONTACTS")) {
            C0861ab.m5532c(f3553a, "No permission to read contacts. Not updating the contacts.");
            m4588a();
        } else {
            if (!this.f3555c.compareAndSet(false, true)) {
                C0861ab.m5530b(f3553a, "run() : Already running. Don't waste time checking again.");
                return;
            }
            if (m4585d()) {
                C0861ab.m5530b(f3553a, "run() : Contacts have changed. Notifying listeners.");
                this.f3557e.mo4569a(C0682b.b.PERSONAL);
            }
            this.f3555c.set(false);
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m4585d() {
        if (!C0721c.m4832b(this.f3554b, "android.permission.READ_CONTACTS")) {
            C0861ab.m5532c(f3553a, "No permission to read contacts. Marking contacts as not changed.");
            return false;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        int iM4586e = m4586e();
        if (iM4586e > 10000) {
            return false;
        }
        if (iM4586e != m4591b()) {
            C0861ab.m5530b(f3553a, "haveContentsChanged() : Count changed from " + m4591b() + " to " + iM4586e);
            return true;
        }
        if (m4587a(ContactsContract.Contacts.CONTENT_URI).hashCode() != m4592c()) {
            return true;
        }
        C0861ab.m5530b(f3553a, "haveContentsChanged() : No change detected in " + (SystemClock.uptimeMillis() - jUptimeMillis) + " ms)");
        return false;
    }

    /* JADX INFO: renamed from: a */
    ArrayList<String> m4587a(Uri uri) {
        ArrayList<String> arrayListM4580a;
        try {
            Cursor cursorQuery = this.f3554b.getContentResolver().query(ContactsContract.Contacts.CONTENT_URI, C0683c.f3551a, null, null, null);
            if (cursorQuery != null) {
                try {
                    arrayListM4580a = C0683c.m4580a(cursorQuery);
                    cursorQuery.close();
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            } else {
                arrayListM4580a = null;
            }
            return arrayListM4580a == null ? new ArrayList<>() : arrayListM4580a;
        } catch (SQLiteException e) {
            C1146b.m8053b(f3553a, "Error fetching valid names from contacts.", e);
            return new ArrayList<>();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m4588a() {
        if (this.f3556d == null) {
            return;
        }
        this.f3554b.getContentResolver().unregisterContentObserver(this.f3556d);
    }

    /* JADX INFO: renamed from: a */
    void m4590a(ArrayList<String> arrayList) {
        this.f3558f = m4586e();
        this.f3559g = arrayList.hashCode();
    }

    /* JADX INFO: renamed from: b */
    int m4591b() {
        return this.f3558f;
    }

    /* JADX INFO: renamed from: c */
    int m4592c() {
        return this.f3559g;
    }

    /* JADX INFO: renamed from: e */
    private int m4586e() {
        try {
            return C0683c.m4584b(this.f3554b.getContentResolver().query(ContactsContract.Contacts.CONTENT_URI, C0683c.f3552b, null, null, null));
        } catch (SQLiteException e) {
            C0861ab.m5531b(f3553a, e, "SQLiteException in the remote Contacts process.");
            return 0;
        }
    }
}
