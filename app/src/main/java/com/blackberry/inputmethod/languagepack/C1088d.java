package com.blackberry.inputmethod.languagepack;

import android.content.Context;
import com.blackberry.inputmethod.core.BlackBerryIME;
import com.blackberry.inputmethod.core.utils.C0860aa;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.nuanceshim.C1134a;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: com.blackberry.inputmethod.languagepack.d */
/* JADX INFO: loaded from: classes.dex */
public class C1088d implements C1087c.a {

    /* JADX INFO: renamed from: a */
    private Locale f6520a;

    /* JADX INFO: renamed from: b */
    private Set<Locale> f6521b;

    /* JADX INFO: renamed from: c */
    private final Set<Locale> f6522c = new HashSet();

    /* JADX INFO: renamed from: d */
    private final C1086b f6523d;

    /* JADX INFO: renamed from: e */
    private final Context f6524e;

    /* JADX INFO: renamed from: f */
    private boolean f6525f;

    /* JADX INFO: renamed from: g */
    private final BlackBerryIME.HandlerC0650c f6526g;

    public C1088d(Context context, BlackBerryIME.HandlerC0650c handlerC0650c) {
        this.f6524e = context;
        this.f6526g = handlerC0650c;
        this.f6523d = C1086b.m7667a(context);
        C1087c.m7694a(this);
        this.f6525f = this.f6523d.m7683b(context);
    }

    /* JADX INFO: renamed from: c */
    public void m7720c() {
        C1087c.m7701b(this);
        if (this.f6525f) {
            this.f6523d.m7686c(this.f6524e);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m7719a(Locale locale, Set<Locale> set) {
        boolean z = !(set == null || set.equals(this.f6521b)) || (set == null && this.f6521b != null);
        if ((this.f6520a != locale || z) && !C0860aa.m5509a(locale)) {
            this.f6520a = locale;
            C0861ab.m5532c("LPM", "Changing locale to " + locale.toString());
            this.f6521b = set;
            m7714a(this.f6522c);
            this.f6522c.clear();
            this.f6526g.m4183l();
            if (this.f6523d.m7689e(this.f6520a)) {
                if (!this.f6523d.m7688d(locale)) {
                    C1087c.m7697a(this.f6524e, this.f6520a);
                }
                m7715d();
            } else {
                C0861ab.m5533d("LPM", "No language database support for Locale " + locale);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m7715d() {
        Set<Locale> set = this.f6521b;
        if (set == null || set.isEmpty() || !this.f6523d.m7688d(this.f6520a)) {
            return;
        }
        C0861ab.m5532c("LPM", "Subtype has additional locales" + this.f6521b.toString());
        for (Locale locale : this.f6521b) {
            if (!this.f6523d.m7689e(locale)) {
                C0861ab.m5533d("LPM", "No language database support for Locale " + locale);
            } else if (!this.f6523d.m7688d(locale)) {
                C0861ab.m5532c("LPM", "downloading additional locale " + locale.toString());
                this.f6522c.add(locale);
                C1087c.m7697a(this.f6524e, locale);
            } else {
                C0861ab.m5532c("LPM", "ready to load additional locale " + locale.toString());
                this.f6526g.m4181j();
            }
        }
    }

    @Override // com.blackberry.inputmethod.languagepack.C1087c.a
    /* JADX INFO: renamed from: a */
    public void mo7711a() {
        if (this.f6520a == null) {
            return;
        }
        m7716e();
        m7715d();
    }

    /* JADX INFO: renamed from: a */
    public int m7717a(Locale locale) {
        if (C0860aa.m5509a(locale)) {
            return 1;
        }
        if (!this.f6523d.m7689e(locale)) {
            return 0;
        }
        if (this.f6523d.m7688d(locale)) {
            return 1;
        }
        return this.f6523d.m7684b(locale) ? 2 : 3;
    }

    /* JADX INFO: renamed from: e */
    private void m7716e() {
        if (this.f6523d.m7688d(this.f6520a)) {
            return;
        }
        C1087c.m7697a(this.f6524e, this.f6520a);
    }

    @Override // com.blackberry.inputmethod.languagepack.C1087c.a
    /* JADX INFO: renamed from: a */
    public void mo7712a(C1089e c1089e, C1134a.c.a aVar) {
        if (this.f6520a == null) {
            return;
        }
        if (aVar != C1134a.c.a.SUCCESS) {
            this.f6526g.m4182k();
            return;
        }
        if (c1089e.m7729a(this.f6520a)) {
            this.f6526g.m4175d();
            m7715d();
            return;
        }
        for (Locale locale : this.f6522c) {
            if (c1089e.m7729a(locale)) {
                C0861ab.m5532c("LPM", "ready to load additional locale " + locale.toLanguageTag());
                this.f6526g.m4181j();
            }
        }
    }

    @Override // com.blackberry.inputmethod.languagepack.C1087c.a
    /* JADX INFO: renamed from: b */
    public void mo7713b() {
        Locale locale = this.f6520a;
        if (locale != null && this.f6523d.m7688d(locale)) {
            C0861ab.m5532c("LPM", "Installed language available, resetting main dict");
            this.f6526g.m4175d();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m7718a(Context context) {
        if (this.f6523d.m7682b()) {
            return;
        }
        C0861ab.m5533d("LPM", "Forcing boot complete");
        this.f6523d.m7687d(context);
    }

    /* JADX INFO: renamed from: a */
    private void m7714a(Set<Locale> set) {
        this.f6523d.m7678a(set);
    }
}
