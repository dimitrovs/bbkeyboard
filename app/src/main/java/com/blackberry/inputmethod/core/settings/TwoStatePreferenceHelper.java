package com.blackberry.inputmethod.core.settings;

import android.preference.CheckBoxPreference;
import android.preference.Preference;
import android.preference.PreferenceGroup;
import android.preference.SwitchPreference;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.settings.i */
/* JADX INFO: loaded from: classes.dex */
public final class TwoStatePreferenceHelper {
    /* JADX INFO: renamed from: a */
    public static void m5216a(PreferenceGroup preferenceGroup) {
        m5217b(preferenceGroup);
    }

    /* JADX INFO: renamed from: b */
    private static void m5217b(PreferenceGroup preferenceGroup) {
        ArrayList arrayList = new ArrayList();
        int preferenceCount = preferenceGroup.getPreferenceCount();
        for (int i = 0; i < preferenceCount; i++) {
            arrayList.add(preferenceGroup.getPreference(i));
        }
        preferenceGroup.removeAll();
        for (int i2 = 0; i2 < preferenceCount; i2++) {
            Preference preference = (Preference) arrayList.get(i2);
            if (preference instanceof CheckBoxPreference) {
                addSwitchPreferenceBasedOnCheckBoxPreference((CheckBoxPreference) preference, preferenceGroup);
            } else {
                preferenceGroup.addPreference(preference);
                if (preference instanceof PreferenceGroup) {
                    m5217b((PreferenceGroup) preference);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    static void addSwitchPreferenceBasedOnCheckBoxPreference(CheckBoxPreference checkBoxPreference, PreferenceGroup preferenceGroup) {
        SwitchPreference switchPreference = new SwitchPreference(checkBoxPreference.getContext());
        switchPreference.setTitle(checkBoxPreference.getTitle());
        switchPreference.setKey(checkBoxPreference.getKey());
        switchPreference.setOrder(checkBoxPreference.getOrder());
        switchPreference.setPersistent(checkBoxPreference.isPersistent());
        switchPreference.setEnabled(checkBoxPreference.isEnabled());
        switchPreference.setChecked(checkBoxPreference.isChecked());
        switchPreference.setSummary(checkBoxPreference.getSummary());
        switchPreference.setSummaryOn(checkBoxPreference.getSummaryOn());
        switchPreference.setSummaryOff(checkBoxPreference.getSummaryOff());
        switchPreference.setSwitchTextOn("");
        switchPreference.setSwitchTextOff("");
        preferenceGroup.addPreference(switchPreference);
        switchPreference.setDependency(checkBoxPreference.getDependency());
    }
}
