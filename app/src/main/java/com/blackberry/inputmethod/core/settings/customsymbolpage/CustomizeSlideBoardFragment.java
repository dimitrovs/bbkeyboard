package com.blackberry.inputmethod.core.settings.customsymbolpage;

import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.app.Fragment;
import android.content.ClipData;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.support.design.widget.TabLayout;
import android.support.v4.view.ViewPager;
import android.view.DragEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.settings.SettingsValues;
import com.blackberry.inputmethod.tutorial.C1096d;
import com.blackberry.inputmethod.tutorial.C1105m;
import com.blackberry.keyboard.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CustomizeSlideBoardFragment extends Fragment {

    /* JADX INFO: renamed from: a */
    private static final String f3971a = "CustomizeSlideBoardFragment";

    /* JADX INFO: renamed from: b */
    private Context f3972b;

    /* JADX INFO: renamed from: c */
    private TextView f3973c;

    /* JADX INFO: renamed from: d */
    private EnumC0798f f3974d;

    /* JADX INFO: renamed from: e */
    private SharedPreferences f3975e;

    /* JADX INFO: renamed from: f */
    private CharSequence f3976f;

    /* JADX INFO: renamed from: g */
    private Menu f3977g;

    /* JADX INFO: renamed from: h */
    private List<String> f3978h;

    /* JADX INFO: renamed from: i */
    private FrameLayout mCustomizeSlideboardContainerLeft;

    /* JADX INFO: renamed from: j */
    private FrameLayout mCustomizeSlideboardContainerRight;

    /* JADX INFO: renamed from: k */
    private LinearLayout f3981k;

    /* JADX INFO: renamed from: l */
    private ViewPager mSymbolListViewpager;

    /* JADX INFO: renamed from: m */
    private TabLayout mSymbolListTabLayout;

    /* JADX INFO: renamed from: n */
    private C0802d f3984n;

    /* JADX INFO: renamed from: o */
    private int f3985o;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.settings.customsymbolpage.CustomizeSlideBoardFragment$b */
    interface InterfaceC0794b {
        /* JADX INFO: renamed from: a */
        void mo5129a(int i, TextView textView);
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.settings.customsymbolpage.CustomizeSlideBoardFragment$f */
    private enum EnumC0798f {
        STATE_NO_SELECTION,
        STATE_KEY_SELECTED,
        STATE_SYMBOL_SELECTED,
        STATE_SYMBOL_LONGPRESS
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f3974d = EnumC0798f.STATE_NO_SELECTION;
        this.f3978h = new ArrayList();
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.customize_slideboard_page, viewGroup, false);
        this.mSymbolListViewpager = (ViewPager) viewInflate.findViewById(R.id.symbol_list_viewpager);
        this.mSymbolListTabLayout = (TabLayout) viewInflate.findViewById(R.id.symbol_list_tab_layout);
        this.mCustomizeSlideboardContainerLeft = (FrameLayout) viewInflate.findViewById(R.id.customize_slideboard_container_left);
        this.mCustomizeSlideboardContainerRight = (FrameLayout) viewInflate.findViewById(R.id.customize_slideboard_container_right);
        return viewInflate;
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        setHasOptionsMenu(true);
        Activity activity = getActivity();
        this.f3972b = activity;
        ActionBar actionBar = activity.getActionBar();
        if (actionBar != null) {
            actionBar.setTitle(R.string.customize_slideboard_enable);
        }
        this.f3975e = PreferenceManager.getDefaultSharedPreferences(this.f3972b);
        this.f3978h = m5125f();
        m5121d();
        C0800b c0800b = new C0800b(this.f3975e, getResources(), activity, m5128i());
        this.f3984n = new C0802d(c0800b, new C0796d(), new C0797e());
        this.mSymbolListViewpager.setAdapter(this.f3984n);
        m5111a(c0800b);
        activity.getWindow().setSoftInputMode(32);
        boolean z = this.f3975e.getBoolean("pref_overlay_shown", false);
        boolean zM5003c = Settings.m5003c(this.f3975e);
        if (!z || zM5003c) {
            m5103a();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m5103a() {
        this.f3975e.edit().putBoolean("pref_overlay_shown", true).apply();
        final Dialog dialog = new Dialog(this.f3972b, android.R.style.Theme_Translucent_NoTitleBar);
        dialog.setContentView(R.layout.customize_layout_for_symbols_overlay);
        SettingsValues current = Settings.getInstance().getCurrent();
        final boolean z = current != null && current.mKeypressVibrationDuration == 0;
        if (!z) {
            m5104a(dialog);
        }
        ((Button) dialog.findViewById(R.id.overlay_close_button)).setOnClickListener(new View.OnClickListener() { // from class: com.blackberry.inputmethod.core.settings.customsymbolpage.CustomizeSlideBoardFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.blackberry.inputmethod.core.settings.customsymbolpage.CustomizeSlideBoardFragment.2
            @Override // android.content.DialogInterface.OnShowListener
            public void onShow(DialogInterface dialogInterface) {
                C0799a.m5139a(dialog, CustomizeSlideBoardFragment.this.getResources(), CustomizeSlideBoardFragment.this.getActivity(), CustomizeSlideBoardFragment.this.getView(), z);
            }
        });
        dialog.show();
    }

    /* JADX INFO: renamed from: a */
    private void m5104a(Dialog dialog) {
        RelativeLayout relativeLayout = (RelativeLayout) dialog.findViewById(R.id.custom_symbol_overlay_point_3);
        TextView textView = (TextView) relativeLayout.findViewById(R.id.overlay_point_text);
        FrameLayout frameLayout = (FrameLayout) relativeLayout.findViewById(R.id.overlay_step_point);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) textView.getLayoutParams();
        layoutParams.removeRule(17);
        layoutParams.addRule(0, R.id.overlay_step_point);
        layoutParams.leftMargin = layoutParams.rightMargin;
        layoutParams.rightMargin = 0;
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) frameLayout.getLayoutParams();
        layoutParams2.addRule(11, -1);
        layoutParams2.leftMargin = layoutParams2.rightMargin;
        layoutParams2.rightMargin = 0;
    }

    @Override // android.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        menu.add(0, 1, 0, R.string.customize_slideboard_reset_to_default).setShowAsAction(0);
        menu.add(0, 11, 0, R.string.customize_slideboard_clear_keypad).setShowAsAction(0);
        menu.add(0, 21, 0, R.string.delete_dict).setIcon(R.drawable.ic_delete_white_24dp).setVisible(false).setShowAsAction(2);
        this.f3977g = menu;
    }

    @Override // android.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 1) {
            this.f3978h = m5126g();
            m5121d();
            m5122e();
            return true;
        }
        if (itemId == 11) {
            this.f3978h = m5127h();
            m5121d();
            m5122e();
            return true;
        }
        if (itemId != 21 || this.f3973c == null) {
            return false;
        }
        m5119c();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m5113a(boolean z) {
        if (this.f3973c.getText().equals("\u0000") && z) {
            return;
        }
        this.f3977g.findItem(1).setVisible(!z);
        this.f3977g.findItem(11).setVisible(!z);
        this.f3977g.findItem(21).setVisible(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m5117b() {
        if (this.f3973c.getText() != this.f3976f) {
            this.f3973c.setSelected(false);
            this.f3973c.setText(this.f3976f);
            this.f3974d = EnumC0798f.STATE_NO_SELECTION;
            m5113a(false);
            m5112a((CharSequence) null);
            m5122e();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m5119c() {
        this.f3973c.setSelected(false);
        this.f3973c.setText("\u0000");
        this.f3974d = EnumC0798f.STATE_NO_SELECTION;
        m5122e();
        m5113a(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m5107a(TextView textView) {
        CharSequence text = this.f3973c.getText();
        this.f3973c.setText(textView.getText());
        textView.setText(text);
        this.f3974d = EnumC0798f.STATE_NO_SELECTION;
        m5122e();
    }

    /* JADX INFO: renamed from: a */
    private void m5105a(LinearLayout linearLayout) {
        if (this.f3978h.size() != 20) {
            this.f3978h = m5126g();
        } else {
            m5106a(linearLayout, new InterfaceC0794b() { // from class: com.blackberry.inputmethod.core.settings.customsymbolpage.CustomizeSlideBoardFragment.3
                @Override // com.blackberry.inputmethod.core.settings.customsymbolpage.CustomizeSlideBoardFragment.InterfaceC0794b
                /* JADX INFO: renamed from: a */
                public void mo5129a(int i, TextView textView) {
                    CustomizeSlideBoardFragment.this.f3978h.set(i, textView.getText().toString());
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    private LinearLayout m5100a(FrameLayout frameLayout) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(getActivity()).inflate(R.layout.customize_slideboard_mock_numpad, (ViewGroup) frameLayout, false);
        final List<String> listM5126g = this.f3978h.size() == 20 ? this.f3978h : m5126g();
        m5106a(linearLayout, new InterfaceC0794b() { // from class: com.blackberry.inputmethod.core.settings.customsymbolpage.CustomizeSlideBoardFragment.4
            @Override // com.blackberry.inputmethod.core.settings.customsymbolpage.CustomizeSlideBoardFragment.InterfaceC0794b
            /* JADX INFO: renamed from: a */
            public void mo5129a(int i, TextView textView) {
                textView.setOnClickListener(new ViewOnClickListenerC0795c());
                textView.setOnDragListener(new ViewOnDragListenerC0793a());
                textView.setText((String) listM5126g.get(i));
            }
        });
        return linearLayout;
    }

    /* JADX INFO: renamed from: a */
    private void m5106a(LinearLayout linearLayout, InterfaceC0794b interfaceC0794b) {
        int childCount = linearLayout.getChildCount();
        int i = 0;
        int i2 = 0;
        while (i < childCount) {
            LinearLayout linearLayout2 = (LinearLayout) linearLayout.getChildAt(i);
            int childCount2 = linearLayout2.getChildCount();
            int i3 = i2;
            for (int i4 = 0; i4 < childCount2; i4++) {
                interfaceC0794b.mo5129a(i3, (TextView) linearLayout2.getChildAt(i4));
                i3++;
            }
            i++;
            i2 = i3;
        }
    }

    /* JADX INFO: renamed from: d */
    private void m5121d() {
        SettingsValues current = Settings.getInstance().getCurrent();
        if ((current != null ? current.mKeypressVibrationDuration : 1) == 0) {
            this.f3981k = m5100a(this.mCustomizeSlideboardContainerLeft);
            this.mCustomizeSlideboardContainerLeft.addView(this.f3981k);
        } else {
            this.f3981k = m5100a(this.mCustomizeSlideboardContainerRight);
            this.mCustomizeSlideboardContainerRight.addView(this.f3981k);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m5122e() {
        C1096d c1096dM7843q;
        m5105a(this.f3981k);
        Settings.m4983a(this.f3975e, "custom_slideboard_symbols", this.f3978h);
        C1105m c1105mM7822a = C1105m.m7822a();
        if (c1105mM7822a == null || (c1096dM7843q = c1105mM7822a.m7843q(this.f3972b)) == null) {
            return;
        }
        c1096dM7843q.m7746a(this.f3972b);
    }

    /* JADX INFO: renamed from: f */
    private List<String> m5125f() {
        List<String> listM4995b = Settings.m4995b(this.f3975e, "custom_slideboard_symbols");
        return listM4995b.size() == 20 ? listM4995b : m5126g();
    }

    /* JADX INFO: renamed from: g */
    private List<String> m5126g() {
        return Arrays.asList(getResources().getStringArray(R.array.slideboard_numpad_symbols));
    }

    /* JADX INFO: renamed from: h */
    private List<String> m5127h() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 20; i++) {
            arrayList.add("\u0000");
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m5112a(CharSequence charSequence) {
        this.f3984n.m5161a(charSequence, this.f3985o);
    }

    /* JADX INFO: renamed from: i */
    private C0800b.b m5128i() {
        return new C0800b.b() { // from class: com.blackberry.inputmethod.core.settings.customsymbolpage.CustomizeSlideBoardFragment.5
            @Override // com.blackberry.inputmethod.core.settings.customsymbolpage.C0800b.b
            /* JADX INFO: renamed from: a */
            public boolean mo5097a() {
                return CustomizeSlideBoardFragment.this.f3974d == EnumC0798f.STATE_SYMBOL_SELECTED;
            }

            @Override // com.blackberry.inputmethod.core.settings.customsymbolpage.C0800b.b
            /* JADX INFO: renamed from: b */
            public CharSequence mo5098b() {
                CustomizeSlideBoardFragment.this.f3974d = EnumC0798f.STATE_NO_SELECTION;
                return CustomizeSlideBoardFragment.this.f3976f;
            }
        };
    }

    /* JADX INFO: renamed from: a */
    private void m5111a(C0800b c0800b) {
        this.mSymbolListTabLayout.setupWithViewPager(this.mSymbolListViewpager);
        this.mSymbolListTabLayout.setOnTabSelectedListener(new TabLayout.ViewPagerOnTabSelectedListener(this.mSymbolListViewpager) { // from class: com.blackberry.inputmethod.core.settings.customsymbolpage.CustomizeSlideBoardFragment.6
            @Override // android.support.design.widget.TabLayout.ViewPagerOnTabSelectedListener, android.support.design.widget.TabLayout.BaseOnTabSelectedListener
            /* JADX INFO: renamed from: a */
            public void onTabSelected(TabLayout.Tab tab) {
                super.onTabSelected(tab);
                if (CustomizeSlideBoardFragment.this.f3974d == EnumC0798f.STATE_SYMBOL_SELECTED) {
                    CustomizeSlideBoardFragment.this.f3974d = EnumC0798f.STATE_NO_SELECTION;
                    CustomizeSlideBoardFragment.this.m5112a((CharSequence) null);
                }
                CustomizeSlideBoardFragment.this.f3985o = tab.getPosition();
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
        this.f3985o = this.mSymbolListTabLayout.getSelectedTabPosition();
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.settings.customsymbolpage.CustomizeSlideBoardFragment$c */
    private final class ViewOnClickListenerC0795c implements View.OnClickListener {
        private ViewOnClickListenerC0795c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            switch (CustomizeSlideBoardFragment.this.f3974d) {
                case STATE_KEY_SELECTED:
                    CustomizeSlideBoardFragment.this.f3973c.setSelected(false);
                    if (CustomizeSlideBoardFragment.this.f3973c.equals(view)) {
                        CustomizeSlideBoardFragment.this.f3974d = EnumC0798f.STATE_NO_SELECTION;
                    } else {
                        CustomizeSlideBoardFragment.this.m5107a((TextView) view);
                    }
                    break;
                case STATE_SYMBOL_SELECTED:
                    CustomizeSlideBoardFragment.this.f3973c = (TextView) view;
                    CustomizeSlideBoardFragment.this.m5117b();
                    break;
                case STATE_SYMBOL_LONGPRESS:
                    break;
                default:
                    CustomizeSlideBoardFragment.this.f3973c = (TextView) view;
                    CustomizeSlideBoardFragment.this.f3974d = EnumC0798f.STATE_KEY_SELECTED;
                    CustomizeSlideBoardFragment.this.f3973c.setSelected(true);
                    break;
            }
            CustomizeSlideBoardFragment customizeSlideBoardFragment = CustomizeSlideBoardFragment.this;
            customizeSlideBoardFragment.m5113a(customizeSlideBoardFragment.f3974d == EnumC0798f.STATE_KEY_SELECTED);
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.settings.customsymbolpage.CustomizeSlideBoardFragment$a */
    private final class ViewOnDragListenerC0793a implements View.OnDragListener {
        private ViewOnDragListenerC0793a() {
        }

        @Override // android.view.View.OnDragListener
        public boolean onDrag(View view, DragEvent dragEvent) {
            switch (dragEvent.getAction()) {
                case 3:
                    CustomizeSlideBoardFragment.this.f3973c = (TextView) view;
                    CustomizeSlideBoardFragment.this.m5117b();
                    return true;
                case 4:
                    CustomizeSlideBoardFragment.this.m5112a((CharSequence) null);
                    CustomizeSlideBoardFragment.this.f3974d = EnumC0798f.STATE_NO_SELECTION;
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

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.settings.customsymbolpage.CustomizeSlideBoardFragment$d */
    private final class C0796d implements AdapterView.OnItemClickListener {
        private C0796d() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            TextView textView = (TextView) view.findViewById(R.id.symbol_list_text_view);
            switch (CustomizeSlideBoardFragment.this.f3974d) {
                case STATE_KEY_SELECTED:
                    CustomizeSlideBoardFragment.this.f3976f = textView.getText();
                    CustomizeSlideBoardFragment.this.m5117b();
                    break;
                case STATE_SYMBOL_SELECTED:
                case STATE_SYMBOL_LONGPRESS:
                    if (CustomizeSlideBoardFragment.this.f3976f.equals(textView.getText())) {
                        CustomizeSlideBoardFragment.this.f3974d = EnumC0798f.STATE_NO_SELECTION;
                        CustomizeSlideBoardFragment.this.m5112a((CharSequence) null);
                    } else {
                        CustomizeSlideBoardFragment.this.f3976f = textView.getText();
                        CustomizeSlideBoardFragment customizeSlideBoardFragment = CustomizeSlideBoardFragment.this;
                        customizeSlideBoardFragment.m5112a(customizeSlideBoardFragment.f3976f);
                    }
                    break;
                default:
                    CustomizeSlideBoardFragment.this.f3976f = textView.getText();
                    CustomizeSlideBoardFragment.this.f3974d = EnumC0798f.STATE_SYMBOL_SELECTED;
                    CustomizeSlideBoardFragment customizeSlideBoardFragment2 = CustomizeSlideBoardFragment.this;
                    customizeSlideBoardFragment2.m5112a(customizeSlideBoardFragment2.f3976f);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.settings.customsymbolpage.CustomizeSlideBoardFragment$e */
    private final class C0797e implements AdapterView.OnItemLongClickListener {
        private C0797e() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long j) {
            TextView textView = (TextView) view.findViewById(R.id.symbol_list_text_view);
            if (CustomizeSlideBoardFragment.this.f3974d == EnumC0798f.STATE_KEY_SELECTED) {
                CustomizeSlideBoardFragment.this.f3973c.setSelected(false);
            }
            CustomizeSlideBoardFragment.this.f3974d = EnumC0798f.STATE_SYMBOL_LONGPRESS;
            CustomizeSlideBoardFragment.this.f3976f = textView.getText();
            CustomizeSlideBoardFragment customizeSlideBoardFragment = CustomizeSlideBoardFragment.this;
            customizeSlideBoardFragment.m5112a(customizeSlideBoardFragment.f3976f);
            view.startDrag(ClipData.newPlainText("", ""), new C0801c(view, CustomizeSlideBoardFragment.this.f3972b), view, 0);
            return true;
        }
    }
}
