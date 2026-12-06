package com.blackberry.inputmethod.core.userdictionary;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import com.blackberry.inputmethod.p051b.C0624a;
import com.blackberry.keyboard.R;
import java.util.Locale;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.userdictionary.c */
/* JADX INFO: loaded from: classes.dex */
public class UserDictionaryAddWordContents {

    /* JADX INFO: renamed from: a */
    private final int mMode;

    /* JADX INFO: renamed from: b */
    private final EditText mWordEditText;

    /* JADX INFO: renamed from: c */
    private final EditText mShortcutEditText;

    /* JADX INFO: renamed from: d */
    private final CheckBox mCheckboxUseFixedCase;

    /* JADX INFO: renamed from: e */
    private final Context f4426e;

    /* JADX INFO: renamed from: f */
    private final C0624a f4427f;

    /* JADX INFO: renamed from: g */
    private String mLocale;

    /* JADX INFO: renamed from: h */
    private String mOldWord;

    /* JADX INFO: renamed from: i */
    private String mOldShortcut;

    /* JADX INFO: renamed from: j */
    private final String mSavedWord;

    /* JADX INFO: renamed from: k */
    private final String mSavedShortcut;

    /* JADX INFO: renamed from: l */
    private boolean f4433l;

    UserDictionaryAddWordContents(View view, Bundle bundle, Context context) {
        EditText editText;
        this.f4426e = context;
        this.mWordEditText = (EditText) view.findViewById(R.id.user_dictionary_add_word_text);
        this.mShortcutEditText = (EditText) view.findViewById(R.id.user_dictionary_add_shortcut);
        this.mCheckboxUseFixedCase = (CheckBox) view.findViewById(R.id.checkbox_use_fixed_case);
        this.mCheckboxUseFixedCase.setChecked(bundle.getBoolean("fixedCase"));
        this.f4433l = bundle.getBoolean("isWordSubstitution");
        TextView textView = (TextView) view.findViewById(R.id.user_dict_settings_word_substitution_explain);
        if (!m5444a()) {
            this.mShortcutEditText.setVisibility(8);
            view.findViewById(R.id.user_dictionary_add_shortcut_label).setVisibility(8);
            this.mCheckboxUseFixedCase.setVisibility(8);
            textView.setVisibility(8);
        }
        String string = bundle.getString("word");
        if (string != null) {
            this.mWordEditText.setText(string);
            EditText editText2 = this.mWordEditText;
            editText2.setSelection(editText2.getText().length());
        }
        if (m5444a()) {
            String string2 = bundle.getString("shortcut");
            if (string2 != null && (editText = this.mShortcutEditText) != null) {
                editText.setText(string2);
            }
            this.mSavedShortcut = bundle.getString("shortcut");
        } else {
            this.mSavedShortcut = null;
        }
        this.mMode = bundle.getInt("mode");
        this.mSavedWord = bundle.getString("word");
        updateLocale(bundle.getString("locale"));
        if (this.mMode == 1) {
            this.mCheckboxUseFixedCase.setChecked(true);
        }
        m5435a(view);
        this.f4427f = C0624a.m3831b();
    }

    UserDictionaryAddWordContents(View view, UserDictionaryAddWordContents userDictionaryAddWordContents, Context context) {
        this.mWordEditText = (EditText) view.findViewById(R.id.user_dictionary_add_word_text);
        this.mShortcutEditText = (EditText) view.findViewById(R.id.user_dictionary_add_shortcut);
        this.mMode = userDictionaryAddWordContents.mMode;
        this.mSavedWord = userDictionaryAddWordContents.mOldWord;
        this.mSavedShortcut = userDictionaryAddWordContents.mOldShortcut;
        this.mLocale = userDictionaryAddWordContents.mLocale;
        this.f4426e = context;
        this.f4433l = userDictionaryAddWordContents.m5444a();
        this.mCheckboxUseFixedCase = (CheckBox) view.findViewById(R.id.checkbox_use_fixed_case);
        this.mCheckboxUseFixedCase.setChecked(this.mMode != 1 ? userDictionaryAddWordContents.mCheckboxUseFixedCase.isChecked() : true);
        m5435a(view);
        this.f4427f = C0624a.m3831b();
    }

    /* JADX INFO: renamed from: a */
    void updateLocale(String str) {
        if (str == null) {
            str = Locale.getDefault().toString();
        }
        this.mLocale = str;
    }

    /* JADX INFO: renamed from: a */
    public boolean m5444a() {
        return this.f4433l;
    }

    /* JADX INFO: renamed from: b */
    void m5445b() {
        if (this.mMode != 0 || TextUtils.isEmpty(this.mSavedWord)) {
            return;
        }
        m5437a(this.mSavedShortcut, this.mSavedWord);
    }

    /* JADX INFO: renamed from: c */
    int m5446c() {
        EditText editText;
        boolean z = this.mMode == 0 && !TextUtils.isEmpty(this.mSavedWord);
        String string = this.mWordEditText.getText().toString();
        String str = null;
        if (m5444a() && (editText = this.mShortcutEditText) != null) {
            String string2 = editText.getText().toString();
            if (!TextUtils.isEmpty(string2)) {
                str = string2;
            }
        }
        if (TextUtils.isEmpty(string)) {
            return 1;
        }
        if (TextUtils.isEmpty(str) && this.f4433l) {
            return 1;
        }
        this.mOldWord = string;
        this.mOldShortcut = str;
        if (z) {
            if (!m5438a(this.mSavedShortcut, this.mSavedWord, string, str)) {
                return 2;
            }
        } else if (!m5440b(string, str)) {
            return 2;
        }
        this.f4427f.m3862g();
        return 0;
    }

    /* JADX INFO: renamed from: a */
    private void m5437a(String str, String str2) {
        this.f4427f.m3850a(str, str2);
    }

    /* JADX INFO: renamed from: a */
    private boolean m5438a(String str, String str2, String str3, String str4) {
        return this.f4427f.m3853a(str2, str, str3, str4, this.mLocale, this.mCheckboxUseFixedCase.isChecked());
    }

    /* JADX INFO: renamed from: b */
    private boolean m5440b(String str, String str2) {
        return this.f4427f.m3854a(str, str2, this.mLocale, this.mCheckboxUseFixedCase.isChecked());
    }

    /* JADX INFO: renamed from: a */
    private void m5435a(View view) {
        m5436a(view, this.mWordEditText, this.f4426e.getString(R.string.user_dict_settings_input_validation_empty_error), this.mShortcutEditText, this.f4426e.getString(R.string.user_dict_settings_shortcut_validation_empty_error), this.f4426e.getString(R.string.user_dict_settings_word_sub_error_duplicate_key), this.f4426e.getString(R.string.user_dict_settings_word_sub_shortcut_error_contains_space));
    }

    /* JADX INFO: renamed from: a */
    private void m5436a(final View view, final EditText editText, final String str, final EditText editText2, final String str2, final String str3, final String str4) {
        TextWatcher textWatcher = new TextWatcher() { // from class: com.blackberry.inputmethod.core.userdictionary.c.1

            /* JADX INFO: renamed from: i */
            private final View f4442i;

            /* JADX INFO: renamed from: j */
            private boolean f4443j = false;

            /* JADX INFO: renamed from: k */
            private boolean f4444k;

            /* JADX INFO: renamed from: l */
            private boolean f4445l;

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            {
                EditText editText3;
                this.f4442i = view;
                boolean z = false;
                this.f4444k = editText.getText().length() == 0;
                if (editText.getText().length() == 0 && ((editText3 = editText2) == null || editText3.getText().length() == 0)) {
                    z = true;
                }
                this.f4445l = z;
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                m5448a(editText, str, editText2, str2, str3, str4);
            }

            /* JADX INFO: renamed from: a */
            private void m5448a(EditText editText3, String str5, EditText editText4, String str6, String str7, String str8) {
                C0624a c0624a = UserDictionaryAddWordContents.this.f4427f;
                if (editText4 != null) {
                    Editable text = editText4.getText();
                    if (text.length() < 1) {
                        editText4.setError(str6);
                    } else {
                        String string = text.toString();
                        if (c0624a.m3860e() != null && !string.equalsIgnoreCase(UserDictionaryAddWordContents.this.mSavedShortcut) && c0624a.m3860e().containsKey(string)) {
                            editText4.setError(str7);
                        } else if (string.contains(" ")) {
                            editText4.setError(str8);
                        } else {
                            editText4.setError(null);
                        }
                    }
                }
                if (editText3 != null) {
                    if (editText3.getText().length() < 1) {
                        if ((UserDictionaryAddWordContents.this.mSavedWord == null && !this.f4445l) || UserDictionaryAddWordContents.this.mSavedWord != null) {
                            editText3.setError(str5);
                        }
                        this.f4444k = true;
                        return;
                    }
                    if (UserDictionaryAddWordContents.this.f4433l) {
                        this.f4445l = false;
                        String string2 = editText3.getText().toString();
                        String lowerCase = string2.toLowerCase();
                        if (editText3.getText().length() >= 1 && !lowerCase.equals(string2) && ((this.f4444k || UserDictionaryAddWordContents.this.mSavedWord == null || UserDictionaryAddWordContents.this.mSavedWord.toLowerCase().equals(UserDictionaryAddWordContents.this.mSavedWord)) && !this.f4443j)) {
                            ((CheckBox) this.f4442i.findViewById(R.id.checkbox_use_fixed_case)).setChecked(true);
                            this.f4443j = true;
                        }
                        editText3.setError(null);
                    }
                }
            }
        };
        editText.addTextChangedListener(textWatcher);
        editText2.addTextChangedListener(textWatcher);
    }

    /* JADX INFO: renamed from: d */
    public String getCurrentUserDictionaryLocale() {
        return this.mLocale;
    }
}
