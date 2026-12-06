package com.blackberry.profile;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.blackberry.hybridagentclient.InterfaceC0610e;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.blackberry.profile.a */
/* JADX INFO: loaded from: classes.dex */
class C1139a implements InterfaceC0610e {

    /* JADX INFO: renamed from: a */
    private Context f6782a;

    public C1139a(Context context) {
        this.f6782a = context;
    }

    @Override // com.blackberry.hybridagentclient.InterfaceC0610e
    /* JADX INFO: renamed from: a */
    public void mo3733a(final int i, final int i2, final Intent intent) {
        final Object obj = new Object();
        final boolean[] zArr = new boolean[1];
        final Activity activity = (Activity) this.f6782a;
        activity.runOnUiThread(new Runnable() { // from class: com.blackberry.profile.a.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    try {
                        Log.d("ProfileManager", "invoking onActivityResult callback method ...");
                        Class<?>[] clsArr = {Integer.TYPE, Integer.TYPE, Intent.class};
                        Method declaredMethod = null;
                        for (Class<?> superclass = activity.getClass(); superclass != null && declaredMethod == null; superclass = superclass.getSuperclass()) {
                            try {
                                declaredMethod = superclass.getDeclaredMethod("onActivityResult", clsArr);
                            } catch (NoSuchMethodException unused) {
                            }
                        }
                        if (declaredMethod != null) {
                            declaredMethod.setAccessible(true);
                            declaredMethod.invoke(activity, Integer.valueOf(i), Integer.valueOf(i2), intent);
                            Log.d("ProfileManager", "onActivityResult method invoked");
                        } else {
                            Log.e("ProfileManager", "Error invoking onActivityResult: No such method");
                        }
                        synchronized (obj) {
                            zArr[0] = true;
                            obj.notify();
                        }
                    } catch (Exception e) {
                        Log.e("ProfileManager", "Error invoking onActivityResult" + e.toString());
                        synchronized (obj) {
                            zArr[0] = true;
                            obj.notify();
                        }
                    }
                } catch (Throwable th) {
                    synchronized (obj) {
                        zArr[0] = true;
                        obj.notify();
                        throw th;
                    }
                }
            }
        });
        synchronized (obj) {
            while (!zArr[0]) {
                try {
                    obj.wait();
                } catch (InterruptedException unused) {
                    Log.e("ProfileManager", "onActivityResult has been interrupted");
                }
            }
        }
    }
}
