package com.blackberry.ddt.telemetry;

import com.blackberry.ddt.uapi.Event;

/* JADX INFO: loaded from: classes.dex */
public final class TelemetryConstants {
    public static final String ACTIVITY_NAME = "activityName";
    public static final String APPNAME = "appname";
    public static final String APPVER = "appversion";
    public static final String EVENT_DATA = "event_data";
    public static final String EVENT_DESCRIPTION = "eventDesc";
    public static final String EVENT_ID = "eventid";
    public static final String EVENT_TIME = "time";
    public static final String FUNNEL = "funnel";
    public static final String FUNNEL_EXITED = "funnelExited";
    public static final String FUNNEL_STEP = "funnelstep";
    public static final String TIMEOUT = "timeout";

    public enum EventType {
        CUSTOM(1, "onCustomEvent"),
        APPLICATION_START(2, "onApplicationStart"),
        APPLICATION_END(3, "onApplicationEnd"),
        APPLICATION_FOREGROUND(4, "onApplicationForeground"),
        APPLICATION_BACKGROUND(5, "onApplicationBackground"),
        APPLICATION_ERROR(6, "onApplicationError"),
        APPLICATION_INSTALLED(7, "onApplicationInstalled"),
        APPLICATION_UNINSTALLED(8, "onApplicationUninstalled"),
        APPLICATION_CHANGED(9, "onApplicationChanged"),
        STRUCTURED(10, "onStructuredEvent"),
        ACTIVITY_START(11, "onActivityStart"),
        ACTIVITY_END(12, "onActivityEnd"),
        ACTIVITY_PAUSE(13, "onActivityPause"),
        SESSION_START(14, "sessionStartEvent"),
        SESSION_END(15, "sessionEndEvent"),
        INVALID(Integer.MAX_VALUE, "invalid");


        /* JADX INFO: renamed from: a */
        private String mEventTypeName;

        /* JADX INFO: renamed from: b */
        private Event f2974b;

        EventType(int i, String str) {
            this.mEventTypeName = str;
            this.f2974b = new Event(1073741824 | i);
        }

        public int getEventTypeId() {
            return this.f2974b.getEventTypeId();
        }

        public String getEventTypeName() {
            return this.mEventTypeName;
        }

        public static EventType fromEventTypeString(String str) {
            switch (str) {
                case "onCustomEvent":
                    return CUSTOM;
                case "onApplicationStart":
                    return APPLICATION_START;
                case "onApplicationEnd":
                    return APPLICATION_END;
                case "onApplicationForeground":
                    return APPLICATION_FOREGROUND;
                case "onApplicationBackground":
                    return APPLICATION_BACKGROUND;
                case "onApplicationError":
                    return APPLICATION_ERROR;
                case "onApplicationInstalled":
                    return APPLICATION_INSTALLED;
                case "onApplicationUninstalled":
                    return APPLICATION_UNINSTALLED;
                case "onApplicationChanged":
                    return APPLICATION_CHANGED;
                case "onStructuredEvent":
                    return STRUCTURED;
                case "onActivityStart":
                    return ACTIVITY_START;
                case "onActivityEnd":
                    return ACTIVITY_END;
                case "onActivityPause":
                    return ACTIVITY_PAUSE;
                case "sessionStartEvent":
                    return SESSION_START;
                case "sessionEndEvent":
                    return SESSION_END;
                default:
                    return INVALID;
            }
        }
    }

    private TelemetryConstants() {
        throw new AssertionError("Cannot instantiate TelemetryConstants");
    }
}
