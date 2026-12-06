package com.blackberry.inputmethod.tutorial;

import android.content.Context;
import android.preference.PreferenceManager;
import android.view.inputmethod.CursorAnchorInfo;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.utils.C0860aa;
import com.blackberry.inputmethod.core.utils.C0862ac;
import com.blackberry.inputmethod.core.utils.C0863ad;
import com.blackberry.inputmethod.p062h.C0940h;

/* JADX INFO: renamed from: com.blackberry.inputmethod.tutorial.m */
/* JADX INFO: loaded from: classes.dex */
public final class C1105m {

    /* JADX INFO: renamed from: a */
    private static C1105m f6587a;

    /* JADX INFO: renamed from: b */
    private boolean f6588b;

    /* JADX INFO: renamed from: c */
    private C0940h f6589c;

    /* JADX INFO: renamed from: d */
    private C1116t f6590d;

    /* JADX INFO: renamed from: e */
    private C1097e f6591e;

    /* JADX INFO: renamed from: f */
    private C1098f f6592f;

    /* JADX INFO: renamed from: g */
    private C1094b f6593g;

    /* JADX INFO: renamed from: h */
    private C1102j f6594h;

    /* JADX INFO: renamed from: i */
    private C1093a f6595i;

    /* JADX INFO: renamed from: j */
    private C1100h f6596j;

    /* JADX INFO: renamed from: k */
    private C1101i f6597k;

    /* JADX INFO: renamed from: l */
    private C1112p f6598l;

    /* JADX INFO: renamed from: m */
    private C1113q f6599m;

    /* JADX INFO: renamed from: n */
    private C1107o f6600n;

    /* JADX INFO: renamed from: o */
    private C1115s f6601o;

    /* JADX INFO: renamed from: p */
    private C1114r f6602p;

    /* JADX INFO: renamed from: q */
    private C1096d f6603q;

    /* JADX INFO: renamed from: r */
    private C1099g f6604r;

    /* JADX INFO: renamed from: s */
    private int f6605s;

    /* JADX INFO: renamed from: t */
    private float[] f6606t = new float[9];

    /* JADX INFO: renamed from: a */
    public static C1105m m7822a() {
        return f6587a;
    }

    /* JADX INFO: renamed from: a */
    public static void m7823a(Context context, C0940h c0940h) {
        f6587a = new C1105m(context, c0940h);
    }

    private C1105m(Context context, C0940h c0940h) {
        this.f6589c = c0940h;
        m7827b(context);
    }

    /* JADX INFO: renamed from: a */
    void m7824a(Context context) {
        this.f6598l = new C1112p(context, this.f6589c);
        this.f6599m = new C1113q(context, this.f6589c);
        this.f6600n = new C1107o(context, this.f6589c);
        this.f6601o = new C1115s(context, this.f6589c);
        this.f6602p = new C1114r(context, this.f6589c);
        this.f6603q = new C1096d(context, this.f6589c);
        this.f6604r = new C1099g(context, this.f6589c);
        if (C0863ad.m5540a()) {
            this.f6593g = new C1094b(context, this.f6589c);
            if (C0863ad.m5547c()) {
                this.f6595i = new C1093a(context, this.f6589c);
                this.f6596j = new C1100h(context, this.f6589c);
                this.f6591e = new C1097e(context, this.f6589c);
                this.f6592f = new C1098f(context, this.f6589c);
                if (Settings.m4974V(PreferenceManager.getDefaultSharedPreferences(context), context.getResources())) {
                    this.f6594h = new C1102j(context, this.f6589c);
                }
                this.f6590d = new C1116t(context, this.f6589c);
                this.f6597k = new C1101i(context, this.f6589c);
            }
        }
        this.f6588b = true;
        m7826b();
    }

    /* JADX INFO: renamed from: b */
    void m7827b(Context context) {
        if (this.f6588b || !C0862ac.m5535a(context.getContentResolver())) {
            return;
        }
        m7824a(context);
    }

    /* JADX INFO: renamed from: c */
    void m7829c(Context context) {
        if (this.f6588b) {
            return;
        }
        if (C0860aa.m5508a() || C0862ac.m5535a(context.getContentResolver())) {
            m7824a(context);
        }
    }

    /* JADX INFO: renamed from: b */
    void m7826b() {
        if (this.f6588b) {
            C1116t c1116t = this.f6590d;
            if (c1116t != null && c1116t.m7906a()) {
                this.f6590d = null;
            }
            C1097e c1097e = this.f6591e;
            if (c1097e != null && c1097e.m7753a()) {
                this.f6591e = null;
            }
            C1098f c1098f = this.f6592f;
            if (c1098f != null && c1098f.m7756a()) {
                this.f6592f = null;
            }
            C1094b c1094b = this.f6593g;
            if (c1094b != null && c1094b.m7744a()) {
                this.f6593g = null;
            }
            C1102j c1102j = this.f6594h;
            if (c1102j != null && c1102j.m7779a()) {
                this.f6594h = null;
            }
            C1093a c1093a = this.f6595i;
            if (c1093a != null && c1093a.m7740a()) {
                this.f6595i = null;
            }
            C1100h c1100h = this.f6596j;
            if (c1100h != null && c1100h.m7768a()) {
                this.f6596j = null;
            }
            C1101i c1101i = this.f6597k;
            if (c1101i != null && c1101i.m7773a()) {
                this.f6597k = null;
            }
            C1112p c1112p = this.f6598l;
            if (c1112p != null && c1112p.m7890a()) {
                this.f6598l = null;
            }
            C1113q c1113q = this.f6599m;
            if (c1113q != null && c1113q.m7894a()) {
                this.f6599m = null;
            }
            C1107o c1107o = this.f6600n;
            if (c1107o != null && c1107o.m7865a()) {
                this.f6600n = null;
            }
            C1115s c1115s = this.f6601o;
            if (c1115s != null && c1115s.m7903a()) {
                this.f6601o = null;
            }
            C1114r c1114r = this.f6602p;
            if (c1114r != null && c1114r.m7899a()) {
                this.f6602p = null;
            }
            C1096d c1096d = this.f6603q;
            if (c1096d == null || !c1096d.m7748a()) {
                return;
            }
            this.f6603q = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public C1097e m7830d(Context context) {
        m7827b(context);
        return this.f6591e;
    }

    /* JADX INFO: renamed from: e */
    public C1098f m7831e(Context context) {
        m7827b(context);
        return this.f6592f;
    }

    /* JADX INFO: renamed from: f */
    public C1094b m7832f(Context context) {
        m7827b(context);
        return this.f6593g;
    }

    /* JADX INFO: renamed from: g */
    public C1102j m7833g(Context context) {
        m7827b(context);
        return this.f6594h;
    }

    /* JADX INFO: renamed from: h */
    public C1093a m7834h(Context context) {
        m7827b(context);
        return this.f6595i;
    }

    /* JADX INFO: renamed from: i */
    public C1100h m7835i(Context context) {
        C1098f c1098f = this.f6592f;
        if (c1098f != null && !c1098f.m7756a()) {
            return null;
        }
        m7827b(context);
        return this.f6596j;
    }

    /* JADX INFO: renamed from: j */
    public C1116t m7836j(Context context) {
        m7827b(context);
        return this.f6590d;
    }

    /* JADX INFO: renamed from: k */
    public C1101i m7837k(Context context) {
        m7829c(context);
        return this.f6597k;
    }

    /* JADX INFO: renamed from: l */
    public C1112p m7838l(Context context) {
        m7827b(context);
        return this.f6598l;
    }

    /* JADX INFO: renamed from: m */
    public C1113q m7839m(Context context) {
        m7827b(context);
        return this.f6599m;
    }

    /* JADX INFO: renamed from: n */
    public C1107o m7840n(Context context) {
        m7827b(context);
        return this.f6600n;
    }

    /* JADX INFO: renamed from: o */
    public C1115s m7841o(Context context) {
        m7827b(context);
        return this.f6601o;
    }

    /* JADX INFO: renamed from: p */
    public C1114r m7842p(Context context) {
        m7827b(context);
        return this.f6602p;
    }

    /* JADX INFO: renamed from: q */
    public C1096d m7843q(Context context) {
        m7827b(context);
        return this.f6603q;
    }

    /* JADX INFO: renamed from: r */
    public C1099g m7844r(Context context) {
        m7827b(context);
        return this.f6604r;
    }

    /* JADX INFO: renamed from: c */
    public int m7828c() {
        return this.f6605s;
    }

    /* JADX INFO: renamed from: a */
    public void m7825a(CursorAnchorInfo cursorAnchorInfo) {
        float insertionMarkerHorizontal = cursorAnchorInfo.getInsertionMarkerHorizontal();
        float insertionMarkerBottom = cursorAnchorInfo.getInsertionMarkerBottom();
        cursorAnchorInfo.getMatrix().getValues(this.f6606t);
        float[] fArr = this.f6606t;
        this.f6605s = (int) ((insertionMarkerHorizontal * fArr[3]) + (insertionMarkerBottom * fArr[4]) + fArr[5]);
    }

    /* JADX INFO: renamed from: s */
    public void m7845s(Context context) {
        if (this.f6588b && C0862ac.m5535a(context.getContentResolver())) {
            m7824a(context);
        }
    }
}
