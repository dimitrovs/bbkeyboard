package com.blackberry.inputmethod.keyboard;

import com.blackberry.inputmethod.core.EnumC0690f;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.f */
/* JADX INFO: loaded from: classes.dex */
public interface KeyboardActionListener {

    /* JADX INFO: renamed from: f */
    public static final KeyboardActionListener f5539f = new a();

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.f$a */
    public static class a implements KeyboardActionListener {
        @Override // com.blackberry.inputmethod.keyboard.KeyboardActionListener
        /* JADX INFO: renamed from: Y */
        public void mo4046Y() {
        }

        @Override // com.blackberry.inputmethod.keyboard.KeyboardActionListener
        /* JADX INFO: renamed from: a */
        public void mo4052a(int i, int i2, int i3, long j, boolean z) {
        }

        @Override // com.blackberry.inputmethod.keyboard.KeyboardActionListener
        /* JADX INFO: renamed from: a */
        public void onReleaseKey(int i, boolean z) {
        }

        @Override // com.blackberry.inputmethod.keyboard.KeyboardActionListener
        /* JADX INFO: renamed from: a */
        public void mo4065a(String str, long j) {
        }

        @Override // com.blackberry.inputmethod.keyboard.KeyboardActionListener
        /* JADX INFO: renamed from: b */
        public void onPressKey(int i, int i2, boolean z) {
        }

        @Override // com.blackberry.inputmethod.keyboard.KeyboardActionListener
        /* JADX INFO: renamed from: c */
        public void mo4119c(EnumC0690f enumC0690f) {
        }

        @Override // com.blackberry.inputmethod.keyboard.KeyboardActionListener
        /* JADX INFO: renamed from: e */
        public boolean onCustomRequest(int i) {
            return false;
        }

        @Override // com.blackberry.inputmethod.keyboard.KeyboardActionListener
        /* JADX INFO: renamed from: m */
        public void mo4138m() {
        }

        @Override // com.blackberry.inputmethod.keyboard.KeyboardActionListener
        /* JADX INFO: renamed from: n */
        public void mo4139n() {
        }

        @Override // com.blackberry.inputmethod.keyboard.KeyboardActionListener
        /* JADX INFO: renamed from: o */
        public void mo4140o() {
        }

        @Override // com.blackberry.inputmethod.keyboard.KeyboardActionListener
        /* JADX INFO: renamed from: p */
        public void mo4141p() {
        }

        @Override // com.blackberry.inputmethod.keyboard.KeyboardActionListener
        /* JADX INFO: renamed from: q */
        public void mo4142q() {
        }
    }

    /* JADX INFO: renamed from: Y */
    void mo4046Y();

    /* JADX INFO: renamed from: a */
    void mo4052a(int i, int i2, int i3, long j, boolean z);

    /* JADX INFO: renamed from: a */
    void onReleaseKey(int i, boolean z);

    /* JADX INFO: renamed from: a */
    void mo4065a(String str, long j);

    /* JADX INFO: renamed from: b */
    void onPressKey(int i, int i2, boolean z);

    /* JADX INFO: renamed from: c */
    void mo4119c(EnumC0690f enumC0690f);

    /* JADX INFO: renamed from: e */
    boolean onCustomRequest(int i);

    /* JADX INFO: renamed from: m */
    void mo4138m();

    /* JADX INFO: renamed from: n */
    void mo4139n();

    /* JADX INFO: renamed from: o */
    void mo4140o();

    /* JADX INFO: renamed from: p */
    void mo4141p();

    /* JADX INFO: renamed from: q */
    void mo4142q();
}
