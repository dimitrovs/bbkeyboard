package com.blackberry.widget.viewCarousel;

import android.support.v4.view.ViewPager;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: renamed from: com.blackberry.widget.viewCarousel.f */
/* JADX INFO: loaded from: classes.dex */
class C1177f implements ViewPager.OnPageChangeListener {

    /* JADX INFO: renamed from: a */
    private ViewCarousel f7076a;

    public C1177f(ViewCarousel viewCarousel) {
        this.f7076a = viewCarousel;
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    /* JADX INFO: renamed from: a */
    public void onPageScrolled(int i, float f, int i2) {
        if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            i = this.f7076a.getCurrentPage();
        }
        Iterator<ViewPager.OnPageChangeListener> it = this.f7076a.getOnPageChangeListeners().iterator();
        while (it.hasNext()) {
            it.next().onPageScrolled(i, f, i2);
        }
        Iterator<ViewCarousel.InterfaceC1171a> it2 = this.f7076a.getmViewCarouselListeners().iterator();
        while (it2.hasNext()) {
            it2.next().mo7877a(i, f, i2);
        }
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    /* JADX INFO: renamed from: b */
    public void onPageSelected(int i) {
        if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            i = this.f7076a.getCurrentPage();
        }
        Iterator<ViewPager.OnPageChangeListener> it = this.f7076a.getOnPageChangeListeners().iterator();
        while (it.hasNext()) {
            it.next().onPageSelected(i);
        }
        Iterator<ViewCarousel.InterfaceC1171a> it2 = this.f7076a.getmViewCarouselListeners().iterator();
        while (it2.hasNext()) {
            it2.next().mo7876a(i);
        }
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    /* JADX INFO: renamed from: a */
    public void onPageScrollStateChanged(int i) {
        Iterator<ViewPager.OnPageChangeListener> it = this.f7076a.getOnPageChangeListeners().iterator();
        while (it.hasNext()) {
            it.next().onPageScrollStateChanged(i);
        }
        Iterator<ViewCarousel.InterfaceC1171a> it2 = this.f7076a.getmViewCarouselListeners().iterator();
        while (it2.hasNext()) {
            it2.next().mo7878b(i);
        }
        this.f7076a.m8219c();
    }
}
