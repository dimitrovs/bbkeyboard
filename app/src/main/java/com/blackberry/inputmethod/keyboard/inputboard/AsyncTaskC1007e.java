package com.blackberry.inputmethod.keyboard.inputboard;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.p062h.C0940h;
import java.net.URL;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.inputboard.e */
/* JADX INFO: loaded from: classes.dex */
public class AsyncTaskC1007e extends AsyncTask<Void, Void, Bitmap> {

    /* JADX INFO: renamed from: a */
    public static final String f5763a = "e";

    /* JADX INFO: renamed from: b */
    private final int f5764b;

    /* JADX INFO: renamed from: c */
    private final int f5765c;

    /* JADX INFO: renamed from: d */
    private final C1014l f5766d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC1003a f5767e;

    /* JADX INFO: renamed from: f */
    private final C0940h f5768f;

    public AsyncTaskC1007e(int i, int i2, C1014l c1014l, InterfaceC1003a interfaceC1003a, C0940h c0940h) {
        this.f5764b = i;
        this.f5765c = i2;
        this.f5766d = c1014l;
        this.f5767e = interfaceC1003a;
        this.f5768f = c0940h;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Bitmap doInBackground(Void... voidArr) {
        C1014l c1014l = this.f5766d;
        if (c1014l == null || c1014l.m7075c() == null) {
            return null;
        }
        try {
            return BitmapFactory.decodeStream(new URL(C1015m.m7078b(this.f5766d.m7075c())).openStream());
        } catch (Exception unused) {
            C0861ab.m5530b(f5763a, "Unable to fetch image from the url: " + this.f5766d.m7075c());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(Bitmap bitmap) {
        if (this.f5766d != null) {
            if (bitmap != null) {
                C0861ab.m5530b(f5763a, "Finished downloading image from: " + this.f5766d.m7075c() + ", total size: " + bitmap.getByteCount() + " bytes");
                this.f5766d.m7070a(m6985b(bitmap));
                bitmap.recycle();
                this.f5768f.m6167b().m6134h();
            } else {
                C0861ab.m5530b(f5763a, "Image download yielded null");
            }
        }
        InterfaceC1003a interfaceC1003a = this.f5767e;
        if (interfaceC1003a != null) {
            interfaceC1003a.mo6940a();
        }
    }

    /* JADX INFO: renamed from: b */
    private Bitmap m6985b(Bitmap bitmap) {
        return Bitmap.createScaledBitmap(bitmap, this.f5764b, this.f5765c, true);
    }
}
