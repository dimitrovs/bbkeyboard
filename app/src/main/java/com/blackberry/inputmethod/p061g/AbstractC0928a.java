package com.blackberry.inputmethod.p061g;

import android.content.Context;
import com.blackberry.inputmethod.core.C0732s;
import com.blackberry.inputmethod.core.SuggestedWords;
import com.blackberry.inputmethod.p051b.C0624a;
import com.blackberry.nuanceshim.NuanceSDK;
import com.blackberry.nuanceshim.WordInfo;
import java.io.File;

/* JADX INFO: renamed from: com.blackberry.inputmethod.g.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0928a {

    /* JADX INFO: renamed from: a */
    protected final Context f4728a;

    /* JADX INFO: renamed from: b */
    boolean f4729b;

    /* JADX INFO: renamed from: c */
    final File f4730c;

    /* JADX INFO: renamed from: d */
    private NuanceSDK f4731d = C0732s.m4875a();

    AbstractC0928a(Context context) {
        this.f4728a = context;
        this.f4730c = new File(this.f4728a.getFilesDir(), NuanceSDK.DYNAMIC_MODEL_ABSTRACT_DIR);
    }

    /* JADX INFO: renamed from: a */
    void m6039a() {
        if (this.f4729b) {
            this.f4729b = false;
        }
    }

    /* JADX INFO: renamed from: a */
    void m6040a(SuggestedWords.SuggestedWordInfo suggestedWordInfo) {
        WordInfo wordInfo = suggestedWordInfo.f3402i;
        if (wordInfo != null) {
            this.f4731d.selectionListSelectWord(wordInfo.selectionListIndex, true, wordInfo.spell);
        }
    }

    /* JADX INFO: renamed from: b */
    protected void mo6041b() {
        C0624a.m3831b().m3862g();
    }
}
