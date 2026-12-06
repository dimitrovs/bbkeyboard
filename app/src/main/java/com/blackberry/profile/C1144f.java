package com.blackberry.profile;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.blackberry.profile.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1144f implements Parcelable {
    public static final Parcelable.Creator<C1144f> CREATOR = new Parcelable.Creator<C1144f>() { // from class: com.blackberry.profile.f.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1144f createFromParcel(Parcel parcel) {
            return new C1144f(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1144f[] newArray(int i) {
            return new C1144f[i];
        }
    };

    /* JADX INFO: renamed from: a */
    public long f6833a;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C1144f) && ((C1144f) obj).f6833a == this.f6833a;
    }

    /* JADX INFO: renamed from: a */
    public static C1144f m8042a(long j) {
        C1144f c1144f = new C1144f();
        c1144f.f6833a = j;
        return c1144f;
    }

    public int hashCode() {
        return Long.valueOf(this.f6833a).hashCode();
    }

    public String toString() {
        return "SerialNumber: " + String.valueOf(this.f6833a);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f6833a);
    }

    private C1144f() {
        this.f6833a = 0L;
    }

    private C1144f(Parcel parcel) {
        this.f6833a = 0L;
        this.f6833a = parcel.readLong();
    }
}
