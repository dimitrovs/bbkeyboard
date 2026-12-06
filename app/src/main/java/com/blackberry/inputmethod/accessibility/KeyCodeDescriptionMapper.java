package com.blackberry.inputmethod.accessibility;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseIntArray;
import com.blackberry.inputmethod.core.utils.C0860aa;
import com.blackberry.inputmethod.core.utils.StringUtils;
import com.blackberry.inputmethod.keyboard.Key;
import com.blackberry.inputmethod.keyboard.Keyboard;
import com.blackberry.inputmethod.keyboard.KeyboardId;
import com.blackberry.inputmethod.keyboard.autofillintegration.AutoFillIntegrator;
import com.blackberry.keyboard.R;
import java.util.Locale;

/* JADX INFO: renamed from: com.blackberry.inputmethod.a.e */
/* JADX INFO: loaded from: classes.dex */
final class KeyCodeDescriptionMapper {

    /* JADX INFO: renamed from: a */
    private static final String TAG = "e";

    /* JADX INFO: renamed from: b */
    private static final KeyCodeDescriptionMapper sInstance = new KeyCodeDescriptionMapper();

    /* JADX INFO: renamed from: c */
    private final SparseIntArray mKeyCodeMap = new SparseIntArray();

    /* JADX INFO: renamed from: a */
    public static KeyCodeDescriptionMapper getInstance() {
        return sInstance;
    }

    private KeyCodeDescriptionMapper() {
        this.mKeyCodeMap.put(32, R.string.spoken_description_space);
        this.mKeyCodeMap.put(-5, R.string.spoken_description_delete);
        this.mKeyCodeMap.put(10, R.string.spoken_description_return);
        this.mKeyCodeMap.put(-6, R.string.spoken_description_settings);
        this.mKeyCodeMap.put(-1, R.string.spoken_description_shift);
        this.mKeyCodeMap.put(-7, R.string.spoken_description_mic);
        this.mKeyCodeMap.put(-3, R.string.spoken_description_to_symbol);
        this.mKeyCodeMap.put(9, R.string.spoken_description_tab);
        this.mKeyCodeMap.put(-10, R.string.spoken_description_language_switch);
        this.mKeyCodeMap.put(-8, R.string.spoken_description_action_next);
        this.mKeyCodeMap.put(-9, R.string.spoken_description_action_previous);
        this.mKeyCodeMap.put(-26, R.string.spoken_description_settings);
        this.mKeyCodeMap.put(-27, R.string.spoken_description_mic);
        this.mKeyCodeMap.put(-11, R.string.spoken_description_emoji);
        this.mKeyCodeMap.put(-42, R.string.spoken_description_fcc);
        this.mKeyCodeMap.put(-25, R.string.spoken_description_clipboard);
        this.mKeyCodeMap.put(-30, R.string.spoken_description_arrow_left);
        this.mKeyCodeMap.put(-31, R.string.spoken_description_arrow_right);
        this.mKeyCodeMap.put(-32, R.string.spoken_description_arrow_up);
        this.mKeyCodeMap.put(-33, R.string.spoken_description_arrow_down);
        this.mKeyCodeMap.put(-36, R.string.spoken_description_password_keeper_add_key);
        this.mKeyCodeMap.put(-44, R.string.spoken_description_password_keeper_uim_hide);
        this.mKeyCodeMap.put(73, R.string.spoken_letter_0049);
        this.mKeyCodeMap.put(304, R.string.spoken_letter_0130);
    }

    /* JADX INFO: renamed from: a */
    public String getDescriptionForKey(Context context, Keyboard keyboard, Key key, boolean z) {
        int iM6232c = key.m6232c();
        switch (iM6232c) {
            case -44:
                return m3768d(context);
            case -38:
                return m3765c(context);
            case -37:
                return m3759a(context);
            case -35:
                return m3762b(context);
            case -24:
                return context.getString(R.string.spoken_description_hide);
            case -21:
                return null;
            case -15:
                return m3767c(context, keyboard);
            case -4:
                return key.m6198T();
            case -3:
                return m3760a(context, keyboard);
            case -1:
                return m3764b(context, keyboard);
            case 10:
                return getDescriptionForActionKey(context, keyboard, key);
            default:
                boolean z2 = Character.isDefined(iM6232c) && !Character.isISOControl(iM6232c);
                if (z && z2) {
                    return context.getString(R.string.spoken_description_dot);
                }
                String strM3770a = m3770a(context, iM6232c);
                if (strM3770a != null) {
                    return strM3770a;
                }
                if (!TextUtils.isEmpty(key.m6239e())) {
                    return key.m6239e();
                }
                return context.getString(R.string.spoken_description_unknown);
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m3760a(Context context, Keyboard keyboard) {
        int i = keyboard.mId.mElementId;
        int i2 = R.string.spoken_description_to_symbol;
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 9:
                break;
            case 5:
            case 6:
            case 7:
                i2 = R.string.spoken_description_to_alpha;
                break;
            case 8:
            default:
                Log.e(TAG, "Default missing description for keyboard element ID:" + i);
                i2 = R.string.spoken_description_keyboard;
                break;
            case 10:
                i2 = R.string.spoken_description_to_numeric;
                break;
        }
        return context.getString(i2);
    }

    /* JADX INFO: renamed from: b */
    private static String m3764b(Context context, Keyboard keyboard) {
        int i;
        switch (keyboard.mId.mElementId) {
            case 1:
            case 2:
                i = R.string.spoken_description_shift_shifted;
                break;
            case 3:
            case 4:
                i = R.string.spoken_description_caps_lock;
                break;
            default:
                i = R.string.spoken_description_shift;
                break;
        }
        return context.getString(i);
    }

    /* JADX INFO: renamed from: c */
    private static String m3767c(Context context, Keyboard keyboard) {
        KeyboardId keyboardId = keyboard.mId;
        int i = keyboardId.mElementId;
        int i2 = R.string.spoken_description_symbols_shift_shifted;
        switch (i) {
            case 6:
                if (C0860aa.m5511b(keyboardId.mLocale)) {
                    i2 = R.string.spoken_description_symbols_shift;
                }
                break;
            case 7:
                break;
            default:
                i2 = R.string.spoken_description_symbols_shift;
                break;
        }
        return context.getString(i2);
    }

    /* JADX INFO: renamed from: a */
    private static String getDescriptionForActionKey(Context context, Keyboard keyboard, Key key) {
        int i;
        int iImeAction = keyboard.mId.imeAction();
        if (!TextUtils.isEmpty(key.m6239e())) {
            return key.m6239e().trim();
        }
        switch (iImeAction) {
            case 2:
                i = R.string.label_go_key;
                break;
            case 3:
                i = R.string.spoken_description_search;
                break;
            case 4:
                i = R.string.label_send_key;
                break;
            case 5:
                i = R.string.label_next_key;
                break;
            case 6:
                i = R.string.label_done_key;
                break;
            case 7:
                i = R.string.label_previous_key;
                break;
            default:
                i = R.string.spoken_description_return;
                break;
        }
        return context.getString(i);
    }

    /* JADX INFO: renamed from: a */
    public String m3770a(Context context, int i) {
        int iIndexOfKey = this.mKeyCodeMap.indexOfKey(i);
        if (iIndexOfKey >= 0) {
            return context.getString(this.mKeyCodeMap.valueAt(iIndexOfKey));
        }
        String strM3763b = m3763b(context, i);
        if (strM3763b != null) {
            return strM3763b;
        }
        String strM3766c = m3766c(context, i);
        if (strM3766c != null) {
            return strM3766c;
        }
        String strM3769d = m3769d(context, i);
        if (strM3769d != null) {
            return strM3769d;
        }
        if (!Character.isDefined(i) || Character.isISOControl(i)) {
            return null;
        }
        return StringUtils.newSingleCodePointString(i);
    }

    /* JADX INFO: renamed from: b */
    private String m3763b(Context context, int i) {
        int spokenDescriptionId;
        boolean zIsUpperCase = Character.isUpperCase(i);
        if (zIsUpperCase) {
            i = Character.toLowerCase(i);
        }
        int iIndexOfKey = this.mKeyCodeMap.indexOfKey(i);
        if (iIndexOfKey >= 0) {
            spokenDescriptionId = this.mKeyCodeMap.valueAt(iIndexOfKey);
        } else {
            spokenDescriptionId = getSpokenDescriptionId(context, i, "spoken_accented_letter_%04X");
        }
        if (spokenDescriptionId == 0) {
            return null;
        }
        String string = context.getString(spokenDescriptionId);
        return zIsUpperCase ? context.getString(R.string.spoken_description_upper_case, string) : string;
    }

    /* JADX INFO: renamed from: c */
    private String m3766c(Context context, int i) {
        int spokenDescriptionId = getSpokenDescriptionId(context, i, "spoken_symbol_%04X");
        if (spokenDescriptionId == 0) {
            return null;
        }
        String string = context.getString(spokenDescriptionId);
        return !TextUtils.isEmpty(string) ? string : context.getString(R.string.spoken_symbol_unknown);
    }

    /* JADX INFO: renamed from: d */
    private String m3769d(Context context, int i) {
        int spokenDescriptionId = getSpokenDescriptionId(context, i, "spoken_emoji_%04X");
        if (spokenDescriptionId == 0) {
            return null;
        }
        String string = context.getString(spokenDescriptionId);
        return !TextUtils.isEmpty(string) ? string : context.getString(R.string.spoken_emoji_unknown);
    }

    /* JADX INFO: renamed from: a */
    private int getSpokenDescriptionId(Context context, int i, String str) {
        String str2 = String.format(Locale.ROOT, str, Integer.valueOf(i));
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier(str2, "string", resources.getResourcePackageName(R.string.spoken_description_unknown));
        if (identifier != 0) {
            this.mKeyCodeMap.append(i, identifier);
        }
        return identifier;
    }

    /* JADX INFO: renamed from: a */
    private String m3759a(Context context) {
        return context.getString(AutoFillIntegrator.m6423a(context).m6442n() ? R.string.spoken_description_password_keeper_uim_hide : R.string.spoken_description_password_keeper_uim_show);
    }

    /* JADX INFO: renamed from: b */
    private String m3762b(Context context) {
        String strM6447s = AutoFillIntegrator.m6423a(context).m6447s();
        return (strM6447s == null || strM6447s.length() == 0) ? context.getString(R.string.spoken_description_password_keeper_fill_key_without_record) : String.format(context.getString(R.string.spoken_description_password_keeper_fill_key_with_record), strM6447s);
    }

    /* JADX INFO: renamed from: c */
    private String m3765c(Context context) {
        return context.getString(AutoFillIntegrator.m6423a(context).m6443o() ? R.string.spoken_description_password_keeper_lock_key_locked : R.string.spoken_description_password_keeper_lock_key_unlocked);
    }

    /* JADX INFO: renamed from: d */
    private String m3768d(Context context) {
        return context.getString(R.string.spoken_description_password_keeper_uim_hide);
    }
}
