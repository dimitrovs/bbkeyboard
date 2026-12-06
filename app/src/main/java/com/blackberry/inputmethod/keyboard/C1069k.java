package com.blackberry.inputmethod.keyboard;

import android.os.Handler;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.settings.SettingsValues;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.k */
/* JADX INFO: loaded from: classes.dex */
public class C1069k {

    /* JADX INFO: renamed from: b */
    private final long f6302b;

    /* JADX INFO: renamed from: c */
    private a f6303c;

    /* JADX INFO: renamed from: a */
    private int f6301a = 0;

    /* JADX INFO: renamed from: d */
    private final Handler f6304d = new Handler();

    /* JADX INFO: renamed from: e */
    private final Runnable f6305e = new Runnable() { // from class: com.blackberry.inputmethod.keyboard.k.1
        @Override // java.lang.Runnable
        public void run() {
            C1069k.this.f6301a = 2;
            C1069k.this.f6303c.mo6377a();
        }
    };

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.k$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo6377a();
    }

    public C1069k() {
        SettingsValues current = Settings.getInstance().getCurrent();
        this.f6302b = current == null ? 300L : current.f4165z;
    }

    /* JADX INFO: renamed from: a */
    public void m7471a() {
        m7472a(this.f6302b);
    }

    /* JADX INFO: renamed from: a */
    public void m7472a(long j) {
        if (this.f6301a != 0) {
            throw new IllegalStateException("Timer is already running!");
        }
        if (this.f6303c == null) {
            throw new IllegalStateException("Listener was never instantiated!");
        }
        this.f6301a = 1;
        this.f6304d.removeCallbacks(this.f6305e);
        this.f6304d.postDelayed(this.f6305e, j);
    }

    /* JADX INFO: renamed from: b */
    public void m7474b() {
        if (this.f6301a == 0) {
            return;
        }
        this.f6301a = 0;
        this.f6304d.removeCallbacks(this.f6305e);
    }

    /* JADX INFO: renamed from: a */
    public void m7473a(a aVar) {
        this.f6303c = aVar;
    }

    /* JADX INFO: renamed from: c */
    public int m7475c() {
        return this.f6301a;
    }
}
