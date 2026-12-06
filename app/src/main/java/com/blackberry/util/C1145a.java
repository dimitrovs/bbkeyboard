package com.blackberry.util;

import java.io.IOException;

import java.io.File;

/* JADX INFO: renamed from: com.blackberry.util.a */
/* JADX INFO: loaded from: classes.dex */
public class C1145a {
    @Deprecated
    /* JADX INFO: renamed from: a */
    public static File m8049a(String str) throws IOException {
        String[] strArrSplit = str.split("\\.(?=[^\\.]+$)");
        return File.createTempFile(strArrSplit[0], "." + strArrSplit[1], new File("/data/data/com.blackberry.ddt/ss/storage/"));
    }
}
