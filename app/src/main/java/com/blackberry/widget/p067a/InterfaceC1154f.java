package com.blackberry.widget.p067a;

/* JADX INFO: renamed from: com.blackberry.widget.a.f */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1154f {
    /* JADX INFO: renamed from: a */
    void mo8099a(a aVar);

    /* JADX INFO: renamed from: com.blackberry.widget.a.f$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private float f6895a;

        /* JADX INFO: renamed from: b */
        private float f6896b;

        /* JADX INFO: renamed from: c */
        private float f6897c;

        a() {
        }

        /* JADX INFO: renamed from: a */
        void m8101a(float f) {
            this.f6895a = f;
            this.f6896b = Math.min(f / 0.8f, 1.0f);
            this.f6897c = Math.min(Math.max(f - 0.8f, 0.0f) / 0.2f, 1.0f);
        }

        /* JADX INFO: renamed from: a */
        public float m8100a() {
            return this.f6896b;
        }

        /* JADX INFO: renamed from: b */
        public float m8102b() {
            return this.f6897c;
        }
    }
}
