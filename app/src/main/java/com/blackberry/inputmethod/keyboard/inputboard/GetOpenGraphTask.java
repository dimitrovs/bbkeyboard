package com.blackberry.inputmethod.keyboard.inputboard;

import android.os.AsyncTask;
import android.util.Patterns;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.p062h.C0940h;
import org.jsoup.Jsoup;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.inputboard.h */
/* JADX INFO: loaded from: classes.dex */
public class GetOpenGraphTask extends AsyncTask<Void, Void, Void> {

    /* JADX INFO: renamed from: a */
    private final C1014l f5798a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1003a f5799b;

    /* JADX INFO: renamed from: c */
    private final C0940h f5800c;

    public GetOpenGraphTask(C1014l c1014l, InterfaceC1003a interfaceC1003a, C0940h c0940h) {
        this.f5798a = c1014l;
        this.f5799b = interfaceC1003a;
        this.f5800c = c0940h;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Void doInBackground(Void... voidArr) {
        C1014l c1014l = this.f5798a;
        if (c1014l == null || c1014l.m7073b() == null) {
            return null;
        }
        String strM7078b = C1015m.m7078b(this.f5798a.m7073b());
        try {
            C0861ab.m5530b("GetOpenGraphTask", "Attempting to fetch from: " + strM7078b);
            this.f5798a.m7072a(Jsoup.connect(strM7078b).userAgent("Mozilla/5.0 AppleWebKit/534.30 (KHTML, like Gecko) Chrome/12.0.742.122 Safari/534.30").get());
            return null;
        } catch (Exception e) {
            C0861ab.m5530b("GetOpenGraphTask", "Unable to fetch open graph metadata from the url: " + this.f5798a.m7073b() + "\n" + e.getMessage());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(Void r2) {
        String strM7075c;
        C1014l c1014l = this.f5798a;
        if (c1014l != null && (strM7075c = c1014l.m7075c()) != null && Patterns.WEB_URL.matcher(strM7075c).matches() && this.f5799b != null) {
            this.f5800c.m6167b().m6132g();
            this.f5799b.mo6940a();
        } else {
            C0861ab.m5530b("GetOpenGraphTask", "Nothing was fetched");
        }
    }
}
