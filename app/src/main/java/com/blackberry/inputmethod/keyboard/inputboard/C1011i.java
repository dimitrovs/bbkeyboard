package com.blackberry.inputmethod.keyboard.inputboard;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Resources;
import android.preference.PreferenceManager;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.blackberry.inputmethod.core.BlackBerryIME;
import com.blackberry.inputmethod.core.inputlogic.InputLogic;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.suggestions.SuggestionStripView;
import com.blackberry.inputmethod.core.utils.C0859a;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.core.utils.ResourceUtils;
import com.blackberry.inputmethod.keyboard.Key;
import com.blackberry.inputmethod.keyboard.Keyboard;
import com.blackberry.inputmethod.keyboard.KeyboardLayoutSet;
import com.blackberry.inputmethod.keyboard.KeyboardSwitcher;
import com.blackberry.inputmethod.keyboard.KeyboardTheme;
import com.blackberry.inputmethod.keyboard.SimplifiedKeyboardView;
import com.blackberry.inputmethod.keyboard.autofillintegration.AutoFillIntegrator;
import com.blackberry.inputmethod.keyboard.emoji.EmojiPalettesView;
import com.blackberry.inputmethod.keyboard.internal.KeySpec;
import com.blackberry.inputmethod.keyboard.internal.KeyboardIconsSet;
import com.blackberry.inputmethod.voice.VoiceInput;
import com.blackberry.keyboard.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.inputboard.i */
/* JADX INFO: loaded from: classes.dex */
public class C1011i implements SimplifiedKeyboardView.InterfaceC0949a {

    /* JADX INFO: renamed from: a */
    private static final String f5801a = "i";

    /* JADX INFO: renamed from: b */
    private final Context f5802b;

    /* JADX INFO: renamed from: c */
    private final SimplifiedKeyboardView mUnifiedInputMenuBarView;

    /* JADX INFO: renamed from: d */
    private final SimplifiedKeyboardView mUnifiedInputMenuBarViewEmoji;

    /* JADX INFO: renamed from: e */
    private final KeyboardLayoutSet f5805e;

    /* JADX INFO: renamed from: f */
    private final BlackBerryIME f5806f;

    /* JADX INFO: renamed from: g */
    private final KeyboardSwitcher f5807g;

    /* JADX INFO: renamed from: h */
    private boolean f5808h;

    /* JADX INFO: renamed from: i */
    private Map<Integer, InterfaceC1012j> f5809i;

    /* JADX INFO: renamed from: j */
    private final HandlerC1013k f5810j;

    /* JADX INFO: renamed from: k */
    private final List<Boolean> f5811k;

    /* JADX INFO: renamed from: l */
    private Key f5812l;

    @Override // com.blackberry.inputmethod.keyboard.SimplifiedKeyboardView.InterfaceC0949a
    /* JADX INFO: renamed from: a */
    public void mo6374a(Key key) {
    }

    /* JADX INFO: renamed from: a */
    public Map<Integer, InterfaceC1012j> m7036a() {
        return this.f5809i;
    }

    public C1011i(Context context, View view, BlackBerryIME blackBerryIME) {
        this.mUnifiedInputMenuBarView = (SimplifiedKeyboardView) view.findViewById(R.id.unified_input_menu_bar_view);
        this.mUnifiedInputMenuBarViewEmoji = (SimplifiedKeyboardView) view.findViewById(R.id.unified_input_menu_bar_view_emoji);
        this.mUnifiedInputMenuBarViewEmoji.setVisibility(8);
        this.mUnifiedInputMenuBarView.setVisibility(8);
        this.mUnifiedInputMenuBarView.setOnKeyEventListener(this);
        this.mUnifiedInputMenuBarViewEmoji.setOnKeyEventListener(this);
        this.f5802b = new ContextThemeWrapper(context, KeyboardTheme.m7466a(PreferenceManager.getDefaultSharedPreferences(context)).mStyleId);
        this.f5805e = m7033x();
        this.f5806f = blackBerryIME;
        this.f5807g = KeyboardSwitcher.getInstance();
        m7030b(false);
        this.f5809i = new HashMap();
        m7024A();
        this.f5811k = new ArrayList();
        this.f5810j = new HandlerC1013k(new HandlerC1013k.a() { // from class: com.blackberry.inputmethod.keyboard.inputboard.i.1
            @Override // com.blackberry.inputmethod.keyboard.inputboard.HandlerC1013k.a
            /* JADX INFO: renamed from: a */
            public void mo7066a() {
                C1011i.this.f5811k.clear();
                Keyboard keyboard = C1011i.this.mUnifiedInputMenuBarView.getKeyboard();
                if (keyboard != null) {
                    for (Key key : keyboard.getSortedKeys()) {
                        C1011i.this.f5811k.add(Boolean.valueOf(key.m6222ah()));
                        key.m6212a(false);
                    }
                }
            }

            @Override // com.blackberry.inputmethod.keyboard.inputboard.HandlerC1013k.a
            /* JADX INFO: renamed from: b */
            public void mo7067b() {
                Keyboard keyboard = C1011i.this.mUnifiedInputMenuBarView.getKeyboard();
                if (keyboard != null) {
                    List<Key> sortedKeys = keyboard.getSortedKeys();
                    if (C1011i.this.f5811k.size() == sortedKeys.size()) {
                        for (int i = 0; i < sortedKeys.size(); i++) {
                            sortedKeys.get(i).m6212a(((Boolean) C1011i.this.f5811k.get(i)).booleanValue());
                        }
                    }
                }
            }
        }, this.mUnifiedInputMenuBarView.getResources().getInteger(R.integer.config_typing_delay_inputboard_bar));
        this.f5806f.m4063a(this.f5810j);
    }

    /* JADX INFO: renamed from: b */
    public int m7043b() {
        if (!this.mUnifiedInputMenuBarView.isShown() || m7034y()) {
            return 0;
        }
        return this.mUnifiedInputMenuBarView.getHeight();
    }

    /* JADX INFO: renamed from: a */
    public void m7038a(int i, int i2) {
        this.mUnifiedInputMenuBarView.setTranslationY(i);
        this.mUnifiedInputMenuBarView.setTranslationZ(i2);
    }

    /* JADX INFO: renamed from: c */
    public int m7045c() {
        if (this.mUnifiedInputMenuBarViewEmoji.isShown()) {
            return this.mUnifiedInputMenuBarViewEmoji.getHeight();
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public void m7047d() {
        m7030b(false);
        this.mUnifiedInputMenuBarView.setOnKeyEventListener(null);
        this.mUnifiedInputMenuBarViewEmoji.setOnKeyEventListener(null);
        this.f5809i = null;
    }

    /* JADX INFO: renamed from: e */
    public void m7048e() {
        if (m7049f() && m7058o()) {
            m7037a(-37);
            m7053j();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m7042a(boolean z) {
        if (!m7034y() && (!this.mUnifiedInputMenuBarView.isShown() || z)) {
            C0861ab.m5530b(f5801a, "Showing Input Board Bar");
            m7030b(false);
            Keyboard keyboardM6734a = this.f5805e.m6734a(138, true);
            this.f5812l = keyboardM6734a.getKey(-3);
            this.mUnifiedInputMenuBarView.setKeyboard(keyboardM6734a);
            this.mUnifiedInputMenuBarViewEmoji.setKeyboard(keyboardM6734a);
            this.mUnifiedInputMenuBarView.setVisibility(0);
            m7040a(keyboardM6734a);
            this.f5806f.m4022A();
            this.f5806f.m4109ax().m4801x();
            this.mUnifiedInputMenuBarView.invalidate();
            return;
        }
        m7053j();
    }

    /* JADX INFO: renamed from: f */
    public boolean m7049f() {
        return this.mUnifiedInputMenuBarView.getVisibility() == 0 || this.mUnifiedInputMenuBarViewEmoji.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: a */
    public void m7039a(final SuggestionStripView suggestionStripView, int i) {
        if (m7034y() || this.mUnifiedInputMenuBarView.isShown()) {
            return;
        }
        if (i == 0) {
            this.f5806f.m4031J().m6167b().m6130f();
        }
        Resources resources = this.f5802b.getResources();
        Keyboard keyboardM6734a = this.f5805e.m6734a(138, true);
        this.f5806f.f3244b.m4185n();
        m7040a(keyboardM6734a);
        this.mUnifiedInputMenuBarView.setKeyboard(keyboardM6734a);
        this.mUnifiedInputMenuBarViewEmoji.setKeyboard(keyboardM6734a);
        this.mUnifiedInputMenuBarView.setVisibility(0);
        this.mUnifiedInputMenuBarView.setAlpha(0.0f);
        float fM5585a = ResourceUtils.m5585a(this.f5802b.getResources());
        this.mUnifiedInputMenuBarView.setTranslationX(fM5585a);
        this.mUnifiedInputMenuBarView.setTranslationY(suggestionStripView.isShown() ? suggestionStripView.getHeight() : 0);
        this.mUnifiedInputMenuBarView.animate().translationXBy(-fM5585a).setDuration(resources.getInteger(R.integer.config_input_board_bar_slide_in_animation)).setInterpolator(new AccelerateDecelerateInterpolator()).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: com.blackberry.inputmethod.keyboard.inputboard.i.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                C1011i.this.m7030b(true);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                C1011i.this.m7030b(false);
                C1011i.this.mUnifiedInputMenuBarView.setTranslationY(0.0f);
                suggestionStripView.setVisibility(8);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public void m7050g() {
        C0861ab.m5530b(f5801a, "Hiding Input Board Bar");
        m7030b(false);
        this.mUnifiedInputMenuBarView.setVisibility(8);
        m7054k();
    }

    /* JADX INFO: renamed from: h */
    public void m7051h() {
        C0861ab.m5530b(f5801a, "Hiding Input Board View");
        this.mUnifiedInputMenuBarView.setVisibility(8);
    }

    /* JADX INFO: renamed from: i */
    public void m7052i() {
        C0861ab.m5530b(f5801a, "Showing Input Board View");
        this.mUnifiedInputMenuBarView.setVisibility(0);
    }

    /* JADX INFO: renamed from: j */
    public void m7053j() {
        m7040a(this.mUnifiedInputMenuBarView.getKeyboard());
        this.mUnifiedInputMenuBarView.invalidate();
        m7032w();
    }

    /* JADX INFO: renamed from: w */
    private void m7032w() {
        Iterator<InterfaceC1012j> it = this.f5809i.values().iterator();
        while (it.hasNext()) {
            it.next().mo6434f();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m7029b(Key key, boolean z) {
        int iM6232c = key.m6232c();
        if (z && key.m6181C()) {
            iM6232c = key.m6235d();
        }
        if (iM6232c == com.blackberry.inputmethod.core.IncognitoMode.CODE_TOGGLE) {
            // Not in the original app: long press on the voice key.
            this.f5806f.toggleIncognitoMode();
            return;
        }
        if (!key.m6222ah()) {
            return;
        }
        m7037a(iM6232c);
        if (iM6232c == -3) {
            m7060q();
            if (m7055l()) {
                m7056m();
            } else {
                this.f5806f.m4068a(true, true);
            }
        } else if (iM6232c == -26) {
            this.f5806f.m4038Q();
        } else if (iM6232c == -45) {
            this.f5806f.m4037P();
        } else {
            InterfaceC1012j interfaceC1012j = this.f5809i.get(Integer.valueOf(iM6232c));
            if (interfaceC1012j != null) {
                if (interfaceC1012j.mo6439k()) {
                    interfaceC1012j.mo6436h();
                    if (iM6232c == -42 && this.f5806f.m4029H()) {
                        this.f5806f.m4068a(true, true);
                    }
                } else {
                    interfaceC1012j.mo6437i();
                    if (iM6232c == -37) {
                        m7051h();
                    }
                }
            }
        }
        m7057n();
        m7053j();
    }

    @Override // com.blackberry.inputmethod.keyboard.SimplifiedKeyboardView.InterfaceC0949a
    /* JADX INFO: renamed from: a */
    public void mo6375a(Key key, boolean z) {
        if (!z || m7034y()) {
            return;
        }
        m7029b(key, false);
    }

    @Override // com.blackberry.inputmethod.keyboard.SimplifiedKeyboardView.InterfaceC0949a
    /* JADX INFO: renamed from: b */
    public void mo6376b(Key key) {
        if (m7034y()) {
            return;
        }
        m7029b(key, true);
    }

    /* JADX INFO: renamed from: x */
    private KeyboardLayoutSet m7033x() {
        KeyboardLayoutSet.a aVar = new KeyboardLayoutSet.a(this.f5802b, null);
        aVar.m6746a(C0859a.m5499a(Locale.ENGLISH.toString(), "unified_input_menu"));
        Resources resources = this.f5802b.getResources();
        aVar.m6745a(ResourceUtils.m5585a(resources), resources.getDimensionPixelSize(R.dimen.config_suggestions_strip_height));
        aVar.m6748a();
        return aVar.m6751b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m7030b(boolean z) {
        this.f5808h = z;
    }

    /* JADX INFO: renamed from: y */
    private boolean m7034y() {
        return this.f5808h;
    }

    /* JADX INFO: renamed from: a */
    public void m7041a(InterfaceC1012j interfaceC1012j) {
        if (interfaceC1012j != null) {
            this.f5809i.put(Integer.valueOf(interfaceC1012j.getKeyCode()), interfaceC1012j);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m7037a(int i) {
        for (Map.Entry<Integer, InterfaceC1012j> entry : this.f5809i.entrySet()) {
            InterfaceC1012j value = entry.getValue();
            if (value != null && entry.getKey().intValue() != i && value.mo6439k()) {
                value.mo6436h();
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public void m7054k() {
        for (InterfaceC1012j interfaceC1012j : this.f5809i.values()) {
            if (interfaceC1012j != null) {
                interfaceC1012j.mo6436h();
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public boolean m7055l() {
        return KeyboardSwitcher.getInstance().m6839q().m7584g() != 0.0f;
    }

    /* JADX INFO: renamed from: m */
    public void m7056m() {
        m7042a(true);
        m7057n();
    }

    /* JADX INFO: renamed from: z */
    private boolean m7035z() {
        return m7055l() && !m7058o();
    }

    /* JADX INFO: renamed from: n */
    public void m7057n() {
        Keyboard keyboard = this.mUnifiedInputMenuBarView.getKeyboard();
        if (keyboard == null) {
            return;
        }
        if (m7035z()) {
            Key keyM6604b = keyboard.getKey(-3);
            if (keyM6604b != null) {
                keyboard.m6602a(keyM6604b, m7025a(keyM6604b, keyboard));
            }
        } else {
            Key keyM6604b2 = keyboard.getKey(-26);
            if (keyM6604b2 != null) {
                keyboard.m6602a(keyM6604b2, this.f5812l);
            }
        }
        m7040a(this.mUnifiedInputMenuBarView.getKeyboard());
        this.mUnifiedInputMenuBarView.invalidate();
    }

    /* JADX INFO: renamed from: a */
    private Key m7025a(Key key, Keyboard keyboard) {
        return new Key(new KeySpec(key.m6239e(), KeyboardIconsSet.getIconId("input_settings_key"), -26, key.m6198T()), KeySpec.m7444a(), key.m6182D(), key.m6244h(), key.m6247k(), key.getCode(), key.mo6216ab(), key.mo6217ac(), key.m6204Z() + keyboard.f5316l, key.m6215aa() + keyboard.f5315k, keyboard.f5316l, keyboard.f5315k, key.m6243g(), key.getMoreKeys(), key.m6249m(), key.m6197S(), key.m6246j(), key.m6202X());
    }

    /* JADX INFO: renamed from: o */
    public boolean m7058o() {
        for (InterfaceC1012j interfaceC1012j : this.f5809i.values()) {
            if (interfaceC1012j != null && interfaceC1012j.mo6439k()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public void m7044b(int i) {
        this.mUnifiedInputMenuBarViewEmoji.setVisibility(i);
    }

    /* JADX INFO: renamed from: p */
    public void m7059p() {
        m7037a(-11);
        InterfaceC1012j interfaceC1012j = this.f5809i.get(-11);
        if (interfaceC1012j != null) {
            interfaceC1012j.mo6437i();
        }
        m7053j();
    }

    /* JADX INFO: renamed from: q */
    public void m7060q() {
        m7031d(-14);
    }

    /* JADX INFO: renamed from: r */
    public void m7061r() {
        m7031d(-11);
    }

    /* JADX INFO: renamed from: s */
    public void m7062s() {
        m7061r();
    }

    /* JADX INFO: renamed from: t */
    public void m7063t() {
        if (this.mUnifiedInputMenuBarViewEmoji.isShown()) {
            m7060q();
        }
        this.mUnifiedInputMenuBarViewEmoji.setVisibility(8);
    }

    /* JADX INFO: renamed from: u */
    public void m7064u() {
        m7051h();
    }

    /* JADX INFO: renamed from: v */
    public void m7065v() {
        m7042a(true);
    }

    /* JADX INFO: renamed from: c */
    public void m7046c(int i) {
        if (i == 8) {
            m7060q();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m7040a(Keyboard keyboard) {
        boolean z;
        InterfaceC1012j value;
        if (keyboard == null) {
            C0861ab.m5534e(f5801a, "invoked with null keyboard");
            return;
        }
        if (this.mUnifiedInputMenuBarView.getVisibility() != 8) {
            z = true;
            for (Map.Entry<Integer, InterfaceC1012j> entry : m7036a().entrySet()) {
                int iIntValue = entry.getKey().intValue();
                Key keyM6604b = keyboard.getKey(iIntValue);
                boolean z2 = false;
                if (keyM6604b != null && (value = entry.getValue()) != null) {
                    boolean zMo6439k = value.mo6439k();
                    boolean zMo6440l = value.mo6440l();
                    if (zMo6439k) {
                        if (zMo6440l) {
                            z = false;
                        } else {
                            value.mo6436h();
                        }
                    }
                    if (zMo6439k && zMo6440l) {
                        z2 = true;
                    }
                    keyM6604b.m6230b(z2);
                    keyM6604b.m6212a(zMo6440l);
                } else {
                    C0861ab.m5530b(f5801a, String.format(Locale.getDefault(), "Key with code %d was not found in the IBB keyboard layout", Integer.valueOf(iIntValue)));
                }
            }
        } else {
            z = true;
        }
        Key keyM6604b2 = keyboard.getKey(-3);
        if (keyM6604b2 != null) {
            keyM6604b2.m6212a(true);
            keyM6604b2.m6230b(z);
            if (z) {
                m7037a(-37);
                return;
            }
            return;
        }
        C0861ab.m5533d(f5801a, "The alphabet key was not found in the keyboard layout");
    }

    /* JADX INFO: renamed from: d */
    private void m7031d(int i) {
        InputLogic inputLogicM4105at = this.f5806f.m4105at();
        this.f5807g.onCodeInput(i, inputLogicM4105at.getCurrentAutoCapsState(Settings.getInstance().getCurrent()), inputLogicM4105at.getCurrentRecapitalizeState());
    }

    /* JADX INFO: renamed from: A */
    private void m7024A() {
        EmojiPalettesView emojiPalettesView;
        C1008f c1008fM4107av = this.f5806f.m4107av();
        if (c1008fM4107av != null) {
            m7041a(c1008fM4107av);
        }
        VoiceInput voiceInputM4080aH = this.f5806f.m4080aH();
        if (voiceInputM4080aH != null) {
            m7041a(voiceInputM4080aH);
        }
        InterfaceC1012j interfaceC1012jM6445q = AutoFillIntegrator.m6423a(this.f5806f.getApplicationContext()).m6445q();
        if (interfaceC1012jM6445q != null) {
            m7041a(interfaceC1012jM6445q);
        }
        C1005c c1005cM4108aw = this.f5806f.m4108aw();
        if (c1005cM4108aw != null) {
            m7041a(c1005cM4108aw);
        }
        KeyboardSwitcher keyboardSwitcher = KeyboardSwitcher.getInstance();
        if (keyboardSwitcher == null || (emojiPalettesView = keyboardSwitcher.getEmojiPalettesView()) == null) {
            return;
        }
        m7041a(emojiPalettesView);
    }
}
