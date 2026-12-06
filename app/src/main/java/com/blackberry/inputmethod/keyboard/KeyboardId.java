package com.blackberry.inputmethod.keyboard;

import android.text.TextUtils;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodSubtype;
import com.blackberry.inputmethod.compat.EditorInfoCompatUtils;
import com.blackberry.inputmethod.core.utils.C0902v;
import com.blackberry.inputmethod.core.utils.SubtypeLocaleUtils;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.g */
/* JADX INFO: loaded from: classes.dex */
public final class KeyboardId {
    // Restored: compile-time constant that was inlined and stripped from the released build.
    public static final int ELEMENT_EMOJI_RECENTS = 12;

    /* JADX INFO: renamed from: a */
    public final InputMethodSubtype mSubtype;

    /* JADX INFO: renamed from: b */
    public final Locale mLocale;

    /* JADX INFO: renamed from: c */
    public final int mWidth;

    /* JADX INFO: renamed from: d */
    public final int mHeight;

    /* JADX INFO: renamed from: e */
    public final int mMode;

    /* JADX INFO: renamed from: f */
    public final int mElementId;

    /* JADX INFO: renamed from: g */
    public final EditorInfo mEditorInfo;

    /* JADX INFO: renamed from: h */
    public final boolean f5547h;

    /* JADX INFO: renamed from: i */
    public final boolean f5548i;

    /* JADX INFO: renamed from: j */
    public final boolean f5549j;

    /* JADX INFO: renamed from: k */
    public final boolean f5550k;

    /* JADX INFO: renamed from: l */
    public final boolean f5551l;

    /* JADX INFO: renamed from: m */
    public final String f5552m;

    /* JADX INFO: renamed from: n */
    private final int mHashCode;

    /* JADX INFO: renamed from: a */
    public static String m6701a(int i) {
        switch (i) {
            case 0:
                return "alphabet";
            case 1:
                return "alphabetManualShifted";
            case 2:
                return "alphabetAutomaticShifted";
            case 3:
                return "alphabetShiftLocked";
            case 4:
                return "alphabetShiftLockShifted";
            case 5:
                return "symbols0";
            case 6:
                return "symbols1";
            case 7:
                return "symbols2";
            case 8:
                return "symbolsCustom";
            case 9:
                return "phone";
            case 10:
                return "phoneSymbols";
            case 11:
                return "number";
            case 12:
                return "emojiRecents";
            default:
                switch (i) {
                    case 35:
                        return "uri";
                    case 36:
                        return "password";
                    case 37:
                        return "postal";
                    case 38:
                        return "unifiedInputMenu";
                    case 39:
                        return "arrows";
                    case 40:
                        return "passwordKeeper";
                    case 41:
                        return "numberSubPanel";
                    default:
                        switch (i) {
                            case 100:
                                return "alphabetPkb";
                            case 101:
                                return "alphabetManualShiftedPkb";
                            case 102:
                                return "alphabetAutomaticShiftedPkb";
                            case 103:
                                return "alphabetShiftLockedPkb";
                            case 104:
                                return "alphabetShiftLockShiftedPkb";
                            case 105:
                                return "symbols0Pkb";
                            case 106:
                                return "symbols1Pkb";
                            case 107:
                                return "symbols2Pkb";
                            case 108:
                                return "symbolsPkbCustom";
                            case 109:
                                return "phonePkb";
                            case 110:
                                return "phoneSymbolsPkb";
                            case 111:
                                return "numberPkb";
                            default:
                                switch (i) {
                                    case 135:
                                        return "uriPkb";
                                    case 136:
                                        return "passwordPkb";
                                    case 137:
                                        return "postalPkb";
                                    case 138:
                                        return "unifiedInputMenuPkb";
                                    case 139:
                                        return "arrowsPkb";
                                    case 140:
                                        return "passwordKeeperPkb";
                                    case 141:
                                        return "numberSubPanelPkb";
                                    default:
                                        return null;
                                }
                        }
                }
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m6703b(int i) {
        switch (i) {
            case 0:
                return "text";
            case 1:
                return "url";
            case 2:
                return "email";
            case 3:
                return "im";
            case 4:
                return "phone";
            case 5:
                return "number";
            case 6:
                return "date";
            case 7:
                return "time";
            case 8:
                return "datetime";
            case 9:
                return "lowerRightCornerIsEnterKey";
            case 10:
                return "postal";
            case 11:
                return "password";
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: d */
    private static boolean m6706d(int i) {
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
                return true;
            default:
                switch (i) {
                    case 35:
                    case 36:
                    case 37:
                        return true;
                    default:
                        return false;
                }
        }
    }

    /* JADX INFO: renamed from: e */
    private static boolean m6707e(int i) {
        switch (i) {
            case 5:
            case 6:
            case 7:
            case 8:
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: f */
    private static boolean m6708f(int i) {
        switch (i) {
            case 100:
            case 101:
            case 102:
            case 103:
            case 104:
                return true;
            default:
                switch (i) {
                    case 135:
                    case 136:
                    case 137:
                        return true;
                    default:
                        return false;
                }
        }
    }

    public KeyboardId(int i, KeyboardLayoutSet.Params params) {
        this.mSubtype = params.mSubtype;
        this.mLocale = SubtypeLocaleUtils.getSubtypeLocale(this.mSubtype);
        this.mWidth = params.mKeyboardWidth;
        this.mHeight = params.mKeyboardHeight;
        this.mMode = params.mMode;
        this.mElementId = i;
        this.mEditorInfo = params.mEditorInfo;
        this.f5547h = params.f5577g;
        this.f5548i = params.f5576f;
        this.f5549j = params.f5578h;
        this.f5550k = params.f5579i;
        this.f5551l = params.f5580j;
        this.f5552m = this.mEditorInfo.actionLabel != null ? this.mEditorInfo.actionLabel.toString() : null;
        this.mHashCode = computeHashCode(this);
    }

    /* JADX INFO: renamed from: a */
    private static int computeHashCode(KeyboardId keyboardId) {
        return Arrays.hashCode(new Object[]{Integer.valueOf(keyboardId.mElementId), Integer.valueOf(keyboardId.mMode), Integer.valueOf(keyboardId.mWidth), Integer.valueOf(keyboardId.mHeight), Boolean.valueOf(keyboardId.m6714f()), Boolean.valueOf(keyboardId.f5547h), Boolean.valueOf(keyboardId.f5548i), Boolean.valueOf(keyboardId.f5549j), Boolean.valueOf(keyboardId.f5550k), Boolean.valueOf(keyboardId.f5551l), Boolean.valueOf(keyboardId.m6718j()), Integer.valueOf(keyboardId.imeAction()), keyboardId.f5552m, Boolean.valueOf(keyboardId.m6712d()), Boolean.valueOf(keyboardId.m6713e()), Boolean.valueOf(keyboardId.isNoPersonalizedLearning()), keyboardId.mSubtype});
    }

    /* JADX INFO: renamed from: b */
    private boolean m6704b(KeyboardId keyboardId) {
        if (keyboardId == this) {
            return true;
        }
        return keyboardId.mElementId == this.mElementId && keyboardId.mMode == this.mMode && keyboardId.mWidth == this.mWidth && keyboardId.mHeight == this.mHeight && keyboardId.m6714f() == m6714f() && keyboardId.f5547h == this.f5547h && keyboardId.f5548i == this.f5548i && keyboardId.f5549j == this.f5549j && keyboardId.f5550k == this.f5550k && keyboardId.f5551l == this.f5551l && keyboardId.m6718j() == m6718j() && keyboardId.imeAction() == imeAction() && TextUtils.equals(keyboardId.f5552m, this.f5552m) && keyboardId.m6712d() == m6712d() && keyboardId.m6713e() == m6713e() && keyboardId.isNoPersonalizedLearning() == isNoPersonalizedLearning() && keyboardId.mSubtype.equals(this.mSubtype);
    }

    /* JADX INFO: renamed from: a */
    public boolean m6709a() {
        return m6706d(this.mElementId);
    }

    /* JADX INFO: renamed from: b */
    public boolean m6710b() {
        return m6707e(this.mElementId);
    }

    /* JADX INFO: renamed from: c */
    public boolean m6711c() {
        return m6708f(this.mElementId);
    }

    /**
     * Not in the original app: true when the text field asked keyboards not to learn from it
     * (EditorInfo.IME_FLAG_NO_PERSONALIZED_LEARNING, set for example by browsers' private tabs).
     * Part of equals/hashCode so that a cached keyboard is not reused across the two kinds of field.
     */
    public boolean isNoPersonalizedLearning() {
        return com.blackberry.inputmethod.core.IncognitoMode.isRequestedBy(this.mEditorInfo);
    }

    /* JADX INFO: renamed from: d */
    public boolean m6712d() {
        return (this.mEditorInfo.imeOptions & 134217728) != 0 || imeAction() == 5;
    }

    /* JADX INFO: renamed from: e */
    public boolean m6713e() {
        return (this.mEditorInfo.imeOptions & 67108864) != 0 || imeAction() == 7;
    }

    /* JADX INFO: renamed from: f */
    public boolean m6714f() {
        int i = this.mEditorInfo.inputType;
        return C0902v.m5772e(i) || C0902v.m5773f(i);
    }

    /* JADX INFO: renamed from: g */
    public boolean m6715g() {
        return C0902v.m5779l(this.mEditorInfo.inputType);
    }

    /* JADX INFO: renamed from: h */
    public boolean m6716h() {
        return C0902v.m5778k(this.mEditorInfo.inputType);
    }

    /* JADX INFO: renamed from: i */
    public boolean m6717i() {
        return C0902v.m5780m(this.mEditorInfo.inputType);
    }

    /* JADX INFO: renamed from: j */
    public boolean m6718j() {
        return (this.mEditorInfo.inputType & 131072) != 0;
    }

    /* JADX INFO: renamed from: k */
    public int imeAction() {
        return C0902v.m5766a(this.mEditorInfo);
    }

    public boolean equals(Object obj) {
        return (obj instanceof KeyboardId) && m6704b((KeyboardId) obj);
    }

    public int hashCode() {
        return this.mHashCode;
    }

    public String toString() {
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[16];
        objArr[0] = m6701a(this.mElementId);
        objArr[1] = this.mLocale;
        objArr[2] = this.mSubtype.getExtraValueOf("KeyboardLayoutSet");
        objArr[3] = Integer.valueOf(this.mWidth);
        objArr[4] = Integer.valueOf(this.mHeight);
        objArr[5] = m6703b(this.mMode);
        objArr[6] = m6705c(imeAction());
        objArr[7] = m6712d() ? " navigateNext" : "";
        objArr[8] = m6713e() ? " navigatePrevious" : "";
        objArr[9] = this.f5547h ? " clobberSettingsKey" : "";
        objArr[10] = m6714f() ? " passwordInput" : "";
        objArr[11] = this.f5548i ? "" : " voiceDictationKeyDisabled";
        objArr[12] = this.f5549j ? " languageSwitchKeyEnabled" : "";
        objArr[13] = this.f5550k ? " languageQuickSwitchKeyEnabled" : "";
        objArr[14] = this.f5551l ? "" : " inputBoardBarDisabled";
        objArr[15] = m6718j() ? " isMultiLine" : "";
        return String.format(locale, "[%s %s:%s %dx%d %s %s%s%s%s%s%s%s%s%s%s]", objArr);
    }

    /* JADX INFO: renamed from: a */
    public static boolean equivalentEditorInfoForKeyboard(EditorInfo editorInfo, EditorInfo editorInfo2) {
        if (editorInfo == null && editorInfo2 == null) {
            return true;
        }
        return editorInfo != null && editorInfo2 != null && editorInfo.inputType == editorInfo2.inputType && editorInfo.imeOptions == editorInfo2.imeOptions && TextUtils.equals(editorInfo.privateImeOptions, editorInfo2.privateImeOptions);
    }

    /* JADX INFO: renamed from: c */
    public static String m6705c(int i) {
        return i == 256 ? "actionCustomLabel" : EditorInfoCompatUtils.m3922b(i);
    }

    /* JADX INFO: renamed from: l */
    public boolean m6720l() {
        int i = this.mElementId;
        return (i == 38 || i == 138) ? false : true;
    }
}
