package com.blackberry.ddt.uapi;

import com.blackberry.ddt.telemetry.exceptions.EventValidationException;
import java.util.EnumSet;

/* JADX INFO: loaded from: classes.dex */
public enum DDTError {
    EVENT_QUEUED(2, "Event Queued"),
    NO_ERROR(0, "No error"),
    SEND_EVENT_ERROR(-1, "An error occurred attempting to send an event to the Service"),
    BIND_TO_SERVICE_ERROR(-2, "Failed to bind to the Service"),
    SEND_REMOTE_EXCEPTION_ERROR(-3, "Remote Exception occurred during sending event"),
    EVENT_DATA_ERROR(-4, "Invalid Event data"),
    EVENT_HANDLER_ERROR(-5, "Event Handler not instantiated"),
    SEND_SECURITY_EXCEPTION_ERROR(-6, "Security Exception occurred during sending event"),
    TELEMETRY_CONSENT_NOT_GRANTED(-7, "Telemetry consent has not been granted"),
    INVALID(-8, "Invalid error");


    /* JADX INFO: renamed from: a */
    private int mErrCode;

    /* JADX INFO: renamed from: b */
    private EnumSet f2983b = EnumSet.allOf(DDTErrorDomain.class);

    /* JADX INFO: renamed from: c */
    private String mDescription;

    public enum DDTErrorDomain {
        DIAGNOSTICS,
        TELEMETRY
    }

    DDTError(int i, String str) {
        this.mErrCode = i;
        this.mDescription = str;
    }

    public int getErrCode() {
        return this.mErrCode;
    }

    public boolean isError() {
        return this.mErrCode < 0;
    }

    public String getDescription() {
        return this.mDescription;
    }

    /* JADX INFO: renamed from: of */
    public boolean m3668of(DDTErrorDomain dDTErrorDomain) {
        return this.f2983b.contains(dDTErrorDomain);
    }

    /* JADX INFO: renamed from: a */
    void m3667a(String str) {
        if (str != null) {
            this.mDescription = str;
        }
    }

    /* JADX INFO: renamed from: a */
    void m3666a(DDTErrorDomain dDTErrorDomain) {
        this.f2983b = EnumSet.noneOf(DDTErrorDomain.class);
        this.f2983b.add(dDTErrorDomain);
    }

    public static String getDescriptionForErrId(int i) {
        if (i == 2) {
            return EVENT_QUEUED.getDescription();
        }
        switch (i) {
            case EventValidationException.ERR_INVALID_TIMEOUT /* -7 */:
                return TELEMETRY_CONSENT_NOT_GRANTED.getDescription();
            case EventValidationException.ERR_INVALID_FUNNELNAME /* -6 */:
                return SEND_SECURITY_EXCEPTION_ERROR.getDescription();
            case EventValidationException.ERR_INVALID_ARGS /* -5 */:
                return EVENT_HANDLER_ERROR.getDescription();
            case EventValidationException.ERR_INVALID_EVENTTIME /* -4 */:
                return EVENT_DATA_ERROR.getDescription();
            case EventValidationException.ERR_INVALID_APPVER /* -3 */:
                return SEND_REMOTE_EXCEPTION_ERROR.getDescription();
            case EventValidationException.ERR_INVALID_APPNAME /* -2 */:
                return BIND_TO_SERVICE_ERROR.getDescription();
            case EventValidationException.ERR_UNKNOWN /* -1 */:
                return SEND_EVENT_ERROR.getDescription();
            case 0:
                return NO_ERROR.getDescription();
            default:
                return INVALID.getDescription();
        }
    }
}
