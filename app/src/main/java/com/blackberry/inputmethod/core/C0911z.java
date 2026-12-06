package com.blackberry.inputmethod.core;

import com.blackberry.inputmethod.core.utils.StringUtils;
import com.blackberry.nuanceshim.NuanceSDK;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.z */
/* JADX INFO: loaded from: classes.dex */
public class C0911z extends AbstractC0679d {
    @Override // com.blackberry.inputmethod.core.InterfaceC0673c
    /* JADX INFO: renamed from: a */
    public void mo4303a(CharSequence charSequence, NuanceSDK nuanceSDK) {
    }

    @Override // com.blackberry.inputmethod.core.AbstractC0679d, com.blackberry.inputmethod.core.InterfaceC0673c
    /* JADX INFO: renamed from: b */
    public InterfaceC0673c.a mo4304b(CharSequence charSequence, C0697m c0697m, NuanceSDK nuanceSDK) {
        return null;
    }

    @Override // com.blackberry.inputmethod.core.AbstractC0679d, com.blackberry.inputmethod.core.InterfaceC0673c
    /* JADX INFO: renamed from: a */
    public void mo4302a() {
        super.mo4302a();
        this.f3524a = false;
    }

    @Override // com.blackberry.inputmethod.core.AbstractC0679d, com.blackberry.inputmethod.core.InterfaceC0673c
    /* JADX INFO: renamed from: b */
    public InterfaceC0673c.b mo4305b() {
        return InterfaceC0673c.b.JAPANESE_ROMAJI;
    }

    @Override // com.blackberry.inputmethod.core.AbstractC0679d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String mo4306b(CharSequence charSequence, NuanceSDK nuanceSDK) {
        String inlineWord = nuanceSDK.getInlineWord();
        return (StringUtils.m5495i(charSequence.toString()) && StringUtils.m5495i(inlineWord) && StringUtils.m5481b(charSequence.toString(), inlineWord, nuanceSDK.getPrimaryLanguage())) ? charSequence.toString() : inlineWord;
    }
}
