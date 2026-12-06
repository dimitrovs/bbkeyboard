package com.blackberry.inputmethod.keyboard.internal;

import android.view.inputmethod.InputMethodSubtype;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.ao */
/* JADX INFO: loaded from: classes.dex */
public final class LanguageOnSpacebarHelper {

    /* JADX INFO: renamed from: a */
    private List<InputMethodSubtype> mEnabledSubtypes = Collections.emptyList();

    /* JADX INFO: renamed from: b */
    private boolean mIsSystemLanguageSameAsInputLanguage;

    /* JADX INFO: renamed from: a */
    public void updateEnabledSubtypes(List<InputMethodSubtype> list) {
        this.mEnabledSubtypes = list;
    }

    /* JADX INFO: renamed from: a */
    public void updateIsSystemLanguageSameAsInputLanguage(boolean z) {
        this.mIsSystemLanguageSameAsInputLanguage = z;
    }
}
