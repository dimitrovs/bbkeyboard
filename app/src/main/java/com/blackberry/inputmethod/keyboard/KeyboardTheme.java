package com.blackberry.inputmethod.keyboard;

import android.content.SharedPreferences;
import android.util.Log;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import com.blackberry.inputmethod.compat.BuildCompatUtils;
import com.blackberry.keyboard.R;
import java.util.Arrays;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.j */
/* JADX INFO: loaded from: classes.dex */
public final class KeyboardTheme implements Comparable<KeyboardTheme> {

    /* JADX INFO: renamed from: d */
    private static final String f6295d = "j";

    /* JADX INFO: renamed from: e */
    private static final KeyboardTheme[] f6296e = {new KeyboardTheme(0, "ICS", R.style.KeyboardTheme_ICS, 1), new KeyboardTheme(2, "KLP", R.style.KeyboardTheme_KLP, 14), new KeyboardTheme(3, "LXXLight", R.style.KeyboardTheme_LXX_Light, 21), new KeyboardTheme(4, "LXXDark", R.style.KeyboardTheme_LXX_Dark, 1)};

    /* JADX INFO: renamed from: a */
    public final int mThemeId;

    /* JADX INFO: renamed from: b */
    public final int mStyleId;

    /* JADX INFO: renamed from: c */
    public final String mThemeName;

    /* JADX INFO: renamed from: f */
    private final int mMinApiVersion;

    @UsedForTesting
    static String getPreferenceKey(int i) {
        return i <= 19 ? "pref_keyboard_layout_20110916" : "pref_keyboard_theme_20140509";
    }

    static {
        Arrays.sort(f6296e);
    }

    private KeyboardTheme(int i, String str, int i2, int i3) {
        this.mThemeId = i;
        this.mThemeName = str;
        this.mStyleId = i2;
        this.mMinApiVersion = i3;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a */
    public int compareTo(KeyboardTheme keyboardTheme) {
        int i = this.mMinApiVersion;
        int i2 = keyboardTheme.mMinApiVersion;
        if (i > i2) {
            return -1;
        }
        return i < i2 ? 1 : 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof KeyboardTheme) && ((KeyboardTheme) obj).mThemeId == this.mThemeId;
    }

    public int hashCode() {
        return this.mThemeId;
    }

    @UsedForTesting
    static KeyboardTheme searchKeyboardThemeById(int i) {
        for (KeyboardTheme keyboardTheme : f6296e) {
            if (keyboardTheme.mThemeId == i) {
                return keyboardTheme;
            }
        }
        return null;
    }

    @UsedForTesting
    static KeyboardTheme getDefaultKeyboardTheme(SharedPreferences sharedPreferences, int i) {
        String string = sharedPreferences.getString("pref_keyboard_layout_20110916", null);
        if (string != null) {
            if (i <= 19) {
                try {
                    KeyboardTheme keyboardThemeSearchKeyboardThemeById = searchKeyboardThemeById(Integer.parseInt(string));
                    if (keyboardThemeSearchKeyboardThemeById != null) {
                        return keyboardThemeSearchKeyboardThemeById;
                    }
                    Log.w(f6295d, "Unknown keyboard theme in KLP preference: " + string);
                } catch (NumberFormatException e) {
                    Log.w(f6295d, "Illegal keyboard theme in KLP preference: " + string, e);
                }
            }
            Log.i(f6295d, "Remove KLP keyboard theme preference: " + string);
            sharedPreferences.edit().remove("pref_keyboard_layout_20110916").apply();
        }
        return searchKeyboardThemeById(2);
    }

    /* JADX INFO: renamed from: a */
    public static String getKeyboardThemeName(int i) {
        return searchKeyboardThemeById(i).mThemeName;
    }

    @UsedForTesting
    static void saveKeyboardThemeId(String str, SharedPreferences sharedPreferences, int i) {
        sharedPreferences.edit().putString(getPreferenceKey(i), str).apply();
    }

    /* JADX INFO: renamed from: a */
    public static KeyboardTheme m7466a(SharedPreferences sharedPreferences) {
        return getKeyboardTheme(sharedPreferences, BuildCompatUtils.f3154a);
    }

    @UsedForTesting
    static KeyboardTheme getKeyboardTheme(SharedPreferences sharedPreferences, int i) {
        String string = sharedPreferences.getString("pref_keyboard_theme_20140509", null);
        if (string == null) {
            return getDefaultKeyboardTheme(sharedPreferences, i);
        }
        try {
            KeyboardTheme keyboardThemeSearchKeyboardThemeById = searchKeyboardThemeById(Integer.parseInt(string));
            if (keyboardThemeSearchKeyboardThemeById != null) {
                return keyboardThemeSearchKeyboardThemeById;
            }
            Log.w(f6295d, "Unknown keyboard theme in LXX preference: " + string);
        } catch (NumberFormatException e) {
            Log.w(f6295d, "Illegal keyboard theme in LXX preference: " + string, e);
        }
        sharedPreferences.edit().remove("pref_keyboard_theme_20140509").apply();
        return getDefaultKeyboardTheme(sharedPreferences, i);
    }
}
