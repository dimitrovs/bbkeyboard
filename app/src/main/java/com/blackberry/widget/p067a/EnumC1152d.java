package com.blackberry.widget.p067a;

/* JADX INFO: renamed from: com.blackberry.widget.a.d */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC1152d {
    DEFAULT(C1160l.c.AlertView_defaultAppearance, C1160l.b.AlertView_AlertAppearance_Default),
    COACH_MARK(C1160l.c.AlertView_coachmarkAppearance, C1160l.b.AlertView_AlertAppearance_Coachmark),
    HIGH_PRIORITY(C1160l.c.AlertView_highPrioAppearance, C1160l.b.AlertView_AlertAppearance_HighPriority),
    CONFIRMATION(C1160l.c.AlertView_confirmAppearance, C1160l.b.AlertView_AlertAppearance_Confirmation),
    IFTTT(C1160l.c.AlertView_iftttAppearance, C1160l.b.AlertView_AlertAppearance_IFTTT),
    SNACKBAR(C1160l.c.SnackBarView_snackBarAppearance, C1160l.b.AlertView_AlertAppearance_SnackBar),
    ATTENTION(C1160l.c.AlertView_attentionAppearance, C1160l.b.AlertView_AlertAppearance_Attention),
    CUSTOM(-1, -1);


    /* JADX INFO: renamed from: i */
    private final int f6885i;

    /* JADX INFO: renamed from: j */
    private final int f6886j;

    EnumC1152d(int i, int i2) {
        this.f6885i = i;
        this.f6886j = i2;
    }

    /* JADX INFO: renamed from: a */
    int m8095a() {
        return this.f6885i;
    }

    /* JADX INFO: renamed from: b */
    int m8096b() {
        return this.f6886j;
    }
}
