package com.blackberry.inputmethod.keyboard;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodSubtype;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import com.blackberry.inputmethod.compat.InputMethodServiceCompatUtils;
import com.blackberry.inputmethod.compat.InputMethodSubtypeCompatUtils;
import com.blackberry.inputmethod.core.BlackBerryIME;
import com.blackberry.inputmethod.core.C0732s;
import com.blackberry.inputmethod.core.InputView;
import com.blackberry.inputmethod.core.InterfaceC0842u;
import com.blackberry.inputmethod.core.RichInputMethodManager;
import com.blackberry.inputmethod.core.SubtypeSwitcher;
import com.blackberry.inputmethod.core.inputlogic.C0678e;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.settings.SettingsValues;
import com.blackberry.inputmethod.core.utils.C0860aa;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.core.utils.C0863ad;
import com.blackberry.inputmethod.core.utils.ResourceUtils;
import com.blackberry.inputmethod.core.utils.SubtypeLocaleUtils;
import com.blackberry.inputmethod.keyboard.emoji.EmojiPalettesView;
import com.blackberry.inputmethod.keyboard.inputboard.C1011i;
import com.blackberry.inputmethod.keyboard.inputboard.FccView;
import com.blackberry.inputmethod.keyboard.internal.KeySpec;
import com.blackberry.inputmethod.keyboard.internal.HandlerC1059r;
import com.blackberry.inputmethod.keyboard.internal.KeyboardIconsSet;
import com.blackberry.inputmethod.keyboard.internal.KeyboardState;
import com.blackberry.inputmethod.keyboard.internal.KeyboardTextsSet;
import com.blackberry.inputmethod.keyboard.slideboard.C1083e;
import com.blackberry.inputmethod.keyboard.slideboard.InterfaceC1082d;
import com.blackberry.inputmethod.keyboard.slideboard.NumericSubpanelKeyboardView;
import com.blackberry.inputmethod.keyboard.slideboard.QuickPhrasesView;
import com.blackberry.inputmethod.p059e.InterfaceC0915b;
import com.blackberry.inputmethod.p059e.InterfaceC0922i;
import com.blackberry.inputmethod.tutorial.C1102j;
import com.blackberry.inputmethod.tutorial.C1105m;
import com.blackberry.inputmethod.tutorial.C1115s;
import com.blackberry.keyboard.R;
import com.blackberry.nuanceshim.KeyboardOverlayView;
import java.util.Locale;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.i */
/* JADX INFO: loaded from: classes.dex */
public final class KeyboardSwitcher implements BlackBerryIME.InterfaceC0648a, InterfaceC0842u, InterfaceC0922i, KeyboardState.b {

    /* JADX INFO: renamed from: a */
    private static final String TAG = "i";

    /* JADX INFO: renamed from: u */
    @SuppressLint({"StaticFieldLeak"})
    private static final KeyboardSwitcher sInstance = new KeyboardSwitcher();

    /* JADX INFO: renamed from: b */
    private SubtypeSwitcher mSubtypeSwitcher;

    /* JADX INFO: renamed from: c */
    private SharedPreferences mPrefs;

    /* JADX INFO: renamed from: d */
    private InputView mCurrentInputView;

    /* JADX INFO: renamed from: e */
    private View mMainKeyboardFrame;

    /* JADX INFO: renamed from: f */
    private MainKeyboardView mKeyboardView;

    /* JADX INFO: renamed from: g */
    private EmojiPalettesView mEmojiPalettesView;

    /* JADX INFO: renamed from: h */
    private FccView mFccView;

    /* JADX INFO: renamed from: i */
    private UnifiedInputMenu f5596i;

    /* JADX INFO: renamed from: j */
    private C1011i f5597j;

    /* JADX INFO: renamed from: k */
    private C1083e f5598k;

    /* JADX INFO: renamed from: l */
    private BlackBerryIME f5599l;

    /* JADX INFO: renamed from: m */
    private a f5600m;

    /* JADX INFO: renamed from: n */
    private boolean mIsHardwareAcceleratedDrawingEnabled;

    /* JADX INFO: renamed from: o */
    private KeyboardState mState;

    /* JADX INFO: renamed from: p */
    private KeyboardLayoutSet mKeyboardLayoutSet;

    /* JADX INFO: renamed from: r */
    private KeyboardTheme mKeyboardTheme;

    /* JADX INFO: renamed from: s */
    private Context mThemeContext;

    /* JADX INFO: renamed from: q */
    private final KeyboardTextsSet mKeyboardTextsSet = new KeyboardTextsSet();

    /* JADX INFO: renamed from: t */
    private SharedPreferences.OnSharedPreferenceChangeListener f5607t = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.blackberry.inputmethod.keyboard.i.1
        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            KeyboardOverlayView keyboardOverlayView;
            if (!str.equals("pref_show_keyboard_overlay") || KeyboardSwitcher.this.mCurrentInputView == null || (keyboardOverlayView = (KeyboardOverlayView) KeyboardSwitcher.this.mCurrentInputView.findViewById(R.id.kbd_overlay_view)) == null) {
                return;
            }
            if (sharedPreferences.getBoolean(str, false)) {
                keyboardOverlayView.setVisibility(0);
            } else {
                keyboardOverlayView.setVisibility(8);
            }
        }
    };

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.i$a */
    public interface a {
        /* JADX INFO: renamed from: t */
        void mo4797t();

        /* JADX INFO: renamed from: u */
        void mo4798u();
    }

    /* JADX INFO: renamed from: ad */
    public InterfaceC0842u m6811ad() {
        return this;
    }

    /* JADX INFO: renamed from: ag */
    public InterfaceC0922i m6814ag() {
        return this;
    }

    /* JADX INFO: renamed from: c */
    public static KeyboardSwitcher getInstance() {
        return sInstance;
    }

    /* JADX INFO: renamed from: d */
    public EmojiPalettesView getEmojiPalettesView() {
        return this.mEmojiPalettesView;
    }

    private KeyboardSwitcher() {
    }

    /* JADX INFO: renamed from: a */
    public static void m6757a(BlackBerryIME blackBerryIME, a aVar) {
        sInstance.m6758a(blackBerryIME, aVar, PreferenceManager.getDefaultSharedPreferences(blackBerryIME));
    }

    /* JADX INFO: renamed from: a */
    private void m6758a(BlackBerryIME blackBerryIME, a aVar, SharedPreferences sharedPreferences) {
        this.f5599l = blackBerryIME;
        this.f5600m = aVar;
        this.mPrefs = sharedPreferences;
        this.mPrefs.registerOnSharedPreferenceChangeListener(this.f5607t);
        this.mSubtypeSwitcher = SubtypeSwitcher.getInstance();
        this.mState = new KeyboardState(this, blackBerryIME.m4031J());
        this.mIsHardwareAcceleratedDrawingEnabled = InputMethodServiceCompatUtils.enableHardwareAcceleration(this.f5599l);
    }

    /* JADX INFO: renamed from: e */
    public boolean m6827e() {
        return (this.f5599l == null || this.f5600m == null || this.mPrefs == null || this.mSubtypeSwitcher == null || this.mState == null || this.mKeyboardLayoutSet == null) ? false : true;
    }

    /* JADX INFO: renamed from: f */
    public void m6828f() {
        if (!updateKeyboardThemeAndContextThemeWrapper(this.f5599l, KeyboardTheme.m7466a(this.mPrefs)) || this.mKeyboardView == null) {
            return;
        }
        this.f5599l.setInputView(onCreateInputView(this.mIsHardwareAcceleratedDrawingEnabled));
    }

    /* JADX INFO: renamed from: a */
    private boolean updateKeyboardThemeAndContextThemeWrapper(Context context, KeyboardTheme keyboardTheme) {
        if (this.mThemeContext != null && keyboardTheme.equals(this.mKeyboardTheme)) {
            return false;
        }
        this.mKeyboardTheme = keyboardTheme;
        this.mThemeContext = new ContextThemeWrapper(context.getApplicationContext(), keyboardTheme.mStyleId);
        KeyboardLayoutSet.m6727b();
        return true;
    }

    /* JADX INFO: renamed from: a */
    private void m6756a(int i, String str) {
        Key keyM6604b;
        KeySpec c1065xM7444a;
        Keyboard keyboardM6834l = m6834l();
        if (keyboardM6834l == null) {
            return;
        }
        if (i == -23) {
            keyM6604b = keyboardM6834l.m6597a("inputBoardToggleKeyStyle");
            if (keyM6604b == null) {
                keyM6604b = keyboardM6834l.m6597a("numInputBoardToggleKeyStyle");
            }
        } else {
            keyM6604b = i == -10 ? keyboardM6834l.getKey(32) : null;
        }
        if (keyM6604b == null) {
            return;
        }
        boolean zM6181C = keyM6604b.m6181C();
        boolean zM6769d = m6769d(i);
        if (zM6181C == zM6769d) {
            return;
        }
        if (zM6769d) {
            c1065xM7444a = new KeySpec(null, KeyboardIconsSet.getIconId(str), i, null);
        } else {
            c1065xM7444a = KeySpec.m7444a();
        }
        if (keyboardM6834l.m6602a(keyM6604b, new Key(keyM6604b.m6228b(), c1065xM7444a, EnumC0963c.TOP_RIGHT_CORNER, keyM6604b.m6244h(), keyM6604b.m6247k(), keyM6604b.getCode(), keyM6604b.mo6216ab(), keyM6604b.mo6217ac(), keyM6604b.m6204Z() + keyboardM6834l.f5316l, keyM6604b.m6215aa() + keyboardM6834l.f5315k, keyboardM6834l.f5316l, keyboardM6834l.f5315k, keyM6604b.m6243g(), keyM6604b.getMoreKeys(), keyM6604b.m6249m(), keyM6604b.m6197S(), keyM6604b.m6246j(), keyM6604b.m6202X()))) {
            return;
        }
        Log.e(TAG, "Could not replace the secondary key spec of the key");
    }

    /* JADX INFO: renamed from: d */
    private boolean m6769d(int i) {
        if (i == -23) {
            return Settings.getInstance().getCurrent().f4135br;
        }
        if (i != -10) {
            return false;
        }
        return RichInputMethodManager.getInstance().m5889c(false) && Settings.getInstance().getCurrent().f4050M;
    }

    /* JADX INFO: renamed from: a */
    public void m6805a(EditorInfo editorInfo, int i, int i2) {
        if (this.f5599l == null) {
            return;
        }
        KeyboardLayoutSet.a aVar = new KeyboardLayoutSet.a(this.mThemeContext, editorInfo);
        Resources resources = this.mThemeContext.getResources();
        aVar.m6745a(ResourceUtils.m5585a(resources), ResourceUtils.m5592b(resources));
        aVar.m6746a(m6797a(editorInfo, this.mSubtypeSwitcher.m4261j()));
        aVar.m6750b(C0678e.m4543c());
        aVar.m6752c(this.f5599l.m4044W());
        aVar.m6753d(Settings.m5008d());
        aVar.m6754e(this.f5599l.m4082aJ());
        this.mKeyboardLayoutSet = aVar.m6751b();
        try {
            this.mState.m7234a(i, i2, this.mSubtypeSwitcher.getCurrentSubtypeLocale(), editorInfo.inputType, editorInfo.packageName);
            this.mKeyboardTextsSet.setLocale(this.mSubtypeSwitcher.getCurrentSubtypeLocale(), this.mThemeContext);
            C1083e c1083e = this.f5598k;
            if (c1083e != null) {
                c1083e.m7577a(this.mKeyboardView.getKeyboard());
            } else {
                Log.e(TAG, "mSlideboardViewManager is not initialized.");
            }
            this.f5600m.mo4798u();
        } catch (KeyboardLayoutSet.c e) {
            Log.w(TAG, "loading keyboard failed: " + e.f5570a, e.getCause());
        }
    }

    /* JADX INFO: renamed from: a */
    InputMethodSubtype m6797a(EditorInfo editorInfo, InputMethodSubtype inputMethodSubtype) {
        Locale subtypeLocale = SubtypeLocaleUtils.getSubtypeLocale(inputMethodSubtype);
        int i = editorInfo.inputType & 4080;
        int i2 = editorInfo.inputType & 15;
        boolean z = true;
        if ((i2 != 1 || (i != 128 && i != 144 && i != 224)) && (i2 != 2 || i != 16)) {
            z = false;
        }
        return (z && C0860aa.m5513c(subtypeLocale)) ? InputMethodSubtypeCompatUtils.newInputMethodSubtype(R.string.subtype_no_language_qwerty, R.drawable.ic_ime_switcher_dark, Locale.ENGLISH.toString(), "keyboard", "KeyboardLayoutSet=qwerty,AsciiCapable,EnabledWhenDefaultIsNotAsciiCapable,EmojiCapable", false, false, 0) : inputMethodSubtype;
    }

    /* JADX INFO: renamed from: a */
    public void m6799a(int i) {
        if (m6834l() != null || m6786P()) {
            this.mState.m7238b(i);
        }
    }

    @UsedForTesting
    public KeyboardState getKeyboardState() {
        return this.mState;
    }

    /* JADX INFO: renamed from: g */
    public void m6829g() {
        MainKeyboardView mainKeyboardView = this.mKeyboardView;
        if (mainKeyboardView != null) {
            mainKeyboardView.m6337w();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m6760a(Keyboard keyboard) {
        SettingsValues current = Settings.getInstance().getCurrent();
        setMainKeyboardFrame(current);
        MainKeyboardView mainKeyboardView = this.mKeyboardView;
        if (mainKeyboardView != null) {
            mainKeyboardView.setKeyboard(keyboard);
            this.mCurrentInputView.setKeyboardTopPadding(keyboard.f5312h);
            mainKeyboardView.setKeyPreviewPopupEnabled(current.f4149j, current.f4044G);
            mainKeyboardView.setKeyPreviewAnimationParams(current.mIsInternal, current.f4102al, current.f4103am, current.f4100aj, current.f4104an, current.f4105ao, current.f4101ak);
            mainKeyboardView.m6319d(this.mSubtypeSwitcher.m4257f());
            mainKeyboardView.setHintsEnabled(m6766ao());
            mainKeyboardView.setMappedMode(this.mState.m7248e());
        } else {
            C0861ab.m5533d(TAG, "keyboardView is null");
        }
        m6756a(-10, "language_switch_key");
        m6756a(-23, "show_input_menu_key");
        m6830h();
    }

    /* JADX INFO: renamed from: h */
    public void m6830h() {
        this.f5599l.m4025D();
        UnifiedInputMenu unifiedInputMenu = this.f5596i;
        if (unifiedInputMenu != null) {
            unifiedInputMenu.m7531a(m6834l());
        }
        m6832j();
    }

    /* JADX INFO: renamed from: i */
    public void m6831i() {
        KeyboardOverlayView keyboardOverlayView = (KeyboardOverlayView) this.mCurrentInputView.findViewById(R.id.kbd_overlay_view);
        keyboardOverlayView.setKeys(C0732s.m4875a().getKeys());
        if (this.mPrefs.getBoolean("pref_show_keyboard_overlay", false)) {
            return;
        }
        keyboardOverlayView.setVisibility(8);
    }

    /* JADX INFO: renamed from: j */
    public void m6832j() {
        Keyboard keyboardM6834l = m6834l();
        if (keyboardM6834l != null) {
            C0732s.m4875a().syncKeyboardLayout(keyboardM6834l.m6614f(), C0860aa.m5523i(this.mSubtypeSwitcher.getCurrentSubtypeLocale()), keyboardM6834l.f5309e, keyboardM6834l.f5308d);
            m6831i();
            m6762ak();
        }
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.KeyboardState.b
    /* JADX INFO: renamed from: k */
    public boolean mo6833k() {
        if (m6834l() == null) {
            return false;
        }
        return m6834l().m6614f();
    }

    /* JADX INFO: renamed from: l */
    public Keyboard m6834l() {
        MainKeyboardView mainKeyboardView = this.mKeyboardView;
        if (mainKeyboardView != null) {
            return mainKeyboardView.getKeyboard();
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public Keyboard m6835m() {
        Keyboard keyboardM6734a = this.mKeyboardLayoutSet.m6734a(0, !this.f5599l.m4042U());
        if (keyboardM6734a != null) {
            return keyboardM6734a;
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public Keyboard m6836n() {
        return this.mKeyboardLayoutSet.m6734a(0, false);
    }

    /* JADX INFO: renamed from: o */
    public UnifiedInputMenu m6837o() {
        return this.f5596i;
    }

    /* JADX INFO: renamed from: p */
    public C1011i m6838p() {
        return this.f5597j;
    }

    /* JADX INFO: renamed from: q */
    public C1083e m6839q() {
        return this.f5598k;
    }

    /* JADX INFO: renamed from: a */
    public void m6800a(int i, int i2) {
        this.mState.m7239b(i, i2);
    }

    /* JADX INFO: renamed from: a */
    public void m6802a(int i, boolean z, int i2, int i3) {
        boolean zM7248e = this.mState.m7248e();
        this.mState.m7236a(i, z, i2, i3);
        if (!zM7248e || this.mState.m7248e()) {
            return;
        }
        this.mKeyboardView.m6339y();
        this.mKeyboardView.setHintsEnabled(m6766ao());
        this.f5599l.m4033L();
    }

    /* JADX INFO: renamed from: b */
    public void m6820b(int i, boolean z, int i2, int i3) {
        C1115s c1115sM7841o;
        C1102j c1102jM7833g;
        KeyboardState keyboardState = this.mState;
        if (keyboardState != null) {
            keyboardState.m7241b(i, z, i2, i3);
        }
        Keyboard keyboardM6834l = m6834l();
        if (keyboardM6834l == null) {
            Log.w(TAG, "failed to get keyboard");
            return;
        }
        if (keyboardM6834l.m6614f()) {
            if (this.f5599l.m4092ag() || (c1102jM7833g = C1105m.m7822a().m7833g(this.f5599l)) == null) {
                return;
            }
            c1102jM7833g.m7778a(this.f5599l, i);
            return;
        }
        if (this.f5599l.m4093ah() || (c1115sM7841o = C1105m.m7822a().m7841o(this.f5599l)) == null) {
            return;
        }
        c1115sM7841o.m7902a(this.f5599l, i);
    }

    /* JADX INFO: renamed from: a */
    public void m6804a(KeyEvent keyEvent, int i, int i2) {
        this.mState.m7233a(keyEvent.getKeyCode(), i, i2);
    }

    /* JADX INFO: renamed from: b */
    public void m6819b(int i, int i2) {
        this.mState.m7243c(i, i2);
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.KeyboardState.b
    /* JADX INFO: renamed from: r */
    public void mo6840r() {
        UnifiedInputMenu unifiedInputMenuM6837o = m6837o();
        if (unifiedInputMenuM6837o != null && UnifiedInputMenu.m7520b() && this.f5599l.m4029H()) {
            if (unifiedInputMenuM6837o.m7533c()) {
                unifiedInputMenuM6837o.m7535e();
                return;
            } else {
                unifiedInputMenuM6837o.m7536f();
                return;
            }
        }
        this.f5600m.mo4797t();
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.KeyboardState.b
    /* JADX INFO: renamed from: s */
    public void mo6841s() {
        EmojiPalettesView emojiPalettesView = this.mEmojiPalettesView;
        if (emojiPalettesView != null) {
            emojiPalettesView.setSwitchingToEmoji(false);
        }
        m6770e(0);
        m6762ak();
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.KeyboardState.b
    /* JADX INFO: renamed from: t */
    public void mo6842t() {
        C0863ad.m5545b(true);
        m6760a(this.mKeyboardLayoutSet.m6734a(0, false));
        this.f5599l.m4042U();
        this.f5599l.m4058a(this.mMainKeyboardFrame);
        mo6779I();
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.KeyboardState.b
    /* JADX INFO: renamed from: u */
    public void mo6843u() {
        m6770e(1);
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.KeyboardState.b
    /* JADX INFO: renamed from: v */
    public void mo6844v() {
        m6770e(2);
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.KeyboardState.b
    /* JADX INFO: renamed from: w */
    public void mo6845w() {
        m6770e(3);
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.KeyboardState.b
    /* JADX INFO: renamed from: x */
    public void mo6846x() {
        m6770e(4);
    }

    /* JADX INFO: renamed from: e */
    private void m6770e(int i) {
        this.f5597j.m7048e();
        boolean zM4042U = this.f5599l.m4042U();
        if (!zM4042U) {
            this.f5598k.m7580c();
        }
        m6760a(this.mKeyboardLayoutSet.m6734a(i, !zM4042U));
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.KeyboardState.b
    /* JADX INFO: renamed from: a */
    public void mo6803a(int i, boolean z, boolean z2, int i2) {
        Keyboard keyboardM6734a;
        this.f5597j.m7048e();
        if (z2) {
            this.mKeyboardLayoutSet.m6736b(i2);
            keyboardM6734a = this.mKeyboardLayoutSet.m6734a(8, z && !this.f5599l.m4042U());
        } else {
            int i3 = i + 5;
            boolean z3 = this.mPrefs.getBoolean("enable_symbol_customization_vkb", false);
            boolean z4 = this.mPrefs.getBoolean("vkb_custom_page_first", false);
            if (z3 && z4) {
                i3--;
            }
            keyboardM6734a = this.mKeyboardLayoutSet.m6734a(i3, z && !this.f5599l.m4042U());
            m6767b(keyboardM6734a);
        }
        m6760a(keyboardM6734a);
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.KeyboardState.b
    /* JADX INFO: renamed from: b */
    public void mo6821b(int i, boolean z, boolean z2, int i2) {
        Keyboard keyboardM6735b;
        Key keyM6604b;
        this.f5597j.m7048e();
        this.f5598k.m7581d();
        if (z2) {
            this.mKeyboardLayoutSet.m6736b(i2);
            keyboardM6735b = this.mKeyboardLayoutSet.m6735b(8, z);
        } else {
            int i3 = i + 5;
            boolean z3 = this.mPrefs.getBoolean("enable_symbol_customization_pkb", false);
            boolean z4 = this.mPrefs.getBoolean("pkb_custom_page_first", false);
            if (z3 && z4) {
                i3--;
            }
            keyboardM6735b = this.mKeyboardLayoutSet.m6735b(i3, z);
            m6767b(keyboardM6735b);
        }
        if (!keyboardM6735b.mId.f5548i && (keyM6604b = keyboardM6735b.getKey(-27)) != null) {
            keyM6604b.m6212a(false);
        }
        m6760a(keyboardM6735b);
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.KeyboardState.b
    /* JADX INFO: renamed from: y */
    public void mo6847y() {
        if (this.f5599l.m4082aJ()) {
            this.f5597j.m7042a(false);
        }
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.KeyboardState.b
    /* JADX INFO: renamed from: z */
    public void mo6848z() {
        this.f5597j.m7050g();
    }

    /* JADX INFO: renamed from: b */
    private void m6767b(Keyboard keyboard) {
        if (Settings.getInstance().getCurrent().f4051N.length() > 0) {
            Key keyM6597a = keyboard.m6597a("currencyExtendedKeyStyle");
            if (keyM6597a == null) {
                Log.e(TAG, "Cannot find currency key on keyboard to replace");
                return;
            }
            char cCharAt = Settings.getInstance().getCurrent().f4051N.charAt(0);
            if (cCharAt != keyM6597a.m6232c()) {
                if (keyboard.m6602a(keyM6597a, new Key(new KeySpec(String.valueOf(cCharAt), 0, cCharAt, String.valueOf(cCharAt)), KeySpec.m7444a(), EnumC0963c.HIDDEN, keyM6597a.m6244h(), 0, 1, keyM6597a.mo6216ab(), keyM6597a.mo6217ac(), keyboard.f5316l + keyM6597a.m6204Z(), keyboard.f5315k + keyM6597a.m6215aa(), keyboard.f5316l, keyboard.f5315k, "currencyExtendedKeyStyle", keyM6597a.getMoreKeys(), keyM6597a.m6249m(), keyM6597a.m6197S(), 8, keyM6597a.m6202X()))) {
                    return;
                }
                Log.e(TAG, "Cannot replace currency key: " + cCharAt + " on keyboard");
            }
        }
    }

    /* JADX INFO: renamed from: ak */
    private void m6762ak() {
        Key keyM6597a;
        String str;
        KeySpec c1065x;
        String str2;
        Keyboard keyboardM6834l = m6834l();
        if (keyboardM6834l == null || !C0860aa.m5519f(this.mSubtypeSwitcher.getCurrentSubtypeLocale())) {
            return;
        }
        if (Settings.getInstance().getCurrent().f4124bg == 1) {
            keyM6597a = keyboardM6834l.m6597a("toQuickCangjieKeyStyle");
            str = "toCangjieKeyStyle";
            c1065x = new KeySpec("速", 0, -40, null);
            str2 = "倉";
        } else {
            keyM6597a = keyboardM6834l.m6597a("toCangjieKeyStyle");
            str = "toQuickCangjieKeyStyle";
            c1065x = new KeySpec("倉", 0, -39, null);
            str2 = "速";
        }
        if (keyM6597a == null) {
            Log.d(TAG, "Could not find Cangjie Switch Key");
        } else {
            if (keyboardM6834l.m6602a(keyM6597a, new Key(c1065x, KeySpec.m7444a(), EnumC0963c.HIDDEN, str2, 0, 1, keyM6597a.mo6216ab(), keyM6597a.mo6217ac(), keyM6597a.m6204Z() + keyboardM6834l.f5316l, keyM6597a.m6215aa() + keyboardM6834l.f5315k, keyboardM6834l.f5316l, keyboardM6834l.f5315k, str, keyM6597a.getMoreKeys(), keyM6597a.m6249m(), keyM6597a.m6197S(), 8, keyM6597a.m6202X()))) {
                return;
            }
            Log.e(TAG, "Could not replace Cangjie Switch Key");
        }
    }

    /* JADX INFO: renamed from: a */
    private void setMainKeyboardFrame(SettingsValues settingsValues) {
        this.mMainKeyboardFrame.setVisibility((!settingsValues.mHasHardwareKeyboard || this.f5599l.m4042U() || C0863ad.m5546b(this.mThemeContext)) ? 0 : 8);
        this.mEmojiPalettesView.setVisibility(8);
        this.mEmojiPalettesView.m6634b();
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.KeyboardState.b
    /* JADX INFO: renamed from: A */
    public void mo6771A() {
        if (this.f5599l.m4082aJ()) {
            if (!this.f5597j.m7049f()) {
                this.f5597j.m7042a(false);
                this.f5597j.m7059p();
            }
            this.f5597j.m7044b(0);
        }
        m6763al();
        this.mState.m7231a();
        this.f5597j.m7053j();
    }

    /* JADX INFO: renamed from: al */
    private void m6763al() {
        Keyboard keyboardM6733a = this.mKeyboardLayoutSet.getKeyboard(0);
        if (keyboardM6733a == null) {
            Log.e(TAG, "Emoji keyboard is unable to access the main keyboard");
            return;
        }
        this.mMainKeyboardFrame.setVisibility(8);
        this.mEmojiPalettesView.m6633a(this.mKeyboardTextsSet.m7257a("keylabel_to_alpha"), this.mKeyboardTextsSet.m7257a("keylabel_to_symbol"), this.mKeyboardView.getKeyVisualAttribute(), keyboardM6733a.mIconsSet, keyboardM6733a.mId.mLocale.getLanguage());
        this.mEmojiPalettesView.setVisibility(0);
        this.mEmojiPalettesView.setTabChanged(false);
        this.mEmojiPalettesView.setSwitchingToEmoji(true);
        m6830h();
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.KeyboardState.b
    /* JADX INFO: renamed from: B */
    public boolean mo6772B() {
        return this.mPrefs.getBoolean("enable_symbol_customization_vkb", false);
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.KeyboardState.b
    /* JADX INFO: renamed from: C */
    public boolean mo6773C() {
        return this.mPrefs.getBoolean("vkb_custom_page_first", false);
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.KeyboardState.b
    /* JADX INFO: renamed from: D */
    public boolean mo6774D() {
        return this.mPrefs.getBoolean("enable_symbol_customization_pkb", false);
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.KeyboardState.b
    /* JADX INFO: renamed from: E */
    public boolean mo6775E() {
        return this.mPrefs.getBoolean("pkb_custom_page_first", false);
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.KeyboardState.b
    /* JADX INFO: renamed from: F */
    public int mo6776F() {
        return this.f5599l.m4047Z().mo4152a();
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.KeyboardState.b
    /* JADX INFO: renamed from: G */
    public void mo6777G() {
        this.f5599l.m4047Z().m5984i();
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.KeyboardState.b
    /* JADX INFO: renamed from: H */
    public HandlerC1059r mo6778H() {
        return this.f5599l.m4047Z().m5962f();
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.KeyboardState.b
    /* JADX INFO: renamed from: I */
    public void mo6779I() {
        this.f5599l.m4068a(false, true);
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.KeyboardState.b
    /* JADX INFO: renamed from: a */
    public void mo6806a(boolean z) {
        MainKeyboardView mainKeyboardView = getMainKeyboardView();
        if (mainKeyboardView != null) {
            mainKeyboardView.m6312b(z);
        }
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.KeyboardState.b
    /* JADX INFO: renamed from: c */
    public void mo6824c(int i, int i2) {
        this.mState.m7232a(i, i2);
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.KeyboardState.b
    /* JADX INFO: renamed from: J */
    public void mo6780J() {
        this.f5599l.m4033L();
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.KeyboardState.b
    /* JADX INFO: renamed from: K */
    public void mo6781K() {
        MainKeyboardView mainKeyboardView = getMainKeyboardView();
        if (mainKeyboardView != null) {
            mainKeyboardView.m6328n();
        }
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.KeyboardState.b
    /* JADX INFO: renamed from: L */
    public void mo6782L() {
        MainKeyboardView mainKeyboardView = getMainKeyboardView();
        if (mainKeyboardView != null) {
            mainKeyboardView.m6329o();
        }
    }

    /* JADX INFO: renamed from: M */
    public void m6783M() {
        MainKeyboardView mainKeyboardView = getMainKeyboardView();
        if (mainKeyboardView != null) {
            mainKeyboardView.m6330p();
        }
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.KeyboardState.b
    /* JADX INFO: renamed from: N */
    public boolean mo6784N() {
        MainKeyboardView mainKeyboardView = getMainKeyboardView();
        return mainKeyboardView != null && mainKeyboardView.m6331q();
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.KeyboardState.b
    /* JADX INFO: renamed from: O */
    public boolean mo6785O() {
        return C0863ad.m5548c(this.mThemeContext);
    }

    /* JADX INFO: renamed from: a */
    public void onCodeInput(int i, int i2, int i3) {
        this.mState.m7240b(i, i2, i3);
        UnifiedInputMenu unifiedInputMenu = this.f5596i;
        if (unifiedInputMenu != null) {
            unifiedInputMenu.m7530a(i);
        }
    }

    /* JADX INFO: renamed from: P */
    public boolean m6786P() {
        EmojiPalettesView emojiPalettesView = this.mEmojiPalettesView;
        return emojiPalettesView != null && emojiPalettesView.isShown();
    }

    /* JADX INFO: renamed from: Q */
    public boolean m6787Q() {
        FccView fccView = this.mFccView;
        return fccView != null && fccView.isShown();
    }

    /* JADX INFO: renamed from: R */
    public boolean m6788R() {
        MainKeyboardView mainKeyboardView;
        return (m6786P() || (mainKeyboardView = this.mKeyboardView) == null || !mainKeyboardView.m6327m()) ? false : true;
    }

    /* JADX INFO: renamed from: S */
    public View getVisibleKeyboardView() {
        if (m6786P()) {
            return this.mEmojiPalettesView;
        }
        return this.mKeyboardView;
    }

    /* JADX INFO: renamed from: T */
    public MainKeyboardView getMainKeyboardView() {
        return this.mKeyboardView;
    }

    /* JADX INFO: renamed from: U */
    public void m6791U() {
        MainKeyboardView mainKeyboardView = this.mKeyboardView;
        if (mainKeyboardView != null) {
            mainKeyboardView.m6335u();
            this.mKeyboardView.mo6286f();
        }
        EmojiPalettesView emojiPalettesView = this.mEmojiPalettesView;
        if (emojiPalettesView != null) {
            emojiPalettesView.m6634b();
        }
    }

    /* JADX INFO: renamed from: V */
    public void m6792V() {
        MainKeyboardView mainKeyboardView = this.mKeyboardView;
        if (mainKeyboardView != null) {
            mainKeyboardView.m6338x();
            this.mKeyboardView = null;
        }
        UnifiedInputMenu unifiedInputMenu = this.f5596i;
        if (unifiedInputMenu != null) {
            unifiedInputMenu.m7529a();
            this.f5596i = null;
        }
        EmojiPalettesView emojiPalettesView = this.mEmojiPalettesView;
        if (emojiPalettesView != null) {
            emojiPalettesView.setViewListener(null);
            this.mEmojiPalettesView.m6632a();
            this.mEmojiPalettesView = null;
        }
        C1011i c1011i = this.f5597j;
        if (c1011i != null) {
            c1011i.m7047d();
            this.f5597j = null;
        }
        C1083e c1083e = this.f5598k;
        if (c1083e != null) {
            c1083e.m7579b();
            this.f5598k = null;
        }
        this.f5600m = null;
        this.f5599l = null;
        this.mPrefs.unregisterOnSharedPreferenceChangeListener(this.f5607t);
        this.mPrefs = null;
    }

    @SuppressLint({"InflateParams"})
    /* JADX INFO: renamed from: b */
    public View onCreateInputView(boolean z) {
        MainKeyboardView mainKeyboardView = this.mKeyboardView;
        if (mainKeyboardView != null) {
            mainKeyboardView.m6336v();
        }
        updateKeyboardThemeAndContextThemeWrapper(this.f5599l, KeyboardTheme.m7466a(this.mPrefs));
        this.mCurrentInputView = (InputView) LayoutInflater.from(this.mThemeContext).inflate(R.layout.input_view, (ViewGroup) null);
        this.mMainKeyboardFrame = this.mCurrentInputView.findViewById(R.id.main_keyboard_frame);
        this.mEmojiPalettesView = (EmojiPalettesView) this.mCurrentInputView.findViewById(R.id.emoji_palettes_view);
        this.mFccView = (FccView) this.mCurrentInputView.findViewById(R.id.fcc_view);
        BlackBerryIME blackBerryIME = this.f5599l;
        this.f5596i = new UnifiedInputMenu(blackBerryIME, blackBerryIME, (ViewGroup) this.mCurrentInputView.findViewById(R.id.unified_input_menu));
        this.mKeyboardView = (MainKeyboardView) this.mCurrentInputView.findViewById(R.id.keyboard_view);
        this.mKeyboardView.setTelemetry(this.f5599l.m4031J());
        this.mKeyboardView.setHardwareAcceleratedDrawingEnabled(z);
        this.mKeyboardView.setKeyboardActionListener(this.f5599l);
        this.f5598k = new C1083e(this.f5599l.getApplicationContext(), this.mCurrentInputView, this.f5599l);
        this.f5597j = new C1011i(this.f5599l.getApplicationContext(), this.mCurrentInputView, this.f5599l);
        NumericSubpanelKeyboardView numericSubpanelKeyboardViewM6764am = m6764am();
        QuickPhrasesView quickPhrasesViewM6765an = m6765an();
        this.f5598k.m7578a((InterfaceC1082d) numericSubpanelKeyboardViewM6764am);
        this.f5598k.m7578a((InterfaceC1082d) quickPhrasesViewM6765an);
        this.mEmojiPalettesView.setHardwareAcceleratedDrawingEnabled(z);
        this.mEmojiPalettesView.setKeyboardActionListener(this.f5599l);
        this.mEmojiPalettesView.setViewListener(this.f5599l.m4109ax());
        return this.mCurrentInputView;
    }

    /* JADX INFO: renamed from: am */
    private NumericSubpanelKeyboardView m6764am() {
        return (NumericSubpanelKeyboardView) LayoutInflater.from(this.mThemeContext).inflate(R.layout.slideboard_numeric_subpanel, (ViewGroup) this.mCurrentInputView.findViewById(R.id.keyboard_frame), false);
    }

    /* JADX INFO: renamed from: an */
    private QuickPhrasesView m6765an() {
        return (QuickPhrasesView) LayoutInflater.from(this.mThemeContext).inflate(R.layout.slideboard_quickphrases, (ViewGroup) this.mCurrentInputView.findViewById(R.id.keyboard_frame), false);
    }

    /* JADX INFO: renamed from: W */
    public KeyboardActionListener m6793W() {
        return this.f5599l;
    }

    /* JADX INFO: renamed from: X */
    public void m6794X() {
        MainKeyboardView mainKeyboardView = this.mKeyboardView;
        if (mainKeyboardView != null) {
            mainKeyboardView.m6319d(this.mSubtypeSwitcher.m4257f());
        }
    }

    /* JADX INFO: renamed from: Y */
    public boolean m6795Y() {
        return this.mState.m7242b();
    }

    /* JADX INFO: renamed from: Z */
    public boolean m6796Z() {
        return this.mState.m7246d();
    }

    /* JADX INFO: renamed from: aa */
    public boolean m6808aa() {
        return this.mState.m7244c();
    }

    /* JADX INFO: renamed from: ab */
    public boolean m6809ab() {
        return this.mState.m7251g();
    }

    @Override // com.blackberry.inputmethod.core.BlackBerryIME.InterfaceC0648a
    /* JADX INFO: renamed from: b */
    public boolean mo4153b() {
        return this.mState.m7250f().m7320f() && this.mState.m7246d();
    }

    @Override // com.blackberry.inputmethod.core.BlackBerryIME.InterfaceC0648a
    /* JADX INFO: renamed from: a */
    public int mo4152a() {
        if (this.mState.m7250f().m7319e()) {
            return 5;
        }
        if (this.mState.m7250f().m7320f()) {
            return 1;
        }
        if (!this.mState.m7250f().m7317c() || this.mState.m7250f().m7318d()) {
            return (this.mState.m7250f().m7318d() && this.mState.m7246d()) ? 3 : 0;
        }
        return 3;
    }

    /* JADX INFO: renamed from: ac */
    public int m6810ac() {
        KeyboardLayoutSet keyboardLayoutSet = this.mKeyboardLayoutSet;
        if (keyboardLayoutSet == null) {
            return -1;
        }
        return keyboardLayoutSet.getScriptId();
    }

    /* JADX INFO: renamed from: a */
    public boolean m6807a(int i, int i2, boolean z, boolean z2) {
        C1102j c1102jM7833g;
        this.f5597j.m7048e();
        Keyboard keyboardM6834l = m6834l();
        if (keyboardM6834l == null) {
            return false;
        }
        if (keyboardM6834l.getKey(-3) == null && (!keyboardM6834l.m6614f() || keyboardM6834l.m6612e())) {
            return false;
        }
        this.mState.m7235a(i, i2, z, z2);
        if (z) {
            if (keyboardM6834l.m6614f()) {
                C1102j c1102jM7833g2 = C1105m.m7822a().m7833g(this.f5599l);
                if (c1102jM7833g2 == null) {
                    return true;
                }
                c1102jM7833g2.m7781b(this.f5599l);
                return true;
            }
            C1115s c1115sM7841o = C1105m.m7822a().m7841o(this.f5599l);
            if (c1115sM7841o == null) {
                return true;
            }
            c1115sM7841o.m7901a(this.f5599l);
            return true;
        }
        if (this.f5599l.m4092ag() || (c1102jM7833g = C1105m.m7822a().m7833g(this.f5599l)) == null) {
            return true;
        }
        c1102jM7833g.m7777a(this.f5599l);
        return true;
    }

    /* JADX INFO: renamed from: d */
    public void m6826d(int i, int i2) {
        this.mState.m7245d(i, i2);
    }

    /* JADX INFO: renamed from: a */
    public Key m6798a(int i, boolean z) {
        Keyboard keyboardM6834l;
        if (!this.mState.m7248e() || (keyboardM6834l = m6834l()) == null) {
            return null;
        }
        Key keyM6611d = keyboardM6834l.m6611d(i);
        if (keyM6611d != null) {
            this.mKeyboardView.m6303a(keyM6611d, z);
        }
        return keyM6611d;
    }

    @Override // com.blackberry.inputmethod.core.InterfaceC0842u
    /* JADX INFO: renamed from: a */
    public String[] mo5389a(String str) {
        Keyboard keyboardM6834l = m6834l();
        if (keyboardM6834l != null) {
            return keyboardM6834l.m6606b(str);
        }
        return null;
    }

    @Override // com.blackberry.inputmethod.core.InterfaceC0842u
    /* JADX INFO: renamed from: b */
    public String[] mo5390b(String str) {
        Keyboard keyboardM6834l = m6834l();
        if (keyboardM6834l == null) {
            return null;
        }
        if (keyboardM6834l.mId.mElementId < 100 && m6812ae()) {
            return this.mKeyboardLayoutSet.m6735b(keyboardM6834l.mId.mElementId, true).m6609c(str);
        }
        return keyboardM6834l.m6609c(str);
    }

    /* JADX INFO: renamed from: b */
    public String[] m6822b(int i) {
        Keyboard keyboardM6834l = m6834l();
        if (keyboardM6834l != null) {
            return keyboardM6834l.m6613e(i);
        }
        return null;
    }

    @Override // com.blackberry.inputmethod.core.InterfaceC0842u
    /* JADX INFO: renamed from: a */
    public String mo5388a(KeyEvent keyEvent) {
        Key keyM6798a = m6798a(keyEvent.getScanCode(), true);
        if (keyM6798a == null) {
            return null;
        }
        String strM6224aj = keyM6798a.m6224aj();
        if (strM6224aj == null) {
            return "";
        }
        return strM6224aj + keyM6798a.m6239e();
    }

    /* JADX INFO: renamed from: ae */
    public boolean m6812ae() {
        KeyboardLayoutSet keyboardLayoutSet = this.mKeyboardLayoutSet;
        if (keyboardLayoutSet != null) {
            return keyboardLayoutSet.m6738e();
        }
        return false;
    }

    @Override // com.blackberry.inputmethod.p059e.InterfaceC0922i
    /* JADX INFO: renamed from: a */
    public InterfaceC0915b.a mo4601a(KeyEvent keyEvent, int i) {
        int iM6232c;
        String strM7448e;
        int iM6596a;
        if (keyEvent.getDeviceId() != 0) {
            return null;
        }
        int keyCode = keyEvent.getKeyCode();
        Key keyM6798a = m6798a(keyEvent.getScanCode(), true);
        if (keyM6798a != null && keyM6798a.m6222ah()) {
            KeySpec c1065xM6228b = keyM6798a.m6228b();
            if (c1065xM6228b != null && c1065xM6228b.m7448e() != null) {
                iM6232c = -4;
                strM7448e = c1065xM6228b.m7448e();
            } else {
                iM6232c = keyM6798a.m6232c();
                strM7448e = null;
            }
        } else {
            Keyboard keyboardM6834l = m6834l();
            if (keyboardM6834l == null || !this.mState.m7248e() || (iM6596a = keyboardM6834l.m6596a(keyEvent)) == 0) {
                iM6232c = keyCode;
                strM7448e = null;
            } else {
                iM6232c = iM6596a;
                strM7448e = null;
            }
        }
        if (strM7448e != null) {
            return new InterfaceC0915b.a(strM7448e);
        }
        if (iM6232c != keyCode) {
            return new InterfaceC0915b.a(iM6232c);
        }
        return null;
    }

    /* JADX INFO: renamed from: af */
    public InterfaceC0922i.a m6813af() {
        Keyboard keyboardM6834l;
        if (this.mState.m7248e() && (keyboardM6834l = m6834l()) != null) {
            return keyboardM6834l.m6610d();
        }
        return InterfaceC0922i.a.f4671a;
    }

    /* JADX INFO: renamed from: ao */
    private boolean m6766ao() {
        return (mo6833k() && this.mState.m7251g() && !this.mState.m7248e()) ? false : true;
    }

    /* JADX INFO: renamed from: ah */
    public Context m6815ah() {
        return this.f5599l;
    }

    /* JADX INFO: renamed from: ai */
    public boolean m6816ai() {
        C1011i c1011i = this.f5597j;
        return c1011i != null && c1011i.m7058o();
    }

    /* JADX INFO: renamed from: c */
    public void m6823c(int i) {
        if (i == 0) {
            mo6841s();
        } else {
            this.f5597j.m7046c(i);
        }
    }

    /* JADX INFO: renamed from: aj */
    public void m6817aj() {
        BlackBerryIME blackBerryIME = this.f5599l;
        if (blackBerryIME != null) {
            blackBerryIME.m4127f();
        }
    }
}
