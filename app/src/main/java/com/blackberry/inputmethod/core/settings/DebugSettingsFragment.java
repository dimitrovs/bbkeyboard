package com.blackberry.inputmethod.core.settings;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Process;
import android.preference.Preference;
import android.preference.PreferenceManager;
import android.preference.TwoStatePreference;
import com.blackberry.inputmethod.core.utils.ApplicationUtils;
import com.blackberry.inputmethod.core.utils.ResourceUtils;
import com.blackberry.inputmethod.keyboard.autofillintegration.AutoFillIntegrator;
import com.blackberry.inputmethod.tutorial.C1105m;
import com.blackberry.keyboard.R;

/* JADX INFO: loaded from: classes.dex */
public final class DebugSettingsFragment extends SubScreenFragment {

    /* JADX INFO: renamed from: a */
    private boolean mServiceNeedsRestart = false;

    /* JADX INFO: renamed from: b */
    private TwoStatePreference mDebugMode;

    @Override // com.blackberry.inputmethod.core.settings.SubScreenFragment, android.preference.PreferenceFragment
    public /* bridge */ /* synthetic */ void addPreferencesFromResource(int i) {
        super.addPreferencesFromResource(i);
    }

    @Override // com.blackberry.inputmethod.core.settings.SubScreenFragment, android.preference.PreferenceFragment, android.app.Fragment
    public /* bridge */ /* synthetic */ void onDestroy() {
        super.onDestroy();
    }

    @Override // com.blackberry.inputmethod.core.settings.SubScreenFragment, android.app.Fragment
    public /* bridge */ /* synthetic */ void onPause() {
        super.onPause();
    }

    @Override // com.blackberry.inputmethod.core.settings.SubScreenFragment, android.preference.PreferenceFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        addPreferencesFromResource(R.xml.prefs_screen_debug);
        if (!Settings.HAS_UI_TO_ACCEPT_TYPED_WORD) {
            m4946a("pref_show_ui_to_accept_typed_word");
        }
        Resources resources = getResources();
        m4906d();
        m4905c("pref_key_preview_show_up_duration", resources.getInteger(R.integer.config_key_preview_show_up_duration));
        m4905c("pref_key_preview_dismiss_duration", resources.getInteger(R.integer.config_key_preview_dismiss_duration));
        m4899a("pref_key_preview_show_up_start_x_scale", R.fraction.config_key_preview_show_up_start_scale);
        m4899a("pref_key_preview_show_up_start_y_scale", R.fraction.config_key_preview_show_up_start_scale);
        m4899a("pref_key_preview_dismiss_end_x_scale", R.fraction.config_key_preview_dismiss_end_scale);
        m4899a("pref_key_preview_dismiss_end_y_scale", R.fraction.config_key_preview_dismiss_end_scale);
        m4947a("pref_slideboard_key_longpress_timeout", R.integer.config_default_slideboard_longpress_key_timeout, R.string.abbreviation_unit_milliseconds);
        m4907e();
        m4908f();
        m4909g();
        m4910h();
        m4947a("pref_key_horizontal_swipe_theta", R.integer.config_default_horizontal_swipe_theta, R.string.abbreviation_unit_degrees);
        m4947a("pref_key_vertical_swipe_theta", R.integer.config_default_vertical_swipe_theta, R.string.abbreviation_unit_degrees);
        m4947a("pref_key_fast_horizontal_swipe_min_x", R.integer.config_default_fast_horizontal_swipe_min_x, R.string.abbreviation_unit_density_independent_pixels);
        m4947a("pref_key_fast_horizontal_swipe_min_velocity", R.integer.config_default_fast_horizontal_swipe_min_velocity, R.string.abbreviation_unit_density_independent_pixels_per_second);
        m4947a("pref_key_slow_horizontal_swipe_min_x", R.integer.config_default_slow_horizontal_swipe_min_x, R.string.abbreviation_unit_density_independent_pixels);
        m4947a("pref_key_slow_horizontal_swipe_min_velocity", R.integer.config_default_slow_horizontal_swipe_min_velocity, R.string.abbreviation_unit_density_independent_pixels_per_second);
        m4947a("pref_key_fast_vertical_swipe_min_y", R.integer.config_default_fast_vertical_swipe_min_y, R.string.abbreviation_unit_density_independent_pixels);
        m4947a("pref_key_fast_vertical_swipe_min_velocity", R.integer.config_default_fast_vertical_swipe_min_velocity, R.string.abbreviation_unit_density_independent_pixels_per_second);
        m4947a("pref_key_slow_vertical_swipe_min_y", R.integer.config_default_slow_vertical_swipe_min_y, R.string.abbreviation_unit_density_independent_pixels);
        m4947a("pref_key_slow_vertical_swipe_min_velocity", R.integer.config_default_slow_vertical_swipe_min_velocity, R.string.abbreviation_unit_density_independent_pixels_per_second);
        m4947a("pref_key_flow_mode_vertical_swipe_min_y", R.integer.config_default_flow_mode_vertical_swipe_min_y, R.string.abbreviation_unit_density_independent_pixels);
        m4947a("pref_key_flow_mode_vertical_swipe_min_velocity", R.integer.config_default_flow_mode_vertical_swipe_min_velocity, R.string.abbreviation_unit_density_independent_pixels_per_second);
        m4947a("pref_key_swipe_gesture_timeout", R.integer.config_default_swipe_gesture_timeout, R.string.abbreviation_unit_milliseconds);
        m4899a("pref_key_horizontal_cursor_tap_region_height_scale", R.fraction.config_default_horizontal_cursor_tap_region_height_scale);
        m4899a("pref_key_horizontal_cursor_tap_region_width_scale", R.fraction.config_default_horizontal_cursor_tap_region_width_scale);
        m4899a("pref_key_vertical_cursor_tap_region_height_scale", R.fraction.config_default_vertical_cursor_tap_region_height_scale);
        m4899a("pref_key_vertical_cursor_tap_region_width_scale", R.fraction.config_default_vertical_cursor_tap_region_width_scale);
        m4947a("pref_key_scroll_horizontal_distance_for_cursor_move", R.integer.config_default_horizontal_scroll_distance_for_cursor_move, R.string.abbreviation_unit_density_independent_pixels);
        m4947a("pref_key_scroll_horizontal_distance_for_accents_change", R.integer.config_default_horizontal_scroll_distance_for_accents_change, R.string.abbreviation_unit_density_independent_pixels);
        m4947a("pref_key_scroll_vertical_distance_for_cursor_move", R.integer.config_default_vertical_scroll_distance_for_cursor_move, R.string.abbreviation_unit_density_independent_pixels);
        m4947a("pref_key_scroll_single_line_vertical_distance_for_cursor_move", R.integer.config_default_vertical_scroll_distance_for_cursor_move, R.string.abbreviation_unit_density_independent_pixels);
        m4947a("pref_key_scroll_cursor_move_max_speed_multiplier", R.integer.config_default_max_cursor_move_speed_multiplier, R.string.abbreviation_unitless_number);
        m4947a("pref_key_scroll_accents_change_max_speed_multiplier", R.integer.config_default_max_accents_move_speed_multiplier, R.string.abbreviation_unitless_number);
        m4947a("pref_key_cursor_move_velocity_for_max_speed_multiplier", R.integer.config_default_velocity_for_max_cursor_move_speed, R.string.abbreviation_unit_density_independent_pixels_per_second);
        m4947a("pref_in_letter_max_swipe_to_word_distance", R.integer.config_default_in_letter_max_swipe_to_word_distance, R.string.abbreviation_unit_density_independent_pixels);
        m4899a("pref_uim_active_edge_opacity", R.fraction.config_uim_active_edge_opacity);
        m4947a("pref_uim_active_edge_width", R.integer.config_uim_default_active_edge_width, R.string.abbreviation_unit_density_independent_pixels);
        m4899a("pref_uim_min_show_threshold_for_triggering_action", R.fraction.config_uim_min_show_threshold_for_triggering_action);
        m4947a("pref_uim_focus_move_delay", R.integer.config_uim_default_focus_move_delay, R.string.abbreviation_unit_milliseconds);
        m4947a("pref_korean_double_consonant_resolution_delay", R.integer.config_default_korean_double_consonant_resolution_delay, R.string.abbreviation_unit_milliseconds);
        Preference preferenceFindPreference = getPreferenceManager().findPreference("pref_clear_tutorial_data");
        if (preferenceFindPreference != null) {
            preferenceFindPreference.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.blackberry.inputmethod.core.settings.DebugSettingsFragment.1
                @Override // android.preference.Preference.OnPreferenceClickListener
                public boolean onPreferenceClick(Preference preference) {
                    DebugSettingsFragment.this.m4911i();
                    return true;
                }
            });
        }
        Preference preferenceFindPreference2 = getPreferenceManager().findPreference("pref_clear_setting_data");
        if (preferenceFindPreference2 != null) {
            preferenceFindPreference2.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.blackberry.inputmethod.core.settings.DebugSettingsFragment.3
                @Override // android.preference.Preference.OnPreferenceClickListener
                public boolean onPreferenceClick(Preference preference) {
                    DebugSettingsFragment.this.m4912j();
                    return true;
                }
            });
        }
        Preference preferenceFindPreference3 = findPreference("pref_lm_email_intent_key");
        if (preferenceFindPreference3 != null) {
            preferenceFindPreference3.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.blackberry.inputmethod.core.settings.DebugSettingsFragment.4
                @Override // android.preference.Preference.OnPreferenceClickListener
                public boolean onPreferenceClick(Preference preference) {
                    DebugSettingsFragment.this.getActivity().sendBroadcast(new Intent("com.blackberry.inputmethod.swiftkey.DynamicLearningManager.EMAIL_INTENT"));
                    return true;
                }
            });
        }
        getActivity().setTitle(getResources().getString(R.string.prefs_debug_mode));
        this.mServiceNeedsRestart = false;
        this.mDebugMode = (TwoStatePreference) findPreference("debug_mode");
        m4900b();
        m4904c();
    }

    @Override // android.preference.PreferenceFragment, android.app.Fragment
    public void onStop() {
        super.onStop();
        if (this.mServiceNeedsRestart) {
            Process.killProcess(Process.myPid());
        }
    }

    @Override // com.blackberry.inputmethod.core.settings.SubScreenFragment, android.app.Fragment
    public void onResume() {
        super.onResume();
        getActivity().getActionBar().setTitle(R.string.prefs_debug_mode);
    }

    @Override // com.blackberry.inputmethod.core.settings.SubScreenFragment, android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        TwoStatePreference twoStatePreference;
        if (str.equals("debug_mode") && (twoStatePreference = this.mDebugMode) != null) {
            twoStatePreference.setChecked(sharedPreferences.getBoolean("debug_mode", false));
            m4900b();
            this.mServiceNeedsRestart = true;
        } else if (str.equals("force_non_distinct_multitouch") || str.equals("force_physical_keyboard_special_key")) {
            this.mServiceNeedsRestart = true;
        } else if (str.equals("pref_key_allow_horizontal_cursor_beyond_field")) {
            m4904c();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m4900b() {
        boolean zIsChecked = this.mDebugMode.isChecked();
        String string = getString(R.string.version_text, new Object[]{ApplicationUtils.getVersionName(getActivity())});
        if (!zIsChecked) {
            this.mDebugMode.setTitle(string);
            this.mDebugMode.setSummary((CharSequence) null);
        } else {
            this.mDebugMode.setTitle(getString(R.string.prefs_debug_mode));
            this.mDebugMode.setSummary(string);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m4904c() {
        Preference preferenceFindPreference;
        TwoStatePreference twoStatePreference = (TwoStatePreference) findPreference("pref_key_allow_horizontal_cursor_beyond_field");
        if (twoStatePreference == null || (preferenceFindPreference = findPreference("pref_key_allow_batched_cursor_move")) == null) {
            return;
        }
        preferenceFindPreference.setEnabled(!twoStatePreference.isChecked());
    }

    /* JADX INFO: renamed from: a */
    private void m4899a(String str, final int i) {
        final SharedPreferences sharedPreferencesA = getSharedPreferences();
        final Resources resources = getResources();
        SeekBarDialogPreference seekBarDialogPreference = (SeekBarDialogPreference) findPreference(str);
        if (seekBarDialogPreference == null) {
            return;
        }
        seekBarDialogPreference.setInterface(new SeekBarDialogPreference.ValueProxy() { // from class: com.blackberry.inputmethod.core.settings.DebugSettingsFragment.5
            /* JADX INFO: renamed from: a */
            private int m4913a(float f) {
                return (int) (f * 100.0f);
            }

            /* JADX INFO: renamed from: c */
            private float m4914c(int i2) {
                return i2 / 100.0f;
            }

            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: b */
            public void feedbackValue(int i2) {
            }

            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: a */
            public void writeValue(int i2, String str2) {
                sharedPreferencesA.edit().putFloat(str2, m4914c(i2)).apply();
            }

            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: a */
            public void writeDefaultValue(String str2) {
                sharedPreferencesA.edit().remove(str2).apply();
            }

            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: b */
            public int mo4918b(String str2) {
                return m4913a(Settings.m5000c(sharedPreferencesA, resources, str2, i));
            }

            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: c */
            public int mo4920c(String str2) {
                return m4913a(ResourceUtils.getFloatFromFraction(resources, i));
            }

            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: a */
            public String getValueText(int i2) {
                return i2 < 0 ? resources.getString(R.string.settings_system_default) : resources.getString(R.string.abbreviation_unit_percent, Integer.valueOf(i2));
            }
        });
    }

    /* JADX INFO: renamed from: d */
    private void m4906d() {
        m4903b("pref_key_longpress_timeout", R.integer.config_default_longpress_key_timeout);
    }

    /* JADX INFO: renamed from: e */
    private void m4907e() {
        m4903b("pref_CKB_gesture_suppression_timeout", R.integer.config_default_CKB_swipe_gesture_suppression_timeout);
    }

    /* JADX INFO: renamed from: f */
    private void m4908f() {
        m4903b("pref_VKB_gesture_suppression_timeout", R.integer.config_default_VKB_swipe_gesture_suppression_timeout);
    }

    /* JADX INFO: renamed from: g */
    private void m4909g() {
        m4903b("pref_accent_selection_suppression_timeout", R.integer.config_default_accent_selection_suppression_timeout);
    }

    /* JADX INFO: renamed from: h */
    private void m4910h() {
        m4903b("pref_doubletap_suppression_timeout", R.integer.config_default_doubletap_suppression_timeout);
    }

    /* JADX INFO: renamed from: b */
    private void m4903b(final String str, final int i) {
        final SharedPreferences sharedPreferencesA = getSharedPreferences();
        final Resources resources = getResources();
        SeekBarDialogPreference seekBarDialogPreference = (SeekBarDialogPreference) findPreference(str);
        if (seekBarDialogPreference == null) {
            return;
        }
        seekBarDialogPreference.setInterface(new SeekBarDialogPreference.ValueProxy() { // from class: com.blackberry.inputmethod.core.settings.DebugSettingsFragment.6
            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: b */
            public void feedbackValue(int i2) {
            }

            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: a */
            public void writeValue(int i2, String str2) {
                sharedPreferencesA.edit().putInt(str2, i2).apply();
            }

            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: a */
            public void writeDefaultValue(String str2) {
                sharedPreferencesA.edit().remove(str2).apply();
            }

            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: b */
            public int mo4918b(String str2) {
                return Settings.m4976a(sharedPreferencesA, resources, str, i);
            }

            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: c */
            public int mo4920c(String str2) {
                return Settings.m4978a(resources, i);
            }

            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: a */
            public String getValueText(int i2) {
                return resources.getString(R.string.abbreviation_unit_milliseconds, Integer.valueOf(i2));
            }
        });
    }

    /* JADX INFO: renamed from: c */
    private void m4905c(String str, final int i) {
        final SharedPreferences sharedPreferencesA = getSharedPreferences();
        final Resources resources = getResources();
        SeekBarDialogPreference seekBarDialogPreference = (SeekBarDialogPreference) findPreference(str);
        if (seekBarDialogPreference == null) {
            return;
        }
        seekBarDialogPreference.setInterface(new SeekBarDialogPreference.ValueProxy() { // from class: com.blackberry.inputmethod.core.settings.DebugSettingsFragment.7
            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: b */
            public void feedbackValue(int i2) {
            }

            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: a */
            public void writeValue(int i2, String str2) {
                sharedPreferencesA.edit().putInt(str2, i2).apply();
            }

            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: a */
            public void writeDefaultValue(String str2) {
                sharedPreferencesA.edit().remove(str2).apply();
            }

            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: b */
            public int mo4918b(String str2) {
                return Settings.readKeyPreviewAnimationDuration(sharedPreferencesA, str2, i);
            }

            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: c */
            public int mo4920c(String str2) {
                return i;
            }

            @Override // com.blackberry.inputmethod.core.settings.SeekBarDialogPreference.ValueProxy
            /* JADX INFO: renamed from: a */
            public String getValueText(int i2) {
                return resources.getString(R.string.abbreviation_unit_milliseconds, Integer.valueOf(i2));
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m4897a(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("shared_pref", 0).edit();
        editorEdit.clear();
        editorEdit.apply();
        C1105m c1105mM7822a = C1105m.m7822a();
        if (c1105mM7822a != null) {
            c1105mM7822a.m7845s(context);
        }
        AutoFillIntegrator.m6423a(context).m6435g();
    }

    @SuppressLint({"CommitPrefEdits"})
    /* JADX INFO: renamed from: b */
    public static void m4901b(Context context) {
        PreferenceManager.getDefaultSharedPreferences(context).edit().clear().commit();
        context.getSharedPreferences(C0807g.m5207b(context), 0).edit().clear().commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m4911i() {
        new AlertDialog.Builder(getActivity()).setTitle(R.string.prefs_clear_tutorial_data).setMessage(R.string.prefs_clear_tutorial_data_msg).setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() { // from class: com.blackberry.inputmethod.core.settings.DebugSettingsFragment.9
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                DebugSettingsFragment.m4897a(DebugSettingsFragment.this.getActivity());
            }
        }).setNegativeButton(android.R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.blackberry.inputmethod.core.settings.DebugSettingsFragment.8
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public void m4912j() {
        new AlertDialog.Builder(getActivity()).setTitle(R.string.prefs_clear_setting_data).setMessage(R.string.prefs_clear_setting_data_msg).setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() { // from class: com.blackberry.inputmethod.core.settings.DebugSettingsFragment.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                DebugSettingsFragment.m4901b(DebugSettingsFragment.this.getActivity());
            }
        }).setNegativeButton(android.R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.blackberry.inputmethod.core.settings.DebugSettingsFragment.10
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
            }
        }).show();
    }
}
