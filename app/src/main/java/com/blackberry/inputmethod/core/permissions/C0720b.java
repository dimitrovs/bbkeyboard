package com.blackberry.inputmethod.core.permissions;

import android.app.Activity;
import android.content.Context;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.permissions.b */
/* JADX INFO: loaded from: classes.dex */
public class C0720b {

    /* JADX INFO: renamed from: d */
    private static C0720b f3748d;

    /* JADX INFO: renamed from: a */
    private int f3749a;

    /* JADX INFO: renamed from: b */
    private final Context f3750b;

    /* JADX INFO: renamed from: c */
    private final Map<Integer, a> f3751c = new HashMap();

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.permissions.b$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo4820a(boolean z, boolean z2);
    }

    public C0720b(Context context) {
        this.f3750b = context;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C0720b m4823a(Context context) {
        if (f3748d == null) {
            f3748d = new C0720b(context);
        }
        return f3748d;
    }

    /* JADX INFO: renamed from: a */
    private synchronized int m4822a() {
        int i;
        i = this.f3749a + 1;
        this.f3749a = i;
        return i;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m4825a(a aVar, Activity activity, String... strArr) {
        List<String> listM4826a = C0721c.m4826a(this.f3750b, strArr);
        if (listM4826a.isEmpty()) {
            return;
        }
        int iM4822a = m4822a();
        String[] strArr2 = (String[]) listM4826a.toArray(new String[listM4826a.size()]);
        this.f3751c.put(Integer.valueOf(iM4822a), aVar);
        if (activity != null) {
            C0721c.m4827a(activity, iM4822a, strArr2);
        } else {
            PermissionsActivity.run(this.f3750b, iM4822a, strArr2);
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m4824a(int i, String[] strArr, int[] iArr, boolean z) {
        if (this.f3751c.containsKey(Integer.valueOf(i))) {
            a aVar = this.f3751c.get(Integer.valueOf(i));
            this.f3751c.remove(Integer.valueOf(i));
            aVar.mo4820a(C0721c.m4831a(iArr), z);
        }
    }
}
