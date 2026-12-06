package com.blackberry.inputmethod.core.utils;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.c */
/* JADX INFO: loaded from: classes.dex */
public class AsyncResultHolder<E> {

    /* JADX INFO: renamed from: b */
    private E mResult;

    /* JADX INFO: renamed from: a */
    private final Object mLock = new Object();

    /* JADX INFO: renamed from: c */
    private final CountDownLatch mLatch = new CountDownLatch(1);

    /* JADX INFO: renamed from: a */
    public void set(E e) {
        synchronized (this.mLock) {
            if (this.mLatch.getCount() > 0) {
                this.mResult = e;
                this.mLatch.countDown();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public E get(E e, long j) {
        try {
            return this.mLatch.await(j, TimeUnit.MILLISECONDS) ? this.mResult : e;
        } catch (InterruptedException unused) {
            return e;
        }
    }
}
