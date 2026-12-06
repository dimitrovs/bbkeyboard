package com.blackberry.inputmethod.core.settings.customsymbolpage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import com.blackberry.keyboard.R;
import java.util.List;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.settings.customsymbolpage.e */
/* JADX INFO: loaded from: classes.dex */
public class C0803e<String> extends ArrayAdapter<String> {

    /* JADX INFO: renamed from: a */
    private CharSequence f4033a;

    /* JADX INFO: renamed from: b */
    private Context f4034b;

    /* JADX INFO: renamed from: c */
    private List<String> f4035c;

    public C0803e(Context context, int i, List<String> list) {
        super(context, i, list);
        this.f4033a = null;
        this.f4034b = context;
        this.f4035c = list;
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.settings.customsymbolpage.e$a */
    static class a {

        /* JADX INFO: renamed from: a */
        TextView mSymbolListTextView;

        a() {
        }
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        a aVar;
        if (view == null) {
            view = LayoutInflater.from(this.f4034b).inflate(R.layout.customize_symbol_layout_symbol_view_holder, (ViewGroup) null);
            aVar = new a();
            aVar.mSymbolListTextView = (TextView) view.findViewById(R.id.symbol_list_text_view);
            aVar.mSymbolListTextView.setBackground(getContext().getResources().getDrawable(R.drawable.customize_symbol_layout_symbol_background, null));
            aVar.mSymbolListTextView.setGravity(17);
            view.setTag(aVar);
        } else {
            aVar = (a) view.getTag();
        }
        String string = this.f4035c.get(i);
        if (string != null) {
            aVar.mSymbolListTextView.setText((CharSequence) string);
        }
        CharSequence charSequence = this.f4033a;
        if (charSequence != null && charSequence.equals(aVar.mSymbolListTextView.getText())) {
            aVar.mSymbolListTextView.setSelected(true);
        } else {
            aVar.mSymbolListTextView.setSelected(false);
        }
        return view;
    }

    /* JADX INFO: renamed from: a */
    public void m5162a(CharSequence charSequence) {
        this.f4033a = charSequence;
    }
}
