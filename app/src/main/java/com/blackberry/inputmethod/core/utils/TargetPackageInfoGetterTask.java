package com.blackberry.inputmethod.core.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.util.LruCache;
import com.blackberry.inputmethod.compat.AppWorkaroundsUtils;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.ao */
/* JADX INFO: loaded from: classes.dex */
public final class TargetPackageInfoGetterTask extends AsyncTask<String, Void, PackageInfo> {

    /* JADX INFO: renamed from: a */
    private static final LruCache<String, PackageInfo> sCache = new LruCache<>(64);

    /* JADX INFO: renamed from: b */
    private Context mContext;

    /* JADX INFO: renamed from: c */
    private final AsyncResultHolder<AppWorkaroundsUtils> mResult;

    /* JADX INFO: renamed from: a */
    public static PackageInfo getCachedPackageInfo(String str) {
        if (str == null) {
            return null;
        }
        return sCache.get(str);
    }

    public TargetPackageInfoGetterTask(Context context, AsyncResultHolder<AppWorkaroundsUtils> asyncResultHolder) {
        this.mContext = context;
        this.mResult = asyncResultHolder;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a */
    public PackageInfo doInBackground(String... strArr) {
        PackageManager packageManager = this.mContext.getPackageManager();
        this.mContext = null;
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(strArr[0], 0);
            sCache.put(strArr[0], packageInfo);
            return packageInfo;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a */
    public void onPostExecute(PackageInfo packageInfo) {
        this.mResult.set(new AppWorkaroundsUtils(packageInfo));
    }
}
