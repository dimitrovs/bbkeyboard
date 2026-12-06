package com.blackberry.inputmethod.core.inputlogic;

import android.content.Context;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.SuggestionSpan;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.EditorInfo;
import com.blackberry.basl.BlackBerryTokenizer;
import com.blackberry.inputmethod.compat.CursorAnchorInfoCompatWrapper;
import com.blackberry.inputmethod.compat.SuggestionSpanUtils;
import com.blackberry.inputmethod.core.IncognitoMode;
import com.blackberry.inputmethod.core.BlackBerryIME;
import com.blackberry.inputmethod.core.C0713o;
import com.blackberry.inputmethod.core.C0722q;
import com.blackberry.inputmethod.core.C0732s;
import com.blackberry.inputmethod.core.C0841t;
import com.blackberry.inputmethod.core.Dictionary;
import com.blackberry.inputmethod.core.DictionaryFacilitator;
import com.blackberry.inputmethod.core.EnumC0690f;
import com.blackberry.inputmethod.core.PrevWordsInfo;
import com.blackberry.inputmethod.core.RichInputConnection;
import com.blackberry.inputmethod.core.SubtypeSwitcher;
import com.blackberry.inputmethod.core.Suggest;
import com.blackberry.inputmethod.core.SuggestedWords;
import com.blackberry.inputmethod.core.WordComposer;
import com.blackberry.inputmethod.core.enterprise.C0688a;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.settings.SettingsValues;
import com.blackberry.inputmethod.core.settings.SettingsValuesForSuggestion;
import com.blackberry.inputmethod.core.settings.SpacingAndPunctuations;
import com.blackberry.inputmethod.core.suggestions.InterfaceC0840e;
import com.blackberry.inputmethod.core.utils.AsyncResultHolder;
import com.blackberry.inputmethod.core.utils.C0860aa;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.core.utils.C0863ad;
import com.blackberry.inputmethod.core.utils.C0864ae;
import com.blackberry.inputmethod.core.utils.C0875ap;
import com.blackberry.inputmethod.core.utils.C0879at;
import com.blackberry.inputmethod.core.utils.C0902v;
import com.blackberry.inputmethod.core.utils.EmojiUtils;
import com.blackberry.inputmethod.core.utils.ScriptUtils;
import com.blackberry.inputmethod.core.utils.StringUtils;
import com.blackberry.inputmethod.keyboard.C1074p;
import com.blackberry.inputmethod.keyboard.Keyboard;
import com.blackberry.inputmethod.keyboard.KeyboardSwitcher;
import com.blackberry.inputmethod.keyboard.ProximityInfo;
import com.blackberry.inputmethod.keyboard.TextDecoratorUiOperator;
import com.blackberry.inputmethod.p052c.C0625a;
import com.blackberry.inputmethod.p059e.C0914a;
import com.blackberry.inputmethod.p059e.C0920g;
import com.blackberry.inputmethod.p061g.C0932e;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.inputmethod.tutorial.C1096d;
import com.blackberry.nuanceshim.NuanceSDK;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.TreeSet;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.c.a */
/* JADX INFO: loaded from: classes.dex */
public final class InputLogic implements NuanceSDK.InterfaceC1132a {

    /* JADX INFO: renamed from: k */
    private static final String f3453k = "a";

    /* JADX INFO: renamed from: A */
    private String mEnteredText;

    /* JADX INFO: renamed from: B */
    private boolean f3455B;

    /* JADX INFO: renamed from: C */
    private boolean f3456C;

    /* JADX INFO: renamed from: D */
    private long mDoubleSpacePeriodCountdownStart;

    /* JADX INFO: renamed from: H */
    private C0932e f3461H;

    /* JADX INFO: renamed from: I */
    private boolean f3462I;

    /* JADX INFO: renamed from: J */
    private C0940h f3463J;

    /* JADX INFO: renamed from: c */
    public final Suggest f3467c;

    /* JADX INFO: renamed from: f */
    public final WordComposer f3470f;

    /* JADX INFO: renamed from: g */
    public final C0722q f3471g;

    /* JADX INFO: renamed from: h */
    public final RichInputConnection f3472h;

    /* JADX INFO: renamed from: l */
    private final BlackBerryIME f3475l;

    /* JADX INFO: renamed from: m */
    private final InterfaceC0840e f3476m;

    /* JADX INFO: renamed from: n */
    private InputLogicHandler f3477n;

    /* JADX INFO: renamed from: o */
    private int f3478o;

    /* JADX INFO: renamed from: p */
    private final DictionaryFacilitator f3479p;

    /* JADX INFO: renamed from: s */
    private int f3482s;

    /* JADX INFO: renamed from: t */
    private int f3483t;

    /* JADX INFO: renamed from: u */
    private int f3484u;

    /* JADX INFO: renamed from: v */
    private long mLastKeyTime;

    /* JADX INFO: renamed from: a */
    public SuggestedWords f3465a = SuggestedWords.EMPTY;

    /* JADX INFO: renamed from: b */
    public SuggestedWords f3466b = SuggestedWords.EMPTY;

    /* JADX INFO: renamed from: q */
    private final C1074p f3480q = new C1074p(new C1074p.b() { // from class: com.blackberry.inputmethod.core.c.a.1
        @Override // com.blackberry.inputmethod.keyboard.C1074p.b
        /* JADX INFO: renamed from: a */
        public void mo4511a(String str) {
            InputLogic.this.f3475l.mo4064a(str);
            InputLogic.this.f3475l.mo4024C();
        }
    });

    /* JADX INFO: renamed from: d */
    public C0713o f3468d = C0713o.f3704i;

    /* JADX INFO: renamed from: e */
    public C0841t f3469e = new C0841t();

    /* JADX INFO: renamed from: r */
    private final C0864ae f3481r = new C0864ae();

    /* JADX INFO: renamed from: w */
    private final TreeSet<Long> mCurrentlyPressedHardwareKeys = new TreeSet<>();

    /* JADX INFO: renamed from: x */
    private boolean f3487x = false;

    /* JADX INFO: renamed from: y */
    private boolean f3488y = false;

    /* JADX INFO: renamed from: z */
    private final C0677d f3489z = new C0677d(this);

    /* JADX INFO: renamed from: E */
    private boolean f3458E = false;

    /* JADX INFO: renamed from: F */
    private boolean f3459F = false;

    /* JADX INFO: renamed from: G */
    private boolean f3460G = false;

    /* JADX INFO: renamed from: i */
    boolean f3473i = false;

    /* JADX INFO: renamed from: j */
    int f3474j = -2;

    // Not in the original app: whether incognito mode was on when learning was last set up
    // (see IncognitoMode).
    private boolean mNoPersonalizedLearning = false;

    /* JADX INFO: renamed from: K */
    private int mAutoCommitSequenceNumber = 0;

    public InputLogic(BlackBerryIME blackBerryIME, InterfaceC0840e interfaceC0840e, DictionaryFacilitator dictionaryFacilitator) {
        this.f3477n = InputLogicHandler.f3498d;
        this.f3475l = blackBerryIME;
        C0732s.m4875a().setAutoCommitCallbackHandler(this);
        this.f3476m = interfaceC0840e;
        this.f3470f = new WordComposer(C0732s.m4875a());
        this.f3471g = new C0722q();
        this.f3472h = new RichInputConnection(blackBerryIME);
        this.f3477n = InputLogicHandler.f3498d;
        this.f3467c = new Suggest(dictionaryFacilitator);
        this.f3479p = dictionaryFacilitator;
        this.f3461H = null;
        this.f3462I = false;
        this.f3455B = false;
    }

    /* JADX INFO: renamed from: a */
    public void m4465a(String str, SettingsValues settingsValues) {
        this.mEnteredText = null;
        m4425e(true);
        this.f3470f.m4338a(str);
        m4466a(true);
        C0732s.m4875a().clear();
        this.f3482s = 0;
        this.mAutoCommitSequenceNumber = 0;
        this.f3483t = 0;
        this.f3484u = 0;
        this.f3478o = 0;
        this.f3481r.m5566c();
        this.f3465a = SuggestedWords.EMPTY;
        this.f3466b = SuggestedWords.EMPTY;
        this.f3472h.m5820a(this.f3489z);
        this.f3472h.m5852p();
        m4495e();
        InputLogicHandler inputLogicHandler = InputLogicHandler.f3498d;
        InputLogicHandler inputLogicHandler2 = this.f3477n;
        if (inputLogicHandler == inputLogicHandler2) {
            this.f3477n = new InputLogicHandler(this.f3475l, this);
        } else {
            inputLogicHandler2.mo4515a();
        }
        this.f3472h.requestCursorUpdates(true, true);
        this.f3480q.m7492a();
        this.f3461H = new C0932e();
        this.f3462I = false;
    }

    /* JADX INFO: renamed from: b */
    public void m4478b(String str, SettingsValues settingsValues) {
        m4444a();
        m4465a(str, settingsValues);
    }

    /* JADX INFO: renamed from: a */
    public void m4453a(SettingsValues settingsValues) {
        if (this.f3470f.m4354g()) {
            this.f3472h.m5816a();
            m4459a(settingsValues, "", EnumC0690f.INTERNAL);
            this.f3472h.m5831b();
            return;
        }
        m4502h();
    }

    /* JADX INFO: renamed from: a */
    public void m4444a() {
        if (this.f3470f.m4354g() || this.f3471g.m4834a()) {
            this.f3472h.m5840e();
            this.f3471g.m4837c();
            this.f3470f.m4347c();
        }
        m4466a(true);
        this.f3472h.m5835c();
        this.f3477n.mo4515a();
        this.f3465a = SuggestedWords.EMPTY;
        m4504j();
    }

    /* JADX INFO: renamed from: b */
    public void m4472b() {
        InputLogicHandler inputLogicHandler = this.f3477n;
        this.f3477n = InputLogicHandler.f3498d;
        inputLogicHandler.m4519b();
        this.f3479p.m4652b();
    }

    /* JADX INFO: renamed from: a */
    public C0920g m4441a(SettingsValues settingsValues, C0914a c0914a, int i, boolean z, BlackBerryIME.HandlerC0650c handlerC0650c) {
        this.f3462I = false;
        String string = c0914a.m5933n().toString();
        C0920g c0920g = new C0920g(settingsValues, c0914a, SystemClock.uptimeMillis(), this.f3478o, getActualCapsMode(settingsValues, i));
        this.f3472h.m5816a();
        if (this.f3470f.m4354g()) {
            m4390a(settingsValues, string, handlerC0650c, EnumC0690f.INTERNAL);
        } else {
            m4466a(true);
        }
        handlerC0650c.m4161a(1);
        String strM4443a = m4443a(string);
        if (4 == this.f3478o) {
            m4412b(settingsValues, EnumC0690f.INTERNAL);
        }
        this.f3472h.m5821a(strM4443a, 1);
        this.f3472h.m5831b();
        this.f3478o = 0;
        this.mEnteredText = strM4443a;
        this.f3455B = z;
        c0920g.m6004g();
        c0920g.m5994a(1);
        return c0920g;
    }

    /* JADX INFO: renamed from: a */
    private boolean shouldShowAddToDictionaryHint(SuggestedWords.SuggestedWordInfo suggestedWordInfo) {
        return (suggestedWordInfo.isKindOf(0) || suggestedWordInfo.isKindOf(10)) && !this.f3479p.isValidWord(suggestedWordInfo.mWord, true);
    }

    /* JADX INFO: renamed from: a */
    public C0920g m4440a(SettingsValues settingsValues, SuggestedWords.SuggestedWordInfo suggestedWordInfo, BlackBerryIME.InterfaceC0648a interfaceC0648a, int i, BlackBerryIME.HandlerC0650c handlerC0650c, EnumC0690f enumC0690f) {
        String strMo4204c;
        boolean zM4410a;
        SuggestedWords suggestedWords = this.f3465a;
        String strM4471b = m4471b(suggestedWordInfo.mWord);
        m4495e();
        if (strM4471b.length() == 1 && suggestedWords.isPunctuationSuggestions()) {
            return m4442a(settingsValues, C0914a.m5919b(suggestedWordInfo), interfaceC0648a, EnumC0690f.UNKNOWN, i, handlerC0650c);
        }
        if (EmojiUtils.m5741a(strM4471b)) {
            this.f3463J.m6167b().m6129e(enumC0690f);
        }
        C0920g c0920g = new C0920g(settingsValues, C0914a.m5915a(suggestedWordInfo), SystemClock.uptimeMillis(), this.f3478o, interfaceC0648a.mo4152a());
        c0920g.m6004g();
        this.f3472h.m5816a();
        if (suggestedWordInfo.isKindOf(6)) {
            this.f3465a = SuggestedWords.EMPTY;
            this.f3466b = SuggestedWords.EMPTY;
            this.f3476m.mo4032K();
            c0920g.m5994a(1);
            m4466a(true);
            this.f3472h.commitCompletion(suggestedWordInfo.mApplicationSpecifiedCompletionInfo);
            this.f3472h.m5831b();
            return c0920g;
        }
        if (this.f3479p.m4654d()) {
            strMo4204c = this.f3479p.m4653c().mo4204c(this.f3472h.m5858v() + strM4471b);
        } else {
            strMo4204c = " ";
        }
        boolean zShouldShowAddToDictionaryHint = shouldShowAddToDictionaryHint(suggestedWordInfo);
        this.f3459F = this.f3472h.m5827a(strMo4204c);
        if (C0860aa.m5521g(SubtypeSwitcher.getInstance().getCurrentSubtypeLocale())) {
            zM4410a = m4410a(settingsValues, suggestedWordInfo, C0713o.a.MANUAL_PICK, enumC0690f, c0920g, handlerC0650c, strMo4204c);
        } else {
            m4379a(settingsValues, strM4471b, C0713o.a.MANUAL_PICK, strMo4204c, enumC0690f);
            zM4410a = true;
        }
        this.f3458E = true;
        this.f3472h.m5831b();
        this.f3468d.m4803a();
        this.f3478o = 0;
        c0920g.m5994a(1);
        if (zShouldShowAddToDictionaryHint) {
            this.f3476m.mo4115b(strM4471b);
        } else if (zM4410a) {
            handlerC0650c.m4161a(0);
        }
        return c0920g;
    }

    /* JADX INFO: renamed from: a */
    public boolean onUpdateSelection(int i, int i2, int i3, int i4, SettingsValues settingsValues) {
        if (this.f3472h.isBelatedExpectedUpdate(i, i3, i2, i4)) {
            return false;
        }
        this.f3462I = false;
        this.f3478o = 0;
        boolean z = (i == i3 && i2 == i4 && this.f3470f.m4354g()) ? false : true;
        boolean z2 = (i == i2 && i3 == i4) ? false : true;
        int i5 = i3 - i;
        if (z2 || !settingsValues.f4163x || (z && !this.f3470f.moveCursorByAndReturnIfInsideComposingWord(i5))) {
            resetEntireInputState(i3, i4, false);
        } else {
            m4503i();
            this.f3472h.resetCachesUponCursorMoveAndReturnSuccess(i3, i4, false);
            m4502h();
        }
        this.f3480q.m7492a();
        this.f3472h.m5842f();
        this.f3475l.f3244b.m4168a(true, true);
        return true;
    }

    /* JADX INFO: renamed from: h */
    private long m4431h(KeyEvent keyEvent) {
        return (((long) keyEvent.getDeviceId()) << 32) + ((long) keyEvent.getKeyCode());
    }

    /* JADX INFO: renamed from: a */
    public boolean m4468a(KeyEvent keyEvent) {
        return keyEvent.getRepeatCount() > 0 && this.mCurrentlyPressedHardwareKeys.contains(Long.valueOf(m4431h(keyEvent)));
    }

    /* JADX INFO: renamed from: b */
    public boolean m4480b(KeyEvent keyEvent) {
        return keyEvent.getRepeatCount() > 0 && !this.mCurrentlyPressedHardwareKeys.contains(Long.valueOf(m4431h(keyEvent)));
    }

    /* JADX INFO: renamed from: c */
    public boolean m4489c(KeyEvent keyEvent) {
        return this.mCurrentlyPressedHardwareKeys.contains(Long.valueOf(m4431h(keyEvent)));
    }

    /* JADX INFO: renamed from: d */
    public void m4493d(KeyEvent keyEvent) {
        this.mCurrentlyPressedHardwareKeys.add(Long.valueOf(m4431h(keyEvent)));
    }

    /* JADX INFO: renamed from: e */
    public boolean m4497e(KeyEvent keyEvent) {
        return this.mCurrentlyPressedHardwareKeys.remove(Long.valueOf(m4431h(keyEvent)));
    }

    /* JADX INFO: renamed from: a */
    public void m4445a(int i) {
        if (i == -1) {
            this.f3487x = true;
        } else if (i != -5) {
            this.f3487x = false;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m4473b(int i) {
        if (i != -5) {
            this.f3487x = false;
        }
    }

    /* JADX INFO: renamed from: f */
    public void m4499f(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getRepeatCount() == 0) {
            if (keyCode == 59 || keyCode == 60) {
                this.f3487x = true;
            } else if (keyCode != 67) {
                this.f3487x = false;
            }
            if (keyCode == 67) {
                this.f3488y = true;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public void m4501g(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 67) {
            this.f3487x = false;
        } else {
            this.f3488y = false;
        }
    }

    /* JADX INFO: renamed from: a */
    public C0920g m4442a(SettingsValues settingsValues, C0914a c0914a, BlackBerryIME.InterfaceC0648a interfaceC0648a, EnumC0690f enumC0690f, int i, BlackBerryIME.HandlerC0650c handlerC0650c) {
        C0914a c0914a2;
        C1096d c1096dM7843q;
        Keyboard keyboardM6834l;
        C0914a c0914aM5920b = c0914a;
        int i2 = c0914aM5920b.f4623a;
        if (EmojiUtils.m5740a(i2)) {
            this.f3463J.m6167b().m6131f(enumC0690f);
        } else if (StringUtils.m5479b(i2)) {
            this.f3463J.m6167b().m6125d(enumC0690f);
        }
        KeyboardSwitcher keyboardSwitcherM4088ac = this.f3475l.m4088ac();
        if (keyboardSwitcherM4088ac != null) {
            if (keyboardSwitcherM4088ac.m6788R() || keyboardSwitcherM4088ac.m6809ab()) {
                c0914aM5920b = C0914a.m5920b(c0914a);
            }
            if (keyboardSwitcherM4088ac.m6809ab()) {
                this.f3463J.m6167b().m6101a(i2, enumC0690f != EnumC0690f.SOFTWARE);
                if (i2 != -1 && (c1096dM7843q = this.f3475l.m4097al().m7843q(this.f3475l)) != null && (keyboardM6834l = keyboardSwitcherM4088ac.m6834l()) != null) {
                    c1096dM7843q.m7747a(this.f3475l, keyboardM6834l.mId.mElementId);
                }
            }
            c0914a2 = c0914aM5920b;
        } else {
            c0914a2 = c0914aM5920b;
        }
        C0920g c0920g = new C0920g(settingsValues, c0914a2, SystemClock.uptimeMillis(), this.f3478o, getActualCapsMode(settingsValues, interfaceC0648a.mo4152a()));
        c0920g.m5999b(interfaceC0648a.mo4153b());
        c0920g.m5995a(enumC0690f);
        if (c0914a2.f4625c != -5 || c0920g.f4658c > this.mLastKeyTime + 200) {
            this.f3482s = 0;
            this.f3483t = 0;
            this.f3484u = 0;
        }
        this.f3467c.m4276b(false);
        this.mLastKeyTime = c0920g.f4658c;
        this.f3472h.m5816a();
        if (!this.f3470f.m4354g()) {
            this.f3456C = false;
        }
        C0914a c0914aM4385a = m4437v() ? m4385a(c0914a2) : c0914a2;
        if (settingsValues.mAutoCap && !c0914aM4385a.m5927h()) {
            c0914aM4385a = m4423e(c0914aM4385a, c0920g);
        }
        if (c0914aM4385a.f4623a != 32) {
            m4495e();
            this.f3458E = false;
        }
        boolean lastEventWasSpace = false;
        boolean predictionFlag = false;
        boolean predictionHandled = false;
        boolean replacedByPrediction = false;
        C0914a currentEvent = c0914aM4385a;
        while (currentEvent != null) {
            C0914a processedEvent;
            if (currentEvent.m5924e()) {
                this.f3462I = false;
                m4395a(currentEvent, c0920g);
                processedEvent = currentEvent;
            } else if (currentEvent.m5922c()) {
                m4392a(currentEvent, settingsValues, c0920g, i);
                processedEvent = currentEvent;
            } else {
                C0914a eventToHandle = currentEvent;
                C0932e c0932e = this.f3461H;
                if (c0932e != null) {
                    if (c0932e.m6073a() && currentEvent.f4623a == 32) {
                        this.f3461H.m6074b();
                        this.f3467c.m4274a(false);
                    }
                    if (m4438w() && !predictionHandled) {
                        C0932e.b result = m4426f(currentEvent, c0920g);
                        predictionFlag = result.f4773d;
                        C0914a resultEvent = result.f4770a;
                        predictionHandled = true;
                        if (result.f4772c && !C0860aa.m5514d()) {
                            c0920g.m5995a(EnumC0690f.INTERNAL);
                            currentEvent = resultEvent;
                            replacedByPrediction = true;
                            continue;
                        }
                        eventToHandle = resultEvent;
                    }
                }
                m4393a(eventToHandle, settingsValues, c0920g, i, handlerC0650c, replacedByPrediction);
                lastEventWasSpace = eventToHandle.f4623a == 32;
                processedEvent = eventToHandle;
            }
            currentEvent = processedEvent.f4629g;
        }
        if (c0920g.m6005h()) {
            this.f3462I = (c0920g.m6007j() && lastEventWasSpace) || predictionFlag;
        }
        if (!c0920g.m6007j() && c0914a2.f4625c != -1 && c0914a2.f4625c != -2 && c0914a2.f4625c != -3 && !m4429f(c0920g.f4656a, i2) && (this.f3470f.m4354g() || c0914a2.f4625c != -5)) {
            this.f3468d.m4803a();
        }
        if (-5 != c0914a2.f4625c) {
            this.mEnteredText = null;
        }
        this.f3472h.m5831b();
        return c0920g;
    }

    /* JADX INFO: renamed from: q */
    private void m4432q() {
        int expectedSelEnd = this.f3472h.getExpectedSelEnd() - this.f3472h.getExpectedSelStart();
        RichInputConnection richInputConnection = this.f3472h;
        richInputConnection.setSelection(richInputConnection.getExpectedSelEnd(), this.f3472h.getExpectedSelEnd());
        if (expectedSelEnd > 0) {
            this.f3472h.m5836c(expectedSelEnd, 0);
        } else {
            this.f3472h.m5836c(0, expectedSelEnd * (-1));
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m4488c() {
        return this.f3472h.m5855s() || this.f3472h.getExpectedSelStart() > 0;
    }

    /* JADX INFO: renamed from: c */
    private boolean m4415c(SettingsValues settingsValues, int i) {
        int codePointSize;
        int i2;
        if (this.f3470f.m4354g() || this.f3471g.m4834a()) {
            codePointSize = this.f3470f.m4354g() ? this.f3470f.getCodePointSize() : this.f3471g.m4839e();
            this.f3472h.m5840e();
            this.f3471g.m4837c();
            this.f3470f.m4347c();
        } else {
            codePointSize = 0;
        }
        m4466a(true);
        CharSequence charSequenceM5815a = this.f3472h.m5815a(NuanceSDK.MAX_CONTEXT_LENGTH, 0);
        int length = charSequenceM5815a == null ? 0 : charSequenceM5815a.length();
        if ((codePointSize > 0 ? codePointSize : length) == 0) {
            C0861ab.m5533d(f3453k, "Failed to get text before cursor despite expected selection start of " + i);
            return false;
        }
        int iCodePointBefore = Character.codePointBefore(charSequenceM5815a, length);
        if (iCodePointBefore == 10) {
            i2 = length - 1;
        } else if (length <= 0) {
            i2 = length;
        } else if (codePointSize <= 0) {
            i2 = (Character.isSupplementaryCodePoint(iCodePointBefore) ? length - 1 : length) - 1;
        } else {
            i2 = length - codePointSize;
        }
        int i3 = length - i2;
        if (i3 > 0) {
            C0861ab.m5530b(f3453k, i3 + " chars deleted on swipe.");
            this.f3472h.m5836c(i3, 0);
            return true;
        }
        C0861ab.m5533d(f3453k, "Failed to delete anything on delete gesture despite text before cursor");
        return false;
    }

    /* JADX INFO: renamed from: d */
    private boolean m4420d(SettingsValues settingsValues, int i) {
        int length;
        int i2;
        List<String> sequence;
        int size;
        if (this.f3470f.m4354g() || this.f3471g.m4834a()) {
            this.f3472h.m5840e();
            this.f3471g.m4837c();
            this.f3470f.m4347c();
        }
        m4466a(true);
        CharSequence charSequenceM5815a = this.f3472h.m5815a(NuanceSDK.MAX_CONTEXT_LENGTH, 0);
        int length2 = charSequenceM5815a == null ? 0 : charSequenceM5815a.length();
        if (length2 <= 0 || (size = (sequence = BlackBerryTokenizer.toSequence(new BlackBerryTokenizer(C0732s.m4875a().getPrimaryLanguage()).split(charSequenceM5815a.toString()))).size()) <= 0 || (length = sequence.get(size - 1).length()) <= 0) {
            length = length2;
        }
        if (length == 0) {
            C0861ab.m5533d(f3453k, "Failed to get text before cursor despite expected selection start of " + i);
            return false;
        }
        int iCodePointBefore = Character.codePointBefore(charSequenceM5815a, length2);
        if (iCodePointBefore == 10) {
            i2 = length2 - 1;
        } else {
            int iCodePointBefore2 = iCodePointBefore;
            int i3 = length2;
            int i4 = 0;
            while (i3 > 0 && Character.isWhitespace(iCodePointBefore2) && iCodePointBefore2 != 10) {
                if (Character.isSupplementaryCodePoint(iCodePointBefore2)) {
                    i3--;
                }
                i3--;
                if (i3 > 0) {
                    iCodePointBefore2 = Character.codePointBefore(charSequenceM5815a, i3);
                    i4++;
                }
            }
            int i5 = (length2 - length) - i4;
            if (i3 <= 0) {
                i2 = i3;
            } else if (Character.isIdeographic(iCodePointBefore2)) {
                if (Character.isSupplementaryCodePoint(iCodePointBefore2)) {
                    i3--;
                }
                i2 = i3 - 1;
            } else {
                while (i3 > 0 && !Character.isWhitespace(iCodePointBefore2) && i3 > i5 && (i3 >= length2 - 1 || !settingsValues.mSpacingAndPunctuations.m5194b(iCodePointBefore2))) {
                    if (Character.isSupplementaryCodePoint(iCodePointBefore2)) {
                        i3--;
                    }
                    i3--;
                    if (i3 > 0) {
                        iCodePointBefore2 = Character.codePointBefore(charSequenceM5815a, i3);
                    }
                }
                i2 = i3;
            }
        }
        int i6 = length2 - i2;
        if (i6 > 0) {
            C0861ab.m5530b(f3453k, i6 + " chars deleted on swipe.");
            this.f3472h.m5836c(i6, 0);
            return true;
        }
        C0861ab.m5533d(f3453k, "Failed to delete anything on delete gesture despite text before cursor");
        return false;
    }

    /* JADX INFO: renamed from: b */
    public boolean m4481b(SettingsValues settingsValues) {
        this.f3462I = false;
        if (this.f3472h.m5855s()) {
            m4432q();
            return true;
        }
        int expectedSelStart = this.f3472h.getExpectedSelStart();
        if (expectedSelStart <= 0) {
            return false;
        }
        if (m4508n()) {
            m4506l();
            this.f3472h.m5836c(expectedSelStart, 0);
            return true;
        }
        if (m4439x()) {
            return m4415c(settingsValues, expectedSelStart);
        }
        return m4420d(settingsValues, expectedSelStart);
    }

    /* JADX INFO: renamed from: c */
    private boolean m4417c(C0920g c0920g) {
        if (!m4481b(c0920g.f4656a)) {
            return false;
        }
        this.f3463J.m6167b().m6123c(c0920g.m5998b());
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m4455a(SettingsValues settingsValues, int i, BlackBerryIME.HandlerC0650c handlerC0650c) {
        this.f3466b = this.f3465a;
        this.f3477n.mo4520c();
        handlerC0650c.m4163a(SuggestedWords.EMPTY);
        handlerC0650c.m4185n();
        this.f3472h.m5816a();
        if (!this.f3470f.m4354g()) {
            this.f3472h.m5842f();
            m4502h();
        } else if (this.f3470f.m4357j()) {
            resetEntireInputState(this.f3472h.getExpectedSelStart(), this.f3472h.getExpectedSelEnd(), true);
        }
        int iM5844h = this.f3472h.m5844h();
        if (Character.isLetterOrDigit(iM5844h) || settingsValues.m5186g(iM5844h)) {
            boolean z = i != getCurrentAutoCapsState(settingsValues);
            this.f3478o = 4;
            if (!z) {
                this.f3475l.m4034M();
            }
        }
        this.f3472h.m5831b();
        this.f3470f.m4348c(getActualCapsMode(settingsValues, i));
    }

    /* JADX INFO: renamed from: c */
    public void m4486c(SettingsValues settingsValues) {
        this.f3477n.mo4516a(-1);
    }

    /* JADX INFO: renamed from: a */
    public void m4452a(EnumC0690f enumC0690f) {
        this.f3477n.mo4518a(-1, enumC0690f);
    }

    /* JADX INFO: renamed from: a */
    public void m4450a(BlackBerryIME.HandlerC0650c handlerC0650c) {
        this.f3477n.mo4522e();
        handlerC0650c.m4163a(SuggestedWords.EMPTY);
    }

    /* JADX INFO: renamed from: a */
    public void m4451a(SuggestedWords suggestedWords, SettingsValues settingsValues, BlackBerryIME.HandlerC0650c handlerC0650c) {
        String strMo4284a;
        int kind;
        if (SuggestedWords.EMPTY != suggestedWords) {
            if (suggestedWords.mWillAutoCorrect) {
                strMo4284a = suggestedWords.mo4284a(SuggestedWords.m4283h());
                kind = suggestedWords.getInfo(SuggestedWords.m4283h()).getKind();
            } else {
                strMo4284a = suggestedWords.mTypedWord;
                kind = 0;
            }
            this.f3470f.m4339a(strMo4284a, kind);
            if (suggestedWords.size() > SuggestedWords.m4283h()) {
                this.f3470f.setAutoCorrection(suggestedWords.getInfo(SuggestedWords.m4283h()));
            }
        }
        this.f3465a = suggestedWords;
        boolean z = suggestedWords.mWillAutoCorrect;
        if (this.f3456C == z || !this.f3470f.m4354g() || m4439x() || C0860aa.m5514d() || this.f3488y) {
            return;
        }
        this.f3456C = z;
        if (this.f3472h.m5834b(settingsValues.mSpacingAndPunctuations)) {
            this.f3456C = false;
        }
        setComposingTextInternal(getTextWithUnderline(this.f3470f.m4360m()), 1);
    }

    /* JADX INFO: renamed from: a */
    private void m4395a(C0914a c0914a, C0920g c0920g) {
        CharSequence charSequenceM5933n = c0914a.m5933n();
        if (!TextUtils.isEmpty(charSequenceM5933n)) {
            this.f3472h.m5821a(charSequenceM5933n, 1);
            c0920g.m6004g();
        }
        if (this.f3470f.m4354g()) {
            setComposingTextInternal(this.f3470f.m4360m(), 1);
            c0920g.m6004g();
            c0920g.m6002e();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m4392a(C0914a c0914a, SettingsValues settingsValues, C0920g c0920g, int i) {
        int i2 = c0914a.f4625c;
        if (i2 == -43) {
            C0863ad.m5545b(false);
            return;
        }
        if (i2 == -37 || i2 == -34) {
            return;
        }
        if (i2 != 10) {
            switch (i2) {
                case -41:
                    this.f3475l.m4117b(EnumC0690f.SOFTWARE);
                    return;
                case -40:
                case -39:
                    return;
                default:
                    switch (i2) {
                        case -29:
                        case -28:
                        case -27:
                        case -25:
                        case -24:
                        case -23:
                            return;
                        case -26:
                            C0676c.m4525b(this.f3475l);
                            return;
                        case -22:
                            m4419d(c0914a.m5923d());
                            return;
                        default:
                            switch (i2) {
                                case -16:
                                case -15:
                                case -14:
                                case -13:
                                case -11:
                                case -7:
                                    return;
                                case -12:
                                    break;
                                case -10:
                                    m4435t();
                                    return;
                                case -9:
                                    m4430g(7);
                                    return;
                                case -8:
                                    m4430g(5);
                                    return;
                                case -6:
                                    m4436u();
                                    return;
                                case -5:
                                    if ((c0920g.m5998b() == EnumC0690f.HARDWARE) && !this.f3470f.m4354g() && !this.f3468d.m4804b()) {
                                        restartSuggestionsOnWordTouchedByCursor(settingsValues, true, i);
                                    }
                                    int i3 = !this.f3472h.m5843g() ? 1 : 0;
                                    if (m4469a(c0914a, i3, this.mAutoCommitSequenceNumber, this.f3472h)) {
                                        m4398a(c0914a, c0920g, settingsValues, i);
                                        c0920g.m6004g();
                                    }
                                    int i4 = this.f3482s;
                                    if (i4 == 0 || i4 == 1) {
                                        this.mAutoCommitSequenceNumber = i3;
                                        return;
                                    }
                                    return;
                                default:
                                    switch (i2) {
                                        case -3:
                                        case -2:
                                        case 0:
                                            return;
                                        case -1:
                                            c0920g.m5994a(1);
                                            if (this.f3465a.m4291d() && !this.f3472h.m5855s()) {
                                                c0920g.m6002e();
                                            }
                                            if (C0863ad.m5559n()) {
                                                c0920g.m5996a(true);
                                                return;
                                            }
                                            return;
                                        default:
                                            throw new RuntimeException("Unknown key code : " + c0914a.f4625c);
                                    }
                            }
                            break;
                    }
                    break;
            }
        }
        m4418d(c0920g);
        c0920g.m6004g();
    }

    /* JADX INFO: renamed from: a */
    public boolean m4469a(C0914a c0914a, int i, int i2, RichInputConnection richInputConnection) {
        return richInputConnection.m5843g() || !c0914a.m5923d() || (c0914a.m5923d() && i2 == i);
    }

    /* JADX INFO: renamed from: d */
    public void m4491d() {
        m4464a(C0625a.m3867a(this.f3475l));
    }

    /* JADX INFO: renamed from: a */
    public void m4464a(CharSequence charSequence) {
        if (charSequence != null) {
            this.f3472h.m5816a();
            if (this.f3470f.m4354g() || this.f3471g.m4834a()) {
                this.f3472h.m5840e();
                this.f3471g.m4837c();
                this.f3470f.m4347c();
            }
            this.f3472h.m5821a(charSequence, 1);
            this.f3470f.m4347c();
            this.f3472h.m5831b();
            if (C0860aa.m5514d()) {
                this.f3475l.f3244b.m4170b(1);
            } else {
                this.f3475l.f3244b.m4161a(1);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m4393a(C0914a c0914a, SettingsValues settingsValues, C0920g c0920g, int i, BlackBerryIME.HandlerC0650c handlerC0650c, boolean z) {
        c0920g.m6004g();
        if (c0914a.f4623a == 10) {
            m4418d(c0920g);
            return;
        }
        if ((c0920g.m5998b() == EnumC0690f.HARDWARE) && !this.f3470f.m4354g() && !C0860aa.m5510b()) {
            restartSuggestionsOnWordTouchedByCursor(settingsValues, true, i);
        }
        m4397a(c0914a, c0920g, handlerC0650c, z);
    }

    /* JADX INFO: renamed from: a */
    private void m4397a(C0914a c0914a, C0920g c0920g, BlackBerryIME.HandlerC0650c handlerC0650c, boolean z) {
        if (!this.f3470f.m4354g()) {
            this.f3472h.m5842f();
            if (this.f3476m.mo4023B()) {
                this.f3476m.mo4024C();
                this.f3480q.m7492a();
            }
        }
        int i = c0914a.f4623a;
        this.f3478o = 0;
        if (m4429f(c0920g.f4656a, i)) {
            m4396a(c0914a, c0920g, handlerC0650c);
            return;
        }
        if (4 == c0920g.f4659d) {
            if (this.f3470f.m4357j()) {
                resetEntireInputState(this.f3472h.getExpectedSelStart(), this.f3472h.getExpectedSelEnd(), true);
            } else {
                m4459a(c0920g.f4656a, "", c0920g.m5998b());
            }
        }
        m4394a(c0914a, c0920g.f4656a, c0920g, z);
    }

    /* JADX INFO: renamed from: a */
    private void m4394a(C0914a c0914a, SettingsValues settingsValues, C0920g c0920g, boolean z) {
        EditorInfo currentInputEditorInfo;
        int i = c0914a.f4623a;
        boolean zM4354g = this.f3470f.m4354g();
        if (4 == c0920g.f4659d && !settingsValues.m5176b(i)) {
            if (zM4354g) {
                throw new RuntimeException("Should not be composing here");
            }
            m4412b(settingsValues, c0920g.m5998b());
        }
        if (this.f3470f.m4357j() && zM4354g) {
            this.f3470f.m4349d();
            int[] codePointArray = StringUtils.toCodePointArray((CharSequence) this.f3470f.m4360m());
            this.f3470f.setComposingWord(codePointArray, this.f3475l.m4072a(codePointArray));
            this.f3472h.m5846j();
        }
        boolean z2 = this.f3470f.m4343a() && ((currentInputEditorInfo = getCurrentInputEditorInfo()) == null || !(C0902v.m5778k(currentInputEditorInfo.inputType) || C0902v.m5779l(currentInputEditorInfo.inputType) || C0902v.m5780m(currentInputEditorInfo.inputType)));
        if (!zM4354g && settingsValues.m5178c(i) && ((settingsValues.f4163x || z2) && (!C0860aa.m5514d() || !m4509o()))) {
            zM4354g = !settingsValues.mSpacingAndPunctuations.m5195c(i);
            m4466a(false);
        }
        if (this.f3471g.m4835a(c0914a, settingsValues.mMultitapHighlightColor)) {
            if (zM4354g) {
                if (c0914a.m5928i()) {
                    this.f3470f.m4336a(C0914a.m5911a(67, -5, null, false, c0914a.m5921b()));
                }
                if (z && this.f3470f.m4360m().length() > 0) {
                    m4391a(this.f3475l.m4048a(), c0914a.m5933n().toString(), this.f3475l.f3244b, EnumC0690f.SOFTWARE, z);
                    c0920g.m6006i();
                    c0920g.m6002e();
                    return;
                } else {
                    this.f3470f.m4337a(c0914a, c0920g.f4660e);
                    setComposingTextInternal(getTextWithUnderline(this.f3470f.m4360m()), 1);
                    c0920g.m6002e();
                    return;
                }
            }
            if (this.f3471g.m4834a()) {
                if (this.f3471g.m4838d()) {
                    this.f3472h.m5840e();
                }
                setComposingTextInternal(getTextWithUnderline(""), 1);
            } else if (m4416c(c0914a, c0920g) && m4414b(c0914a, c0920g)) {
                this.f3478o = 3;
            } else {
                m4387a(settingsValues, i, c0920g.m5998b());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m4396a(C0914a c0914a, C0920g c0920g, BlackBerryIME.HandlerC0650c handlerC0650c) {
        boolean z;
        int i = c0914a.f4623a;
        SettingsValues settingsValues = c0920g.f4656a;
        boolean zM5182e = false;
        boolean z2 = 32 == i && !settingsValues.mSpacingAndPunctuations.mCurrentLanguageHasSpaces && this.f3470f.m4354g();
        if (this.f3470f.m4357j()) {
            resetEntireInputState(this.f3472h.getExpectedSelStart(), this.f3472h.getExpectedSelEnd(), true);
        }
        if (this.f3470f.m4354g()) {
            m4388a(settingsValues, handlerC0650c);
            String strNewSingleCodePointString = z2 ? "" : StringUtils.newSingleCodePointString(i);
            if (m4439x() || C0860aa.m5514d()) {
                m4389a(settingsValues, c0920g, handlerC0650c, strNewSingleCodePointString);
            } else {
                int iM4368u = this.f3470f.m4368u();
                if (this.f3470f.m4367t() != null && (iM4368u == 7 || (settingsValues.mAutoCorrectionEnabledPerUserSettings && iM4368u != 0))) {
                    m4390a(settingsValues, strNewSingleCodePointString, handlerC0650c, c0920g.m5998b());
                    c0920g.m6006i();
                } else {
                    m4459a(settingsValues, strNewSingleCodePointString, c0920g.m5998b());
                }
            }
            z = true;
        } else {
            m4502h();
            z = false;
        }
        boolean zM4416c = m4416c(c0914a, c0920g);
        boolean z3 = 34 == i && this.f3472h.m5851o();
        if (4 == c0920g.f4659d) {
            if (34 == i) {
                zM5182e = !z3;
            } else if (!settingsValues.mSpacingAndPunctuations.m5200h(i) || !settingsValues.mSpacingAndPunctuations.m5200h(this.f3472h.m5844h())) {
                zM5182e = settingsValues.m5182e(i);
            }
        }
        if (zM5182e) {
            m4412b(settingsValues, c0920g.m5998b());
        }
        if (m4421d(c0914a, c0920g)) {
            this.f3478o = 1;
            c0920g.m6002e();
        } else if (zM4416c && m4414b(c0914a, c0920g)) {
            this.f3478o = 2;
            this.f3476m.mo4032K();
        } else if (32 == i) {
            if (!this.f3465a.isPunctuationSuggestions()) {
                this.f3478o = 3;
            }
            m4461a(c0920g);
            if (z || this.f3465a.m4287b() || c0920g.m6005h()) {
                c0920g.m6002e();
            }
            if (!z2 && !z) {
                m4387a(settingsValues, i, c0920g.m5998b());
            }
        } else {
            if ((4 == c0920g.f4659d && settingsValues.m5186g(i)) || (34 == i && z3)) {
                this.f3478o = 4;
            }
            if (!z) {
                m4387a(settingsValues, i, c0920g.m5998b());
            }
            this.f3476m.mo4032K();
        }
        c0920g.m5994a(1);
    }

    /* JADX INFO: renamed from: r */
    private boolean m4433r() {
        EditorInfo currentInputEditorInfo = getCurrentInputEditorInfo();
        int iM5766a = C0902v.m5766a(currentInputEditorInfo);
        if (256 == iM5766a) {
            m4430g(currentInputEditorInfo.actionId);
            return true;
        }
        if (1 == iM5766a) {
            return false;
        }
        m4430g(iM5766a);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m4458a(SettingsValues settingsValues, EnumC0690f enumC0690f) {
        if (this.f3470f.m4354g()) {
            if (this.f3470f.m4357j()) {
                resetEntireInputState(this.f3472h.getExpectedSelStart(), this.f3472h.getExpectedSelEnd(), true);
                return;
            } else {
                m4459a(settingsValues, "", enumC0690f);
                return;
            }
        }
        m4502h();
    }

    /* JADX INFO: renamed from: s */
    private boolean m4434s() {
        EditorInfo currentInputEditorInfo = getCurrentInputEditorInfo();
        return (currentInputEditorInfo.inputType & 262144) == 0 && (currentInputEditorInfo.inputType & 131072) == 0;
    }

    /* JADX INFO: renamed from: d */
    private void m4418d(C0920g c0920g) {
        boolean z;
        boolean z2;
        boolean z3;
        if ((m4439x() || C0860aa.m5514d()) && this.f3470f.m4354g()) {
            String strM4360m = this.f3470f.m4360m();
            m4458a(c0920g.f4656a, c0920g.m5998b());
            c0920g.m5994a(1);
            c0920g.m6002e();
            if (strM4360m.length() <= 0 || !strM4360m.matches("[A-Za-z]+")) {
                return;
            }
            m4387a(c0920g.f4656a, 32, c0920g.m5998b());
            return;
        }
        boolean z4 = c0920g.f4660e == 1;
        boolean z5 = c0920g.f4660e == 0 && !this.f3475l.m4047Z().m5989n();
        if (C0863ad.m5559n()) {
            boolean z6 = c0920g.m5998b() == EnumC0690f.HARDWARE;
            z = !z6 && (m4434s() || !z4);
            z3 = (z6 && this.f3475l.m4036O() && !this.f3475l.m4047Z().mo4153b()) ? false : true;
            z2 = !z6 || (!m4434s() && (z4 || z5));
        } else {
            z = m4434s() || !(z4 || z5);
            z2 = true;
            z3 = true;
        }
        if (z ? m4433r() : false) {
            return;
        }
        if (z3) {
            m4458a(c0920g.f4656a, c0920g.m5998b());
        }
        c0920g.m5994a(1);
        c0920g.m6002e();
        if (z2) {
            m4387a(c0920g.f4656a, 10, c0920g.m5998b());
        } else {
            c0920g.m5996a(true);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m4404a(boolean z, C0920g c0920g, int i) {
        int iM5844h = this.f3472h.m5844h();
        int iM5845i = this.f3472h.m5845i();
        if (iM5845i != -1 && (z || iM5844h == -1)) {
            this.f3472h.m5836c(0, Character.isSupplementaryCodePoint(iM5845i) ? 2 : 1);
            return;
        }
        if (!this.f3470f.m4354g() && iM5844h == -1) {
            this.f3472h.m5836c(1, 0);
            return;
        }
        boolean z2 = false;
        if (this.f3483t == 0 && this.f3484u == 0) {
            this.f3484u = 2;
        } else if (this.f3482s == this.f3484u) {
            m4417c(c0920g);
            this.f3483t++;
            if (this.f3482s >= 44) {
                this.f3484u += 2;
            } else {
                this.f3484u += 10 - this.f3483t;
            }
            z2 = true;
        }
        if (!z2 || !c0920g.f4656a.f4045H || !c0920g.f4656a.mSpacingAndPunctuations.mCurrentLanguageHasSpaces || this.f3472h.m5834b(c0920g.f4656a.mSpacingAndPunctuations)) {
            return;
        }
        this.f3470f.m4340a(false);
        restartSuggestionsOnWordTouchedByCursor(c0920g.f4656a, true, i);
    }

    /* JADX INFO: renamed from: a */
    private void m4398a(C0914a c0914a, C0920g c0920g, SettingsValues settingsValues, int i) {
        int iM5844h;
        int length;
        if (this.f3470f.m4354g() && (m4508n() || this.f3470f.m4355h())) {
            m4506l();
        }
        boolean z = false;
        this.f3478o = 0;
        if (c0920g.m5998b() != EnumC0690f.INTERNAL && c0920g.m5998b() != EnumC0690f.UNKNOWN) {
            this.f3482s++;
        }
        boolean z2 = this.f3487x || c0920g.m6000c();
        c0920g.m5994a((!c0914a.m5923d() || this.f3472h.getExpectedSelStart() <= 0) ? 1 : 2);
        if (z2 && this.f3470f.m4354g()) {
            resetEntireInputState(this.f3472h.getExpectedSelStart(), this.f3472h.getExpectedSelEnd(), true);
        }
        if (this.f3470f.m4357j() && this.f3470f.m4354g()) {
            this.f3470f.m4349d();
            int[] codePointArray = StringUtils.toCodePointArray((CharSequence) this.f3470f.m4360m());
            this.f3470f.setComposingWord(codePointArray, this.f3475l.m4072a(codePointArray));
            this.f3472h.m5846j();
        }
        boolean zM5932m = c0914a.m5932m();
        if (c0914a.m5923d() && ((this.f3475l.m4092ag() && zM5932m) || (this.f3475l.m4093ah() && !zM5932m))) {
            m4404a(z2, c0920g, i);
        } else if (this.f3470f.m4354g() && !this.f3470f.m4329H()) {
            if (this.f3470f.getIsBatchMode()) {
                String strM4360m = this.f3470f.m4360m();
                this.f3470f.m4347c();
                this.f3470f.setRejectedBatchModeSuggestion(strM4360m);
                if (!TextUtils.isEmpty(strM4360m)) {
                    this.f3479p.m4646a(strM4360m);
                }
            } else {
                this.f3470f.m4336a(c0914a);
            }
            if (this.f3470f.m4354g()) {
                setComposingTextInternal(getTextWithUnderline(this.f3470f.m4360m()), 1);
            } else {
                this.f3472h.m5821a("", 1);
                this.f3470f.m4373z();
                this.f3463J.m6167b().m6123c(c0920g.m5998b());
            }
            c0920g.m6002e();
        } else {
            if (this.f3470f.m4354g() && this.f3470f.m4329H()) {
                m4379a(c0920g.f4656a, this.f3470f.m4360m(), C0713o.a.DECIDED_WORD, "", EnumC0690f.UNKNOWN);
            }
            int iM5844h2 = this.f3472h.m5844h();
            boolean zM4429f = m4429f(c0920g.f4656a, iM5844h2);
            boolean zM5186g = settingsValues.m5186g(iM5844h2);
            if (this.f3468d.m4804b() && ((!zM4429f && !zM5186g) || c0914a.f4626d == -5)) {
                m4399a(c0920g, c0920g.f4656a);
                this.f3463J.m6167b().m6119b(c0920g.m5998b());
                return;
            }
            String str = this.mEnteredText;
            if (str != null && !this.f3455B && this.f3472h.sameAsTextBeforeCursor((CharSequence) str)) {
                if (EmojiUtils.m5741a(this.mEnteredText)) {
                    length = C0879at.m5660a(this.f3472h.m5815a(48, 0), this.f3472h.m5844h());
                } else {
                    length = this.mEnteredText.length();
                }
                this.f3472h.m5836c(length, 0);
                this.mEnteredText = null;
                return;
            }
            if (1 == c0920g.f4659d) {
                m4495e();
                if (this.f3472h.m5848l()) {
                    c0920g.m6002e();
                    this.f3470f.m4348c(0);
                    return;
                }
            } else if (2 == c0920g.f4659d && this.f3472h.m5849m()) {
                return;
            }
            if (this.f3472h.m5855s()) {
                m4432q();
            } else {
                if (-1 == this.f3472h.getExpectedSelEnd()) {
                    Log.e(f3453k, "Backspace when we don't know the selection position");
                }
                if (c0920g.f4656a.m5181e() || -1 == this.f3472h.getExpectedSelEnd() || (this.f3472h.getExpectedSelEnd() == 0 && this.f3472h.m5845i() == -1 && this.f3472h.m5844h() == -1)) {
                    m4484c(67);
                    if (this.f3482s > 20) {
                        m4484c(67);
                    }
                } else {
                    int iM5844h3 = this.f3472h.m5844h();
                    int iM5845i = this.f3472h.m5845i();
                    if (iM5845i != -1 && (z2 || iM5844h3 == -1)) {
                        this.f3472h.m5836c(0, C0879at.m5663b(this.f3472h.m5830b(48, 0), iM5845i));
                    } else {
                        if (iM5844h3 == -1) {
                            this.f3472h.m5836c(1, 0);
                            return;
                        }
                        int i2 = this.f3482s;
                        if (i2 >= 40) {
                            if ((i2 - 40) % 6 == 0) {
                                m4417c(c0920g);
                            }
                        } else {
                            this.f3472h.m5836c(C0879at.m5660a(this.f3472h.m5815a(48, 0), iM5844h3), 0);
                            boolean zM5191a = settingsValues.mSpacingAndPunctuations.m5191a(iM5844h3);
                            boolean zM5837c = this.f3472h.m5837c(settingsValues.mSpacingAndPunctuations);
                            if (!zM5191a && !zM5837c) {
                                this.f3463J.m6167b().m6123c(c0920g.m5998b());
                            }
                            if (this.f3482s > 20 && (iM5844h = this.f3472h.m5844h()) != -1) {
                                this.f3472h.m5836c(Character.isSupplementaryCodePoint(iM5844h) ? 2 : 1, 0);
                                boolean zM5191a2 = settingsValues.mSpacingAndPunctuations.m5191a(iM5844h3);
                                boolean zM5837c2 = this.f3472h.m5837c(settingsValues.mSpacingAndPunctuations);
                                if (!zM5191a2 && !zM5837c2) {
                                    this.f3463J.m6167b().m6123c(c0920g.m5998b());
                                }
                            }
                        }
                    }
                }
            }
            if (c0920g.f4656a.f4045H && c0920g.f4656a.mSpacingAndPunctuations.mCurrentLanguageHasSpaces && ((!this.f3468d.m4804b() || (!zM4429f && !zM5186g)) && c0920g.m5998b() != EnumC0690f.INTERNAL)) {
                restartSuggestionsOnWordTouchedByCursor(c0920g.f4656a, true, i);
                WordComposer wordComposer = this.f3470f;
                if (this.f3468d.m4805c() && !this.f3470f.m4329H()) {
                    z = true;
                }
                wordComposer.m4340a(z);
            }
        }
        C0932e c0932e = this.f3461H;
        if (c0932e != null && c0932e.m6073a() && this.f3470f.m4354g()) {
            this.f3461H.m6074b();
        }
        if (this.f3470f.m4354g() && this.f3470f.m4353f()) {
            this.f3470f.m4348c(c0920g.f4660e);
        }
    }

    /* JADX INFO: renamed from: t */
    private void m4435t() {
        this.f3475l.m4071a(EnumC0690f.HARDWARE);
    }

    /* JADX INFO: renamed from: d */
    private void m4419d(boolean z) {
        this.f3475l.m4124d(z);
    }

    /* JADX INFO: renamed from: b */
    private boolean m4414b(C0914a c0914a, C0920g c0920g) {
        if (32 != this.f3472h.m5844h()) {
            return false;
        }
        this.f3472h.m5836c(1, 0);
        this.f3472h.m5821a(((Object) c0914a.m5933n()) + " ", 1);
        c0920g.m5994a(1);
        return true;
    }

    /* JADX INFO: renamed from: c */
    private boolean m4416c(C0914a c0914a, C0920g c0920g) {
        int i = c0914a.f4623a;
        boolean zM5929j = c0914a.m5929j();
        if (10 == i && 2 == c0920g.f4659d) {
            this.f3472h.m5847k();
            return false;
        }
        if ((3 != c0920g.f4659d && 2 != c0920g.f4659d) || !zM5929j || c0920g.f4656a.m5182e(i)) {
            return false;
        }
        if (c0920g.f4656a.m5186g(i)) {
            return true;
        }
        this.f3472h.m5847k();
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m4461a(C0920g c0920g) {
        this.mDoubleSpacePeriodCountdownStart = c0920g.f4658c;
    }

    /* JADX INFO: renamed from: e */
    public void m4495e() {
        this.mDoubleSpacePeriodCountdownStart = 0L;
    }

    /* JADX INFO: renamed from: b */
    public boolean m4482b(C0920g c0920g) {
        return c0920g.f4658c - this.mDoubleSpacePeriodCountdownStart < c0920g.f4656a.mDoubleSpacePeriodTimeout;
    }

    /* JADX INFO: renamed from: d */
    private boolean m4421d(C0914a c0914a, C0920g c0920g) {
        CharSequence charSequenceM5815a;
        int length;
        if (!c0920g.f4656a.mUseDoubleSpacePeriod || 32 != c0914a.f4623a || !m4482b(c0920g) || !c0920g.f4656a.mSpacingAndPunctuations.mCurrentLanguageSupportsDoubleSpacePeriod || (charSequenceM5815a = this.f3472h.m5815a(3, 0)) == null || (length = charSequenceM5815a.length()) < 2 || charSequenceM5815a.charAt(length - 1) != ' ') {
            return false;
        }
        int i = (this.f3458E && charSequenceM5815a.charAt(length + (-2)) == ' ') ? 2 : 1;
        if (!m4405a((Character.isSurrogatePair(charSequenceM5815a.charAt(0), charSequenceM5815a.charAt(1)) || (i == 2 && charSequenceM5815a.length() == 3)) ? Character.codePointAt(charSequenceM5815a, length - 3) : charSequenceM5815a.charAt(length - 2), c0920g)) {
            return false;
        }
        m4495e();
        this.f3472h.m5836c(i, 0);
        this.f3472h.m5821a(c0920g.f4656a.mSpacingAndPunctuations.m5190a(), 1);
        c0920g.m5994a(1);
        c0920g.m6002e();
        return true;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m4405a(int i, C0920g c0920g) {
        Locale locale = c0920g.f4656a.mLocale;
        if ((locale != null ? locale.getLanguage() : "").equals("th")) {
            return false;
        }
        int type = Character.getType(i);
        return Character.isLetterOrDigit(i) || i == 39 || i == 34 || i == 41 || i == 93 || i == 125 || i == 62 || i == 43 || i == 37 || type == 28 || type == 6 || type == 8;
    }

    /* JADX INFO: renamed from: a */
    public void m4454a(SettingsValues settingsValues, int i) {
        if (!settingsValues.f4163x) {
            if (this.f3470f.m4354g()) {
                Log.w(f3453k, "Called updateSuggestionsOrPredictions but suggestions were not requested!");
            }
            this.f3476m.mo4061a(SuggestedWords.EMPTY);
        } else {
            if (!this.f3470f.m4354g() && !settingsValues.f4157r) {
                this.f3476m.mo4032K();
                return;
            }
            final AsyncResultHolder asyncResultHolder = new AsyncResultHolder();
            this.f3477n.getSuggestedWords(i, -1, new Suggest.OnGetSuggestedWordsCallback() { // from class: com.blackberry.inputmethod.core.c.a.2
                @Override // com.blackberry.inputmethod.core.Suggest.OnGetSuggestedWordsCallback
                /* JADX INFO: renamed from: a */
                public void onGetSuggestedWords(SuggestedWords suggestedWords) {
                    String strM4360m = InputLogic.this.f3470f.m4360m();
                    if (suggestedWords.size() > 1 || strM4360m.length() <= 1) {
                        asyncResultHolder.set(suggestedWords);
                    } else {
                        if (C0732s.m4875a().isCurrLocaleChinese()) {
                            asyncResultHolder.set(suggestedWords);
                            return;
                        }
                        AsyncResultHolder asyncResultHolder2 = asyncResultHolder;
                        InputLogic inputLogic = InputLogic.this;
                        asyncResultHolder2.set(inputLogic.retrieveOlderSuggestions(strM4360m, inputLogic.f3465a));
                    }
                }
            });
            SuggestedWords suggestedWords = (SuggestedWords) asyncResultHolder.get(null, 1000L);
            if (suggestedWords != null) {
                this.f3476m.mo4061a(suggestedWords);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m4476b(SettingsValues settingsValues, int i) {
        if (!settingsValues.f4163x) {
            if (this.f3470f.m4354g()) {
                Log.w(f3453k, "Called updateSuggestionsOrPredictions but suggestions were not requested!");
            }
            this.f3476m.mo4061a(SuggestedWords.EMPTY);
        } else if (!this.f3470f.m4354g() && !settingsValues.f4157r) {
            this.f3476m.mo4032K();
        } else {
            this.f3477n.getSuggestedWords(i, -1, new Suggest.OnGetSuggestedWordsCallback() { // from class: com.blackberry.inputmethod.core.c.a.3
                @Override // com.blackberry.inputmethod.core.Suggest.OnGetSuggestedWordsCallback
                /* JADX INFO: renamed from: a */
                public void onGetSuggestedWords(SuggestedWords suggestedWords) {
                    String strM4360m = InputLogic.this.f3470f.m4360m();
                    if (suggestedWords.size() > 1 || strM4360m.length() <= 1) {
                        InputLogic.this.f3475l.f3244b.m4172b(suggestedWords);
                        return;
                    }
                    BlackBerryIME.HandlerC0650c handlerC0650c = InputLogic.this.f3475l.f3244b;
                    InputLogic inputLogic = InputLogic.this;
                    handlerC0650c.m4172b(inputLogic.retrieveOlderSuggestions(strM4360m, inputLogic.f3465a));
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public void restartSuggestionsOnWordTouchedByCursor(SettingsValues settingsValues, final boolean z, int i) {
        C0875ap c0875apM5829b;
        int iM5646a;
        boolean z2 = this.f3459F;
        this.f3459F = false;
        if (this.f3475l.m4104as()) {
            return;
        }
        if (settingsValues.m5183f() || !settingsValues.f4163x || this.f3477n.isInBatchInput() || this.f3472h.m5855s() || this.f3472h.getExpectedSelStart() < 0) {
            this.f3476m.mo4032K();
            return;
        }
        int expectedSelStart = this.f3472h.getExpectedSelStart();
        if (z2 || !this.f3472h.m5825a(settingsValues.mSpacingAndPunctuations) || ((C0860aa.m5508a() && !C0860aa.m5510b()) || C0860aa.m5514d())) {
            this.f3470f.m4348c(getActualCapsMode(settingsValues, this.f3475l.m4030I().mo4152a()));
            this.f3475l.f3244b.m4161a(5);
            m4402a(this.f3472h.m5858v(), this.f3470f.m4324C(), this.f3470f.m4325D());
            return;
        }
        if (this.f3468d.m4805c()) {
            c0875apM5829b = this.f3472h.m5813a(this.f3468d.f3706b, settingsValues.mSpacingAndPunctuations, i);
        } else {
            c0875apM5829b = this.f3472h.m5829b(settingsValues.mSpacingAndPunctuations, i);
        }
        if (c0875apM5829b == null) {
            return;
        }
        if (c0875apM5829b.m5648c() <= 0) {
            this.f3475l.mo4032K();
            return;
        }
        if (!c0875apM5829b.f4519b && (iM5646a = c0875apM5829b.m5646a()) <= expectedSelStart) {
            ArrayList arrayList = new ArrayList();
            String string = c0875apM5829b.f4518a.toString();
            if (z) {
                arrayList.add(new SuggestedWords.SuggestedWordInfo(string, SuggestedWords.m4282g() + 1, 0, Dictionary.DICTIONARY_USER_TYPED, -1, -1, null));
            }
            if (C0860aa.m5510b() && !m4413b(settingsValues, string)) {
                this.f3470f.m4348c(0);
                this.f3475l.f3244b.m4161a(5);
                return;
            }
            if (!m4411a(settingsValues, string)) {
                this.f3476m.mo4032K();
                return;
            }
            SuggestionSpan[] suggestionSpanArrM5649d = c0875apM5829b.m5649d();
            int length = suggestionSpanArrM5649d.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                String[] suggestions = suggestionSpanArrM5649d[i2].getSuggestions();
                int length2 = suggestions.length;
                int i4 = i3;
                int i5 = 0;
                while (i5 < length2) {
                    String str = suggestions[i5];
                    i4++;
                    if (!TextUtils.equals(str, string)) {
                        arrayList.add(new SuggestedWords.SuggestedWordInfo(str, SuggestedWords.m4282g() - i4, 9, Dictionary.DICTIONARY_RESUMED, -1, -1, null));
                    }
                    i5++;
                    suggestionSpanArrM5649d = suggestionSpanArrM5649d;
                }
                i2++;
                i3 = i4;
            }
            int[] codePointArray = StringUtils.toCodePointArray((CharSequence) string);
            getPrevWordsInfoFromNthPreviousWordForSuggestion(settingsValues.mSpacingAndPunctuations, iM5646a == 0 ? 1 : 2);
            int i6 = expectedSelStart - iM5646a;
            this.f3470f.m4352e(i6);
            this.f3470f.setComposingWord(codePointArray, this.f3475l.m4072a(codePointArray));
            this.f3470f.setCursorPositionWithinWord(string.codePointCount(0, iM5646a));
            this.f3472h.m5838d(i6, expectedSelStart + c0875apM5829b.m5647b());
            m4402a(this.f3472h.m5858v() + " " + string, i6, string);
            if (arrayList.size() <= (z ? 1 : 0)) {
                this.f3477n.getSuggestedWords(0, -1, new Suggest.OnGetSuggestedWordsCallback() { // from class: com.blackberry.inputmethod.core.c.a.4
                    @Override // com.blackberry.inputmethod.core.Suggest.OnGetSuggestedWordsCallback
                    /* JADX INFO: renamed from: a */
                    public void onGetSuggestedWords(SuggestedWords suggestedWords) {
                        if (suggestedWords.size() > 1 && !z && !C0860aa.m5514d()) {
                            suggestedWords = suggestedWords.m4293f();
                        }
                        InputLogic.this.f3456C = false;
                        InputLogic.this.f3475l.f3244b.m4172b(suggestedWords);
                    }
                });
                return;
            }
            SuggestedWords suggestedWords = new SuggestedWords(arrayList, null, string, false, false, false, 5, -1);
            this.f3456C = false;
            this.f3475l.f3244b.m4172b(suggestedWords);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m4399a(C0920g c0920g, SettingsValues settingsValues) {
        String str;
        int i;
        CharSequence charSequence;
        String str2 = this.f3468d.f3705a;
        String string = str2 != null ? str2.toString() : "";
        boolean zMatches = string.length() > 0 ? Pattern.matches("\\p{Punct}", string.substring(string.length() - 1)) : false;
        CharSequence charSequence2 = this.f3468d.f3706b;
        String string2 = charSequence2.toString();
        int length = charSequence2.length();
        String str3 = this.f3468d.f3707c;
        Locale locale = c0920g.f4656a.mLocale;
        if (1 == c0920g.f4659d) {
            str3 = ". ";
        }
        int length2 = str3.length();
        boolean z = length2 > 0;
        CharSequence charSequenceM5815a = this.f3472h.m5815a(NuanceSDK.MAX_CONTEXT_LENGTH, 0);
        int length3 = charSequenceM5815a.length();
        int i2 = 0;
        while (length3 > 0) {
            int iCodePointBefore = Character.codePointBefore(charSequenceM5815a, length3);
            if (!Character.isWhitespace(iCodePointBefore)) {
                charSequence = charSequenceM5815a;
                if (iCodePointBefore != 10 && (!Pattern.matches("\\p{Punct}", String.valueOf((char) iCodePointBefore)) || zMatches)) {
                    break;
                }
            } else {
                charSequence = charSequenceM5815a;
            }
            i2++;
            length3--;
            charSequenceM5815a = charSequence;
        }
        CharSequence charSequenceM5815a2 = this.f3472h.m5815a(length2, 0);
        if (charSequenceM5815a2 == null || !TextUtils.equals(str3, charSequenceM5815a2.toString())) {
            z = false;
        }
        this.f3472h.m5836c(length + i2, 0);
        if (!TextUtils.isEmpty(charSequence2)) {
            this.f3479p.m4646a(string2);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str2.toString());
        sb.append(z ? str3 : "");
        String string3 = sb.toString();
        SpannableString spannableString = new SpannableString(string3);
        if (charSequence2 instanceof SpannableString) {
            SpannableString spannableString2 = (SpannableString) charSequence2;
            Object[] spans = spannableString2.getSpans(0, charSequence2.length(), Object.class);
            int length4 = spannableString.length() - 1;
            ArrayList arrayList = new ArrayList();
            arrayList.add(string2);
            int length5 = spans.length;
            int i3 = 0;
            while (i3 < length5) {
                Object obj = spans[i3];
                Object[] objArr = spans;
                if (obj instanceof SuggestionSpan) {
                    SuggestionSpan suggestionSpan = (SuggestionSpan) obj;
                    i = length5;
                    if (suggestionSpan.getLocale().equals(locale.toString())) {
                        String[] suggestions = suggestionSpan.getSuggestions();
                        int length6 = suggestions.length;
                        int i4 = 0;
                        while (i4 < length6) {
                            int i5 = length6;
                            String str4 = suggestions[i4];
                            if (!str4.equals(string2)) {
                                arrayList.add(str4);
                            }
                            i4++;
                            length6 = i5;
                        }
                    }
                } else {
                    i = length5;
                    spannableString.setSpan(obj, 0, length4, spannableString2.getSpanFlags(obj));
                }
                i3++;
                spans = objArr;
                length5 = i;
            }
            spannableString.setSpan(new SuggestionSpan(locale, (String[]) arrayList.toArray(new String[arrayList.size()]), 0), 0, length4, 0);
        }
        boolean zM4409a = m4409a(this.f3468d, settingsValues);
        this.f3467c.m4276b(true);
        if (!z) {
            int[] codePointArray = StringUtils.toCodePointArray((CharSequence) string3);
            this.f3470f.m4352e(this.f3472h.getExpectedSelStart());
            this.f3470f.setComposingWord(codePointArray, this.f3475l.m4072a(codePointArray));
            String strM5858v = this.f3472h.m5858v();
            if (strM5858v == null) {
                str = "";
            } else {
                str = strM5858v + string2;
            }
            m4402a(str, this.f3472h.getExpectedSelStart(), string2);
            this.f3470f.m4322A();
            if (zM4409a) {
                m4401a(spannableString, 1, settingsValues.mTextDecoratorAddToDictionaryIndicatorTextHighlightColor, 0, string.length());
            } else {
                setComposingTextInternal(spannableString, 1);
            }
        } else if (zM4409a) {
            this.f3472h.commitTextWithBackgroundColor(spannableString, 1, settingsValues.mTextDecoratorAddToDictionaryIndicatorTextHighlightColor, string.length());
        } else {
            this.f3472h.m5821a(spannableString, 1);
        }
        int i6 = this.f3468d.f3709e;
        this.f3468d = C0713o.f3704i;
        if (zM4409a) {
            if (!StringUtils.hasLineBreakCharacter(str3)) {
                this.f3480q.m7495a(string, i6, this.f3472h.getExpectedSelStart(), this.f3472h.getExpectedSelEnd());
            }
            this.f3476m.mo4115b(string);
            return;
        }
        c0920g.m6002e();
    }

    /* JADX INFO: renamed from: e */
    private int getActualCapsMode(SettingsValues settingsValues, int i) {
        KeyboardSwitcher keyboardSwitcherM4088ac = this.f3475l.m4088ac();
        if (keyboardSwitcherM4088ac != null && keyboardSwitcherM4088ac.m6788R()) {
            return 0;
        }
        if (i != 5) {
            return i;
        }
        int currentAutoCapsState = getCurrentAutoCapsState(settingsValues);
        if ((currentAutoCapsState & 4096) != 0) {
            return 7;
        }
        return currentAutoCapsState != 0 ? 5 : 0;
    }

    /* JADX INFO: renamed from: d */
    public int getCurrentAutoCapsState(SettingsValues settingsValues) {
        EditorInfo currentInputEditorInfo;
        Locale currentSubtypeLocale = SubtypeSwitcher.getInstance().getCurrentSubtypeLocale();
        String language = currentSubtypeLocale != null ? currentSubtypeLocale.getLanguage() : "";
        if (!settingsValues.mAutoCap || !ScriptUtils.m5601a(language) || !this.f3475l.m4036O() || (currentInputEditorInfo = getCurrentInputEditorInfo()) == null) {
            return 0;
        }
        return this.f3472h.getCursorCapsMode(currentInputEditorInfo.inputType, settingsValues.mSpacingAndPunctuations, 4 == this.f3478o);
    }

    /* JADX INFO: renamed from: f */
    public int getCurrentRecapitalizeState() {
        if (this.f3481r.m5565b() && this.f3481r.m5564a(this.f3472h.getExpectedSelStart(), this.f3472h.getExpectedSelEnd())) {
            return this.f3481r.m5567d();
        }
        return -1;
    }

    /* JADX INFO: renamed from: g */
    public EditorInfo getCurrentInputEditorInfo() {
        return this.f3475l.getCurrentInputEditorInfo();
    }

    /* JADX INFO: renamed from: a */
    private PrevWordsInfo getPrevWordsInfoFromNthPreviousWordForSuggestion(SpacingAndPunctuations spacingAndPunctuations, int i) {
        return this.f3472h.getPrevWordsInfoFromNthPreviousWord(spacingAndPunctuations, i);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m4411a(SettingsValues settingsValues, String str) {
        if (str.isEmpty()) {
            return false;
        }
        int iCodePointAt = str.codePointAt(0);
        return (!settingsValues.m5178c(iCodePointAt) || 39 == iCodePointAt || 45 == iCodePointAt) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m4413b(SettingsValues settingsValues, String str) {
        if (str.isEmpty()) {
            return false;
        }
        int iCodePointAt = str.codePointAt(0);
        return (!settingsValues.m5180d(iCodePointAt) || 39 == iCodePointAt || 45 == iCodePointAt || Character.isWhitespace(str.codePointAt(str.length() - 1))) ? false : true;
    }

    /* JADX INFO: renamed from: g */
    private void m4430g(int i) {
        this.f3472h.m5832b(i);
    }

    /* JADX INFO: renamed from: a */
    public String m4443a(String str) {
        int length;
        if (str.length() <= 1 || str.charAt(0) != '.' || !Character.isLetter(str.charAt(1))) {
            return str;
        }
        this.f3478o = 0;
        CharSequence charSequenceM5815a = this.f3472h.m5815a(2, 0);
        return (charSequenceM5815a != null && (length = charSequenceM5815a.length()) >= 1 && 46 == Character.codePointBefore(charSequenceM5815a, length)) ? str.substring(1) : str;
    }

    /* JADX INFO: renamed from: u */
    private void m4436u() {
        this.f3475l.m4137l();
    }

    /* JADX INFO: renamed from: a */
    private void resetEntireInputState(int i, int i2, boolean z) {
        boolean z2 = this.f3470f.m4354g() || this.f3471g.m4834a();
        m4466a(true);
        if (z) {
            this.f3476m.mo4032K();
        }
        m4503i();
        this.f3472h.resetCachesUponCursorMoveAndReturnSuccess(i, i2, z2);
        this.f3471g.m4837c();
        C0732s.m4875a().clear();
    }

    /* JADX INFO: renamed from: a */
    public void m4466a(boolean z) {
        this.f3470f.m4347c();
        if (z) {
            this.f3468d = C0713o.f3704i;
        }
    }

    /* JADX INFO: renamed from: e */
    private void m4425e(boolean z) {
        if (this.f3471g.m4834a()) {
            if (z) {
                this.f3475l.m4085aM();
            }
            this.f3471g.m4837c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public SuggestedWords retrieveOlderSuggestions(String str, SuggestedWords suggestedWords) {
        if (suggestedWords.isPunctuationSuggestions()) {
            suggestedWords = SuggestedWords.EMPTY;
        }
        return new SuggestedWords(SuggestedWords.getTypedWordAndPreviousSuggestions(str, suggestedWords), null, false, false, true, suggestedWords.mInputStyle);
    }

    /* JADX INFO: renamed from: e */
    private CharSequence getTextWithUnderline(String str) {
        if (this.f3471g.m4834a()) {
            return this.f3471g.m4833a(str);
        }
        return this.f3456C ? SuggestionSpanUtils.getTextWithAutoCorrectionIndicatorUnderline(this.f3475l, str) : str;
    }

    /* JADX INFO: renamed from: c */
    public void m4484c(int i) {
        m4446a(i, 0);
    }

    /* JADX INFO: renamed from: d */
    public void m4492d(int i) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.f3472h.sendKeyEvent(new KeyEvent(jUptimeMillis, jUptimeMillis, 0, i, 0, 0, -1, 0, 6));
    }

    /* JADX INFO: renamed from: e */
    public void m4496e(int i) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.f3472h.sendKeyEvent(new KeyEvent(jUptimeMillis, jUptimeMillis, 1, i, 0, 0, -1, 0, 6));
    }

    /* JADX INFO: renamed from: a */
    public void m4446a(int i, int i2) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.f3472h.sendKeyEvent(new KeyEvent(jUptimeMillis, jUptimeMillis, 0, i, 0, i2, -1, 0, 6));
        this.f3472h.sendKeyEvent(new KeyEvent(SystemClock.uptimeMillis(), jUptimeMillis, 1, i, 0, i2, -1, 0, 6));
    }

    /* JADX INFO: renamed from: b */
    public void m4474b(int i, int i2) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.f3472h.sendKeyEvent(new KeyEvent(jUptimeMillis, jUptimeMillis, 0, i, 0, i2, -1, 0, 6));
    }

    /* JADX INFO: renamed from: c */
    public void m4485c(int i, int i2) {
        this.f3472h.sendKeyEvent(new KeyEvent(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 1, i, 0, i2, -1, 0, 6));
    }

    /* JADX INFO: renamed from: a */
    private void m4387a(SettingsValues settingsValues, final int i, EnumC0690f enumC0690f) {
        if (C0863ad.m5559n()) {
            if (enumC0690f != EnumC0690f.HARDWARE || !m4406a(getCurrentInputEditorInfo())) {
                this.f3472h.m5821a(StringUtils.newSingleCodePointString(i), 1);
                return;
            } else {
                this.f3475l.f3244b.postAtFrontOfQueue(new Runnable() { // from class: com.blackberry.inputmethod.core.c.a.5
                    @Override // java.lang.Runnable
                    public void run() {
                        InputLogic.this.f3472h.m5821a(StringUtils.newSingleCodePointString(i), 1);
                    }
                });
                return;
            }
        }
        this.f3472h.m5821a(StringUtils.newSingleCodePointString(i), 1);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m4406a(EditorInfo editorInfo) {
        int i = editorInfo.inputType;
        switch (i & 15) {
            case 2:
                return (i & 4080) == 0;
            case 3:
            case 4:
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: h */
    public void m4502h() {
        if (this.f3471g.m4834a()) {
            String strM4836b = this.f3471g.m4836b();
            if (this.f3470f.m4354g()) {
                this.f3472h.m5833b(getTextWithUnderline(this.f3470f.m4360m()), 1);
            } else {
                this.f3472h.m5821a(strM4836b, 1);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public void m4503i() {
        SettingsValues current = Settings.getInstance().getCurrent();
        boolean z = current.f4048K;
        EditorInfo currentInputEditorInfo = getCurrentInputEditorInfo();
        boolean noPersonalizedLearning = IncognitoMode.isOn(currentInputEditorInfo);
        if (this.f3473i == z && noPersonalizedLearning == this.mNoPersonalizedLearning && (currentInputEditorInfo == null || currentInputEditorInfo.inputType == this.f3474j)) {
            return;
        }
        if (!z) {
            this.f3489z.m4537a(false);
            this.f3475l.m4079aG().m6064a(false);
        } else {
            this.f3489z.m4536a(SubtypeSwitcher.getInstance().getCurrentSubtypeLocale(), current.mSpacingAndPunctuations);
            boolean learningAllowed = currentInputEditorInfo != null && !noPersonalizedLearning && isLearningAllowedForInputType(currentInputEditorInfo.inputType);
            this.f3489z.m4537a(learningAllowed);
            this.f3475l.m4079aG().m6064a(learningAllowed);
        }
        this.f3473i = z;
        this.mNoPersonalizedLearning = noPersonalizedLearning;
        this.f3474j = currentInputEditorInfo != null ? currentInputEditorInfo.inputType : this.f3474j;
    }

    /* JADX INFO: renamed from: f */
    public static boolean isLearningAllowedForInputType(int i) {
        int i2 = i & 4080;
        return (C0902v.m5772e(i) || C0902v.m5773f(i) || ((524288 & i) != 0 && i2 == 160) || !C0902v.m5775h(i) || C0902v.m5768b(i2) || C0902v.m5771d(i2) || C0902v.m5770c(i2)) ? false : true;
    }

    /* JADX INFO: renamed from: j */
    public void m4504j() {
        this.f3489z.m4531a();
    }

    /* JADX INFO: renamed from: b */
    public void m4479b(boolean z) {
        this.f3489z.m4537a(z);
    }

    /* JADX INFO: renamed from: b */
    private void m4412b(SettingsValues settingsValues, EnumC0690f enumC0690f) {
        if (settingsValues.m5177c() && settingsValues.mSpacingAndPunctuations.mCurrentLanguageHasSpaces && !this.f3472h.m5850n()) {
            m4387a(settingsValues, 32, enumC0690f);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m4457a(SettingsValues settingsValues, SuggestedWords suggestedWords, EnumC0690f enumC0690f) {
        String strMo4204c;
        String strMo4284a = suggestedWords.m4287b() ? null : suggestedWords.mo4284a(0);
        if (TextUtils.isEmpty(strMo4284a)) {
            this.f3470f.m4359l();
            this.f3475l.f3244b.m4163a(SuggestedWords.EMPTY);
            return;
        }
        this.f3472h.m5816a();
        if (this.f3479p.m4654d()) {
            strMo4204c = this.f3479p.m4653c().mo4204c(this.f3472h.m5858v() + strMo4284a);
        } else {
            strMo4204c = " ";
        }
        m4379a(settingsValues, strMo4284a, C0713o.a.BATCH_INPUT_WORD, strMo4204c, enumC0690f);
        this.f3458E = true;
        this.f3472h.m5831b();
        this.f3468d.m4803a();
        this.f3478o = 0;
        KeyboardSwitcher keyboardSwitcherM4088ac = this.f3475l.m4088ac();
        if (keyboardSwitcherM4088ac != null) {
            keyboardSwitcherM4088ac.mo6824c(getCurrentAutoCapsState(settingsValues), getCurrentRecapitalizeState());
        }
        this.f3475l.m4047Z().m5987l();
        this.f3475l.f3244b.m4174c(0);
    }

    /* JADX INFO: renamed from: a */
    public void m4459a(SettingsValues settingsValues, String str, EnumC0690f enumC0690f) {
        if (this.f3470f.m4354g()) {
            String strM4360m = this.f3470f.m4360m();
            if (strM4360m.length() > 0) {
                m4379a(settingsValues, strM4360m, C0713o.a.USER_TYPED_WORD, str, enumC0690f);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m4390a(SettingsValues settingsValues, String str, BlackBerryIME.HandlerC0650c handlerC0650c, EnumC0690f enumC0690f) {
        m4391a(settingsValues, str, handlerC0650c, enumC0690f, false);
    }

    /* JADX INFO: renamed from: a */
    private void m4391a(SettingsValues settingsValues, String str, BlackBerryIME.HandlerC0650c handlerC0650c, EnumC0690f enumC0690f, boolean z) {
        m4388a(settingsValues, handlerC0650c);
        String strM4367t = this.f3470f.m4367t();
        String strM4360m = this.f3470f.m4360m();
        String str2 = (strM4367t == null || this.f3470f.m4368u() == 0) ? strM4360m : strM4367t;
        if (str2 != null) {
            if (TextUtils.isEmpty(strM4360m)) {
                throw new RuntimeException("We have an auto-correction but the typed word is empty? Impossible! I must commit suicide.");
            }
            String strM4471b = m4471b(str2);
            int iM4380a = m4380a(settingsValues, strM4471b, C0713o.a.DECIDED_WORD, str, enumC0690f, z);
            if (strM4367t != null && strM4367t.endsWith("%B")) {
                this.f3472h.m5836c(1, 0);
            }
            if (strM4360m.equals(strM4471b)) {
                return;
            }
            this.f3475l.m4051a(-20, 1);
            this.f3472h.commitCorrection(new CorrectionInfo(this.f3472h.getExpectedSelEnd() - iM4380a, strM4360m, strM4471b));
        }
    }

    /* JADX INFO: renamed from: b */
    public String m4471b(String str) {
        if (str.contains("%b")) {
            if (str.startsWith("%b")) {
                this.f3472h.m5836c(1, 0);
            }
            str = str.replaceAll(".%b", "").replace("%b", "");
        }
        return str.contains("%B") ? str.replaceAll("%B.", "").replace("%B", "") : str;
    }

    /* JADX INFO: renamed from: a */
    private void m4389a(SettingsValues settingsValues, C0920g c0920g, BlackBerryIME.HandlerC0650c handlerC0650c, String str) {
        m4388a(settingsValues, handlerC0650c);
        SuggestedWords.SuggestedWordInfo autoCorrectionOrNull = this.f3470f.getAutoCorrectionOrNull();
        if (autoCorrectionOrNull != null) {
            if (TextUtils.isEmpty(autoCorrectionOrNull.mWord)) {
                throw new RuntimeException("We have an first prediction candidate but the typedword is empty? Impossible!");
            }
            m4410a(settingsValues, this.f3470f.getAutoCorrectionOrNull(), C0713o.a.DECIDED_WORD, c0920g.m5998b(), c0920g, handlerC0650c, str);
            return;
        }
        if (this.f3470f.m4357j()) {
            resetEntireInputState(this.f3472h.getExpectedSelStart(), this.f3472h.getExpectedSelEnd(), true);
        } else if (C0860aa.m5510b() && str.length() == 1 && '0' <= str.charAt(0) && str.charAt(0) <= '9') {
            m4459a(c0920g.f4656a, "", c0920g.m5998b());
            this.f3472h.m5821a(str, 1);
        } else {
            m4459a(c0920g.f4656a, "", c0920g.m5998b());
        }
        c0920g.m5994a(1);
        c0920g.m6002e();
    }

    /* JADX INFO: renamed from: a */
    private void m4388a(SettingsValues settingsValues, BlackBerryIME.HandlerC0650c handlerC0650c) {
        if (handlerC0650c.m4186o() || handlerC0650c.m4187p()) {
            handlerC0650c.m4185n();
            m4454a(settingsValues, 1);
        }
    }

    /* JADX INFO: renamed from: a */
    private int m4379a(SettingsValues settingsValues, String str, C0713o.a aVar, String str2, EnumC0690f enumC0690f) {
        return m4380a(settingsValues, str, aVar, str2, enumC0690f, false);
    }

    /* JADX INFO: renamed from: a */
    private int m4380a(SettingsValues settingsValues, String str, C0713o.a aVar, String str2, EnumC0690f enumC0690f, boolean z) {
        SuggestedWords suggestedWords = this.f3465a;
        boolean z2 = false;
        boolean z3 = aVar == C0713o.a.BATCH_INPUT_WORD;
        CharSequence charSequenceM3932a = SuggestionSpanUtils.m3932a(this.f3475l, str, suggestedWords, z3);
        PrevWordsInfo prevWordsInfoFromNthPreviousWord = this.f3472h.getPrevWordsInfoFromNthPreviousWord(settingsValues.mSpacingAndPunctuations, this.f3470f.m4354g() ? 2 : 1);
        this.f3472h.m5821a(charSequenceM3932a, this.f3459F ? 2 : 1);
        int length = charSequenceM3932a.length();
        if (str2.codePointCount(0, str2.length()) == 1 && ((m4429f(settingsValues, str2.codePointAt(0)) || z) && !this.f3459F)) {
            z2 = true;
        }
        if (z2) {
            this.f3472h.m5821a(str2, 1);
            length += str2.length();
            if (aVar == C0713o.a.MANUAL_PICK || z3) {
                this.f3462I = true;
            }
        }
        this.f3468d = this.f3470f.m4331a(aVar, charSequenceM3932a, str2, prevWordsInfoFromNthPreviousWord);
        SuggestedWords.SuggestedWordInfo suggestedWordInfoM4278a = SuggestedWords.m4278a(suggestedWords, str);
        if (!this.mNoPersonalizedLearning && suggestedWordInfoM4278a != null && !TextUtils.isEmpty(str) && str.equalsIgnoreCase(suggestedWordInfoM4278a.mWord) && !str.equals(suggestedWordInfoM4278a.mWord)) {
            C0732s.m4875a().addWord(str);
        } else {
            this.f3475l.m4079aG().m6062a(suggestedWordInfoM4278a);
        }
        this.f3471g.m4837c();
        this.f3461H.m6074b();
        C0713o c0713o = this.f3468d;
        this.f3463J.m6167b().m6108a(aVar, enumC0690f, (c0713o == null || c0713o.f3706b == null) ? 1 : this.f3468d.f3706b.toString().split(" ").length, suggestedWords.size() > 1 ? suggestedWords.getInfo(1) : null);
        return length;
    }

    /* JADX INFO: renamed from: a */
    private boolean m4410a(SettingsValues settingsValues, SuggestedWords.SuggestedWordInfo suggestedWordInfo, C0713o.a aVar, EnumC0690f enumC0690f, C0920g c0920g, BlackBerryIME.HandlerC0650c handlerC0650c, String str) {
        this.f3472h.m5821a(m4471b(suggestedWordInfo.mWord), 1);
        PrevWordsInfo prevWordsInfoFromNthPreviousWord = this.f3472h.getPrevWordsInfoFromNthPreviousWord(settingsValues.mSpacingAndPunctuations, this.f3470f.m4354g() ? 2 : 1);
        boolean z = this.f3468d.f3712h;
        if (C0860aa.m5508a()) {
            this.f3468d = this.f3470f.m4330a(aVar, suggestedWordInfo, prevWordsInfoFromNthPreviousWord, this.f3469e, z);
            this.f3475l.m4079aG().m6063a(suggestedWordInfo, this.f3468d.f3712h);
        } else {
            boolean zM5514d = C0860aa.m5514d();
            this.f3475l.m4079aG().m6063a(suggestedWordInfo, zM5514d);
            if (zM5514d && suggestedWordInfo.mKindAndFlags == 7) {
                C0732s.m4875a().clear();
                this.f3470f.m4347c();
            }
            this.f3468d = this.f3470f.m4330a(aVar, suggestedWordInfo, prevWordsInfoFromNthPreviousWord, this.f3469e, z);
        }
        boolean z2 = this.f3468d.f3712h;
        setComposingTextInternal(this.f3470f.m4360m(), 1);
        c0920g.m6004g();
        handlerC0650c.m4185n();
        m4454a(settingsValues, 1);
        boolean z3 = false;
        if (str.codePointCount(0, str.length()) == 1 && m4429f(settingsValues, str.codePointAt(0)) && !this.f3459F) {
            z3 = true;
        }
        if (z3) {
            this.f3472h.m5821a(str, 1);
            if (aVar == C0713o.a.MANUAL_PICK) {
                this.f3462I = true;
            }
        }
        boolean z4 = !z2;
        if (!z2) {
            this.f3469e.m5386a();
        }
        this.f3471g.m4837c();
        this.f3461H.m6074b();
        this.f3463J.m6167b().m6108a(aVar, enumC0690f, 1, null);
        return z4;
    }

    /* JADX INFO: renamed from: a */
    public boolean m4470a(boolean z, int i, BlackBerryIME.HandlerC0650c handlerC0650c) {
        boolean z2 = this.f3472h.m5855s() || !this.f3472h.m5856t();
        m4503i();
        RichInputConnection richInputConnection = this.f3472h;
        if (!richInputConnection.resetCachesUponCursorMoveAndReturnSuccess(richInputConnection.getExpectedSelStart(), this.f3472h.getExpectedSelEnd(), z2) && i > 0) {
            handlerC0650c.m4167a(z, i - 1);
            return false;
        }
        this.f3472h.m5852p();
        if (z) {
            handlerC0650c.m4168a(true, true);
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m4448a(Context context, SettingsValues settingsValues, ProximityInfo proximityInfo, int i, int i2, int i3, Suggest.OnGetSuggestedWordsCallback onGetSuggestedWordsCallback) {
        this.f3470f.m4350d(getActualCapsMode(settingsValues, i));
        this.f3467c.m4273a(context, this.f3470f, getPrevWordsInfoFromNthPreviousWordForSuggestion(settingsValues.mSpacingAndPunctuations, this.f3470f.m4354g() ? 2 : 1), proximityInfo, new SettingsValuesForSuggestion(settingsValues.f4156q, settingsValues.f4093ac, this.f3475l.getCurrentInputBinding() == null ? false : C0688a.m4621a(this.f3475l.getCurrentInputBinding())), settingsValues.mAutoCorrectionEnabledPerUserSettings, i2, i3, onGetSuggestedWordsCallback);
    }

    /* JADX INFO: renamed from: a */
    private void setComposingTextInternal(CharSequence charSequence, int i) {
        m4401a(charSequence, i, 0, 0, charSequence.length());
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: a */
    private void m4401a(CharSequence charSequence, int i, int i2, int i3, int i4) {
        if (charSequence.length() == 0) {
            C0861ab.m5530b(f3453k, "setComposingTextInternalWithBackgroundColor(): no composing text to set.");
            return;
        }
        if (i2 != 0) {
            SpannableString spannableString = new SpannableString(charSequence);
            spannableString.setSpan(new BackgroundColorSpan(i2), i3, Math.min(i4, spannableString.length() - i3), 289);
            charSequence = spannableString;
        }
        this.f3472h.m5833b(charSequence, i);
    }

    /* JADX INFO: renamed from: a */
    public void setTextDecoratorUi(TextDecoratorUiOperator textDecoratorUiOperator) {
        this.f3480q.m7494a(textDecoratorUiOperator);
    }

    /* JADX INFO: renamed from: a */
    public void onUpdateCursorAnchorInfo(CursorAnchorInfoCompatWrapper cursorAnchorInfoCompatWrapper) {
        this.f3480q.m7493a(cursorAnchorInfoCompatWrapper);
    }

    /* JADX INFO: renamed from: c */
    public void m4487c(boolean z) {
        this.f3480q.m7496a(z);
    }

    /* JADX INFO: renamed from: k */
    public void m4505k() {
        this.f3472h.m5842f();
        this.f3480q.m7492a();
    }

    /* JADX INFO: renamed from: a */
    private boolean m4409a(C0713o c0713o, SettingsValues settingsValues) {
        if (this.f3472h.m5857u() && settingsValues.f4040C && !TextUtils.isEmpty(c0713o.f3705a) && !TextUtils.equals(c0713o.f3705a, c0713o.f3706b)) {
            return !this.f3479p.isValidWord(c0713o.f3705a, true);
        }
        return false;
    }

    /* JADX INFO: renamed from: v */
    private boolean m4437v() {
        EditorInfo currentInputEditorInfo = getCurrentInputEditorInfo();
        if (currentInputEditorInfo == null) {
            return false;
        }
        int i = currentInputEditorInfo.inputType;
        return C0902v.m5767a(i & 4080) && (i & 16773120) == 0;
    }

    /* JADX INFO: renamed from: a */
    private C0914a m4385a(C0914a c0914a) {
        if (!C0863ad.m5548c(this.f3475l)) {
            return c0914a;
        }
        boolean z = false;
        if (c0914a.m5926g() && c0914a.f4623a == 32 && !this.f3460G) {
            CharSequence charSequenceM5815a = this.f3472h.m5815a(Integer.MAX_VALUE, 0);
            if (charSequenceM5815a != null) {
                return C0914a.m5906a(charSequenceM5815a.toString().contains(StringUtils.newSingleCodePointString(64)) ? 46 : 64, c0914a.f4625c, c0914a.f4626d, c0914a.f4627e, c0914a.m5921b(), c0914a.m5923d());
            }
            return c0914a;
        }
        if (c0914a.m5926g() && c0914a.f4625c == -5) {
            CharSequence charSequenceM5815a2 = this.f3472h.m5815a(1, 0);
            if (charSequenceM5815a2 == null || charSequenceM5815a2.length() <= 0) {
                return c0914a;
            }
            this.f3460G = charSequenceM5815a2.charAt(0) == '@' || charSequenceM5815a2.charAt(0) == '.';
            return c0914a;
        }
        if (this.f3460G && c0914a.f4623a == 32) {
            z = true;
        }
        this.f3460G = z;
        return c0914a;
    }

    /* JADX INFO: renamed from: e */
    private C0914a m4423e(C0914a c0914a, C0920g c0920g) {
        int iM5460a;
        return (c0920g.f4660e != 5 || c0914a.m5922c() || !Character.isLetter(c0914a.f4623a) || (iM5460a = StringUtils.m5460a(c0914a.f4623a, true, c0920g.f4656a.mLocale, true)) == -21) ? c0914a : C0914a.m5906a(iM5460a, c0914a.f4625c, c0914a.f4626d, c0914a.f4627e, c0914a.m5921b(), c0914a.m5923d());
    }

    /* JADX INFO: renamed from: w */
    private boolean m4438w() {
        EditorInfo currentInputEditorInfo = getCurrentInputEditorInfo();
        if (currentInputEditorInfo == null) {
            return false;
        }
        int i = currentInputEditorInfo.inputType;
        int i2 = i & 4080;
        return (!C0902v.m5776i(i) || C0902v.m5768b(i2) || C0902v.m5767a(i2)) ? false : true;
    }

    /* JADX INFO: renamed from: f */
    private C0932e.b m4426f(C0914a c0914a, C0920g c0920g) {
        String strM4361n = this.f3470f.m4361n();
        C0932e.b bVarM6072a = this.f3461H.m6072a((this.f3472h.m5858v() != null ? this.f3472h.m5858v() : "") + strM4361n, c0914a, this.f3462I, c0920g.f4656a, c0920g.m5998b() == EnumC0690f.INTERNAL);
        this.f3467c.m4274a(this.f3461H.m6073a());
        if (bVarM6072a.f4771b) {
            this.f3468d.m4803a();
        }
        return bVarM6072a;
    }

    /* JADX INFO: renamed from: f */
    private boolean m4429f(SettingsValues settingsValues, int i) {
        if (m4439x()) {
            return !settingsValues.m5173a(i, SubtypeSwitcher.getInstance().getCurrentSubtypeLocale());
        }
        return settingsValues.m5172a(i) || Character.getType(i) == 28;
    }

    /* JADX INFO: renamed from: a */
    private void m4403a(boolean z, int i, boolean z2) {
        int iMax;
        int expectedSelStart = this.f3472h.getExpectedSelStart();
        int expectedSelEnd = this.f3472h.getExpectedSelEnd();
        if (z) {
            int iMax2 = Math.max(0, Math.min(i, expectedSelStart - expectedSelEnd));
            int iMax3 = Math.max(0, i - iMax2);
            if (iMax3 > 0) {
                CharSequence charSequenceM5830b = this.f3472h.m5830b(iMax3, 0);
                iMax3 = charSequenceM5830b == null ? 0 : charSequenceM5830b.length();
            }
            int iM5663b = C0879at.m5663b(this.f3472h.m5830b(48, 0), this.f3472h.m5845i());
            if (iM5663b != 1) {
                iMax3 = iM5663b;
            }
            iMax = iMax2 + expectedSelEnd + iMax3;
        } else {
            int iM5660a = C0879at.m5660a(this.f3472h.m5815a(48, 0), this.f3472h.m5844h());
            if (iM5660a != 1) {
                i = iM5660a;
            }
            iMax = Math.max(0, expectedSelEnd - i);
        }
        if (z2) {
            this.f3472h.setSelection(iMax, iMax);
            return;
        }
        if (z) {
            for (int i2 = expectedSelEnd + 1; i2 <= iMax; i2++) {
                this.f3472h.setSelection(i2, i2);
            }
            return;
        }
        for (int i3 = expectedSelEnd - 1; i3 >= iMax; i3--) {
            this.f3472h.setSelection(i3, i3);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m4506l() {
        boolean zM4354g = this.f3470f.m4354g();
        boolean zM4834a = this.f3471g.m4834a();
        if (zM4354g) {
            m4466a(true);
        }
        if (zM4834a) {
            this.f3471g.m4837c();
        }
        if (zM4354g || zM4834a) {
            this.f3472h.m5840e();
            this.f3476m.mo4032K();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m4456a(SettingsValues settingsValues, int i, boolean z) {
        m4506l();
        if (!settingsValues.f4081aQ && !z) {
            m4403a(!this.f3475l.m4041T(), i, settingsValues.f4082aR);
            return;
        }
        for (int i2 = 0; i2 < i; i2++) {
            m4446a(22, z ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m4477b(SettingsValues settingsValues, int i, boolean z) {
        m4506l();
        if (!settingsValues.f4081aQ && !z) {
            m4403a(this.f3475l.m4041T(), i, settingsValues.f4082aR);
            return;
        }
        for (int i2 = 0; i2 < i; i2++) {
            m4446a(21, z ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m4447a(int i, boolean z) {
        m4506l();
        for (int i2 = 0; i2 < i; i2++) {
            m4446a(19, z ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m4475b(int i, boolean z) {
        m4506l();
        for (int i2 = 0; i2 < i; i2++) {
            m4446a(20, z ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m4462a(C0940h c0940h) {
        this.f3463J = c0940h;
        c0940h.m6167b().m6109a(this.f3472h);
    }

    /* JADX INFO: renamed from: m */
    public String m4507m() {
        if (this.f3472h.m5855s()) {
            return this.f3472h.getSelectedText(0).toString();
        }
        if (this.f3472h.getExpectedSelStart() < 0) {
            return null;
        }
        CharSequence charSequenceM5815a = this.f3472h.m5815a(NuanceSDK.MAX_CONTEXT_LENGTH, 0);
        String string = charSequenceM5815a == null ? "" : charSequenceM5815a.toString();
        CharSequence charSequenceM5830b = this.f3472h.m5830b(NuanceSDK.MAX_CONTEXT_LENGTH - string.length(), 0);
        if (charSequenceM5830b == null) {
            return string;
        }
        return string + charSequenceM5830b.toString();
    }

    /* JADX INFO: renamed from: x */
    private boolean m4439x() {
        return C0860aa.m5508a();
    }

    /* JADX INFO: renamed from: n */
    public boolean m4508n() {
        EditorInfo currentInputEditorInfo = getCurrentInputEditorInfo();
        return currentInputEditorInfo != null && C0902v.m5772e(currentInputEditorInfo.inputType);
    }

    /* JADX INFO: renamed from: o */
    public boolean m4509o() {
        EditorInfo currentInputEditorInfo = getCurrentInputEditorInfo();
        return currentInputEditorInfo != null && C0902v.m5774g(currentInputEditorInfo.inputType);
    }

    /* JADX INFO: renamed from: p */
    public SuggestedWords m4510p() {
        return this.f3466b;
    }

    /* JADX INFO: renamed from: c */
    public String m4483c(String str) {
        if (!this.f3479p.m4654d()) {
            return " ";
        }
        return this.f3479p.m4653c().mo4204c(this.f3472h.m5858v() + str);
    }

    @Override // com.blackberry.nuanceshim.NuanceSDK.InterfaceC1132a
    /* JADX INFO: renamed from: d */
    public void mo4494d(String str) {
        this.f3472h.m5821a(str, 1);
    }

    /* JADX INFO: renamed from: a */
    private void m4402a(String str, int i, String str2) {
        if (this.f3470f.m4326E() != null && this.f3470f.m4326E().isEmpty()) {
            this.f3470f.m4373z();
        } else {
            if (this.f3470f.getIsResumed()) {
                if (this.f3470f.m4324C() != i) {
                    m4427f(str);
                }
                this.f3470f.m4333a(i, str2);
                return;
            }
            m4427f(str);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m4427f(String str) {
        if (this.f3470f.m4323B()) {
            this.f3479p.m4653c().mo4200a(str, this.f3470f.m4324C(), this.f3470f.m4325D(), this.f3470f.m4326E());
        }
        this.f3470f.m4373z();
    }
}
