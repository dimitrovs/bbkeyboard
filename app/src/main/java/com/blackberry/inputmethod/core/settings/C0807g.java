package com.blackberry.inputmethod.core.settings;

import android.content.Context;
import android.content.SharedPreferences;
import android.databinding.ObservableField;
import android.preference.PreferenceManager;
import com.blackberry.basl.PersonalWord;
import com.blackberry.inputmethod.core.utils.C0863ad;
import com.blackberry.inputmethod.p051b.C0624a;
import com.blackberry.inputmethod.p062h.C0933a;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.settings.g */
/* JADX INFO: loaded from: classes.dex */
public class C0807g {

    /* JADX INFO: renamed from: k */
    private static C0807g f4187k;

    /* JADX INFO: renamed from: l */
    private final Context f4198l;

    /* JADX INFO: renamed from: m */
    private final Map<String, Long> f4199m = new HashMap();

    /* JADX INFO: renamed from: n */
    private final C0808h f4200n = new C0808h(C0933a.b.COMMIT_PICK_WORD_COUNT);

    /* JADX INFO: renamed from: o */
    private final C0808h f4201o = new C0808h(C0933a.b.COMMIT_TYPE_WORD_COUNT);

    /* JADX INFO: renamed from: p */
    private final C0808h f4202p = new C0808h(C0933a.b.COMMIT_TYPE_DECIDED_WORD_COUNT);

    /* JADX INFO: renamed from: q */
    private final C0808h f4203q = new C0808h(C0933a.b.GESTURE_FCC_OFF_COUNT);

    /* JADX INFO: renamed from: r */
    private final C0808h f4204r = new C0808h(C0933a.b.GESTURE_FCC_ON_COUNT);

    /* JADX INFO: renamed from: s */
    private final C0808h f4205s = new C0808h(C0933a.b.GESTURE_SWIPE_DELETE_COUNT);

    /* JADX INFO: renamed from: t */
    private final C0808h f4206t = new C0808h(C0933a.b.GESTURE_SWIPE_PREDICTION_COUNT);

    /* JADX INFO: renamed from: u */
    private final C0808h f4207u = new C0808h(C0933a.b.GESTURE_SWIPE_SYMBOL_COUNT);

    /* JADX INFO: renamed from: v */
    private final C0808h f4208v = new C0808h(C0933a.b.PICK_SUGGESTION_FROM_BAR_COUNT);

    /* JADX INFO: renamed from: w */
    private final C0808h f4209w = new C0808h(C0933a.b.SYMBOL_COUNT);

    /* JADX INFO: renamed from: x */
    private final C0808h f4210x = new C0808h(C0933a.b.EMOJI_TYPED_COUNT);

    /* JADX INFO: renamed from: y */
    private final C0808h f4211y = new C0808h(C0933a.b.EMOJI_PREDICTED_COUNT);

    /* JADX INFO: renamed from: a */
    public final ObservableField<String> f4188a = new ObservableField<>("0");

    /* JADX INFO: renamed from: b */
    public final ObservableField<String> f4189b = new ObservableField<>("0");

    /* JADX INFO: renamed from: c */
    public final ObservableField<String> f4190c = new ObservableField<>("0");

    /* JADX INFO: renamed from: d */
    public final ObservableField<String> f4191d = new ObservableField<>("0");

    /* JADX INFO: renamed from: e */
    public final ObservableField<String> f4192e = new ObservableField<>("0");

    /* JADX INFO: renamed from: f */
    public final ObservableField<String> f4193f = new ObservableField<>("0");

    /* JADX INFO: renamed from: g */
    public final ObservableField<String> f4194g = new ObservableField<>("0");

    /* JADX INFO: renamed from: h */
    public final ObservableField<String> f4195h = new ObservableField<>("0");

    /* JADX INFO: renamed from: i */
    public final ObservableField<String> f4196i = new ObservableField<>("0");

    /* JADX INFO: renamed from: j */
    public final ObservableField<String> f4197j = new ObservableField<>("0");

    public C0807g(Context context) {
        this.f4198l = context;
        m5205a(new C0808h[]{this.f4200n, this.f4201o, this.f4202p, this.f4211y, this.f4210x, this.f4204r, this.f4203q, this.f4206t, this.f4205s, this.f4207u, this.f4208v, this.f4209w});
        m5209c();
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C0807g m5204a(Context context) {
        if (context != context.getApplicationContext()) {
            throw new IllegalArgumentException("Application context required.");
        }
        if (f4187k == null) {
            f4187k = new C0807g(context);
        }
        return f4187k;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5211a() {
        return C0863ad.m5540a();
    }

    /* JADX INFO: renamed from: c */
    private void m5209c() {
        String strM5206b;
        String strM5206b2;
        String string = Long.toString(m5202a(3, this.f4200n, this.f4201o, this.f4202p));
        if (!this.f4188a.equals(string)) {
            this.f4188a.set(string);
        }
        String string2 = Long.toString(m5202a(3, this.f4206t, this.f4208v));
        if (!this.f4189b.equals(string2)) {
            this.f4189b.set(string2);
        }
        String string3 = Long.toString(m5202a(3, this.f4202p));
        if (!this.f4190c.equals(string3)) {
            this.f4190c.set(string3);
        }
        long jM5202a = m5202a(0, this.f4200n, this.f4201o, this.f4202p);
        long jM5202a2 = m5202a(1, this.f4200n, this.f4201o, this.f4202p);
        if (jM5202a + jM5202a2 > 0) {
            long jM5203a = m5203a(jM5202a, jM5202a2);
            strM5206b = m5206b(jM5202a, jM5203a);
            strM5206b2 = m5206b(jM5202a2, 100 - jM5203a);
        } else {
            strM5206b = "0";
            strM5206b2 = "0";
        }
        if (!this.f4192e.equals(strM5206b2)) {
            this.f4192e.set(strM5206b2);
        }
        if (!this.f4191d.equals(strM5206b)) {
            this.f4191d.set(strM5206b);
        }
        String string4 = Long.toString(m5202a(3, this.f4204r, this.f4203q, this.f4205s, this.f4206t, this.f4207u));
        if (!this.f4193f.equals(string4)) {
            this.f4193f.set(string4);
        }
        String string5 = Long.toString(m5202a(3, this.f4209w));
        if (!this.f4194g.equals(string5)) {
            this.f4194g.set(string5);
        }
        String string6 = Long.toString(m5202a(3, this.f4210x, this.f4211y));
        if (this.f4195h.equals(string6)) {
            return;
        }
        this.f4195h.set(string6);
    }

    /* JADX INFO: renamed from: a */
    private long m5203a(long j, long j2) {
        long j3 = j2 + j;
        if (j3 > 0) {
            return Math.round((j * 100.0d) / j3);
        }
        return 0L;
    }

    /* JADX INFO: renamed from: b */
    private String m5206b(long j, long j2) {
        return Long.toString(j) + " (" + Long.toString(j2) + "%)";
    }

    /* JADX INFO: renamed from: a */
    private long m5202a(int i, C0808h... c0808hArr) {
        int length = c0808hArr.length;
        long j = 0;
        int i2 = 0;
        while (i2 < length) {
            long jLongValue = j;
            for (String str : c0808hArr[i2].m5214a(i)) {
                Long l = this.f4199m.get(str);
                if (l != null) {
                    jLongValue += l.longValue();
                }
            }
            i2++;
            j = jLongValue;
        }
        return j;
    }

    /* JADX INFO: renamed from: b */
    static String m5207b(Context context) {
        return context.getPackageName() + "_StatsData";
    }

    /* JADX INFO: renamed from: b */
    public void m5212b() {
        C0624a.m3831b().m3849a(new C0624a.a() { // from class: com.blackberry.inputmethod.core.settings.g.1
            @Override // com.blackberry.inputmethod.p051b.C0624a.a
            /* JADX INFO: renamed from: a */
            public void mo3866a(List<String> list) {
                C0807g.this.f4196i.set(Long.toString(list.size()));
            }
        }, false);
        Map<String, PersonalWord> mapM3861f = C0624a.m3831b().m3861f();
        if (mapM3861f != null) {
            this.f4197j.set(Long.toString(mapM3861f.size()));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m5210a(Map<String, Object> map) {
        Context context = this.f4198l;
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(m5207b(context), 0).edit();
        for (Map.Entry<String, Long> entry : this.f4199m.entrySet()) {
            if (entry.getKey() instanceof String) {
                String key = entry.getKey();
                if (map.get(key) != null && (map.get(key) instanceof Long)) {
                    long jLongValue = ((Long) map.get(key)).longValue();
                    if (jLongValue > 0) {
                        long jLongValue2 = jLongValue + this.f4199m.get(key).longValue();
                        this.f4199m.put(key, Long.valueOf(jLongValue2));
                        editorEdit.putLong(key, jLongValue2);
                    }
                }
            }
        }
        m5209c();
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: a */
    private void m5205a(C0808h[] c0808hArr) {
        m5208b(c0808hArr);
        Context context = this.f4198l;
        SharedPreferences sharedPreferences = context.getSharedPreferences(m5207b(context), 0);
        for (C0808h c0808h : c0808hArr) {
            for (String str : c0808h.m5213a()) {
                this.f4199m.put(str, Long.valueOf(sharedPreferences.getLong(str, 0L)));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m5208b(C0808h[] c0808hArr) {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.f4198l);
        SharedPreferences.Editor editorEdit = defaultSharedPreferences.edit();
        Context context = this.f4198l;
        SharedPreferences sharedPreferences = context.getSharedPreferences(m5207b(context), 0);
        SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
        for (C0808h c0808h : c0808hArr) {
            for (String str : c0808h.m5213a()) {
                if (defaultSharedPreferences.contains(str)) {
                    editorEdit2.putLong(str, defaultSharedPreferences.getLong(str, 0L) + sharedPreferences.getLong(str, 0L));
                    editorEdit.remove(str);
                }
            }
            editorEdit2.apply();
            editorEdit.apply();
        }
    }
}
