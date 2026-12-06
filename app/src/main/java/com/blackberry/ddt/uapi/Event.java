package com.blackberry.ddt.uapi;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class Event {
    public static final int DIAGNOSTICS_EVENTTYPE_MASK = Integer.MIN_VALUE;
    public static final int TELEMETRY_EVENTTYPE_MASK = 1073741824;

    /* JADX INFO: renamed from: a */
    private int f2990a;

    /* JADX INFO: renamed from: b */
    private Map<String, Object> f2991b;

    public String getCreatorId() {
        return null;
    }

    public Event(Context context) {
        this.f2990a = 0;
        this.f2991b = null;
    }

    public Event(int i) {
        this.f2990a = 0;
        this.f2991b = null;
        this.f2990a = i;
    }

    public boolean isDiagnostics() {
        return (this.f2990a & DIAGNOSTICS_EVENTTYPE_MASK) == Integer.MIN_VALUE;
    }

    public boolean isTelemetry() {
        return (this.f2990a & TELEMETRY_EVENTTYPE_MASK) == 1073741824;
    }

    public int getEventTypeId() {
        boolean zIsDiagnostics = isDiagnostics();
        boolean zIsTelemetry = isTelemetry();
        if (zIsDiagnostics && zIsTelemetry) {
            return (this.f2990a ^ DIAGNOSTICS_EVENTTYPE_MASK) ^ TELEMETRY_EVENTTYPE_MASK;
        }
        if (zIsDiagnostics) {
            return this.f2990a ^ DIAGNOSTICS_EVENTTYPE_MASK;
        }
        if (zIsTelemetry) {
            return this.f2990a ^ TELEMETRY_EVENTTYPE_MASK;
        }
        return this.f2990a;
    }

    public Object getAttribute(String str) {
        Map<String, Object> map = this.f2991b;
        if (map == null || str == null) {
            return null;
        }
        return map.get(str);
    }

    public void setAttribute(String str, Object obj) {
        if (str == null || obj == null) {
            return;
        }
        if (this.f2991b == null) {
            this.f2991b = new LinkedHashMap();
        }
        this.f2991b.put(str, obj);
    }

    public void deleteAttribute(String str) {
        Map<String, Object> map;
        if (str == null || (map = this.f2991b) == null) {
            return;
        }
        map.remove(str);
    }

    public Map<String, Object> getSerializableAttrs() {
        Map<String, Object> map = this.f2991b;
        return map == null ? new LinkedHashMap() : map;
    }
}
