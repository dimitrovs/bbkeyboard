package com.blackberry.inputmethod.core.quicksubtypeswitcher;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.blackberry.inputmethod.core.SubtypeSwitcher;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.core.utils.C0863ad;
import com.blackberry.inputmethod.core.utils.ResourceUtils;
import com.blackberry.inputmethod.core.utils.SubtypeLocaleUtils;
import com.blackberry.keyboard.R;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class LanguageSwitchNotificationStripView extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    private View mLanguageSwitchNotificationStrip;

    /* JADX INFO: renamed from: b */
    private final TextView mLanguageSwitchNotificationTextView;

    /* JADX INFO: renamed from: c */
    private ObjectAnimator f3761c;

    /* JADX INFO: renamed from: d */
    private ObjectAnimator f3762d;

    /* JADX INFO: renamed from: e */
    private ObjectAnimator f3763e;

    /* JADX INFO: renamed from: f */
    private AnimatorSet f3764f;

    /* JADX INFO: renamed from: g */
    private AnimatorSet f3765g;

    /* JADX INFO: renamed from: h */
    private boolean f3766h;

    /* JADX INFO: renamed from: i */
    private Toast f3767i;

    /* JADX INFO: renamed from: j */
    private int f3768j;

    public LanguageSwitchNotificationStripView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.suggestionStripViewStyle);
    }

    public LanguageSwitchNotificationStripView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f3766h = false;
        this.f3768j = 0;
        LayoutInflater.from(context).inflate(R.layout.language_switch_notification_strip, this);
        this.mLanguageSwitchNotificationStrip = findViewById(R.id.language_switch_notification_strip);
        setVisibility(8);
        this.mLanguageSwitchNotificationTextView = (TextView) findViewById(R.id.language_switch_notification_text_view);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        int integer = getContext().getResources().getInteger(R.integer.config_notification_duration_in_msec);
        this.f3761c = ObjectAnimator.ofFloat(this, "alpha", 0.0f, 1.0f);
        long j = integer / 2;
        this.f3761c.setDuration(j);
        this.f3761c.addListener(new AnimatorListenerAdapter() { // from class: com.blackberry.inputmethod.core.quicksubtypeswitcher.LanguageSwitchNotificationStripView.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                LanguageSwitchNotificationStripView.this.setVisibility(0);
            }
        });
        this.f3762d = ObjectAnimator.ofFloat(this, "alpha", 0.7f, 1.0f);
        this.f3762d.setDuration(j);
        this.f3762d.addListener(new AnimatorListenerAdapter() { // from class: com.blackberry.inputmethod.core.quicksubtypeswitcher.LanguageSwitchNotificationStripView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                LanguageSwitchNotificationStripView.this.setVisibility(0);
            }
        });
        this.f3763e = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.0f);
        this.f3763e.setDuration(j);
        this.f3763e.addListener(new AnimatorListenerAdapter() { // from class: com.blackberry.inputmethod.core.quicksubtypeswitcher.LanguageSwitchNotificationStripView.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                LanguageSwitchNotificationStripView.this.f3768j = 0;
                LanguageSwitchNotificationStripView.this.setVisibility(8);
            }
        });
        this.f3764f = new AnimatorSet();
        this.f3764f.playSequentially(this.f3761c, this.f3763e);
        this.f3765g = new AnimatorSet();
        this.f3765g.playSequentially(this.f3762d, this.f3763e);
        this.f3766h = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f3766h) {
            this.f3761c.removeAllListeners();
            this.f3762d.removeAllListeners();
            this.f3763e.removeAllListeners();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m4843b(int i) {
        C0861ab.m5532c("LSNSV", "updateState existing: " + this.f3768j + ", new state: " + i + ", text: " + ((Object) this.mLanguageSwitchNotificationTextView.getText()));
        if (i == 1) {
            if (this.f3768j == 2) {
                this.f3763e.start();
                this.mLanguageSwitchNotificationTextView.setText("");
            }
            this.f3768j = 1;
            return;
        }
        if (i == 2) {
            this.f3761c.start();
            this.f3768j = 2;
        } else if (this.f3768j != 0) {
            this.f3763e.start();
        }
    }

    public int getViewHeight() {
        if (this.mLanguageSwitchNotificationStrip == null || getVisibility() != 0) {
            return 0;
        }
        return this.mLanguageSwitchNotificationStrip.getHeight();
    }

    /* JADX INFO: renamed from: a */
    private String m4842a(String str) {
        StringBuilder sb = new StringBuilder(str);
        Set<Locale> setM4260i = SubtypeSwitcher.getInstance().m4260i();
        if (setM4260i != null) {
            for (Locale locale : setM4260i) {
                sb.append("/");
                sb.append(SubtypeLocaleUtils.m5620b(locale.toString()));
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    private void m4844b(String str) {
        Resources resources = getContext().getResources();
        int integer = resources.getInteger(R.integer.config_language_toast_y_offset) + (C0863ad.m5556k() ? ResourceUtils.m5592b(resources) : 0);
        Toast toast = this.f3767i;
        if (toast != null) {
            toast.cancel();
        }
        this.f3767i = Toast.makeText(getContext(), str, 0);
        this.f3767i.setGravity(81, 0, integer);
        this.f3767i.show();
    }

    /* JADX INFO: renamed from: a */
    public void m4845a(int i) {
        if (this.f3766h) {
            String strM5620b = SubtypeLocaleUtils.m5620b(SubtypeSwitcher.getInstance().m4261j().getLocale());
            String strM4842a = null;
            boolean z = false;
            switch (i) {
                case 0:
                    strM4842a = String.format(getResources().getString(R.string.notification_strip_no_dictionaries_available), strM5620b);
                    break;
                case 1:
                    strM4842a = m4842a(strM5620b);
                    break;
                case 2:
                    strM4842a = String.format(getResources().getString(R.string.notification_strip_downloading_suggestions), strM5620b);
                    z = true;
                    break;
                case 3:
                    strM4842a = String.format(getResources().getString(R.string.notification_strip_no_network), strM5620b);
                    break;
            }
            if (!z && i == 1) {
                m4844b(strM4842a);
            }
            if (strM4842a == null || strM4842a.equals(this.mLanguageSwitchNotificationTextView.getText())) {
                return;
            }
            this.mLanguageSwitchNotificationTextView.setText(strM4842a);
            m4843b(z ? 2 : 1);
        }
    }
}
