package com.blackberry.ddt.telemetry;

/* JADX INFO: loaded from: classes.dex */
public class ClientInfo {

    /* JADX INFO: renamed from: a */
    private final String mApplicationName;

    /* JADX INFO: renamed from: b */
    private final String mApplicationVersion;

    public ClientInfo(String str, String str2) {
        this.mApplicationVersion = str2;
        this.mApplicationName = str;
    }

    public String getApplicationName() {
        return this.mApplicationName;
    }

    public String getApplicationVersion() {
        return this.mApplicationVersion;
    }
}
