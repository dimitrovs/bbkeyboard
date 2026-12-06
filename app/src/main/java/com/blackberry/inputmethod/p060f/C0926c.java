package com.blackberry.inputmethod.p060f;

import android.util.Log;
import com.blackberry.inputmethod.core.BlackBerryIME;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.settings.SettingsValues;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.keyboard.KeyboardActionListener;

/* JADX INFO: renamed from: com.blackberry.inputmethod.f.c */
/* JADX INFO: loaded from: classes.dex */
public class C0926c implements C0925b.a {

    /* JADX INFO: renamed from: a */
    private static final String f4718a = "c";

    /* JADX INFO: renamed from: b */
    private C0925b f4719b;

    /* JADX INFO: renamed from: c */
    private SettingsValues f4720c;

    /* JADX INFO: renamed from: d */
    private final BlackBerryIME f4721d;

    /* JADX INFO: renamed from: e */
    private final KeyboardActionListener f4722e;

    public C0926c(BlackBerryIME blackBerryIME, KeyboardActionListener keyboardActionListener) {
        this.f4721d = blackBerryIME;
        this.f4722e = keyboardActionListener;
    }

    @Override // com.blackberry.inputmethod.p060f.C0925b.a
    /* JADX INFO: renamed from: a */
    public boolean mo6033a(int i, int i2, long j) {
        if (this.f4721d == null) {
            return false;
        }
        if (C0861ab.m5529a(f4718a, 3)) {
            Log.d(f4718a, "onShake type= " + i + ", count=" + i2 + ", eventTime=" + j);
        }
        int iM6034a = m6034a(i);
        int i3 = i == 3 ? this.f4720c.f4130bm : this.f4720c.f4129bl;
        if (iM6034a == 0 || i2 != i3) {
            return false;
        }
        Log.i(f4718a, "Invoking action " + iM6034a + " for shake of type " + i);
        switch (iM6034a) {
            case 1:
                this.f4721d.m4039R();
                return true;
            case 2:
                m6035a(-37, j);
                return true;
            case 3:
                m6035a(-10, j);
                return true;
            case 4:
                m6035a(-26, j);
                return true;
            default:
                Log.w(f4718a, "Unexpected shake action code " + iM6034a + " for type " + i);
                return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private int m6034a(int i) {
        switch (i) {
            case 0:
                return this.f4720c.f4125bh;
            case 1:
                return this.f4720c.f4126bi;
            case 2:
                return this.f4720c.f4127bj;
            case 3:
                return this.f4720c.f4128bk;
            default:
                Log.w(f4718a, "Unknown shake type " + i);
                return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m6035a(int i, long j) {
        this.f4722e.mo4052a(i, -1, -1, j / 1000000, false);
    }

    /* JADX INFO: renamed from: a */
    public void m6036a() {
        this.f4720c = Settings.getInstance().getCurrent();
        if (this.f4720c.f4125bh == 0 && this.f4720c.f4126bi == 0 && this.f4720c.f4127bj == 0 && this.f4720c.f4128bk == 0) {
            C0925b c0925b = this.f4719b;
            if (c0925b != null) {
                c0925b.m6032b();
                this.f4719b = null;
            }
        } else if (this.f4719b == null) {
            this.f4719b = new C0925b(this.f4721d.getApplicationContext(), this);
        }
        C0925b c0925b2 = this.f4719b;
        if (c0925b2 != null) {
            c0925b2.m6031a();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m6037b() {
        C0925b c0925b = this.f4719b;
        if (c0925b != null) {
            c0925b.m6032b();
        }
    }
}
