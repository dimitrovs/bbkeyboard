package com.blackberry.inputmethod.core.multilanguageinput;

import android.view.inputmethod.InputMethodSubtype;
import com.blackberry.inputmethod.core.utils.C0859a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.multilanguageinput.e */
/* JADX INFO: loaded from: classes.dex */
public class C0710e implements Comparable<C0710e> {

    /* JADX INFO: renamed from: a */
    private static final String f3685a = "e";

    /* JADX INFO: renamed from: b */
    private final C0711f f3686b;

    /* JADX INFO: renamed from: c */
    private final ArrayList<C0711f> f3687c;

    /* JADX INFO: renamed from: d */
    private final String f3688d;

    /* JADX INFO: renamed from: e */
    private String f3689e;

    public C0710e(C0711f c0711f, ArrayList<C0711f> arrayList, String str) {
        this.f3686b = c0711f;
        this.f3687c = arrayList;
        Collections.sort(this.f3687c);
        this.f3688d = str;
        m4751e();
    }

    /* JADX INFO: renamed from: e */
    private void m4751e() {
        StringBuilder sb = new StringBuilder(this.f3686b.toString());
        for (C0711f c0711f : this.f3687c) {
            sb.append("/");
            sb.append(c0711f.toString());
        }
        this.f3689e = sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public C0711f m4753a() {
        return this.f3686b;
    }

    /* JADX INFO: renamed from: b */
    public ArrayList<C0711f> m4754b() {
        return this.f3687c;
    }

    /* JADX INFO: renamed from: c */
    public String m4755c() {
        return this.f3688d;
    }

    /* JADX INFO: renamed from: d */
    public InputMethodSubtype m4756d() {
        ArrayList arrayList = new ArrayList();
        Iterator<C0711f> it = this.f3687c.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().first);
        }
        return C0859a.m5501a((String) this.f3686b.first, arrayList, this.f3688d);
    }

    public String toString() {
        return this.f3689e;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C0710e c0710e) {
        int iCompareTo = this.f3686b.compareTo(c0710e.f3686b);
        if (iCompareTo == 0) {
            iCompareTo = this.f3687c.size() - c0710e.f3687c.size();
        }
        for (int i = 0; i < this.f3687c.size() && iCompareTo == 0; i++) {
            iCompareTo = this.f3687c.get(i).compareTo(c0710e.f3687c.get(i));
        }
        return iCompareTo;
    }
}
