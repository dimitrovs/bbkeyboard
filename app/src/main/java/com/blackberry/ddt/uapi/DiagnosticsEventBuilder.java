package com.blackberry.ddt.uapi;

import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class DiagnosticsEventBuilder {
    private DiagnosticsEventBuilder() {
    }

    public static Event createEventHeader(int i) {
        if (i < 0 || i > 16383) {
            return null;
        }
        return new Event(i | Event.DIAGNOSTICS_EVENTTYPE_MASK);
    }

    public static Event createEventHeaderWithPayload(int i, String str, List<Integer> list) {
        Event eventCreateEventHeader = createEventHeader(i);
        if (eventCreateEventHeader == null) {
            return eventCreateEventHeader;
        }
        if (m3673a(str)) {
            eventCreateEventHeader.setAttribute(DiagnosticsConstants.COMMAND, str);
        }
        if (list != null && !list.isEmpty()) {
            eventCreateEventHeader.setAttribute(DiagnosticsConstants.DETAILS, list);
        }
        return eventCreateEventHeader;
    }

    public static Event createEventAttachment(int i, long j, String str) {
        if (!m3673a(str) || j <= 0) {
            return null;
        }
        Event eventCreateEventHeader = createEventHeader(i);
        if (eventCreateEventHeader == null) {
            return eventCreateEventHeader;
        }
        eventCreateEventHeader.setAttribute(DiagnosticsConstants.EUID, Long.valueOf(j));
        eventCreateEventHeader.setAttribute(DiagnosticsConstants.COMMAND, str);
        return eventCreateEventHeader;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m3673a(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        try {
            if (new JSONArray(str).length() != 0) {
                return true;
            }
            Logger.m3676e(Logger.LOG_TAG, "Empty json array");
            return false;
        } catch (JSONException e) {
            Logger.m3676e(Logger.LOG_TAG, e.toString());
            return false;
        }
    }
}
