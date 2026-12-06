package com.blackberry.inputmethod.tutorial;

import android.content.Context;
import android.os.Handler;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.tutorial.f */
/* JADX INFO: loaded from: classes.dex */
public class C1098f {

    /* JADX INFO: renamed from: a */
    private C1104l f6547a;

    /* JADX INFO: renamed from: b */
    private b f6548b;

    /* JADX INFO: renamed from: c */
    private b f6549c;

    /* JADX INFO: renamed from: d */
    private Handler f6550d = new Handler();

    /* JADX INFO: renamed from: e */
    private a f6551e = new a();

    public C1098f(Context context, C0940h c0940h) {
        this.f6547a = new C1104l(context, "fcc", R.string.tutorial_fcc, 3, 864000000L, 432000000L, 1, 3, c0940h, false);
    }

    /* JADX INFO: renamed from: a */
    public boolean m7756a() {
        return this.f6547a.m7819e();
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m7755a(Context context, int i, int i2) {
        if (!this.f6547a.m7819e() && this.f6547a.m7818d()) {
            if (this.f6549c == null) {
                this.f6549c = new b();
            }
            this.f6549c.m7759a(i, i2);
            m7754a(context);
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m7754a(Context context) {
        if (this.f6549c == null) {
            return;
        }
        if (!this.f6549c.m7761a(400L)) {
            this.f6551e.m7758a(context);
            this.f6550d.postDelayed(this.f6551e, 400L);
            return;
        }
        if (this.f6548b != null && this.f6548b.m7762a(this.f6549c)) {
            this.f6547a.m7807a(context);
        }
        this.f6548b = this.f6549c;
        this.f6549c = null;
    }

    /* JADX INFO: renamed from: b */
    public void m7757b(Context context) {
        this.f6547a.m7812b(context);
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.tutorial.f$b */
    private static class b {

        /* JADX INFO: renamed from: a */
        int f6554a;

        /* JADX INFO: renamed from: b */
        int f6555b;

        /* JADX INFO: renamed from: c */
        long f6556c;

        /* JADX INFO: renamed from: a */
        boolean m7760a(int i, int i2, int i3) {
            return i2 <= i && i <= i3;
        }

        private b() {
        }

        /* JADX INFO: renamed from: a */
        void m7759a(int i, int i2) {
            this.f6554a = i;
            this.f6555b = i2;
            this.f6556c = System.currentTimeMillis();
        }

        /* JADX INFO: renamed from: a */
        boolean m7761a(long j) {
            return this.f6556c + j < System.currentTimeMillis();
        }

        /* JADX INFO: renamed from: a */
        boolean m7762a(b bVar) {
            int i;
            int i2;
            int i3;
            int i4 = this.f6554a;
            if (i4 == -1 || (i = this.f6555b) == -1 || (i2 = bVar.f6554a) == -1 || (i3 = bVar.f6555b) == -1) {
                return false;
            }
            if (i4 == i2 && i == i3) {
                return true;
            }
            return !(m7760a(bVar.f6554a, this.f6554a, this.f6555b) || m7760a(bVar.f6555b, this.f6554a, this.f6555b) || m7760a(this.f6554a, bVar.f6554a, bVar.f6555b));
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.tutorial.f$a */
    private class a implements Runnable {

        /* JADX INFO: renamed from: a */
        Context f6552a;

        private a() {
        }

        /* JADX INFO: renamed from: a */
        void m7758a(Context context) {
            this.f6552a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            Context context = this.f6552a;
            if (context != null) {
                C1098f.this.m7754a(context);
            }
        }
    }
}
