package com.blackberry.inputmethod.core;

import com.blackberry.nuanceshim.NuanceSDK;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0679d implements InterfaceC0673c {

    /* JADX INFO: renamed from: a */
    public boolean f3524a = false;

    /* JADX INFO: renamed from: b */
    protected ArrayList<CharSequence> f3525b = new ArrayList<>();

    /* JADX INFO: renamed from: c */
    protected ArrayList<C0697m> f3526c = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    abstract CharSequence mo4306b(CharSequence charSequence, NuanceSDK nuanceSDK);

    @Override // com.blackberry.inputmethod.core.InterfaceC0673c
    /* JADX INFO: renamed from: a */
    public InterfaceC0673c.a mo4378a(CharSequence charSequence, C0697m c0697m, NuanceSDK nuanceSDK) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int iCharCount;
        int i6;
        boolean z;
        int i7;
        int i8;
        InterfaceC0673c.a aVar = new InterfaceC0673c.a();
        aVar.f3444a = mo4306b(charSequence, nuanceSDK);
        String string = charSequence.toString();
        String string2 = aVar.f3444a.toString();
        int length = string2.length();
        int iCodePointCount = Character.codePointCount(string2, 0, length);
        aVar.f3446c = iCodePointCount;
        aVar.f3447d = length;
        if (!string.equals(string2)) {
            int length2 = string.length();
            int iM4698b = c0697m.m4698b();
            int[] iArrM4702c = c0697m.m4702c();
            int[] iArrM4703d = c0697m.m4703d();
            int[] iArrM4704e = c0697m.m4704e();
            aVar.f3445b = new C0697m(iCodePointCount);
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            boolean z2 = false;
            while (i9 < iCodePointCount) {
                if (i10 < length2) {
                    int iCodePointAt = string.codePointAt(i10);
                    int iCharCount2 = i10 + Character.charCount(iCodePointAt);
                    if (i9 < iM4698b) {
                        i3 = iArrM4702c[i9];
                        i4 = iArrM4703d[i9];
                        i5 = iArrM4704e[i9];
                        i2 = iCodePointAt;
                        i = iCharCount2;
                    } else {
                        i2 = iCodePointAt;
                        i = iCharCount2;
                        i3 = -1;
                        i4 = -1;
                        i5 = 0;
                    }
                } else {
                    i = i10;
                    i2 = -1;
                    i3 = -1;
                    i4 = -1;
                    i5 = 0;
                }
                if (i11 < length) {
                    int iCodePointAt2 = string2.codePointAt(i11);
                    iCharCount = i11 + Character.charCount(iCodePointAt2);
                    i6 = iCodePointAt2;
                } else {
                    iCharCount = i11;
                    i6 = -1;
                }
                if (i2 == i6 && i2 != -1) {
                    z = z2;
                    i7 = i3;
                    i8 = i4;
                } else if (z2) {
                    z = z2;
                    i7 = -1;
                    i8 = -1;
                    i5 = 0;
                } else {
                    aVar.f3446c = i9;
                    aVar.f3447d = i10;
                    i7 = -1;
                    i8 = -1;
                    i5 = 0;
                    z = true;
                }
                aVar.f3445b.m4695a(i9, i2, i7, i8, 0, 0, i5);
                i9++;
                i10 = i;
                i11 = iCharCount;
                z2 = z;
            }
        } else {
            aVar.f3445b = new C0697m(c0697m.m4698b());
            aVar.f3445b.m4696a(c0697m);
        }
        if (this.f3524a) {
            this.f3525b.add(aVar.f3444a);
            this.f3526c.add(aVar.f3445b);
        }
        return aVar;
    }

    @Override // com.blackberry.inputmethod.core.InterfaceC0673c
    /* JADX INFO: renamed from: b */
    public InterfaceC0673c.a mo4304b(CharSequence charSequence, C0697m c0697m, NuanceSDK nuanceSDK) {
        if (!this.f3524a) {
            return null;
        }
        InterfaceC0673c.a aVar = new InterfaceC0673c.a();
        int size = this.f3525b.size() - 1;
        if (size <= 0) {
            return null;
        }
        this.f3525b.remove(size);
        this.f3526c.remove(size);
        int i = size - 1;
        aVar.f3444a = this.f3525b.get(i);
        aVar.f3445b = this.f3526c.get(i);
        return aVar;
    }

    @Override // com.blackberry.inputmethod.core.InterfaceC0673c
    /* JADX INFO: renamed from: a */
    public void mo4302a() {
        this.f3524a = false;
        this.f3525b.clear();
        this.f3526c.clear();
    }

    @Override // com.blackberry.inputmethod.core.InterfaceC0673c
    /* JADX INFO: renamed from: b */
    public InterfaceC0673c.b mo4305b() {
        return InterfaceC0673c.b.NOT_DEFINED;
    }
}
