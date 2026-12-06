package com.blackberry.inputmethod.keyboard;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.m */
/* JADX INFO: loaded from: classes.dex */
public interface MoreKeysPanel {

    /* JADX INFO: renamed from: a */
    public static final Controller f6309a = new Controller() { // from class: com.blackberry.inputmethod.keyboard.m.1
        @Override // com.blackberry.inputmethod.keyboard.MoreKeysPanel.Controller
        /* JADX INFO: renamed from: a */
        public void mo5326a() {
        }

        @Override // com.blackberry.inputmethod.keyboard.MoreKeysPanel.Controller
        /* JADX INFO: renamed from: a */
        public void onShowMoreKeysPanel(MoreKeysPanel moreKeysPanel) {
        }

        @Override // com.blackberry.inputmethod.keyboard.MoreKeysPanel.Controller
        /* JADX INFO: renamed from: b */
        public void mo5328b() {
        }
    };

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.m$a */
    public interface Controller {
        /* JADX INFO: renamed from: a */
        void mo5326a();

        /* JADX INFO: renamed from: a */
        void onShowMoreKeysPanel(MoreKeysPanel moreKeysPanel);

        /* JADX INFO: renamed from: b */
        void mo5328b();
    }

    /* JADX INFO: renamed from: a */
    void mo6359a(int i, int i2, int i3, long j);

    /* JADX INFO: renamed from: a */
    void showMoreKeysPanel(View view, Controller controller, int i, int i2, KeyboardActionListener keyboardActionListener);

    /* JADX INFO: renamed from: a */
    void showInParent(ViewGroup viewGroup);

    /* JADX INFO: renamed from: b */
    void mo6362b();

    /* JADX INFO: renamed from: b */
    void mo6363b(int i, int i2, int i3, long j);

    /* JADX INFO: renamed from: c */
    int mo6364c(int i);

    /* JADX INFO: renamed from: c */
    void mo6365c();

    /* JADX INFO: renamed from: c */
    void mo6366c(int i, int i2, int i3, long j);

    /* JADX INFO: renamed from: d */
    int mo6367d(int i);

    /* JADX INFO: renamed from: g */
    boolean isShowingInParent();
}
