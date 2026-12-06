package com.blackberry.inputmethod.core;

import android.view.InputEvent;
import com.blackberry.inputmethod.core.utils.C0861ab;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.f */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC0690f {
    UNKNOWN("Unknown", 0),
    INTERNAL("Internal", 1),
    SOFTWARE("Software", 2),
    EXTERNAL("External", 3),
    HARDWARE("Hardware", 4);


    /* JADX INFO: renamed from: h */
    private static final String f3596h = EnumC0690f.class.getSimpleName();

    /* JADX INFO: renamed from: f */
    private final String f3598f;

    /* JADX INFO: renamed from: g */
    private final int f3599g;

    EnumC0690f(String str, int i) {
        this.f3598f = str;
        this.f3599g = i;
    }

    /* JADX INFO: renamed from: a */
    public String m4638a() {
        return this.f3598f;
    }

    /* JADX INFO: renamed from: b */
    public int m4639b() {
        return this.f3599g;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC0690f m4637a(InputEvent inputEvent) {
        int source = inputEvent.getSource();
        if (source == 4098) {
            return SOFTWARE;
        }
        if (source == 1048584) {
            return HARDWARE;
        }
        C0861ab.m5533d(f3596h, "Unknown source: " + inputEvent.getSource());
        return UNKNOWN;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC0690f m4636a(int i) {
        switch (i) {
            case 1:
                return INTERNAL;
            case 2:
                return SOFTWARE;
            case 3:
                return EXTERNAL;
            case 4:
                return HARDWARE;
            default:
                return UNKNOWN;
        }
    }
}
