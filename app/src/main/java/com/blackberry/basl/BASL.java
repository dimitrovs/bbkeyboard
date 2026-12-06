package com.blackberry.basl;

import android.content.Context;
import android.os.Environment;
import com.blackberry.nuanceshim.NuanceSDK;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class BASL {
    private static final String TAG = "BASL";
    private static volatile BASL sInstance;
    private volatile AudSyncer mAudSyncer;
    private Context mContext;
    private DeviceIdleBroadcaster mDeviceIdleBroadcaster;
    private File mInternalStorageDir;
    private NuanceSDK mNuanceSDK;
    private OutOfBoxScheduler mOutOfBoxScheduler;
    private volatile PersonalDictionaryUtil mPdu;

    public String toString() {
        return "BASL Singleton";
    }

    private BASL(NuanceSDK nuanceSDK, Context context, File file) throws IOException {
        LogUtil.m3602d(TAG, "Creating BASL instance");
        Preconditions.checkNotNull(nuanceSDK);
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(file);
        setInternalStorageDirectory(file);
        this.mNuanceSDK = nuanceSDK;
        this.mAudSyncer = AudSyncer.getInstance();
        this.mContext = context.getApplicationContext();
    }

    public static BASL getInstance(NuanceSDK nuanceSDK, Context context, File file) throws IOException {
        BASL basl = sInstance;
        if (basl == null) {
            synchronized (BASL.class) {
                basl = sInstance;
                if (basl == null) {
                    basl = new BASL(nuanceSDK, context, file);
                    sInstance = basl;
                }
            }
        }
        return basl;
    }

    public PersonalDictionaryUtil getPersonalDictionaryUtil(String str, String str2) throws IOException {
        this.mPdu = PersonalDictionaryUtil.getInstance(this.mContext, this.mInternalStorageDir.getAbsolutePath(), str, this.mNuanceSDK);
        return this.mPdu;
    }

    public LearnedWordsUtil getLearnedWordsUtil(String str) {
        return LearnedWordsUtil.getInstance(this.mNuanceSDK, this.mContext, str);
    }

    public synchronized void startOutOfTheBoxLearning(String str) {
        Preconditions.checkNotNull(str);
        LogUtil.m3602d(TAG, "Starting OOBL");
        if (this.mOutOfBoxScheduler == null && this.mDeviceIdleBroadcaster == null) {
            this.mDeviceIdleBroadcaster = DeviceIdleBroadcaster.getInstance(this.mContext);
            this.mDeviceIdleBroadcaster.initialise();
            this.mOutOfBoxScheduler = OutOfBoxScheduler.getInstance(this.mContext, this.mNuanceSDK, str);
            this.mOutOfBoxScheduler.initialise();
            return;
        }
        LogUtil.m3605w(TAG, "OOBL is already running");
    }

    public synchronized void stopOutOfTheBoxLearning() {
        LogUtil.m3602d(TAG, "Stopping OOBL");
        if (this.mOutOfBoxScheduler != null) {
            this.mOutOfBoxScheduler.shutdown();
            this.mOutOfBoxScheduler = null;
        }
        if (this.mDeviceIdleBroadcaster != null) {
            this.mDeviceIdleBroadcaster.shutdown();
            this.mDeviceIdleBroadcaster = null;
        }
    }

    void setInternalStorageDirectory(File file) throws IOException {
        if (file.exists()) {
            Preconditions.checkArgument(file.isDirectory(), "Provided directory must be a folder");
        }
        Preconditions.checkArgument(!file.getAbsolutePath().startsWith(Environment.getExternalStorageDirectory().getAbsolutePath()), "Provided directory must be on internal storage");
        if (!file.exists()) {
            file.mkdirs();
            if (!file.isDirectory()) {
                throw new IOException("Failed to create support library storage directory: " + file.getPath());
            }
        }
        if (!file.canWrite()) {
            throw new IOException("Cannot write to support library storage directory: " + file.getPath());
        }
        this.mInternalStorageDir = file;
    }

    public synchronized void shutDown(boolean z) {
        LogUtil.m3602d(TAG, "Shutting down BASL");
        stopOutOfTheBoxLearning();
        if (this.mAudSyncer != null) {
            this.mAudSyncer.shutDown(z);
            this.mAudSyncer = null;
        }
        if (this.mPdu != null) {
            this.mPdu.shutDown(z);
            this.mPdu = null;
        }
        this.mContext = null;
        sInstance = null;
    }

    @VisibleForTesting
    static void resetInstanceForTest() {
        sInstance = null;
    }
}
