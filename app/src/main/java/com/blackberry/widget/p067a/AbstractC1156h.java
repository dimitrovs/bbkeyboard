package com.blackberry.widget.p067a;

/* JADX INFO: renamed from: com.blackberry.widget.a.h */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1156h extends AbstractC1150b {

    /* JADX INFO: renamed from: a */
    final a f6908a = new a();

    AbstractC1156h() {
    }

    /* JADX INFO: renamed from: a */
    static void m8103a(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("Resource ids must be greater than 0");
        }
    }

    /* JADX INFO: renamed from: com.blackberry.widget.a.h$a */
    static class a {

        /* JADX INFO: renamed from: a */
        CharSequence f6909a;

        /* JADX INFO: renamed from: b */
        int f6910b = 0;

        /* JADX INFO: renamed from: c */
        boolean f6911c;

        a() {
        }

        public boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            CharSequence charSequence = this.f6909a;
            return (charSequence != null ? charSequence.equals(aVar.f6909a) : true) && this.f6910b == aVar.f6910b && this.f6911c == aVar.f6911c;
        }

        /* JADX INFO: renamed from: a */
        void m8107a() {
            if (this.f6909a == null && this.f6910b == 0) {
                throw new IllegalStateException("Alert has no message set");
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo8105b(int i) {
        m8074a();
        m8103a(i);
        a aVar = this.f6908a;
        aVar.f6909a = null;
        aVar.f6910b = i;
    }

    /* JADX INFO: renamed from: a */
    public void mo8104a(boolean z) {
        this.f6908a.f6911c = z;
    }

    /* JADX INFO: renamed from: f */
    a m8106f() {
        return this.f6908a;
    }
}
