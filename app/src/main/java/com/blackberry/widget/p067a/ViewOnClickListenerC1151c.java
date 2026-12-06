package com.blackberry.widget.p067a;

import android.view.View;
import java.util.List;

/* JADX INFO: renamed from: com.blackberry.widget.a.c */
/* JADX INFO: loaded from: classes.dex */
final class ViewOnClickListenerC1151c implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    private static final b[] f6862a = b.values();

    /* JADX INFO: renamed from: b */
    private final View[] f6863b = new View[f6862a.length];

    /* JADX INFO: renamed from: c */
    private final AbstractC1150b f6864c;

    /* JADX INFO: renamed from: d */
    private final a f6865d;

    /* JADX INFO: renamed from: e */
    private InterfaceC1155g f6866e;

    /* JADX INFO: renamed from: com.blackberry.widget.a.c$a */
    interface a {
        /* JADX INFO: renamed from: a */
        void mo8071a(AbstractC1150b abstractC1150b);
    }

    /* JADX INFO: renamed from: com.blackberry.widget.a.c$b */
    private enum b {
        ICON(InterfaceC1155g.b.ICON, false),
        BUTTON_POSITIVE(InterfaceC1155g.b.BUTTON_POSITIVE, false),
        BUTTON_NEGATIVE(InterfaceC1155g.b.BUTTON_NEGATIVE, false),
        BUTTON_NEUTRAL(InterfaceC1155g.b.BUTTON_NEUTRAL, false),
        BUTTON_DISMISS(InterfaceC1155g.b.BUTTON_NEUTRAL, true),
        CONTAINER(InterfaceC1155g.b.TAP, false);


        /* JADX INFO: renamed from: g */
        private final InterfaceC1155g.b f6874g;

        /* JADX INFO: renamed from: h */
        private final boolean f6875h;

        b(InterfaceC1155g.b bVar, boolean z) {
            this.f6874g = bVar;
            this.f6875h = z;
        }

        /* JADX INFO: renamed from: a */
        InterfaceC1155g.b m8093a() {
            return this.f6874g;
        }

        /* JADX INFO: renamed from: b */
        boolean m8094b() {
            return this.f6875h;
        }
    }

    ViewOnClickListenerC1151c(AbstractC1150b abstractC1150b, a aVar) {
        this.f6864c = abstractC1150b;
        this.f6865d = aVar;
    }

    /* JADX INFO: renamed from: a */
    void m8085a(View view) {
        m8081a(b.ICON, view);
    }

    /* JADX INFO: renamed from: b */
    void m8090b(View view) {
        m8081a(b.BUTTON_POSITIVE, view);
    }

    /* JADX INFO: renamed from: c */
    void m8091c(View view) {
        m8081a(b.BUTTON_NEGATIVE, view);
    }

    /* JADX INFO: renamed from: a */
    void m8086a(View view, boolean z) {
        m8081a(z ? b.BUTTON_DISMISS : b.BUTTON_NEUTRAL, view);
    }

    /* JADX INFO: renamed from: d */
    void m8092d(View view) {
        m8081a(b.CONTAINER, view);
    }

    /* JADX INFO: renamed from: a */
    void m8088a(InterfaceC1155g interfaceC1155g) {
        this.f6866e = interfaceC1155g;
    }

    /* JADX INFO: renamed from: a */
    private void m8081a(b bVar, View view) {
        View view2 = this.f6863b[bVar.ordinal()];
        if (view2 != null) {
            view2.setOnClickListener(null);
        }
        this.f6863b[bVar.ordinal()] = view;
        if (view != null) {
            view.setOnClickListener(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i = 0;
        while (true) {
            View[] viewArr = this.f6863b;
            if (i >= viewArr.length) {
                return;
            }
            if (viewArr[i] != null && viewArr[i].equals(view)) {
                InterfaceC1155g.b bVarM8093a = f6862a[i].m8093a();
                m8080a(view, bVarM8093a);
                m8082a(bVarM8093a);
                if (f6862a[i].m8094b()) {
                    m8084a();
                }
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m8080a(View view, InterfaceC1155g.b bVar) {
        if (bVar == InterfaceC1155g.b.BUTTON_NEUTRAL && (view instanceof C1161m) && ((C1161m) view).m8146a()) {
            m8082a(InterfaceC1155g.b.BUTTON_TIMEOUT);
        }
        if (bVar == InterfaceC1155g.b.TAP && (view instanceof C1159k)) {
            ((C1159k) view).m8141a();
        }
    }

    /* JADX INFO: renamed from: a */
    void m8084a() {
        a aVar = this.f6865d;
        if (aVar != null) {
            aVar.mo8071a(this.f6864c);
        }
    }

    /* JADX INFO: renamed from: c */
    private InterfaceC1155g[] m8083c() {
        List<InterfaceC1155g> listM8078d = this.f6864c.m8078d();
        int size = listM8078d.size();
        if (this.f6866e != null) {
            size++;
        }
        InterfaceC1155g[] interfaceC1155gArr = new InterfaceC1155g[size];
        listM8078d.toArray(interfaceC1155gArr);
        InterfaceC1155g interfaceC1155g = this.f6866e;
        if (interfaceC1155g != null) {
            interfaceC1155gArr[size - 1] = interfaceC1155g;
        }
        return interfaceC1155gArr;
    }

    /* JADX INFO: renamed from: a */
    private void m8082a(InterfaceC1155g.b bVar) {
        for (InterfaceC1155g interfaceC1155g : m8083c()) {
            interfaceC1155g.mo7861a(this.f6864c, bVar);
        }
    }

    /* JADX INFO: renamed from: b */
    void m8089b() {
        for (InterfaceC1155g interfaceC1155g : m8083c()) {
            interfaceC1155g.mo7859a(this.f6864c);
        }
    }

    /* JADX INFO: renamed from: a */
    void m8087a(InterfaceC1155g.a aVar) {
        for (InterfaceC1155g interfaceC1155g : m8083c()) {
            interfaceC1155g.mo7860a(this.f6864c, aVar);
        }
    }
}
