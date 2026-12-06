package com.blackberry.inputmethod.core.utils;

import android.os.Handler;
import android.os.Looper;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.z */
/* JADX INFO: loaded from: classes.dex */
public class LeakGuardHandlerWrapper<T> extends Handler {

    /* JADX INFO: renamed from: a */
    private final WeakReference<T> f4577a;

    public LeakGuardHandlerWrapper(T t) {
        this(t, Looper.myLooper());
    }

    public LeakGuardHandlerWrapper(T t, Looper looper) {
        super(looper);
        if (t == null) {
            throw new NullPointerException("ownerInstance is null");
        }
        this.f4577a = new WeakReference<>(t);
    }

    /* JADX INFO: renamed from: v */
    public T getOwnerInstance() {
        return this.f4577a.get();
    }
}
