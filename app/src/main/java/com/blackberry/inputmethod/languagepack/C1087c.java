package com.blackberry.inputmethod.languagepack;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Looper;
import android.support.v4.app.NotificationCompat;
import android.widget.Toast;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.core.utils.C0862ac;
import com.blackberry.inputmethod.core.utils.C0900t;
import com.blackberry.inputmethod.core.utils.SubtypeLocaleUtils;
import com.blackberry.keyboard.R;
import com.blackberry.nuanceshim.C1134a;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: com.blackberry.inputmethod.languagepack.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1087c {

    /* JADX INFO: renamed from: a */
    private static List<a> f6518a = Collections.synchronizedList(new LinkedList());

    /* JADX INFO: renamed from: b */
    private static boolean f6519b = false;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.languagepack.c$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo7711a();

        /* JADX INFO: renamed from: a */
        void mo7712a(C1089e c1089e, C1134a.c.a aVar);

        /* JADX INFO: renamed from: b */
        void mo7713b();
    }

    /* JADX INFO: renamed from: a */
    public static void m7694a(a aVar) {
        f6518a.add(aVar);
    }

    /* JADX INFO: renamed from: b */
    public static void m7701b(a aVar) {
        f6518a.remove(aVar);
    }

    /* JADX INFO: renamed from: a */
    static void m7695a(C1089e c1089e, C1134a.c.a aVar) {
        Iterator it = m7690a(f6518a).iterator();
        while (it.hasNext()) {
            ((a) it.next()).mo7712a(c1089e, aVar);
        }
    }

    /* JADX INFO: renamed from: a */
    static void m7692a(Context context) {
        m7710h(context);
        Iterator it = m7690a(f6518a).iterator();
        while (it.hasNext()) {
            ((a) it.next()).mo7711a();
        }
    }

    /* JADX INFO: renamed from: a */
    static void m7691a() {
        Iterator it = m7690a(f6518a).iterator();
        while (it.hasNext()) {
            ((a) it.next()).mo7713b();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m7693a(Context context, boolean z) {
        SharedPreferences.Editor editorEdit = C1085a.m7666a(context).edit();
        editorEdit.putInt("downloadOverMetered", z ? 1 : 2);
        editorEdit.apply();
        f6519b = false;
    }

    /* JADX INFO: renamed from: b */
    public static int m7698b(Context context) {
        return C1085a.m7666a(context).getInt("downloadOverMetered", 0);
    }

    /* JADX INFO: renamed from: b */
    public static void m7700b(Context context, boolean z) {
        SharedPreferences.Editor editorEdit = C1085a.m7666a(context).edit();
        editorEdit.putInt("downloadOverWifi", z ? 1 : 2);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: c */
    public static void m7703c(Context context, boolean z) {
        SharedPreferences.Editor editorEdit = C1085a.m7666a(context).edit();
        editorEdit.putBoolean("showDownloadPrompt", z);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m7704c(Context context) {
        return C1085a.m7666a(context).getBoolean("showDownloadPrompt", true);
    }

    /* JADX INFO: renamed from: d */
    public static int m7705d(Context context) {
        return C1085a.m7666a(context).getInt("downloadOverWifi", C0900t.m5757a() ? 2 : 1);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m7707e(Context context) {
        return m7696a(m7708f(context), context);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m7696a(int i, Context context) {
        switch (i) {
            case 1:
                return !C0900t.m5757a() || m7705d(context) == 1 || m7698b(context) == 1;
            case 2:
                return m7698b(context) == 1;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m7697a(Context context, Locale locale) {
        int iM7708f = m7708f(context);
        boolean zM7696a = m7696a(iM7708f, context);
        if (!zM7696a) {
            if (iM7708f == 0) {
                if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                    m7699b(context, locale);
                } else {
                    C0861ab.m5533d("LPM", "A dictionary is available for " + locale + ", but there is no active network connection ");
                }
            } else if (((2 == iM7708f && m7698b(context) == 0) || (1 == iM7708f && m7705d(context) == 2 && m7704c(context))) && m7709g(context)) {
                C0861ab.m5532c("LPM", "Download language pack: showing dictionary available notification");
                m7706d(context, locale);
                m7702c(context, locale);
            }
        }
        if (zM7696a) {
            return C1086b.m7667a(context).m7680a(locale);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    private static int m7708f(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo == null ? false : activeNetworkInfo.isConnected()) {
            return connectivityManager.isActiveNetworkMetered() ? 2 : 1;
        }
        return 0;
    }

    /* JADX INFO: renamed from: g */
    private static boolean m7709g(Context context) {
        return C0862ac.m5535a(context.getContentResolver()) && C1086b.m7667a(context).m7682b();
    }

    /* JADX INFO: renamed from: b */
    private static void m7699b(Context context, Locale locale) {
        Toast.makeText(context, String.format(context.getString(R.string.lang_pack_available_no_network), SubtypeLocaleUtils.m5620b(locale.toString())), 1).show();
    }

    /* JADX INFO: renamed from: c */
    private static void m7702c(Context context, Locale locale) {
        Toast.makeText(context, String.format(context.getString(R.string.lang_pack_available_no_wifi), SubtypeLocaleUtils.m5620b(locale.toString())), 1).show();
    }

    /* JADX INFO: renamed from: d */
    private static void m7706d(Context context, Locale locale) {
        String string = locale.toString();
        Intent intent = new Intent();
        intent.setClass(context, DownloadOverMeteredDialog.class);
        intent.putExtra("size", 1800000);
        intent.putExtra("locale", string);
        intent.addFlags(813694976);
        PendingIntent activity = PendingIntent.getActivity(context, 0, intent, 1207959552);
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (activity == null || notificationManager == null) {
            C0861ab.m5534e("LPM", "Null notificationIntent or notificationManager");
            return;
        }
        String str = String.format(context.getString(R.string.dict_available_notification_title), locale.getDisplayName());
        notificationManager.notify(3, new NotificationCompat.Builder(context, "language_pack").setAutoCancel(true).setContentIntent(activity).setContentTitle((CharSequence) str).setContentText(context.getString(R.string.dict_available_notification_description)).setTicker(str).setOngoing(false).setOnlyAlertOnce(true).setColor(context.getResources().getColor(R.color.notification_accent_color)).setPriority(-1).setVisibility(-1).setCategory("recommendation").setSmallIcon(R.drawable.ic_notify_dictionary).build());
        f6519b = true;
    }

    /* JADX INFO: renamed from: h */
    private static void m7710h(Context context) {
        if (f6519b && m7708f(context) == 1) {
            ((NotificationManager) context.getSystemService("notification")).cancel(3);
            f6519b = false;
        }
    }

    /* JADX INFO: renamed from: a */
    private static <T> List<T> m7690a(List<T> list) {
        return new LinkedList(list);
    }
}
