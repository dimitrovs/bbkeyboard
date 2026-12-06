package com.blackberry.inputmethod.core.p075d.p057a;

import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.d.a.b */
/* JADX INFO: loaded from: classes.dex */
// Source of contact names for the contacts dictionary. The second source, the contacts of a work
// profile read through the BlackBerry Hybrid Agent, was removed; WORK is kept only as a value.
public class C0682b {

    /* JADX INFO: renamed from: e */
    private final RunnableC0684d f3542e;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.d.a.b$a */
    interface a {
        /* JADX INFO: renamed from: a */
        void mo4569a(b bVar);
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.d.a.b$b */
    public enum b {
        PERSONAL,
        WORK,
        ALL
    }

    public C0682b(Context context) {
        this.f3542e = new RunnableC0684d(context);
    }

    /* JADX INFO: renamed from: a */
    ArrayList<String> m4575a(b bVar, Uri uri) {
        ArrayList<String> arrayList = new ArrayList<>();
        synchronized (this) {
            if (bVar == b.PERSONAL || bVar == b.ALL) {
                arrayList.addAll(this.f3542e.m4587a(uri));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    void m4578a(a aVar) {
        synchronized (this) {
            this.f3542e.m4589a(aVar);
        }
    }

    /* JADX INFO: renamed from: a */
    void m4579a(b bVar, ArrayList<String> arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        synchronized (this) {
            if (bVar == b.PERSONAL) {
                this.f3542e.m4590a(arrayList);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    void m4576a() {
        synchronized (this) {
            this.f3542e.m4588a();
        }
    }
}
