package com.blackberry.inputmethod.keyboard.internal;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.SparseIntArray;
import java.util.HashMap;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.ag */
/* JADX INFO: loaded from: classes.dex */
public final class KeyboardIconsSet {
    // Restored: compile-time constant that was inlined and stripped from the released build.
    public static final int ICON_UNDEFINED = 0;

    /* JADX INFO: renamed from: a */
    private static final String TAG = "ag";

    /* JADX INFO: renamed from: b */
    private static final SparseIntArray ATTR_ID_TO_ICON_ID = new SparseIntArray();

    /* JADX INFO: renamed from: c */
    private static final HashMap<String, Integer> sNameToIdsMap = new HashMap<>();

    /* JADX INFO: renamed from: d */
    private static final Object[] NAMES_AND_ATTR_IDS = {"undefined", 0, "shift_key", 48, "delete_key", 6, "delete_rtl_key", 7, "settings_key", 47, "space_key", 56, "enter_key", 18, "pkb_enter_key", 43, "go_key", 22, "search_key", 45, "send_key", 46, "next_key", 33, "done_key", 10, "previous_key", 44, "tab_key", 58, "shortcut_key", 50, "space_key_for_number_layout", 57, "shift_key_shifted", 49, "shortcut_key_disabled", 51, "language_switch_key", 32, "language_quick_switch_key", 31, "zwnj_key", 66, "zwj_key", 65, "emoji_action_key", 11, "emoji_normal_key", 17, "diacritic_up_key", 9, "diacritic_down_key", 8, "voice_input_small_key", 64, "show_input_menu_key", 52, "show_keyboard_key", 54, "show_keyboard_settings_key", 55, "show_keyboard_active_key", 53, "emoji_key", 15, "emoji_active_key", 12, "emoji_key_disabled", 16, "paste_key", 41, "paste_active_key", 38, "paste_key_disabled", 42, "fcc_key", 20, "fcc_key_disabled", 21, "fcc_active_key", 19, "input_settings_key", 29, "input_settings_key_disabled", 30, "voice_input_key", 62, "voice_active_key", 59, "voice_input_key_disabled", 63, "hide_input_menu_big_key", 23, "emoji_big_key", 13, "emoji_big_key_disabled", 14, "paste_big_key", 39, "paste_big_key_disabled", 40, "input_settings_big_key", 27, "input_settings_big_key_disabled", 28, "voice_input_big_key", 60, "voice_input_big_key_disabled", 61, "arrow_left_key", 2, "arrow_right_key", 3, "arrow_up_key", 4, "arrow_down_key", 1, "password_keeper_toggle_key", 37, "password_keeper_toggle_big_key", 36, "password_keeper_toggle_inactive_key", 35, "password_keeper_toggle_active_key", 34, "hide_keyboard_big_key", 25, "dedicated_show_ib_key", 5};

    /* JADX INFO: renamed from: e */
    private static int NUM_ICONS = NAMES_AND_ATTR_IDS.length / 2;

    /* JADX INFO: renamed from: f */
    private static final String[] ICON_NAMES = new String[NUM_ICONS];

    /* JADX INFO: renamed from: g */
    private final Drawable[] mIcons;

    /* JADX INFO: renamed from: h */
    private final int[] mIconResourceIds;

    public KeyboardIconsSet() {
        int i = NUM_ICONS;
        this.mIcons = new Drawable[i];
        this.mIconResourceIds = new int[i];
    }

    static {
        int iconId = 0;
        for (int i = 0; i < NAMES_AND_ATTR_IDS.length; i += 2) {
            String str = (String) NAMES_AND_ATTR_IDS[i];
            Integer num = (Integer) NAMES_AND_ATTR_IDS[i + 1];
            if (num.intValue() != 0) {
                ATTR_ID_TO_ICON_ID.put(num.intValue(), iconId);
            }
            sNameToIdsMap.put(str, Integer.valueOf(iconId));
            ICON_NAMES[iconId] = str;
            iconId++;
        }
    }

    /* JADX INFO: renamed from: a */
    public void loadIcons(TypedArray typedArray) {
        int size = ATTR_ID_TO_ICON_ID.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = ATTR_ID_TO_ICON_ID.keyAt(i);
            try {
                Drawable drawable = typedArray.getDrawable(iKeyAt);
                setDefaultBounds(drawable);
                Integer numValueOf = Integer.valueOf(ATTR_ID_TO_ICON_ID.get(iKeyAt));
                this.mIcons[numValueOf.intValue()] = drawable;
                this.mIconResourceIds[numValueOf.intValue()] = typedArray.getResourceId(iKeyAt, 0);
            } catch (Resources.NotFoundException unused) {
                Log.w(TAG, "Drawable resource for icon #" + typedArray.getResources().getResourceEntryName(iKeyAt) + " not found");
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private static boolean isValidIconId(int i) {
        return i >= 0 && i < ICON_NAMES.length;
    }

    /* JADX INFO: renamed from: a */
    public static String getIconName(int i) {
        if (isValidIconId(i)) {
            return ICON_NAMES[i];
        }
        return "unknown<" + i + ">";
    }

    /* JADX INFO: renamed from: a */
    public static int getIconId(String str) {
        Integer num = sNameToIdsMap.get(str);
        if (num != null) {
            return num.intValue();
        }
        throw new RuntimeException("unknown icon name: " + str);
    }

    /* JADX INFO: renamed from: b */
    public int getIconResourceId(String str) {
        int iconId = getIconId(str);
        if (isValidIconId(iconId)) {
            return this.mIconResourceIds[iconId];
        }
        throw new RuntimeException("unknown icon name: " + str);
    }

    /* JADX INFO: renamed from: b */
    public Drawable getIconDrawable(int i) {
        if (isValidIconId(i)) {
            return this.mIcons[i];
        }
        throw new RuntimeException("unknown icon id: " + getIconName(i));
    }

    /* JADX INFO: renamed from: a */
    private static void setDefaultBounds(Drawable drawable) {
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        }
    }
}
