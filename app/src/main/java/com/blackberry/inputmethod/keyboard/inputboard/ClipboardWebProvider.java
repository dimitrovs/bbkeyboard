package com.blackberry.inputmethod.keyboard.inputboard;

import android.content.ClipData;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.p052c.ClipboardManagerOnPrimaryClipChangedListenerC0626b;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.keyboard.R;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.inputboard.d */
/* JADX INFO: loaded from: classes.dex */
public class ClipboardWebProvider implements ClipboardManagerOnPrimaryClipChangedListenerC0626b.b {

    /* JADX INFO: renamed from: a */
    private final Map<String, C1014l> f5756a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final int f5757b;

    /* JADX INFO: renamed from: c */
    private final int f5758c;

    /* JADX INFO: renamed from: d */
    private final C0940h f5759d;

    public ClipboardWebProvider(Context context) {
        this.f5759d = C0940h.m6146a(context.getApplicationContext());
        Resources resources = context.getResources();
        this.f5757b = (int) resources.getDimension(R.dimen.config_clipboard_view_clip_data_image_width);
        this.f5758c = (int) resources.getDimension(R.dimen.config_clipboard_view_clip_data_image_height);
    }

    /* JADX INFO: renamed from: a */
    public C1014l m6982a(C1014l c1014l, InterfaceC1003a interfaceC1003a) {
        InterfaceC1003a interfaceC1003aM6979b = m6979b(c1014l, interfaceC1003a);
        if (C1015m.m7077a(c1014l.m7073b())) {
            c1014l.m7074b(c1014l.m7073b());
            interfaceC1003aM6979b.mo6940a();
        } else {
            new GetOpenGraphTask(c1014l, interfaceC1003aM6979b, this.f5759d).execute(new Void[0]);
        }
        return c1014l;
    }

    /* JADX INFO: renamed from: b */
    private InterfaceC1003a m6979b(final C1014l c1014l, final InterfaceC1003a interfaceC1003a) {
        return new InterfaceC1003a() { // from class: com.blackberry.inputmethod.keyboard.inputboard.d.1
            @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1003a
            /* JADX INFO: renamed from: a */
            public void mo6940a() {
                C0861ab.m5530b("ClipboardWebProvider", "Downloading image");
                new AsyncTaskC1007e(ClipboardWebProvider.this.f5757b, ClipboardWebProvider.this.f5758c, c1014l, interfaceC1003a, ClipboardWebProvider.this.f5759d).execute(new Void[0]);
                ClipboardWebProvider.this.f5756a.put(c1014l.m7073b(), c1014l);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public C1014l m6983a(String str) {
        return this.f5756a.get(str);
    }

    /* JADX INFO: renamed from: b */
    public void m6984b(String str) {
        String strTrim;
        C1014l c1014l;
        Bitmap bitmapM7076d;
        if (str == null || (c1014l = this.f5756a.get((strTrim = str.trim()))) == null || (bitmapM7076d = c1014l.m7076d()) == null) {
            return;
        }
        this.f5756a.remove(strTrim);
        bitmapM7076d.recycle();
        C0861ab.m5530b("ClipboardWebProvider", "Removed an image successfully from cache");
    }

    @Override // com.blackberry.inputmethod.p052c.ClipboardManagerOnPrimaryClipChangedListenerC0626b.b
    /* JADX INFO: renamed from: a */
    public void mo3888a(ClipData clipData) {
        m6984b(C1004b.a.m6964a(clipData));
    }
}
