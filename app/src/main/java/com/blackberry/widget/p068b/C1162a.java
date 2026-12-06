package com.blackberry.widget.p068b;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.blackberry.widget.b.a */
/* JADX INFO: loaded from: classes.dex */
public class C1162a {

    /* JADX INFO: renamed from: a */
    private View f6976a;

    /* JADX INFO: renamed from: b */
    private int f6977b;

    /* JADX INFO: renamed from: c */
    private int f6978c;

    /* JADX INFO: renamed from: d */
    private ViewTreeObserverOnGlobalLayoutListenerC1165d f6979d;

    /* JADX INFO: renamed from: e */
    private CharSequence f6980e;

    /* JADX INFO: renamed from: f */
    private int f6981f;

    /* JADX INFO: renamed from: g */
    private ArrayList<InterfaceC1166e> f6982g;

    /* JADX INFO: renamed from: h */
    private boolean f6983h;

    private C1162a() {
        this.f6976a = null;
        this.f6979d = null;
        this.f6980e = "";
        this.f6981f = 0;
        this.f6982g = null;
        this.f6982g = new ArrayList<>();
        this.f6983h = true;
    }

    /* JADX INFO: renamed from: a */
    public void m8153a() {
        ViewTreeObserverOnGlobalLayoutListenerC1165d viewTreeObserverOnGlobalLayoutListenerC1165d = this.f6979d;
        if (viewTreeObserverOnGlobalLayoutListenerC1165d != null) {
            viewTreeObserverOnGlobalLayoutListenerC1165d.m8198d();
            this.f6979d = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public CharSequence m8156b() {
        return this.f6980e;
    }

    /* JADX INFO: renamed from: a */
    void m8154a(int i) {
        this.f6981f = i;
        ViewTreeObserverOnGlobalLayoutListenerC1165d viewTreeObserverOnGlobalLayoutListenerC1165d = this.f6979d;
        if (viewTreeObserverOnGlobalLayoutListenerC1165d != null) {
            viewTreeObserverOnGlobalLayoutListenerC1165d.m8194b(i);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m8155a(InterfaceC1166e interfaceC1166e) {
        if (interfaceC1166e != null) {
            this.f6982g.add(interfaceC1166e);
            ViewTreeObserverOnGlobalLayoutListenerC1165d viewTreeObserverOnGlobalLayoutListenerC1165d = this.f6979d;
            if (viewTreeObserverOnGlobalLayoutListenerC1165d != null) {
                viewTreeObserverOnGlobalLayoutListenerC1165d.m8190a(this.f6982g);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    ViewTreeObserverOnGlobalLayoutListenerC1165d m8152a(Context context) {
        if (this.f6979d == null) {
            View view = this.f6976a;
            if (view != null) {
                this.f6979d = new ViewTreeObserverOnGlobalLayoutListenerC1165d(context, view, this.f6980e, this.f6982g);
            } else {
                this.f6979d = new ViewTreeObserverOnGlobalLayoutListenerC1165d(context, this.f6977b, this.f6978c, this.f6980e, this.f6982g);
            }
            this.f6979d.m8194b(this.f6981f);
            this.f6979d.m8191a(this.f6983h);
        }
        return this.f6979d;
    }

    /* JADX INFO: renamed from: com.blackberry.widget.b.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private final C1162a f6984a = new C1162a();

        public a(View view) {
            this.f6984a.f6976a = view;
        }

        /* JADX INFO: renamed from: a */
        public a m8157a(CharSequence charSequence) {
            this.f6984a.f6980e = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C1162a m8158a() {
            return this.f6984a;
        }
    }
}
