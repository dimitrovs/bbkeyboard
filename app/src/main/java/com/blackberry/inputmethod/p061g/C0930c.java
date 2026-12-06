package com.blackberry.inputmethod.p061g;

import android.content.Context;
import com.blackberry.nuanceshim.NuanceSDK;
import java.io.File;
import java.util.Iterator;

/* JADX INFO: renamed from: com.blackberry.inputmethod.g.c */
/* JADX INFO: loaded from: classes.dex */
// The learned-words model of a work profile. Copying it to the work profile went through the
// BlackBerry Hybrid Agent and was removed, so this model is never activated now.
public class C0930c extends AbstractC0928a {
    public C0930c(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: a */
    static void m6070a(Context context) {
        File file = new File(context.getFilesDir(), NuanceSDK.DYNAMIC_MODEL_ABSTRACT_DIR);
        Iterator<String> it = C0929b.f4732a.iterator();
        while (it.hasNext()) {
            File file2 = new File(file, it.next());
            if (file2.exists()) {
                file2.delete();
            }
        }
        C0929b.f4732a.clear();
    }
}
