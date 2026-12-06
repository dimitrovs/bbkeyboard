package com.blackberry.nuanceshim;

/* JADX INFO: renamed from: com.blackberry.nuanceshim.b */
/* JADX INFO: loaded from: classes.dex */
class C1135b {

    /* JADX INFO: renamed from: a */
    String mLanguage = null;

    /* JADX INFO: renamed from: b */
    String mCountry = null;

    /* JADX INFO: renamed from: c */
    String mName = null;

    /* JADX INFO: renamed from: h */
    private int f6778h = -1;

    /* JADX INFO: renamed from: d */
    String mSha265 = null;

    /* JADX INFO: renamed from: e */
    String mPath = null;

    /* JADX INFO: renamed from: f */
    double mVersion = 0.0d;

    /* JADX INFO: renamed from: g */
    boolean mIsDefault = false;

    C1135b() {
    }

    /* JADX INFO: renamed from: a */
    void m7985a(boolean z) {
        this.f6778h = z ? 1 : 0;
    }

    /* JADX INFO: renamed from: a */
    boolean m7986a() {
        int i = this.f6778h;
        if (i == 1) {
            return true;
        }
        if (i == 0) {
            return false;
        }
        throw new IllegalStateException("Preinstalled attribute not set");
    }

    /* JADX INFO: renamed from: b */
    boolean m7987b() {
        return (this.mLanguage == null || this.mName == null || this.f6778h == -1 || (!m7986a() && this.mSha265 == null) || this.mPath == null || this.mVersion <= 0.0d) ? false : true;
    }

    public String toString() {
        return "language=" + this.mLanguage + " country=" + this.mCountry + " name=" + this.mName + " preinstalled=" + m7986a() + " sha265=" + this.mSha265 + " path=" + this.mPath + " version=" + this.mVersion + " isDefault=" + this.mIsDefault;
    }
}
