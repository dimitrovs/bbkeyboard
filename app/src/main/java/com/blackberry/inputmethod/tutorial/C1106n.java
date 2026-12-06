package com.blackberry.inputmethod.tutorial;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blackberry.keyboard.R;
import com.blackberry.widget.p067a.AbstractC1150b;
import com.blackberry.widget.p067a.C1153e;
import com.blackberry.widget.p067a.C1158j;
import com.blackberry.widget.p067a.EnumC1152d;
import com.blackberry.widget.p067a.InterfaceC1155g;

/* JADX INFO: renamed from: com.blackberry.inputmethod.tutorial.n */
/* JADX INFO: loaded from: classes.dex */
public class C1106n {

    /* JADX INFO: renamed from: a */
    private WindowManager.LayoutParams f6607a;

    /* JADX INFO: renamed from: b */
    private WindowManager f6608b;

    /* JADX INFO: renamed from: c */
    private C1153e f6609c;

    /* JADX INFO: renamed from: d */
    private View f6610d;

    /* JADX INFO: renamed from: e */
    private LinearLayout f6611e;

    /* JADX INFO: renamed from: f */
    private boolean f6612f;

    /* JADX INFO: renamed from: g */
    private AbstractC1150b f6613g;

    /* JADX INFO: renamed from: h */
    private Button f6614h;

    /* JADX INFO: renamed from: i */
    private a f6615i;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.tutorial.n$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo7820a();
    }

    public C1106n() {
        this.f6607a = new WindowManager.LayoutParams(-2, -2, Build.VERSION.SDK_INT >= 26 ? 2038 : 2003, 8, -3);
        this.f6612f = false;
        WindowManager.LayoutParams layoutParams = this.f6607a;
        layoutParams.gravity = 55;
        layoutParams.horizontalWeight = 1.0f;
    }

    public C1106n(boolean z) {
        this.f6607a = new WindowManager.LayoutParams(-2, -2, Build.VERSION.SDK_INT >= 26 ? 2038 : 2003, 8, -3);
        this.f6612f = false;
        WindowManager.LayoutParams layoutParams = this.f6607a;
        layoutParams.gravity = 8388693;
        layoutParams.horizontalWeight = 0.9f;
    }

    /* JADX INFO: renamed from: a */
    public void m7851a(Button button) {
        this.f6614h = button;
        this.f6612f = true;
    }

    /* JADX INFO: renamed from: a */
    public void m7852a(a aVar) {
        this.f6615i = aVar;
    }

    /* JADX INFO: renamed from: a */
    public void m7847a(int i) {
        this.f6613g = new C1158j.a().m8124a(EnumC1152d.COACH_MARK).mo8127a(10000L).m8123a(i).m8125a(new InterfaceC1155g() { // from class: com.blackberry.inputmethod.tutorial.n.1
            @Override // com.blackberry.widget.p067a.InterfaceC1155g
            /* JADX INFO: renamed from: a */
            public void mo7859a(AbstractC1150b abstractC1150b) {
            }

            @Override // com.blackberry.widget.p067a.InterfaceC1155g
            /* JADX INFO: renamed from: a */
            public void mo7860a(AbstractC1150b abstractC1150b, InterfaceC1155g.a aVar) {
                C1106n.this.m7846a();
            }

            @Override // com.blackberry.widget.p067a.InterfaceC1155g
            /* JADX INFO: renamed from: a */
            public void mo7861a(AbstractC1150b abstractC1150b, InterfaceC1155g.b bVar) {
                switch (AnonymousClass4.f6621a[bVar.ordinal()]) {
                    case 1:
                        C1106n.this.m7856d();
                        break;
                    case 2:
                        C1106n.this.m7857e();
                        break;
                }
            }
        }).m8128b();
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.tutorial.n$4 */
    static /* synthetic */ class AnonymousClass4 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f6621a = new int[InterfaceC1155g.b.values().length];

        static {
            try {
                f6621a[InterfaceC1155g.b.BUTTON_TIMEOUT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6621a[InterfaceC1155g.b.BUTTON_NEUTRAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m7849a(Context context, int i) {
        if (m7854b()) {
            return;
        }
        if (Build.VERSION.SDK_INT < 23 || Settings.canDrawOverlays(context)) {
            if (this.f6609c == null) {
                this.f6609c = new C1153e(context);
            }
            if (this.f6613g != null) {
                this.f6609c.mo8067a();
                this.f6609c.setCurrentAlert(this.f6613g);
                this.f6608b = (WindowManager) context.getSystemService("window");
                this.f6607a.y = m7853b(i);
                if (this.f6614h != null) {
                    if (this.f6611e == null) {
                        this.f6611e = new LinearLayout(context);
                        this.f6611e.setOrientation(1);
                        this.f6611e.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                        this.f6611e.addView(this.f6609c);
                        this.f6611e.addView(this.f6614h);
                        Drawable background = this.f6609c.getChildAt(1).getBackground();
                        this.f6611e.setBackgroundColor(background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0);
                    }
                    this.f6608b.addView(this.f6611e, this.f6607a);
                    return;
                }
                this.f6608b.addView(this.f6609c, this.f6607a);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m7846a() {
        if (m7854b()) {
            if (this.f6612f) {
                this.f6608b.removeView(this.f6611e);
            } else {
                this.f6608b.removeView(this.f6609c);
            }
        }
        this.f6608b = null;
    }

    /* JADX INFO: renamed from: b */
    boolean m7854b() {
        C1153e c1153e;
        return (this.f6608b == null || (c1153e = this.f6609c) == null || c1153e.getParent() == null) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public boolean m7855c() {
        return (this.f6608b == null || this.f6610d == null) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    public void m7856d() {
        m7846a();
    }

    /* JADX INFO: renamed from: e */
    public void m7857e() {
        if (m7854b()) {
            a aVar = this.f6615i;
            if (aVar != null) {
                aVar.mo7820a();
            }
            m7846a();
        }
    }

    /* JADX INFO: renamed from: b */
    public int m7853b(int i) {
        int iM7828c = C1105m.m7822a().m7828c();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.f6608b.getDefaultDisplay().getMetrics(displayMetrics);
        int i2 = displayMetrics.heightPixels - i;
        int i3 = i2 / 2;
        return (iM7828c + 50 <= i3 || iM7828c >= i + i3) ? iM7828c : i2 / 6;
    }

    /* JADX INFO: renamed from: a */
    public void m7850a(final Context context, final Intent intent, int i) {
        if (m7855c()) {
            return;
        }
        if (Build.VERSION.SDK_INT < 23 || Settings.canDrawOverlays(context)) {
            this.f6610d = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.onboarding_learn_more_layout, (ViewGroup) null);
            ImageView imageView = (ImageView) this.f6610d.findViewById(R.id.dismiss_onboard_toast_img);
            LinearLayout linearLayout = (LinearLayout) this.f6610d.findViewById(R.id.content_ll);
            ((TextView) this.f6610d.findViewById(R.id.onboarding_toast_title)).setText(R.string.onboarding_tutorial_click_for_keyboard_demo_title);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.blackberry.inputmethod.tutorial.n.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    C1106n.this.m7858f();
                }
            });
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.blackberry.inputmethod.tutorial.n.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    context.startActivity(intent);
                    C1106n.this.m7858f();
                }
            });
            this.f6608b = (WindowManager) context.getSystemService("window");
            m7848a(i, false);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m7848a(int i, boolean z) {
        WindowManager.LayoutParams layoutParams = this.f6607a;
        layoutParams.y = i + 15;
        if (!z) {
            this.f6608b.addView(this.f6610d, layoutParams);
        } else {
            this.f6608b.updateViewLayout(this.f6610d, layoutParams);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m7858f() {
        WindowManager windowManager = this.f6608b;
        if (windowManager != null) {
            windowManager.removeView(this.f6610d);
            this.f6608b = null;
            this.f6610d = null;
        }
    }
}
