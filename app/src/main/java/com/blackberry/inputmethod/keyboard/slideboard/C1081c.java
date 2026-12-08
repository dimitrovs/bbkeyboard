package com.blackberry.inputmethod.keyboard.slideboard;

import android.content.Context;
import com.blackberry.inputmethod.core.BlackBerryIME;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.settings.SettingsValues;
import com.blackberry.inputmethod.core.utils.StringUtils;
import com.blackberry.keyboard.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.slideboard.c */
/* JADX INFO: loaded from: classes.dex */
public class C1081c implements QuickPhrasesView.InterfaceC1078a {

    /* JADX INFO: renamed from: a */
    private BlackBerryIME f6423a;

    /* JADX INFO: renamed from: b */
    private Settings f6424b;

    /* JADX INFO: renamed from: c */
    private QuickPhrasesView f6425c;

    public C1081c(BlackBerryIME blackBerryIME, Settings settings) {
        this.f6423a = blackBerryIME;
        this.f6424b = settings;
    }

    /* JADX INFO: renamed from: a */
    public void m7564a(QuickPhrasesView quickPhrasesView) {
        this.f6425c = quickPhrasesView;
        this.f6425c.setQuickPhrasesListener(this);
        this.f6425c.setQuickPhrases(m7561b(this.f6424b.getCurrent()));
    }

    /* JADX INFO: renamed from: a */
    public void m7562a() {
        if (m7568c()) {
            this.f6425c.setQuickPhrases(m7561b(this.f6424b.getCurrent()));
        }
    }

    /* JADX INFO: renamed from: b */
    public void m7565b() {
        if (m7568c()) {
            this.f6425c.setQuickPhrasesListener(null);
            this.f6425c = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m7568c() {
        return this.f6425c != null;
    }

    @Override // com.blackberry.inputmethod.keyboard.slideboard.QuickPhrasesView.InterfaceC1078a
    /* JADX INFO: renamed from: a */
    public void mo7547a(CharSequence charSequence, Context context) {
        this.f6423a.m4105at().m4464a(charSequence);
        m7567b(charSequence, context);
    }

    /* JADX INFO: renamed from: b */
    public void m7567b(CharSequence charSequence, Context context) {
        List<C1080b.c> listM7561b = m7561b(this.f6424b.getCurrent());
        for (C1080b.c cVar : listM7561b) {
            String strTrim = cVar.f6422b.trim();
            if (strTrim.equals(charSequence.toString().trim())) {
                boolean z = true;
                int iIndexOf = listM7561b.indexOf(cVar) + 1;
                if (!strTrim.equals(context.getString(R.string.pref_quick_phrase_1_default)) && !strTrim.equals(context.getString(R.string.pref_quick_phrase_2_default)) && !strTrim.equals(context.getString(R.string.pref_quick_phrase_3_default)) && !strTrim.equals(context.getString(R.string.pref_quick_phrase_4_default)) && !strTrim.equals(context.getString(R.string.pref_quick_phrase_5_default))) {
                    z = false;
                }
                this.f6423a.m4031J().m6157a(iIndexOf, z);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private List<C1080b.c> m7561b(SettingsValues settingsValues) {
        ArrayList arrayList = new ArrayList();
        m7560a(arrayList, settingsValues.f4057T);
        m7560a(arrayList, settingsValues.f4058U);
        m7560a(arrayList, settingsValues.f4059V);
        m7560a(arrayList, settingsValues.f4060W);
        m7560a(arrayList, settingsValues.f4061X);
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private static void m7560a(List<C1080b.c> list, String str) {
        if (StringUtils.m5491f(str)) {
            return;
        }
        list.add(new C1080b.c(str + " "));
    }

    /* JADX INFO: renamed from: a */
    public void m7563a(SettingsValues settingsValues) {
        QuickPhrasesView quickPhrasesView = this.f6425c;
        if (quickPhrasesView != null) {
            quickPhrasesView.setQuickPhrases(m7561b(settingsValues));
        }
    }

    /* JADX INFO: renamed from: b */
    public void m7566b(QuickPhrasesView quickPhrasesView) {
        quickPhrasesView.setQuickPhrases(m7561b(this.f6424b.getCurrent()));
    }
}
