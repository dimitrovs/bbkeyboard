package com.blackberry.ddt.telemetry.exceptions;

/* JADX INFO: loaded from: classes.dex */
public class EventValidationException extends Exception {
    public static final int ERR_INVALID_APPNAME = -2;
    public static final int ERR_INVALID_APPVER = -3;
    public static final int ERR_INVALID_ARGS = -5;
    public static final int ERR_INVALID_EVENTTIME = -4;
    public static final int ERR_INVALID_FUNNELNAME = -6;
    public static final int ERR_INVALID_TIMEOUT = -7;
    public static final int ERR_RESERVED_ATTRIBUTE = -8;
    public static final int ERR_UNKNOWN = -1;

    /* JADX INFO: renamed from: a */
    private int mErrorCode;

    public EventValidationException() {
        this(-1);
    }

    public EventValidationException(int i) {
        super("error code is " + i);
        this.mErrorCode = i;
    }

    public EventValidationException(int i, String str) {
        super(str);
        this.mErrorCode = i;
    }

    public int getErrorCode() {
        return this.mErrorCode;
    }
}
