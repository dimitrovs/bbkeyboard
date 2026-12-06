package com.blackberry.inputmethod.core.settings;

import com.blackberry.inputmethod.llama.LlamaModel;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.preference.PreferenceManager;
import android.util.Log;
import com.blackberry.inputmethod.compat.BuildCompatUtils;
import com.blackberry.inputmethod.core.AudioAndHapticFeedbackManager;
import com.blackberry.inputmethod.core.InputAttributes;
import com.blackberry.inputmethod.core.RichInputMethodManager;
import com.blackberry.inputmethod.core.utils.C0859a;
import com.blackberry.inputmethod.core.utils.C0863ad;
import com.blackberry.inputmethod.core.utils.C0900t;
import com.blackberry.inputmethod.core.utils.ResourceUtils;
import com.blackberry.inputmethod.core.utils.RunInLocale;
import com.blackberry.keyboard.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.settings.c */
/* JADX INFO: loaded from: classes.dex */
public final class Settings implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: a */
    public static final boolean SHOW_MULTILINGUAL_SETTINGS;

    /* JADX INFO: renamed from: b */
    public static final boolean ENABLE_SHOW_LANGUAGE_SWITCH_KEY_SETTINGS;

    /* JADX INFO: renamed from: c */
    public static final boolean HAS_UI_TO_ACCEPT_TYPED_WORD;

    /* JADX INFO: renamed from: d */
    private static final String f3924d = "c";

    /* JADX INFO: renamed from: k */
    private static final Settings sInstance;

    /* JADX INFO: renamed from: l */
    private static Boolean f3926l;

    /* JADX INFO: renamed from: m */
    private static final String f3927m;

    /* JADX INFO: renamed from: e */
    private Context mContext;

    /* JADX INFO: renamed from: f */
    private Resources mRes;

    /* JADX INFO: renamed from: g */
    private SharedPreferences mPrefs;

    /* JADX INFO: renamed from: h */
    private SettingsValues mSettingsValues;

    /* JADX INFO: renamed from: i */
    private ArrayList<a> f3932i;

    /* JADX INFO: renamed from: j */
    private final ReentrantLock mSettingsValuesLock = new ReentrantLock();

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.settings.c$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo4062a(SettingsValues settingsValues);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4986a(int i, Resources resources) {
        return i != 0;
    }

    static {
        SHOW_MULTILINGUAL_SETTINGS = BuildCompatUtils.f3154a <= 19;
        ENABLE_SHOW_LANGUAGE_SWITCH_KEY_SETTINGS = BuildCompatUtils.f3154a <= 19;
        HAS_UI_TO_ACCEPT_TYPED_WORD = BuildCompatUtils.f3154a >= 21;
        sInstance = new Settings();
        f3927m = Integer.toString(-1);
    }

    /* JADX INFO: renamed from: a */
    public static Settings getInstance() {
        return sInstance;
    }

    /* JADX INFO: renamed from: a */
    public static void init(Context context) {
        sInstance.onCreate(context);
    }

    private Settings() {
    }

    /* JADX INFO: renamed from: b */
    private void onCreate(Context context) {
        this.mContext = context;
        this.mRes = context.getResources();
        this.f3932i = new ArrayList<>();
        this.mPrefs = PreferenceManager.getDefaultSharedPreferences(context);
        this.mPrefs.registerOnSharedPreferenceChangeListener(this);
        m5012e();
    }

    /* JADX INFO: renamed from: b */
    public void m5048b() {
        this.mPrefs.unregisterOnSharedPreferenceChangeListener(this);
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        this.mSettingsValuesLock.lock();
        try {
            if (this.mSettingsValues == null) {
                Log.w(f3924d, "onSharedPreferenceChanged called before loadSettings.");
                return;
            }
            loadSettings(this.mContext, this.mSettingsValues.mLocale, this.mSettingsValues.f4041D);
            Iterator<a> it = this.f3932i.iterator();
            while (it.hasNext()) {
                it.next().mo4062a(getCurrent());
            }
        } finally {
            this.mSettingsValuesLock.unlock();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m5047a(a aVar) {
        this.mSettingsValuesLock.lock();
        try {
            this.f3932i.add(aVar);
        } finally {
            this.mSettingsValuesLock.unlock();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m5049b(a aVar) {
        this.mSettingsValuesLock.lock();
        try {
            this.f3932i.remove(aVar);
        } finally {
            this.mSettingsValuesLock.unlock();
        }
    }

    /* JADX INFO: renamed from: a */
    public void loadSettings(final Context context, Locale locale, final InputAttributes inputAttributes) {
        this.mSettingsValuesLock.lock();
        this.mContext = context;
        try {
            final SharedPreferences sharedPreferences = this.mPrefs;
            this.mSettingsValues = new RunInLocale<SettingsValues>() { // from class: com.blackberry.inputmethod.core.settings.c.1
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.blackberry.inputmethod.core.utils.RunInLocale
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public SettingsValues job(Resources resources) {
                    return new SettingsValues(context, sharedPreferences, resources, inputAttributes);
                }
            }.runInLocale(this.mRes, locale);
        } finally {
            this.mSettingsValuesLock.unlock();
        }
    }

    /* JADX INFO: renamed from: e */
    private void m5012e() {
        if (this.mPrefs.contains("pref_slideboard")) {
            this.mPrefs.edit().remove("pref_quick_phrase_one").remove("pref_quick_phrase_two").remove("pref_quick_phrase_three").remove("pref_quick_phrase_four").remove("pref_quick_phrase_1").remove("pref_quick_phrase_2").remove("pref_quick_phrase_3").remove("pref_quick_phrase_4").remove("pref_slideboard").remove("pref_slideboard_numeric_location").remove("pref_slideboard_quick_phrases_location").apply();
        }
    }

    /* JADX INFO: renamed from: c */
    public SettingsValues getCurrent() {
        return this.mSettingsValues;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4989a(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getBoolean("sound_on", resources.getBoolean(R.bool.config_default_sound_enabled));
    }

    /* JADX INFO: renamed from: b */
    public static boolean m4999b(SharedPreferences sharedPreferences, Resources resources) {
        return AudioAndHapticFeedbackManager.getInstance().m4237b() && sharedPreferences.getBoolean("vibrate_on", resources.getBoolean(R.bool.config_default_vibration_enabled));
    }

    /* JADX INFO: renamed from: c */
    public static boolean m5004c(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getBoolean("pref_key_block_potentially_offensive", resources.getBoolean(R.bool.config_block_potentially_offensive));
    }

    /* JADX INFO: renamed from: d */
    public static boolean m5009d(SharedPreferences sharedPreferences, Resources resources) {
        // Not in the original app: the language model engine cannot read swipes.
        if (LlamaModel.isLlamaSelected(sharedPreferences)) {
            return false;
        }
        return sharedPreferences.getBoolean("type_by_swiping_vkb", resources.getBoolean(R.bool.config_vkb_type_by_swiping_enabled_by_build_config));
    }

    /* JADX INFO: renamed from: e */
    public static boolean m5014e(SharedPreferences sharedPreferences, Resources resources) {
        if (LlamaModel.isLlamaSelected(sharedPreferences)) {
            return false;
        }
        return sharedPreferences.getBoolean("type_by_swiping_ckb", resources.getBoolean(R.bool.config_ckb_type_by_swiping_enabled_by_build_config));
    }

    /* JADX INFO: renamed from: f */
    public static boolean m5017f(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getBoolean("swipe_gesture_vkb", resources.getBoolean(R.bool.config_vkb_swipe_gestures_enabled_by_build_config));
    }

    /* JADX INFO: renamed from: g */
    public static boolean m5019g(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getBoolean("swipe_gesture_ckb", resources.getBoolean(R.bool.config_ckb_swipe_gestures_enabled_by_build_config));
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4991a(Resources resources) {
        return resources.getBoolean(R.bool.config_enable_show_key_preview_popup_option);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m5021h(SharedPreferences sharedPreferences, Resources resources) {
        boolean z = resources.getBoolean(R.bool.config_default_key_preview_popup);
        return !m4991a(resources) ? z : sharedPreferences.getBoolean("popup_on", z);
    }

    /* JADX INFO: renamed from: i */
    public static int m5022i(SharedPreferences sharedPreferences, Resources resources) {
        return Integer.parseInt(sharedPreferences.getString("pref_key_preview_popup_dismiss_delay", Integer.toString(resources.getInteger(R.integer.config_key_preview_linger_timeout))));
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4988a(SharedPreferences sharedPreferences) {
        if (sharedPreferences.contains("pref_suppress_language_switch_key")) {
            boolean z = sharedPreferences.getBoolean("pref_suppress_language_switch_key", false);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.remove("pref_suppress_language_switch_key");
            editorEdit.putBoolean("pref_show_language_switch_key", !z);
            editorEdit.apply();
        }
        return sharedPreferences.getBoolean("pref_show_language_switch_key", true);
    }

    /* JADX INFO: renamed from: j */
    public static String m5024j(SharedPreferences sharedPreferences, Resources resources) {
        String strM5503a = C0859a.m5503a(resources.getStringArray(R.array.predefined_subtypes));
        if (C0863ad.m5540a()) {
            String strM5503a2 = C0859a.m5503a(resources.getStringArray(R.array.predefined_builtin_keyboard_subtypes));
            StringBuilder sb = new StringBuilder(strM5503a);
            if (!strM5503a.isEmpty()) {
                sb.append(';');
            }
            sb.append(strM5503a2);
            strM5503a = sb.toString();
        }
        return sharedPreferences.getString("custom_input_styles", strM5503a);
    }

    /* JADX INFO: renamed from: a */
    public static void m4981a(SharedPreferences sharedPreferences, int i) {
        sharedPreferences.edit().putInt("cangjie_mode", i).apply();
    }

    /* JADX INFO: renamed from: k */
    public static int m5026k(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getInt("cangjie_mode", 1);
    }

    /* JADX INFO: renamed from: l */
    public static float m5028l(SharedPreferences sharedPreferences, Resources resources) {
        float f = sharedPreferences.getFloat("pref_keypress_sound_volume", -1.0f);
        return f != -1.0f ? f : readDefaultKeypressSoundVolume(resources);
    }

    /* JADX INFO: renamed from: b */
    public static float readDefaultKeypressSoundVolume(Resources resources) {
        return Float.parseFloat(ResourceUtils.getDeviceOverrideValue(resources, R.array.keypress_volumes, Float.toString(resources.getFraction(R.fraction.config_default_keypress_sound_volume, 1, 1))));
    }

    /* JADX INFO: renamed from: a */
    public static int m4976a(SharedPreferences sharedPreferences, Resources resources, String str, int i) {
        int i2 = sharedPreferences.getInt(str, -1);
        return i2 != -1 ? i2 : m4978a(resources, i);
    }

    /* JADX INFO: renamed from: a */
    public static int m4978a(Resources resources, int i) {
        return resources.getInteger(i);
    }

    /* JADX INFO: renamed from: m */
    public static int m5031m(SharedPreferences sharedPreferences, Resources resources) {
        int i = sharedPreferences.getInt("pref_vibration_duration_settings", -1);
        return i != -1 ? i : m5002c(resources);
    }

    /* JADX INFO: renamed from: c */
    public static int m5002c(Resources resources) {
        return Integer.parseInt(ResourceUtils.getDeviceOverrideValue(resources, R.array.keypress_vibration_durations, f3927m));
    }

    /* JADX INFO: renamed from: a */
    public static int readKeyPreviewAnimationDuration(SharedPreferences sharedPreferences, String str, int i) {
        int i2 = sharedPreferences.getInt(str, -1);
        return i2 != -1 ? i2 : i;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m5010d(Resources resources) {
        return resources.getBoolean(R.bool.config_use_fullscreen_mode);
    }

    /* JADX INFO: renamed from: a */
    public static boolean readHasHardwareKeyboard(Configuration configuration) {
        return (configuration.keyboard == 1 || configuration.hardKeyboardHidden == 2) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4987a(Context context, SharedPreferences sharedPreferences) {
        boolean z = false;
        if ((m5015f() || "alpha".equals("production")) && android.provider.Settings.Global.getInt(context.getContentResolver(), "development_settings_enabled", 0) != 0) {
            z = true;
        }
        return sharedPreferences.getBoolean("pref_key_is_internal", z);
    }

    /* JADX INFO: renamed from: f */
    private static synchronized boolean m5015f() {
        if (f3926l != null) {
            return f3926l.booleanValue();
        }
        // BlackBerry's diagnostics service, which the original app asked here, was removed.
        f3926l = Boolean.FALSE;
        return f3926l.booleanValue();
    }

    /* JADX INFO: renamed from: a */
    public static void m4982a(SharedPreferences sharedPreferences, String str) {
        sharedPreferences.edit().putString("emoji_recent_keys", str).apply();
    }

    /* JADX INFO: renamed from: b */
    public static String m4994b(SharedPreferences sharedPreferences) {
        return sharedPreferences.getString("emoji_recent_keys", "");
    }

    /* JADX INFO: renamed from: b */
    public static void m4997b(SharedPreferences sharedPreferences, int i) {
        sharedPreferences.edit().putInt("last_shown_emoji_category_id", i).apply();
    }

    /* JADX INFO: renamed from: c */
    public static int m5001c(SharedPreferences sharedPreferences, int i) {
        return sharedPreferences.getInt("last_shown_emoji_category_id", i);
    }

    /* JADX INFO: renamed from: n */
    public static int m5032n(SharedPreferences sharedPreferences, Resources resources) {
        return Integer.parseInt(sharedPreferences.getString("control_mode", "2"));
    }

    /* JADX INFO: renamed from: o */
    public static boolean m5034o(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getBoolean("vkb_control_mode_enabled", true);
    }

    /* JADX INFO: renamed from: p */
    public static boolean m5035p(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getBoolean("pref_language_quick_switch_key", false);
    }

    /* JADX INFO: renamed from: q */
    public static boolean m5036q(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getBoolean("pref_spacebar_language_switching", true);
    }

    /* JADX INFO: renamed from: r */
    public static boolean m5037r(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getBoolean("dynamic_learning", resources.getBoolean(R.bool.config_default_dynamic_learning_enabled));
    }

    /* JADX INFO: renamed from: s */
    public static boolean m5038s(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getBoolean("slideboard_active", resources.getBoolean(R.bool.config_default_slideboard));
    }

    /* JADX INFO: renamed from: t */
    public static String m5039t(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getString("pref_currency_key", "");
    }

    /* JADX INFO: renamed from: u */
    public static int m5040u(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getInt("pref_key_horizontal_swipe_theta", resources.getInteger(R.integer.config_default_horizontal_swipe_theta));
    }

    /* JADX INFO: renamed from: v */
    public static int m5041v(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getInt("pref_key_vertical_swipe_theta", resources.getInteger(R.integer.config_default_vertical_swipe_theta));
    }

    /* JADX INFO: renamed from: w */
    public static int m5042w(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getInt("pref_key_fast_horizontal_swipe_min_x", resources.getInteger(R.integer.config_default_fast_horizontal_swipe_min_x));
    }

    /* JADX INFO: renamed from: x */
    public static int m5043x(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getInt("pref_key_fast_horizontal_swipe_min_velocity", resources.getInteger(R.integer.config_default_fast_horizontal_swipe_min_velocity));
    }

    /* JADX INFO: renamed from: y */
    public static int m5044y(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getInt("pref_key_slow_horizontal_swipe_min_x", resources.getInteger(R.integer.config_default_slow_horizontal_swipe_min_x));
    }

    /* JADX INFO: renamed from: z */
    public static int m5045z(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getInt("pref_key_slow_horizontal_swipe_min_velocity", resources.getInteger(R.integer.config_default_slow_horizontal_swipe_min_velocity));
    }

    /* JADX INFO: renamed from: A */
    public static int m4953A(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getInt("pref_key_fast_vertical_swipe_min_y", resources.getInteger(R.integer.config_default_fast_vertical_swipe_min_y));
    }

    /* JADX INFO: renamed from: B */
    public static int m4954B(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getInt("pref_key_fast_vertical_swipe_min_velocity", resources.getInteger(R.integer.config_default_fast_vertical_swipe_min_velocity));
    }

    /* JADX INFO: renamed from: C */
    public static int m4955C(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getInt("pref_key_slow_vertical_swipe_min_y", resources.getInteger(R.integer.config_default_slow_vertical_swipe_min_y));
    }

    /* JADX INFO: renamed from: D */
    public static int m4956D(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getInt("pref_key_slow_vertical_swipe_min_velocity", resources.getInteger(R.integer.config_default_slow_vertical_swipe_min_velocity));
    }

    /* JADX INFO: renamed from: E */
    public static int m4957E(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getInt("pref_key_flow_mode_vertical_swipe_min_y", resources.getInteger(R.integer.config_default_flow_mode_vertical_swipe_min_y));
    }

    /* JADX INFO: renamed from: F */
    public static int m4958F(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getInt("pref_key_flow_mode_vertical_swipe_min_velocity", resources.getInteger(R.integer.config_default_flow_mode_vertical_swipe_min_velocity));
    }

    /* JADX INFO: renamed from: G */
    public static int m4959G(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getInt("pref_key_swipe_gesture_timeout", resources.getInteger(R.integer.config_default_swipe_gesture_timeout));
    }

    /* JADX INFO: renamed from: H */
    public static float m4960H(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getInt("pref_in_letter_max_swipe_to_word_distance", resources.getInteger(R.integer.config_default_in_letter_max_swipe_to_word_distance));
    }

    /* JADX INFO: renamed from: c */
    public static boolean m5003c(SharedPreferences sharedPreferences) {
        return sharedPreferences.getBoolean("pref_custom_symbol_page_overlay_show_always", false);
    }

    /* JADX INFO: renamed from: b */
    public static int m4993b(SharedPreferences sharedPreferences, Resources resources, String str, int i) {
        int i2 = sharedPreferences.getInt(str, -1);
        return i2 != -1 ? i2 : resources.getInteger(i);
    }

    /* JADX INFO: renamed from: c */
    public static float m5000c(SharedPreferences sharedPreferences, Resources resources, String str, int i) {
        float f = sharedPreferences.getFloat(str, -1.0f);
        return f != -1.0f ? f : ResourceUtils.getFloatFromFraction(resources, i);
    }

    /* JADX INFO: renamed from: I */
    public static int m4961I(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getInt("pref_key_scroll_horizontal_distance_for_cursor_move", resources.getInteger(R.integer.config_default_horizontal_scroll_distance_for_cursor_move));
    }

    /* JADX INFO: renamed from: J */
    public static int m4962J(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getInt("pref_key_scroll_vertical_distance_for_cursor_move", resources.getInteger(R.integer.config_default_vertical_scroll_distance_for_cursor_move));
    }

    /* JADX INFO: renamed from: K */
    public static int m4963K(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getInt("pref_key_scroll_single_line_vertical_distance_for_cursor_move", resources.getInteger(R.integer.config_default_single_line_vertical_scroll_distance_for_cursor_move));
    }

    /* JADX INFO: renamed from: L */
    public static int m4964L(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getInt("pref_key_scroll_cursor_move_max_speed_multiplier", resources.getInteger(R.integer.config_default_max_cursor_move_speed_multiplier));
    }

    /* JADX INFO: renamed from: M */
    public static int m4965M(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getInt("pref_key_scroll_horizontal_distance_for_accents_change", resources.getInteger(R.integer.config_default_horizontal_scroll_distance_for_accents_change));
    }

    /* JADX INFO: renamed from: N */
    public static int m4966N(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getInt("pref_key_scroll_accents_change_max_speed_multiplier", resources.getInteger(R.integer.config_default_max_accents_move_speed_multiplier));
    }

    /* JADX INFO: renamed from: O */
    public static int m4967O(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getInt("pref_key_cursor_move_velocity_for_max_speed_multiplier", resources.getInteger(R.integer.config_default_velocity_for_max_cursor_move_speed));
    }

    /* JADX INFO: renamed from: P */
    public static boolean m4968P(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getBoolean("pref_key_allow_horizontal_cursor_beyond_field", resources.getBoolean(R.bool.config_default_horizontal_cursor_move_can_change_fields));
    }

    /* JADX INFO: renamed from: Q */
    public static boolean m4969Q(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getBoolean("pref_key_allow_batched_cursor_move", resources.getBoolean(R.bool.config_default_allow_batched_cursor_move));
    }

    /* JADX INFO: renamed from: R */
    public static boolean m4970R(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getBoolean("pref_key_swipe_suppression_timeout_applies_to_end", resources.getBoolean(R.bool.config_default_apply_swipe_suppression_timeout_to_swipe_end));
    }

    /* JADX INFO: renamed from: d */
    public static int m5005d(SharedPreferences sharedPreferences, Resources resources, String str, int i) {
        String string = sharedPreferences.getString(str, resources.getString(i));
        try {
            return Integer.parseInt(string);
        } catch (NumberFormatException unused) {
            Log.e(f3924d, "Setting for " + str + " of \"" + string + "\" cannot be converted to int.");
            return 0;
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m5011e(SharedPreferences sharedPreferences, Resources resources, String str, int i) {
        return sharedPreferences.getString(str, resources.getString(i));
    }

    /* JADX INFO: renamed from: S */
    public static boolean m4971S(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getBoolean("pref_korean_double_consonant_resolution", false);
    }

    /* JADX INFO: renamed from: T */
    public static int m4972T(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getInt("pref_korean_double_consonant_resolution_delay", 350);
    }

    /* JADX INFO: renamed from: d */
    public static void m5006d(SharedPreferences sharedPreferences) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean("pref_key_use_personalized_dicts", true);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: e */
    public static void m5013e(SharedPreferences sharedPreferences) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean("pref_key_use_contacts_dict", true);
        editorEdit.putBoolean("pref_spellcheck_use_contacts", true);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: f */
    public static boolean m5016f(SharedPreferences sharedPreferences) {
        return sharedPreferences.getBoolean("pref_key_has_asked_contacts_dict_permission", false);
    }

    /* JADX INFO: renamed from: a */
    public static void m4985a(SharedPreferences sharedPreferences, boolean z) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean("pref_key_has_asked_contacts_dict_permission", z);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: g */
    public static boolean m5018g(SharedPreferences sharedPreferences) {
        return sharedPreferences.getBoolean("unify_learned_words", true);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m5020h(SharedPreferences sharedPreferences) {
        return sharedPreferences.getBoolean("pref_input_board_bar", true);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m5008d() {
        SettingsValues current = getInstance().getCurrent();
        if (current != null) {
            return current.f4049L && RichInputMethodManager.getInstance().m5889c(false);
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m5023i(SharedPreferences sharedPreferences) {
        return sharedPreferences.getBoolean("voice_input_enabled", true);
    }

    /* JADX INFO: renamed from: j */
    public static boolean m5025j(SharedPreferences sharedPreferences) {
        return sharedPreferences.getBoolean("voice_input_use_input_language", true);
    }

    /* JADX INFO: renamed from: k */
    public static boolean m5027k(SharedPreferences sharedPreferences) {
        if (Build.VERSION.SDK_INT < 23) {
            return false;
        }
        return sharedPreferences.getBoolean("voice_input_prefer_offline", true);
    }

    /* JADX INFO: renamed from: l */
    public static String m5029l(SharedPreferences sharedPreferences) {
        return sharedPreferences.getString("voice_input_language_list", "en_US");
    }

    /* JADX INFO: renamed from: m */
    public static int m5030m(SharedPreferences sharedPreferences) {
        return sharedPreferences.getInt("on_board_notification", 0);
    }

    /* JADX INFO: renamed from: d */
    public static void m5007d(SharedPreferences sharedPreferences, int i) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putInt("on_board_notification", i);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: n */
    public static boolean m5033n(SharedPreferences sharedPreferences) {
        return sharedPreferences.getBoolean("pref_on_board_tutorial_seen", false) || sharedPreferences.getBoolean("pref_on_board_slideboard_tutorial_seen", false);
    }

    /* JADX INFO: renamed from: b */
    public static void m4998b(SharedPreferences sharedPreferences, boolean z) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean("pref_on_board_tutorial_seen", z);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: a */
    public static void m4983a(SharedPreferences sharedPreferences, String str, List<String> list) {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append("\u0378");
        }
        sharedPreferences.edit().putString(str, sb.toString()).apply();
    }

    /* JADX INFO: renamed from: b */
    public static List<String> m4995b(SharedPreferences sharedPreferences, String str) {
        return Arrays.asList(sharedPreferences.getString(str, "").split("\u0378"));
    }

    /* JADX INFO: renamed from: a */
    public static void m4984a(SharedPreferences sharedPreferences, String str, boolean z) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean(str, z);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: U */
    public static boolean m4973U(SharedPreferences sharedPreferences, Resources resources) {
        if (m5014e(sharedPreferences, resources)) {
            return m5019g(sharedPreferences, resources) && sharedPreferences.getBoolean("double_tap_ckb", true);
        }
        return sharedPreferences.getBoolean("double_tap_ckb", true);
    }

    /* JADX INFO: renamed from: V */
    public static boolean m4974V(SharedPreferences sharedPreferences, Resources resources) {
        if (m5014e(sharedPreferences, resources)) {
            return m5019g(sharedPreferences, resources) && sharedPreferences.getBoolean("swipe_down_ckb", C0900t.m5758b() ^ true);
        }
        return sharedPreferences.getBoolean("swipe_down_ckb", !C0900t.m5758b());
    }

    /* JADX INFO: renamed from: W */
    public static boolean m4975W(SharedPreferences sharedPreferences, Resources resources) {
        return m5014e(sharedPreferences, resources) && !m5019g(sharedPreferences, resources);
    }
}
