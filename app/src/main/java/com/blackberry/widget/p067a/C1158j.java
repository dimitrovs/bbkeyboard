package com.blackberry.widget.p067a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.blackberry.widget.a.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1158j extends AbstractC1156h {
    public static final Parcelable.Creator<C1158j> CREATOR = new Parcelable.ClassLoaderCreator<C1158j>() { // from class: com.blackberry.widget.a.j.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1158j createFromParcel(Parcel parcel) {
            return new C1158j(parcel);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1158j createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return createFromParcel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1158j[] newArray(int i2) {
            return new C1158j[i2];
        }
    };

    /* JADX INFO: renamed from: b */
    private final j f6914b;

    /* JADX INFO: renamed from: c */
    private final g f6915c;

    /* JADX INFO: renamed from: d */
    private final c f6916d;

    /* JADX INFO: renamed from: e */
    private C1159k f6917e;

    /* JADX INFO: renamed from: com.blackberry.widget.a.j$f */
    public enum f {
        NONE,
        DARK,
        BRIGHT
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.blackberry.widget.p067a.AbstractC1156h
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ void mo8104a(boolean z) {
        super.mo8104a(z);
    }

    @Override // com.blackberry.widget.p067a.AbstractC1156h
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ void mo8105b(int i2) {
        super.mo8105b(i2);
    }

    public C1158j() {
        this.f6914b = new j();
        this.f6915c = new g();
        this.f6916d = new c();
    }

    private C1158j(Parcel parcel) {
        this();
        this.f6914b.f6949a = EnumC1152d.values()[parcel.readInt()];
        this.f6914b.f6950b = parcel.readInt();
        this.f6914b.f6951c = f.values()[parcel.readInt()];
        this.f6914b.f6952d = parcel.readInt();
        if (parcel.readInt() == 1) {
            this.f6915c.f6944a = new BitmapDrawable((Bitmap) parcel.readParcelable(getClass().getClassLoader()));
        }
        this.f6915c.f6945b = parcel.readInt();
        if (parcel.readInt() == 1) {
            this.f6915c.f6946c = parcel.readString();
        }
        if (parcel.readInt() == 1) {
            this.f6908a.f6909a = parcel.readString();
        }
        this.f6908a.f6910b = parcel.readInt();
        this.f6908a.f6911c = parcel.readByte() != 0;
        this.f6916d.f6919a = c.a.values()[parcel.readInt()];
        if (this.f6916d.f6919a == c.a.SINGLE) {
            this.f6916d.f6920b = new i();
            m8113a(parcel, this.f6916d.f6920b.f6948a);
        } else if (this.f6916d.f6919a == c.a.DUAL) {
            this.f6916d.f6921c = new e();
            m8113a(parcel, this.f6916d.f6921c.f6939b);
            m8113a(parcel, this.f6916d.f6921c.f6938a);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m8113a(Parcel parcel, d dVar) {
        dVar.f6929d = d.a.values()[parcel.readInt()];
        if (parcel.readInt() == 1) {
            dVar.f6932g = parcel.readString();
        }
        if (parcel.readInt() == 1) {
            dVar.f6927b = new BitmapDrawable((Bitmap) parcel.readParcelable(getClass().getClassLoader()));
        }
        if (parcel.readInt() == 1) {
            dVar.f6926a = parcel.readString();
        }
        dVar.f6928c = parcel.readInt();
        dVar.f6930e = parcel.readLong();
        dVar.f6931f = parcel.readInt() == 1;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f6914b.f6949a.ordinal());
        parcel.writeInt(this.f6914b.f6950b);
        parcel.writeInt(this.f6914b.f6951c.ordinal());
        parcel.writeInt(this.f6914b.f6952d);
        if (this.f6915c.f6944a != null) {
            parcel.writeInt(1);
            parcel.writeParcelable(((BitmapDrawable) this.f6915c.f6944a).getBitmap(), i2);
        } else {
            parcel.writeInt(0);
        }
        parcel.writeInt(this.f6915c.f6945b);
        if (!this.f6915c.f6946c.isEmpty()) {
            parcel.writeInt(1);
            parcel.writeString(this.f6915c.f6946c);
        } else {
            parcel.writeInt(0);
        }
        if (this.f6908a.f6909a != null && !this.f6908a.f6909a.toString().isEmpty()) {
            parcel.writeInt(1);
            parcel.writeString(this.f6908a.f6909a.toString());
        } else {
            parcel.writeInt(0);
        }
        parcel.writeInt(this.f6908a.f6910b);
        parcel.writeByte(this.f6908a.f6911c ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f6916d.f6919a.ordinal());
        if (this.f6916d.f6919a == c.a.SINGLE) {
            m8112a(parcel, i2, this.f6916d.f6920b.f6948a);
        } else if (this.f6916d.f6919a == c.a.DUAL) {
            m8112a(parcel, i2, this.f6916d.f6921c.f6939b);
            m8112a(parcel, i2, this.f6916d.f6921c.f6938a);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m8112a(Parcel parcel, int i2, d dVar) {
        parcel.writeInt(dVar.f6929d.ordinal());
        if (!dVar.f6932g.isEmpty()) {
            parcel.writeInt(1);
            parcel.writeString(dVar.f6932g);
        } else {
            parcel.writeInt(0);
        }
        if (dVar.f6927b != null) {
            parcel.writeInt(1);
            parcel.writeParcelable(((BitmapDrawable) dVar.f6927b).getBitmap(), i2);
        } else {
            parcel.writeInt(0);
        }
        if (dVar.f6926a != null && !dVar.f6926a.toString().isEmpty()) {
            parcel.writeInt(1);
            parcel.writeString(dVar.f6926a.toString());
        } else {
            parcel.writeInt(0);
        }
        parcel.writeInt(dVar.f6928c);
        parcel.writeLong(dVar.f6930e);
        if (dVar.f6931f) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
        }
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1158j)) {
            return false;
        }
        C1158j c1158j = (C1158j) obj;
        return this.f6916d.equals(c1158j.f6916d) && this.f6908a.equals(c1158j.f6908a) && this.f6915c.equals(c1158j.f6915c) && this.f6914b.equals(c1158j.f6914b);
    }

    /* JADX INFO: renamed from: com.blackberry.widget.a.j$j */
    static class j {

        /* JADX INFO: renamed from: a */
        EnumC1152d f6949a = EnumC1152d.DEFAULT;

        /* JADX INFO: renamed from: b */
        int f6950b = 0;

        /* JADX INFO: renamed from: c */
        f f6951c = f.NONE;

        /* JADX INFO: renamed from: d */
        int f6952d;

        j() {
        }

        public boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return this.f6949a == jVar.f6949a && this.f6950b == jVar.f6950b && this.f6951c == jVar.f6951c && this.f6952d == jVar.f6952d;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m8115a(EnumC1152d enumC1152d) {
        m8074a();
        if (enumC1152d == EnumC1152d.CUSTOM) {
            throw new IllegalArgumentException("For custom colors, use the setColors method");
        }
        j jVar = this.f6914b;
        jVar.f6949a = enumC1152d;
        jVar.f6950b = enumC1152d.m8095a();
    }

    /* JADX INFO: renamed from: g */
    j m8116g() {
        return this.f6914b;
    }

    /* JADX INFO: renamed from: com.blackberry.widget.a.j$g */
    static class g {

        /* JADX INFO: renamed from: a */
        Drawable f6944a;

        /* JADX INFO: renamed from: b */
        int f6945b = 0;

        /* JADX INFO: renamed from: c */
        String f6946c = "";

        g() {
        }

        public boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            Drawable drawable = this.f6944a;
            boolean zEquals = drawable != null ? drawable.equals(gVar.f6944a) : true;
            String str = this.f6946c;
            if (str != null) {
                zEquals = zEquals && str.equals(gVar.f6946c);
            }
            return zEquals && this.f6945b == gVar.f6945b;
        }
    }

    /* JADX INFO: renamed from: h */
    g m8117h() {
        return this.f6915c;
    }

    /* JADX INFO: renamed from: com.blackberry.widget.a.j$c */
    static class c {

        /* JADX INFO: renamed from: a */
        a f6919a = a.NONE;

        /* JADX INFO: renamed from: b */
        i f6920b;

        /* JADX INFO: renamed from: c */
        e f6921c;

        /* JADX INFO: renamed from: com.blackberry.widget.a.j$c$a */
        enum a {
            NONE,
            SINGLE,
            DUAL
        }

        c() {
        }

        /* JADX INFO: renamed from: a */
        void m8129a() {
            if (this.f6919a == a.SINGLE) {
                this.f6920b.m8135b();
            } else if (this.f6919a == a.DUAL) {
                this.f6921c.m8133c();
            }
        }

        public boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            i iVar = this.f6920b;
            boolean zEquals = iVar != null ? iVar.equals(cVar.f6920b) : true;
            e eVar = this.f6921c;
            if (eVar != null) {
                zEquals = zEquals && eVar.equals(cVar.f6921c);
            }
            return zEquals && this.f6919a == cVar.f6919a;
        }
    }

    /* JADX INFO: renamed from: com.blackberry.widget.a.j$b */
    public static abstract class b {
        b() {
        }
    }

    /* JADX INFO: renamed from: com.blackberry.widget.a.j$i */
    public static final class i extends b {

        /* JADX INFO: renamed from: a */
        final d f6948a = new d();

        public boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            if (obj instanceof i) {
                return this.f6948a.equals(((i) obj).f6948a);
            }
            return false;
        }

        /* JADX INFO: renamed from: a */
        public d m8134a() {
            return this.f6948a;
        }

        /* JADX INFO: renamed from: b */
        void m8135b() {
            if (this.f6948a.f6929d == d.a.NONE) {
                throw new UnsupportedOperationException("Button spec type NONE is not supported in the single button case");
            }
        }
    }

    /* JADX INFO: renamed from: com.blackberry.widget.a.j$e */
    public static final class e extends b {

        /* JADX INFO: renamed from: a */
        final d f6938a = new d();

        /* JADX INFO: renamed from: b */
        final d f6939b = new d();

        public boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return this.f6939b.equals(eVar.f6939b) && this.f6938a.equals(eVar.f6938a);
        }

        /* JADX INFO: renamed from: a */
        public d m8131a() {
            return this.f6938a;
        }

        /* JADX INFO: renamed from: b */
        public d m8132b() {
            return this.f6939b;
        }

        /* JADX INFO: renamed from: c */
        void m8133c() {
            if (this.f6939b.f6929d != this.f6938a.f6929d) {
                throw new UnsupportedOperationException("Buttons must have the same type");
            }
            if (this.f6939b.f6929d == d.a.NONE) {
                throw new UnsupportedOperationException("Buttons can't have type NONE");
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public i m8118i() {
        m8074a();
        if (this.f6916d.f6919a != c.a.SINGLE) {
            this.f6916d.f6920b = new i();
            c cVar = this.f6916d;
            cVar.f6921c = null;
            cVar.f6919a = c.a.SINGLE;
        }
        return this.f6916d.f6920b;
    }

    /* JADX INFO: renamed from: j */
    c m8119j() {
        return this.f6916d;
    }

    /* JADX INFO: renamed from: com.blackberry.widget.a.j$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        CharSequence f6926a;

        /* JADX INFO: renamed from: b */
        Drawable f6927b;

        /* JADX INFO: renamed from: c */
        int f6928c;

        /* JADX INFO: renamed from: e */
        long f6930e;

        /* JADX INFO: renamed from: f */
        boolean f6931f;

        /* JADX INFO: renamed from: g */
        String f6932g = "";

        /* JADX INFO: renamed from: d */
        a f6929d = a.NONE;

        /* JADX INFO: renamed from: com.blackberry.widget.a.j$d$a */
        enum a {
            NONE,
            TEXT,
            DRAWABLE,
            DISMISS
        }

        d() {
        }

        public boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            CharSequence charSequence = this.f6926a;
            boolean zEquals = charSequence != null ? charSequence.equals(dVar.f6926a) : true;
            String str = this.f6932g;
            if (str != null) {
                zEquals = zEquals && str.equals(dVar.f6932g);
            }
            Drawable drawable = this.f6927b;
            if (drawable != null) {
                zEquals = zEquals && drawable.equals(dVar.f6927b);
            }
            return zEquals && this.f6929d == dVar.f6929d && this.f6928c == dVar.f6928c && this.f6930e == dVar.f6930e && this.f6931f == dVar.f6931f;
        }

        /* JADX INFO: renamed from: a */
        void m8130a(long j) {
            if (j < 0) {
                throw new IllegalArgumentException("Timeout cannot be negative");
            }
            this.f6929d = a.DISMISS;
            this.f6930e = j;
            this.f6931f = true;
        }
    }

    /* JADX INFO: renamed from: k */
    private void m8114k() {
        this.f6908a.m8107a();
        this.f6916d.m8129a();
    }

    @Override // com.blackberry.widget.p067a.AbstractC1150b
    /* JADX INFO: renamed from: a */
    protected View mo8072a(Context context, ViewGroup viewGroup) {
        throw new UnsupportedOperationException("This method should never have been called");
    }

    @Override // com.blackberry.widget.p067a.AbstractC1150b
    /* JADX INFO: renamed from: a */
    protected View mo8073a(Context context, ViewGroup viewGroup, ViewOnClickListenerC1151c viewOnClickListenerC1151c, int[] iArr) {
        m8114k();
        m8076b();
        if ((context.getApplicationInfo().flags & 2) != 0) {
            m8114k();
        }
        this.f6917e = new C1159k(context, this, viewOnClickListenerC1151c, iArr);
        return this.f6917e;
    }

    @Override // com.blackberry.widget.p067a.AbstractC1150b
    /* JADX INFO: renamed from: e */
    protected InterfaceC1154f mo8079e() {
        return this.f6917e;
    }

    /* JADX INFO: renamed from: com.blackberry.widget.a.j$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        final C1158j f6918a;

        public a() {
            this.f6918a = new C1158j();
        }

        a(C1158j c1158j) {
            this.f6918a = c1158j;
        }

        /* JADX INFO: renamed from: a */
        public a m8125a(InterfaceC1155g interfaceC1155g) {
            this.f6918a.m8075a(interfaceC1155g);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m8124a(EnumC1152d enumC1152d) {
            this.f6918a.m8115a(enumC1152d);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m8123a(int i) {
            this.f6918a.mo8105b(i);
            this.f6918a.mo8104a(true);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public h m8126a() {
            return new h(this.f6918a);
        }

        /* JADX INFO: renamed from: a */
        public h mo8127a(long j) {
            return m8126a().mo8127a(j);
        }

        /* JADX INFO: renamed from: b */
        public C1158j m8128b() {
            return this.f6918a;
        }
    }

    /* JADX INFO: renamed from: com.blackberry.widget.a.j$h */
    public static class h extends a {

        /* JADX INFO: renamed from: b */
        private final d f6947b;

        h(C1158j c1158j) {
            super(c1158j);
            this.f6947b = c1158j.m8118i().m8134a();
        }

        @Override // com.blackberry.widget.p067a.C1158j.a
        /* JADX INFO: renamed from: a */
        public h mo8127a(long j) {
            this.f6947b.m8130a(j);
            return this;
        }
    }
}
