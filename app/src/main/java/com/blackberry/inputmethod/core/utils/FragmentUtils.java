package com.blackberry.inputmethod.core.utils;

import com.blackberry.inputmethod.core.enterprise.WorkLearnedWords;
import com.blackberry.inputmethod.core.multilanguageinput.MultiLanguageInputSettings;
import com.blackberry.inputmethod.core.multilanguageinput.SubtypeWizard;
import com.blackberry.inputmethod.core.p053a.FragmentC0663a;
import com.blackberry.inputmethod.core.settings.AdvancedSettingsFragment;
import com.blackberry.inputmethod.core.settings.CKBGestureSettingsFragment;
import com.blackberry.inputmethod.core.settings.CorrectionSettingsFragment;
import com.blackberry.inputmethod.core.settings.DebugSettingsFragment;
import com.blackberry.inputmethod.core.settings.GestureSettingsFragment;
import com.blackberry.inputmethod.core.settings.MultiLingualSettingsFragment;
import com.blackberry.inputmethod.core.settings.PreferencesSettingsFragment;
import com.blackberry.inputmethod.core.settings.SettingsFragment;
import com.blackberry.inputmethod.core.settings.ShakeSettingsFragment;
import com.blackberry.inputmethod.core.settings.SlideboardSettingsFragment;
import com.blackberry.inputmethod.core.settings.StatsFragment;
import com.blackberry.inputmethod.core.settings.SymbolCustomizationFragment;
import com.blackberry.inputmethod.core.settings.VoiceInputSettingsFragment;
import com.blackberry.inputmethod.core.settings.WordListSettingsFragment;
import com.blackberry.inputmethod.core.settings.customsymbolpage.CustomSymbolPagePkbFragment;
import com.blackberry.inputmethod.core.settings.customsymbolpage.CustomSymbolPageVkbFragment;
import com.blackberry.inputmethod.core.settings.customsymbolpage.CustomizeSlideBoardFragment;
import com.blackberry.inputmethod.core.spellcheck.SpellCheckerSettingsFragment;
import com.blackberry.inputmethod.core.userdictionary.ListFragmentC0856f;
import com.blackberry.inputmethod.core.userdictionary.UserDictionaryAddWordFragment;
import com.blackberry.inputmethod.core.userdictionary.UserDictionaryLearnedWords;
import com.blackberry.inputmethod.core.userdictionary.UserDictionaryList;
import com.blackberry.inputmethod.core.userdictionary.UserDictionaryLocalePicker;
import java.util.HashSet;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.s */
/* JADX INFO: loaded from: classes.dex */
public class FragmentUtils {

    /* JADX INFO: renamed from: a */
    private static final HashSet<String> f4567a = new HashSet<>();

    static {
        f4567a.add(FragmentC0663a.class.getName());
        f4567a.add(PreferencesSettingsFragment.class.getName());
        f4567a.add(MultiLingualSettingsFragment.class.getName());
        f4567a.add(GestureSettingsFragment.class.getName());
        f4567a.add(CorrectionSettingsFragment.class.getName());
        f4567a.add(AdvancedSettingsFragment.class.getName());
        f4567a.add(DebugSettingsFragment.class.getName());
        f4567a.add(SettingsFragment.class.getName());
        f4567a.add(SpellCheckerSettingsFragment.class.getName());
        f4567a.add(UserDictionaryAddWordFragment.class.getName());
        f4567a.add(UserDictionaryLearnedWords.class.getName());
        f4567a.add(UserDictionaryList.class.getName());
        f4567a.add(UserDictionaryLocalePicker.class.getName());
        f4567a.add(ListFragmentC0856f.class.getName());
        f4567a.add(MultiLanguageInputSettings.class.getName());
        f4567a.add(SubtypeWizard.class.getName());
        f4567a.add(SymbolCustomizationFragment.class.getName());
        f4567a.add(CustomSymbolPageVkbFragment.class.getName());
        f4567a.add(CustomSymbolPagePkbFragment.class.getName());
        f4567a.add(StatsFragment.class.getName());
        f4567a.add(WorkLearnedWords.class.getName());
        f4567a.add(WordListSettingsFragment.class.getName());
        f4567a.add(ShakeSettingsFragment.class.getName());
        f4567a.add(VoiceInputSettingsFragment.class.getName());
        f4567a.add(SlideboardSettingsFragment.class.getName());
        f4567a.add(CustomizeSlideBoardFragment.class.getName());
        f4567a.add(CKBGestureSettingsFragment.class.getName());
    }

    /* JADX INFO: renamed from: a */
    public static boolean isValidFragment(String str) {
        return f4567a.contains(str);
    }
}
