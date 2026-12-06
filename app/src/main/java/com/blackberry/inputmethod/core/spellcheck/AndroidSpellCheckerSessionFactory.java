package com.blackberry.inputmethod.core.spellcheck;

import android.service.textservice.SpellCheckerService;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.spellcheck.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AndroidSpellCheckerSessionFactory {
    /* JADX INFO: renamed from: a */
    public static SpellCheckerService.Session newInstance(AndroidSpellCheckerService androidSpellCheckerService) {
        return new AndroidSpellCheckerSession(androidSpellCheckerService);
    }
}
