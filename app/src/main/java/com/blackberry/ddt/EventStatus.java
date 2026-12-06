package com.blackberry.ddt;

import android.util.SparseArray;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class EventStatus {
    public static final int CORRUPTED = 11;
    public static final int CSO_WAIT_USER_UPDATE = 10;
    public static final int DO_NOT_TRANSMIT = 5;
    public static final int GC_REMOVED = 6;
    public static final int IN_PROGRESS = 2;
    public static final int NOT_TRANSMITTED = 1;
    public static final int RAMDUMP_DO_NOT_TRANSMIT = 8;
    public static final int RAMDUMP_WAIT_USER_ACCEPT = 7;
    public static final int SERVER_ERROR = 4;
    public static final int TRANSMITTED = 3;
    public static final int USER_CANCELED = 9;

    /* JADX INFO: renamed from: a */
    private static final List<Integer> f2913a = Arrays.asList(1, 5, 7, 9, 10);

    /* JADX INFO: renamed from: b */
    private static SparseArray<String> f2914b = new SparseArray<>();

    static {
        f2914b.put(1, "NOT_TRANSMITTED");
        f2914b.put(2, "IN_PROGRESS");
        f2914b.put(3, "TRANSMITTED");
        f2914b.put(4, "SERVER_ERROR");
        f2914b.put(5, "DO_NOT_TRANSMIT");
        f2914b.put(6, "GC_REMOVED");
        f2914b.put(7, "RAMDUMP_WAIT_USER_ACCEPT");
        f2914b.put(8, "RAMDUMP_DO_NOT_TRANSMIT");
        f2914b.put(9, "USER_CANCELED");
        f2914b.put(10, "CSO_WAIT_USER_UPDATE");
        f2914b.put(11, "CORRUPTED");
    }

    public static boolean isValid(int i) {
        return f2914b.get(i) != null;
    }

    public static String getStatusNameById(int i) {
        return f2914b.get(i, String.format("UNKNOWN ID (%d)", Integer.valueOf(i)));
    }

    public static boolean isAllowedStatus(int i) {
        return f2913a.contains(Integer.valueOf(i));
    }
}
