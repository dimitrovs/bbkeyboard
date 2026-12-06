package com.blackberry.inputmethod.tutorial.onboarding;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlarmManager;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.support.v4.content.res.ResourcesCompat;
import android.text.format.Time;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.blackberry.inputmethod.core.BlackBerryIME;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.keyboard.KeyboardSwitcher;
import com.blackberry.inputmethod.keyboard.slideboard.C1079a;
import com.blackberry.inputmethod.keyboard.slideboard.C1081c;
import com.blackberry.inputmethod.tutorial.C1095c;
import com.blackberry.inputmethod.tutorial.C1099g;
import com.blackberry.inputmethod.tutorial.C1105m;
import com.blackberry.keyboard.R;
import com.blackberry.widget.viewCarousel.ViewCarousel;

/* JADX INFO: loaded from: classes.dex */
public class OnboardingActivity extends Activity {

    /* JADX INFO: renamed from: a */
    private ViewCarousel mIntroductoryCarousel;

    /* JADX INFO: renamed from: b */
    private C1111a f6625b;

    /* JADX INFO: renamed from: c */
    private int f6626c;

    /* JADX INFO: renamed from: d */
    private final ViewCarousel.InterfaceC1171a f6627d = new ViewCarousel.InterfaceC1171a() { // from class: com.blackberry.inputmethod.tutorial.onboarding.OnboardingActivity.1
        @Override // com.blackberry.widget.viewCarousel.ViewCarousel.InterfaceC1171a
        /* JADX INFO: renamed from: a */
        public void mo7877a(int i, float f, int i2) {
        }

        @Override // com.blackberry.widget.viewCarousel.ViewCarousel.InterfaceC1171a
        /* JADX INFO: renamed from: b */
        public void mo7878b(int i) {
        }

        @Override // com.blackberry.widget.viewCarousel.ViewCarousel.InterfaceC1171a
        /* JADX INFO: renamed from: a */
        public void mo7876a(int i) {
            if (OnboardingActivity.this.f6625b != null) {
                if (i == OnboardingActivity.this.f6626c) {
                    OnboardingActivity.this.f6625b.m7883a();
                } else {
                    OnboardingActivity.this.f6625b.m7884b();
                }
            }
        }

        @Override // com.blackberry.widget.viewCarousel.ViewCarousel.InterfaceC1171a
        /* JADX INFO: renamed from: c */
        public void mo7879c(int i) {
            if (i == 2) {
                m7875a();
            } else if (i == 1) {
                Settings.m4998b(PreferenceManager.getDefaultSharedPreferences(OnboardingActivity.this), true);
                m7875a();
            }
        }

        /* JADX INFO: renamed from: a */
        private void m7875a() {
            if (Build.VERSION.SDK_INT >= 23) {
                OnboardingActivity.this.m7869b();
            } else {
                OnboardingActivity.this.finish();
            }
        }
    };

    /* JADX INFO: renamed from: e */
    private final C1095c f6628e = new C1095c();

    /* JADX INFO: renamed from: f */
    private FrameLayout f6629f;

    /* JADX INFO: renamed from: g */
    private int f6630g;

    /* JADX INFO: renamed from: c */
    static /* synthetic */ int m7870c(OnboardingActivity onboardingActivity) {
        int i = onboardingActivity.f6630g;
        onboardingActivity.f6630g = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.tutorial.onboarding.OnboardingActivity$a */
    private class C1110a {

        /* JADX INFO: renamed from: a */
        public final View f6633a;

        /* JADX INFO: renamed from: b */
        public final int f6634b;

        /* JADX INFO: renamed from: c */
        public final ImageView mIntroductorySlideHeader;

        /* JADX INFO: renamed from: d */
        public final TextView mIntroductorySlideBodyTitle;

        /* JADX INFO: renamed from: e */
        public final TextView mIntroductorySlideBodyContent;

        public C1110a(int i, CharSequence charSequence, CharSequence charSequence2) {
            Resources resources = OnboardingActivity.this.getResources();
            this.f6633a = OnboardingActivity.this.getLayoutInflater().inflate(R.layout.introductory_slide_template, (ViewGroup) OnboardingActivity.this.f6629f, false);
            this.f6634b = OnboardingActivity.this.f6630g;
            this.mIntroductorySlideHeader = (ImageView) this.f6633a.findViewById(R.id.introductory_slide_header);
            this.mIntroductorySlideBodyTitle = (TextView) this.f6633a.findViewById(R.id.introductory_slide_body_title);
            this.mIntroductorySlideBodyContent = (TextView) this.f6633a.findViewById(R.id.introductory_slide_body_content);
            this.mIntroductorySlideHeader.setImageDrawable(ResourcesCompat.getDrawable(resources, i, null));
            this.mIntroductorySlideBodyTitle.setText(charSequence);
            this.mIntroductorySlideBodyContent.setText(charSequence2);
            OnboardingActivity.m7870c(OnboardingActivity.this);
        }
    }

    @Override // android.app.Activity
    protected void onStart() {
        C1099g c1099gM7844r;
        super.onStart();
        NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
        if (getIntent().getBooleanExtra("IS_SNOOZE", false)) {
            notificationManager.cancel(1);
            Intent intent = new Intent(this, (Class<?>) OnboardingSnoozeReceiver.class);
            intent.setAction("com.blackberry.keyboard.ON_BOARDING_SNOOZE");
            PendingIntent broadcast = PendingIntent.getBroadcast(this, 0, intent, 134217728);
            long jCurrentTimeMillis = System.currentTimeMillis() + 86400000;
            new Time().set(jCurrentTimeMillis);
            ((AlarmManager) getSystemService("alarm")).set(1, jCurrentTimeMillis, broadcast);
            finish();
        } else if (getIntent().getBooleanExtra("IS_DISMISS", false)) {
            notificationManager.cancel(1);
            finish();
        }
        C1105m c1105mM7822a = C1105m.m7822a();
        if (c1105mM7822a != null && (c1099gM7844r = c1105mM7822a.m7844r(this)) != null) {
            c1099gM7844r.m7763a();
        }
        notificationManager.cancel(1);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.introductory);
        this.f6629f = new FrameLayout(this);
        this.mIntroductoryCarousel = (ViewCarousel) findViewById(R.id.introductory_carousel);
        this.mIntroductoryCarousel.setMarginBelowOverlayDp(getResources().getInteger(R.integer.onboarding_view_carousel_bottom_margin));
        this.mIntroductoryCarousel.m8217a(this.f6627d);
        this.f6629f.addView(new C1110a(R.drawable.onboarding_page_one_inputboard, getString(R.string.onboarding_slide1_header), getString(R.string.onboarding_slide1_text)).f6633a);
        this.f6629f.addView(new C1110a(R.drawable.onboarding_page_two_inputboard, getString(R.string.onboarding_slide2_title), getString(R.string.onboarding_slide2_text)).f6633a);
        this.f6629f.addView(new C1110a(R.drawable.onboarding_page_three_inputboard, getString(R.string.onboarding_slide3_title), getString(R.string.onboarding_slide3_text)).f6633a);
        this.f6629f.addView(new C1110a(R.drawable.onboarding_page_four_inputboard, getString(R.string.onboarding_slide4_title), getString(R.string.onboarding_slide4_text)).f6633a);
        m7867a();
        this.f6628e.m7745a(this.f6629f);
        this.mIntroductoryCarousel.setAdapter(this.f6628e);
        if (m7871c()) {
            this.mIntroductoryCarousel.setPage(this.f6626c);
        }
        this.mIntroductoryCarousel.setOverlayOptions(31);
    }

    /* JADX INFO: renamed from: a */
    private void m7867a() {
        if (KeyboardSwitcher.getInstance().m6827e()) {
            BlackBerryIME blackBerryIME = (BlackBerryIME) KeyboardSwitcher.getInstance().m6815ah();
            C1081c c1081cM4110ay = blackBerryIME.m4110ay();
            C1079a c1079aM4111az = blackBerryIME.m4111az();
            if (c1081cM4110ay == null || c1079aM4111az == null) {
                return;
            }
            this.f6625b = new C1111a(this, this.f6629f, c1081cM4110ay, c1079aM4111az);
            this.f6629f.addView(this.f6625b.m7885c());
            int i = this.f6630g;
            this.f6626c = i;
            this.f6630g = i + 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(23)
    /* JADX INFO: renamed from: b */
    public void m7869b() {
        if (!android.provider.Settings.canDrawOverlays(this)) {
            Toast.makeText(this, getResources().getString(R.string.onboarding_overlay_ask_permission_toast_msg), 1).show();
            startActivityForResult(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + getPackageName())), 1234);
            return;
        }
        finish();
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        new Handler().postDelayed(new Runnable() { // from class: com.blackberry.inputmethod.tutorial.onboarding.OnboardingActivity.2
            @Override // java.lang.Runnable
            public void run() {
                OnboardingActivity.this.finish();
            }
        }, 250L);
    }

    /* JADX INFO: renamed from: c */
    private boolean m7871c() {
        return Settings.m5033n(PreferenceManager.getDefaultSharedPreferences(this));
    }
}
