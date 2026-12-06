package com.blackberry.inputmethod.languagepack;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.support.v4.app.NotificationCompat;
import com.blackberry.inputmethod.core.C0732s;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.core.utils.C0896p;
import com.blackberry.inputmethod.core.utils.SubtypeLocaleUtils;
import com.blackberry.keyboard.R;
import com.blackberry.nuanceshim.C1134a;
import com.blackberry.nuanceshim.C1136c;
import com.blackberry.nuanceshim.NuanceSDK;
import java.io.File;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.blackberry.inputmethod.languagepack.e */
/* JADX INFO: loaded from: classes.dex */
public class C1089e {

    /* JADX INFO: renamed from: a */
    private static final Map<String, C1089e> f6527a = new HashMap();

    /* JADX INFO: renamed from: b */
    private C1134a f6528b;

    /* JADX INFO: renamed from: c */
    private boolean f6529c = false;

    /* JADX INFO: renamed from: d */
    private NotificationManager f6530d;

    /* JADX INFO: renamed from: a */
    public static C1089e m7721a(Context context, Locale locale, C1136c c1136c) {
        C1089e c1089e = f6527a.get(locale.toLanguageTag());
        if (c1089e != null) {
            return c1089e;
        }
        C1089e c1089e2 = new C1089e(new C1134a(context, locale, c1136c));
        f6527a.put(locale.toLanguageTag(), c1089e2);
        return c1089e2;
    }

    /* JADX INFO: renamed from: a */
    static Set<String> m7722a(Context context) {
        return C1134a.m7959a(context);
    }

    /* JADX INFO: renamed from: a */
    static void m7724a(Context context, String str) {
        C1134a.m7960a(context, str);
    }

    C1089e(C1134a c1134a) {
        this.f6528b = c1134a;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C1089e)) {
            return false;
        }
        return this.f6528b.equals(((C1089e) obj).f6528b);
    }

    /* JADX INFO: renamed from: a */
    boolean m7729a(Locale locale) {
        return this.f6528b.m7975a(locale);
    }

    public int hashCode() {
        return this.f6528b.m7974a().hashCode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized void m7726a(C1134a.c.a aVar, Context context) {
        this.f6529c = false;
        switch (aVar) {
            case SUCCESS:
                C0861ab.m5532c("LPM", this.f6528b.m7974a() + " language pack downloaded. Current version: " + this.f6528b.m7981f());
                m7723a(R.string.installation_complete, false, R.string.language, context, false, false);
                break;
            case FAILED_DOWNLOAD:
            case FAILED_INSTALLATION:
            case FAILED_IO_EXCEPTION:
            case FAILED_SHA_VALIDATION:
                C0861ab.m5533d("LPM", "Download unsuccessful");
                m7723a(R.string.error_downloading, false, R.string.language_failed, context, false, true);
                break;
            case FAILED_INSUFFICIENT_SPACE:
                C0861ab.m5533d("LPM", "Insufficient space");
                m7723a(R.string.insufficient_space, false, R.string.language_failed, context, false, true);
                break;
            default:
                C0861ab.m5534e("LPM", "Unexpected download status : " + aVar);
                break;
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.languagepack.e$a */
    private class a implements C1134a.c {

        /* JADX INFO: renamed from: b */
        private Context f6533b;

        public a(Context context) {
            this.f6533b = context;
        }

        @Override // com.blackberry.nuanceshim.C1134a.c
        /* JADX INFO: renamed from: a */
        public void mo7736a(String str, C1134a.c.a aVar) {
            if (aVar == C1134a.c.a.SUCCESS) {
                File fileM7966b = C1134a.m7966b(this.f6533b, str);
                if (!C0732s.m4875a().registerLdb(fileM7966b.getAbsolutePath()) || !C0732s.m4877c().registerLdb(fileM7966b.getAbsolutePath())) {
                    C1134a.m7961a(fileM7966b);
                    aVar = C1134a.c.a.FAILED_INSTALLATION;
                }
            }
            C1089e.this.m7726a(aVar, this.f6533b);
            C1087c.m7695a(C1089e.this, aVar);
        }
    }

    /* JADX INFO: renamed from: b */
    synchronized boolean m7731b(Context context) {
        if (this.f6529c) {
            C0861ab.m5532c("LPM", "Download already in progress for language " + this.f6528b.m7974a());
            return false;
        }
        this.f6529c = this.f6528b.m7976a(C1087c.m7698b(context) == 1, C1087c.m7705d(context) == 1, new a(context));
        if (this.f6529c) {
            m7723a(R.string.installing_language, true, R.string.language, context, true, false);
        } else {
            C0861ab.m5532c("LPM", "No update available for language " + this.f6528b.m7974a());
        }
        return this.f6529c;
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m7732c(Context context) {
        if (this.f6528b.m7984i()) {
            m7723a(R.string.cancel_download, true, R.string.not_downloaded, context, true, false);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m7723a(int i, boolean z, int i2, Context context, boolean z2, boolean z3) {
        String string;
        if (C0896p.m5750b()) {
            return;
        }
        String strM7989a = C1136c.m7989a(this.f6528b.m7977b().getLanguage());
        String strM5620b = SubtypeLocaleUtils.m5620b(strM7989a);
        if (z) {
            string = String.format(context.getString(i), strM5620b);
        } else {
            string = context.getString(i);
        }
        String str = String.format(context.getString(i2), strM5620b);
        int iHashCode = strM7989a.hashCode();
        NotificationCompat.Builder vibrate = new NotificationCompat.Builder(context, "language_pack").setContentTitle((CharSequence) string).setContentText(str).setTicker(string).setSmallIcon(z3 ? R.drawable.ic_warning_black_18dp : R.drawable.ic_file_download_white_18dp).setShowWhen(false).setAutoCancel(true).setOngoing(false).setProgress(0, 0, z2).setContentIntent(PendingIntent.getActivity(context, 0, new Intent(), 0)).setLights(-65536, z3 ? 500 : 0, z3 ? 500 : 0).setPriority(-1).setVisibility(-1).setCategory("status").setColor(context.getResources().getColor(R.color.notification_accent_color)).setVibrate(new long[]{0, 250});
        this.f6530d = (NotificationManager) context.getSystemService("notification");
        this.f6530d.notify(iHashCode, vibrate.build());
    }

    /* JADX INFO: renamed from: a */
    public boolean m7728a() {
        return this.f6528b.m7980e();
    }

    /* JADX INFO: renamed from: b */
    boolean m7730b() {
        return this.f6529c;
    }

    /* JADX INFO: renamed from: c */
    public boolean m7733c() {
        return this.f6528b.m7978c();
    }

    /* JADX INFO: renamed from: d */
    void m7734d() {
        Locale localeM7977b = this.f6528b.m7977b();
        this.f6528b.m7983h();
        C0732s.m4875a().deregisterLdb(localeM7977b.getLanguage(), localeM7977b.getCountry());
    }

    /* JADX INFO: renamed from: e */
    String m7735e() {
        return this.f6528b.m7974a();
    }

    /* JADX INFO: renamed from: a */
    static boolean m7727a(NuanceSDK nuanceSDK, C1089e[] c1089eArr) {
        Locale[] localeArr = new Locale[c1089eArr.length];
        for (int i = 0; i < c1089eArr.length; i++) {
            if (!c1089eArr[i].m7733c()) {
                C0861ab.m5533d("LPM", "Can't set language to unsupported locale");
                return false;
            }
            localeArr[i] = c1089eArr[i].f6528b.m7977b();
        }
        return nuanceSDK.setLanguage(localeArr);
    }
}
