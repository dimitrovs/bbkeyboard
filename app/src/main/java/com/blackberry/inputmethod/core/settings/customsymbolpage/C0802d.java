package com.blackberry.inputmethod.core.settings.customsymbolpage;

import android.support.v4.view.PagerAdapter;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.settings.customsymbolpage.d */
/* JADX INFO: loaded from: classes.dex */
public class C0802d extends PagerAdapter {

    /* JADX INFO: renamed from: a */
    private C0800b f4029a;

    /* JADX INFO: renamed from: b */
    private AdapterView.OnItemClickListener f4030b;

    /* JADX INFO: renamed from: c */
    private AdapterView.OnItemLongClickListener f4031c;

    /* JADX INFO: renamed from: d */
    private final SparseArray<LinearLayout> f4032d = new SparseArray<>();

    @Override // android.support.v4.view.PagerAdapter
    /* JADX INFO: renamed from: a */
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    public C0802d(C0800b c0800b, AdapterView.OnItemClickListener onItemClickListener, AdapterView.OnItemLongClickListener onItemLongClickListener) {
        this.f4029a = c0800b;
        this.f4030b = onItemClickListener;
        this.f4031c = onItemLongClickListener;
    }

    @Override // android.support.v4.view.PagerAdapter
    /* JADX INFO: renamed from: a */
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        if (this.f4032d.get(i) != null) {
            this.f4032d.remove(i);
        }
        LinearLayout linearLayoutM5156a = this.f4029a.m5156a(i, viewGroup, this.f4030b, this.f4031c);
        viewGroup.addView(linearLayoutM5156a);
        this.f4032d.put(i, linearLayoutM5156a);
        return linearLayoutM5156a;
    }

    @Override // android.support.v4.view.PagerAdapter
    /* JADX INFO: renamed from: a */
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        if (obj instanceof View) {
            viewGroup.removeView((View) obj);
        }
    }

    @Override // android.support.v4.view.PagerAdapter
    /* JADX INFO: renamed from: a */
    public int getCount() {
        return this.f4029a.m5157a().size();
    }

    /* JADX INFO: renamed from: a */
    public void m5161a(CharSequence charSequence, int i) {
        this.f4029a.m5158a(charSequence, i);
    }
}
