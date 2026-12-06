package com.blackberry.basl;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
class ThreadUtils {
    private static final String TAG = "ThreadUtils";

    private ThreadUtils() {
    }

    static void checkForInterrupts() throws InterruptedException {
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
    }

    static void shutDownExecutor(boolean z, ExecutorService executorService) {
        if (z) {
            executorService.shutdownNow();
        } else {
            executorService.shutdown();
        }
    }
}
