package com.blackberry.ddt.telemetry;

import android.os.RemoteException;
import android.os.UserHandle;
import com.blackberry.ddt.telemetry.exceptions.EventValidationException;
import com.blackberry.ddt.uapi.DDTError;
import com.blackberry.ddt.uapi.Logger;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class EventBuilder {

    /* JADX INFO: renamed from: b */
    private String f2961b;

    /* JADX INFO: renamed from: c */
    private String f2962c;

    /* JADX INFO: renamed from: d */
    private String f2963d;
    protected TelemetryEvent mEvent;

    /* JADX INFO: renamed from: e */
    private String f2964e = null;

    /* JADX INFO: renamed from: f */
    private Integer f2965f = null;

    /* JADX INFO: renamed from: g */
    private Boolean f2966g = null;

    /* JADX INFO: renamed from: a */
    private boolean f2960a = false;

    protected EventBuilder(TelemetryConstants.EventType eventType, ClientInfo clientInfo) {
        this.f2961b = clientInfo.getApplicationName();
        this.f2962c = clientInfo.getApplicationVersion();
        this.f2963d = eventType.getEventTypeName();
        this.mEvent = new TelemetryEvent(eventType, clientInfo);
    }

    public EventBuilder setFunnel(String str) {
        this.f2964e = str;
        return this;
    }

    public EventBuilder setFunnelStep(int i) {
        this.f2965f = Integer.valueOf(i);
        return this;
    }

    public EventBuilder setFunnelExited(boolean z) {
        this.f2966g = Boolean.valueOf(z);
        return this;
    }

    public EventBuilder setAttribute(String str, Object obj) {
        if (obj == null) {
            return this;
        }
        this.mEvent.setAttribute(str, obj);
        return this;
    }

    public EventBuilder setAttributes(Map<String, Object> map) {
        if (map == null || map.isEmpty()) {
            return this;
        }
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj != null) {
                this.mEvent.setAttribute(str, obj);
            }
        }
        return this;
    }

    public final boolean sendEvent() throws RemoteException {
        return !sendEventAsUser(null).isError();
    }

    public DDTError sendEventAsUser(UserHandle userHandle) throws RemoteException {
        if (!this.f2960a) {
            return DDTError.INVALID;
        }
        if (userHandle == null) {
            return this.mEvent.send();
        }
        return this.mEvent.sendAsUser(userHandle);
    }

    public String toString() {
        return this.mEvent.toString();
    }

    public Object getAttribute(String str) {
        return this.mEvent.getAttribute(str);
    }

    /* JADX INFO: renamed from: a */
    private void m3655a() throws EventValidationException {
        List<String> reservedAttributes = getReservedAttributes();
        Map<String, Object> serializableAttrs = this.mEvent.getSerializableAttrs();
        if (serializableAttrs != null) {
            Iterator<Map.Entry<String, Object>> it = serializableAttrs.entrySet().iterator();
            while (it.hasNext()) {
                String key = it.next().getKey();
                String strValueOf = String.valueOf(serializableAttrs.get(key));
                if (reservedAttributes.contains(key.toLowerCase())) {
                    Logger.m3676e(Logger.LOG_TAG, "Event is invalid: A reserved attribute was set on the event. This is not allowed.");
                    throw new EventValidationException(-8);
                }
                if (m3656a(strValueOf)) {
                    try {
                        new JSONObject(strValueOf);
                    } catch (JSONException unused) {
                        Logger.m3676e(Logger.LOG_TAG, "value " + strValueOf + " is not valid JSON");
                        throw new EventValidationException(-5);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m3656a(String str) {
        return str != null && str.startsWith("{") && str.endsWith("}");
    }

    public EventBuilder build() throws EventValidationException {
        m3655a();
        m3657b();
        String str = (String) this.mEvent.getAttribute(TelemetryConstants.APPNAME);
        if (str == null || str.isEmpty()) {
            Logger.m3676e(Logger.LOG_TAG, "Event is invalid: Null or empty application name in event");
            throw new EventValidationException(-2);
        }
        String str2 = (String) this.mEvent.getAttribute(TelemetryConstants.APPVER);
        if (str2 == null || str2.isEmpty()) {
            Logger.m3676e(Logger.LOG_TAG, "Event is invalid: Null or empty application version in event");
            throw new EventValidationException(-3);
        }
        Boolean bool = (Boolean) this.mEvent.getAttribute(TelemetryConstants.FUNNEL_EXITED);
        Integer num = (Integer) this.mEvent.getAttribute(TelemetryConstants.FUNNEL_STEP);
        String str3 = (String) this.mEvent.getAttribute(TelemetryConstants.FUNNEL);
        if (str3 != null && str3.isEmpty()) {
            Logger.m3676e(Logger.LOG_TAG, "Event is invalid: The funnel name is empty in event");
            throw new EventValidationException(-6);
        }
        if (num != null && str3 == null) {
            Logger.m3676e(Logger.LOG_TAG, "Event is invalid: The funnel step was set, but funnel name is not set or is empty in event");
            throw new EventValidationException(-6);
        }
        if (bool != null && (str3 == null || num == null)) {
            Logger.m3676e(Logger.LOG_TAG, "Event is invalid: Funnel exited is set but funnel name or step is not");
            throw new EventValidationException(-6);
        }
        this.f2960a = true;
        return this;
    }

    /* JADX INFO: renamed from: b */
    private void m3657b() {
        setAttribute(TelemetryConstants.APPNAME, this.f2961b);
        setAttribute(TelemetryConstants.APPVER, this.f2962c);
        setAttribute(TelemetryConstants.EVENT_ID, this.f2963d);
        String str = this.f2964e;
        if (str != null) {
            setAttribute(TelemetryConstants.FUNNEL, str);
        }
        Integer num = this.f2965f;
        if (num != null) {
            setAttribute(TelemetryConstants.FUNNEL_STEP, num);
        }
        Boolean bool = this.f2966g;
        if (bool != null) {
            setAttribute(TelemetryConstants.FUNNEL_EXITED, bool);
        }
        Logger.m3674d(Logger.LOG_TAG, "EventBuilder - Completed setReservedAttributesOnEvent");
    }

    public List<String> getReservedAttributes() {
        List<String> listAsList = Arrays.asList(TelemetryConstants.APPNAME.toLowerCase(), TelemetryConstants.APPVER.toLowerCase(), TelemetryConstants.EVENT_ID.toLowerCase(), TelemetryConstants.EVENT_TIME.toLowerCase(), TelemetryConstants.FUNNEL.toLowerCase(), TelemetryConstants.FUNNEL_STEP.toLowerCase());
        Logger.m3680v(Logger.LOG_TAG, "EventBuilder.getReservedAttributes()  - # Total Reserved Attributes=" + listAsList.size());
        return listAsList;
    }
}
