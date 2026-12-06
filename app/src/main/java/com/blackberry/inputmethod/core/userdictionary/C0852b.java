package com.blackberry.inputmethod.core.userdictionary;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import com.blackberry.keyboard.R;
import com.blackberry.util.C1146b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.userdictionary.b */
/* JADX INFO: loaded from: classes.dex */
class C0852b<String> extends ArrayAdapter<String> {

    /* JADX INFO: renamed from: a */
    private final Activity f4417a;

    /* JADX INFO: renamed from: b */
    private List<String> f4418b;

    /* JADX INFO: renamed from: c */
    private Vector<Boolean> f4419c;

    C0852b(Activity activity) {
        super(activity, R.layout.user_dictionary_item_no_shortcut);
        this.f4417a = activity;
        this.f4419c = new Vector<>();
        this.f4418b = new Vector();
    }

    /* JADX INFO: renamed from: a */
    public void m5430a(List list) {
        clear();
        addAll(list);
        m5429a();
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: a */
    public void m5429a() {
        this.f4418b.clear();
        this.f4419c.clear();
        for (int i = 0; i < super.getCount(); i++) {
            this.f4418b.add(getItem(i));
            this.f4419c.add(false);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m5432b(List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            int iIndexOf = this.f4418b.indexOf(it.next());
            if (iIndexOf != -1) {
                this.f4419c.set(iIndexOf, true);
            }
        }
        notifyDataSetChanged();
        notifyDataSetInvalidated();
    }

    /* JADX INFO: renamed from: b */
    public void m5431b() {
        for (int i = 0; i < this.f4419c.size(); i++) {
            if (this.f4419c.elementAt(i).booleanValue()) {
                this.f4419c.set(i, false);
            }
        }
        notifyDataSetChanged();
        notifyDataSetInvalidated();
    }

    /* JADX INFO: renamed from: c */
    public void m5433c(List<String> list) {
        ArrayList arrayList = new ArrayList();
        clear();
        this.f4419c.clear();
        for (String string : this.f4418b) {
            if (list.indexOf(string) == -1) {
                add(string);
                arrayList.add(string);
                this.f4419c.add(false);
            }
        }
        this.f4418b = arrayList;
    }

    /* JADX INFO: renamed from: a */
    private int m5427a(int i) {
        if (i < this.f4419c.size()) {
            int iM5428b = m5428b(i);
            int i2 = 0;
            int i3 = 0;
            while (i2 < iM5428b) {
                i3++;
                if (this.f4419c.elementAt(i3 + i).booleanValue()) {
                    i2--;
                }
                i2++;
            }
            return i3 + i;
        }
        C1146b.m8056d("SingleRowTextArrayAdapter", "Position out of bounds");
        return i;
    }

    /* JADX INFO: renamed from: b */
    private int m5428b(int i) {
        int i2 = 0;
        for (int i3 = 0; i3 <= i; i3++) {
            if (this.f4419c.elementAt(i3).booleanValue()) {
                i2++;
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.userdictionary.b$a */
    class a {

        /* JADX INFO: renamed from: a */
        TextView mWordSubItem;

        a() {
        }
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        a aVar;
        if (this.f4418b.size() > 0) {
            i = m5427a(i);
        }
        if (view == null) {
            view = this.f4417a.getLayoutInflater().inflate(R.layout.user_dictionary_item_no_shortcut, viewGroup, false);
            aVar = new a();
            aVar.mWordSubItem = (TextView) view.findViewById(R.id.word_sub_item);
            view.setTag(aVar);
        } else {
            aVar = (a) view.getTag();
        }
        aVar.mWordSubItem.setText(getItem(i).toString());
        return view;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public int getCount() {
        if (this.f4418b.size() > 0) {
            int i = 0;
            Iterator<Boolean> it = this.f4419c.iterator();
            while (it.hasNext()) {
                if (it.next().booleanValue()) {
                    i++;
                }
            }
            return this.f4418b.size() - i;
        }
        return super.getCount();
    }
}
