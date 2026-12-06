package com.blackberry.inputmethod.compat;

import android.content.pm.PackageInfo;

/* JADX INFO: renamed from: com.blackberry.inputmethod.compat.b */
/* JADX INFO: loaded from: classes.dex */
public class AppWorkaroundsUtils {

    /* JADX INFO: renamed from: a */
    private final PackageInfo mPackageInfo;

    /* JADX INFO: renamed from: b */
    private final boolean mIsBrokenByRecorrection;

    public AppWorkaroundsUtils(PackageInfo packageInfo) {
        this.mPackageInfo = packageInfo;
        this.mIsBrokenByRecorrection = AppWorkaroundsHelper.evaluateIsBrokenByRecorrection(packageInfo);
    }

    /* JADX INFO: renamed from: a */
    public boolean getIsBrokenByRecorrection() {
        return this.mIsBrokenByRecorrection;
    }

    /* JADX INFO: renamed from: b */
    public boolean m3904b() {
        PackageInfo packageInfo = this.mPackageInfo;
        return (packageInfo == null || packageInfo.applicationInfo == null || this.mPackageInfo.applicationInfo.targetSdkVersion >= 16) ? false : true;
    }

    public String toString() {
        PackageInfo packageInfo = this.mPackageInfo;
        if (packageInfo == null || packageInfo.applicationInfo == null) {
            return "";
        }
        return "Target application : " + this.mPackageInfo.applicationInfo.name + "\nPackage : " + this.mPackageInfo.applicationInfo.packageName + "\nTarget app sdk version : " + this.mPackageInfo.applicationInfo.targetSdkVersion;
    }
}
