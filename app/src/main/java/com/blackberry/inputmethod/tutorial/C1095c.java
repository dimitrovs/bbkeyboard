package com.blackberry.inputmethod.tutorial;

import android.database.DataSetObserver;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Adapter;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.blackberry.inputmethod.tutorial.c */
/* JADX INFO: loaded from: classes.dex */
public class C1095c implements Adapter {

    /* JADX INFO: renamed from: a */
    ArrayList<View> f6541a = new ArrayList<>();

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public int getItemViewType(int i) {
        return -1;
    }

    @Override // android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.Adapter
    public void registerDataSetObserver(DataSetObserver dataSetObserver) {
    }

    @Override // android.widget.Adapter
    public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f6541a.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.f6541a.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        return this.f6541a.get(i);
    }

    @Override // android.widget.Adapter
    public int getViewTypeCount() {
        return this.f6541a.size();
    }

    @Override // android.widget.Adapter
    public boolean isEmpty() {
        return this.f6541a.isEmpty();
    }

    /* JADX INFO: renamed from: a */
    public void m7745a(ViewGroup viewGroup) {
        if (viewGroup != null) {
            while (viewGroup.getChildCount() > 0) {
                View childAt = viewGroup.getChildAt(0);
                viewGroup.removeView(childAt);
                this.f6541a.add(childAt);
            }
        }
    }
}
