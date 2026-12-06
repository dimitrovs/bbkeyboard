package com.blackberry.basl;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.UserDictionary;
import com.google.common.annotations.VisibleForTesting;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
@VisibleForTesting
public class AudContentObserver extends ContentObserver {

    @VisibleForTesting
    static final long DELAY_MS = 2000;
    private static final String TAG = "AudContentObserver";
    private final Context mContext;
    private final AtomicBoolean mIsSyncTaskPending;
    private final PersonalDictionaryUtil mPdu;

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        return false;
    }

    public AudContentObserver(Context context, PersonalDictionaryUtil personalDictionaryUtil, Handler handler) {
        super(handler);
        this.mIsSyncTaskPending = new AtomicBoolean(false);
        this.mPdu = personalDictionaryUtil;
        this.mContext = context;
    }

    void register() {
        this.mContext.getContentResolver().registerContentObserver(UserDictionary.Words.CONTENT_URI, true, this);
    }

    void unregister() {
        this.mContext.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri) {
        if (!this.mIsSyncTaskPending.compareAndSet(false, true)) {
            LogUtil.m3602d(TAG, "Pending sync event - returning without scheduling sync task");
        } else {
            scheduleSyncTask();
        }
    }

    @VisibleForTesting
    protected void scheduleSyncTask() {
        LogUtil.m3602d(TAG, "Scheduling delayed sync task");
        final Timer timer = new Timer();
        timer.schedule(new TimerTask() { // from class: com.blackberry.basl.AudContentObserver.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                LogUtil.m3602d(AudContentObserver.TAG, "Starting sync after a delay of 2000ms");
                AudContentObserver.this.mIsSyncTaskPending.set(false);
                if (!AudSyncer.getInstance().syncDifferencesToBasl(AudContentObserver.this.mContext, AudContentObserver.this.mPdu, new CompletionListener() { // from class: com.blackberry.basl.AudContentObserver.1.1
                    @Override // com.blackberry.basl.CompletionListener
                    public void complete(boolean z) {
                        LogUtil.m3602d(AudContentObserver.TAG, "Sync completed: " + z);
                    }
                })) {
                    LogUtil.m3605w(AudContentObserver.TAG, "AUD sync queue is full");
                }
                timer.cancel();
            }
        }, DELAY_MS);
    }
}
