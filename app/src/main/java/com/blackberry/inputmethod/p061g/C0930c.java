package com.blackberry.inputmethod.p061g;

import android.content.Context;
import android.util.Log;
import com.blackberry.inputmethod.core.C0732s;
import com.blackberry.inputmethod.core.enterprise.C0689b;
import com.blackberry.nuanceshim.NuanceSDK;
import java.io.File;
import java.util.Iterator;

/* JADX INFO: renamed from: com.blackberry.inputmethod.g.c */
/* JADX INFO: loaded from: classes.dex */
public class C0930c extends AbstractC0928a {

    /* JADX INFO: renamed from: d */
    protected static final String f4756d = "c";

    /* JADX INFO: renamed from: e */
    private C0689b f4757e;

    public C0930c(Context context, C0689b c0689b) {
        super(context);
        this.f4757e = c0689b;
    }

    @Override // com.blackberry.inputmethod.p061g.AbstractC0928a
    /* JADX INFO: renamed from: b */
    protected void mo6041b() {
        super.mo6041b();
        final NuanceSDK nuanceSDKM4875a = C0732s.m4875a();
        if (nuanceSDKM4875a.isManaged() && nuanceSDKM4875a.copyDLMFile()) {
            final String dLMFilePath = nuanceSDKM4875a.getDLMFilePath();
            this.f4757e.m4630a(this.f4728a, nuanceSDKM4875a.getTempFolderName(), new String[]{dLMFilePath}, new C0689b.c() { // from class: com.blackberry.inputmethod.g.c.1
                @Override // com.blackberry.inputmethod.core.enterprise.C0689b.c
                /* JADX INFO: renamed from: a */
                public void mo4634a(C0689b.b bVar, String str) {
                    if (bVar != C0689b.b.RESULT_OK) {
                        Log.e(C0930c.f4756d, "Failed to copy dynamic model files to work profile");
                    }
                    nuanceSDKM4875a.removeFileFromTempFolder(dLMFilePath);
                }
            });
        } else {
            Log.e(f4756d, "Failed to make a copy of current DLM file.");
        }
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
