package com.blackberry.inputmethod.core.settings.customsymbolpage;

import com.blackberry.keyboard.R;

/* JADX INFO: loaded from: classes.dex */
public class CustomSymbolPagePkbFragment extends CustomSymbolPageFragment {
    @Override // com.blackberry.inputmethod.core.settings.customsymbolpage.CustomSymbolPageFragment
    /* JADX INFO: renamed from: a */
    int mo5088a() {
        return R.layout.customize_pkb_symbols_page;
    }

    @Override // com.blackberry.inputmethod.core.settings.customsymbolpage.CustomSymbolPageFragment
    /* JADX INFO: renamed from: b */
    String mo5090b() {
        return "pref_pkb_symbol_page_layout";
    }

    @Override // com.blackberry.inputmethod.core.settings.customsymbolpage.CustomSymbolPageFragment
    /* JADX INFO: renamed from: c */
    String mo5091c() {
        return "enable_symbol_customization_vkb";
    }

    @Override // com.blackberry.inputmethod.core.settings.customsymbolpage.CustomSymbolPageFragment
    /* JADX INFO: renamed from: d */
    String mo5092d() {
        return "pref_vkb_symbol_page_layout";
    }

    @Override // com.blackberry.inputmethod.core.settings.customsymbolpage.CustomSymbolPageFragment
    /* JADX INFO: renamed from: e */
    boolean mo5093e() {
        return true;
    }

    @Override // com.blackberry.inputmethod.core.settings.customsymbolpage.CustomSymbolPageFragment
    /* JADX INFO: renamed from: g */
    int mo5095g() {
        return R.id.mock_keyboard_symbols_page_pkb;
    }

    @Override // com.blackberry.inputmethod.core.settings.customsymbolpage.CustomSymbolPageFragment
    /* JADX INFO: renamed from: h */
    int mo5096h() {
        return 27;
    }

    @Override // com.blackberry.inputmethod.core.settings.customsymbolpage.CustomSymbolPageFragment
    /* JADX INFO: renamed from: a */
    String[] mo5089a(int i) {
        switch (i) {
            case 1:
                return getResources().getStringArray(R.array.pkb_page_1);
            case 2:
                return getResources().getStringArray(R.array.pkb_page_2);
            default:
                return new String[0];
        }
    }

    @Override // com.blackberry.inputmethod.core.settings.customsymbolpage.CustomSymbolPageFragment
    /* JADX INFO: renamed from: f */
    String[] mo5094f() {
        return getResources().getStringArray(R.array.pkb_umlaut_layout);
    }
}
