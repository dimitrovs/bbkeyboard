package com.blackberry.inputmethod.core.utils;

import android.content.res.Configuration;
import android.content.res.Resources;
import java.util.Locale;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.ah */
/* JADX INFO: loaded from: classes.dex */
public abstract class RunInLocale<T> {

    /* JADX INFO: renamed from: a */
    private static final Object f4492a = new Object();

    /* JADX INFO: renamed from: b */
    protected abstract T job(Resources resources);

    /* JADX INFO: renamed from: a */
    public T runInLocale(Resources resources, Locale locale) {
        synchronized (f4492a) {
            Configuration configuration = resources.getConfiguration();
            if (locale != null && !locale.equals(configuration.locale)) {
                Locale locale2 = configuration.locale;
                try {
                    configuration.locale = locale;
                    resources.updateConfiguration(configuration, null);
                    T tJob = job(resources);
                    configuration.locale = locale2;
                    resources.updateConfiguration(configuration, null);
                    return tJob;
                } catch (Throwable th) {
                    configuration.locale = locale2;
                    resources.updateConfiguration(configuration, null);
                    throw th;
                }
            }
            return job(resources);
        }
    }
}
