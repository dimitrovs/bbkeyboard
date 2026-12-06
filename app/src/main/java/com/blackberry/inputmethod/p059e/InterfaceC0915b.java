package com.blackberry.inputmethod.p059e;

/* JADX INFO: renamed from: com.blackberry.inputmethod.e.b */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0915b {

    /* JADX INFO: renamed from: com.blackberry.inputmethod.e.b$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final int f4634a;

        /* JADX INFO: renamed from: b */
        public final CharSequence f4635b;

        /* JADX INFO: renamed from: c */
        private final int f4636c;

        public a(int i) {
            this.f4636c = 0;
            this.f4634a = i;
            this.f4635b = null;
        }

        public a(int i, boolean z, boolean z2) {
            this.f4636c = (z ? 2 : 0) | (z2 ? 1 : 0);
            this.f4634a = i;
            this.f4635b = null;
        }

        public a(CharSequence charSequence) {
            this.f4636c = 3;
            this.f4634a = -4;
            this.f4635b = charSequence;
        }

        /* JADX INFO: renamed from: a */
        public boolean m5934a() {
            return (this.f4636c & 1) != 0;
        }

        /* JADX INFO: renamed from: b */
        public boolean m5935b() {
            return (this.f4636c & 2) != 0;
        }

        /* JADX INFO: renamed from: c */
        public boolean m5936c() {
            return (this.f4636c & 3) != 0;
        }
    }
}
