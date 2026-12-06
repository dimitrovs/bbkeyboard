package com.blackberry.inputmethod.tutorial;

import android.content.Context;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.keyboard.R;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: renamed from: com.blackberry.inputmethod.tutorial.o */
/* JADX INFO: loaded from: classes.dex */
public class C1107o {

    /* JADX INFO: renamed from: a */
    private C1104l f6622a;

    public C1107o(Context context, C0940h c0940h) {
        this.f6622a = new C1104l(context, "delete_word_vkb", R.string.tutorial_vkb_swipe_for_deletion_ltr, 6, 604800000L, 432000000L, 1, 4, c0940h, false);
    }

    /* JADX INFO: renamed from: a */
    public boolean m7865a() {
        return this.f6622a.m7819e();
    }

    /* JADX INFO: renamed from: a */
    public void m7864a(Context context, boolean z) {
        if (this.f6622a.m7819e() || !this.f6622a.m7818d()) {
            return;
        }
        this.f6622a.m7806a(z ? R.string.tutorial_vkb_swipe_for_deletion_rtl : R.string.tutorial_vkb_swipe_for_deletion_ltr);
        this.f6622a.m7807a(context);
        new Timer().schedule(new TimerTask() { // from class: com.blackberry.inputmethod.tutorial.o.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                C1107o.this.f6622a.m7811b();
            }
        }, 2000L);
    }

    /* JADX INFO: renamed from: a */
    public void m7863a(Context context) {
        this.f6622a.m7812b(context);
    }
}
