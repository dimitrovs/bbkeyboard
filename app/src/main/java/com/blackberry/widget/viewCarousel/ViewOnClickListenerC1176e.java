package com.blackberry.widget.viewCarousel;

import android.view.View;

/* JADX INFO: renamed from: com.blackberry.widget.viewCarousel.e */
/* JADX INFO: loaded from: classes.dex */
class ViewOnClickListenerC1176e implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    private ViewCarousel f7075a;

    public ViewOnClickListenerC1176e(ViewCarousel viewCarousel) {
        this.f7075a = viewCarousel;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == C1173b.c.slidesOverlayButtonNext) {
            this.f7075a.m8214a();
            return;
        }
        if (view.getId() == C1173b.c.slidesOverlayButtonPrevious) {
            this.f7075a.m8218b();
            return;
        }
        if (view.getId() == C1173b.c.slidesOverlayButtonOkGotIt) {
            this.f7075a.m8215a(1);
        } else if (view.getId() == C1173b.c.slidesOverlayButtonSkip) {
            this.f7075a.m8215a(2);
        } else if (view.getClass() == C1172a.class) {
            this.f7075a.m8216a(((C1172a) view).m8224a(), true);
        }
    }
}
