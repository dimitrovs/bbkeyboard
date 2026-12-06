package com.blackberry.inputmethod.keyboard.inputboard;

import android.graphics.Bitmap;
import java.util.Locale;
import org.jsoup.select.Elements;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.inputboard.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1014l {

    /* JADX INFO: renamed from: f */
    private static final String f5818f = String.format(Locale.getDefault(), "meta[property=og:%s]", "title");

    /* JADX INFO: renamed from: g */
    private static final String f5819g = String.format(Locale.getDefault(), "meta[property=og:%s]", "image");

    /* JADX INFO: renamed from: h */
    private static final String f5820h = String.format(Locale.getDefault(), "meta[property=og:%s]", "description");

    /* JADX INFO: renamed from: a */
    private String f5821a;

    /* JADX INFO: renamed from: b */
    private String f5822b;

    /* JADX INFO: renamed from: c */
    private String f5823c;

    /* JADX INFO: renamed from: d */
    private Bitmap f5824d;

    /* JADX INFO: renamed from: e */
    private String f5825e;

    /* JADX INFO: renamed from: a */
    public void m7072a(Document document) {
        Elements elementsC;
        if (document == null || (elementsC = document.select("meta[property^=og:]")) == null) {
            return;
        }
        Element elementFirst = elementsC.select(f5818f).first();
        Element elementFirst2 = elementsC.select(f5819g).first();
        Element elementFirst3 = elementsC.select(f5820h).first();
        if (elementFirst != null) {
            this.f5822b = elementFirst.attr("content");
        }
        if (elementFirst2 != null) {
            this.f5823c = elementFirst2.attr("content");
        }
        if (elementFirst3 != null) {
            this.f5825e = elementFirst3.attr("content");
        }
    }

    /* JADX INFO: renamed from: a */
    public String m7069a() {
        return this.f5822b;
    }

    /* JADX INFO: renamed from: b */
    public String m7073b() {
        return this.f5821a;
    }

    /* JADX INFO: renamed from: a */
    public void m7071a(String str) {
        this.f5821a = str;
    }

    /* JADX INFO: renamed from: c */
    public String m7075c() {
        return this.f5823c;
    }

    /* JADX INFO: renamed from: b */
    public void m7074b(String str) {
        this.f5823c = str;
    }

    /* JADX INFO: renamed from: d */
    public Bitmap m7076d() {
        return this.f5824d;
    }

    /* JADX INFO: renamed from: a */
    public void m7070a(Bitmap bitmap) {
        this.f5824d = bitmap;
    }
}
