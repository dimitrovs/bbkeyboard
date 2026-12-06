package com.blackberry.inputmethod.core;

import com.blackberry.nuanceshim.NuanceSDK;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.i */
/* JADX INFO: loaded from: classes.dex */
public class C0693i extends AbstractC0679d {
    @Override // com.blackberry.inputmethod.core.AbstractC0679d, com.blackberry.inputmethod.core.InterfaceC0673c
    /* JADX INFO: renamed from: b */
    public InterfaceC0673c.a mo4304b(CharSequence charSequence, C0697m c0697m, NuanceSDK nuanceSDK) {
        return null;
    }

    @Override // com.blackberry.inputmethod.core.AbstractC0679d, com.blackberry.inputmethod.core.InterfaceC0673c
    /* JADX INFO: renamed from: a */
    public void mo4302a() {
        super.mo4302a();
        this.f3524a = true;
    }

    @Override // com.blackberry.inputmethod.core.AbstractC0679d, com.blackberry.inputmethod.core.InterfaceC0673c
    /* JADX INFO: renamed from: b */
    public InterfaceC0673c.b mo4305b() {
        return InterfaceC0673c.b.HANGUL;
    }

    /* JADX INFO: renamed from: a */
    private boolean m4662a(char c) {
        return Character.UnicodeBlock.HANGUL_SYLLABLES.equals(Character.UnicodeBlock.of(c));
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4663a(int i) {
        return Character.UnicodeBlock.HANGUL_SYLLABLES.equals(Character.UnicodeBlock.of(i));
    }

    /* JADX INFO: renamed from: b */
    private boolean m4664b(char c) {
        return Character.UnicodeBlock.HANGUL_COMPATIBILITY_JAMO.equals(Character.UnicodeBlock.of(c));
    }

    @Override // com.blackberry.inputmethod.core.InterfaceC0673c
    /* JADX INFO: renamed from: a */
    public void mo4303a(CharSequence charSequence, NuanceSDK nuanceSDK) {
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            if (m4662a(cCharAt)) {
                for (char c : nuanceSDK.decodeHangul(Character.toString(cCharAt), false).toCharArray()) {
                    nuanceSDK.processKeyBySymbol(c);
                }
            } else if (m4664b(cCharAt)) {
                char cCompatibilityJamoToJamoTransform = nuanceSDK.compatibilityJamoToJamoTransform(cCharAt);
                if (cCompatibilityJamoToJamoTransform != 0) {
                    nuanceSDK.processKeyBySymbol(cCompatibilityJamoToJamoTransform);
                }
            } else {
                nuanceSDK.processKeyBySymbol(cCharAt);
            }
        }
    }

    @Override // com.blackberry.inputmethod.core.AbstractC0679d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String mo4306b(CharSequence charSequence, NuanceSDK nuanceSDK) {
        return nuanceSDK.buildHangul();
    }
}
