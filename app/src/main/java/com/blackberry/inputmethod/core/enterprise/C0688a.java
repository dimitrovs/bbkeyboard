package com.blackberry.inputmethod.core.enterprise;

import android.content.Context;
import android.net.Uri;
import android.os.Process;
import android.support.v4.content.FileProvider;
import android.util.Log;
import android.view.inputmethod.InputBinding;
import java.io.File;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.enterprise.a */
/* JADX INFO: loaded from: classes.dex */
// The work-profile bridge that lived here (BlackBerry Hybrid Agent) was removed; only the two
// helpers that do not need it are left.
public final class C0688a {

    /* JADX INFO: renamed from: a */
    private static final String f3577a = "a";

    private C0688a() {
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4621a(InputBinding inputBinding) {
        return ((Process.myUid() & 16711680) == 0) && !((inputBinding.getUid() & 16711680) == 0);
    }

    /* JADX INFO: renamed from: a */
    public static Uri m4617a(Context context, String str, String str2) {
        File file = new File(new File(context.getFilesDir(), str), str2);
        try {
            return FileProvider.getUriForFile(context, "com.blackberry.keyboard.fileprovider", file);
        } catch (IllegalArgumentException unused) {
            Log.e(f3577a, "the selected file can't be shared: " + file.getAbsolutePath());
            return null;
        }
    }
}
