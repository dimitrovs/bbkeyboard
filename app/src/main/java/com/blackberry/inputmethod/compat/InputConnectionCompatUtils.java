package com.blackberry.inputmethod.compat;

import android.view.inputmethod.InputConnection;

/* JADX INFO: renamed from: com.blackberry.inputmethod.compat.f */
/* JADX INFO: loaded from: classes.dex */
public final class InputConnectionCompatUtils {

    /* JADX INFO: renamed from: a */
    private static final CompatUtils.ClassWrapper sInputConnectionType = new CompatUtils.ClassWrapper(InputConnection.class);

    /* JADX INFO: renamed from: b */
    private static final CompatUtils.ToBooleanMethodWrapper sRequestCursorUpdatesMethod = sInputConnectionType.getPrimitiveMethod("requestCursorUpdates", false, Integer.TYPE);

    /* JADX INFO: renamed from: a */
    public static boolean isRequestCursorUpdatesAvailable() {
        return sRequestCursorUpdatesMethod != null;
    }

    /* JADX INFO: renamed from: a */
    private static boolean requestCursorUpdatesImpl(InputConnection inputConnection, int i) {
        if (isRequestCursorUpdatesAvailable()) {
            return sRequestCursorUpdatesMethod.invoke(inputConnection, Integer.valueOf(i));
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean requestCursorUpdates(InputConnection inputConnection, boolean z, boolean z2) {
        return requestCursorUpdatesImpl(inputConnection, (z ? 2 : 0) | (z2 ? 1 : 0));
    }
}
