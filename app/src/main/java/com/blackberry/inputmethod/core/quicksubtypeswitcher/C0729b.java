package com.blackberry.inputmethod.core.quicksubtypeswitcher;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.RadioButton;
import android.widget.TextView;
import com.blackberry.keyboard.R;
import java.util.List;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.quicksubtypeswitcher.b */
/* JADX INFO: loaded from: classes.dex */
public class C0729b<T> extends ArrayAdapter<C0730c> {

    /* JADX INFO: renamed from: a */
    public int f3794a;

    /* JADX INFO: renamed from: b */
    private final LayoutInflater f3795b;

    /* JADX INFO: renamed from: c */
    private final int f3796c;

    /* JADX INFO: renamed from: d */
    private final List<C0730c> f3797d;

    C0729b(Context context, int i, List<C0730c> list, int i2) {
        super(context, i, list);
        this.f3796c = i;
        this.f3797d = list;
        this.f3794a = i2;
        this.f3795b = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f3795b.inflate(this.f3796c, (ViewGroup) null);
        }
        if (i < 0 || i >= this.f3797d.size()) {
            return view;
        }
        ((TextView) view.findViewById(R.id.subtype_switcher_language_name)).setText(this.f3797d.get(i).f3799b);
        ((RadioButton) view.findViewById(R.id.subtype_switcher_radio)).setChecked(i == this.f3794a);
        return view;
    }
}
