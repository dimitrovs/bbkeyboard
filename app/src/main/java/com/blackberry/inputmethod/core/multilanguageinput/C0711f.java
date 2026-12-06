package com.blackberry.inputmethod.core.multilanguageinput;

import android.util.Pair;
import com.blackberry.inputmethod.core.utils.SubtypeLocaleUtils;
import java.text.Collator;
import java.util.Comparator;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.multilanguageinput.f */
/* JADX INFO: loaded from: classes.dex */
public class C0711f extends Pair<String, String> implements Comparable<C0711f> {

    /* JADX INFO: renamed from: a */
    public static final C0711f f3690a = new C0711f("zz");

    /* JADX INFO: renamed from: b */
    public static final Comparator<C0711f> f3691b = new Comparator<C0711f>() { // from class: com.blackberry.inputmethod.core.multilanguageinput.f.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C0711f c0711f, C0711f c0711f2) {
            return Collator.getInstance().compare(c0711f.toString(), c0711f2.toString());
        }
    };

    public C0711f(String str, String str2) {
        super(str, str2);
    }

    public C0711f(String str) {
        this(str, SubtypeLocaleUtils.m5620b(str));
    }

    @Override // android.util.Pair
    public String toString() {
        return (String) this.second;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C0711f c0711f) {
        return ((String) this.first).compareTo((String) c0711f.first);
    }
}
