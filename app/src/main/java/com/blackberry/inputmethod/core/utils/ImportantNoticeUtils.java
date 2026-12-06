package com.blackberry.inputmethod.core.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import com.blackberry.keyboard.R;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.u */
/* JADX INFO: loaded from: classes.dex */
public final class ImportantNoticeUtils {

    @UsedForTesting
    static final String KEY_IMPORTANT_NOTICE_VERSION = "important_notice_version";

    @UsedForTesting
    static final String KEY_TIMESTAMP_OF_FIRST_IMPORTANT_NOTICE = "timestamp_of_first_important_notice";

    @UsedForTesting
    static final long TIMEOUT_OF_IMPORTANT_NOTICE = TimeUnit.HOURS.toMillis(23);

    /* JADX INFO: renamed from: a */
    private static final String f4569a = "u";

    private ImportantNoticeUtils() {
    }

    /* JADX INFO: renamed from: f */
    private static boolean m5764f(Context context) {
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "user_setup_complete") == 0;
        } catch (Settings.SettingNotFoundException unused) {
            Log.w(f4569a, "Can't find settings in Settings.Secure: key=user_setup_complete");
            return false;
        }
    }

    @UsedForTesting
    static SharedPreferences getImportantNoticePreferences(Context context) {
        return context.getSharedPreferences("important_notice_pref", 0);
    }

    @UsedForTesting
    static int getCurrentImportantNoticeVersion(Context context) {
        return context.getResources().getInteger(R.integer.config_important_notice_version);
    }

    @UsedForTesting
    static int getLastImportantNoticeVersion(Context context) {
        return getImportantNoticePreferences(context).getInt(KEY_IMPORTANT_NOTICE_VERSION, 0);
    }

    /* JADX INFO: renamed from: a */
    public static int getNextImportantNoticeVersion(Context context) {
        return getLastImportantNoticeVersion(context) + 1;
    }

    /* JADX INFO: renamed from: g */
    private static boolean m5765g(Context context) {
        return getCurrentImportantNoticeVersion(context) > getLastImportantNoticeVersion(context);
    }

    @UsedForTesting
    static boolean hasTimeoutPassed(Context context, long j) {
        SharedPreferences importantNoticePreferences = getImportantNoticePreferences(context);
        if (!importantNoticePreferences.contains(KEY_TIMESTAMP_OF_FIRST_IMPORTANT_NOTICE)) {
            importantNoticePreferences.edit().putLong(KEY_TIMESTAMP_OF_FIRST_IMPORTANT_NOTICE, j).apply();
        }
        return j - importantNoticePreferences.getLong(KEY_TIMESTAMP_OF_FIRST_IMPORTANT_NOTICE, j) >= TIMEOUT_OF_IMPORTANT_NOTICE;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m5760b(Context context) {
        if (!m5765g(context) || TextUtils.isEmpty(m5762d(context)) || m5764f(context)) {
            return false;
        }
        if (!hasTimeoutPassed(context, System.currentTimeMillis())) {
            return true;
        }
        updateLastImportantNoticeVersion(context);
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static void updateLastImportantNoticeVersion(Context context) {
        getImportantNoticePreferences(context).edit().putInt(KEY_IMPORTANT_NOTICE_VERSION, getNextImportantNoticeVersion(context)).remove(KEY_TIMESTAMP_OF_FIRST_IMPORTANT_NOTICE).apply();
    }

    /* JADX INFO: renamed from: d */
    public static String m5762d(Context context) {
        int nextImportantNoticeVersion = getNextImportantNoticeVersion(context);
        String[] stringArray = context.getResources().getStringArray(R.array.important_notice_title_array);
        if (nextImportantNoticeVersion <= 0 || nextImportantNoticeVersion >= stringArray.length) {
            return null;
        }
        return stringArray[nextImportantNoticeVersion];
    }

    /* JADX INFO: renamed from: e */
    public static String m5763e(Context context) {
        int nextImportantNoticeVersion = getNextImportantNoticeVersion(context);
        String[] stringArray = context.getResources().getStringArray(R.array.important_notice_contents_array);
        if (nextImportantNoticeVersion <= 0 || nextImportantNoticeVersion >= stringArray.length) {
            return null;
        }
        return stringArray[nextImportantNoticeVersion];
    }
}
