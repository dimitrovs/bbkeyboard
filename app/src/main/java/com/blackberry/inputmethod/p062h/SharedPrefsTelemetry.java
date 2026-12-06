package com.blackberry.inputmethod.p062h;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Log;
import com.blackberry.inputmethod.core.utils.C0861ab;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.blackberry.inputmethod.h.g */
/* JADX INFO: loaded from: classes.dex */
public class SharedPrefsTelemetry {

    /* JADX INFO: renamed from: a */
    a f4888a = new a();

    /* JADX INFO: renamed from: b */
    private C0940h f4889b;

    /* JADX INFO: renamed from: c */
    private SharedPreferences f4890c;

    /* JADX INFO: renamed from: d */
    private Map<String, Object> f4891d;

    /* JADX INFO: renamed from: e */
    private Map<String, ?> f4892e;

    /* JADX INFO: renamed from: f */
    private Set<String> f4893f;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.h.g$a */
    class a implements SharedPreferences.OnSharedPreferenceChangeListener {
        a() {
        }

        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            Object obj = SharedPrefsTelemetry.this.f4890c.getAll().get(str);
            Object obj2 = SharedPrefsTelemetry.this.f4891d.get(str);
            C0861ab.m5530b("SharedPrefsTelemetry", "change " + str + " = " + obj2 + " -> " + obj);
            SharedPrefsTelemetry.this.f4891d.put(str, obj);
            SharedPrefsTelemetry.this.m6143a(str, obj2, obj);
        }
    }

    public SharedPrefsTelemetry(C0940h c0940h, Set<String> set) {
        this.f4889b = c0940h;
        this.f4890c = PreferenceManager.getDefaultSharedPreferences(c0940h.m6155a());
        this.f4891d = (Map<String, Object>) this.f4890c.getAll();
        this.f4893f = set;
        this.f4892e = new HashMap(this.f4891d);
    }

    /* JADX INFO: renamed from: a */
    void m6143a(String str, Object obj, Object obj2) {
        HashMap map = new HashMap();
        Object objM6139a = m6139a(str, obj);
        Object objM6139a2 = m6139a(str, obj2);
        map.put("key", str);
        map.put("old-value", objM6139a);
        map.put("new-value", objM6139a2);
        map.put("type", m6140a(objM6139a2));
        this.f4889b.m6166a("settings", "changed", map);
    }

    /* JADX INFO: renamed from: a */
    public void m6142a() {
        this.f4890c.registerOnSharedPreferenceChangeListener(this.f4888a);
    }

    /* JADX INFO: renamed from: b */
    public void m6144b() {
        this.f4890c.unregisterOnSharedPreferenceChangeListener(this.f4888a);
    }

    /* JADX INFO: renamed from: c */
    public void m6145c() {
        Map<String, ?> mapM6141a = m6141a(this.f4892e);
        this.f4889b.m6166a("settings", "state", mapM6141a);
        Log.d("SharedPrefsTelemetry", "state: " + mapM6141a);
    }

    /* JADX INFO: renamed from: a */
    Object m6139a(String str, Object obj) {
        return (str == null || str.length() == 0 || (obj instanceof Boolean) || (obj instanceof Float) || (obj instanceof Integer) || (obj instanceof Long) || this.f4893f.contains(str)) ? obj : "[NOT_WHITELISTED]";
    }

    /* JADX INFO: renamed from: a */
    public Map<String, ?> m6141a(Map<String, ?> map) {
        HashMap map2 = new HashMap(map);
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            map2.put(entry.getKey(), m6139a(entry.getKey(), entry.getValue()));
            map2.put(((Object) entry.getKey()) + "_type", m6140a(entry.getValue()));
        }
        return map2;
    }

    /* JADX INFO: renamed from: a */
    String m6140a(Object obj) {
        if (obj instanceof Boolean) {
            return "boolean";
        }
        if (obj instanceof Float) {
            return "float";
        }
        if (obj instanceof Integer) {
            return "int";
        }
        if (obj instanceof Long) {
            return "long";
        }
        if (obj instanceof String) {
            return "String";
        }
        return obj instanceof Set ? "Set" : "UNKNOWN";
    }
}
