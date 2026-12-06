package com.blackberry.inputmethod.p062h;

import android.os.SystemClock;
import android.util.Log;
import java.util.HashMap;

/* JADX INFO: renamed from: com.blackberry.inputmethod.h.c */
/* JADX INFO: loaded from: classes.dex */
public class C0935c {

    /* JADX INFO: renamed from: a */
    private static final HashMap<String, b> f4855a = new HashMap<>();

    /* JADX INFO: renamed from: b */
    private static int f4856b = 1000;

    /* JADX INFO: renamed from: c */
    private static a f4857c = new a() { // from class: com.blackberry.inputmethod.h.c.1
        @Override // com.blackberry.inputmethod.p062h.C0935c.a
        /* JADX INFO: renamed from: a */
        public void mo6089a(String str, long j, long j2, double d, long j3, long j4) {
            Log.i("PerfTimer(" + str + ")", "time=" + j + ", count=" + j2 + ", average=" + d + ", high=" + j3 + ", low=" + j4);
        }
    };

    /* JADX INFO: renamed from: d */
    private long f4858d;

    /* JADX INFO: renamed from: e */
    private String f4859e;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.h.c$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo6089a(String str, long j, long j2, double d, long j3, long j4);
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.h.c$b */
    private static class b {

        /* JADX INFO: renamed from: a */
        public long f4860a;

        /* JADX INFO: renamed from: b */
        public double f4861b;

        /* JADX INFO: renamed from: c */
        public long f4862c;

        /* JADX INFO: renamed from: d */
        public long f4863d;

        private b() {
            this.f4860a = 0L;
            this.f4861b = 0.0d;
            this.f4862c = Long.MIN_VALUE;
            this.f4863d = Long.MAX_VALUE;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b clone() {
            b bVar = new b();
            bVar.f4860a = this.f4860a;
            bVar.f4861b = this.f4861b;
            bVar.f4862c = this.f4862c;
            bVar.f4863d = this.f4863d;
            return bVar;
        }
    }

    public C0935c(String str) {
        this(str, SystemClock.uptimeMillis());
    }

    public C0935c(String str, long j) {
        this.f4859e = str;
        this.f4858d = j;
    }

    /* JADX INFO: renamed from: a */
    public void m6086a() {
        m6085a(this.f4859e, SystemClock.uptimeMillis() - this.f4858d);
    }

    /* JADX INFO: renamed from: b */
    public void m6088b() {
        m6087a(SystemClock.uptimeMillis());
    }

    /* JADX INFO: renamed from: a */
    public void m6087a(long j) {
        this.f4858d = j;
    }

    /* JADX INFO: renamed from: a */
    private static synchronized void m6085a(String str, long j) {
        b bVar = f4855a.get(str);
        if (bVar == null) {
            bVar = new b();
            f4855a.put(str, bVar);
        }
        bVar.f4860a++;
        if (j < bVar.f4863d) {
            bVar.f4863d = j;
        }
        if (j > bVar.f4862c) {
            bVar.f4862c = j;
        }
        bVar.f4861b = ((bVar.f4861b * (bVar.f4860a - 1)) + j) / bVar.f4860a;
        if (f4857c != null && f4856b > 0 && bVar.f4860a % ((long) f4856b) == 0) {
            f4857c.mo6089a(str, j, bVar.f4860a, bVar.f4861b, bVar.f4862c, bVar.f4863d);
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m6084a(a aVar) {
        f4857c = aVar;
    }
}
