package com.blackberry.ddt;

import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class DdtInputStream {

    /* JADX INFO: renamed from: a */
    private InputStream f2906a;

    /* JADX INFO: renamed from: b */
    private String f2907b;

    /* JADX INFO: renamed from: c */
    private String f2908c;

    public DdtInputStream(InputStream inputStream, String str) {
        this(inputStream, str, "plain/text");
    }

    public DdtInputStream(InputStream inputStream, String str, String str2) {
        this.f2906a = inputStream;
        this.f2907b = str;
        this.f2908c = str2;
    }

    public InputStream getInputStream() {
        return this.f2906a;
    }

    public String getFileName() {
        return this.f2907b;
    }

    public String getMimeType() {
        return this.f2908c;
    }

    public String toString() {
        return super.toString() + "\nstream: " + this.f2906a + "\nfileName: " + this.f2907b + "\nmimeType: " + this.f2908c + "\n================\n";
    }
}
