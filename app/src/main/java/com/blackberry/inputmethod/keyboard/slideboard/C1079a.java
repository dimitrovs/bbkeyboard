package com.blackberry.inputmethod.keyboard.slideboard;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.inputmethod.InputMethodSubtype;
import com.blackberry.inputmethod.core.BlackBerryIME;
import com.blackberry.inputmethod.core.SubtypeSwitcher;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.settings.SettingsValues;
import com.blackberry.inputmethod.core.utils.C0859a;
import com.blackberry.inputmethod.core.utils.ResourceUtils;
import com.blackberry.inputmethod.keyboard.Key;
import com.blackberry.inputmethod.keyboard.Keyboard;
import com.blackberry.inputmethod.keyboard.KeyboardLayoutSet;
import com.blackberry.inputmethod.keyboard.SimplifiedKeyboardView;
import java.util.Currency;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.slideboard.a */
/* JADX INFO: loaded from: classes.dex */
public class C1079a implements SimplifiedKeyboardView.InterfaceC0949a {

    /* JADX INFO: renamed from: a */
    private BlackBerryIME f6408a;

    /* JADX INFO: renamed from: b */
    private SubtypeSwitcher f6409b;

    /* JADX INFO: renamed from: c */
    private Settings f6410c;

    /* JADX INFO: renamed from: d */
    private NumericSubpanelKeyboardView f6411d;

    /* JADX INFO: renamed from: e */
    private List<String> f6412e;

    /* JADX INFO: renamed from: f */
    private Locale f6413f;

    @Override // com.blackberry.inputmethod.keyboard.SimplifiedKeyboardView.InterfaceC0949a
    /* JADX INFO: renamed from: a */
    public void mo6374a(Key key) {
    }

    @Override // com.blackberry.inputmethod.keyboard.SimplifiedKeyboardView.InterfaceC0949a
    /* JADX INFO: renamed from: b */
    public void mo6376b(Key key) {
    }

    public C1079a(BlackBerryIME blackBerryIME, SubtypeSwitcher subtypeSwitcher, Settings settings) {
        this.f6408a = blackBerryIME;
        this.f6409b = subtypeSwitcher;
        this.f6410c = settings;
        this.f6412e = this.f6410c.getCurrent().f4063Z;
        this.f6413f = this.f6409b.getCurrentSubtypeLocale();
    }

    /* JADX INFO: renamed from: a */
    public void m7553a(NumericSubpanelKeyboardView numericSubpanelKeyboardView) {
        this.f6411d = numericSubpanelKeyboardView;
        numericSubpanelKeyboardView.setKeyboard(m7548a(this.f6409b.getCurrentSubtypeLocale()));
        numericSubpanelKeyboardView.setOnKeyEventListener(this);
        numericSubpanelKeyboardView.m7540a(this.f6410c.getCurrent().f4051N);
        numericSubpanelKeyboardView.m7541a(this.f6410c.getCurrent().f4063Z);
    }

    /* JADX INFO: renamed from: a */
    private Keyboard m7548a(Locale locale) {
        return m7549b(locale).m6734a(41, false);
    }

    /* JADX INFO: renamed from: b */
    private KeyboardLayoutSet m7549b(Locale locale) {
        KeyboardLayoutSet.a aVar = new KeyboardLayoutSet.a(this.f6408a, null);
        aVar.m6746a(C0859a.m5499a(locale.toString(), "slide_numeric_sub_panel"));
        this.f6413f = locale;
        Resources resources = this.f6408a.getResources();
        aVar.m6745a(ResourceUtils.m5585a(resources) / 2, ResourceUtils.m5595c(resources));
        aVar.m6748a();
        return aVar.m6751b();
    }

    @Override // com.blackberry.inputmethod.keyboard.SimplifiedKeyboardView.InterfaceC0949a
    /* JADX INFO: renamed from: a */
    public void mo6375a(Key key, boolean z) {
        this.f6408a.mo4052a(key.m6232c(), -6, -6, SystemClock.uptimeMillis(), false);
    }

    /* JADX INFO: renamed from: a */
    public void m7551a(InputMethodSubtype inputMethodSubtype) {
        if (this.f6411d != null) {
            String str = this.f6412e.size() > 8 ? this.f6412e.get(8) : "";
            Locale locale = this.f6413f;
            String symbol = Currency.getInstance(Locale.getDefault()).getSymbol();
            this.f6411d.setKeyboard(m7548a(new Locale(inputMethodSubtype.getLocale())));
            if (!str.equals(symbol)) {
                this.f6411d.m7541a(this.f6412e);
            } else {
                this.f6411d.m7544b(this.f6412e);
            }
            this.f6412e = this.f6410c.getCurrent().f4063Z;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m7552a(SettingsValues settingsValues) {
        boolean z = !this.f6412e.equals(settingsValues.f4063Z);
        this.f6412e = settingsValues.f4063Z;
        NumericSubpanelKeyboardView numericSubpanelKeyboardView = this.f6411d;
        if (numericSubpanelKeyboardView != null && z) {
            numericSubpanelKeyboardView.m7541a(this.f6412e);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m7550a() {
        this.f6408a = null;
        NumericSubpanelKeyboardView numericSubpanelKeyboardView = this.f6411d;
        if (numericSubpanelKeyboardView != null) {
            numericSubpanelKeyboardView.setGestureDetector(null);
            this.f6411d = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m7554b(NumericSubpanelKeyboardView numericSubpanelKeyboardView) {
        numericSubpanelKeyboardView.setKeyboard(m7548a(this.f6409b.getCurrentSubtypeLocale()));
        numericSubpanelKeyboardView.m7540a(this.f6410c.getCurrent().f4051N);
    }
}
