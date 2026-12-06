package com.blackberry.inputmethod.tutorial.onboarding;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.os.Process;
import android.os.UserManager;
import android.preference.PreferenceManager;
import android.support.v4.app.NotificationCompat;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.keyboard.KeyboardSwitcher;
import com.blackberry.keyboard.R;

/* JADX INFO: loaded from: classes.dex */
public class OnboardingSnoozeReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (action == null || !action.equals("com.blackberry.keyboard.ON_BOARDING_SNOOZE")) {
            return;
        }
        if (KeyboardSwitcher.getInstance().m6827e()) {
            if (((UserManager) context.getSystemService("user")).getSerialNumberForUser(Process.myUserHandle()) == 0) {
                m7880a(context);
                return;
            }
            return;
        }
        Settings.m5007d(PreferenceManager.getDefaultSharedPreferences(context), 0);
    }

    /* JADX INFO: renamed from: a */
    public static void m7880a(Context context) {
        String string = context.getResources().getString(R.string.onboarding_notification_title);
        String string2 = context.getResources().getString(R.string.onboarding_notification_message);
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        Intent intent = new Intent(context, (Class<?>) OnboardingActivity.class);
        intent.putExtra("IS_DISMISS", true);
        Intent intent2 = new Intent(context, (Class<?>) OnboardingActivity.class);
        intent2.putExtra("IS_SNOOZE", true);
        Intent intent3 = new Intent(context, (Class<?>) OnboardingActivity.class);
        intent3.putExtra("CONTENT", true);
        PendingIntent activity = PendingIntent.getActivity(context, 0, intent3, 134217728);
        NotificationCompat.Builder builderAddAction = new NotificationCompat.Builder(context, "onboarding").setSmallIcon(R.drawable.ic_inputboard_keyboard_icon_24dp).setLargeIcon(BitmapFactory.decodeResource(context.getResources(), R.drawable.onboarding_notification_icon)).setContentTitle((CharSequence) string).setStyle(new NotificationCompat.BigTextStyle().bigText(string2)).setContentText(string2).setColor(context.getResources().getColor(R.color.onboarding_toast_color)).addAction(R.drawable.ic_alarm_black_24dp, context.getString(R.string.onboarding_notification_snooze), PendingIntent.getActivity(context, 2, intent2, 134217728)).addAction(R.drawable.ic_close_grey600_24dp, context.getString(R.string.onboarding_notification_dismiss), PendingIntent.getActivity(context, 1, intent, 134217728));
        builderAddAction.setContentIntent(activity);
        Notification notificationBuild = builderAddAction.build();
        notificationBuild.flags |= 16;
        notificationBuild.defaults |= 1;
        notificationManager.notify(1, notificationBuild);
        Settings.m5007d(PreferenceManager.getDefaultSharedPreferences(context), Settings.m5030m(PreferenceManager.getDefaultSharedPreferences(context)) + 1);
    }
}
