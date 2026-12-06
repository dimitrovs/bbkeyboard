package com.blackberry.inputmethod.core;

import android.content.res.Resources;
import android.view.inputmethod.InputMethodSubtype;
import com.blackberry.inputmethod.core.inputlogic.C0678e;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.settings.SettingsValues;
import com.blackberry.inputmethod.core.suggestions.CJKSuggestionGridView;
import com.blackberry.inputmethod.core.suggestions.CJKSuggestionStripView;
import com.blackberry.inputmethod.core.suggestions.FlickSuggestionView;
import com.blackberry.inputmethod.core.suggestions.SuggestionStripView;
import com.blackberry.inputmethod.core.utils.C0860aa;
import com.blackberry.inputmethod.core.utils.ImportantNoticeUtils;
import com.blackberry.inputmethod.core.utils.ResourceUtils;
import com.blackberry.inputmethod.core.utils.SubtypeLocaleUtils;
import com.blackberry.inputmethod.keyboard.KeyboardSwitcher;
import com.blackberry.inputmethod.keyboard.autofillintegration.AutoFillIntegrator;
import com.blackberry.inputmethod.keyboard.auxbar.C0960a;
import com.blackberry.inputmethod.keyboard.emoji.EmojiPalettesView;
import com.blackberry.inputmethod.keyboard.inputboard.C1005c;
import com.blackberry.inputmethod.keyboard.inputboard.C1008f;
import com.blackberry.inputmethod.keyboard.inputboard.C1011i;
import com.blackberry.inputmethod.keyboard.p063a.C0951a;
import com.blackberry.inputmethod.voice.VoiceInput;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.n */
/* JADX INFO: loaded from: classes.dex */
public class C0712n implements CJKSuggestionStripView.InterfaceC0824c, SuggestionStripView.InterfaceC0835c, AutoFillIntegrator.c, EmojiPalettesView.InterfaceC0969b, KeyboardSwitcher.a, C1005c.a, C1008f.a, VoiceInput.a {

    /* JADX INFO: renamed from: a */
    private static final String f3692a = "n";

    /* JADX INFO: renamed from: b */
    private BlackBerryIME f3693b;

    /* JADX INFO: renamed from: c */
    private Settings f3694c;

    /* JADX INFO: renamed from: d */
    private KeyboardSwitcher f3695d;

    /* JADX INFO: renamed from: e */
    private SubtypeSwitcher f3696e;

    /* JADX INFO: renamed from: f */
    private SuggestionStripView f3697f;

    /* JADX INFO: renamed from: g */
    private CJKSuggestionStripView f3698g;

    /* JADX INFO: renamed from: h */
    private CJKSuggestionGridView f3699h;

    /* JADX INFO: renamed from: i */
    private FlickSuggestionView f3700i;

    /* JADX INFO: renamed from: j */
    private AutoFillIntegrator f3701j;

    /* JADX INFO: renamed from: k */
    private C0960a f3702k;

    /* JADX INFO: renamed from: l */
    private C0951a f3703l;

    public C0712n(BlackBerryIME blackBerryIME) {
        this.f3693b = blackBerryIME;
    }

    /* JADX INFO: renamed from: a */
    public void m4770a() {
        this.f3694c = Settings.getInstance();
        this.f3695d = this.f3693b.m4088ac();
        this.f3696e = SubtypeSwitcher.getInstance();
        this.f3701j = AutoFillIntegrator.m6423a(this.f3693b.getApplicationContext());
        this.f3697f = this.f3693b.m4098am();
        this.f3698g = this.f3693b.m4099an();
        this.f3699h = this.f3693b.m4100ao();
        this.f3700i = this.f3693b.m4101ap();
        this.f3702k = this.f3693b.m4102aq();
        this.f3703l = this.f3693b.m4103ar();
    }

    /* JADX INFO: renamed from: y */
    private SuggestionStripView m4768y() {
        if (this.f3697f == null) {
            this.f3697f = this.f3693b.m4098am();
        }
        return this.f3697f;
    }

    /* JADX INFO: renamed from: z */
    private CJKSuggestionStripView m4769z() {
        if (this.f3698g == null) {
            this.f3698g = this.f3693b.m4099an();
        }
        return this.f3698g;
    }

    /* JADX INFO: renamed from: A */
    private CJKSuggestionGridView m4759A() {
        if (this.f3699h == null) {
            this.f3699h = this.f3693b.m4100ao();
        }
        return this.f3699h;
    }

    /* JADX INFO: renamed from: B */
    private FlickSuggestionView m4760B() {
        if (this.f3700i == null) {
            this.f3700i = this.f3693b.m4101ap();
        }
        return this.f3700i;
    }

    /* JADX INFO: renamed from: b */
    public void m4775b() {
        if (C0678e.m4544e()) {
            this.f3695d.m6838p().m7050g();
        } else if (m4800w()) {
            this.f3695d.m6838p().m7042a(false);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m4778c() {
        C1011i c1011iM6838p = this.f3695d.m6838p();
        if (c1011iM6838p != null) {
            if (this.f3695d.m6787Q()) {
                c1011iM6838p.m7037a(-42);
            } else {
                c1011iM6838p.m7054k();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m4781d() {
        this.f3695d.m6838p().m7050g();
    }

    @Override // com.blackberry.inputmethod.core.suggestions.SuggestionStripView.InterfaceC0835c
    /* JADX INFO: renamed from: e */
    public void mo4782e() {
        m4768y().setVisibility(8);
        this.f3695d.m6838p().m7042a(true);
    }

    @Override // com.blackberry.inputmethod.core.suggestions.CJKSuggestionStripView.InterfaceC0824c
    /* JADX INFO: renamed from: f */
    public void mo4783f() {
        m4769z().setVisibility(8);
        this.f3695d.m6838p().m7042a(true);
    }

    @Override // com.blackberry.inputmethod.core.suggestions.SuggestionStripView.InterfaceC0835c
    /* JADX INFO: renamed from: g */
    public void mo4784g() {
        this.f3695d.m6838p().m7038a(this.f3697f.getHeight(), -1);
    }

    @Override // com.blackberry.inputmethod.core.suggestions.CJKSuggestionStripView.InterfaceC0824c
    /* JADX INFO: renamed from: h */
    public void mo4785h() {
        this.f3695d.m6838p().m7038a(this.f3698g.getHeight(), -1);
    }

    @Override // com.blackberry.inputmethod.core.suggestions.CJKSuggestionStripView.InterfaceC0824c, com.blackberry.inputmethod.core.suggestions.SuggestionStripView.InterfaceC0835c
    /* JADX INFO: renamed from: i */
    public void mo4786i() {
        C1011i c1011iM6838p = this.f3695d.m6838p();
        if (c1011iM6838p != null) {
            c1011iM6838p.m7050g();
            c1011iM6838p.m7038a(0, 0);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m4771a(int i) {
        if (i == 0) {
            m4759A().m5254a(false);
        } else {
            if (i != 8) {
                return;
            }
            m4759A().m5254a(true);
        }
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.C1008f.a
    /* JADX INFO: renamed from: j */
    public void mo4787j() {
        m4767b(4);
        this.f3693b.m4069a(true, true, true);
        this.f3693b.m4105at().m4506l();
        m4801x();
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.C1008f.a
    /* JADX INFO: renamed from: k */
    public void mo4788k() {
        this.f3695d.m6838p().m7060q();
        m4767b(0);
    }

    @Override // com.blackberry.inputmethod.voice.VoiceInput.a
    /* JADX INFO: renamed from: l */
    public void mo4789l() {
        this.f3695d.m6823c(0);
        m4767b(4);
    }

    @Override // com.blackberry.inputmethod.voice.VoiceInput.a
    /* JADX INFO: renamed from: m */
    public void mo4790m() {
        this.f3695d.m6823c(8);
        m4767b(0);
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.C1005c.a
    /* JADX INFO: renamed from: n */
    public void mo4791n() {
        this.f3695d.mo6841s();
        m4767b(4);
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.C1005c.a
    /* JADX INFO: renamed from: o */
    public void mo4792o() {
        this.f3695d.m6838p().m7060q();
        m4767b(0);
    }

    @Override // com.blackberry.inputmethod.keyboard.emoji.EmojiPalettesView.InterfaceC0969b
    /* JADX INFO: renamed from: p */
    public void mo4793p() {
        this.f3695d.m6838p().m7062s();
    }

    @Override // com.blackberry.inputmethod.keyboard.emoji.EmojiPalettesView.InterfaceC0969b
    /* JADX INFO: renamed from: q */
    public void mo4794q() {
        this.f3695d.m6838p().m7063t();
    }

    @Override // com.blackberry.inputmethod.keyboard.autofillintegration.AutoFillIntegrator.c
    /* JADX INFO: renamed from: r */
    public void mo4795r() {
        this.f3695d.m6838p().m7064u();
    }

    @Override // com.blackberry.inputmethod.keyboard.autofillintegration.AutoFillIntegrator.c
    /* JADX INFO: renamed from: s */
    public void mo4796s() {
        if (!(m4780c(Settings.getInstance().getCurrent(), this.f3693b.m4029H(), this.f3696e.m4261j()) && (this.f3698g.isShown() || m4768y().isShown())) && this.f3693b.m4082aJ()) {
            this.f3695d.m6838p().m7065v();
        }
    }

    @Override // com.blackberry.inputmethod.keyboard.KeyboardSwitcher.a
    /* JADX INFO: renamed from: t */
    public void mo4797t() {
        C1011i c1011iM6838p = this.f3695d.m6838p();
        if (m4768y().isShown() && this.f3693b.m4082aJ()) {
            c1011iM6838p.m7039a(this.f3697f, 1);
            m4768y().m5324f();
            return;
        }
        if (c1011iM6838p.m7049f()) {
            m4779c(true);
            if (m4768y().isShown()) {
                return;
            }
            AutoFillIntegrator autoFillIntegrator = this.f3701j;
            if (autoFillIntegrator != null) {
                autoFillIntegrator.m6433e();
            }
            c1011iM6838p.m7051h();
            return;
        }
        AutoFillIntegrator autoFillIntegrator2 = this.f3701j;
        if (autoFillIntegrator2 != null && autoFillIntegrator2.mo6439k()) {
            this.f3701j.mo6436h();
        }
        if (this.f3693b.m4082aJ()) {
            c1011iM6838p.m7052i();
        }
    }

    @Override // com.blackberry.inputmethod.keyboard.KeyboardSwitcher.a
    /* JADX INFO: renamed from: u */
    public void mo4798u() {
        if (!m4800w() && this.f3693b.m4148w() && !this.f3693b.m4107av().mo6439k()) {
            this.f3693b.m4109ax().m4781d();
        }
        this.f3693b.m4084aL();
    }

    /* JADX INFO: renamed from: b */
    private void m4767b(int i) {
        m4760B().setVisibility(i);
    }

    /* JADX INFO: renamed from: v */
    public boolean m4799v() {
        return this.f3694c.getCurrent().f4135br && !this.f3701j.mo6439k();
    }

    /* JADX INFO: renamed from: w */
    public boolean m4800w() {
        SettingsValues current = Settings.getInstance().getCurrent();
        return (!current.f4135br || this.f3701j.mo6439k() || m4780c(current, this.f3693b.m4029H(), this.f3696e.m4261j())) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    private boolean m4766a(SettingsValues settingsValues) {
        return settingsValues.m5175b();
    }

    /* JADX INFO: renamed from: C */
    private boolean m4761C() {
        return ImportantNoticeUtils.m5760b(this.f3693b);
    }

    /* JADX INFO: renamed from: a */
    public boolean m4774a(SettingsValues settingsValues, boolean z, InputMethodSubtype inputMethodSubtype) {
        if (C0860aa.m5508a() || C0860aa.m5514d()) {
            return false;
        }
        return m4780c(settingsValues, z, inputMethodSubtype);
    }

    /* JADX INFO: renamed from: b */
    public boolean m4777b(SettingsValues settingsValues, boolean z, InputMethodSubtype inputMethodSubtype) {
        if (C0860aa.m5508a() || C0860aa.m5514d()) {
            return m4780c(settingsValues, z, inputMethodSubtype);
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public boolean m4780c(SettingsValues settingsValues, boolean z, InputMethodSubtype inputMethodSubtype) {
        C0960a c0960a;
        C0951a c0951a;
        if ((m4761C() || m4766a(settingsValues) || settingsValues.m5171a()) && !settingsValues.f4041D.f3634c) {
            return !(m4762D() && SubtypeLocaleUtils.m5635i(inputMethodSubtype) && settingsValues.f4045H && settingsValues.f4046I && z && !settingsValues.m5185g()) && m4765G() && ((c0960a = this.f3702k) == null || !c0960a.m6570a()) && ((c0951a = this.f3703l) == null || !c0951a.m6417d());
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m4773a(boolean z, boolean z2, InputMethodSubtype inputMethodSubtype) {
        SettingsValues current = Settings.getInstance().getCurrent();
        if (m4765G() && !this.f3695d.m6787Q()) {
            this.f3697f.m5317a(m4774a(current, z, inputMethodSubtype), z2, z);
        }
        if (m4763E() && !this.f3695d.m6787Q()) {
            this.f3698g.m5265a(m4777b(current, z, inputMethodSubtype));
        }
        if (m4764F()) {
            this.f3699h.m5254a(false);
        }
        if (m4763E()) {
            this.f3698g.m5269c();
        }
    }

    /* JADX INFO: renamed from: x */
    public void m4801x() {
        if (m4765G()) {
            this.f3697f.m5317a(false, this.f3693b.isFullscreenMode(), this.f3693b.m4029H());
        }
        if (m4762D()) {
            this.f3700i.m5293a();
        }
        if (m4763E()) {
            this.f3698g.m5265a(false);
            this.f3698g.m5269c();
        }
        if (m4764F()) {
            this.f3699h.m5254a(false);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m4772a(boolean z) {
        SettingsValues current = this.f3694c.getCurrent();
        if (m4765G() && m4774a(current, this.f3693b.m4029H(), this.f3696e.m4261j())) {
            if (z) {
                Resources resources = this.f3693b.getApplicationContext().getResources();
                this.f3697f.m5316a(this.f3693b.isFullscreenMode(), this.f3693b.m4029H(), ResourceUtils.m5585a(resources), resources.getInteger(R.integer.config_input_board_bar_slide_in_animation));
                return;
            }
            this.f3697f.m5322d();
            this.f3697f.m5317a(true, this.f3693b.isFullscreenMode(), this.f3693b.m4029H());
            m4781d();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m4776b(boolean z) {
        SettingsValues current = this.f3694c.getCurrent();
        if (m4763E() && m4777b(current, this.f3693b.m4029H(), this.f3696e.m4261j())) {
            if (z) {
                Resources resources = this.f3693b.getApplicationContext().getResources();
                this.f3698g.m5266a(m4777b(current, this.f3693b.m4029H(), this.f3696e.m4261j()), ResourceUtils.m5585a(resources), resources.getInteger(R.integer.config_input_board_bar_slide_in_animation));
            } else {
                this.f3698g.m5262a();
                this.f3698g.m5265a(m4777b(current, this.f3693b.m4029H(), this.f3696e.m4261j()));
                m4781d();
            }
        }
        if (m4764F()) {
            this.f3699h.m5254a(false);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m4779c(boolean z) {
        C1011i c1011iM6838p;
        m4772a(z);
        m4776b(z);
        if (!m4800w() || (c1011iM6838p = this.f3695d.m6838p()) == null) {
            return;
        }
        c1011iM6838p.m7042a(false);
    }

    /* JADX INFO: renamed from: D */
    private boolean m4762D() {
        return this.f3700i != null;
    }

    /* JADX INFO: renamed from: E */
    private boolean m4763E() {
        return this.f3698g != null;
    }

    /* JADX INFO: renamed from: F */
    private boolean m4764F() {
        return this.f3699h != null;
    }

    /* JADX INFO: renamed from: G */
    private boolean m4765G() {
        return this.f3697f != null;
    }
}
