package com.blackberry.widget.viewCarousel;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.view.ViewPager;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.Adapter;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class ViewCarousel extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    private ViewPager mViewPager;

    /* JADX INFO: renamed from: b */
    private C1175d f7044b;

    /* JADX INFO: renamed from: c */
    private ViewOnClickListenerC1176e f7045c;

    /* JADX INFO: renamed from: d */
    private C1177f f7046d;

    /* JADX INFO: renamed from: e */
    private List<ViewPager.OnPageChangeListener> mOnPageChangeListeners;

    /* JADX INFO: renamed from: f */
    private List<InterfaceC1171a> f7048f;

    /* JADX INFO: renamed from: g */
    private ViewCarouselOverlay f7049g;

    /* JADX INFO: renamed from: h */
    private int mOverlap;

    /* JADX INFO: renamed from: i */
    private int mOffscreenPageLimit;

    /* JADX INFO: renamed from: j */
    private int mMargin;

    /* JADX INFO: renamed from: k */
    private GestureDetector f7053k;

    /* JADX INFO: renamed from: l */
    private C1174c f7054l;

    /* JADX INFO: renamed from: com.blackberry.widget.viewCarousel.ViewCarousel$a */
    public interface InterfaceC1171a {
        /* JADX INFO: renamed from: a */
        void mo7876a(int i);

        /* JADX INFO: renamed from: a */
        void mo7877a(int i, float f, int i2);

        /* JADX INFO: renamed from: b */
        void mo7878b(int i);

        /* JADX INFO: renamed from: c */
        void mo7879c(int i);
    }

    public ViewCarousel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mOverlap = 0;
        this.mOffscreenPageLimit = 3;
        this.mMargin = 0;
        m8213a(context);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        bundle.putParcelable("VIEW_CAROUSEL_SUPER", parcelableOnSaveInstanceState);
        bundle.putInt("VIEW_CAROUSEL_INDEX", this.mViewPager.getCurrentItem());
        return bundle;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable.getClass() != Bundle.class) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        super.onRestoreInstanceState(bundle.getParcelable("VIEW_CAROUSEL_SUPER"));
        this.mViewPager.setCurrentItem(bundle.getInt("VIEW_CAROUSEL_INDEX", 0));
        m8219c();
    }

    public void setAdapter(Adapter adapter) {
        this.f7044b.m8228a(adapter);
        this.mViewPager.setAdapter(this.f7044b);
        if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            setPage(0);
        }
        this.f7049g.m8222a(this.mViewPager.getCurrentItem(), this.f7044b.getCount());
    }

    /* JADX INFO: renamed from: a */
    private void m8213a(Context context) {
        this.f7044b = new C1175d(this);
        this.f7044b.m8230c((this.mOverlap / 2) + this.mMargin);
        addView(((LayoutInflater) context.getSystemService("layout_inflater")).inflate(C1173b.d.view_carousel_layout, this.mViewPager));
        this.mViewPager = (ViewPager) findViewById(C1173b.c.slides_pager);
        this.f7046d = new C1177f(this);
        this.mViewPager.setOnPageChangeListener(this.f7046d);
        this.mViewPager.setOffscreenPageLimit(this.mOffscreenPageLimit);
        this.mViewPager.setPageMargin(this.mOverlap * (-1));
        this.f7045c = new ViewOnClickListenerC1176e(this);
        this.f7049g = (ViewCarouselOverlay) findViewById(C1173b.c.slides_overlay);
        setOverlayPadding(getResources().getDimensionPixelSize(C1173b.a.view_carousel_overlay_padding));
        this.f7049g.setListener(this.f7045c);
        this.f7049g.setDisplayOptions(4);
        this.f7054l = new C1174c();
        this.f7053k = new GestureDetector(getContext(), this.f7054l);
        this.mOnPageChangeListeners = new ArrayList();
        this.f7048f = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    void m8214a() {
        if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 0) {
            ViewPager viewPager = this.mViewPager;
            viewPager.setCurrentItem(viewPager.getCurrentItem() + 1, true);
        } else {
            ViewPager viewPager2 = this.mViewPager;
            viewPager2.setCurrentItem(viewPager2.getCurrentItem() - 1, true);
        }
    }

    /* JADX INFO: renamed from: b */
    void m8218b() {
        if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 0) {
            ViewPager viewPager = this.mViewPager;
            viewPager.setCurrentItem(viewPager.getCurrentItem() - 1, true);
        } else {
            ViewPager viewPager2 = this.mViewPager;
            viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1, true);
        }
    }

    public void setPage(int i) {
        m8216a(i, false);
    }

    /* JADX INFO: renamed from: a */
    void m8216a(int i, boolean z) {
        if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 0 || z) {
            if (i < 0) {
                this.mViewPager.setCurrentItem(0);
                return;
            } else if (i >= this.f7044b.getCount()) {
                this.mViewPager.setCurrentItem(this.f7044b.getCount() - 1);
                return;
            } else {
                this.mViewPager.setCurrentItem(i);
                return;
            }
        }
        if (i < 0) {
            this.mViewPager.setCurrentItem(this.f7044b.getCount() - 1);
        } else if (i >= this.f7044b.getCount()) {
            this.mViewPager.setCurrentItem(0);
        } else {
            this.mViewPager.setCurrentItem((this.f7044b.getCount() - i) - 1);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m8215a(int i) {
        Iterator<InterfaceC1171a> it = this.f7048f.iterator();
        while (it.hasNext()) {
            it.next().mo7879c(i);
        }
    }

    public int getPageCount() {
        return this.f7044b.getCount();
    }

    public int getCurrentPage() {
        if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 0) {
            return this.mViewPager.getCurrentItem();
        }
        return (this.f7044b.getCount() - this.mViewPager.getCurrentItem()) - 1;
    }

    /* JADX INFO: renamed from: c */
    void m8219c() {
        this.f7049g.m8222a(this.mViewPager.getCurrentItem(), this.f7044b.getCount());
    }

    ViewPager getViewPager() {
        return this.mViewPager;
    }

    public void setOverlap(int i) {
        if (i < 0) {
            i = 0;
        }
        this.mOverlap = i;
        this.mViewPager.setPageMargin(this.mOverlap * (-1));
        C1175d c1175d = this.f7044b;
        if (c1175d != null) {
            c1175d.m8230c((i / 2) + this.mMargin);
        }
    }

    public void setMargin(int i) {
        if (i < 0) {
            i = 0;
        }
        this.mMargin = i;
        setOverlap(this.mOverlap);
    }

    public int getMargin() {
        return this.mMargin;
    }

    public void setOverlayOptions(int i) {
        if (i < 0) {
            i = 0;
        }
        this.f7049g.setDisplayOptions(i);
        ViewPager viewPager = this.mViewPager;
        if (viewPager == null || this.f7044b == null) {
            return;
        }
        this.f7049g.m8222a(viewPager.getCurrentItem(), this.f7044b.getCount());
    }

    public void setIntroSlideIndex(int i) {
        this.f7049g.setIntroSlideIndex(i);
    }

    public void setOverlayPadding(int i) {
        this.f7049g.setPadding(i);
    }

    public void setOverlayPaddingDp(int i) {
        this.f7049g.setPaddingDp(i);
    }

    public void setMarginBelowOverlay(int i) {
        LinearLayout linearLayout = (LinearLayout) findViewById(C1173b.c.slides_overlay);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        layoutParams.setMargins(layoutParams.leftMargin, layoutParams.rightMargin, layoutParams.topMargin, i);
        linearLayout.setLayoutParams(layoutParams);
    }

    public void setMarginBelowOverlayDp(int i) {
        setMarginBelowOverlay((int) ((getResources().getDisplayMetrics().density * i) + 0.5f));
    }

    public int getOverlap() {
        return this.mOverlap;
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 0) {
            i = 0;
        }
        this.mOffscreenPageLimit = i;
        this.mViewPager.setOffscreenPageLimit(this.mOffscreenPageLimit);
    }

    public int getOffscreenPageLimit() {
        return this.mOffscreenPageLimit;
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if (!motionEvent.isFromSource(1048584) || !this.f7053k.onTouchEvent(motionEvent)) {
            return true;
        }
        if (this.f7054l.m8226a() == 3) {
            m8214a();
        } else if (this.f7054l.m8226a() == 4) {
            m8218b();
        }
        return true;
    }

    List<ViewPager.OnPageChangeListener> getOnPageChangeListeners() {
        return this.mOnPageChangeListeners;
    }

    /* JADX INFO: renamed from: a */
    public void m8217a(InterfaceC1171a interfaceC1171a) {
        this.f7048f.add(interfaceC1171a);
    }

    List<InterfaceC1171a> getmViewCarouselListeners() {
        return this.f7048f;
    }
}
