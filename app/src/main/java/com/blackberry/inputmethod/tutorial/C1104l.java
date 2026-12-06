package com.blackberry.inputmethod.tutorial;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.settings.SettingsValues;
import com.blackberry.inputmethod.p062h.C0940h;

/* JADX INFO: renamed from: com.blackberry.inputmethod.tutorial.l */
/* JADX INFO: loaded from: classes.dex */
public class C1104l {

    /* JADX INFO: renamed from: c */
    private static C1106n mUiForTesting;

    /* JADX INFO: renamed from: a */
    C1103k f6575a;

    /* JADX INFO: renamed from: b */
    public C1106n f6576b;

    /* JADX INFO: renamed from: d */
    private Intent f6577d;

    /* JADX INFO: renamed from: e */
    private int f6578e;

    /* JADX INFO: renamed from: f */
    private int f6579f;

    /* JADX INFO: renamed from: g */
    private C0940h f6580g;

    /* JADX INFO: renamed from: h */
    private a f6581h = new a();

    public C1104l(Context context, String str, int i, int i2, long j, long j2, int i3, int i4, C0940h c0940h, boolean z) {
        this.f6575a = new C1103k(context, str, i2, j, j2, i3, i4, z);
        this.f6579f = i;
        this.f6580g = c0940h;
    }

    public C1104l(Context context, String str, int i, int i2, long j, long j2, int i3, int i4, boolean z, C0940h c0940h, Intent intent, int i5) {
        this.f6575a = new C1103k(context, str, i2, j, j2, i3, i4, z);
        this.f6579f = i;
        this.f6580g = c0940h;
        this.f6577d = intent;
        this.f6578e = i5;
    }

    /* JADX INFO: renamed from: a */
    public void m7806a(int i) {
        this.f6579f = i;
    }

    /* JADX INFO: renamed from: a */
    public boolean m7810a() {
        return this.f6575a.m7783a() > 0 && this.f6575a.m7786b() >= this.f6575a.m7783a();
    }

    /* JADX INFO: renamed from: a */
    public void m7807a(Context context) {
        m7808a(context, 0);
    }

    /* JADX INFO: renamed from: a */
    public void m7808a(Context context, int i) {
        SettingsValues current = Settings.getInstance().getCurrent();
        if (m7819e()) {
            return;
        }
        if (!current.mSuggestionsEnabledPerUserSettings || current.mHasCustomKeyPreviewAnimationParams) {
            this.f6575a.m7788c();
            if (m7818d() && m7810a()) {
                m7816c(context, i);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m7813b(Context context, int i) {
        SettingsValues current = Settings.getInstance().getCurrent();
        if (m7819e()) {
            return;
        }
        if (!current.mSuggestionsEnabledPerUserSettings || current.mHasCustomKeyPreviewAnimationParams) {
            this.f6575a.m7788c();
            if (m7818d() && m7810a()) {
                m7817d(context, i);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m7811b() {
        this.f6575a.m7790d();
    }

    /* JADX INFO: renamed from: c */
    public void m7814c() {
        this.f6575a.m7791e();
    }

    /* JADX INFO: renamed from: d */
    public boolean m7818d() {
        long jM7794h;
        if (Settings.getInstance().getCurrent().mHasKeyboardResize) {
            return true;
        }
        int iM7799m = this.f6575a.m7799m();
        if (iM7799m <= 0) {
            jM7794h = this.f6575a.m7793g();
        } else {
            long j = iM7799m;
            jM7794h = (this.f6575a.m7792f().equalsIgnoreCase("Onboarding") && iM7799m == 2) ? (j * this.f6575a.m7794h()) - 172800000 : this.f6575a.m7794h() * j;
        }
        return jM7794h <= 0 || this.f6575a.m7795i() + jM7794h <= System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: b */
    public void m7812b(Context context) {
        SettingsValues current = Settings.getInstance().getCurrent();
        if (!current.mSuggestionsEnabledPerUserSettings || current.mHasCustomKeyPreviewAnimationParams) {
            this.f6575a.m7787b(context);
            this.f6580g.m6165a("actioned", this.f6575a.m7792f(), this.f6575a.m7799m(), this.f6575a.m7797k());
            if (m7819e()) {
                C1105m.m7822a().m7826b();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    void m7815c(Context context) {
        while (!m7819e()) {
            this.f6575a.m7787b(context);
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m7819e() {
        return this.f6575a.m7797k() >= this.f6575a.m7796j();
    }

    @UsedForTesting
    public static void setUiForTesting(C1106n c1106n) {
        mUiForTesting = c1106n;
    }

    /* JADX INFO: renamed from: c */
    public void m7816c(Context context, int i) {
        C1106n c1106n = mUiForTesting;
        if (c1106n == null) {
            c1106n = new C1106n();
        }
        this.f6576b = c1106n;
        if (this.f6577d != null && this.f6578e != 0) {
            this.f6576b.m7851a(m7804a(context, this.f6576b));
        }
        this.f6576b.m7847a(this.f6579f);
        this.f6581h.m7821a(context.getApplicationContext());
        this.f6576b.m7852a(this.f6581h);
        this.f6576b.m7849a(context, i);
        this.f6575a.m7789c(context);
        this.f6575a.m7801o();
        this.f6580g.m6165a("show", this.f6575a.m7792f(), this.f6575a.m7799m(), this.f6575a.m7797k());
        this.f6575a.m7784a(context);
        this.f6575a.m7791e();
        if (this.f6575a.m7799m() >= this.f6575a.m7800n()) {
            m7815c(context);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m7817d(Context context, int i) {
        C1106n c1106n = mUiForTesting;
        if (c1106n == null) {
            c1106n = new C1106n(true);
        }
        this.f6576b = c1106n;
        this.f6576b.m7850a(context, this.f6577d, i);
        this.f6581h.m7821a(context.getApplicationContext());
        this.f6575a.m7789c(context);
        this.f6580g.m6165a("show", this.f6575a.m7792f(), this.f6575a.m7799m(), this.f6575a.m7797k());
        this.f6575a.m7784a(context);
        this.f6575a.m7791e();
        if (this.f6575a.m7799m() >= this.f6575a.m7800n()) {
            m7815c(context);
        }
    }

    /* JADX INFO: renamed from: a */
    private Button m7804a(final Context context, final C1106n c1106n) {
        Button button = new Button(context);
        button.setText(this.f6578e);
        button.setTextColor(-1);
        button.setAllCaps(false);
        button.setBackgroundColor(0);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.blackberry.inputmethod.tutorial.l.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                c1106n.m7857e();
                context.startActivity(C1104l.this.f6577d);
                C1104l.this.f6580g.m6165a("linkFollowed", C1104l.this.f6575a.m7792f(), C1104l.this.f6575a.m7799m(), C1104l.this.f6575a.m7797k());
            }
        });
        return button;
    }

    /* JADX INFO: renamed from: a */
    public void m7809a(C1106n c1106n) {
        c1106n.m7857e();
        this.f6580g.m6165a("linkFollowed", this.f6575a.m7792f(), this.f6575a.m7799m(), this.f6575a.m7797k());
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.tutorial.l$a */
    private class a implements C1106n.a {

        /* JADX INFO: renamed from: b */
        private Context f6586b;

        private a() {
        }

        /* JADX INFO: renamed from: a */
        public void m7821a(Context context) {
            this.f6586b = context;
        }

        @Override // com.blackberry.inputmethod.tutorial.C1106n.a
        /* JADX INFO: renamed from: a */
        public void mo7820a() {
            if (this.f6586b != null) {
                C1104l.this.f6580g.m6165a("dismissed", C1104l.this.f6575a.m7792f(), C1104l.this.f6575a.m7799m(), C1104l.this.f6575a.m7797k());
                C1104l.this.m7815c(this.f6586b);
            }
            this.f6586b = null;
        }
    }
}
