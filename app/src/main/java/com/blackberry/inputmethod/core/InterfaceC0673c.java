package com.blackberry.inputmethod.core;

import com.blackberry.nuanceshim.NuanceSDK;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.c */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0673c {

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public CharSequence f3444a;

        /* JADX INFO: renamed from: b */
        public C0697m f3445b;

        /* JADX INFO: renamed from: c */
        public int f3446c;

        /* JADX INFO: renamed from: d */
        public int f3447d;
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.c$b */
    public enum b {
        NOT_DEFINED,
        VIETNAMESE_TELEX,
        HANGUL,
        JAPANESE_ROMAJI
    }

    /* JADX INFO: renamed from: a */
    a mo4378a(CharSequence charSequence, C0697m c0697m, NuanceSDK nuanceSDK);

    /* JADX INFO: renamed from: a */
    void mo4302a();

    /* JADX INFO: renamed from: a */
    void mo4303a(CharSequence charSequence, NuanceSDK nuanceSDK);

    /* JADX INFO: renamed from: b */
    a mo4304b(CharSequence charSequence, C0697m c0697m, NuanceSDK nuanceSDK);

    /* JADX INFO: renamed from: b */
    b mo4305b();
}
