package com.blackberry.widget.p067a;

import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.blackberry.widget.a.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1150b implements Parcelable {

    /* JADX INFO: renamed from: b */
    private a f6857b = a.CREATED;

    /* JADX INFO: renamed from: c */
    private boolean f6858c = false;

    /* JADX INFO: renamed from: a */
    private final List<InterfaceC1155g> f6856a = new ArrayList();

    /* JADX INFO: renamed from: com.blackberry.widget.a.b$a */
    private enum a {
        CREATED,
        REALIZED
    }

    /* JADX INFO: renamed from: a */
    protected abstract View mo8072a(Context context, ViewGroup viewGroup);

    /* JADX INFO: renamed from: e */
    protected InterfaceC1154f mo8079e() {
        return null;
    }

    protected AbstractC1150b() {
    }

    /* JADX INFO: renamed from: a */
    protected final void m8074a() {
        if (this.f6857b != a.CREATED) {
            throw new IllegalStateException("Cannot modify Alert object after is has been scheduled for use");
        }
    }

    /* JADX INFO: renamed from: b */
    final void m8076b() {
        this.f6857b = a.REALIZED;
    }

    /* JADX INFO: renamed from: c */
    final boolean m8077c() {
        return this.f6858c;
    }

    /* JADX INFO: renamed from: a */
    public final void m8075a(InterfaceC1155g interfaceC1155g) {
        this.f6856a.add(interfaceC1155g);
    }

    /* JADX INFO: renamed from: d */
    final List<InterfaceC1155g> m8078d() {
        return this.f6856a;
    }

    /* JADX INFO: renamed from: a */
    View mo8073a(Context context, ViewGroup viewGroup, ViewOnClickListenerC1151c viewOnClickListenerC1151c, int[] iArr) {
        m8076b();
        return mo8072a(context, viewGroup);
    }
}
