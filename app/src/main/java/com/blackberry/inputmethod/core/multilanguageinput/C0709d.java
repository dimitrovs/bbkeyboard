package com.blackberry.inputmethod.core.multilanguageinput;

import android.R;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.multilanguageinput.d */
/* JADX INFO: loaded from: classes.dex */
public class C0709d<T> extends ArrayAdapter<T> {

    /* JADX INFO: renamed from: a */
    private Context f3684a;

    C0709d(Context context) {
        super(context, R.layout.simple_list_item_1, com.blackberry.keyboard.R.id.multi_lang_subtype_layout);
        this.f3684a = context;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        C0710e c0710e = (C0710e) getItem(i);
        if (view == null) {
            view = ((LayoutInflater) this.f3684a.getSystemService("layout_inflater")).inflate(com.blackberry.keyboard.R.layout.multi_language_subtype_item, viewGroup, false);
        }
        ((TextView) view.findViewById(com.blackberry.keyboard.R.id.multi_lang_subtype_main_language)).setText(c0710e.m4753a().toString());
        TextView textView = (TextView) view.findViewById(com.blackberry.keyboard.R.id.multi_lang_subtype_support_languages);
        StringBuilder sb = new StringBuilder();
        for (C0711f c0711f : c0710e.m4754b()) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(c0711f.toString());
        }
        textView.setText(sb.toString());
        return view;
    }
}
