package com.blackberry.inputmethod.core.settings.customsymbolpage;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.text.InputFilter;
import android.text.Spanned;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import android.widget.Toast;
import com.blackberry.keyboard.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.settings.customsymbolpage.b */
/* JADX INFO: loaded from: classes.dex */
public class C0800b {

    /* JADX INFO: renamed from: a */
    private static final int[] f4006a = {R.string.symbol_list_category_emoji_title, R.string.symbol_list_category_punctuation_title, R.string.symbol_list_category_accents_title, R.string.symbol_list_category_brackets_title, R.string.symbol_list_category_currency_title, R.string.symbol_list_category_math_title, R.string.symbol_list_category_arrows_title, R.string.symbol_list_category_custom_title};

    /* JADX INFO: renamed from: b */
    private static final int[] f4007b = {R.array.symbols_list_emoji, R.array.symbols_list_punctuation, R.array.symbols_list_accents, R.array.symbols_list_brackets, R.array.symbols_list_currency, R.array.symbols_list_math, R.array.symbols_list_arrows, -1};

    /* JADX INFO: renamed from: c */
    private final SharedPreferences f4008c;

    /* JADX INFO: renamed from: d */
    private final Resources f4009d;

    /* JADX INFO: renamed from: e */
    private final Activity f4010e;

    /* JADX INFO: renamed from: f */
    private final ArrayList<a> f4011f = new ArrayList<>();

    /* JADX INFO: renamed from: g */
    private final ArrayList<C0803e<String>> f4012g = new ArrayList<>();

    /* JADX INFO: renamed from: h */
    private LinearLayout mEnterUnicodeStrip;

    /* JADX INFO: renamed from: i */
    private ArrayList<String> f4014i;

    /* JADX INFO: renamed from: j */
    private b f4015j;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.settings.customsymbolpage.b$b */
    interface b {
        /* JADX INFO: renamed from: a */
        boolean mo5097a();

        /* JADX INFO: renamed from: b */
        CharSequence mo5098b();
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.settings.customsymbolpage.b$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final ArrayList<String> f4026a;

        /* JADX INFO: renamed from: b */
        public final int f4027b;

        public a(ArrayList<String> arrayList, int i) {
            this.f4026a = arrayList;
            this.f4027b = i;
        }
    }

    public C0800b(SharedPreferences sharedPreferences, Resources resources, Activity activity, b bVar) {
        this.f4008c = sharedPreferences;
        this.f4009d = resources;
        this.f4010e = activity;
        this.f4015j = bVar;
        m5160c(0);
        m5160c(1);
        m5160c(2);
        m5160c(3);
        m5160c(4);
        m5160c(5);
        m5160c(6);
        m5160c(7);
    }

    /* JADX INFO: renamed from: a */
    public int m5155a(int i) {
        return f4006a[i];
    }

    /* JADX INFO: renamed from: b */
    public int m5159b(int i) {
        return f4007b[i];
    }

    /* JADX INFO: renamed from: c */
    public void m5160c(int i) {
        ArrayList<String> arrayList;
        int i2;
        if (i != 7) {
            arrayList = new ArrayList<>(Arrays.asList(this.f4009d.getStringArray(m5159b(i))));
            i2 = R.layout.symbol_list_tab;
        } else {
            List<String> listM5056a = CustomSymbolPageFragment.m5056a("pref_additional_symbol_list", this.f4008c);
            if (listM5056a == null) {
                arrayList = new ArrayList<>();
            } else {
                arrayList = new ArrayList<>(listM5056a);
            }
            i2 = R.layout.symbol_list_custom_tab;
            this.f4014i = arrayList;
        }
        this.f4011f.add(new a(arrayList, i2));
    }

    /* JADX INFO: renamed from: a */
    public ArrayList<a> m5157a() {
        return this.f4011f;
    }

    /* JADX INFO: renamed from: a */
    public LinearLayout m5156a(int i, ViewGroup viewGroup, AdapterView.OnItemClickListener onItemClickListener, AdapterView.OnItemLongClickListener onItemLongClickListener) {
        a aVar = this.f4011f.get(i);
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(this.f4010e).inflate(aVar.f4027b, viewGroup, false);
        C0803e<String> c0803e = new C0803e<>(this.f4010e, android.R.layout.simple_list_item_1, aVar.f4026a);
        GridView gridView = (GridView) linearLayout.findViewById(R.id.symbols_category_list);
        gridView.setOnItemClickListener(onItemClickListener);
        gridView.setOnItemLongClickListener(onItemLongClickListener);
        gridView.setAdapter((ListAdapter) c0803e);
        if (i == 7) {
            m5145a(linearLayout);
        }
        if (i == this.f4012g.size()) {
            this.f4012g.add(i, c0803e);
        } else if (i > this.f4012g.size()) {
            int size = i - this.f4012g.size();
            C0803e<String> c0803e2 = new C0803e<>(this.f4010e, android.R.layout.simple_list_item_1, new ArrayList());
            for (int i2 = 0; i2 < size; i2++) {
                this.f4012g.add(c0803e2);
            }
            this.f4012g.add(c0803e);
        } else {
            this.f4012g.set(i, c0803e);
        }
        return linearLayout;
    }

    /* JADX INFO: renamed from: a */
    private void m5145a(LinearLayout linearLayout) {
        this.mEnterUnicodeStrip = (LinearLayout) linearLayout.findViewById(R.id.enter_unicode_strip);
        ImageButton imageButton = (ImageButton) linearLayout.findViewById(R.id.delete_unicode_btn);
        ((ImageButton) linearLayout.findViewById(R.id.add_unicode_button)).setOnClickListener(new View.OnClickListener() { // from class: com.blackberry.inputmethod.core.settings.customsymbolpage.b.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C0800b.this.m5149b();
            }
        });
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.blackberry.inputmethod.core.settings.customsymbolpage.b.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C0800b.this.f4015j.mo5097a()) {
                    C0800b.this.m5154d();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m5149b() {
        final AlertDialog alertDialogCreate = m5151c().create();
        alertDialogCreate.getWindow().setSoftInputMode(4);
        alertDialogCreate.show();
        final EditText editText = (EditText) alertDialogCreate.findViewById(R.id.unicode_text_field);
        m5144a(editText, alertDialogCreate);
        alertDialogCreate.getButton(-1).setOnClickListener(new View.OnClickListener() { // from class: com.blackberry.inputmethod.core.settings.customsymbolpage.b.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    if (C0800b.this.m5150b(editText)) {
                        alertDialogCreate.dismiss();
                    }
                } catch (NumberFormatException unused) {
                    Toast.makeText(C0800b.this.f4010e, R.string.customized_symbol_page_character_not_allowed, 0).show();
                }
            }
        });
    }

    /* JADX INFO: renamed from: c */
    private AlertDialog.Builder m5151c() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f4010e);
        builder.setTitle(R.string.customized_symbol_page_add_button_description);
        LayoutInflater layoutInflater = this.f4010e.getLayoutInflater();
        LinearLayout linearLayout = new LinearLayout(this.f4010e);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        View viewInflate = layoutInflater.inflate(R.layout.symbol_list_custom_tab_add_symbol_dialog, linearLayout);
        m5143a((EditText) viewInflate.findViewById(R.id.unicode_text_field));
        builder.setView(viewInflate).setPositiveButton(R.string.add, new DialogInterface.OnClickListener() { // from class: com.blackberry.inputmethod.core.settings.customsymbolpage.b.5
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
            }
        }).setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.blackberry.inputmethod.core.settings.customsymbolpage.b.4
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        return builder;
    }

    /* JADX INFO: renamed from: a */
    private void m5144a(EditText editText, final AlertDialog alertDialog) {
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.blackberry.inputmethod.core.settings.customsymbolpage.b.6
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (i != 6) {
                    return false;
                }
                alertDialog.getButton(-1).performClick();
                return true;
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private void m5143a(EditText editText) {
        editText.setFilters(new InputFilter[]{new InputFilter() { // from class: com.blackberry.inputmethod.core.settings.customsymbolpage.b.7
            @Override // android.text.InputFilter
            public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                while (i < i2) {
                    if (!Character.isLetterOrDigit(charSequence.charAt(i))) {
                        return "";
                    }
                    if (Character.isLetter(charSequence.charAt(i))) {
                        boolean z = false;
                        for (String str : new String[]{"A", "B", "C", "D", "E", "F"}) {
                            if (str.equalsIgnoreCase(String.valueOf(charSequence.charAt(i)))) {
                                z = true;
                            }
                        }
                        if (!z) {
                            return "";
                        }
                    }
                    i++;
                }
                return null;
            }
        }});
        editText.setInputType(524288);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m5154d() {
        if (this.f4015j.mo5097a()) {
            this.f4014i.remove(String.valueOf(this.f4015j.mo5098b()));
            CustomSymbolPageFragment.m5068a(this.f4014i, "pref_additional_symbol_list", this.f4008c);
            m5158a((CharSequence) null, 7);
            this.f4012g.get(7).notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public boolean m5150b(EditText editText) {
        int i = Integer.parseInt(editText.getText().toString(), 16);
        if (Character.isDefined(i) && Character.getType(i) != 15) {
            char[] chars = Character.toChars(i);
            StringBuilder sb = new StringBuilder();
            for (char c : chars) {
                sb.append(c);
            }
            String string = sb.toString();
            ArrayList<String> arrayList = this.f4014i;
            if (arrayList != null) {
                if (arrayList.contains(string)) {
                    Toast.makeText(this.f4010e, R.string.customized_symbol_page_symbol_list_add_error, 0).show();
                    return false;
                }
                this.f4014i.add(0, string);
            } else {
                this.f4014i = new ArrayList<>();
                this.f4014i.add(string);
            }
            CustomSymbolPageFragment.m5068a(this.f4014i, "pref_additional_symbol_list", this.f4008c);
            this.f4012g.get(7).notifyDataSetChanged();
            editText.setText("");
            return true;
        }
        Toast.makeText(this.f4010e, R.string.customized_symbol_page_character_not_allowed, 0).show();
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m5158a(CharSequence charSequence, int i) {
        if (this.f4012g.size() > i) {
            C0803e<String> c0803e = this.f4012g.get(i);
            c0803e.m5162a(charSequence);
            c0803e.notifyDataSetChanged();
        }
    }
}
