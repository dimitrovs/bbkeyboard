package com.blackberry.widget.viewCarousel;

import android.support.v4.view.PagerAdapter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Adapter;
import android.widget.FrameLayout;
import java.util.Locale;

/* JADX INFO: renamed from: com.blackberry.widget.viewCarousel.d */
/* JADX INFO: loaded from: classes.dex */
class C1175d extends PagerAdapter {

    /* JADX INFO: renamed from: a */
    int f7072a = 0;

    /* JADX INFO: renamed from: b */
    Adapter f7073b = null;

    /* JADX INFO: renamed from: c */
    ViewGroup f7074c;

    C1175d(ViewCarousel viewCarousel) {
        this.f7074c = null;
        this.f7074c = viewCarousel.getViewPager();
    }

    /* JADX INFO: renamed from: a */
    void m8228a(Adapter adapter) {
        this.f7073b = adapter;
        notifyDataSetChanged();
    }

    @Override // android.support.v4.view.PagerAdapter
    /* JADX INFO: renamed from: a */
    public int getCount() {
        Adapter adapter = this.f7073b;
        if (adapter == null) {
            return 0;
        }
        return adapter.getCount();
    }

    @Override // android.support.v4.view.PagerAdapter
    /* JADX INFO: renamed from: a */
    public boolean isViewFromObject(View view, Object obj) {
        return ((View) obj) == view;
    }

    @Override // android.support.v4.view.PagerAdapter
    /* JADX INFO: renamed from: a */
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        Adapter adapter = this.f7073b;
        if (adapter == null || adapter.getCount() <= 0) {
            return null;
        }
        if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            i = (this.f7073b.getCount() - i) - 1;
        }
        ViewGroup viewGroup2 = this.f7074c;
        if (viewGroup2 != null) {
            m8227b(viewGroup2, i);
        }
        View viewM8229c = m8229c((View) this.f7073b.getItem(i));
        viewGroup.addView(viewM8229c);
        return viewM8229c;
    }

    @Override // android.support.v4.view.PagerAdapter
    /* JADX INFO: renamed from: a */
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        if (this.f7073b == null) {
            return;
        }
        if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            i = (this.f7073b.getCount() - i) - 1;
        }
        m8227b(viewGroup, i);
    }

    /* JADX INFO: renamed from: c */
    public void m8230c(int i) {
        this.f7072a = i;
    }

    /* JADX INFO: renamed from: c */
    protected View m8229c(View view) {
        FrameLayout frameLayout = new FrameLayout(view.getContext());
        int i = this.f7072a;
        frameLayout.setPadding(i, i, i, i);
        frameLayout.addView(view);
        return frameLayout;
    }

    /* JADX INFO: renamed from: b */
    private void m8227b(ViewGroup viewGroup, int i) {
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.getChildAt(i2);
            if (viewGroup2 != null && viewGroup2.getChildAt(0).equals(this.f7073b.getItem(i))) {
                viewGroup2.removeAllViews();
                viewGroup.removeView(viewGroup2);
                return;
            }
        }
    }
}
