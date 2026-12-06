package com.blackberry.inputmethod.core;

import android.content.Context;
import android.preference.PreferenceManager;
import android.view.inputmethod.EditorInfo;

/**
 * Not in the original app. While incognito mode is on the keyboard does not learn from what is typed
 * and shows a hat-and-glasses mark behind the keys. It is on when the text field asks for it
 * (EditorInfo.IME_FLAG_NO_PERSONALIZED_LEARNING, set for example by browsers' private tabs) or when
 * the user switched it on by long-pressing the voice key in the bar above the keys.
 */
public final class IncognitoMode {
    /** Key code of the long-press action that toggles the manual switch (see KeyboardCodesSet). */
    public static final int CODE_TOGGLE = -46;

    private static final String PREF_MANUAL = "incognito_mode_manual";

    private static volatile boolean sManualOn;

    private IncognitoMode() {
    }

    /** Loads the manual switch, which is kept across restarts so it stays on until switched off. */
    public static void init(Context context) {
        sManualOn = PreferenceManager.getDefaultSharedPreferences(context).getBoolean(PREF_MANUAL, false);
    }

    public static boolean isManualOn() {
        return sManualOn;
    }

    /** Flips the manual switch and returns its new state. */
    public static boolean toggleManual(Context context) {
        boolean on = !sManualOn;
        sManualOn = on;
        PreferenceManager.getDefaultSharedPreferences(context).edit().putBoolean(PREF_MANUAL, on).apply();
        return on;
    }

    public static boolean isRequestedBy(EditorInfo editorInfo) {
        return editorInfo != null && (editorInfo.imeOptions & EditorInfo.IME_FLAG_NO_PERSONALIZED_LEARNING) != 0;
    }

    public static boolean isOn(EditorInfo editorInfo) {
        return sManualOn || isRequestedBy(editorInfo);
    }
}
