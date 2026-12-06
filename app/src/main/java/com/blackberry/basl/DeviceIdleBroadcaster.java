package com.blackberry.basl;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import com.google.common.annotations.VisibleForTesting;

/* JADX INFO: loaded from: classes.dex */
class DeviceIdleBroadcaster {
    private static final int ALARM_FLAGS = 134217728;
    private static final int ALARM_REQUEST_CODE_BATTERY_CHECK = 1;
    private static final int ALARM_REQUEST_CODE_SCREEN_OFF_THRESHOLD = 0;
    static final int CHARGING_IDLE_END_BATTERY_PERCENT = 40;
    static final int CHARGING_IDLE_START_BATTERY_PERCENT = 42;
    static final int NOT_CHARGING_IDLE_END_BATTERY_PERCENT = 50;
    static final int NOT_CHARGING_IDLE_START_BATTERY_PERCENT = 52;
    private static final String TAG = "DeviceIdleBroadcaster";
    private static long mBatteryCheckIntervalMs = 3600000;
    private static long mScreenOffThresholdMs = 300000;
    private static volatile DeviceIdleBroadcaster sInstance;
    private final BatteryChangedReceiver mBatteryChangedReceiver;
    private final BatteryCheckAlarmBroadcastReceiver mBatteryCheckAlarmReceiver;
    private final Context mContext;
    private volatile boolean mIsBatteryChangedReceiverRegistered;
    private volatile boolean mIsBatteryCheckAlarmReceiverRegistered;
    private BatteryInfo mLastBatteryInfo;
    private final ScreenOffThresholdAlarmReceiver mScreenOffThresholdAlarmReceiver;
    private final ScreenStateReceiver mScreenStateReceiver;

    @VisibleForTesting
    static final String ALARM_INTENT_ACTION_SCREEN_OFF_THRESHOLD = DeviceIdleBroadcaster.class.getPackage().getName() + ".ACTION_SCREEN_OFF_THRESHOLD";

    @VisibleForTesting
    static final String ALARM_INTENT_ACTION_BATTERY_CHECK = DeviceIdleBroadcaster.class.getPackage().getName() + ".ACTION_BATTERY_CHECK";
    private volatile DeviceState mDeviceState = DeviceState.DEVICE_ACTIVE;
    private boolean mIsInitialised = false;

    @VisibleForTesting
    enum DeviceState {
        DEVICE_ACTIVE,
        SCREEN_OFF_BELOW_THRESHOLD,
        SCREEN_OFF_ABOVE_THRESHOLD,
        DEVICE_IDLE
    }

    static class BatteryInfo {
        boolean isCharging;
        int percent;

        BatteryInfo() {
        }
    }

    private class ScreenOffThresholdAlarmReceiver extends BroadcastReceiver {
        private ScreenOffThresholdAlarmReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!DeviceIdleBroadcaster.ALARM_INTENT_ACTION_SCREEN_OFF_THRESHOLD.equals(intent.getAction())) {
                LogUtil.m3605w(DeviceIdleBroadcaster.TAG, "Invalid action received");
                return;
            }
            DeviceIdleBroadcaster.this.registerBatteryCheckAlarmReceiver();
            DeviceIdleBroadcaster.this.scheduleBatteryCheckAlarm();
            if (DeviceIdleBroadcaster.shouldStartIdleState(DeviceIdleBroadcaster.this.registerBatteryChangedReceiver())) {
                DeviceIdleBroadcaster.this.enterDeviceIdle();
            } else {
                DeviceIdleBroadcaster.this.mDeviceState = DeviceState.SCREEN_OFF_ABOVE_THRESHOLD;
            }
        }
    }

    private class ScreenStateReceiver extends BroadcastReceiver {
        private ScreenStateReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if ("android.intent.action.SCREEN_ON".equals(action)) {
                DeviceIdleBroadcaster.this.screenOn();
            } else if ("android.intent.action.SCREEN_OFF".equals(action)) {
                DeviceIdleBroadcaster.this.screenOff();
            }
        }
    }

    private class BatteryChangedReceiver extends BroadcastReceiver {
        private BatteryChangedReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            DeviceIdleBroadcaster.this.onBatteryInfoReceived(DeviceIdleBroadcaster.getBatteryInfo(intent));
        }
    }

    private class BatteryCheckAlarmBroadcastReceiver extends BroadcastReceiver {
        private BatteryCheckAlarmBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            DeviceIdleBroadcaster.this.onBatteryInfoReceived(DeviceIdleBroadcaster.this.getBatteryInfoWithoutReceiver());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onBatteryInfoReceived(BatteryInfo batteryInfo) {
        if (!hasBatteryInfoChanged(batteryInfo)) {
            LogUtil.m3602d(TAG, "Battery unchanged");
        }
        switch (this.mDeviceState) {
            case DEVICE_IDLE:
                if (shouldEndIdleState(batteryInfo)) {
                    this.mDeviceState = DeviceState.SCREEN_OFF_ABOVE_THRESHOLD;
                    leaveDeviceIdle();
                }
                break;
            case SCREEN_OFF_ABOVE_THRESHOLD:
                if (shouldStartIdleState(batteryInfo)) {
                    enterDeviceIdle();
                }
                break;
            default:
                LogUtil.m3605w(TAG, "Should not receive battery change while in " + this.mDeviceState);
                break;
        }
    }

    static DeviceIdleBroadcaster getInstance(Context context) {
        DeviceIdleBroadcaster deviceIdleBroadcaster = sInstance;
        if (deviceIdleBroadcaster == null) {
            synchronized (DeviceIdleBroadcaster.class) {
                deviceIdleBroadcaster = sInstance;
                if (deviceIdleBroadcaster == null) {
                    deviceIdleBroadcaster = new DeviceIdleBroadcaster(context);
                    sInstance = deviceIdleBroadcaster;
                }
            }
        }
        return deviceIdleBroadcaster;
    }

    @VisibleForTesting
    DeviceIdleBroadcaster(Context context, long j, long j2) {
        this.mScreenStateReceiver = new ScreenStateReceiver();
        this.mScreenOffThresholdAlarmReceiver = new ScreenOffThresholdAlarmReceiver();
        this.mBatteryChangedReceiver = new BatteryChangedReceiver();
        this.mBatteryCheckAlarmReceiver = new BatteryCheckAlarmBroadcastReceiver();
        this.mContext = context;
        mScreenOffThresholdMs = j;
        mBatteryCheckIntervalMs = j2;
    }

    private DeviceIdleBroadcaster(Context context) {
        this.mScreenStateReceiver = new ScreenStateReceiver();
        this.mScreenOffThresholdAlarmReceiver = new ScreenOffThresholdAlarmReceiver();
        this.mBatteryChangedReceiver = new BatteryChangedReceiver();
        this.mBatteryCheckAlarmReceiver = new BatteryCheckAlarmBroadcastReceiver();
        this.mContext = context;
    }

    synchronized void initialise() {
        if (this.mIsInitialised) {
            LogUtil.m3605w(TAG, "DIB already initialised!");
            return;
        }
        this.mIsInitialised = true;
        registerScreenReceiver();
        registerScreenOffThresholdReceiver();
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.blackberry.basl.DeviceIdleBroadcaster.1
            @Override // java.lang.Runnable
            public void run() {
                DeviceIdleBroadcaster.this.mDeviceState = DeviceState.DEVICE_ACTIVE;
                if (DeviceIdleBroadcaster.this.isScreenInteractive()) {
                    DeviceIdleBroadcaster.this.screenOn();
                } else {
                    DeviceIdleBroadcaster.this.screenOff();
                }
                DeviceIdleBroadcaster.this.broadcastDeviceState(false);
            }
        });
    }

    @VisibleForTesting
    ScreenStateReceiver getScreenStateReceiver() {
        return this.mScreenStateReceiver;
    }

    @VisibleForTesting
    BatteryChangedReceiver getBatteryChangedReceiver() {
        return this.mBatteryChangedReceiver;
    }

    @VisibleForTesting
    ScreenOffThresholdAlarmReceiver getScreenOffThresholdAlarmReceiver() {
        return this.mScreenOffThresholdAlarmReceiver;
    }

    synchronized void shutdown() {
        if (this.mIsInitialised) {
            this.mIsInitialised = false;
            unregisterAllReceivers();
            cancelScreenOffThresholdAlarm();
            cancelBatteryCheckAlarm();
        }
        sInstance = null;
    }

    private void registerScreenReceiver() {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        this.mContext.registerReceiver(this.mScreenStateReceiver, intentFilter);
    }

    private void registerScreenOffThresholdReceiver() {
        this.mContext.registerReceiver(this.mScreenOffThresholdAlarmReceiver, new IntentFilter(ALARM_INTENT_ACTION_SCREEN_OFF_THRESHOLD));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BatteryInfo registerBatteryChangedReceiver() {
        Intent intentRegisterReceiver = this.mContext.registerReceiver(this.mBatteryChangedReceiver, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        this.mIsBatteryChangedReceiverRegistered = true;
        return getBatteryInfo(intentRegisterReceiver);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void registerBatteryCheckAlarmReceiver() {
        this.mContext.registerReceiver(this.mBatteryCheckAlarmReceiver, new IntentFilter(ALARM_INTENT_ACTION_BATTERY_CHECK));
        this.mIsBatteryCheckAlarmReceiverRegistered = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BatteryInfo getBatteryInfoWithoutReceiver() {
        return getBatteryInfo(this.mContext.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED")));
    }

    private synchronized void unregisterAllReceivers() {
        this.mContext.unregisterReceiver(this.mScreenOffThresholdAlarmReceiver);
        this.mContext.unregisterReceiver(this.mScreenStateReceiver);
        unregisterBatteryCheckAlarmReceiver();
        unregisterBatteryChangedReceiver();
    }

    private synchronized void unregisterBatteryChangedReceiver() {
        if (this.mIsBatteryChangedReceiverRegistered) {
            this.mContext.unregisterReceiver(this.mBatteryChangedReceiver);
            this.mIsBatteryChangedReceiverRegistered = false;
        }
    }

    private synchronized void unregisterBatteryCheckAlarmReceiver() {
        if (this.mIsBatteryCheckAlarmReceiverRegistered) {
            this.mContext.unregisterReceiver(this.mBatteryCheckAlarmReceiver);
            this.mIsBatteryCheckAlarmReceiverRegistered = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static BatteryInfo getBatteryInfo(Intent intent) {
        boolean z = intent.getIntExtra("status", -1) == 2;
        int iRound = Math.round((intent.getIntExtra("level", -1) / intent.getIntExtra("scale", -1)) * 100.0f);
        BatteryInfo batteryInfo = new BatteryInfo();
        batteryInfo.isCharging = z;
        batteryInfo.percent = iRound;
        return batteryInfo;
    }

    private boolean hasBatteryInfoChanged(BatteryInfo batteryInfo) {
        BatteryInfo batteryInfo2 = this.mLastBatteryInfo;
        if (batteryInfo2 != null && batteryInfo2.isCharging == batteryInfo.isCharging && this.mLastBatteryInfo.percent == batteryInfo.percent) {
            return false;
        }
        this.mLastBatteryInfo = batteryInfo;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isScreenInteractive() {
        PowerManager powerManager = (PowerManager) this.mContext.getSystemService("power");
        if (powerManager == null) {
            LogUtil.m3603e(TAG, "Power manager is null");
            return false;
        }
        return powerManager.isInteractive();
    }

    @VisibleForTesting
    DeviceState getState() {
        return this.mDeviceState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enterDeviceIdle() {
        LogUtil.m3602d(TAG, "Device is now idle");
        this.mDeviceState = DeviceState.DEVICE_IDLE;
        broadcastDeviceState(true);
    }

    private void leaveDeviceIdle() {
        LogUtil.m3602d(TAG, "Device is now active");
        unregisterBatteryChangedReceiver();
        broadcastDeviceState(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void broadcastDeviceState(boolean z) {
        String str;
        if (z) {
            str = BaslConstants.ACTION_DEVICE_IDLE;
        } else {
            str = BaslConstants.ACTION_DEVICE_ACTIVE;
        }
        LogUtil.m3602d(TAG, "Broadcasting " + str);
        this.mContext.sendBroadcast(new Intent(str));
    }

    private void scheduleScreenOffThresholdAlarm() {
        AlarmManager alarmManager = (AlarmManager) this.mContext.getSystemService("alarm");
        if (alarmManager == null) {
            LogUtil.m3603e(TAG, "Alarm manager is null");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() + mScreenOffThresholdMs;
        LogUtil.m3602d(TAG, "Scheduling alarm at " + jCurrentTimeMillis);
        alarmManager.setExact(0, jCurrentTimeMillis, getScreenOffThresholdAlarmPendingIntent());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scheduleBatteryCheckAlarm() {
        AlarmManager alarmManager = (AlarmManager) this.mContext.getSystemService("alarm");
        if (alarmManager == null) {
            LogUtil.m3603e(TAG, "Alarm manager is null");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() + mBatteryCheckIntervalMs;
        LogUtil.m3602d(TAG, "Scheduling battery alarm at " + jCurrentTimeMillis);
        alarmManager.setInexactRepeating(0, jCurrentTimeMillis, mBatteryCheckIntervalMs, getBatteryCheckAlarmPendingIntent());
    }

    private PendingIntent getScreenOffThresholdAlarmPendingIntent() {
        return PendingIntent.getBroadcast(this.mContext, 0, new Intent(ALARM_INTENT_ACTION_SCREEN_OFF_THRESHOLD), ALARM_FLAGS);
    }

    private PendingIntent getBatteryCheckAlarmPendingIntent() {
        return PendingIntent.getBroadcast(this.mContext, 1, new Intent(ALARM_INTENT_ACTION_BATTERY_CHECK), ALARM_FLAGS);
    }

    private void cancelScreenOffThresholdAlarm() {
        LogUtil.m3602d(TAG, "Cancelling screen alarm");
        AlarmManager alarmManager = (AlarmManager) this.mContext.getSystemService("alarm");
        if (alarmManager == null) {
            LogUtil.m3603e(TAG, "Alarm manager is null");
        } else {
            alarmManager.cancel(getScreenOffThresholdAlarmPendingIntent());
        }
    }

    private void cancelBatteryCheckAlarm() {
        LogUtil.m3602d(TAG, "Cancelling battery alarm");
        AlarmManager alarmManager = (AlarmManager) this.mContext.getSystemService("alarm");
        if (alarmManager == null) {
            LogUtil.m3603e(TAG, "Alarm manager is null");
        } else {
            alarmManager.cancel(getBatteryCheckAlarmPendingIntent());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void screenOn() {
        LogUtil.m3602d(TAG, "Screen is on");
        switch (this.mDeviceState) {
            case DEVICE_IDLE:
                leaveDeviceIdle();
                unregisterBatteryCheckAlarmReceiver();
                cancelBatteryCheckAlarm();
                break;
            case SCREEN_OFF_ABOVE_THRESHOLD:
                unregisterBatteryChangedReceiver();
                unregisterBatteryCheckAlarmReceiver();
                cancelBatteryCheckAlarm();
                break;
            case SCREEN_OFF_BELOW_THRESHOLD:
                cancelScreenOffThresholdAlarm();
                break;
        }
        this.mDeviceState = DeviceState.DEVICE_ACTIVE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void screenOff() {
        LogUtil.m3602d(TAG, "Screen is off");
        if (this.mDeviceState == DeviceState.DEVICE_ACTIVE) {
            this.mDeviceState = DeviceState.SCREEN_OFF_BELOW_THRESHOLD;
            scheduleScreenOffThresholdAlarm();
        } else {
            LogUtil.m3603e(TAG, "Should not get screen_off without screen_on");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean shouldStartIdleState(BatteryInfo batteryInfo) {
        if (batteryInfo.isCharging) {
            return batteryInfo.percent >= 42;
        }
        return batteryInfo.percent >= 52;
    }

    private static boolean shouldEndIdleState(BatteryInfo batteryInfo) {
        if (batteryInfo.isCharging) {
            return batteryInfo.percent < 40;
        }
        return batteryInfo.percent < 50;
    }
}
