package com.blackberry.inputmethod.core;

import android.preference.PreferenceManager;
import android.util.Log;
import android.view.inputmethod.EditorInfo;
import com.blackberry.inputmethod.compat.EditorInfoCompatUtils;
import com.blackberry.inputmethod.core.utils.C0860aa;
import com.blackberry.inputmethod.core.utils.C0902v;
import com.blackberry.inputmethod.core.utils.StringUtils;
import java.util.Locale;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.l */
/* JADX INFO: loaded from: classes.dex */
public final class InputAttributes {

    /* JADX INFO: renamed from: l */
    private static final String f3631l = "l";

    /* JADX INFO: renamed from: a */
    public final String f3632a;

    /* JADX INFO: renamed from: b */
    public final boolean f3633b;

    /* JADX INFO: renamed from: c */
    public final boolean f3634c;

    /* JADX INFO: renamed from: d */
    public final boolean f3635d;

    /* JADX INFO: renamed from: e */
    public final boolean f3636e;

    /* JADX INFO: renamed from: f */
    public final boolean f3637f;

    /* JADX INFO: renamed from: g */
    public final boolean f3638g;

    /* JADX INFO: renamed from: h */
    public final boolean f3639h;

    /* JADX INFO: renamed from: i */
    public final boolean f3640i;

    /* JADX INFO: renamed from: j */
    public final boolean f3641j;

    /* JADX INFO: renamed from: k */
    public final boolean f3642k;

    /* JADX INFO: renamed from: m */
    private final int mInputType;

    /* JADX INFO: renamed from: n */
    private final EditorInfo mEditorInfo;

    /* JADX INFO: renamed from: o */
    private final String mPackageNameForPrivateImeOptions;

    /**
     * Not in the original app. Setting "Follow app hints for predictions". Off (the default):
     * predictions are offered in every text field except password fields, also where the app
     * asks for none (TYPE_TEXT_FLAG_NO_SUGGESTIONS, address, e-mail and filter fields). On: such
     * fields get no predictions, as in the original app.
     */
    public static final String PREF_RESPECT_APP_HINTS = "pref_respect_app_prediction_hints";

    private static boolean respectsAppHints() {
        try {
            return PreferenceManager.getDefaultSharedPreferences(ImeApplication.m4208a()).getBoolean(PREF_RESPECT_APP_HINTS, false);
        } catch (RuntimeException e) {
            return true;  // settings not readable (device still locked): behave as the original
        }
    }

    public InputAttributes(EditorInfo editorInfo, boolean z, String str, Locale locale) {
        this.mEditorInfo = editorInfo;
        this.mPackageNameForPrivateImeOptions = str;
        this.f3632a = editorInfo != null ? editorInfo.packageName : null;
        boolean z2 = false;
        int i = editorInfo != null ? editorInfo.inputType : 0;
        int i2 = i & 15;
        this.mInputType = i;
        this.f3634c = C0902v.m5772e(i) || C0902v.m5773f(i);
        if (i2 != 1 && i != 32) {
            if (editorInfo == null) {
                Log.w(f3631l, "No editor info for this field. Bug?");
            } else if (i == 0) {
                Log.i(f3631l, "InputType.TYPE_NULL is specified");
            } else if (i2 == 0) {
                Log.w(f3631l, String.format("Unexpected input class: inputType=0x%08x imeOptions=0x%08x", Integer.valueOf(i), Integer.valueOf(editorInfo.imeOptions)));
            }
            this.f3635d = false;
            this.f3636e = false;
            this.f3637f = false;
            this.f3638g = false;
            this.f3633b = false;
            this.f3639h = false;
            this.f3640i = false;
            this.f3641j = false;
            this.f3642k = false;
            return;
        }
        int i3 = i & 4080;
        boolean z3 = (524288 & i) != 0;
        boolean z4 = (131072 & i) != 0;
        boolean z5 = (32768 & i) != 0;
        boolean z6 = (65536 & i) != 0;
        boolean zHasFlagForceAscii = EditorInfoCompatUtils.hasFlagForceAscii(editorInfo.imeOptions);
        boolean respectHints = respectsAppHints();
        // shouldShowSuggestions. Password fields never get predictions, whatever the setting.
        this.f3635d = respectHints ? !(this.f3634c || C0902v.m5767a(i3) || 16 == i3 || 176 == i3 || z3 || zHasFlagForceAscii) : !this.f3634c;
        boolean z7 = this.f3634c;
        this.f3636e = !z7;
        this.f3637f = (z7 || zHasFlagForceAscii || !C0860aa.m5511b(locale)) ? false : true;
        this.f3638g = (this.f3634c || zHasFlagForceAscii || !C0860aa.m5522h(locale)) ? false : true;
        this.f3640i = C0902v.m5776i(i);
        this.f3641j = !(this.f3634c || C0902v.m5767a(i3) || 16 == i3 || m4688d());
        // noAutoCorrect. A field that only asks for no suggestions is corrected like any other
        // when the hints are not followed; the other rules (the field must ask for
        // auto-correction or be multi-line) stay, so that addresses and names are not changed.
        this.f3633b = (i3 == 160 && !z5) || (respectHints && z3) || !(z5 || z4);
        this.f3639h = z6 && z;
        if (32 != i3 && 128 != i3 && 192 != i3 && 16 != i3 && 144 != i3 && 208 != i3 && 224 != i3) {
            z2 = true;
        }
        this.f3642k = z2;
    }

    /* JADX INFO: renamed from: a */
    public boolean isSameInputType(EditorInfo editorInfo) {
        return editorInfo.inputType == this.mInputType;
    }

    /* JADX INFO: renamed from: d */
    private boolean m4688d() {
        return inPrivateImeOptions(this.mPackageNameForPrivateImeOptions, "noMicrophoneKey", this.mEditorInfo) || inPrivateImeOptions(null, "nm", this.mEditorInfo);
    }

    public String toString() {
        Object[] objArr = new Object[11];
        objArr[0] = getClass().getSimpleName();
        objArr[1] = Integer.valueOf(this.mInputType);
        objArr[2] = this.f3633b ? " noAutoCorrect" : "";
        objArr[3] = this.f3634c ? " password" : "";
        objArr[4] = this.f3635d ? " shouldShowSuggestions" : "";
        objArr[5] = this.f3636e ? " shouldSupportGestureInput" : "";
        objArr[6] = this.f3637f ? " shouldShowChineseSuggestions" : "";
        objArr[7] = this.f3638g ? " shouldShowJapaneseSuggestions" : "";
        objArr[8] = this.f3639h ? " appSpecified" : "";
        objArr[9] = this.f3640i ? " insertSpaces" : "";
        objArr[10] = this.f3632a;
        return String.format("%s: inputType=0x%08x%s%s%s%s%s%s%s%s targetApp=%s\n", objArr);
    }

    /* JADX INFO: renamed from: a */
    public static boolean inPrivateImeOptions(String str, String str2, EditorInfo editorInfo) {
        if (editorInfo == null) {
            return false;
        }
        if (str != null) {
            str2 = str + "." + str2;
        }
        return StringUtils.containsInCommaSplittableText(str2, editorInfo.privateImeOptions);
    }

    /* JADX INFO: renamed from: a */
    public boolean m4689a() {
        return this.f3635d;
    }

    /* JADX INFO: renamed from: b */
    public boolean m4691b() {
        return this.f3637f;
    }

    /* JADX INFO: renamed from: c */
    public boolean m4692c() {
        return this.f3638g;
    }
}
