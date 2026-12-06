package com.blackberry.inputmethod.core.utils;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.q */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorUtils {

    /* JADX INFO: renamed from: a */
    private static final ConcurrentHashMap<String, ExecutorService> f4565a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.q$a */
    private static class a implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        private final String f4566a;

        public a(String str) {
            this.f4566a = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "Executor - " + this.f4566a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static ExecutorService getExecutor(String str) {
        ExecutorService executorServiceNewSingleThreadExecutor = f4565a.get(str);
        if (executorServiceNewSingleThreadExecutor == null) {
            synchronized (f4565a) {
                executorServiceNewSingleThreadExecutor = f4565a.get(str);
                if (executorServiceNewSingleThreadExecutor == null) {
                    executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new a(str));
                    f4565a.put(str, executorServiceNewSingleThreadExecutor);
                }
            }
        }
        return executorServiceNewSingleThreadExecutor;
    }
}
