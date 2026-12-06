package com.blackberry.inputmethod.p059e;

import android.view.KeyEvent;

/* JADX INFO: renamed from: com.blackberry.inputmethod.e.i */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0922i extends InterfaceC0915b {
    /* JADX INFO: renamed from: a */
    InterfaceC0915b.a mo4601a(KeyEvent keyEvent, int i);

    /* JADX INFO: renamed from: com.blackberry.inputmethod.e.i$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final a f4671a = new a(0, 0);

        /* JADX INFO: renamed from: b */
        private final int f4672b;

        /* JADX INFO: renamed from: c */
        private final int f4673c;

        public a(int i, int i2) {
            this.f4672b = i;
            this.f4673c = i2;
        }

        /* JADX INFO: renamed from: a */
        public int m6008a(int i) {
            return (i & (~this.f4673c)) | this.f4672b;
        }
    }
}
