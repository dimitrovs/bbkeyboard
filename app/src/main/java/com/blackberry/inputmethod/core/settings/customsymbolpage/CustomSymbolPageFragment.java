package com.blackberry.inputmethod.core.settings.customsymbolpage;

import android.animation.AnimatorInflater;
import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.app.Fragment;
import android.content.ClipData;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.support.design.widget.TabLayout;
import android.support.v4.content.ContextCompat;
import android.support.v4.view.ViewPager;
import android.util.Log;
import android.view.DragEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blackberry.inputmethod.annotations.UsedForTelemetry;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.utils.SubtypeLocaleUtils;
import com.blackberry.inputmethod.keyboard.KeyboardLayoutSet;
import com.blackberry.inputmethod.keyboard.internal.KeyboardTextsTable;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.inputmethod.tutorial.C1096d;
import com.blackberry.inputmethod.tutorial.C1105m;
import com.blackberry.keyboard.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@UsedForTelemetry
public abstract class CustomSymbolPageFragment extends Fragment {

    /* JADX INFO: renamed from: a */
    private static final String f3938a = "CustomSymbolPageFragment";

    /* JADX INFO: renamed from: b */
    private Context f3939b;

    /* JADX INFO: renamed from: c */
    private TextView f3940c;

    /* JADX INFO: renamed from: d */
    private EnumC0785e f3941d;

    /* JADX INFO: renamed from: e */
    private List<String> f3942e;

    /* JADX INFO: renamed from: f */
    private SharedPreferences f3943f;

    /* JADX INFO: renamed from: g */
    private CharSequence f3944g;

    /* JADX INFO: renamed from: h */
    private ViewPager mSymbolListViewpager;

    /* JADX INFO: renamed from: i */
    private TabLayout mSymbolListTabLayout;

    /* JADX INFO: renamed from: j */
    private List<String> f3947j;

    /* JADX INFO: renamed from: k */
    private C0802d f3948k;

    /* JADX INFO: renamed from: l */
    private int f3949l;

    /* JADX INFO: renamed from: m */
    private Menu f3950m;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.settings.customsymbolpage.CustomSymbolPageFragment$e */
    private enum EnumC0785e {
        STATE_NO_SELECTION,
        STATE_KEY_SELECTED,
        STATE_SYMBOL_SELECTED,
        STATE_SYMBOL_LONGPRESS
    }

    /* JADX INFO: renamed from: a */
    abstract int mo5088a();

    /* JADX INFO: renamed from: a */
    abstract String[] mo5089a(int i);

    /* JADX INFO: renamed from: b */
    abstract String mo5090b();

    /* JADX INFO: renamed from: c */
    abstract String mo5091c();

    /* JADX INFO: renamed from: d */
    abstract String mo5092d();

    /* JADX INFO: renamed from: e */
    abstract boolean mo5093e();

    /* JADX INFO: renamed from: f */
    abstract String[] mo5094f();

    /* JADX INFO: renamed from: g */
    abstract int mo5095g();

    /* JADX INFO: renamed from: h */
    abstract int mo5096h();

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f3941d = EnumC0785e.STATE_NO_SELECTION;
        this.f3942e = new ArrayList();
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        final View viewInflate = layoutInflater.inflate(mo5088a(), viewGroup, false);
        this.mSymbolListViewpager = (ViewPager) viewInflate.findViewById(R.id.symbol_list_viewpager);
        this.mSymbolListTabLayout = (TabLayout) viewInflate.findViewById(R.id.symbol_list_tab_layout);
        final ImageView imageView = (ImageView) viewInflate.findViewById(R.id.mock_keyboard_page_switch_key);
        final ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.mock_keyboard_space_key);
        viewInflate.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.blackberry.inputmethod.core.settings.customsymbolpage.CustomSymbolPageFragment.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                ImageView imageView3 = imageView2;
                if (imageView3 != null) {
                    CustomSymbolPageFragment.this.m5075b(imageView3);
                }
                CustomSymbolPageFragment.this.m5057a(imageView);
                viewInflate.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });
        return viewInflate;
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        View view;
        super.onActivityCreated(bundle);
        setHasOptionsMenu(true);
        Activity activity = getActivity();
        this.f3939b = activity;
        ActionBar actionBar = activity.getActionBar();
        if (actionBar != null) {
            actionBar.setTitle(R.string.customize_symbol_page_title);
        }
        this.f3943f = PreferenceManager.getDefaultSharedPreferences(this.f3939b);
        List<String> listM5056a = m5056a(mo5090b(), this.f3943f);
        if (listM5056a != null) {
            this.f3942e = listM5056a;
        } else {
            this.f3942e = Arrays.asList(mo5089a(1));
        }
        Boolean boolValueOf = Boolean.valueOf(this.f3943f.getBoolean("pref_overlay_shown", false));
        Boolean boolValueOf2 = Boolean.valueOf(Settings.m5003c(this.f3943f));
        if (!boolValueOf.booleanValue() || boolValueOf2.booleanValue()) {
            m5081j();
        }
        m5067a(this.f3942e, (Boolean) true);
        C0800b c0800b = new C0800b(this.f3943f, getResources(), activity, m5082k());
        this.f3948k = new C0802d(c0800b, new C0783c(), new C0784d());
        this.mSymbolListViewpager.setAdapter(this.f3948k);
        m5065a(c0800b);
        if (SubtypeLocaleUtils.m5631f(((InputMethodManager) activity.getSystemService("input_method")).getCurrentInputMethodSubtype()) && (view = getView()) != null) {
            ((ImageView) view.findViewById(R.id.delete_key_view)).setLayoutDirection(1);
        }
        activity.getWindow().setSoftInputMode(32);
    }

    /* JADX INFO: renamed from: i */
    private List<String> m5080i() {
        int iMo5096h = mo5096h();
        ArrayList arrayList = new ArrayList(iMo5096h);
        for (int i = 0; i < iMo5096h; i++) {
            arrayList.add("\u0000");
        }
        if (!mo5093e()) {
            arrayList.add(",");
            arrayList.add(".");
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    private void m5081j() {
        this.f3943f.edit().putBoolean("pref_overlay_shown", true).apply();
        final Dialog dialog = new Dialog(this.f3939b, android.R.style.Theme_Translucent_NoTitleBar);
        dialog.setContentView(R.layout.customize_layout_for_symbols_overlay);
        ((Button) dialog.findViewById(R.id.overlay_close_button)).setOnClickListener(new View.OnClickListener() { // from class: com.blackberry.inputmethod.core.settings.customsymbolpage.CustomSymbolPageFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.blackberry.inputmethod.core.settings.customsymbolpage.CustomSymbolPageFragment.3
            @Override // android.content.DialogInterface.OnShowListener
            public void onShow(DialogInterface dialogInterface) {
                C0799a.m5139a(dialog, CustomSymbolPageFragment.this.getResources(), CustomSymbolPageFragment.this.getActivity(), CustomSymbolPageFragment.this.getView(), true);
            }
        });
        dialog.show();
    }

    /* JADX INFO: renamed from: a */
    private void m5065a(C0800b c0800b) {
        this.mSymbolListTabLayout.setupWithViewPager(this.mSymbolListViewpager);
        this.mSymbolListTabLayout.setOnTabSelectedListener(new TabLayout.ViewPagerOnTabSelectedListener(this.mSymbolListViewpager) { // from class: com.blackberry.inputmethod.core.settings.customsymbolpage.CustomSymbolPageFragment.4
            @Override // android.support.design.widget.TabLayout.ViewPagerOnTabSelectedListener, android.support.design.widget.TabLayout.BaseOnTabSelectedListener
            /* JADX INFO: renamed from: a */
            public void onTabSelected(TabLayout.Tab tab) {
                super.onTabSelected(tab);
                if (CustomSymbolPageFragment.this.f3941d == EnumC0785e.STATE_SYMBOL_SELECTED) {
                    CustomSymbolPageFragment.this.f3941d = EnumC0785e.STATE_NO_SELECTION;
                    CustomSymbolPageFragment.this.m5066a((CharSequence) null);
                }
                CustomSymbolPageFragment.this.f3949l = tab.getPosition();
            }
        });
        int tabCount = this.mSymbolListTabLayout.getTabCount();
        for (int i = 0; i < tabCount; i++) {
            TabLayout.Tab tabAt = this.mSymbolListTabLayout.getTabAt(i);
            int iM5155a = c0800b.m5155a(i);
            if (tabAt != null) {
                tabAt.setText(iM5155a);
            }
        }
        this.f3949l = this.mSymbolListTabLayout.getSelectedTabPosition();
    }

    @Override // android.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        List<String> listM5056a;
        menu.add(0, 1, 0, R.string.customized_symbols_page_reset_to_page_1).setShowAsAction(0);
        menu.add(0, 11, 0, R.string.customized_symbols_page_reset_to_page_2).setShowAsAction(0);
        menu.add(0, 21, 0, R.string.customized_symbols_page_reset_to_blank).setShowAsAction(0);
        menu.add(0, 31, 0, R.string.delete_dict).setIcon(R.drawable.ic_delete_white_24dp).setVisible(false).setShowAsAction(2);
        menu.add(0, 51, 0, R.string.customized_symbols_page_reset_umlaut_layout).setShowAsAction(0);
        if (Boolean.valueOf(this.f3943f.getBoolean(mo5091c(), false)).booleanValue() && (listM5056a = m5056a(mo5092d(), this.f3943f)) != null) {
            menu.add(0, 41, 0, R.string.customized_symbol_page_use_existing_layout).setShowAsAction(0);
            this.f3947j = listM5056a;
        }
        this.f3950m = menu;
    }

    @Override // android.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 1) {
            m5067a(Arrays.asList(mo5089a(1)), (Boolean) false);
            return true;
        }
        if (itemId == 11) {
            m5067a(Arrays.asList(mo5089a(2)), (Boolean) false);
            return true;
        }
        if (itemId == 21) {
            m5067a(m5080i(), (Boolean) false);
            return true;
        }
        if (itemId == 31) {
            if (this.f3940c == null) {
                return false;
            }
            m5084m();
            return true;
        }
        if (itemId != 41) {
            if (itemId != 51) {
                return false;
            }
            m5067a(Arrays.asList(mo5094f()), (Boolean) false);
            return true;
        }
        List<String> list = this.f3947j;
        if (list == null) {
            return false;
        }
        m5067a(list, (Boolean) false);
        return true;
    }

    /* JADX INFO: renamed from: k */
    private C0800b.b m5082k() {
        return new C0800b.b() { // from class: com.blackberry.inputmethod.core.settings.customsymbolpage.CustomSymbolPageFragment.5
            @Override // com.blackberry.inputmethod.core.settings.customsymbolpage.C0800b.b
            /* JADX INFO: renamed from: a */
            public boolean mo5097a() {
                return CustomSymbolPageFragment.this.f3941d == EnumC0785e.STATE_SYMBOL_SELECTED;
            }

            @Override // com.blackberry.inputmethod.core.settings.customsymbolpage.C0800b.b
            /* JADX INFO: renamed from: b */
            public CharSequence mo5098b() {
                CustomSymbolPageFragment.this.f3941d = EnumC0785e.STATE_NO_SELECTION;
                return CustomSymbolPageFragment.this.f3944g;
            }
        };
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.settings.customsymbolpage.CustomSymbolPageFragment$b */
    private final class ViewOnClickListenerC0782b implements View.OnClickListener {
        private ViewOnClickListenerC0782b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            switch (CustomSymbolPageFragment.this.f3941d) {
                case STATE_KEY_SELECTED:
                    CustomSymbolPageFragment.this.f3940c.setSelected(false);
                    if (CustomSymbolPageFragment.this.f3940c.equals(view)) {
                        CustomSymbolPageFragment.this.f3941d = EnumC0785e.STATE_NO_SELECTION;
                    } else {
                        CustomSymbolPageFragment.this.m5058a((TextView) view);
                    }
                    break;
                case STATE_SYMBOL_SELECTED:
                    CustomSymbolPageFragment.this.f3940c = (TextView) view;
                    CustomSymbolPageFragment.this.m5083l();
                    break;
                case STATE_SYMBOL_LONGPRESS:
                    break;
                default:
                    CustomSymbolPageFragment.this.f3940c = (TextView) view;
                    CustomSymbolPageFragment.this.f3941d = EnumC0785e.STATE_KEY_SELECTED;
                    CustomSymbolPageFragment.this.f3940c.setSelected(true);
                    break;
            }
            CustomSymbolPageFragment customSymbolPageFragment = CustomSymbolPageFragment.this;
            customSymbolPageFragment.m5069a(customSymbolPageFragment.f3941d == EnumC0785e.STATE_KEY_SELECTED);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m5069a(boolean z) {
        if (this.f3940c.getText().equals("\u0000") && z) {
            return;
        }
        this.f3950m.findItem(1).setVisible(!z);
        this.f3950m.findItem(11).setVisible(!z);
        this.f3950m.findItem(51).setVisible(!z);
        MenuItem menuItemFindItem = this.f3950m.findItem(41);
        if (menuItemFindItem != null) {
            menuItemFindItem.setVisible(!z);
        }
        this.f3950m.findItem(21).setVisible(!z);
        this.f3950m.findItem(31).setVisible(z);
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.settings.customsymbolpage.CustomSymbolPageFragment$a */
    private final class ViewOnDragListenerC0781a implements View.OnDragListener {
        private ViewOnDragListenerC0781a() {
        }

        @Override // android.view.View.OnDragListener
        public boolean onDrag(View view, DragEvent dragEvent) {
            switch (dragEvent.getAction()) {
                case 3:
                    CustomSymbolPageFragment.this.f3940c = (TextView) view;
                    CustomSymbolPageFragment.this.m5083l();
                    return true;
                case 4:
                    CustomSymbolPageFragment.this.m5066a((CharSequence) null);
                    CustomSymbolPageFragment.this.f3941d = EnumC0785e.STATE_NO_SELECTION;
                    return true;
                case 5:
                    view.setSelected(true);
                    return true;
                case 6:
                    view.setSelected(false);
                    return true;
                default:
                    return true;
            }
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.settings.customsymbolpage.CustomSymbolPageFragment$c */
    private final class C0783c implements AdapterView.OnItemClickListener {
        private C0783c() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            TextView textView = (TextView) view.findViewById(R.id.symbol_list_text_view);
            switch (CustomSymbolPageFragment.this.f3941d) {
                case STATE_KEY_SELECTED:
                    CustomSymbolPageFragment.this.f3944g = textView.getText();
                    CustomSymbolPageFragment.this.m5083l();
                    break;
                case STATE_SYMBOL_SELECTED:
                case STATE_SYMBOL_LONGPRESS:
                    if (CustomSymbolPageFragment.this.f3944g.equals(textView.getText())) {
                        CustomSymbolPageFragment.this.f3941d = EnumC0785e.STATE_NO_SELECTION;
                        CustomSymbolPageFragment.this.m5066a((CharSequence) null);
                    } else {
                        CustomSymbolPageFragment.this.f3944g = textView.getText();
                        CustomSymbolPageFragment customSymbolPageFragment = CustomSymbolPageFragment.this;
                        customSymbolPageFragment.m5066a(customSymbolPageFragment.f3944g);
                    }
                    break;
                default:
                    CustomSymbolPageFragment.this.f3944g = textView.getText();
                    CustomSymbolPageFragment.this.f3941d = EnumC0785e.STATE_SYMBOL_SELECTED;
                    CustomSymbolPageFragment customSymbolPageFragment2 = CustomSymbolPageFragment.this;
                    customSymbolPageFragment2.m5066a(customSymbolPageFragment2.f3944g);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.settings.customsymbolpage.CustomSymbolPageFragment$d */
    private final class C0784d implements AdapterView.OnItemLongClickListener {
        private C0784d() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long j) {
            TextView textView = (TextView) view.findViewById(R.id.symbol_list_text_view);
            if (CustomSymbolPageFragment.this.f3941d == EnumC0785e.STATE_KEY_SELECTED) {
                CustomSymbolPageFragment.this.f3940c.setSelected(false);
            }
            CustomSymbolPageFragment.this.f3941d = EnumC0785e.STATE_SYMBOL_LONGPRESS;
            CustomSymbolPageFragment.this.f3944g = textView.getText();
            CustomSymbolPageFragment customSymbolPageFragment = CustomSymbolPageFragment.this;
            customSymbolPageFragment.m5066a(customSymbolPageFragment.f3944g);
            view.startDrag(ClipData.newPlainText("", ""), new C0801c(view, CustomSymbolPageFragment.this.f3939b), view, 0);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m5083l() {
        if (this.f3940c.getText() != this.f3944g) {
            this.f3940c.setSelected(false);
            this.f3940c.setText(this.f3944g);
            this.f3941d = EnumC0785e.STATE_NO_SELECTION;
            m5069a(false);
            m5066a((CharSequence) null);
            m5085n();
        }
    }

    /* JADX INFO: renamed from: m */
    private void m5084m() {
        this.f3940c.setSelected(false);
        this.f3940c.setText("\u0000");
        this.f3941d = EnumC0785e.STATE_NO_SELECTION;
        m5085n();
        m5069a(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m5058a(TextView textView) {
        CharSequence text = this.f3940c.getText();
        this.f3940c.setText(textView.getText());
        textView.setText(text);
        this.f3941d = EnumC0785e.STATE_NO_SELECTION;
        m5085n();
    }

    /* JADX INFO: renamed from: n */
    private void m5085n() {
        C1096d c1096dM7843q;
        m5086o();
        m5068a(this.f3942e, mo5090b(), this.f3943f);
        C1105m c1105mM7822a = C1105m.m7822a();
        if (c1105mM7822a == null || (c1096dM7843q = c1105mM7822a.m7843q(this.f3939b)) == null) {
            return;
        }
        c1096dM7843q.m7746a(this.f3939b);
    }

    /* JADX INFO: renamed from: o */
    private void m5086o() {
        View view = getView();
        if (view != null) {
            LinearLayout linearLayout = (LinearLayout) view.findViewById(mo5095g());
            int childCount = linearLayout.getChildCount();
            int i = 0;
            int i2 = 0;
            while (i2 < childCount) {
                LinearLayout linearLayout2 = (LinearLayout) linearLayout.getChildAt(i2);
                int childCount2 = linearLayout2.getChildCount();
                int i3 = i;
                for (int i4 = 0; i4 < childCount2; i4++) {
                    if (m5070a(i2, i4)) {
                        TextView textView = (TextView) linearLayout2.getChildAt(i4);
                        StringBuilder sb = new StringBuilder();
                        if (m5071a(textView, sb, i2, i4, false, false)) {
                            if (!this.f3942e.get(i3).equals(sb.toString())) {
                                this.f3942e.set(i3, sb.toString());
                            }
                            i3++;
                        }
                    }
                }
                i2++;
                i = i3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m5066a(CharSequence charSequence) {
        this.f3948k.m5161a(charSequence, this.f3949l);
    }

    /* JADX INFO: renamed from: a */
    private void m5067a(List<String> list, Boolean bool) {
        StringBuilder sb;
        if (!bool.booleanValue()) {
            for (int i = 0; i < mo5096h(); i++) {
                this.f3942e.set(i, list.get(i));
            }
        } else {
            this.f3942e = list;
        }
        int iMo5096h = mo5093e() ? mo5096h() : mo5096h() + 2;
        View view = getView();
        if (this.f3942e.size() == iMo5096h && view != null) {
            LinearLayout linearLayout = (LinearLayout) view.findViewById(mo5095g());
            int childCount = linearLayout.getChildCount();
            int i2 = 0;
            int i3 = 0;
            while (i3 < childCount) {
                LinearLayout linearLayout2 = (LinearLayout) linearLayout.getChildAt(i3);
                int childCount2 = linearLayout2.getChildCount();
                int i4 = i2;
                for (int i5 = 0; i5 < childCount2; i5++) {
                    if (m5070a(i3, i5)) {
                        TextView textView = (TextView) linearLayout2.getChildAt(i5);
                        StringBuilder sb2 = new StringBuilder();
                        if (i4 < this.f3942e.size()) {
                            sb2.append(this.f3942e.get(i4));
                            sb = sb2;
                        } else {
                            sb = null;
                        }
                        if (m5071a(textView, sb, i3, i5, true, bool.booleanValue())) {
                            i4++;
                        }
                    }
                }
                i3++;
                i2 = i4;
            }
            if (bool.booleanValue()) {
                return;
            }
            m5085n();
            return;
        }
        Log.e(f3938a, "Could not create custom layout");
    }

    /* JADX INFO: renamed from: a */
    private boolean m5070a(int i, int i2) {
        boolean zMo5093e = mo5093e();
        switch (i) {
            case 1:
                return (zMo5093e && i2 == 9) ? false : true;
            case 2:
                if (zMo5093e) {
                    return (i2 == 0 || i2 == 9) ? false : true;
                }
                return (i2 == 0 || i2 == 8) ? false : true;
            case 3:
                return (i2 == 2 || i2 == 4) ? false : true;
            default:
                return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m5057a(ImageView imageView) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(imageView.getMeasuredWidth(), imageView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        float height = (imageView.getHeight() / 3.0f) * 1.3f;
        paint.setTextSize(height);
        float fMeasureText = paint.measureText("•");
        float height2 = (imageView.getHeight() - (3.0f * fMeasureText)) / 4.0f;
        int i = 0;
        while (i < 3) {
            if (i == 0) {
                paint.setColor(ContextCompat.getColor(this.f3939b, R.color.highlight_color_ics));
            } else {
                paint.setColor(ContextCompat.getColor(this.f3939b, R.color.key_text_color_lxx_light));
            }
            int i2 = i + 1;
            canvas.drawText("•", imageView.getWidth() / 2.0f, (i2 * height2) + (i * fMeasureText) + (height / 2.0f), paint);
            i = i2;
        }
        imageView.setImageBitmap(bitmapCreateBitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m5075b(ImageView imageView) {
        int fraction = (int) getResources().getFraction(R.fraction.config_mock_keyboard_space_key_margin, imageView.getWidth(), 1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.setMarginStart(fraction);
        layoutParams.setMarginEnd(fraction);
        imageView.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: a */
    private boolean m5071a(TextView textView, StringBuilder sb, int i, int i2, boolean z, boolean z2) {
        if (i != 3) {
            m5060a(textView, sb, z, z2, true);
            return true;
        }
        if (i2 == 0 && z && z2) {
            m5059a(textView, m5087p());
            return false;
        }
        if ((i2 != 1 && i2 != 3) || (!z2 && z)) {
            return false;
        }
        m5060a(textView, sb, z, true, false);
        return true;
    }

    /* JADX INFO: renamed from: a */
    private void m5059a(TextView textView, String str) {
        textView.setGravity(17);
        textView.setTextSize(0, getResources().getDimension(R.dimen.config_symbol_functional_key_text_size));
        textView.setTextColor(ContextCompat.getColor(this.f3939b, R.color.key_text_color_lxx_light));
        textView.setTypeface(null, 1);
        textView.setText(str);
    }

    /* JADX INFO: renamed from: p */
    private String m5087p() {
        return KeyboardTextsTable.getText("keylabel_to_alpha", KeyboardTextsTable.getTextsTable(getResources().getConfiguration().locale));
    }

    /* JADX INFO: renamed from: a */
    private void m5060a(TextView textView, StringBuilder sb, boolean z, boolean z2, boolean z3) {
        if (z) {
            textView.setText(sb.toString());
            if (z2) {
                textView.setGravity(17);
                textView.setTextSize(0, getResources().getDimension(R.dimen.config_symbol_page_text_size));
                textView.setTextColor(ContextCompat.getColor(this.f3939b, R.color.key_text_color_lxx_light));
                if (z3) {
                    textView.setStateListAnimator(AnimatorInflater.loadStateListAnimator(this.f3939b, R.animator.customize_symbol_page_key_selected));
                    textView.setOnClickListener(new ViewOnClickListenerC0782b());
                    textView.setOnDragListener(new ViewOnDragListenerC0781a());
                    return;
                }
                return;
            }
            return;
        }
        sb.append(textView.getText().toString());
    }

    /* JADX INFO: renamed from: a */
    public static List<String> m5056a(String str, SharedPreferences sharedPreferences) {
        String string;
        if (sharedPreferences == null || (string = sharedPreferences.getString(str, null)) == null) {
            return null;
        }
        return Arrays.asList(string.split("\u0378"));
    }

    /* JADX INFO: renamed from: a */
    public static void m5068a(List<String> list, String str, SharedPreferences sharedPreferences) {
        if (list != null) {
            StringBuilder sb = new StringBuilder();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append("\u0378");
            }
            sharedPreferences.edit().putString(str, sb.toString()).apply();
            KeyboardLayoutSet.m6729c();
            return;
        }
        Log.e(f3938a, "Custom layout could not be saved provided layout is null");
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        C0940h.m6148a(this);
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        C0940h.m6151b(this);
    }
}
