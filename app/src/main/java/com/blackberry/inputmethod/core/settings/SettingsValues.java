package com.blackberry.inputmethod.core.settings;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.res.Resources;
import android.util.Log;
import android.view.inputmethod.EditorInfo;
import com.blackberry.inputmethod.compat.AppWorkaroundsUtils;
import com.blackberry.inputmethod.core.InputAttributes;
import com.blackberry.inputmethod.core.RichInputMethodManager;
import com.blackberry.inputmethod.core.SubtypeSwitcher;
import com.blackberry.inputmethod.core.utils.AsyncResultHolder;
import com.blackberry.inputmethod.core.utils.C0860aa;
import com.blackberry.inputmethod.core.utils.C0863ad;
import com.blackberry.inputmethod.core.utils.TargetPackageInfoGetterTask;
import com.blackberry.keyboard.R;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.settings.d */
/* JADX INFO: loaded from: classes.dex */
public final class SettingsValues {

    /* JADX INFO: renamed from: bv */
    private static final String f4037bv = "d";

    /* JADX INFO: renamed from: A */
    public final int mLongpressShiftKeyTimeout;

    /* JADX INFO: renamed from: B */
    public final boolean mEnableMetricsLogging;

    /* JADX INFO: renamed from: C */
    public final boolean f4040C;

    /* JADX INFO: renamed from: D */
    public final InputAttributes f4041D;

    /* JADX INFO: renamed from: E */
    public final int f4042E;

    /* JADX INFO: renamed from: F */
    public final float f4043F;

    /* JADX INFO: renamed from: G */
    public final int f4044G;

    /* JADX INFO: renamed from: H */
    public final boolean f4045H;

    /* JADX INFO: renamed from: I */
    public final boolean f4046I;

    /* JADX INFO: renamed from: J */
    public final boolean f4047J;

    /* JADX INFO: renamed from: K */
    public final boolean f4048K;

    /* JADX INFO: renamed from: L */
    public final boolean f4049L;

    /* JADX INFO: renamed from: M */
    public final boolean f4050M;

    /* JADX INFO: renamed from: N */
    public final String f4051N;

    /* JADX INFO: renamed from: O */
    public final boolean f4052O;

    /* JADX INFO: renamed from: P */
    public final boolean f4053P;

    /* JADX INFO: renamed from: Q */
    public final int mScreenMetrics;

    /* JADX INFO: renamed from: R */
    public final int mKeypressVibrationDuration;

    /* JADX INFO: renamed from: S */
    public final int mKeyPreviewPopupDismissDelay;

    /* JADX INFO: renamed from: T */
    public final String f4057T;

    /* JADX INFO: renamed from: U */
    public final String f4058U;

    /* JADX INFO: renamed from: V */
    public final String f4059V;

    /* JADX INFO: renamed from: W */
    public final String f4060W;

    /* JADX INFO: renamed from: X */
    public final String f4061X;

    /* JADX INFO: renamed from: Y */
    public final boolean mAutoCorrectEnabled;

    /* JADX INFO: renamed from: Z */
    public final List<String> f4063Z;

    /* JADX INFO: renamed from: a */
    public final SpacingAndPunctuations mSpacingAndPunctuations;

    /* JADX INFO: renamed from: aA */
    public final int f4065aA;

    /* JADX INFO: renamed from: aB */
    public final int f4066aB;

    /* JADX INFO: renamed from: aC */
    public final int f4067aC;

    /* JADX INFO: renamed from: aD */
    public final int f4068aD;

    /* JADX INFO: renamed from: aE */
    public final int f4069aE;

    /* JADX INFO: renamed from: aF */
    public final int f4070aF;

    /* JADX INFO: renamed from: aG */
    public final int f4071aG;

    /* JADX INFO: renamed from: aH */
    public final float f4072aH;

    /* JADX INFO: renamed from: aI */
    public final float f4073aI;

    /* JADX INFO: renamed from: aJ */
    public final float f4074aJ;

    /* JADX INFO: renamed from: aK */
    public final float f4075aK;

    /* JADX INFO: renamed from: aL */
    public final int f4076aL;

    /* JADX INFO: renamed from: aM */
    public final int f4077aM;

    /* JADX INFO: renamed from: aN */
    public final int f4078aN;

    /* JADX INFO: renamed from: aO */
    public final int f4079aO;

    /* JADX INFO: renamed from: aP */
    public final int f4080aP;

    /* JADX INFO: renamed from: aQ */
    public final boolean f4081aQ;

    /* JADX INFO: renamed from: aR */
    public final boolean f4082aR;

    /* JADX INFO: renamed from: aS */
    public final int f4083aS;

    /* JADX INFO: renamed from: aT */
    public final int f4084aT;

    /* JADX INFO: renamed from: aU */
    public final float f4085aU;

    /* JADX INFO: renamed from: aV */
    public final boolean mUimUseScreenEdgeMenu;

    /* JADX INFO: renamed from: aW */
    public final boolean mUimExtendActiveEdgeAboveKeyboard;

    /* JADX INFO: renamed from: aX */
    public final float f4088aX;

    /* JADX INFO: renamed from: aY */
    public final int f4089aY;

    /* JADX INFO: renamed from: aZ */
    public final float f4090aZ;

    /* JADX INFO: renamed from: aa */
    public final int f4091aa;

    /* JADX INFO: renamed from: ab */
    public final boolean mAutoCorrectionEnabledPerUserSettings;

    /* JADX INFO: renamed from: ac */
    public final int[] f4093ac = new int[0];

    /* JADX INFO: renamed from: ad */
    public final int mTextDecoratorAddToDictionaryIndicatorTextHighlightColor;

    /* JADX INFO: renamed from: ae */
    public final int mMultitapHighlightColor;

    /* JADX INFO: renamed from: af */
    public final boolean mSuggestionsEnabledPerUserSettings;

    /* JADX INFO: renamed from: ag */
    public final boolean mIsInternal;

    /* JADX INFO: renamed from: ah */
    public final boolean mHasCustomKeyPreviewAnimationParams;

    /* JADX INFO: renamed from: ai */
    public final boolean mHasKeyboardResize;

    /* JADX INFO: renamed from: aj */
    public final int f4100aj;

    /* JADX INFO: renamed from: ak */
    public final int f4101ak;

    /* JADX INFO: renamed from: al */
    public final float f4102al;

    /* JADX INFO: renamed from: am */
    public final float f4103am;

    /* JADX INFO: renamed from: an */
    public final float f4104an;

    /* JADX INFO: renamed from: ao */
    public final float f4105ao;

    /* JADX INFO: renamed from: ap */
    public final int f4106ap;

    /* JADX INFO: renamed from: aq */
    public final int f4107aq;

    /* JADX INFO: renamed from: ar */
    public final int f4108ar;

    /* JADX INFO: renamed from: as */
    public final int f4109as;

    /* JADX INFO: renamed from: at */
    public final boolean f4110at;

    /* JADX INFO: renamed from: au */
    public final double f4111au;

    /* JADX INFO: renamed from: av */
    public final double f4112av;

    /* JADX INFO: renamed from: aw */
    public final int f4113aw;

    /* JADX INFO: renamed from: ax */
    public final int f4114ax;

    /* JADX INFO: renamed from: ay */
    public final int f4115ay;

    /* JADX INFO: renamed from: az */
    public final int f4116az;

    /* JADX INFO: renamed from: b */
    public final int mDelayInMillisecondsToUpdateOldSuggestions;

    /* JADX INFO: renamed from: ba */
    public final int f4118ba;

    /* JADX INFO: renamed from: bb */
    public final boolean f4119bb;

    /* JADX INFO: renamed from: bc */
    public final int f4120bc;

    /* JADX INFO: renamed from: bd */
    public final int f4121bd;

    /* JADX INFO: renamed from: be */
    public final int f4122be;

    /* JADX INFO: renamed from: bf */
    public final boolean f4123bf;

    /* JADX INFO: renamed from: bg */
    public final int f4124bg;

    /* JADX INFO: renamed from: bh */
    public final int f4125bh;

    /* JADX INFO: renamed from: bi */
    public final int f4126bi;

    /* JADX INFO: renamed from: bj */
    public final int f4127bj;

    /* JADX INFO: renamed from: bk */
    public final int f4128bk;

    /* JADX INFO: renamed from: bl */
    public final int f4129bl;

    /* JADX INFO: renamed from: bm */
    public final int f4130bm;

    /* JADX INFO: renamed from: bn */
    public final int f4131bn;

    /* JADX INFO: renamed from: bo */
    public final long f4132bo;

    /* JADX INFO: renamed from: bp */
    public final long f4133bp;

    /* JADX INFO: renamed from: bq */
    public final boolean f4134bq;

    /* JADX INFO: renamed from: br */
    public final boolean f4135br;

    /* JADX INFO: renamed from: bs */
    public final boolean f4136bs;

    /* JADX INFO: renamed from: bt */
    public final boolean f4137bt;

    /* JADX INFO: renamed from: bu */
    public final String mAccount;

    /* JADX INFO: renamed from: bw */
    private final boolean f4139bw;

    /* JADX INFO: renamed from: bx */
    private final AsyncResultHolder<AppWorkaroundsUtils> f4140bx;

    /* JADX INFO: renamed from: by */
    private final boolean f4141by;

    /* JADX INFO: renamed from: c */
    public final long mDoubleSpacePeriodTimeout;

    /* JADX INFO: renamed from: d */
    public final Locale mLocale;

    /* JADX INFO: renamed from: e */
    public final boolean mHasHardwareKeyboard;

    /* JADX INFO: renamed from: f */
    public final int mDisplayOrientation;

    /* JADX INFO: renamed from: g */
    public final boolean mAutoCap;

    /* JADX INFO: renamed from: h */
    public final boolean f4147h;

    /* JADX INFO: renamed from: i */
    public final boolean f4148i;

    /* JADX INFO: renamed from: j */
    public final boolean f4149j;

    /* JADX INFO: renamed from: k */
    public final boolean f4150k;

    /* JADX INFO: renamed from: l */
    public final boolean f4151l;

    /* JADX INFO: renamed from: m */
    public final boolean f4152m;

    /* JADX INFO: renamed from: n */
    public final boolean mUseContactsDict;

    /* JADX INFO: renamed from: o */
    public final boolean mUsePersonalizedDicts;

    /* JADX INFO: renamed from: p */
    public final boolean mUseDoubleSpacePeriod;

    /* JADX INFO: renamed from: q */
    public final boolean f4156q;

    /* JADX INFO: renamed from: r */
    public final boolean f4157r;

    /* JADX INFO: renamed from: s */
    public final boolean f4158s;

    /* JADX INFO: renamed from: t */
    public final boolean f4159t;

    /* JADX INFO: renamed from: u */
    public final boolean f4160u;

    /* JADX INFO: renamed from: v */
    public final boolean f4161v;

    /* JADX INFO: renamed from: w */
    public final boolean f4162w;

    /* JADX INFO: renamed from: x */
    public final boolean f4163x;

    /* JADX INFO: renamed from: y */
    public final boolean mSlidingKeyInputPreview;

    /* JADX INFO: renamed from: z */
    public final int f4165z;

    /* JADX INFO: renamed from: d */
    public boolean m5180d(int i) {
        if ((65 > i || i > 90) && (97 > i || i > 122)) {
            return 48 <= i && i <= 57;
        }
        return true;
    }

    public SettingsValues(Context context, SharedPreferences sharedPreferences, Resources resources, InputAttributes inputAttributes) {
        float fM5549d = C0863ad.m5549d() > 1.0f ? C0863ad.m5549d() : resources.getDisplayMetrics().density;
        Log.i(f4037bv, "Using density of " + fM5549d);
        this.mLocale = resources.getConfiguration().locale;
        this.mDelayInMillisecondsToUpdateOldSuggestions = resources.getInteger(R.integer.config_delay_in_msec_to_update_old_suggestions);
        this.mSpacingAndPunctuations = new SpacingAndPunctuations(resources);
        if (inputAttributes == null) {
            this.f4041D = new InputAttributes(null, false, context.getPackageName(), this.mLocale);
        } else {
            this.f4041D = inputAttributes;
        }
        this.mAutoCap = sharedPreferences.getBoolean("auto_cap", true);
        this.f4147h = Settings.m4999b(sharedPreferences, resources);
        this.f4148i = Settings.m4989a(sharedPreferences, resources);
        this.f4149j = Settings.m5021h(sharedPreferences, resources);
        this.mSlidingKeyInputPreview = sharedPreferences.getBoolean("pref_sliding_key_input_preview", true);
        this.f4150k = m5170e(sharedPreferences, resources) && this.f4041D.f3641j && SubtypeSwitcher.getInstance().m4256e();
        this.f4151l = Settings.ENABLE_SHOW_LANGUAGE_SWITCH_KEY_SETTINGS ? sharedPreferences.getBoolean("pref_include_other_imes_in_language_switch_list", false) : true;
        this.f4152m = Settings.ENABLE_SHOW_LANGUAGE_SWITCH_KEY_SETTINGS ? Settings.m4988a(sharedPreferences) : true;
        this.mUseContactsDict = sharedPreferences.getBoolean("pref_key_use_contacts_dict", true);
        this.mUsePersonalizedDicts = sharedPreferences.getBoolean("pref_key_use_personalized_dicts", true);
        this.mUseDoubleSpacePeriod = sharedPreferences.getBoolean("pref_key_use_double_space_period", true) && inputAttributes.f3642k;
        this.f4156q = Settings.m5004c(sharedPreferences, resources);
        this.f4157r = m5169d(sharedPreferences, resources);
        this.mDoubleSpacePeriodTimeout = resources.getInteger(R.integer.config_double_space_period_timeout);
        this.mHasHardwareKeyboard = Settings.readHasHardwareKeyboard(resources.getConfiguration());
        this.mEnableMetricsLogging = sharedPreferences.getBoolean("pref_enable_metrics_logging", true);
        this.f4040C = Settings.HAS_UI_TO_ACCEPT_TYPED_WORD && sharedPreferences.getBoolean("pref_show_ui_to_accept_typed_word", true);
        this.mLongpressShiftKeyTimeout = resources.getInteger(R.integer.config_longpress_shift_key_timeout);
        this.f4165z = Settings.m4976a(sharedPreferences, resources, "pref_key_longpress_timeout", R.integer.config_default_longpress_key_timeout);
        this.mHasCustomKeyPreviewAnimationParams = sharedPreferences.getBoolean("pref_show_tutorials", true);
        this.mHasKeyboardResize = sharedPreferences.getBoolean("pref_ignore_tutorial_delay_thresholds", false);
        this.f4042E = Settings.m5031m(sharedPreferences, resources);
        this.f4043F = Settings.m5028l(sharedPreferences, resources);
        this.f4044G = Settings.m5022i(sharedPreferences, resources);
        this.f4091aa = m5163a(context, sharedPreferences, resources);
        this.f4158s = Settings.m5009d(sharedPreferences, resources);
        this.f4139bw = Settings.m5014e(sharedPreferences, resources);
        this.f4161v = Settings.m4974V(sharedPreferences, resources);
        this.f4162w = Settings.m4973U(sharedPreferences, resources);
        this.f4159t = Settings.m5017f(sharedPreferences, resources);
        this.f4160u = Settings.m5019g(sharedPreferences, resources);
        this.f4141by = Settings.m4986a(this.f4091aa, resources);
        this.mAutoCorrectionEnabledPerUserSettings = this.f4141by && !this.f4041D.f3633b;
        this.f4045H = m5165a(sharedPreferences, resources);
        this.f4163x = m5166b(context);
        this.f4046I = m5167b(sharedPreferences, resources);
        this.f4047J = m5168c(sharedPreferences, resources);
        C0772a.m4952a(sharedPreferences, this.f4093ac);
        this.mTextDecoratorAddToDictionaryIndicatorTextHighlightColor = resources.getColor(R.color.text_decorator_add_to_dictionary_indicator_text_highlight_color);
        this.mMultitapHighlightColor = resources.getColor(R.color.multitap_highlight_color);
        this.mSuggestionsEnabledPerUserSettings = Settings.m4987a(context, sharedPreferences);
        this.mIsInternal = sharedPreferences.getBoolean("pref_has_custom_key_preview_animation_params", false);
        this.f4100aj = Settings.readKeyPreviewAnimationDuration(sharedPreferences, "pref_key_preview_show_up_duration", resources.getInteger(R.integer.config_key_preview_show_up_duration));
        this.f4101ak = Settings.readKeyPreviewAnimationDuration(sharedPreferences, "pref_key_preview_dismiss_duration", resources.getInteger(R.integer.config_key_preview_dismiss_duration));
        this.f4102al = Settings.m5000c(sharedPreferences, resources, "pref_key_preview_show_up_start_x_scale", R.fraction.config_key_preview_show_up_start_scale);
        this.f4103am = Settings.m5000c(sharedPreferences, resources, "pref_key_preview_show_up_start_y_scale", R.fraction.config_key_preview_show_up_start_scale);
        this.f4104an = Settings.m5000c(sharedPreferences, resources, "pref_key_preview_dismiss_end_x_scale", R.fraction.config_key_preview_dismiss_end_scale);
        this.f4105ao = Settings.m5000c(sharedPreferences, resources, "pref_key_preview_dismiss_end_y_scale", R.fraction.config_key_preview_dismiss_end_scale);
        this.mDisplayOrientation = resources.getConfiguration().orientation;
        this.f4140bx = new AsyncResultHolder<>();
        PackageInfo cachedPackageInfo = TargetPackageInfoGetterTask.getCachedPackageInfo(this.f4041D.f3632a);
        if (cachedPackageInfo != null) {
            this.f4140bx.set(new AppWorkaroundsUtils(cachedPackageInfo));
        } else {
            new TargetPackageInfoGetterTask(context, this.f4140bx).execute(this.f4041D.f3632a);
        }
        this.f4122be = Settings.m5032n(sharedPreferences, resources);
        this.f4123bf = Settings.m5034o(sharedPreferences, resources);
        this.f4048K = Settings.m5037r(sharedPreferences, resources);
        this.f4049L = Settings.m5035p(sharedPreferences, resources);
        this.f4050M = Settings.m5036q(sharedPreferences, resources);
        this.f4051N = Settings.m5039t(sharedPreferences, resources);
        this.f4052O = Settings.m5023i(sharedPreferences);
        this.f4106ap = Settings.m4976a(sharedPreferences, resources, "pref_CKB_gesture_suppression_timeout", R.integer.config_default_CKB_swipe_gesture_suppression_timeout);
        this.f4107aq = Settings.m4976a(sharedPreferences, resources, "pref_VKB_gesture_suppression_timeout", R.integer.config_default_VKB_swipe_gesture_suppression_timeout);
        this.f4108ar = Settings.m4976a(sharedPreferences, resources, "pref_accent_selection_suppression_timeout", R.integer.config_default_accent_selection_suppression_timeout);
        this.f4109as = Settings.m4976a(sharedPreferences, resources, "pref_doubletap_suppression_timeout", R.integer.config_default_doubletap_suppression_timeout);
        this.f4110at = Settings.m4970R(sharedPreferences, resources);
        this.f4111au = Math.tan(Math.toRadians(((double) Settings.m5040u(sharedPreferences, resources)) / 2.0d));
        this.f4112av = Math.tan(Math.toRadians(((double) Settings.m5041v(sharedPreferences, resources)) / 2.0d));
        this.f4113aw = Math.round(Settings.m5042w(sharedPreferences, resources) * fM5549d);
        this.f4114ax = Math.round(Settings.m5043x(sharedPreferences, resources) * fM5549d);
        this.f4065aA = Math.round(Settings.m4953A(sharedPreferences, resources) * fM5549d);
        this.f4066aB = Math.round(Settings.m4954B(sharedPreferences, resources) * fM5549d);
        this.f4070aF = Math.round(Settings.m4957E(sharedPreferences, resources) * fM5549d);
        this.f4071aG = Math.round(Settings.m4958F(sharedPreferences, resources) * fM5549d);
        this.f4115ay = Math.round(Settings.m5044y(sharedPreferences, resources) * fM5549d);
        this.f4116az = Math.round(Settings.m5045z(sharedPreferences, resources) * fM5549d);
        this.f4067aC = Math.round(Settings.m4955C(sharedPreferences, resources) * fM5549d);
        this.f4068aD = Math.round(Settings.m4956D(sharedPreferences, resources) * fM5549d);
        this.f4069aE = Settings.m4959G(sharedPreferences, resources);
        this.f4072aH = Settings.m5000c(sharedPreferences, resources, "pref_key_horizontal_cursor_tap_region_height_scale", R.fraction.config_default_horizontal_cursor_tap_region_height_scale);
        this.f4073aI = Settings.m5000c(sharedPreferences, resources, "pref_key_horizontal_cursor_tap_region_width_scale", R.fraction.config_default_horizontal_cursor_tap_region_width_scale);
        this.f4074aJ = Settings.m5000c(sharedPreferences, resources, "pref_key_vertical_cursor_tap_region_height_scale", R.fraction.config_default_vertical_cursor_tap_region_height_scale);
        this.f4075aK = Settings.m5000c(sharedPreferences, resources, "pref_key_vertical_cursor_tap_region_width_scale", R.fraction.config_default_vertical_cursor_tap_region_width_scale);
        this.f4076aL = Math.round(Settings.m4961I(sharedPreferences, resources) * fM5549d);
        this.f4077aM = Math.round(Settings.m4962J(sharedPreferences, resources) * fM5549d);
        this.f4078aN = Math.round(Settings.m4963K(sharedPreferences, resources) * fM5549d);
        this.f4079aO = Settings.m4964L(sharedPreferences, resources);
        this.f4080aP = Math.round(Settings.m4967O(sharedPreferences, resources) * fM5549d);
        this.f4081aQ = Settings.m4968P(sharedPreferences, resources);
        this.f4082aR = Settings.m4969Q(sharedPreferences, resources);
        this.f4083aS = Math.round(Settings.m4965M(sharedPreferences, resources) * fM5549d);
        this.f4084aT = Settings.m4966N(sharedPreferences, resources);
        this.f4085aU = Math.round(Settings.m4960H(sharedPreferences, resources) * fM5549d);
        this.f4121bd = Settings.m5005d(sharedPreferences, resources, "pref_show_on_keypress_mode", R.string.config_default_show_on_keypress_mode);
        this.mUimUseScreenEdgeMenu = sharedPreferences.getBoolean("pref_uim_use_screen_edge_menu", resources.getBoolean(R.bool.config_default_use_edge_uim_menu));
        this.mUimExtendActiveEdgeAboveKeyboard = sharedPreferences.getBoolean("pref_uim_extend_active_edge_above_keyboard", true);
        this.f4088aX = Settings.m5000c(sharedPreferences, resources, "pref_uim_active_edge_opacity", R.fraction.config_uim_active_edge_opacity);
        this.f4089aY = Math.round(fM5549d * Settings.m4993b(sharedPreferences, resources, "pref_uim_active_edge_width", R.integer.config_uim_default_active_edge_width));
        this.f4090aZ = Settings.m5000c(sharedPreferences, resources, "pref_uim_min_show_threshold_for_triggering_action", R.fraction.config_uim_min_show_threshold_for_triggering_action);
        this.f4118ba = Settings.m4993b(sharedPreferences, resources, "pref_uim_focus_move_delay", R.integer.config_uim_default_focus_move_delay);
        this.f4124bg = Settings.m5026k(sharedPreferences, resources);
        this.f4119bb = Settings.m4971S(sharedPreferences, resources);
        this.f4120bc = Settings.m4972T(sharedPreferences, resources);
        this.f4125bh = Settings.m5005d(sharedPreferences, resources, "shake_x_action", R.string.config_default_shake_action_x);
        this.f4126bi = Settings.m5005d(sharedPreferences, resources, "shake_y_action", R.string.config_default_shake_action_y);
        this.f4127bj = Settings.m5005d(sharedPreferences, resources, "shake_z_action", R.string.config_default_shake_action_z);
        this.f4128bk = Settings.m5005d(sharedPreferences, resources, "shake_fallback_action", R.string.config_default_shake_action_fallback);
        this.f4129bl = Settings.m4993b(sharedPreferences, resources, "shake_on_axis_trigger_count", R.integer.config_default_shake_trigger_count);
        this.f4130bm = Settings.m4993b(sharedPreferences, resources, "shake_fallback_trigger_count", R.integer.config_default_shake_trigger_count);
        this.f4131bn = Settings.m4993b(sharedPreferences, resources, "shake_acceleration_threshold", R.integer.config_default_shake_acceleration_threshold);
        this.f4132bo = Settings.m4993b(sharedPreferences, resources, "shake_slop_time", R.integer.config_default_shake_slop_time);
        this.f4133bp = Settings.m4993b(sharedPreferences, resources, "shake_reset_time", R.integer.config_default_shake_reset_time);
        this.f4134bq = Settings.m5018g(sharedPreferences);
        this.f4135br = Settings.m5020h(sharedPreferences);
        this.f4136bs = Settings.m5025j(sharedPreferences);
        this.f4137bt = Settings.m5027k(sharedPreferences);
        this.mAccount = Settings.m5029l(sharedPreferences);
        this.f4053P = Settings.m5038s(sharedPreferences, resources);
        this.mScreenMetrics = Settings.m4976a(sharedPreferences, resources, "pref_slideboard_key_longpress_timeout", R.integer.config_default_slideboard_longpress_key_timeout);
        this.mKeypressVibrationDuration = Settings.m5005d(sharedPreferences, resources, "slideboard_numeric_location", R.string.config_default_numeric_location);
        this.mKeyPreviewPopupDismissDelay = Settings.m5005d(sharedPreferences, resources, "slideboard_quick_phrases_location", R.string.config_default_quick_phrases_location);
        this.f4057T = Settings.m5011e(sharedPreferences, resources, "quick_phrase_1", R.string.pref_quick_phrase_1_default);
        this.f4058U = Settings.m5011e(sharedPreferences, resources, "quick_phrase_2", R.string.pref_quick_phrase_2_default);
        this.f4059V = Settings.m5011e(sharedPreferences, resources, "quick_phrase_3", R.string.pref_quick_phrase_3_default);
        this.f4060W = Settings.m5011e(sharedPreferences, resources, "quick_phrase_4", R.string.pref_quick_phrase_4_default);
        this.f4061X = Settings.m5011e(sharedPreferences, resources, "quick_phrase_5", R.string.pref_quick_phrase_5_default);
        this.mAutoCorrectEnabled = sharedPreferences.getBoolean("pref_slideboard_still_boards", true);
        this.f4063Z = Settings.m4995b(sharedPreferences, "custom_slideboard_symbols");
    }

    /* JADX INFO: renamed from: a */
    public boolean m5171a() {
        return this.f4041D.f3639h;
    }

    /* JADX INFO: renamed from: b */
    public boolean m5175b() {
        return this.f4045H && (m5189j().m4689a() || m5189j().m4691b() || m5189j().m4692c());
    }

    /* JADX INFO: renamed from: a */
    private boolean m5164a(Context context) {
        if (C0860aa.m5508a()) {
            return false;
        }
        if (C0863ad.m5541a(context)) {
            if (C0863ad.m5554i()) {
                return this.f4158s || this.f4139bw;
            }
            return this.f4139bw;
        }
        return this.f4158s;
    }

    /* JADX INFO: renamed from: b */
    private boolean m5166b(Context context) {
        return (this.f4041D.f3635d && (this.mAutoCorrectionEnabledPerUserSettings || this.f4045H)) || (m5164a(context) && this.f4041D.f3636e) || this.f4041D.f3638g || this.f4041D.f3637f;
    }

    /* JADX INFO: renamed from: a */
    public boolean m5172a(int i) {
        return this.mSpacingAndPunctuations.m5191a(i);
    }

    /* JADX INFO: renamed from: a */
    public boolean m5173a(int i, Locale locale) {
        return this.mSpacingAndPunctuations.m5192a(i, locale);
    }

    /* JADX INFO: renamed from: b */
    public boolean m5176b(int i) {
        return this.mSpacingAndPunctuations.m5195c(i);
    }

    /* JADX INFO: renamed from: c */
    public boolean m5178c(int i) {
        return Character.isLetterOrDigit(i) || m5176b(i) || 8 == Character.getType(i);
    }

    /* JADX INFO: renamed from: e */
    public boolean m5182e(int i) {
        return this.mSpacingAndPunctuations.m5197e(i);
    }

    /* JADX INFO: renamed from: f */
    public boolean m5184f(int i) {
        return this.mSpacingAndPunctuations.m5198f(i);
    }

    /* JADX INFO: renamed from: g */
    public boolean m5186g(int i) {
        return this.mSpacingAndPunctuations.m5199g(i);
    }

    /* JADX INFO: renamed from: c */
    public boolean m5177c() {
        return this.f4041D.f3640i;
    }

    /* JADX INFO: renamed from: d */
    public boolean m5179d() {
        if (!this.f4152m) {
            return false;
        }
        RichInputMethodManager richInputMethodManager = RichInputMethodManager.getInstance();
        if (this.f4151l) {
            return richInputMethodManager.m5885b(false);
        }
        return richInputMethodManager.m5889c(false);
    }

    /* JADX INFO: renamed from: a */
    public boolean isSameInputType(EditorInfo editorInfo) {
        return this.f4041D.isSameInputType(editorInfo);
    }

    /* JADX INFO: renamed from: e */
    public boolean m5181e() {
        AppWorkaroundsUtils appWorkaroundsUtils = this.f4140bx.get(null, 5L);
        if (appWorkaroundsUtils == null) {
            return false;
        }
        return appWorkaroundsUtils.m3904b();
    }

    /* JADX INFO: renamed from: f */
    public boolean m5183f() {
        AppWorkaroundsUtils appWorkaroundsUtils = this.f4140bx.get(null, 5L);
        if (appWorkaroundsUtils == null) {
            return false;
        }
        return appWorkaroundsUtils.getIsBrokenByRecorrection();
    }

    /* JADX INFO: renamed from: a */
    private static boolean m5165a(SharedPreferences sharedPreferences, Resources resources) {
        if (sharedPreferences.contains("show_suggestions_setting")) {
            sharedPreferences.edit().remove("show_suggestions_setting").putBoolean("show_predictions", !"2".equals(sharedPreferences.getString("show_suggestions_setting", null))).apply();
        }
        return sharedPreferences.getBoolean("show_predictions", resources.getBoolean(R.bool.config_default_show_predictions));
    }

    /* JADX INFO: renamed from: b */
    private static boolean m5167b(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getBoolean("on_key_predictions", resources.getBoolean(R.bool.config_default_on_key_predictions));
    }

    /* JADX INFO: renamed from: c */
    private static boolean m5168c(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getBoolean("emoji_predictions", resources.getBoolean(R.bool.config_default_emoji_predictions));
    }

    /* JADX INFO: renamed from: d */
    private static boolean m5169d(SharedPreferences sharedPreferences, Resources resources) {
        return sharedPreferences.getBoolean("next_word_prediction", resources.getBoolean(R.bool.config_default_next_word_prediction));
    }

    /* JADX INFO: renamed from: a */
    private static int m5163a(Context context, SharedPreferences sharedPreferences, Resources resources) {
        if (C0863ad.m5548c(context)) {
            return sharedPreferences.getInt("auto_correction_mode_PKB", resources.getInteger(R.integer.config_default_PKB_auto_correction_mode));
        }
        return sharedPreferences.getInt("auto_correction_mode_VKB", resources.getInteger(R.integer.config_default_VKB_auto_correction_mode));
    }

    /* JADX INFO: renamed from: e */
    private static boolean m5170e(SharedPreferences sharedPreferences, Resources resources) {
        if (sharedPreferences.contains("voice_mode")) {
            String string = resources.getString(R.string.voice_mode_main);
            sharedPreferences.edit().putBoolean("pref_voice_input_key", string.equals(sharedPreferences.getString("voice_mode", string))).remove("voice_mode").apply();
        }
        return sharedPreferences.getBoolean("pref_voice_input_key", true);
    }

    /* JADX INFO: renamed from: g */
    public boolean m5185g() {
        return this.f4158s && !C0860aa.m5508a();
    }

    /* JADX INFO: renamed from: h */
    public boolean m5187h() {
        return this.f4139bw && !C0860aa.m5508a();
    }

    /* JADX INFO: renamed from: i */
    public String dump() {
        StringBuilder sb = new StringBuilder("Current settings :");
        sb.append("\n   mSpacingAndPunctuations = ");
        sb.append("" + this.mSpacingAndPunctuations.m5193b());
        sb.append("\n   mDelayInMillisecondsToUpdateOldSuggestions = ");
        sb.append("" + this.mDelayInMillisecondsToUpdateOldSuggestions);
        sb.append("\n   mAutoCap = ");
        sb.append("" + this.mAutoCap);
        sb.append("\n   mVibrateOn = ");
        sb.append("" + this.f4147h);
        sb.append("\n   mSoundOn = ");
        sb.append("" + this.f4148i);
        sb.append("\n   mKeyPreviewPopupOn = ");
        sb.append("" + this.f4149j);
        sb.append("\n   mShowsVoiceInputKey = ");
        sb.append("" + this.f4150k);
        sb.append("\n   mIncludesOtherImesInLanguageSwitchList = ");
        sb.append("" + this.f4151l);
        sb.append("\n   mShowsLanguageSwitchKey = ");
        sb.append("" + this.f4152m);
        sb.append("\n   mUseContactsDict = ");
        sb.append("" + this.mUseContactsDict);
        sb.append("\n   mUsePersonalizedDicts = ");
        sb.append("" + this.mUsePersonalizedDicts);
        sb.append("\n   mUseDoubleSpacePeriod = ");
        sb.append("" + this.mUseDoubleSpacePeriod);
        sb.append("\n   mBlockPotentiallyOffensive = ");
        sb.append("" + this.f4156q);
        sb.append("\n   mBigramPredictionEnabled = ");
        sb.append("" + this.f4157r);
        sb.append("\n   mVkbGestureInputEnabled = ");
        sb.append("" + this.f4158s);
        sb.append("\n   mCkbGestureInputEnabled = ");
        sb.append("" + this.f4139bw);
        sb.append("\n   mSlidingKeyInputPreviewEnabled = ");
        sb.append("" + this.mSlidingKeyInputPreview);
        sb.append("\n   mKeyLongpressTimeout = ");
        sb.append("" + this.f4165z);
        sb.append("\n   mShiftKeyLongpressTimeout = ");
        sb.append("" + this.mLongpressShiftKeyTimeout);
        sb.append("\n   mLocale = ");
        sb.append("" + this.mLocale);
        sb.append("\n   mInputAttributes = ");
        sb.append("" + this.f4041D);
        sb.append("\n   mKeypressVibrationDuration = ");
        sb.append("" + this.f4042E);
        sb.append("\n   mKeypressSoundVolume = ");
        sb.append("" + this.f4043F);
        sb.append("\n   mKeyPreviewPopupDismissDelay = ");
        sb.append("" + this.f4044G);
        sb.append("\n   mAutoCorrectEnabled = ");
        sb.append("" + this.f4141by);
        sb.append("\n   mAutoCorrectionEnabledPerUserSettings = ");
        sb.append("" + this.mAutoCorrectionEnabledPerUserSettings);
        sb.append("\n   mPredictionsEnabled = ");
        sb.append("" + this.f4045H);
        sb.append("\n   mOnKeyPredictions = ");
        sb.append("" + this.f4046I);
        sb.append("\n  mEmojiPredictions = ");
        sb.append("" + this.f4047J);
        sb.append("\n   mDisplayOrientation = ");
        sb.append("" + this.mDisplayOrientation);
        sb.append("\n   mAppWorkarounds = ");
        AppWorkaroundsUtils appWorkaroundsUtils = this.f4140bx.get(null, 0L);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("");
        sb2.append(appWorkaroundsUtils == null ? "null" : appWorkaroundsUtils.toString());
        sb.append(sb2.toString());
        sb.append("\n   mAdditionalFeaturesSettingValues = ");
        sb.append("" + Arrays.toString(this.f4093ac));
        sb.append("\n   mTextHighlightColorForAddToDictionaryIndicator = ");
        sb.append("" + this.mTextDecoratorAddToDictionaryIndicatorTextHighlightColor);
        sb.append("\n   mTextHighlightColorForMultiTapIndicator = ");
        sb.append("" + this.mMultitapHighlightColor);
        sb.append("\n   mIsInternal = ");
        sb.append("" + this.mSuggestionsEnabledPerUserSettings);
        sb.append("\n   mKeyPreviewShowUpDuration = ");
        sb.append("" + this.f4100aj);
        sb.append("\n   mKeyPreviewDismissDuration = ");
        sb.append("" + this.f4101ak);
        sb.append("\n   mKeyPreviewShowUpStartScaleX = ");
        sb.append("" + this.f4102al);
        sb.append("\n   mKeyPreviewShowUpStartScaleY = ");
        sb.append("" + this.f4103am);
        sb.append("\n   mKeyPreviewDismissEndScaleX = ");
        sb.append("" + this.f4104an);
        sb.append("\n   mKeyPreviewDismissEndScaleY = ");
        sb.append("" + this.f4105ao);
        sb.append("\n   mSlideboardEnabled = ");
        sb.append("" + this.f4053P);
        sb.append("\n   mSlideboardKeyLongpressTimeout = ");
        sb.append("" + this.mScreenMetrics);
        sb.append("\n   mSlideboardStillBoardsEnabled = ");
        sb.append("" + this.mAutoCorrectEnabled);
        sb.append("\n   mSlideboardNumericLocation = ");
        sb.append("" + this.mKeypressVibrationDuration);
        sb.append("\n   mSlideboardQuickPhraseLocation = ");
        sb.append("" + this.mKeyPreviewPopupDismissDelay);
        sb.append("\n   mQuickPhrase1 = ");
        sb.append("" + this.f4057T);
        sb.append("\n   mQuickPhrase2 = ");
        sb.append("" + this.f4058U);
        sb.append("\n   mQuickPhrase3 = ");
        sb.append("" + this.f4059V);
        sb.append("\n   mQuickPhrase4 = ");
        sb.append("" + this.f4060W);
        sb.append("\n   mQuickPhrase5 = ");
        sb.append("" + this.f4061X);
        if (this.mSuggestionsEnabledPerUserSettings) {
            sb.append("\n   mHorizontalSwipeTanTheta = ");
            sb.append("" + this.f4111au);
            sb.append("\n   mVerticalSwipeTanTheta = ");
            sb.append("" + this.f4112av);
            sb.append("\n   mFastHorizontalSwipeMinX = ");
            sb.append("" + this.f4113aw);
            sb.append("\n   mFastHorizontalSwipeMinVelocity = ");
            sb.append("" + this.f4114ax);
            sb.append("\n   mSlowHorizontalSwipeMinX = ");
            sb.append("" + this.f4115ay);
            sb.append("\n   mSlowHorizontalSwipeMinVelocity = ");
            sb.append("" + this.f4116az);
            sb.append("\n   mFlowModeVerticalSwipeMinY = ");
            sb.append("" + this.f4070aF);
            sb.append("\n   mFlowModeVerticalSwipeMinVelocity = ");
            sb.append("" + this.f4071aG);
            sb.append("\n   mFastVerticalSwipeMinY = ");
            sb.append("" + this.f4065aA);
            sb.append("\n   mFastVerticalSwipeMinVelocity = ");
            sb.append("" + this.f4066aB);
            sb.append("\n   mSlowVerticalSwipeMinY = ");
            sb.append("" + this.f4067aC);
            sb.append("\n   mSlowVerticalSwipeMinVelocity = ");
            sb.append("" + this.f4068aD);
            sb.append("\n   mSwipeGestureTimeout = ");
            sb.append("" + this.f4069aE);
            sb.append("\n   mCKBGestureSuppressionTimeout = ");
            sb.append("" + this.f4106ap);
            sb.append("\n   mVKBGestureSuppressionTimeout = ");
            sb.append("" + this.f4107aq);
            sb.append("\n   mAccentSelectionSuppressionTimeout = ");
            sb.append("" + this.f4108ar);
            sb.append("\n   mDoubleTapSuppressionTimeout = ");
            sb.append("" + this.f4109as);
            sb.append("\n   mHorizontalCursorTapRegionHeightScale = ");
            sb.append("" + this.f4072aH);
            sb.append("\n   mHorizontalCursorTapRegionWidthScale = ");
            sb.append("" + this.f4073aI);
            sb.append("\n   mVerticalCursorTapRegionHeightScale = ");
            sb.append("" + this.f4074aJ);
            sb.append("\n   mVerticalCursorTapRegionWidthScale = ");
            sb.append("" + this.f4075aK);
            sb.append("\n   mHorizontalScrollForCursorMove = ");
            sb.append("" + this.f4076aL);
            sb.append("\n   mVerticalScrollForCursorMove = ");
            sb.append("" + this.f4077aM);
            sb.append("\n   mSingleLineVerticalScrollForCursorMove = ");
            sb.append("" + this.f4078aN);
            sb.append("\n   mMaxCursorMoveMultiplier = ");
            sb.append("" + this.f4079aO);
            sb.append("\n   mVelocityForMaxCursorMoveSpeed = ");
            sb.append("" + this.f4080aP);
            sb.append("\n   mAllowHorizontalMoveBeyondField = ");
            sb.append("" + this.f4081aQ);
            sb.append("\n   mAllowBatchedCursorMove = ");
            sb.append("" + this.f4082aR);
            sb.append("\n   mHorizontalScrollForAccentsChange = ");
            sb.append("" + this.f4083aS);
            sb.append("\n   mMaxAccentsChangeMultiplier = ");
            sb.append("" + this.f4084aT);
            sb.append("\n   mInLetterMaxSwipeToWordDistance = ");
            sb.append("" + this.f4085aU);
            sb.append("\n   mShowOnKeypressMode = ");
            sb.append("" + this.f4121bd);
            sb.append("\n   mTutorialsEnabled = ");
            sb.append("" + this.mHasCustomKeyPreviewAnimationParams);
            sb.append("\n   mIgnoreTutorialDelayThresholds = ");
            sb.append("" + this.mHasKeyboardResize);
            sb.append("\n   mConflictResolution = ");
            sb.append("" + this.f4119bb);
            sb.append("\n   mConflictResolutionDelay = ");
            sb.append("" + this.f4120bc);
            sb.append("\n   mShakeActionX = ");
            sb.append("" + this.f4125bh);
            sb.append("\n   mShakeActionY = ");
            sb.append("" + this.f4126bi);
            sb.append("\n   mShakeActionZ = ");
            sb.append("" + this.f4127bj);
            sb.append("\n   mShakeActionFallback = ");
            sb.append("" + this.f4128bk);
            sb.append("\n   mShakeOnAxisTriggerCount = ");
            sb.append("" + this.f4129bl);
            sb.append("\n   mShakeFallbackTriggerCount = ");
            sb.append("" + this.f4130bm);
            sb.append("\n   mShakeAccelerationThreshold = ");
            sb.append("" + this.f4131bn);
            sb.append("\n   mShakeSlopTime = ");
            sb.append("" + this.f4132bo);
            sb.append("\n   mShakeResetTime = ");
            sb.append("" + this.f4133bp);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: j */
    public InputAttributes m5189j() {
        return this.f4041D;
    }
}
