package com.blackberry.inputmethod.core;

import com.blackberry.nuanceshim.NuanceSDK;
import java.text.Normalizer;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.ae */
/* JADX INFO: loaded from: classes.dex */
public class C0668ae extends AbstractC0679d {

    /* JADX INFO: renamed from: d */
    private static final ArrayList<Character> f3407d = new ArrayList<>();

    @Override // com.blackberry.inputmethod.core.AbstractC0679d, com.blackberry.inputmethod.core.InterfaceC0673c
    /* JADX INFO: renamed from: a */
    public void mo4302a() {
        super.mo4302a();
        this.f3524a = true;
    }

    static {
        f3407d.add((char) 232);
        f3407d.add((char) 233);
        f3407d.add((char) 7867);
        f3407d.add((char) 7869);
        f3407d.add((char) 7865);
        f3407d.add((char) 234);
        f3407d.add((char) 7873);
        f3407d.add((char) 7871);
        f3407d.add((char) 7875);
        f3407d.add((char) 7877);
        f3407d.add((char) 7879);
        f3407d.add((char) 7923);
        f3407d.add((char) 253);
        f3407d.add((char) 7927);
        f3407d.add((char) 7929);
        f3407d.add((char) 7925);
        f3407d.add((char) 249);
        f3407d.add((char) 250);
        f3407d.add((char) 7911);
        f3407d.add((char) 361);
        f3407d.add((char) 7909);
        f3407d.add((char) 432);
        f3407d.add((char) 7915);
        f3407d.add((char) 7913);
        f3407d.add((char) 7917);
        f3407d.add((char) 7919);
        f3407d.add((char) 7921);
        f3407d.add((char) 236);
        f3407d.add((char) 237);
        f3407d.add((char) 7881);
        f3407d.add((char) 297);
        f3407d.add((char) 7883);
        f3407d.add((char) 242);
        f3407d.add((char) 243);
        f3407d.add((char) 7887);
        f3407d.add((char) 245);
        f3407d.add((char) 7885);
        f3407d.add((char) 244);
        f3407d.add((char) 7891);
        f3407d.add((char) 7889);
        f3407d.add((char) 7893);
        f3407d.add((char) 7895);
        f3407d.add((char) 7897);
        f3407d.add((char) 417);
        f3407d.add((char) 7901);
        f3407d.add((char) 7899);
        f3407d.add((char) 7903);
        f3407d.add((char) 7905);
        f3407d.add((char) 7907);
        f3407d.add((char) 224);
        f3407d.add((char) 225);
        f3407d.add((char) 7843);
        f3407d.add((char) 227);
        f3407d.add((char) 7841);
        f3407d.add((char) 259);
        f3407d.add((char) 7857);
        f3407d.add((char) 7855);
        f3407d.add((char) 7859);
        f3407d.add((char) 7861);
        f3407d.add((char) 7863);
        f3407d.add((char) 226);
        f3407d.add((char) 7847);
        f3407d.add((char) 7845);
        f3407d.add((char) 7849);
        f3407d.add((char) 7851);
        f3407d.add((char) 7853);
        f3407d.add((char) 273);
        f3407d.add((char) 768);
        f3407d.add((char) 769);
        f3407d.add((char) 777);
        f3407d.add((char) 771);
        f3407d.add((char) 803);
    }

    @Override // com.blackberry.inputmethod.core.AbstractC0679d, com.blackberry.inputmethod.core.InterfaceC0673c
    /* JADX INFO: renamed from: b */
    public InterfaceC0673c.b mo4305b() {
        return InterfaceC0673c.b.VIETNAMESE_TELEX;
    }

    @Override // com.blackberry.inputmethod.core.AbstractC0679d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String mo4306b(CharSequence charSequence, NuanceSDK nuanceSDK) {
        String string = charSequence.toString();
        if (string.length() == 0) {
            return string;
        }
        String inlineWord = nuanceSDK.getInlineWord();
        int i = 0;
        int i2 = 0;
        while (i < inlineWord.length() && i < string.length()) {
            if (!Character.isLetter(inlineWord.charAt(i))) {
                i2++;
            }
            if (!Character.isLetter(string.charAt(i))) {
                i++;
            }
            if (i2 < inlineWord.length() && i < string.length() && Character.isUpperCase(string.charAt(i))) {
                StringBuilder sb = new StringBuilder(inlineWord);
                sb.setCharAt(i2, Character.toUpperCase(inlineWord.charAt(i2)));
                inlineWord = sb.toString();
            }
            i++;
            i2++;
        }
        return !Normalizer.isNormalized(inlineWord, Normalizer.Form.NFC) ? Normalizer.normalize(inlineWord, Normalizer.Form.NFC) : inlineWord;
    }

    @Override // com.blackberry.inputmethod.core.AbstractC0679d, com.blackberry.inputmethod.core.InterfaceC0673c
    /* JADX INFO: renamed from: b */
    public InterfaceC0673c.a mo4304b(CharSequence charSequence, C0697m c0697m, NuanceSDK nuanceSDK) {
        if (!this.f3524a) {
            return null;
        }
        InterfaceC0673c.a aVar = new InterfaceC0673c.a();
        if (charSequence.length() > 0) {
            if (this.f3525b.size() == 0) {
                for (int i = 1; i <= charSequence.length(); i++) {
                    this.f3525b.add(charSequence.subSequence(0, i));
                }
            }
            int size = this.f3525b.size() - 1;
            if (size >= 0) {
                this.f3525b.remove(size);
                nuanceSDK.clearOneSymbol();
                aVar.f3444a = size > 0 ? this.f3525b.get(size - 1) : "";
                aVar.f3445b = c0697m;
                return aVar;
            }
        }
        return null;
    }

    @Override // com.blackberry.inputmethod.core.InterfaceC0673c
    /* JADX INFO: renamed from: a */
    public void mo4303a(CharSequence charSequence, NuanceSDK nuanceSDK) {
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            if (f3407d.contains(Character.valueOf(cCharAt))) {
                nuanceSDK.addExplicitSymb(cCharAt);
            } else {
                nuanceSDK.processKeyBySymbol(cCharAt);
            }
        }
    }
}
