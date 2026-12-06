package com.blackberry.inputmethod.core;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.Region;
import android.inputmethodservice.AbstractInputMethodService;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import android.os.UserManager;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import android.util.PrintWriterPrinter;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputBinding;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodSubtype;
import android.widget.TextView;
import com.blackberry.inputmethod.accessibility.AccessibilityUtils;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import com.blackberry.inputmethod.compat.CursorAnchorInfoCompatWrapper;
import com.blackberry.inputmethod.compat.InputMethodServiceCompatUtils;
import com.blackberry.inputmethod.core.define.DebugFlags;
import com.blackberry.inputmethod.core.enterprise.C0688a;
import com.blackberry.inputmethod.core.inputlogic.C0678e;
import com.blackberry.inputmethod.core.inputlogic.InputLogic;
import com.blackberry.inputmethod.core.p075d.p057a.C0681a;
import com.blackberry.inputmethod.core.quicksubtypeswitcher.QuickSubtypeSwitchHandler;
import com.blackberry.inputmethod.core.quicksubtypeswitcher.LanguageSwitchNotificationStripView;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.settings.SettingsActivity;
import com.blackberry.inputmethod.core.settings.SettingsValues;
import com.blackberry.inputmethod.core.settings.SlideboardSettingsFragment;
import com.blackberry.inputmethod.core.suggestions.CJKSuggestionGridView;
import com.blackberry.inputmethod.core.suggestions.CJKSuggestionStripView;
import com.blackberry.inputmethod.core.suggestions.FlickSuggestionView;
import com.blackberry.inputmethod.core.suggestions.InterfaceC0840e;
import com.blackberry.inputmethod.core.suggestions.SuggestionStripView;
import com.blackberry.inputmethod.core.utils.ApplicationUtils;
import com.blackberry.inputmethod.core.utils.C0860aa;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.core.utils.C0862ac;
import com.blackberry.inputmethod.core.utils.C0863ad;
import com.blackberry.inputmethod.core.utils.C0871al;
import com.blackberry.inputmethod.core.utils.C0887g;
import com.blackberry.inputmethod.core.utils.EmojiMasterTable;
import com.blackberry.inputmethod.core.utils.C0902v;
import com.blackberry.inputmethod.core.utils.CursorAnchorInfoUtils;
import com.blackberry.inputmethod.core.utils.DialogUtils;
import com.blackberry.inputmethod.core.utils.ImportantNoticeUtils;
import com.blackberry.inputmethod.core.utils.IntentUtils;
import com.blackberry.inputmethod.core.utils.LeakGuardHandlerWrapper;
import com.blackberry.inputmethod.core.utils.StringUtils;
import com.blackberry.inputmethod.core.utils.SubtypeLocaleUtils;
import com.blackberry.inputmethod.core.utils.ViewLayoutUtils;
import com.blackberry.inputmethod.keyboard.C0950a;
import com.blackberry.inputmethod.keyboard.Keyboard;
import com.blackberry.inputmethod.keyboard.KeyboardActionListener;
import com.blackberry.inputmethod.keyboard.KeyboardId;
import com.blackberry.inputmethod.keyboard.KeyboardSwitcher;
import com.blackberry.inputmethod.keyboard.MainKeyboardView;
import com.blackberry.inputmethod.keyboard.TextDecoratorUi;
import com.blackberry.inputmethod.keyboard.UnifiedInputMenu;
import com.blackberry.inputmethod.keyboard.autofillintegration.AutoFillIntegrator;
import com.blackberry.inputmethod.keyboard.auxbar.AuxBarView;
import com.blackberry.inputmethod.keyboard.auxbar.C0960a;
import com.blackberry.inputmethod.keyboard.auxbar.DiacriticsBar;
import com.blackberry.inputmethod.keyboard.inputboard.C1005c;
import com.blackberry.inputmethod.keyboard.inputboard.C1008f;
import com.blackberry.inputmethod.keyboard.inputboard.C1011i;
import com.blackberry.inputmethod.keyboard.inputboard.HandlerC1013k;
import com.blackberry.inputmethod.keyboard.p063a.C0951a;
import com.blackberry.inputmethod.keyboard.slideboard.C1079a;
import com.blackberry.inputmethod.keyboard.slideboard.C1081c;
import com.blackberry.inputmethod.keyboard.slideboard.C1083e;
import com.blackberry.inputmethod.languagepack.C1086b;
import com.blackberry.inputmethod.languagepack.C1088d;
import com.blackberry.inputmethod.p051b.C0624a;
import com.blackberry.inputmethod.p058d.C0912a;
import com.blackberry.inputmethod.p058d.InterfaceC0913b;
import com.blackberry.inputmethod.p059e.C0914a;
import com.blackberry.inputmethod.p059e.C0917d;
import com.blackberry.inputmethod.p059e.C0919f;
import com.blackberry.inputmethod.p059e.C0920g;
import com.blackberry.inputmethod.p059e.C0921h;
import com.blackberry.inputmethod.p059e.InterfaceC0915b;
import com.blackberry.inputmethod.p059e.InterfaceC0916c;
import com.blackberry.inputmethod.p060f.C0926c;
import com.blackberry.inputmethod.p060f.C0927d;
import com.blackberry.inputmethod.p060f.IMEGestureDetector;
import com.blackberry.inputmethod.p061g.C0929b;
import com.blackberry.inputmethod.p062h.C0935c;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.inputmethod.p062h.PerfTimerCCLPublisher;
import com.blackberry.inputmethod.tutorial.C1094b;
import com.blackberry.inputmethod.tutorial.C1096d;
import com.blackberry.inputmethod.tutorial.C1097e;
import com.blackberry.inputmethod.tutorial.C1098f;
import com.blackberry.inputmethod.tutorial.C1099g;
import com.blackberry.inputmethod.tutorial.C1100h;
import com.blackberry.inputmethod.tutorial.C1101i;
import com.blackberry.inputmethod.tutorial.C1102j;
import com.blackberry.inputmethod.tutorial.C1105m;
import com.blackberry.inputmethod.tutorial.C1107o;
import com.blackberry.inputmethod.tutorial.C1112p;
import com.blackberry.inputmethod.tutorial.C1113q;
import com.blackberry.inputmethod.tutorial.C1114r;
import com.blackberry.inputmethod.tutorial.C1115s;
import com.blackberry.inputmethod.tutorial.C1116t;
import com.blackberry.inputmethod.tutorial.CustomKeyTutorial;
import com.blackberry.inputmethod.tutorial.onboarding.OnboardingSnoozeReceiver;
import com.blackberry.inputmethod.voice.VoiceInput;
import com.blackberry.keyboard.R;
import com.blackberry.nuanceshim.NuanceSDK;
import com.google.common.collect.Lists;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class BlackBerryIME extends InputMethodService implements ControlModeNotificationStripView.InterfaceC0652a, DictionaryFacilitator.b, ImportantNoticeDialog.ImportantNoticeDialogListener, Settings.a, CJKSuggestionGridView.InterfaceC0817b, CJKSuggestionStripView.InterfaceC0822a, FlickSuggestionView.InterfaceC0825a, SuggestionStripView.InterfaceC0833a, InterfaceC0840e, InterfaceC0913b, AutoFillIntegrator.b, KeyboardActionListener {

    /* JADX INFO: renamed from: e */
    static final /* synthetic */ boolean f3188e = !BlackBerryIME.class.desiredAssertionStatus();

    /* JADX INFO: renamed from: g */
    private static final String f3189g = BlackBerryIME.class.getSimpleName();

    /* JADX INFO: renamed from: A */
    private DiacriticsBar f3190A;

    /* JADX INFO: renamed from: B */
    private SwipeToDeleteAnimatorView mDeleteAnimationView;

    /* JADX INFO: renamed from: C */
    private LanguageSwitchNotificationStripView mLanguageSwitchNotificationStripView;

    /* JADX INFO: renamed from: D */
    private C1079a f3193D;

    /* JADX INFO: renamed from: E */
    private C1081c f3194E;

    /* JADX INFO: renamed from: F */
    private CursorAnchorInfo f3195F;

    /* JADX INFO: renamed from: H */
    private RichInputMethodManager f3197H;

    /* JADX INFO: renamed from: L */
    private boolean f3201L;

    /* JADX INFO: renamed from: M */
    private AlertDialog f3202M;

    /* JADX INFO: renamed from: P */
    private HandlerC1013k f3205P;

    /* JADX INFO: renamed from: Q */
    private IMEGesture f3206Q;

    /* JADX INFO: renamed from: R */
    private IMEGestureDetector f3207R;

    /* JADX INFO: renamed from: S */
    private boolean f3208S;

    /* JADX INFO: renamed from: T */
    private long f3209T;

    /* JADX INFO: renamed from: U */
    private String f3210U;

    /* JADX INFO: renamed from: V */
    private boolean f3211V;

    /* JADX INFO: renamed from: W */
    private boolean f3212W;

    /* JADX INFO: renamed from: X */
    private boolean f3213X;

    /* JADX INFO: renamed from: Y */
    private boolean f3214Y;

    /* JADX INFO: renamed from: Z */
    private boolean f3215Z;

    /* JADX INFO: renamed from: aa */
    private boolean f3218aa;

    /* JADX INFO: renamed from: ab */
    private C1088d f3219ab;

    /* JADX INFO: renamed from: ac */
    private C1105m f3220ac;

    /* JADX INFO: renamed from: ae */
    private C0940h f3222ae;

    /* JADX INFO: renamed from: af */
    private C0681a f3223af;

    /* JADX INFO: renamed from: ag */
    private QuickSubtypeSwitchHandler f3224ag;

    /* JADX INFO: renamed from: ah */
    private C0929b f3225ah;

    /* JADX INFO: renamed from: ai */
    private C0926c f3226ai;

    /* JADX INFO: renamed from: aj */
    private VoiceInput f3227aj;

    /* JADX INFO: renamed from: al */
    private AbstractInputMethodService.AbstractInputMethodImpl f3229al;

    /* JADX INFO: renamed from: n */
    private View f3253n;

    /* JADX INFO: renamed from: o */
    private ControlModeNotificationStripView mControlModeNotificationStripView;

    /* JADX INFO: renamed from: p */
    private SuggestionStripView mSuggestionStripView;

    /* JADX INFO: renamed from: q */
    private C0927d f3256q;

    /* JADX INFO: renamed from: r */
    private FlickSuggestionView mFlickSuggestionView;

    /* JADX INFO: renamed from: s */
    private CJKSuggestionGridView mCjkSuggestionsGridView;

    /* JADX INFO: renamed from: t */
    private CJKSuggestionStripView mCjkSuggestionStripView;

    /* JADX INFO: renamed from: u */
    private C1008f f3260u;

    /* JADX INFO: renamed from: v */
    private C1005c f3261v;

    /* JADX INFO: renamed from: w */
    private TextView f3262w;

    /* JADX INFO: renamed from: x */
    private C0960a f3263x;

    /* JADX INFO: renamed from: y */
    private C0951a f3264y;

    /* JADX INFO: renamed from: z */
    private AutoFillIntegrator f3265z;

    /* JADX INFO: renamed from: j */
    private final DictionaryFacilitator f3249j = new DictionaryFacilitator();

    /* JADX INFO: renamed from: k */
    private final Runnable f3250k = new Runnable() { // from class: com.blackberry.inputmethod.core.BlackBerryIME.1
        @Override // java.lang.Runnable
        public void run() {
            BlackBerryIME.this.m4120c(false);
        }
    };

    /* JADX INFO: renamed from: l */
    private final C0919f f3251l = new C0919f(new C0714p(this));

    /* JADX INFO: renamed from: m */
    private final InputLogic f3252m = new InputLogic(this, this, this.f3249j);

    /* JADX INFO: renamed from: a */
    final SparseArray<InterfaceC0916c> f3216a = new SparseArray<>(1);

    /* JADX INFO: renamed from: G */
    private final C0912a f3196G = new C0912a(this);

    /* JADX INFO: renamed from: K */
    private final C0649b f3200K = new C0649b();

    /* JADX INFO: renamed from: b */
    public final HandlerC0650c f3244b = new HandlerC0650c(this);

    /* JADX INFO: renamed from: ad */
    private Boolean f3221ad = false;

    /* JADX INFO: renamed from: ak */
    private boolean f3228ak = false;

    /* JADX INFO: renamed from: am */
    private final ContentObserver f3230am = new ContentObserver(new Handler()) { // from class: com.blackberry.inputmethod.core.BlackBerryIME.2
        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            super.onChange(z);
            AutoFillIntegrator.m6425a(true);
        }
    };

    /* JADX INFO: renamed from: an */
    private final ViewTreeObserver.OnPreDrawListener f3231an = new ViewTreeObserver.OnPreDrawListener() { // from class: com.blackberry.inputmethod.core.BlackBerryIME.3
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            BlackBerryIME.this.m3960aU();
            return true;
        }
    };

    /* JADX INFO: renamed from: ao */
    private boolean f3232ao = false;

    /* JADX INFO: renamed from: ap */
    private boolean f3233ap = false;

    /* JADX INFO: renamed from: aq */
    private boolean f3234aq = false;

    /* JADX INFO: renamed from: ar */
    private boolean f3235ar = false;

    /* JADX INFO: renamed from: as */
    private boolean f3236as = false;

    /* JADX INFO: renamed from: at */
    private boolean f3237at = false;

    /* JADX INFO: renamed from: au */
    private boolean f3238au = false;

    /* JADX INFO: renamed from: av */
    private boolean f3239av = false;

    /* JADX INFO: renamed from: aw */
    private final C0935c f3240aw = new C0935c("onKeyDown");

    /* JADX INFO: renamed from: ax */
    private final BroadcastReceiver f3241ax = new BroadcastReceiver() { // from class: com.blackberry.inputmethod.core.BlackBerryIME.4
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
                BlackBerryIME.this.f3199J.onNetworkStateChanged(intent);
                return;
            }
            if ("android.media.RINGER_MODE_CHANGED".equals(action)) {
                AudioAndHapticFeedbackManager.getInstance().m4238c();
            } else if ("android.intent.action.SCREEN_OFF".equals(action)) {
                BlackBerryIME.this.m4120c(false);
                BlackBerryIME.this.f3251l.m5984i();
            }
        }
    };

    /* JADX INFO: renamed from: ay */
    private final BroadcastReceiver f3242ay = new BroadcastReceiver() { // from class: com.blackberry.inputmethod.core.BlackBerryIME.5
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C0861ab.m5532c(BlackBerryIME.f3189g, "Writing learning model to disk");
            BlackBerryIME.this.f3225ah.m6067b();
        }
    };

    /* JADX INFO: renamed from: az */
    private final BroadcastReceiver f3243az = new BroadcastReceiver() { // from class: com.blackberry.inputmethod.core.BlackBerryIME.6
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            List<InputMethodSubtype> listM4860a = QuickSubtypeSwitchHandler.getEnabledInputMethodSubtypeList();
            Locale locale = BlackBerryIME.this.getResources().getConfiguration().locale;
            if (locale.equals(SubtypeLocaleUtils.getSubtypeLocale(BlackBerryIME.this.f3199J.m4261j()))) {
                return;
            }
            for (InputMethodSubtype inputMethodSubtype : listM4860a) {
                if (locale.getLanguage().equals(SubtypeLocaleUtils.getSubtypeLocale(inputMethodSubtype).getLanguage())) {
                    BlackBerryIME.this.f3197H.m5895h();
                    if (!BlackBerryIME.this.f3197H.m5884b(inputMethodSubtype)) {
                        return;
                    }
                    BlackBerryIME.this.f3199J.onSubtypeChanged(inputMethodSubtype);
                    BlackBerryIME.this.m3942a(inputMethodSubtype);
                }
            }
        }
    };

    /* JADX INFO: renamed from: aA */
    private BroadcastReceiver f3217aA = new BroadcastReceiver() { // from class: com.blackberry.inputmethod.core.BlackBerryIME.7
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C0861ab.m5532c(BlackBerryIME.f3189g, "custom key onboarding here.");
            EditorInfo currentInputEditorInfo = BlackBerryIME.this.getCurrentInputEditorInfo();
            if (currentInputEditorInfo == null) {
                return;
            }
            boolean z = BlackBerryIME.this.getSharedPreferences("customKeyOnboarding", 0).getBoolean("customkey", false);
            if (!C0902v.m5775h(currentInputEditorInfo.inputType) && !z && C0862ac.m5535a(context.getContentResolver()) && !C0863ad.m5557l()) {
                intent.setClass(context, CustomKeyTutorial.class);
                intent.setFlags(337641472);
                BlackBerryIME.this.startActivity(intent);
                z = true;
            }
            try {
                BlackBerryIME.this.unregisterReceiver(BlackBerryIME.this.f3217aA);
                BlackBerryIME.this.f3217aA = null;
                BlackBerryIME.this.m4116b(z);
            } catch (IllegalArgumentException e) {
                C0861ab.m5531b(BlackBerryIME.f3189g, e, "Custom key Receiver is not unregister");
            }
        }
    };

    /* JADX INFO: renamed from: i */
    private final C0712n f3248i = new C0712n(this);

    /* JADX INFO: renamed from: h */
    private final Settings f3247h = Settings.getInstance();

    /* JADX INFO: renamed from: J */
    private final SubtypeSwitcher f3199J = SubtypeSwitcher.getInstance();

    /* JADX INFO: renamed from: I */
    private final KeyboardSwitcher f3198I = KeyboardSwitcher.getInstance();

    /* JADX INFO: renamed from: c */
    public final HandlerC0907v f3245c = new HandlerC0907v(this, this.f3198I.m6811ad());

    /* JADX INFO: renamed from: d */
    public final HandlerC0669af f3246d = new HandlerC0669af(this, this.f3198I);

    /* JADX INFO: renamed from: O */
    private final C0686e f3204O = new C0686e();

    /* JADX INFO: renamed from: N */
    private final boolean f3203N = InputMethodServiceCompatUtils.enableHardwareAcceleration(this);

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.BlackBerryIME$a */
    public interface InterfaceC0648a {
        /* JADX INFO: renamed from: a */
        int mo4152a();

        /* JADX INFO: renamed from: b */
        boolean mo4153b();
    }

    @Override // com.blackberry.inputmethod.core.settings.Settings.a
    /* JADX INFO: renamed from: a */
    public void mo4062a(SettingsValues settingsValues) {
    }

    @UsedForTesting
    void clearPersonalizedDictionariesForTest() {
    }

    @Override // com.blackberry.inputmethod.keyboard.KeyboardActionListener
    /* JADX INFO: renamed from: q */
    public void mo4142q() {
    }

    @Override // android.inputmethodservice.InputMethodService
    public void setCandidatesView(View view) {
    }

    /* JADX INFO: renamed from: a */
    public SettingsValues m4048a() {
        return this.f3247h.getCurrent();
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.BlackBerryIME$c */
    public static final class HandlerC0650c extends LeakGuardHandlerWrapper<BlackBerryIME> {

        /* JADX INFO: renamed from: a */
        private int mDelayInMsecToUpdateSuggestions;

        /* JADX INFO: renamed from: b */
        private int mDelayInMsecToUpdateShiftState;

        /* JADX INFO: renamed from: c */
        private int mDelayInMsecToUpdateSuggestionsAfterGestureInput;

        /* JADX INFO: renamed from: d */
        private long mMultitapDuration;

        /* JADX INFO: renamed from: e */
        private String f3282e;

        /* JADX INFO: renamed from: f */
        private boolean f3283f;

        /* JADX INFO: renamed from: g */
        private boolean f3284g;

        /* JADX INFO: renamed from: h */
        private boolean f3285h;

        /* JADX INFO: renamed from: i */
        private boolean f3286i;

        /* JADX INFO: renamed from: j */
        private boolean f3287j;

        /* JADX INFO: renamed from: k */
        private EditorInfo f3288k;

        public HandlerC0650c(BlackBerryIME blackBerryIME) {
            super(blackBerryIME);
        }

        /* JADX INFO: renamed from: a */
        public void m4160a() {
            BlackBerryIME blackBerryIMEV = getOwnerInstance();
            if (blackBerryIMEV == null) {
                return;
            }
            Resources resources = blackBerryIMEV.getResources();
            this.mDelayInMsecToUpdateSuggestions = resources.getInteger(R.integer.config_delay_in_msec_to_update_suggestions);
            this.mDelayInMsecToUpdateShiftState = resources.getInteger(R.integer.config_delay_in_msec_to_update_shift_state);
            this.mDelayInMsecToUpdateSuggestionsAfterGestureInput = resources.getInteger(R.integer.config_delay_in_msec_to_update_suggestions_after_gesture_input);
            this.mMultitapDuration = resources.getInteger(R.integer.config_multitap_duration);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            BlackBerryIME blackBerryIMEV = getOwnerInstance();
            if (blackBerryIMEV == null) {
                return;
            }
            KeyboardSwitcher keyboardSwitcher = blackBerryIMEV.f3198I;
            int i = message.what;
            if (i != 0) {
                switch (i) {
                    case 2:
                        m4185n();
                        blackBerryIMEV.f3252m.m4454a(blackBerryIMEV.f3247h.getCurrent(), message.arg1);
                        return;
                    case 3:
                        if (message.arg1 != 0) {
                            blackBerryIMEV.m3948a((SuggestedWords) message.obj, false);
                            return;
                        } else {
                            blackBerryIMEV.mo4061a((SuggestedWords) message.obj);
                            return;
                        }
                    case 4:
                        blackBerryIMEV.f3252m.restartSuggestionsOnWordTouchedByCursor(blackBerryIMEV.f3247h.getCurrent(), message.arg1 == 1, keyboardSwitcher.m6810ac());
                        return;
                    case 5:
                        m4176e();
                        blackBerryIMEV.m3956aQ();
                        return;
                    case 6:
                        blackBerryIMEV.m3948a((SuggestedWords) message.obj, true);
                        blackBerryIMEV.f3252m.m4457a(blackBerryIMEV.f3247h.getCurrent(), (SuggestedWords) message.obj, EnumC0690f.m4636a(message.arg1));
                        return;
                    case 7:
                        if (blackBerryIMEV.f3252m.m4470a(message.arg1 == 1, message.arg2, this)) {
                            keyboardSwitcher.m6805a(blackBerryIMEV.getCurrentInputEditorInfo(), blackBerryIMEV.m4131h(), blackBerryIMEV.m4133i());
                            return;
                        }
                        return;
                    case 8:
                        blackBerryIMEV.m3954aO();
                        m4176e();
                        blackBerryIMEV.m4125e();
                        return;
                    case 9:
                        Log.i(BlackBerryIME.f3189g, "Timeout waiting for dictionary load");
                        return;
                    case 10:
                        blackBerryIMEV.f3245c.m5797b();
                        blackBerryIMEV.f3246d.m4312b();
                        return;
                    case 11:
                        Log.i(BlackBerryIME.f3189g, "Main dictionary finished loading");
                        blackBerryIMEV.m3957aR();
                        return;
                    case 12:
                        blackBerryIMEV.m3954aO();
                        Log.i(BlackBerryIME.f3189g, "Additional locales ready for load");
                        if (m4178g()) {
                            return;
                        }
                        blackBerryIMEV.m3957aR();
                        return;
                    case 13:
                        Log.i(BlackBerryIME.f3189g, "Quick subtype switcher canceled");
                        blackBerryIMEV.m3993bp();
                        return;
                    case 14:
                        m4185n();
                        if (!blackBerryIMEV.f3247h.getCurrent().f4045H) {
                            blackBerryIMEV.m3980bc();
                            return;
                        } else {
                            blackBerryIMEV.f3252m.m4454a(blackBerryIMEV.f3247h.getCurrent(), message.arg1);
                            return;
                        }
                    case 15:
                        m4185n();
                        blackBerryIMEV.f3252m.m4476b(blackBerryIMEV.f3247h.getCurrent(), message.arg1);
                        return;
                    case 16:
                        blackBerryIMEV.m4011j(3);
                        return;
                    case 17:
                        blackBerryIMEV.m4007g(true);
                        blackBerryIMEV.mo4065a((String) message.obj, 0L);
                        break;
                }
                Log.d(BlackBerryIME.f3189g, "The message is unhandled");
                return;
            }
            blackBerryIMEV.m4034M();
        }

        /* JADX INFO: renamed from: a */
        public void m4165a(String str) {
            sendMessage(obtainMessage(17, str));
        }

        /* JADX INFO: renamed from: b */
        public void m4169b() {
            sendMessageDelayed(obtainMessage(13), this.mDelayInMsecToUpdateSuggestions);
        }

        /* JADX INFO: renamed from: a */
        public void m4161a(int i) {
            sendMessageDelayed(obtainMessage(2, i, 0), this.mDelayInMsecToUpdateSuggestions);
        }

        /* JADX INFO: renamed from: b */
        public void m4170b(int i) {
            sendMessageDelayed(obtainMessage(15, i, 0), this.mDelayInMsecToUpdateSuggestions);
        }

        /* JADX INFO: renamed from: c */
        public void m4174c(int i) {
            sendMessageDelayed(obtainMessage(14, i, 0), this.mDelayInMsecToUpdateSuggestionsAfterGestureInput);
        }

        /* JADX INFO: renamed from: c */
        public void m4173c() {
            sendMessage(obtainMessage(5));
        }

        /* JADX INFO: renamed from: a */
        public void m4168a(boolean z, boolean z2) {
            BlackBerryIME blackBerryIMEV = getOwnerInstance();
            if (blackBerryIMEV != null && blackBerryIMEV.m4028G()) {
                removeMessages(4);
                if (z2) {
                    sendMessageDelayed(obtainMessage(4, z ? 1 : 0, 0), this.mDelayInMsecToUpdateSuggestions);
                } else {
                    sendMessage(obtainMessage(4, z ? 1 : 0, 0));
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public void m4167a(boolean z, int i) {
            removeMessages(7);
            sendMessage(obtainMessage(7, z ? 1 : 0, i, null));
        }

        /* JADX INFO: renamed from: d */
        public void m4175d() {
            sendMessage(obtainMessage(8));
        }

        /* JADX INFO: renamed from: e */
        public void m4176e() {
            sendMessageDelayed(obtainMessage(9), 2000L);
        }

        /* JADX INFO: renamed from: f */
        public void m4177f() {
            removeMessages(9);
        }

        /* JADX INFO: renamed from: g */
        public boolean m4178g() {
            return hasMessages(9);
        }

        /* JADX INFO: renamed from: h */
        public void m4179h() {
            removeMessages(10);
            sendMessageDelayed(obtainMessage(10), this.mMultitapDuration);
        }

        /* JADX INFO: renamed from: i */
        public void m4180i() {
            sendMessage(obtainMessage(11));
        }

        /* JADX INFO: renamed from: j */
        public void m4181j() {
            sendMessageDelayed(obtainMessage(12), 2000L);
        }

        /* JADX INFO: renamed from: k */
        public void m4182k() {
            sendMessage(obtainMessage(16));
        }

        /* JADX INFO: renamed from: l */
        public void m4183l() {
            removeMessages(12);
        }

        /* JADX INFO: renamed from: m */
        public void m4184m() {
            removeMessages(10);
        }

        /* JADX INFO: renamed from: n */
        public void m4185n() {
            removeMessages(2);
            removeMessages(15);
        }

        /* JADX INFO: renamed from: o */
        public boolean m4186o() {
            return hasMessages(2);
        }

        /* JADX INFO: renamed from: p */
        public boolean m4187p() {
            return hasMessages(15);
        }

        /* JADX INFO: renamed from: q */
        public boolean m4188q() {
            return hasMessages(5);
        }

        /* JADX INFO: renamed from: r */
        public void m4189r() {
            removeMessages(0);
            sendMessageDelayed(obtainMessage(0), this.mDelayInMsecToUpdateShiftState);
        }

        @UsedForTesting
        public void removeAllMessages() {
            for (int i = 0; i <= 17; i++) {
                removeMessages(i);
            }
        }

        /* JADX INFO: renamed from: a */
        public void m4163a(SuggestedWords suggestedWords) {
            removeMessages(3);
            obtainMessage(3, 2, 0, suggestedWords).sendToTarget();
        }

        /* JADX INFO: renamed from: b */
        public void m4172b(SuggestedWords suggestedWords) {
            removeMessages(3);
            obtainMessage(3, 0, 0, suggestedWords).sendToTarget();
        }

        /* JADX INFO: renamed from: a */
        public void m4164a(SuggestedWords suggestedWords, EnumC0690f enumC0690f) {
            obtainMessage(6, enumC0690f.m4639b(), 0, suggestedWords).sendToTarget();
        }

        /* JADX INFO: renamed from: s */
        public void m4190s() {
            removeMessages(1);
            m4159w();
        }

        /* JADX INFO: renamed from: t */
        public void m4191t() {
            this.f3283f = true;
            BlackBerryIME blackBerryIMEV = getOwnerInstance();
            if (blackBerryIMEV == null) {
                return;
            }
            blackBerryIMEV.f3252m.m4479b(false);
            if (blackBerryIMEV.isInputViewShown()) {
                blackBerryIMEV.f3198I.m6799a(blackBerryIMEV.getCurrentInputEditorInfo().inputType);
            }
        }

        /* JADX INFO: renamed from: w */
        private void m4159w() {
            this.f3286i = false;
            this.f3287j = false;
            this.f3285h = false;
        }

        /* JADX INFO: renamed from: a */
        private void m4157a(BlackBerryIME blackBerryIME, EditorInfo editorInfo, boolean z) {
            if (this.f3286i) {
                blackBerryIME.m4003e(this.f3287j);
            }
            if (this.f3287j) {
                blackBerryIME.m3963aX();
            }
            if (this.f3285h) {
                blackBerryIME.m3969b(editorInfo, z);
            }
            m4159w();
        }

        /* JADX INFO: renamed from: a */
        public void m4162a(EditorInfo editorInfo, boolean z) {
            if (hasMessages(1)) {
                this.f3285h = true;
                return;
            }
            BlackBerryIME blackBerryIMEV = getOwnerInstance();
            if (this.f3283f && z) {
                this.f3283f = false;
                this.f3284g = true;
                blackBerryIMEV.f3252m.m4479b(blackBerryIMEV.f3247h.getCurrent().f4048K);
            }
            if (blackBerryIMEV != null) {
                m4157a(blackBerryIMEV, editorInfo, z);
                blackBerryIMEV.m3969b(editorInfo, z);
            }
        }

        /* JADX INFO: renamed from: a */
        private boolean m4158a(String str, String str2) {
            if (str == null && str2 == null) {
                return true;
            }
            if (str == null || str2 == null) {
                return false;
            }
            return str.equals(str2);
        }

        /* JADX INFO: renamed from: b */
        public void m4171b(EditorInfo editorInfo, boolean z) {
            C1083e c1083eM6839q;
            if (editorInfo != null) {
                if (!m4158a(editorInfo.packageName, this.f3282e) && (c1083eM6839q = KeyboardSwitcher.getInstance().m6839q()) != null) {
                    c1083eM6839q.m7580c();
                    c1083eM6839q.m7574a(0.0f, false);
                }
                this.f3282e = editorInfo.packageName;
            }
            if (hasMessages(1) && KeyboardId.equivalentEditorInfoForKeyboard(editorInfo, this.f3288k)) {
                m4159w();
                return;
            }
            if (this.f3284g) {
                this.f3284g = false;
                m4159w();
                sendMessageDelayed(obtainMessage(1), 800L);
            }
            BlackBerryIME blackBerryIMEV = getOwnerInstance();
            if (blackBerryIMEV != null) {
                m4157a(blackBerryIMEV, editorInfo, z);
                blackBerryIMEV.m3997c(editorInfo, z);
                this.f3288k = editorInfo;
            }
        }

        /* JADX INFO: renamed from: a */
        public void m4166a(boolean z) {
            if (hasMessages(1)) {
                this.f3286i = true;
                return;
            }
            BlackBerryIME blackBerryIMEV = getOwnerInstance();
            if (blackBerryIMEV != null) {
                blackBerryIMEV.m4003e(z);
                this.f3288k = null;
            }
        }

        /* JADX INFO: renamed from: u */
        public void m4192u() {
            if (hasMessages(1)) {
                this.f3287j = true;
                return;
            }
            BlackBerryIME blackBerryIMEV = getOwnerInstance();
            if (blackBerryIMEV != null) {
                m4157a(blackBerryIMEV, null, false);
                blackBerryIMEV.m3963aX();
                C1096d c1096dM7843q = blackBerryIMEV.f3220ac.m7843q(blackBerryIMEV);
                if (c1096dM7843q != null) {
                    c1096dM7843q.m7749b();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: aO */
    public void m3954aO() {
        m3942a(this.f3199J.m4261j());
        KeyboardSwitcher.getInstance().m6832j();
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.BlackBerryIME$b */
    static final class C0649b {

        /* JADX INFO: renamed from: a */
        private InputMethodSubtype f3276a;

        /* JADX INFO: renamed from: b */
        private boolean f3277b;

        C0649b() {
        }

        /* JADX INFO: renamed from: a */
        public void m4154a() {
            this.f3277b = true;
        }

        /* JADX INFO: renamed from: a */
        public boolean m4155a(IBinder iBinder, RichInputMethodManager richInputMethodManager) {
            InputMethodSubtype currentInputMethodSubtype = richInputMethodManager.getInputMethodManager().getCurrentInputMethodSubtype();
            InputMethodSubtype inputMethodSubtype = this.f3276a;
            boolean z = this.f3277b;
            if (z) {
                this.f3276a = currentInputMethodSubtype;
                this.f3277b = false;
            }
            if (z && richInputMethodManager.m5883a(inputMethodSubtype) && !currentInputMethodSubtype.equals(inputMethodSubtype)) {
                richInputMethodManager.setInputMethodAndSubtype(iBinder, inputMethodSubtype);
                return true;
            }
            return richInputMethodManager.m5881a(iBinder, true);
        }

        /* JADX INFO: renamed from: b */
        public InputMethodSubtype m4156b() {
            return this.f3276a;
        }
    }

    public BlackBerryIME() {
        Log.i(f3189g, "Hardware accelerated drawing: " + this.f3203N);
        this.f3215Z = false;
    }

    @Override // android.inputmethodservice.InputMethodService, android.app.Service
    public void onCreate() {
        C0935c.m6084a(new PerfTimerCCLPublisher("blackberrykeyboard", "4.1904.3.16701"));
        this.f3222ae = C0940h.m6146a(getApplicationContext());
        this.f3252m.m4462a(this.f3222ae);
        m3955aP();
        Settings.init(getApplicationContext());
        IncognitoMode.init(getApplicationContext());
        this.f3247h.m5047a((Settings.a) this);
        DebugFlags.init(PreferenceManager.getDefaultSharedPreferences(this));
        RichInputMethodManager.init(this);
        this.f3197H = RichInputMethodManager.getInstance();
        SubtypeSwitcher.m4240a(getApplicationContext());
        KeyboardSwitcher.m6757a(this, this.f3248i);
        AudioAndHapticFeedbackManager.init(this);
        AccessibilityUtils.init(getApplicationContext());
        C0871al.m5608a(this);
        C0678e.m4540a((Context) this);
        C0624a.m3825a();
        super.onCreate();
        this.f3244b.m4160a();
        this.f3225ah = new C0929b(getApplicationContext());
        this.f3219ab = new C1088d(getApplicationContext(), this.f3244b);
        this.f3223af = new C0681a(this);
        loadSettings();
        m3956aQ();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter.addAction("android.media.RINGER_MODE_CHANGED");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        registerReceiver(this.f3241ax, intentFilter);
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("android.intent.action.SCREEN_OFF");
        intentFilter2.addAction("android.intent.action.ACTION_POWER_CONNECTED");
        registerReceiver(this.f3242ay, intentFilter2);
        IntentFilter intentFilter3 = new IntentFilter();
        intentFilter3.addAction("android.intent.action.LOCALE_CHANGED");
        registerReceiver(this.f3243az, intentFilter3);
        IntentFilter intentFilter4 = new IntentFilter();
        intentFilter4.addAction("com.blackberry.inputmethod.tutorial.CUSTOM_KEY_ONBOARDING");
        registerReceiver(this.f3217aA, intentFilter4);
        this.f3206Q = new IMEGesture(this, this.f3247h.getCurrent(), this);
        this.f3207R = new IMEGestureDetector(this, this.f3206Q, null, this);
        this.f3207R.m6026a(false);
        C0871al.m5609a(this.f3247h.getCurrent());
        C1105m.m7823a(this, this.f3222ae);
        this.f3220ac = C1105m.m7822a();
        this.f3224ag = new QuickSubtypeSwitchHandler(this, this.f3244b, this.f3222ae);
        this.f3226ai = new C0926c(this, this);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.f3227aj = new VoiceInput(this, this.f3248i);
        }
        this.f3260u = new C1008f(this, this.f3248i);
        this.f3261v = new C1005c(this, this.f3248i);
        this.f3194E = new C1081c(this, this.f3247h);
        this.f3193D = new C1079a(this, this.f3199J, this.f3247h);
        this.f3248i.m4770a();
        EmojiMasterTable.initTable(this);
        getContentResolver().registerContentObserver(android.provider.Settings.Secure.getUriFor("enabled_accessibility_services"), false, this.f3230am);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m3942a(InputMethodSubtype inputMethodSubtype) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(SubtypeLocaleUtils.getSubtypeLocale(inputMethodSubtype));
        if (inputMethodSubtype.containsExtraValueKey("AdditionalLocales")) {
            arrayList.add(new Locale(inputMethodSubtype.getExtraValueOf("AdditionalLocales")));
        }
        C1086b.m7667a(getApplicationContext()).m7679a(C0732s.m4875a(), (Locale[]) arrayList.toArray(new Locale[0]));
    }

    /* JADX INFO: renamed from: aP */
    private void m3955aP() {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
            if (notificationManager.getNotificationChannel("onboarding") == null) {
                NotificationChannel notificationChannel = new NotificationChannel("onboarding", getString(R.string.channel_name_onboarding), 3);
                notificationChannel.setDescription(getString(R.string.channel_description_onboarding));
                notificationManager.createNotificationChannel(notificationChannel);
            }
            if (notificationManager.getNotificationChannel("language_pack") == null) {
                NotificationChannel notificationChannel2 = new NotificationChannel("language_pack", getString(R.string.channel_name_language_pack), 3);
                notificationChannel2.setDescription(getString(R.string.channel_description_language_pack));
                notificationManager.createNotificationChannel(notificationChannel2);
            }
        }
    }

    @UsedForTesting
    void loadSettings() {
        Locale currentSubtypeLocale = this.f3199J.getCurrentSubtypeLocale();
        EditorInfo currentInputEditorInfo = getCurrentInputEditorInfo();
        this.f3247h.loadSettings(getApplicationContext(), currentSubtypeLocale, new InputAttributes(currentInputEditorInfo, isFullscreenMode(), getPackageName(), currentSubtypeLocale));
        SettingsValues current = this.f3247h.getCurrent();
        AudioAndHapticFeedbackManager.getInstance().m4236a(current, this);
        if (!this.f3244b.m4188q()) {
            m3950a(currentSubtypeLocale);
        }
        C0871al.m5610b(current);
        IMEGesture iMEGesture = this.f3206Q;
        if (iMEGesture != null) {
            iMEGesture.m4674a(current);
        }
        C0927d c0927d = this.f3256q;
        if (c0927d != null) {
            c0927d.m6038a(current);
        }
        if (currentInputEditorInfo != null) {
            C0624a c0624aM3831b = C0624a.m3831b();
            if (current.mUsePersonalizedDicts) {
                c0624aM3831b.m3847a(this, currentInputEditorInfo);
            } else {
                c0624aM3831b.m3864i();
            }
            c0624aM3831b.m3851a(currentSubtypeLocale);
        }
        this.f3223af.m4571a(current.mUseContactsDict);
        if (m4148w()) {
            this.f3260u.m7007p();
        }
        C0732s.m4875a().setEmojiPredictionEnabled(current.f4047J);
    }

    @Override // com.blackberry.inputmethod.core.DictionaryFacilitator.b
    /* JADX INFO: renamed from: a */
    public void mo4067a(boolean z) {
        boolean z2;
        MainKeyboardView mainKeyboardView = this.f3198I.getMainKeyboardView();
        if (mainKeyboardView != null) {
            mainKeyboardView.setMainDictionaryAvailability(z);
        }
        if (z) {
            this.f3244b.m4180i();
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.f3244b.m4178g()) {
            this.f3244b.m4177f();
            z2 = true;
        }
        if (z2) {
            this.f3244b.m4168a(true, false);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m4112b() {
        this.f3252m.m4502h();
    }

    /* JADX INFO: renamed from: c */
    public boolean m4121c() {
        return this.f3245c.m5800e();
    }

    /* JADX INFO: renamed from: a */
    public void m4050a(int i) {
        this.f3244b.m4185n();
        this.f3252m.m4454a(this.f3247h.getCurrent(), i);
    }

    /* JADX INFO: renamed from: b */
    public void m4113b(int i) {
        this.f3244b.m4185n();
        this.f3252m.m4476b(this.f3247h.getCurrent(), i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: aQ */
    public void m3956aQ() {
        Set<Locale> setM4260i;
        Locale currentSubtypeLocale = this.f3199J.getCurrentSubtypeLocale();
        if (TextUtils.isEmpty(currentSubtypeLocale.toString())) {
            Log.e(f3189g, "System is reporting no current subtype.");
            currentSubtypeLocale = getResources().getConfiguration().locale;
            if (currentSubtypeLocale == null) {
                currentSubtypeLocale = Locale.getDefault();
            }
            setM4260i = null;
        } else {
            setM4260i = this.f3199J.m4260i();
        }
        this.f3219ab.m7719a(currentSubtypeLocale, setM4260i);
        if (this.mLanguageSwitchNotificationStripView != null) {
            this.mLanguageSwitchNotificationStripView.m4845a(this.f3219ab.m7717a(currentSubtypeLocale));
        }
        m3950a(currentSubtypeLocale);
        this.f3245c.m5798c();
        C0624a.m3831b().m3848a(getApplicationContext(), Lists.newArrayList(currentSubtypeLocale));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: aR */
    public void m3957aR() {
        this.f3249j.m4651a(this.f3199J.m4260i(), true, this);
    }

    @Override // com.blackberry.inputmethod.core.DictionaryFacilitator.b
    /* JADX INFO: renamed from: d */
    public void mo4122d() {
        this.f3244b.m4168a(true, false);
    }

    /* JADX INFO: renamed from: a */
    private void m3950a(Locale locale) {
        SettingsValues current = this.f3247h.getCurrent();
        if (!this.f3249j.m4648a(this, locale, current.mUseContactsDict, current.mUsePersonalizedDicts, false, this)) {
            this.f3249j.m4647a(true);
        }
        m3974b(current);
    }

    /* JADX INFO: renamed from: e */
    void m4125e() {
        SettingsValues current = this.f3247h.getCurrent();
        Locale locale = this.f3249j.getLocale();
        if (locale != null) {
            this.f3219ab.m7719a(locale, this.f3199J.m4260i());
            if (this.mLanguageSwitchNotificationStripView != null) {
                this.mLanguageSwitchNotificationStripView.m4845a(this.f3219ab.m7717a(locale));
            }
            this.f3249j.m4648a(this, locale, current.mUseContactsDict, current.mUsePersonalizedDicts, true, this);
            m3974b(current);
            this.f3245c.m5798c();
            C0624a.m3831b().m3848a(getApplicationContext(), Lists.newArrayList(locale));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public void m4011j(int i) {
        LanguageSwitchNotificationStripView languageSwitchNotificationStripView = this.mLanguageSwitchNotificationStripView;
        if (languageSwitchNotificationStripView != null) {
            languageSwitchNotificationStripView.m4845a(i);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m3974b(SettingsValues settingsValues) {
        if (settingsValues.mAutoCorrectionEnabledPerUserSettings) {
            this.f3252m.f3467c.m4272a(settingsValues.f4091aa);
            this.f3252m.f3467c.m4275b(!C0863ad.m5548c(this) ? 1 : 0);
        }
    }

    @Override // android.inputmethodservice.InputMethodService, android.inputmethodservice.AbstractInputMethodService, android.app.Service
    public void onDestroy() {
        m3958aS();
        C0624a.m3831b().m3863h();
        m4120c(false);
        this.f3249j.m4652b();
        super.onDestroy();
    }

    /* JADX INFO: renamed from: aS */
    private void m3958aS() {
        this.f3247h.m5049b((Settings.a) this);
        this.f3247h.m5048b();
        unregisterReceiver(this.f3241ax);
        unregisterReceiver(this.f3242ay);
        unregisterReceiver(this.f3243az);
        getContentResolver().unregisterContentObserver(this.f3230am);
        BroadcastReceiver broadcastReceiver = this.f3217aA;
        if (broadcastReceiver != null) {
            unregisterReceiver(broadcastReceiver);
        }
        this.f3251l.m5982h();
        this.f3219ab.m7720c();
        if (m4143r()) {
            this.mSuggestionStripView.m5314a((SuggestionStripView.InterfaceC0833a) null, (SuggestionStripView.InterfaceC0835c) null, (MainKeyboardView) null);
            this.mSuggestionStripView = null;
        }
        if (m4144s()) {
            this.mFlickSuggestionView.m5296a((FlickSuggestionView.InterfaceC0825a) null, (MainKeyboardView) null);
            this.mFlickSuggestionView = null;
        }
        if (m4146u()) {
            this.mCjkSuggestionStripView.m5264a((CJKSuggestionStripView.InterfaceC0822a) null, (CJKSuggestionStripView.InterfaceC0824c) null);
            this.mCjkSuggestionStripView = null;
        }
        if (m4145t()) {
            this.mCjkSuggestionsGridView.setListener(null);
            this.mCjkSuggestionsGridView = null;
        }
        if (m4147v()) {
            this.mControlModeNotificationStripView.setListener(null);
            this.mControlModeNotificationStripView = null;
        }
        if (m4148w()) {
            this.f3260u.m7002g();
            this.f3260u = null;
        }
        if (m4150y()) {
            this.f3261v.m6971b();
            this.f3261v = null;
        }
        if (m4149x()) {
            this.f3227aj.m7946o();
            this.f3227aj = null;
        }
        this.f3223af.m4567a();
        AutoFillIntegrator.m6424a();
        this.f3265z = null;
        this.f3225ah.m6069c();
        this.f3198I.m6792V();
        C0871al.m5607a();
        this.f3226ai.m6037b();
        if (m4151z()) {
            this.f3194E.m7565b();
            this.f3194E = null;
        }
        C1079a c1079a = this.f3193D;
        if (c1079a != null) {
            c1079a.m7550a();
            this.f3193D = null;
        }
        C0732s.m4876b();
    }

    @UsedForTesting
    public void recycle() {
        m3958aS();
        this.f3252m.m4472b();
        super.onDestroy();
    }

    /* JADX INFO: renamed from: aT */
    private boolean m3959aT() {
        InputConnection currentInputConnection;
        if (!getCurrentInputStarted() || (currentInputConnection = getCurrentInputConnection()) == null) {
            return false;
        }
        InputBinding currentInputBinding = getCurrentInputBinding();
        return currentInputBinding == null || currentInputBinding.getConnection() != currentInputConnection;
    }

    @Override // android.inputmethodservice.InputMethodService, android.inputmethodservice.AbstractInputMethodService, android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        m3992bo();
        m4075aC();
        this.f3244b.m4190s();
        SettingsValues current = this.f3247h.getCurrent();
        boolean hasHardwareKeyboard = Settings.readHasHardwareKeyboard(configuration);
        this.f3206Q.m4671a();
        if (current.mDisplayOrientation != configuration.orientation) {
            C0861ab.m5530b(f3189g, "orientation changed: newOrientation=" + configuration.orientation);
            C1081c c1081c = this.f3194E;
            if (c1081c != null) {
                c1081c.m7565b();
            }
            if (this.f3198I.m6839q() != null) {
                this.f3198I.m6839q().m7579b();
            }
            this.f3244b.m4191t();
            this.f3252m.m4453a(this.f3247h.getCurrent());
            this.f3251l.m5984i();
            m4033L();
        }
        if (current.mHasHardwareKeyboard && !hasHardwareKeyboard) {
            C0861ab.m5530b(f3189g, "keypad slider is closed");
            this.f3251l.m5984i();
        } else if (!current.mHasHardwareKeyboard && hasHardwareKeyboard) {
            C0861ab.m5530b(f3189g, "keypad slider is open");
            m4033L();
        }
        if (current.mHasHardwareKeyboard != hasHardwareKeyboard) {
            onKeyboardConfigurationChanged(hasHardwareKeyboard, configuration.orientation);
        }
        super.onConfigurationChanged(configuration);
    }

    @UsedForTesting
    void onKeyboardConfigurationChanged(boolean z, int i) {
        C0861ab.m5532c(f3189g, "Updating keyboard configuration settings");
        if (!z && i == 2 && !isInputViewShown() && m3959aT() && !this.f3214Y) {
            this.f3197H.getInputMethodManager().showSoftInputFromInputMethod(getWindow().getWindow().getAttributes().token, 0);
        }
        loadSettings();
        if (this.f3247h.getCurrent().mHasHardwareKeyboard) {
            m3964aY();
        }
        m4120c(false);
        if (m4148w()) {
            this.f3260u.m7001e();
        }
        DictionaryFacilitator dictionaryFacilitator = this.f3249j;
        if (dictionaryFacilitator != null) {
            dictionaryFacilitator.m4647a(false);
        }
        C0861ab.m5532c(f3189g, "Done updating keyboard configuration settings");
    }

    @Override // android.inputmethodservice.InputMethodService
    public View onCreateInputView() {
        int iM5030m = Settings.m5030m(PreferenceManager.getDefaultSharedPreferences(getApplicationContext()));
        boolean zM5033n = Settings.m5033n(PreferenceManager.getDefaultSharedPreferences(getApplicationContext()));
        if (iM5030m == 0 && !zM5033n) {
            if (((UserManager) getSystemService("user")).getSerialNumberForUser(Process.myUserHandle()) == 0) {
                OnboardingSnoozeReceiver.m7880a(getApplicationContext());
            }
        }
        return this.f3198I.onCreateInputView(this.f3203N);
    }

    @Override // android.inputmethodservice.InputMethodService
    public void setInputView(View view) {
        super.setInputView(view);
        Log.i(f3189g, "Call to setInputView with id:" + view.getId());
        this.f3253n = view;
        this.mDeleteAnimationView = (SwipeToDeleteAnimatorView) view.findViewById(R.id.delete_animation_view);
        this.mSuggestionStripView = (SuggestionStripView) view.findViewById(R.id.suggestion_strip_view);
        if (m4143r()) {
            this.mSuggestionStripView.m5314a(this, this.f3248i, this.f3198I.getMainKeyboardView());
            this.f3256q = new C0927d(this, this.mSuggestionStripView, this.f3198I.m6838p());
        }
        MainKeyboardView mainKeyboardView = this.f3198I.getMainKeyboardView();
        C1083e c1083eM6839q = this.f3198I.m6839q();
        if (mainKeyboardView != null) {
            mainKeyboardView.setSlideBoardViewManager(c1083eM6839q);
        }
        this.mCjkSuggestionStripView = (CJKSuggestionStripView) view.findViewById(R.id.cjk_suggestion_strip_view);
        if (m4146u()) {
            this.mCjkSuggestionStripView.m5264a(this, this.f3248i);
        }
        this.mCjkSuggestionsGridView = (CJKSuggestionGridView) view.findViewById(R.id.cjk_suggestions_grid_view);
        if (m4145t()) {
            this.mCjkSuggestionsGridView.setListener(this);
        }
        if (m4148w()) {
            this.f3260u.m6995a(view);
        }
        if (m4150y()) {
            this.f3261v.m6969a(view);
        }
        if (m4149x()) {
            this.f3227aj.m7941a(view);
        }
        this.mControlModeNotificationStripView = (ControlModeNotificationStripView) view.findViewById(R.id.control_mode_notification_strip_view);
        if (m4147v()) {
            this.mControlModeNotificationStripView.setListener(this);
        }
        this.mLanguageSwitchNotificationStripView = (LanguageSwitchNotificationStripView) view.findViewById(R.id.language_switch_notification_strip_view);
        m4058a(view);
        AuxBarView auxBarView = (AuxBarView) view.findViewById(R.id.accents_bar_view);
        if (auxBarView != null) {
            this.f3263x = new C0960a(this, this.f3252m, auxBarView, this.f3198I.m6811ad());
        }
        AuxBarView auxBarView2 = (AuxBarView) view.findViewById(R.id.diacritics_bar_view);
        if (auxBarView2 != null) {
            this.f3190A = new DiacriticsBar(this, this.f3252m, auxBarView2);
        }
        this.f3252m.setTextDecoratorUi(new TextDecoratorUi(this, view));
        this.f3264y = new C0951a(getApplicationContext(), this, view);
        m3968b(view);
        this.f3248i.m4770a();
    }

    /* JADX INFO: renamed from: a */
    public void m4058a(View view) {
        m4042U();
        if (C0863ad.m5546b(getApplicationContext()) || C0863ad.m5554i() || C0863ad.m5556k() || C0863ad.m5543a(this.f3210U) || C0863ad.m5555j() || m4043V()) {
            this.mFlickSuggestionView = (FlickSuggestionView) view.findViewById(R.id.flick_suggestion_view);
            if (m4144s()) {
                this.mFlickSuggestionView.m5296a(this, this.f3198I.getMainKeyboardView());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m3968b(View view) {
        EditorInfo currentInputEditorInfo;
        Log.i(f3189g, "Initializing AutoFillIntegrator");
        if (view == null) {
            return;
        }
        this.f3265z = AutoFillIntegrator.m6423a(getApplicationContext());
        this.f3265z.m6428a(this, view, this, this.f3248i, getWindow().getWindow().getAttributes().token);
        if (m3959aT() && (currentInputEditorInfo = getCurrentInputEditorInfo()) != null) {
            InputBinding currentInputBinding = getCurrentInputBinding();
            this.f3265z.m6429a(currentInputEditorInfo, currentInputBinding != null && C0688a.m4621a(currentInputBinding));
        }
        if (this.f3198I.m6838p() != null) {
            if (this.f3198I.m6838p().m7036a().get(-37) == null || AutoFillIntegrator.m6427u()) {
                this.f3198I.m6838p().m7041a(this.f3265z.m6445q());
            }
        }
    }

    @Override // android.inputmethodservice.InputMethodService
    public void setExtractView(View view) {
        TextView textView;
        TextView textView2 = this.f3262w;
        super.setExtractView(view);
        if (view != null) {
            View viewFindViewById = view.findViewById(android.R.id.inputExtractEditText);
            if (viewFindViewById instanceof TextView) {
                textView = (TextView) viewFindViewById;
            } else {
                textView = null;
            }
        } else {
            textView = null;
        }
        if (textView2 == textView) {
            return;
        }
        if (textView2 != null) {
            textView2.getViewTreeObserver().removeOnPreDrawListener(this.f3231an);
        }
        this.f3262w = textView;
        TextView textView3 = this.f3262w;
        if (textView3 != null) {
            textView3.getViewTreeObserver().addOnPreDrawListener(this.f3231an);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: aU */
    public void m3960aU() {
        TextView textView;
        if (!isFullscreenMode() || (textView = this.f3262w) == null) {
            return;
        }
        this.f3252m.onUpdateCursorAnchorInfo(CursorAnchorInfoCompatWrapper.fromObject(CursorAnchorInfoUtils.getCursorAnchorInfo(textView)));
    }

    /* JADX INFO: renamed from: f */
    public void m4127f() {
        List<InputMethodSubtype> listM4860a;
        boolean z;
        SubtypeSwitcher subtypeSwitcher = SubtypeSwitcher.getInstance();
        if (!subtypeSwitcher.m4252b() || (listM4860a = QuickSubtypeSwitchHandler.getEnabledInputMethodSubtypeList()) == null || listM4860a.size() <= 0) {
            return;
        }
        Locale currentSubtypeLocale = subtypeSwitcher.getCurrentSubtypeLocale();
        Set<Locale> setM4260i = subtypeSwitcher.m4260i();
        Iterator<InputMethodSubtype> it = listM4860a.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            InputMethodSubtype next = it.next();
            Locale subtypeLocale = SubtypeLocaleUtils.getSubtypeLocale(next);
            Set<Locale> setM5634h = SubtypeLocaleUtils.getAdditionalLocalesFromSubtype(next);
            if (currentSubtypeLocale.equals(subtypeLocale) && ((setM4260i != null && setM4260i.equals(setM5634h)) || (setM4260i == null && setM5634h == null))) {
                z = true;
                break;
            }
        }
        if (z) {
            return;
        }
        onCurrentInputMethodSubtypeChanged(listM4860a.get(0));
    }

    /* JADX INFO: renamed from: aV */
    private void m3961aV() {
        if (AutoFillIntegrator.m6427u()) {
            m3968b(this.f3253n);
        }
    }

    @Override // android.inputmethodservice.InputMethodService, android.inputmethodservice.AbstractInputMethodService
    public AbstractInputMethodService.AbstractInputMethodImpl onCreateInputMethodInterface() {
        this.f3229al = super.onCreateInputMethodInterface();
        return this.f3229al;
    }

    @Override // android.inputmethodservice.InputMethodService
    public void onStartInput(EditorInfo editorInfo, boolean z) {
        C0861ab.m5532c(f3189g, "onStartInput(): restarting=" + z);
        m4127f();
        m3961aV();
        this.f3244b.m4162a(editorInfo, z);
        this.f3211V = m3959aT();
        String str = editorInfo == null ? null : editorInfo.packageName;
        boolean z2 = false;
        if (!this.f3211V || str == null || !str.equals(this.f3210U)) {
            m4120c(false);
        }
        this.f3210U = str;
        this.f3251l.m5984i();
        m4045X();
        if (str != null && (str.equals("com.blackberry.help") || str.equals("com.blackberry.retaildemo"))) {
            z2 = true;
        }
        this.f3221ad = Boolean.valueOf(z2);
        this.f3222ae.m6158a(editorInfo, z, this.f3199J.m4261j());
        if (C0860aa.m5516e() && str != null && str.toLowerCase(Locale.ROOT).startsWith("com.skmc.okcashbag")) {
            if (!((editorInfo.imeOptions & 134217728) == 0 && (editorInfo.imeOptions & 5) == 0) && C0863ad.m5546b(this)) {
                this.f3229al.showSoftInput(1, null);
            }
        }
    }

    @Override // android.inputmethodservice.InputMethodService
    public void onStartInputView(EditorInfo editorInfo, boolean z) {
        C0861ab.m5532c(f3189g, "onStartInputView()");
        this.f3244b.m4171b(editorInfo, z);
    }

    @Override // android.inputmethodservice.InputMethodService
    public void onFinishInputView(boolean z) {
        C0861ab.m5532c(f3189g, "onFinishInputView(), finishingInput=" + z);
        this.f3244b.m4166a(z);
        C1116t c1116tM7836j = this.f3220ac.m7836j(this);
        if (c1116tM7836j != null) {
            c1116tM7836j.m7907b();
        }
        C1102j c1102jM7833g = this.f3220ac.m7833g(this);
        if (c1102jM7833g != null) {
            c1102jM7833g.m7780b();
        }
        C1100h c1100hM7835i = this.f3220ac.m7835i(this);
        if (c1100hM7835i != null) {
            c1100hM7835i.m7770b(this);
        }
        C1112p c1112pM7838l = this.f3220ac.m7838l(this);
        if (c1112pM7838l != null) {
            c1112pM7838l.m7891b();
        }
        C1113q c1113qM7839m = this.f3220ac.m7839m(this);
        if (c1113qM7839m != null) {
            c1113qM7839m.m7895b();
        }
        C1115s c1115sM7841o = this.f3220ac.m7841o(this);
        if (c1115sM7841o != null) {
            c1115sM7841o.m7904b();
        }
        m4075aC();
    }

    @Override // android.inputmethodservice.InputMethodService
    public void onFinishInput() {
        C0861ab.m5532c(f3189g, "onFinishInput()");
        this.f3244b.m4192u();
        this.f3251l.m5984i();
        this.f3211V = false;
        this.f3222ae.m6170c();
    }

    @Override // android.inputmethodservice.InputMethodService
    public void onCurrentInputMethodSubtypeChanged(InputMethodSubtype inputMethodSubtype) {
        this.f3199J.onSubtypeChanged(inputMethodSubtype);
        m3942a(inputMethodSubtype);
        if (!SubtypeLocaleUtils.m5635i(this.f3197H.m5893f()) && this.f3198I.m6838p() != null && !this.f3198I.m6838p().m7049f()) {
            this.f3198I.mo6847y();
        }
        this.f3252m.m4478b(SubtypeLocaleUtils.m5632g(inputMethodSubtype), this.f3247h.getCurrent());
        loadKeyboard();
        this.f3197H.m5891d(inputMethodSubtype);
        if (m4145t()) {
            this.mCjkSuggestionsGridView.m5254a(false);
        }
        if (m4146u()) {
            this.mCjkSuggestionStripView.m5269c();
        }
        MainKeyboardView mainKeyboardView = this.f3198I.getMainKeyboardView();
        SettingsValues current = this.f3247h.getCurrent();
        if (mainKeyboardView != null) {
            mainKeyboardView.setVkbGestureHandlingEnabledByUser(current.m5185g());
            mainKeyboardView.setCkbGestureHandlingEnabledByUser(current.m5187h());
        }
        this.f3222ae.m6159a(inputMethodSubtype);
        C1079a c1079a = this.f3193D;
        if (c1079a != null) {
            c1079a.m7551a(inputMethodSubtype);
        }
        if (m4151z()) {
            this.f3194E.m7562a();
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m3951a(EditorInfo editorInfo, boolean z) {
        return (z && this.f3247h.getCurrent().isSameInputType(editorInfo)) ? false : true;
    }

    /* JADX INFO: renamed from: aW */
    private boolean m3962aW() {
        InputBinding currentInputBinding = getCurrentInputBinding();
        SharedPreferences sharedPreferences = getSharedPreferences("savestate", 0);
        if (currentInputBinding != null) {
            boolean zM4621a = C0688a.m4621a(currentInputBinding);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putBoolean("isManaged", zM4621a);
            editorEdit.apply();
            return zM4621a;
        }
        return sharedPreferences.getBoolean("isManaged", false);
    }

    @Override // android.inputmethodservice.InputMethodService
    public void onBindInput() {
        boolean zM3962aW = m3962aW();
        NuanceSDK nuanceSDKM4875a = C0732s.m4875a();
        if (nuanceSDKM4875a.isManaged() != zM3962aW) {
            C0861ab.m5532c(f3189g, "connected application profile is changed to: " + zM3962aW);
            nuanceSDKM4875a.setIsManaged(zM3962aW && this.f3225ah.m6066a());
            nuanceSDKM4875a.loadDLMFromFile();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m3969b(EditorInfo editorInfo, boolean z) {
        C0861ab.m5530b(f3189g, "onStartInputInternal(): restarting=" + z);
        super.onStartInput(editorInfo, z);
        boolean zM3962aW = m3962aW();
        AutoFillIntegrator autoFillIntegrator = this.f3265z;
        if (autoFillIntegrator != null && autoFillIntegrator.m6444p() && m3959aT()) {
            if (m4144s()) {
                this.mFlickSuggestionView.m5293a();
            }
            this.f3265z.m6429a(editorInfo, zM3962aW);
        }
        if (m4150y()) {
            this.f3261v.m6970a(zM3962aW);
        }
        if (m3951a(editorInfo, z)) {
            this.f3213X = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m3997c(EditorInfo editorInfo, boolean z) {
        C0861ab.m5530b(f3189g, "onStartInputViewInternal(): restarting=" + z);
        boolean z2 = false;
        this.f3213X = false;
        super.onStartInputView(editorInfo, z);
        this.f3197H.m5895h();
        KeyboardSwitcher keyboardSwitcher = this.f3198I;
        keyboardSwitcher.m6828f();
        MainKeyboardView mainKeyboardView = keyboardSwitcher.getMainKeyboardView();
        SettingsValues current = this.f3247h.getCurrent();
        if (editorInfo == null) {
            Log.e(f3189g, "Null EditorInfo in onStartInputView()");
            return;
        }
        C0861ab.m5532c(f3189g, "Starting input. Cursor position = " + editorInfo.initialSelStart + "," + editorInfo.initialSelEnd);
        if (InputAttributes.inPrivateImeOptions(null, "nm", editorInfo)) {
            C0861ab.m5533d(f3189g, "Deprecated private IME option specified: " + editorInfo.privateImeOptions);
            C0861ab.m5533d(f3189g, "Use " + getPackageName() + ".noMicrophoneKey instead");
        }
        if (InputAttributes.inPrivateImeOptions(getPackageName(), "forceAscii", editorInfo)) {
            C0861ab.m5533d(f3189g, "Deprecated private IME option specified: " + editorInfo.privateImeOptions);
            C0861ab.m5533d(f3189g, "Use EditorInfo.IME_FLAG_FORCE_ASCII flag instead");
        }
        if (mainKeyboardView == null) {
            return;
        }
        mainKeyboardView.setGestureDetector(this.f3207R);
        if (Build.VERSION.SDK_INT >= 24) {
            if (this.f3199J.m4251a(this, Resources.getSystem().getConfiguration().getLocales())) {
                m4117b(EnumC0690f.INTERNAL);
            }
        }
        AccessibilityUtils accessibilityUtils = AccessibilityUtils.getInstance();
        if (accessibilityUtils.m3756c()) {
            accessibilityUtils.onStartInputViewInternal(mainKeyboardView, editorInfo, z);
        }
        boolean zM3951a = m3951a(editorInfo, z);
        if (zM3951a) {
            this.f3212W = true;
            this.f3214Y = false;
            this.f3199J.m4254c();
        }
        updateFullscreenMode();
        Suggest suggest = this.f3252m.f3467c;
        if (!current.mHasHardwareKeyboard || C0863ad.m5546b(this)) {
            this.f3252m.m4465a(this.f3199J.m4264m(), current);
            Locale currentSubtypeLocale = this.f3199J.getCurrentSubtypeLocale();
            if (currentSubtypeLocale != null && !currentSubtypeLocale.equals(suggest.getLocale())) {
                m3956aQ();
            }
            this.f3252m.m4503i();
            this.f3223af.m4568a(editorInfo);
            if (!this.f3252m.f3472h.resetCachesUponCursorMoveAndReturnSuccess(editorInfo.initialSelStart, editorInfo.initialSelEnd, true)) {
                this.f3244b.m4167a(zM3951a, 5);
                z2 = true;
            } else {
                this.f3252m.f3472h.m5852p();
                this.f3244b.m4168a(true, true);
            }
        }
        loadSettings();
        SettingsValues current2 = this.f3247h.getCurrent();
        if (zM3951a) {
            mainKeyboardView.m6336v();
            m3974b(current2);
            keyboardSwitcher.m6805a(editorInfo, m4131h(), m4133i());
            loadSettings();
            current2 = this.f3247h.getCurrent();
            if (z2) {
                keyboardSwitcher.m6799a(editorInfo.inputType);
            }
            if (current2.f4041D.f3635d) {
                this.f3219ab.m7718a(this);
            }
        } else if (z) {
            this.f3248i.m4781d();
            keyboardSwitcher.m6800a(m4131h(), m4133i());
            m4034M();
        }
        this.f3228ak = true;
        this.f3244b.m4185n();
        mainKeyboardView.setMainDictionaryAvailability(this.f3249j.m4654d());
        mainKeyboardView.setKeyPreviewPopupEnabled(current2.f4149j, current2.f4044G);
        mainKeyboardView.setSlidingKeyInputPreviewEnabled(current2.mSlidingKeyInputPreview);
        mainKeyboardView.setVkbGestureHandlingEnabledByUser(current2.m5185g());
        mainKeyboardView.setCkbGestureHandlingEnabledByUser(current2.m5187h());
        C0624a.m3831b().m3847a(this, editorInfo);
        m4057a(getApplicationContext());
        this.f3226ai.m6036a();
        this.f3248i.m4775b();
        if (m4042U() && mainKeyboardView.getKeyboard() != null && mainKeyboardView.getKeyboard().m6599a()) {
            keyboardSwitcher.m6839q().m7581d();
        } else {
            keyboardSwitcher.m6839q().m7580c();
        }
    }

    @Override // android.inputmethodservice.InputMethodService
    public void onWindowHidden() {
        C0861ab.m5530b(f3189g, "onWindowHidden()");
        super.onWindowHidden();
        MainKeyboardView mainKeyboardView = this.f3198I.getMainKeyboardView();
        if (mainKeyboardView != null) {
            mainKeyboardView.m6336v();
        }
        m4120c(false);
        if (m4148w()) {
            this.f3260u.m7003j();
        }
        if (m4150y()) {
            this.f3261v.m6968a();
        }
        this.f3251l.m5984i();
        this.f3226ai.m6037b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: aX */
    public void m3963aX() {
        C1099g c1099gM7844r;
        C0861ab.m5530b(f3189g, "onFinishInputInternal()");
        this.f3252m.f3472h.m5840e();
        super.onFinishInput();
        MainKeyboardView mainKeyboardView = this.f3198I.getMainKeyboardView();
        if (mainKeyboardView != null) {
            if (m4042U() && mainKeyboardView.getKeyboard() != null && mainKeyboardView.getKeyboard().m6599a() && this.f3198I.m6839q().m7582e()) {
                this.f3198I.m6839q().m7580c();
            }
            mainKeyboardView.m6336v();
        }
        C1105m c1105m = this.f3220ac;
        if (c1105m != null && (c1099gM7844r = c1105m.m7844r(this)) != null) {
            c1099gM7844r.m7763a();
        }
        this.f3212W = false;
        this.f3214Y = false;
        this.f3252m.m4504j();
        this.f3196G.m5901a();
        this.f3195F = null;
        AutoFillIntegrator autoFillIntegrator = this.f3265z;
        if (autoFillIntegrator != null) {
            autoFillIntegrator.m6431c();
        }
        CJKSuggestionGridView cJKSuggestionGridView = this.mCjkSuggestionsGridView;
        if (cJKSuggestionGridView != null) {
            cJKSuggestionGridView.m5254a(false);
        }
        CJKSuggestionStripView cJKSuggestionStripView = this.mCjkSuggestionStripView;
        if (cJKSuggestionStripView != null) {
            cJKSuggestionStripView.m5269c();
        }
        this.f3226ai.m6037b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m4003e(boolean z) {
        C0861ab.m5530b(f3189g, "onFinishInputViewInternal(): finishingInput=" + z);
        super.onFinishInputView(z);
        m3964aY();
        this.f3248i.m4778c();
    }

    /* JADX INFO: renamed from: aY */
    private void m3964aY() {
        this.f3198I.m6791U();
        this.f3244b.m4185n();
        this.f3252m.m4444a();
    }

    @Override // android.inputmethodservice.InputMethodService
    public void onUpdateSelection(int i, int i2, int i3, int i4, int i5, int i6) {
        C1098f c1098fM7831e;
        super.onUpdateSelection(i, i2, i3, i4, i5, i6);
        SettingsValues current = this.f3247h.getCurrent();
        boolean zOnUpdateSelection = this.f3252m.onUpdateSelection(i, i2, i3, i4, current);
        boolean z = current.mHasHardwareKeyboard;
        if (zOnUpdateSelection) {
            m4034M();
        }
        if (isInputViewShown() && (c1098fM7831e = this.f3220ac.m7831e(this)) != null) {
            c1098fM7831e.m7755a(this, i5, i6);
        }
        if (this.f3251l.m5988m()) {
            this.f3251l.m5978a(0, true);
        }
        if (this.f3198I.m6795Y() || this.f3198I.m6808aa()) {
            this.f3198I.m6783M();
            this.f3198I.m6802a(-21, true, m4131h(), m4133i());
        }
        if (zOnUpdateSelection) {
            this.f3245c.m5795a();
            this.f3246d.m4312b();
        }
        if (i3 != i4 && !m4095aj()) {
            m4120c(false);
        }
        if (m4148w()) {
            this.f3260u.m6994a(i3, i4);
        }
    }

    @Override // android.inputmethodservice.InputMethodService
    public void onUpdateCursorAnchorInfo(CursorAnchorInfo cursorAnchorInfo) {
        if (cursorAnchorInfo != null && m4104as()) {
            if (cursorAnchorInfo.getSelectionStart() != cursorAnchorInfo.getSelectionEnd()) {
                if (!m4095aj()) {
                    m4120c(false);
                } else {
                    this.f3196G.m5901a();
                }
            } else if (!m4095aj()) {
                if (this.f3196G.m5904b()) {
                    this.f3196G.m5902a(cursorAnchorInfo);
                } else {
                    this.f3196G.m5903a(cursorAnchorInfo, (ViewGroup) this.f3253n);
                }
            }
        }
        this.f3195F = cursorAnchorInfo;
        if (isFullscreenMode()) {
            return;
        }
        this.f3252m.onUpdateCursorAnchorInfo(CursorAnchorInfoCompatWrapper.fromObject(cursorAnchorInfo));
        this.f3220ac.m7825a(cursorAnchorInfo);
    }

    @Override // android.inputmethodservice.InputMethodService
    public void onViewClicked(boolean z) {
        C0861ab.m5530b(f3189g, "onViewClicked, focusChanged=" + z);
        super.onViewClicked(z);
        m4120c(false);
        m3965aZ();
    }

    /* JADX INFO: renamed from: aZ */
    private void m3965aZ() {
        C1011i c1011iM6838p = KeyboardSwitcher.getInstance().m6838p();
        if (c1011iM6838p != null) {
            c1011iM6838p.m7037a(this.f3265z.mo6439k() ? -37 : -11);
            c1011iM6838p.m7053j();
        }
    }

    @Override // android.inputmethodservice.InputMethodService
    public void onExtractedTextClicked() {
        if (this.f3247h.getCurrent().f4163x) {
            return;
        }
        super.onExtractedTextClicked();
    }

    @Override // android.inputmethodservice.InputMethodService
    public void onExtractedCursorMovement(int i, int i2) {
        if (this.f3247h.getCurrent().f4163x) {
            return;
        }
        super.onExtractedCursorMovement(i, i2);
    }

    @Override // android.inputmethodservice.InputMethodService
    public void showWindow(boolean z) {
        C0861ab.m5530b(f3189g, "showWindow(): showInput=" + z);
        super.showWindow(z);
    }

    @Override // android.inputmethodservice.InputMethodService
    public void hideWindow() {
        C1099g c1099gM7844r;
        C0861ab.m5530b(f3189g, "hideWindow()");
        this.f3198I.m6829g();
        C0863ad.m5545b(false);
        C1105m c1105m = this.f3220ac;
        if (c1105m != null && (c1099gM7844r = c1105m.m7844r(this)) != null) {
            c1099gM7844r.m7763a();
        }
        if (m3978ba()) {
            this.f3202M.dismiss();
            this.f3202M = null;
        }
        super.hideWindow();
    }

    @Override // android.inputmethodservice.InputMethodService
    public void onDisplayCompletions(CompletionInfo[] completionInfoArr) {
        if (this.f3247h.getCurrent().m5171a()) {
            this.f3244b.m4185n();
            if (completionInfoArr == null) {
                this.f3244b.m4168a(true, false);
            } else {
                m3972b(new SuggestedWords(SuggestedWords.getFromApplicationSpecifiedCompletions(completionInfoArr), null, false, false, false, 4));
            }
        }
    }

    @Override // android.inputmethodservice.InputMethodService
    public void onComputeInsets(InputMethodService.Insets insets) {
        C1099g c1099gM7844r;
        int i = insets.visibleTopInsets;
        super.onComputeInsets(insets);
        SettingsValues current = this.f3247h.getCurrent();
        View visibleKeyboardView = this.f3198I.getVisibleKeyboardView();
        if (visibleKeyboardView == null || !m4143r()) {
            if (visibleKeyboardView == null) {
                C0861ab.m5530b(f3189g, "onComputeInsets: preempting. no keyboard view");
                return;
            } else {
                C0861ab.m5530b(f3189g, "onComputeInsets: preempting. no suggestion strip view");
                return;
            }
        }
        int height = this.f3253n.getHeight();
        if (current.mHasHardwareKeyboard && visibleKeyboardView.getVisibility() == 8) {
            insets.touchableInsets = height;
            insets.visibleTopInsets = height;
            return;
        }
        int height2 = (this.f3198I.m6786P() || this.mSuggestionStripView.getVisibility() != 0) ? 0 : this.mSuggestionStripView.getHeight();
        C0960a c0960a = this.f3263x;
        int iM6573b = c0960a != null ? c0960a.m6573b() : 0;
        DiacriticsBar diacriticsBar = this.f3190A;
        int iM6579b = diacriticsBar != null ? diacriticsBar.m6579b() : 0;
        C0951a c0951a = this.f3264y;
        int iM6414a = c0951a != null ? c0951a.m6414a() : 0;
        C1011i c1011iM6838p = this.f3198I.m6838p();
        int iM7043b = (c1011iM6838p == null || this.mSuggestionStripView.getVisibility() == 0) ? 0 : c1011iM6838p.m7043b();
        int iM7045c = c1011iM6838p != null ? c1011iM6838p.m7045c() : 0;
        ControlModeNotificationStripView controlModeNotificationStripView = this.mControlModeNotificationStripView;
        int viewHeight = controlModeNotificationStripView != null ? controlModeNotificationStripView.getViewHeight() : 0;
        AutoFillIntegrator autoFillIntegrator = this.f3265z;
        int iM6446r = autoFillIntegrator != null ? autoFillIntegrator.m6446r() : 0;
        int height3 = (this.f3198I.m6786P() || this.mCjkSuggestionStripView.getVisibility() != 0) ? 0 : this.mCjkSuggestionStripView.getHeight();
        this.mCjkSuggestionsGridView.setVisibleHeight(visibleKeyboardView.getHeight());
        int viewHeight2 = visibleKeyboardView.getHeight() > 0 ? 0 : this.mCjkSuggestionsGridView.getViewHeight();
        LanguageSwitchNotificationStripView languageSwitchNotificationStripView = this.mLanguageSwitchNotificationStripView;
        int height4 = ((((((((((((height - visibleKeyboardView.getHeight()) - height2) - iM6573b) - iM6579b) - iM6414a) - viewHeight) - iM6446r) - height3) - viewHeight2) - (languageSwitchNotificationStripView != null ? languageSwitchNotificationStripView.getViewHeight() : 0)) - iM7043b) - iM7045c) - (visibleKeyboardView.getHeight() > 0 ? 0 : this.f3261v.m6976m());
        this.mSuggestionStripView.setMoreSuggestionsHeight(height4);
        if (visibleKeyboardView.isShown()) {
            int i2 = this.f3198I.m6788R() ? 0 : height4;
            UnifiedInputMenu unifiedInputMenuM6837o = this.f3198I.m6837o();
            insets.touchableInsets = 3;
            insets.touchableRegion.set(0, i2, visibleKeyboardView.getWidth(), height + 100);
            insets.touchableRegion.op(unifiedInputMenuM6837o.m7534d(), Region.Op.UNION);
        }
        insets.contentTopInsets = height4;
        insets.visibleTopInsets = height4;
        if (i != height4) {
            m4027F();
        }
        int height5 = visibleKeyboardView.getHeight() + iM7043b + height2 + iM7045c + iM6446r;
        C1105m c1105m = this.f3220ac;
        if (c1105m == null || (c1099gM7844r = c1105m.m7844r(this)) == null) {
            return;
        }
        if (!c1099gM7844r.m7766b()) {
            c1099gM7844r.m7765a(this, height5);
            return;
        }
        if (c1099gM7844r.m7766b() && height5 != 0) {
            c1099gM7844r.m7764a(height5, true);
        } else if (c1099gM7844r.m7766b() && height5 == 0) {
            c1099gM7844r.m7763a();
        }
    }

    /* JADX INFO: renamed from: g */
    public void m4129g() {
        this.f3201L = true;
        showWindow(true);
        this.f3201L = false;
    }

    @Override // android.inputmethodservice.InputMethodService
    public boolean onEvaluateFullscreenMode() {
        if (this.f3247h.getCurrent().mHasHardwareKeyboard) {
            return false;
        }
        boolean zM5010d = Settings.m5010d(getResources());
        if (!super.onEvaluateFullscreenMode() || !zM5010d) {
            return false;
        }
        EditorInfo currentInputEditorInfo = getCurrentInputEditorInfo();
        return currentInputEditorInfo == null || (currentInputEditorInfo.imeOptions & 268435456) == 0;
    }

    @Override // android.inputmethodservice.InputMethodService
    public void updateFullscreenMode() {
        Window window = getWindow().getWindow();
        ViewLayoutUtils.updateLayoutHeightOf(window, -1);
        if (this.f3253n != null) {
            int i = isFullscreenMode() ? -2 : -1;
            View viewFindViewById = window.findViewById(android.R.id.inputArea);
            ViewLayoutUtils.m5665a(viewFindViewById, i);
            ViewLayoutUtils.m5668b(viewFindViewById, 80);
            ViewLayoutUtils.m5665a(this.f3253n, i);
        }
        super.updateFullscreenMode();
        this.f3252m.m4487c(isFullscreenMode());
    }

    /* JADX INFO: renamed from: h */
    public int m4131h() {
        return this.f3252m.getCurrentAutoCapsState(this.f3247h.getCurrent());
    }

    /* JADX INFO: renamed from: i */
    public int m4133i() {
        return this.f3252m.getCurrentRecapitalizeState();
    }

    /* JADX INFO: renamed from: j */
    public Locale m4135j() {
        return this.f3199J.getCurrentSubtypeLocale();
    }

    /* JADX INFO: renamed from: a */
    public int[] m4072a(int[] iArr) {
        Keyboard keyboardM6834l = this.f3198I.m6834l();
        if (keyboardM6834l == null) {
            return C0887g.m5689a(iArr.length, -1, -1);
        }
        return keyboardM6834l.getCoordinates(iArr);
    }

    @Override // com.blackberry.inputmethod.core.suggestions.SuggestionStripView.InterfaceC0833a
    /* JADX INFO: renamed from: a */
    public void mo4064a(String str) {
        Intent intentM5787a = IntentUtils.m5787a(str, this.f3249j.getLocale());
        if (intentM5787a == null) {
            return;
        }
        try {
            startActivity(intentM5787a);
        } catch (ActivityNotFoundException e) {
            C0861ab.m5531b(f3189g, e, "addWordToUserDictionary() failed to start dialog activity: ");
        }
        this.f3252m.m4505k();
    }

    @Override // com.blackberry.inputmethod.core.suggestions.SuggestionStripView.InterfaceC0833a
    /* JADX INFO: renamed from: k */
    public void mo4136k() {
        m3941a(new ImportantNoticeDialog(this, this));
    }

    @Override // com.blackberry.inputmethod.core.ImportantNoticeDialog.ImportantNoticeDialogListener
    /* JADX INFO: renamed from: c */
    public void mo4118c(int i) {
        m4037P();
    }

    @Override // com.blackberry.inputmethod.core.ImportantNoticeDialog.ImportantNoticeDialogListener
    /* JADX INFO: renamed from: d */
    public void mo4123d(int i) {
        mo4032K();
    }

    /* JADX INFO: renamed from: l */
    public void m4137l() {
        if (m3978ba()) {
            return;
        }
        m3986bi();
    }

    @Override // com.blackberry.inputmethod.keyboard.KeyboardActionListener
    /* JADX INFO: renamed from: e */
    public boolean onCustomRequest(int i) {
        if (!m3978ba() && i == 1) {
            return m4071a(EnumC0690f.SOFTWARE);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public boolean m4071a(EnumC0690f enumC0690f) {
        if (!this.f3197H.m5889c(false) || !this.f3247h.getCurrent().f4050M) {
            return false;
        }
        if (C0863ad.m5541a(this)) {
            C1101i c1101iM7837k = this.f3220ac.m7837k(this);
            if (c1101iM7837k != null) {
                c1101iM7837k.m7774b(this);
            }
        } else {
            C1114r c1114rM7842p = this.f3220ac.m7842p(this);
            if (c1114rM7842p != null) {
                c1114rM7842p.m7898a(this, m4041T());
            }
        }
        return this.f3224ag.m4861a(this, getWindow().getWindow().getAttributes().token, enumC0690f);
    }

    /* JADX INFO: renamed from: ba */
    private boolean m3978ba() {
        AlertDialog alertDialog = this.f3202M;
        return alertDialog != null && alertDialog.isShowing();
    }

    /* JADX INFO: renamed from: b */
    public boolean m4117b(EnumC0690f enumC0690f) {
        if (!RichInputMethodManager.m5870b()) {
            RichInputMethodManager.init(getApplicationContext());
        }
        SubtypeSwitcher subtypeSwitcher = SubtypeSwitcher.getInstance();
        InputMethodSubtype inputMethodSubtypeM4156b = this.f3200K.m4156b();
        if (inputMethodSubtypeM4156b == null) {
            inputMethodSubtypeM4156b = subtypeSwitcher.m4261j();
        }
        if (!f3188e && getWindow().getWindow() == null) {
            throw new AssertionError();
        }
        IBinder iBinder = getWindow().getWindow().getAttributes().token;
        if (iBinder == null) {
            Log.e(f3189g, "Token is null. Bailing...");
            return false;
        }
        this.f3200K.m4155a(iBinder, this.f3197H);
        InputMethodSubtype inputMethodSubtypeM4261j = subtypeSwitcher.m4261j();
        if (inputMethodSubtypeM4156b == null || inputMethodSubtypeM4261j == null) {
            return true;
        }
        this.f3222ae.m6160a(inputMethodSubtypeM4261j, inputMethodSubtypeM4156b, enumC0690f);
        return true;
    }

    @Override // com.blackberry.inputmethod.keyboard.KeyboardActionListener
    /* JADX INFO: renamed from: a */
    public void mo4052a(int i, int i2, int i3, long j, boolean z) {
        this.f3206Q.m4672a(j);
        MainKeyboardView mainKeyboardView = this.f3198I.getMainKeyboardView();
        int iM6300a = mainKeyboardView.m6300a(i2);
        int iM6313c = mainKeyboardView.m6313c(i3);
        int code = i;
        switch (i) {
            case -37:
                AutoFillIntegrator autoFillIntegrator = this.f3265z;
                if (autoFillIntegrator != null && autoFillIntegrator.m6444p()) {
                    this.f3265z.m6432d();
                }
                break;
            case -29:
                C0678e.m4539a().m4547b((InputMethodService) this);
                break;
            case -27:
            case -7:
                if (this.f3227aj != null && m4082aJ()) {
                    this.f3227aj.mo6437i();
                } else {
                    C0678e.m4539a().m4546a((InputMethodService) this);
                }
                break;
            case -1:
                Keyboard keyboardM6834l = this.f3198I.m6834l();
                if (keyboardM6834l == null || !keyboardM6834l.mId.m6709a()) {
                    code = -13;
                }
                break;
            default:
                break;
        }
        if ((!this.f3234aq && !this.f3233ap) || (i < 0 && i != -5)) {
            InterfaceC0915b.a aVarM4309a = this.f3246d.m4309a(code);
            C0914a c0914a;
            if (aVarM4309a != null && aVarM4309a.m5934a()) {
                c0914a = m3939a(aVarM4309a.f4634a, iM6300a, iM6313c, j, aVarM4309a.m5934a(), aVarM4309a.m5935b());
            } else {
                c0914a = m3967b(code, iM6300a, iM6313c, j, z);
            }
            this.f3246d.m4311a(c0914a);
            m3949a(this.f3252m.m4442a(this.f3247h.getCurrent(), c0914a, this.f3198I, EnumC0690f.SOFTWARE, this.f3198I.m6810ac(), this.f3244b), true);
            this.f3198I.onCodeInput(code, m4131h(), m4133i());
            this.f3222ae.m6167b().m6110a(c0914a, mainKeyboardView.getSlideBoardState());
            if (i == -23) {
                this.f3222ae.m6167b().m6136i(EnumC0690f.SOFTWARE);
            }
        }
        if (!m4093ah() && i == -5) {
            C1107o c1107oM7840n = C1105m.m7822a().m7840n(this);
            if (c1107oM7840n != null) {
                c1107oM7840n.m7864a(this, m4041T());
            }
        }
        if (Constants.m4375b(code)) {
            m3984bg();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m4054a(int i, int i2, boolean z) {
        m3949a(this.f3252m.m4442a(this.f3247h.getCurrent(), C0914a.m5911a(i, i2, null, z, -1L), this.f3251l, EnumC0690f.UNKNOWN, this.f3198I.m6810ac(), this.f3244b), true);
    }

    /* JADX INFO: renamed from: b */
    public static C0914a m3967b(int i, int i2, int i3, long j, boolean z) {
        int i4;
        int i5;
        if (i <= 0) {
            i4 = i;
            i5 = -1;
        } else {
            i4 = 0;
            i5 = i;
        }
        return C0914a.m5906a(i5, i4, i2, i3, j, z);
    }

    /* JADX INFO: renamed from: a */
    public static C0914a m3939a(int i, int i2, int i3, long j, boolean z, boolean z2) {
        int i4;
        int i5;
        if (i <= 0) {
            i4 = i;
            i5 = -1;
        } else {
            i4 = 0;
            i5 = i;
        }
        return C0914a.m5907a(i5, i4, i2, i3, j, z, z2);
    }

    @Override // com.blackberry.inputmethod.keyboard.KeyboardActionListener
    /* JADX INFO: renamed from: a */
    public void mo4065a(String str, long j) {
        boolean z;
        C0920g c0920gM4442a;
        String strM4443a = this.f3252m.m4443a(str);
        if (m4131h() == 16384) {
            strM4443a = StringUtils.m5464a(strM4443a, m4135j());
        }
        int length = strM4443a.length();
        int[] iArr = new int[length];
        int iCharCount = 0;
        int i = 0;
        while (iCharCount < length) {
            int iCodePointAt = strM4443a.codePointAt(iCharCount);
            iArr[i] = iCodePointAt;
            iCharCount += Character.charCount(iCodePointAt);
            i++;
        }
        SettingsValues current = this.f3247h.getCurrent();
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                z = false;
                break;
            } else {
                if (current.m5172a(iArr[i2]) || Character.getType(iArr[i2]) == 28) {
                    z = true;
                    break;
                }
                i2++;
            }
        }
        if (z) {
            c0920gM4442a = this.f3252m.m4441a(current, C0914a.m5918a(strM4443a, 0), this.f3198I.mo4152a(), this.f3215Z, this.f3244b);
            this.f3215Z = false;
        } else {
            C0914a c0914aM5909a = null;
            for (int i3 = i - 1; i3 >= 0; i3--) {
                c0914aM5909a = C0914a.m5909a(iArr[i3], 0, j, c0914aM5909a);
            }
            if (c0914aM5909a == null) {
                return;
            } else {
                c0920gM4442a = this.f3252m.m4442a(current, c0914aM5909a, m4030I(), EnumC0690f.INTERNAL, this.f3198I.mo4152a(), this.f3244b);
            }
        }
        this.f3206Q.m4672a(j);
        m3949a(c0920gM4442a, true);
        this.f3198I.onCodeInput(-4, m4131h(), m4133i());
    }

    @Override // com.blackberry.inputmethod.keyboard.KeyboardActionListener
    /* JADX INFO: renamed from: m */
    public void mo4138m() {
        this.f3252m.m4459a(this.f3247h.getCurrent(), "", EnumC0690f.INTERNAL);
        this.f3252m.m4455a(this.f3247h.getCurrent(), m4030I().mo4152a(), this.f3244b);
        C0919f c0919fM4047Z = m4047Z();
        this.f3198I.getMainKeyboardView().setGestureInputStartsBeforeRunningShift(true);
        c0919fM4047Z.m5986k();
    }

    @Override // com.blackberry.inputmethod.keyboard.KeyboardActionListener
    /* JADX INFO: renamed from: n */
    public void mo4139n() {
        this.f3252m.m4486c(this.f3247h.getCurrent());
    }

    @Override // com.blackberry.inputmethod.keyboard.KeyboardActionListener
    /* JADX INFO: renamed from: c */
    public void mo4119c(EnumC0690f enumC0690f) {
        this.f3252m.m4452a(enumC0690f);
    }

    @Override // com.blackberry.inputmethod.keyboard.KeyboardActionListener
    /* JADX INFO: renamed from: o */
    public void mo4140o() {
        this.f3252m.m4450a(this.f3244b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m3948a(SuggestedWords suggestedWords, boolean z) {
        if (suggestedWords.m4287b()) {
            suggestedWords = SuggestedWords.EMPTY;
        }
        if (SuggestedWords.EMPTY == suggestedWords) {
            m3980bc();
        } else {
            m3973b(suggestedWords, z);
        }
    }

    @Override // com.blackberry.inputmethod.keyboard.KeyboardActionListener
    /* JADX INFO: renamed from: p */
    public void mo4141p() {
        this.f3198I.m6819b(m4131h(), m4133i());
    }

    /* JADX INFO: renamed from: r */
    public boolean m4143r() {
        return this.mSuggestionStripView != null;
    }

    /* JADX INFO: renamed from: s */
    public boolean m4144s() {
        return this.mFlickSuggestionView != null;
    }

    /* JADX INFO: renamed from: t */
    public boolean m4145t() {
        return this.mCjkSuggestionsGridView != null;
    }

    /* JADX INFO: renamed from: u */
    public boolean m4146u() {
        return this.mCjkSuggestionStripView != null;
    }

    /* JADX INFO: renamed from: v */
    public boolean m4147v() {
        return this.mControlModeNotificationStripView != null;
    }

    /* JADX INFO: renamed from: w */
    public boolean m4148w() {
        return this.f3260u != null;
    }

    /* JADX INFO: renamed from: x */
    public boolean m4149x() {
        return this.f3227aj != null;
    }

    /* JADX INFO: renamed from: y */
    public boolean m4150y() {
        return this.f3261v != null;
    }

    /* JADX INFO: renamed from: z */
    public boolean m4151z() {
        return this.f3194E != null;
    }

    /* JADX INFO: renamed from: A */
    public void m4022A() {
        this.f3244b.m4185n();
    }

    @Override // com.blackberry.inputmethod.core.suggestions.InterfaceC0840e
    /* JADX INFO: renamed from: B */
    public boolean mo4023B() {
        return m4143r() && this.mSuggestionStripView.m5318a();
    }

    @Override // com.blackberry.inputmethod.core.suggestions.InterfaceC0840e
    /* JADX INFO: renamed from: C */
    public void mo4024C() {
        if (m4143r()) {
            this.mSuggestionStripView.m5320b();
        }
    }

    /* JADX INFO: renamed from: D */
    public void m4025D() {
        m4027F();
        m4033L();
    }

    /* JADX INFO: renamed from: E */
    public void m4026E() {
        FlickSuggestionView flickSuggestionView = this.mFlickSuggestionView;
        if (flickSuggestionView != null) {
            flickSuggestionView.m5300b();
        }
    }

    /* JADX INFO: renamed from: F */
    public void m4027F() {
        if (!m4144s() || m4081aI()) {
            return;
        }
        this.mFlickSuggestionView.m5298a(this.f3244b.m4186o());
    }

    /* JADX INFO: renamed from: c */
    private boolean m3999c(SettingsValues settingsValues) {
        return settingsValues.m5175b();
    }

    /* JADX INFO: renamed from: G */
    protected boolean m4028G() {
        return this.f3247h.getCurrent().f4045H && this.f3211V && isInputViewShown();
    }

    /* JADX INFO: renamed from: H */
    public boolean m4029H() {
        return C0863ad.m5556k();
    }

    /* JADX INFO: renamed from: bb */
    private boolean m3979bb() {
        return ImportantNoticeUtils.m5760b(this);
    }

    /* JADX INFO: renamed from: a */
    private boolean m3952a(SettingsValues settingsValues, SuggestedWords suggestedWords) {
        return m3977b(settingsValues, suggestedWords) || (suggestedWords.mInputStyle == 7);
    }

    /* JADX INFO: renamed from: b */
    private boolean m3977b(SettingsValues settingsValues, SuggestedWords suggestedWords) {
        if (SuggestedWords.EMPTY == suggestedWords || suggestedWords.isPunctuationSuggestions()) {
            return true;
        }
        return settingsValues.m5171a() && suggestedWords.m4287b();
    }

    /* JADX INFO: renamed from: b */
    private void m3973b(SuggestedWords suggestedWords, boolean z) {
        SettingsValues current = this.f3247h.getCurrent();
        this.f3252m.m4451a(suggestedWords, current, this.f3244b);
        if (m4143r() && onEvaluateInputViewShown()) {
            this.f3248i.m4773a(m4029H(), isFullscreenMode(), this.f3199J.m4261j());
            if (m3979bb() && m3952a(current, suggestedWords) && this.mSuggestionStripView.m5321c()) {
                return;
            }
            if (!m4083aK()) {
                m3994bq();
            }
            if ((m3999c(current) || current.m5171a() || m3977b(current, suggestedWords)) && this.f3248i.m4780c(current, m4029H(), this.f3199J.m4261j())) {
                this.mSuggestionStripView.m5313a(suggestedWords, SubtypeLocaleUtils.m5631f(this.f3199J.m4261j()), z);
            }
            if (this.f3198I.m6838p().m7055l()) {
                this.f3198I.m6838p().m7056m();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m3972b(SuggestedWords suggestedWords) {
        SettingsValues current = this.f3247h.getCurrent();
        this.f3252m.m4451a(suggestedWords, current, this.f3244b);
        if ((m4143r() || m4144s()) && onEvaluateInputViewShown()) {
            if (!m4081aI() || this.f3265z.mo6439k()) {
                boolean zM4774a = this.f3248i.m4774a(current, m4029H(), this.f3199J.m4261j());
                if (m4143r()) {
                    this.mSuggestionStripView.m5317a(zM4774a, isFullscreenMode(), m4029H());
                }
                if (m4144s() && this.mFlickSuggestionView.getVisibility() == 0) {
                    this.mFlickSuggestionView.m5293a();
                }
                boolean zM4777b = this.f3248i.m4777b(current, m4029H(), this.f3199J.m4261j());
                if (m4146u() && !this.f3228ak) {
                    this.mCjkSuggestionStripView.m5265a(zM4777b);
                }
                if (m4145t() && suggestedWords.m4287b()) {
                    this.mCjkSuggestionsGridView.m5254a(false);
                    if (m4146u()) {
                        this.mCjkSuggestionStripView.m5269c();
                    }
                }
                this.f3228ak = false;
                if (m3979bb() && m3952a(current, suggestedWords) && m4143r() && this.mSuggestionStripView.m5321c()) {
                    return;
                }
                if (!m4083aK() && !m4088ac().m6809ab() && m4148w() && !this.f3260u.m7004m()) {
                    m3994bq();
                }
                if (current.f4045H || current.f4041D.f3637f || current.m5171a() || m3977b(current, suggestedWords)) {
                    if (zM4774a) {
                        this.mSuggestionStripView.setSuggestions(suggestedWords.m4292e(), SubtypeLocaleUtils.m5631f(this.f3199J.m4261j()));
                        m3994bq();
                    }
                    if (zM4777b) {
                        this.mCjkSuggestionStripView.m5263a(suggestedWords.m4293f());
                        this.mCjkSuggestionsGridView.m5253a(suggestedWords.m4293f());
                        m3994bq();
                    }
                    if (this.f3198I.m6838p().m7055l()) {
                        this.f3198I.m6838p().m7056m();
                    }
                }
                if (!m4143r() || this.mSuggestionStripView.getVisibility() == 0 || current.m5185g() || !current.f4045H || C0860aa.m5508a() || C0860aa.m5514d() || !m4029H() || !m4144s()) {
                    return;
                }
                if (!m4081aI() || this.f3265z.mo6439k()) {
                    this.mFlickSuggestionView.m5295a(suggestedWords, SubtypeLocaleUtils.m5631f(this.f3199J.m4261j()));
                }
            }
        }
    }

    /* JADX INFO: renamed from: I */
    public InterfaceC0648a m4030I() {
        if (C0863ad.m5548c(this)) {
            return this.f3251l;
        }
        return this.f3198I;
    }

    /* JADX INFO: renamed from: a */
    public void m4053a(int i, int i2, Suggest.OnGetSuggestedWordsCallback onGetSuggestedWordsCallback) {
        Keyboard keyboardM6834l = this.f3198I.m6834l();
        if (keyboardM6834l == null) {
            onGetSuggestedWordsCallback.onGetSuggestedWords(SuggestedWords.EMPTY);
        } else {
            this.f3252m.m4448a(this, this.f3247h.getCurrent(), keyboardM6834l.getProximityInfo(), m4030I().mo4152a(), i, i2, onGetSuggestedWordsCallback);
        }
    }

    /* JADX INFO: renamed from: J */
    public C0940h m4031J() {
        return this.f3222ae;
    }

    @Override // com.blackberry.inputmethod.core.suggestions.InterfaceC0840e
    /* JADX INFO: renamed from: a */
    public void mo4061a(SuggestedWords suggestedWords) {
        SuggestedWords suggestedWords2 = suggestedWords.m4287b() ? SuggestedWords.EMPTY : suggestedWords;
        if (SuggestedWords.EMPTY == suggestedWords2) {
            mo4032K();
        } else {
            m3972b(suggestedWords2);
        }
        AccessibilityUtils.getInstance().setAutoCorrection(suggestedWords2, suggestedWords.mTypedWord);
    }

    @Override // com.blackberry.inputmethod.core.suggestions.CJKSuggestionGridView.InterfaceC0817b, com.blackberry.inputmethod.core.suggestions.CJKSuggestionStripView.InterfaceC0822a
    /* JADX INFO: renamed from: a */
    public void mo4059a(SuggestedWords.SuggestedWordInfo suggestedWordInfo) {
        mo4060a(suggestedWordInfo, EnumC0690f.UNKNOWN);
    }

    @Override // com.blackberry.inputmethod.core.suggestions.FlickSuggestionView.InterfaceC0825a, com.blackberry.inputmethod.core.suggestions.SuggestionStripView.InterfaceC0833a
    /* JADX INFO: renamed from: a */
    public void mo4060a(SuggestedWords.SuggestedWordInfo suggestedWordInfo, EnumC0690f enumC0690f) {
        m3949a(this.f3252m.m4440a(this.f3247h.getCurrent(), suggestedWordInfo, m4030I(), this.f3198I.m6810ac(), this.f3244b, enumC0690f), true);
        C0960a c0960a = this.f3263x;
        if (c0960a != null) {
            c0960a.m6574c();
        }
    }

    @Override // com.blackberry.inputmethod.core.suggestions.InterfaceC0840e
    /* JADX INFO: renamed from: b */
    public void mo4115b(String str) {
        if (m4143r() && this.mSuggestionStripView.getVisibility() == 0) {
            this.mSuggestionStripView.showAddToDictionaryHint(str);
        } else if (m4144s()) {
            this.mFlickSuggestionView.m5297a(str);
        }
    }

    @Override // com.blackberry.inputmethod.core.suggestions.InterfaceC0840e
    /* JADX INFO: renamed from: K */
    public void mo4032K() {
        if (m4082aJ() || m4088ac().m6809ab()) {
            SettingsValues current = this.f3247h.getCurrent();
            m3972b(current.f4157r ? SuggestedWords.EMPTY : current.mSpacingAndPunctuations.mSuggestPuncList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bc */
    public void m3980bc() {
        m3973b(SuggestedWords.EMPTY, true);
    }

    @UsedForTesting
    void loadKeyboard() {
        this.f3244b.m4173c();
        loadSettings();
        m4045X();
        if (this.f3198I.getMainKeyboardView() != null) {
            this.f3251l.m5984i();
            this.f3198I.m6805a(getCurrentInputEditorInfo(), m4131h(), m4133i());
        }
    }

    /* JADX INFO: renamed from: L */
    public void m4033L() {
        this.f3251l.m5977a(m4131h(), this.f3198I.m6813af());
    }

    /* JADX INFO: renamed from: M */
    public void m4034M() {
        m4033L();
        this.f3198I.mo6824c(m4131h(), m4133i());
    }

    /* JADX INFO: renamed from: a */
    private void m3949a(C0920g c0920g, boolean z) {
        int i;
        switch (c0920g.m6001d()) {
            case 1:
                m4034M();
                break;
            case 2:
                this.f3244b.m4189r();
                break;
        }
        if (c0920g.m6003f()) {
            if (c0920g.f4657b.m5929j()) {
                i = 0;
            } else {
                i = c0920g.f4657b.m5925f() ? 3 : 1;
            }
            if (z) {
                if (C0860aa.m5514d()) {
                    this.f3244b.m4170b(i);
                } else {
                    this.f3244b.m4161a(i);
                }
            } else if (C0860aa.m5514d()) {
                m4113b(i);
            } else {
                m4050a(i);
            }
        }
        if (c0920g.m6005h()) {
            this.f3200K.m4154a();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m4051a(int i, int i2) {
        MainKeyboardView mainKeyboardView = this.f3198I.getMainKeyboardView();
        if (mainKeyboardView == null || !mainKeyboardView.m6326l()) {
            if (i2 <= 0 || ((i != -5 || this.f3252m.f3472h.m5843g()) && i2 % 2 != 0)) {
                AudioAndHapticFeedbackManager audioAndHapticFeedbackManager = AudioAndHapticFeedbackManager.getInstance();
                if (i2 == 0 && i != -27 && i != -29 && i != -23) {
                    audioAndHapticFeedbackManager.performHapticFeedback(mainKeyboardView);
                }
                audioAndHapticFeedbackManager.performAudioFeedback(i);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private int m4012k(int i) {
        return KeyEvent.keyCodeFromString("KEYCODE_" + Character.toString((char) Character.toUpperCase(i)));
    }

    @Override // com.blackberry.inputmethod.keyboard.KeyboardActionListener
    /* JADX INFO: renamed from: b */
    public void onPressKey(int i, int i2, boolean z) {
        m3989bl();
        if (m4015l(i)) {
            return;
        }
        if (this.mDeleteAnimationView.m4224a()) {
            this.mDeleteAnimationView.m4225b();
        }
        this.f3198I.m6802a(i, z, m4131h(), m4133i());
        this.f3245c.m5795a();
        this.f3252m.m4445a(i);
        m4051a(i, i2);
        m4120c(false);
        if (C0860aa.m5519f(SubtypeSwitcher.getInstance().getCurrentSubtypeLocale()) && isInputViewShown() && (i == -40 || i == -39)) {
            m3981bd();
        }
        if (i == -1) {
            this.f3252m.m4492d(59);
        }
        DiacriticsBar diacriticsBar = this.f3190A;
        if (diacriticsBar != null) {
            diacriticsBar.m6577a(i);
        }
        C0960a c0960a = this.f3263x;
        if (c0960a != null) {
            c0960a.m6568a(i);
        }
        C1100h c1100hM7835i = this.f3220ac.m7835i(this);
        if (c1100hM7835i != null) {
            c1100hM7835i.m7767a(this);
        }
        HandlerC1013k handlerC1013k = this.f3205P;
        if (handlerC1013k != null) {
            handlerC1013k.m7068a();
        }
    }

    /* JADX INFO: renamed from: bd */
    private void m3981bd() {
        if (this.f3249j != null) {
            int i = Settings.getInstance().getCurrent().f4124bg == 0 ? 1 : 0;
            Settings.m4981a(PreferenceManager.getDefaultSharedPreferences(this), i);
            C0732s.m4875a().setInputMethod(i == 0 ? NuanceSDK.CANGJIE_VARIANT : NuanceSDK.QUICK_CANGJIE_VARIANT);
            this.f3249j.m4647a(true);
        }
    }

    /* JADX INFO: renamed from: l */
    private boolean m4015l(int i) {
        if (!Settings.getInstance().getCurrent().f4123bf) {
            return false;
        }
        if (i == -3) {
            this.f3234aq = true;
        } else {
            if (i == -34) {
                return true;
            }
            if ((this.f3234aq || this.f3233ap) && (i >= 0 || i == -5)) {
                if (!this.f3233ap && this.f3234aq) {
                    this.f3235ar = true;
                }
                if (i == -5) {
                    this.f3252m.m4474b(67, 12288);
                } else if (i == 10) {
                    this.f3252m.m4474b(66, 12288);
                } else if (Constants.m4375b(i)) {
                    int lowerCase = Character.toLowerCase(i);
                    if (lowerCase == 121) {
                        this.f3252m.m4474b(54, 12289);
                    } else {
                        this.f3252m.m4474b(m4012k(lowerCase), 12288);
                    }
                }
                return true;
            }
        }
        m4075aC();
        return false;
    }

    @Override // com.blackberry.inputmethod.keyboard.KeyboardActionListener
    /* JADX INFO: renamed from: a */
    public void onReleaseKey(int i, boolean z) {
        if (m4017m(i)) {
            return;
        }
        this.f3198I.m6820b(i, z, m4131h(), m4133i());
        this.f3252m.m4473b(i);
        if (i == -1) {
            this.f3252m.m4496e(59);
        }
    }

    /* JADX INFO: renamed from: m */
    private boolean m4017m(int i) {
        if (!Settings.getInstance().getCurrent().f4123bf) {
            return false;
        }
        if (i == -3) {
            this.f3234aq = false;
            if (this.f3235ar) {
                this.f3232ao = false;
                this.f3233ap = false;
                this.f3235ar = false;
                return true;
            }
            boolean z = this.f3232ao;
            if (!z) {
                this.f3233ap = false;
                this.f3235ar = false;
            } else if (z) {
                this.f3232ao = false;
                this.f3233ap = true;
                m3990bm();
                return true;
            }
        } else {
            if (i == -34) {
                this.f3232ao = true;
                return true;
            }
            if ((this.f3234aq || this.f3233ap) && (i >= 0 || i == -5)) {
                if (i == -5) {
                    this.f3252m.m4485c(67, 12288);
                } else if (i == 10) {
                    this.f3252m.m4485c(66, 12288);
                } else if (Constants.m4375b(i)) {
                    int lowerCase = Character.toLowerCase(i);
                    if (lowerCase == 121) {
                        this.f3252m.m4485c(54, 12289);
                    } else {
                        this.f3252m.m4485c(m4012k(lowerCase), 12288);
                    }
                }
                m4075aC();
                return true;
            }
        }
        m4075aC();
        return false;
    }

    /* JADX INFO: renamed from: n */
    private InterfaceC0916c m4018n(int i) {
        InterfaceC0916c interfaceC0916c = this.f3216a.get(i);
        if (interfaceC0916c != null) {
            return interfaceC0916c;
        }
        C0917d c0917d = new C0917d(i, new C0921h(this.f3204O.m4602a(), this.f3198I.m6814ag(), this.f3245c.m5801f()));
        this.f3216a.put(i, c0917d);
        return c0917d;
    }

    /* JADX INFO: renamed from: be */
    private int m3982be() {
        int i = Settings.getInstance().getCurrent().f4122be;
        if (i != 2) {
            return i == 0 ? 114 : 113;
        }
        return 2;
    }

    /* JADX INFO: renamed from: a */
    private KeyEvent m3938a(int i, KeyEvent keyEvent) {
        int iM3982be = m3982be();
        if (i == 60 && iM3982be == 114) {
            return m3937a(114, 20480, keyEvent);
        }
        if (i == 59 && iM3982be == 113) {
            return m3937a(113, 12288, keyEvent);
        }
        if (keyEvent.hasModifiers(128) && iM3982be == 114) {
            return m3937a(keyEvent.getKeyCode(), 20480, keyEvent);
        }
        return (keyEvent.hasModifiers(64) && iM3982be == 113) ? m3937a(keyEvent.getKeyCode(), 12288, keyEvent) : keyEvent;
    }

    /* JADX INFO: renamed from: a */
    private KeyEvent m3937a(int i, int i2, KeyEvent keyEvent) {
        return new KeyEvent(keyEvent.getDownTime(), keyEvent.getEventTime(), keyEvent.getAction(), i, keyEvent.getRepeatCount(), i2, keyEvent.getDeviceId(), keyEvent.getScanCode(), keyEvent.getFlags(), keyEvent.getSource());
    }

    @Override // android.inputmethodservice.InputMethodService, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        this.f3240aw.m6088b();
        try {
            return m3976b(i, keyEvent);
        } finally {
            this.f3240aw.m6086a();
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m3976b(int i, KeyEvent keyEvent) {
        boolean zM5997a;
        C0920g c0920gM4442a;
        boolean z;
        C1101i c1101iM7837k;
        boolean z2 = false;
        if (keyEvent.getDeviceId() != 0) {
            if (!this.f3260u.m6998b()) {
                this.f3222ae.m6167b().m6103a(keyEvent);
            }
            m3975b(false, false);
            return super.onKeyDown(i, keyEvent);
        }
        if (this.f3197H.m5889c(false) && isInputViewShown() && (c1101iM7837k = this.f3220ac.m7837k(this)) != null) {
            c1101iM7837k.m7776d(this);
        }
        if (isInputViewShown() && keyEvent.isAltPressed() && i == 66 && this.f3197H.m5889c(false)) {
            this.f3218aa = true;
            this.f3252m.m4458a(this.f3247h.getCurrent(), EnumC0690f.INTERNAL);
            m4117b(EnumC0690f.HARDWARE);
            C1101i c1101iM7837k2 = this.f3220ac.m7837k(this);
            if (c1101iM7837k2 != null) {
                c1101iM7837k2.m7775c(this);
            }
            return true;
        }
        m3989bl();
        KeyEvent keyEventM3938a = m3938a(i, keyEvent);
        int keyCode = keyEventM3938a.getKeyCode();
        if (this.f3213X && this.f3198I.m6834l() != null) {
            this.f3213X = false;
            this.f3198I.m6805a(getCurrentInputEditorInfo(), m4131h(), m4133i());
        }
        if (C0860aa.m5519f(SubtypeSwitcher.getInstance().getCurrentSubtypeLocale()) && isInputViewShown() && !this.f3260u.m6998b() && (keyCode == 59 || keyCode == 60)) {
            m3981bd();
            this.f3198I.mo6841s();
            return true;
        }
        if (!this.f3260u.m6998b()) {
            this.f3222ae.m6167b().m6118b(keyEventM3938a);
        }
        this.f3206Q.m4672a(keyEventM3938a.getDownTime());
        if (isInputViewShown() && m4092ag()) {
            this.f3198I.getMainKeyboardView().m6302a(keyEventM3938a);
            if (C0919f.m5965d(keyEventM3938a.getKeyCode())) {
                this.f3198I.getMainKeyboardView().m6306a(m4095aj());
            }
        }
        if (!(this.f3211V && isInputViewShown()) && this.f3252m.m4468a(keyEventM3938a)) {
            return true;
        }
        boolean zIsInputViewShown = isInputViewShown();
        if (!zIsInputViewShown && this.f3211V && keyEventM3938a.getDeviceId() == 0 && onEvaluateInputViewShown()) {
            switch (this.f3247h.getCurrent().f4121bd) {
                case 0:
                    z = this.f3214Y;
                    break;
                case 1:
                    z = this.f3212W;
                    break;
                default:
                    z = true;
                    break;
            }
            if (z || InputAttributes.inPrivateImeOptions(getPackageName(), "showOnKeyPress", getCurrentInputEditorInfo())) {
                C0861ab.m5530b(f3189g, "Showing IME for key press");
                this.f3197H.getInputMethodManager().showSoftInputFromInputMethod(getWindow().getWindow().getAttributes().token, 0);
                m4033L();
                loadSettings();
                zIsInputViewShown = true;
            }
        }
        if (this.f3211V && zIsInputViewShown && m3998c(keyCode, keyEventM3938a)) {
            return true;
        }
        if (this.f3211V && zIsInputViewShown && !this.f3252m.m4480b(keyEventM3938a)) {
            boolean z3 = this.f3251l.mo4152a() == 1 || this.f3251l.mo4152a() == 3;
            boolean z4 = keyCode == 59 || keyCode == 60;
            if (!z4) {
                boolean z5 = i == -5;
                m3975b(false, z5);
                m3983bf();
                if (m4104as() && z5) {
                    this.f3244b.m4168a(true, true);
                }
            } else {
                this.f3244b.removeCallbacks(this.f3250k);
            }
            if (m4148w()) {
                this.f3260u.m7005n();
            }
            this.f3209T = keyEventM3938a.getEventTime();
            this.f3252m.m4499f(keyEventM3938a);
            this.f3251l.m5976a(keyCode, keyEventM3938a);
            if (z4 && (!C0863ad.m5559n() || (this.f3260u.mo6439k() && this.f3260u.m7008q()))) {
                this.f3252m.m4492d(keyCode);
            }
            DiacriticsBar diacriticsBar = this.f3190A;
            if (diacriticsBar != null) {
                diacriticsBar.m6581d();
            }
            int i2 = getCurrentInputEditorInfo().inputType;
            C0960a c0960a = this.f3263x;
            boolean z6 = c0960a != null && c0960a.m6570a();
            C0960a c0960a2 = this.f3263x;
            if (c0960a2 != null && c0960a2.m6571a(keyEventM3938a, i2)) {
                if (this.f3263x.m6570a()) {
                    m3984bg();
                    this.f3248i.m4801x();
                }
                this.f3245c.m5795a();
                z2 = true;
                zM5997a = false;
            } else {
                C0914a c0914aMo5937a = m4018n(keyEventM3938a.getDeviceId()).mo5937a(keyEventM3938a, this.f3251l.m5975a(keyEventM3938a), i2);
                if (c0914aMo5937a.m5930k()) {
                    this.f3245c.m5796a(c0914aMo5937a);
                    if (c0914aMo5937a.f4624b != null) {
                        c0920gM4442a = this.f3252m.m4441a(this.f3247h.getCurrent(), c0914aMo5937a, this.f3251l.mo4152a(), false, this.f3244b);
                    } else {
                        c0920gM4442a = this.f3252m.m4442a(this.f3247h.getCurrent(), c0914aMo5937a, this.f3251l, EnumC0690f.HARDWARE, this.f3198I.m6810ac(), this.f3244b);
                    }
                    zM5997a = (!C0863ad.m5559n() || (this.f3260u.mo6439k() && this.f3260u.m7008q())) ? false : c0920gM4442a.m5997a();
                    this.f3251l.m5978a(keyCode, keyEventM3938a.getDeviceId() == 0);
                    if (keyEventM3938a.getDeviceId() == 0) {
                        c0920gM4442a.m5994a(1);
                    }
                    m3949a(c0920gM4442a, !z6);
                    if (keyEventM3938a.getDeviceId() == 0) {
                        while (c0914aMo5937a != null) {
                            if (c0914aMo5937a.f4623a == -23) {
                                if (m4146u()) {
                                    this.mCjkSuggestionStripView.m5269c();
                                }
                                if (m4145t()) {
                                    this.mCjkSuggestionsGridView.m5254a(false);
                                }
                                this.f3222ae.m6167b().m6136i(EnumC0690f.HARDWARE);
                            }
                            this.f3198I.onCodeInput(c0914aMo5937a.f4623a, m4131h(), m4133i());
                            c0914aMo5937a = c0914aMo5937a.f4629g;
                        }
                    }
                    if (C0919f.m5966e(keyCode)) {
                        this.f3198I.m6826d(m4131h(), m4133i());
                    }
                    z2 = true;
                } else if (c0914aMo5937a.m5924e()) {
                    z2 = true;
                    zM5997a = false;
                } else {
                    if (C0919f.m5966e(keyCode) && !keyEventM3938a.isSymPressed()) {
                        this.f3198I.m6826d(m4131h(), m4133i());
                    }
                    zM5997a = false;
                }
            }
            if (!m4092ag() && keyCode == 67) {
                C1097e c1097eM7830d = this.f3220ac.m7830d(this);
                if (c1097eM7830d != null) {
                    c1097eM7830d.m7752a(this, m4041T());
                }
            } else {
                C1094b c1094bM7832f = this.f3220ac.m7832f(this);
                if (c1094bM7832f != null) {
                    c1094bM7832f.m7743a(this, z3, keyEventM3938a);
                }
            }
        } else {
            zM5997a = false;
        }
        if (z2) {
            this.f3252m.m4493d(keyEventM3938a);
            C1100h c1100hM7835i = this.f3220ac.m7835i(this);
            if (c1100hM7835i != null) {
                c1100hM7835i.m7769b();
            }
            if (!zM5997a) {
                return true;
            }
        } else {
            this.f3252m.m4497e(keyEventM3938a);
        }
        this.f3245c.m5795a();
        return super.onKeyDown(keyCode, keyEventM3938a);
    }

    /* JADX INFO: renamed from: bf */
    private void m3983bf() {
        if (m4148w()) {
            this.f3260u.m7006o();
        }
        C1011i c1011iM6838p = KeyboardSwitcher.getInstance().m6838p();
        SettingsValues current = Settings.getInstance().getCurrent();
        if (c1011iM6838p != null && current != null && current.f4135br) {
            c1011iM6838p.m7037a(this.f3265z.mo6439k() ? -37 : -42);
            c1011iM6838p.m7053j();
        }
        if (current == null || !m4088ac().m6786P() || current.f4135br) {
            return;
        }
        this.f3198I.m6838p().m7060q();
    }

    /* JADX INFO: renamed from: c */
    private boolean m3998c(int i, KeyEvent keyEvent) {
        if (i == 114 || i == 113) {
            if (keyEvent.getRepeatCount() == 0) {
                this.f3238au = true;
            } else if (keyEvent.getRepeatCount() > 1) {
                this.f3236as = true;
            }
            return true;
        }
        if (this.f3238au || this.f3237at) {
            if (this.f3238au && keyEvent.getRepeatCount() > 0) {
                return true;
            }
            if (!this.f3237at && this.f3238au) {
                this.f3239av = true;
            }
            if (i == 62) {
                m4075aC();
                return true;
            }
            if (keyEvent.isPrintingKey() || i == 66 || i == 67) {
                if (i == 53) {
                    this.f3252m.m4474b(54, 12289);
                } else {
                    this.f3252m.m4474b(i, 12288);
                }
                return true;
            }
        }
        m4075aC();
        return false;
    }

    /* JADX INFO: renamed from: bg */
    private void m3984bg() {
        this.f3198I.m6826d(m4131h(), m4133i());
    }

    @Override // android.inputmethodservice.InputMethodService, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (keyEvent.getDeviceId() != 0) {
            if (isInputViewShown() && keyEvent.getKeyCode() == 4 && keyEvent.isTracking() && !keyEvent.isCanceled()) {
                this.f3214Y = true;
                this.f3198I.m6800a(m4131h(), m4133i());
            }
            return super.onKeyUp(i, keyEvent);
        }
        if (this.f3218aa) {
            this.f3218aa = false;
            if (keyEvent.getKeyCode() == 66 && keyEvent.isAltPressed()) {
                return true;
            }
        }
        KeyEvent keyEventM3938a = m3938a(i, keyEvent);
        int keyCode = keyEventM3938a.getKeyCode();
        if (m4001d(keyCode, keyEventM3938a)) {
            return true;
        }
        if (C0860aa.m5519f(SubtypeSwitcher.getInstance().getCurrentSubtypeLocale()) && isInputViewShown() && (keyCode == 59 || keyCode == 60)) {
            return true;
        }
        m4120c(false);
        this.f3206Q.m4672a(keyEventM3938a.getEventTime());
        if (isInputViewShown() && m4092ag()) {
            this.f3198I.getMainKeyboardView().m6310b(keyEventM3938a);
            if (C0919f.m5965d(keyEventM3938a.getKeyCode())) {
                this.f3198I.getMainKeyboardView().m6306a(m4095aj());
            }
        }
        if (this.f3252m.m4489c(keyEventM3938a)) {
            this.f3198I.m6804a(keyEventM3938a, m4131h(), m4133i());
            this.f3251l.m5980b(keyCode, keyEventM3938a);
            if (!C0863ad.m5559n() && (keyCode == 59 || keyCode == 60)) {
                this.f3252m.m4496e(keyCode);
            }
            if ((keyEventM3938a.getFlags() & 32) != 0) {
                m4033L();
                super.onKeyUp(keyCode, keyEventM3938a);
            }
            if (this.f3211V && isInputViewShown()) {
                this.f3252m.m4501g(keyEventM3938a);
                this.f3209T = keyEventM3938a.getEventTime();
                if (keyEventM3938a.getDeviceId() == 0 && this.f3198I.m6798a(keyEventM3938a.getScanCode(), false) != null && !keyEventM3938a.isSymPressed()) {
                    this.f3198I.m6826d(m4131h(), m4133i());
                }
            }
            if (keyCode == 7 && keyEventM3938a.getDeviceId() == 0) {
                C0678e c0678eM4539a = C0678e.m4539a();
                if (c0678eM4539a.f3521a) {
                    if (this.f3227aj != null && m4082aJ()) {
                        this.f3227aj.mo6437i();
                    } else {
                        c0678eM4539a.m4546a((InputMethodService) this);
                    }
                }
                return true;
            }
            this.f3252m.m4497e(keyEventM3938a);
            if (C0863ad.m5559n()) {
                return !(C0919f.m5965d(keyCode) || (keyEventM3938a.getKeyCode() == 66 && m4035N() != 1)) || super.onKeyUp(keyCode, keyEventM3938a);
            }
            return true;
        }
        if (keyCode != 119 && this.f3211V && isInputViewShown()) {
            Log.w(f3189g, "Extra key event for keycode: " + keyCode + ", consuming.");
            return true;
        }
        return super.onKeyUp(keyCode, keyEventM3938a);
    }

    /* JADX INFO: renamed from: d */
    private boolean m4001d(int i, KeyEvent keyEvent) {
        boolean z = i == 114 || i == 113;
        int repeatCount = keyEvent.getRepeatCount();
        if (z && repeatCount >= 0) {
            if (repeatCount == 0) {
                this.f3238au = false;
                if (this.f3239av) {
                    this.f3236as = false;
                    this.f3237at = false;
                    this.f3239av = false;
                    m3989bl();
                } else {
                    boolean z2 = this.f3236as;
                    if (!z2) {
                        this.f3237at = false;
                        this.f3239av = false;
                        m3989bl();
                    } else if (z2) {
                        this.f3236as = false;
                        this.f3237at = true;
                        m3990bm();
                    }
                }
            } else {
                this.f3236as = true;
            }
            return true;
        }
        if (this.f3238au || this.f3237at) {
            if (this.f3238au && repeatCount > 0) {
                return true;
            }
            if (this.f3237at && !this.f3238au) {
                this.f3237at = false;
            }
            if (i == 62) {
                m4075aC();
                return true;
            }
            if (keyEvent.isPrintingKey() || i == 66 || i == 67) {
                if (i == 53) {
                    this.f3252m.m4485c(54, 12289);
                } else {
                    this.f3252m.m4485c(i, 12288);
                }
                m4075aC();
                return true;
            }
        }
        m4075aC();
        return false;
    }

    /* JADX INFO: renamed from: N */
    public int m4035N() {
        return this.f3251l.mo4152a();
    }

    /* JADX INFO: renamed from: O */
    public boolean m4036O() {
        return this.f3198I.m6796Z() && this.f3251l.m5989n();
    }

    @Override // android.inputmethodservice.InputMethodService, android.view.KeyEvent.Callback
    public boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        C1094b c1094bM7832f = this.f3220ac.m7832f(this);
        if (c1094bM7832f != null) {
            c1094bM7832f.m7742a(this, keyEvent);
        }
        return super.onKeyLongPress(i, keyEvent);
    }

    /* JADX INFO: renamed from: b */
    public void m4116b(boolean z) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences sharedPreferences = getSharedPreferences("customKeyOnboarding", 0);
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
            return;
        }
        editorEdit.putBoolean("customkey", z).apply();
    }

    /* JADX INFO: renamed from: bh */
    private Intent m3985bh() {
        this.f3252m.m4459a(this.f3247h.getCurrent(), "", EnumC0690f.INTERNAL);
        requestHideSelf(0);
        MainKeyboardView mainKeyboardView = this.f3198I.getMainKeyboardView();
        if (mainKeyboardView != null) {
            mainKeyboardView.m6336v();
        }
        Intent intent = new Intent();
        intent.setClass(this, SettingsActivity.class);
        intent.setFlags(337641472);
        intent.putExtra("show_home_as_up", false);
        return intent;
    }

    /* JADX INFO: renamed from: P */
    public void m4037P() {
        startActivity(m3985bh());
    }

    /**
     * Not in the original app: flips the manual incognito switch (long press on the voice key). The
     * mark behind the keys is the only feedback; a toast is not used because Android suppresses
     * toasts from apps without the notification permission.
     */
    public void toggleIncognitoMode() {
        IncognitoMode.toggleManual(this);
        this.f3252m.m4503i();
        MainKeyboardView mainKeyboardView = this.f3198I.getMainKeyboardView();
        if (mainKeyboardView != null) {
            mainKeyboardView.performHapticFeedback(android.view.HapticFeedbackConstants.LONG_PRESS);
            mainKeyboardView.m6285e();
        }
    }

    /* JADX INFO: renamed from: Q */
    public void m4038Q() {
        Intent intentM3985bh = m3985bh();
        intentM3985bh.putExtra(":android:show_fragment", SlideboardSettingsFragment.class.getName());
        startActivity(intentM3985bh);
    }

    /* JADX INFO: renamed from: bi */
    private void m3986bi() {
        String string = getString(R.string.english_ime_input_options);
        final String string2 = getString(R.string.language_selection_title);
        CharSequence[] charSequenceArr = {string2, getString(ApplicationUtils.getActivityTitleResId(this, SettingsActivity.class))};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.blackberry.inputmethod.core.BlackBerryIME.8
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
                switch (i) {
                    case 0:
                        Intent inputLanguageSelectionIntent = IntentUtils.getInputLanguageSelectionIntent(BlackBerryIME.this.f3197H.getInputMethodIdOfThisIme(), 337641472);
                        inputLanguageSelectionIntent.putExtra("android.intent.extra.TITLE", string2);
                        BlackBerryIME.this.startActivity(inputLanguageSelectionIntent);
                        break;
                    case 1:
                        BlackBerryIME.this.m4037P();
                        break;
                }
            }
        };
        AlertDialog.Builder builder = new AlertDialog.Builder(DialogUtils.getPlatformDialogThemeContext(this));
        builder.setItems(charSequenceArr, onClickListener).setTitle(string);
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCancelable(true);
        alertDialogCreate.setCanceledOnTouchOutside(true);
        m3941a(alertDialogCreate);
    }

    /* JADX INFO: renamed from: a */
    private void m3941a(AlertDialog alertDialog) {
        IBinder windowToken = this.f3198I.getMainKeyboardView().getWindowToken();
        if (windowToken == null) {
            return;
        }
        Window window = alertDialog.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.token = windowToken;
        attributes.type = 1003;
        window.setAttributes(attributes);
        window.addFlags(131072);
        this.f3202M = alertDialog;
        alertDialog.show();
    }

    @UsedForTesting
    SuggestedWords getSuggestedWordsForTest() {
        return this.f3252m.f3465a;
    }

    @UsedForTesting
    void waitForLoadingDictionaries(long j, TimeUnit timeUnit) throws InterruptedException {
        this.f3249j.waitForLoadingDictionariesForTesting(j, timeUnit);
    }

    @UsedForTesting
    void replaceDictionariesForTest(Locale locale) {
        SettingsValues current = this.f3247h.getCurrent();
        this.f3249j.m4648a(this, locale, current.mUseContactsDict, current.mUsePersonalizedDicts, false, this);
    }

    @Override // android.inputmethodservice.InputMethodService, android.inputmethodservice.AbstractInputMethodService, android.app.Service
    protected void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(fileDescriptor, printWriter, strArr);
        PrintWriterPrinter printWriterPrinter = new PrintWriterPrinter(printWriter);
        printWriterPrinter.println("BlackBerryIME state :");
        printWriterPrinter.println("  VersionCode = " + ApplicationUtils.getVersionCode(this));
        printWriterPrinter.println("  VersionName = " + ApplicationUtils.getVersionName(this));
        Keyboard keyboardM6834l = this.f3198I.m6834l();
        printWriterPrinter.println("  Keyboard mode = " + (keyboardM6834l != null ? keyboardM6834l.mId.mMode : -1));
        SettingsValues current = this.f3247h.getCurrent();
        printWriterPrinter.println(current.dump());
        AutoFillIntegrator autoFillIntegrator = this.f3265z;
        if (autoFillIntegrator != null && autoFillIntegrator.m6444p() && current.mSuggestionsEnabledPerUserSettings) {
            printWriterPrinter.println(this.f3265z.m6438j());
        }
    }

    @Override // android.inputmethodservice.InputMethodService, android.inputmethodservice.AbstractInputMethodService
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if (C0863ad.m5542a(motionEvent)) {
            if (!isInputViewShown()) {
                return false;
            }
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            C0950a c0950aM6378a = C0950a.m6378a(pointerId);
            IMEGestureDetector iMEGestureDetector = this.f3207R;
            if (iMEGestureDetector != null && iMEGestureDetector.m6027a(motionEvent)) {
                C0732s.m4875a().touchCancel(pointerId);
                c0950aM6378a.m7481m();
                return true;
            }
            if (!m4092ag() || m4089ad() || m4090ae() || m4104as()) {
                return true;
            }
            if (m4095aj() && !m4094ai()) {
                return true;
            }
            c0950aM6378a.m6397a(motionEvent);
            return true;
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    /* JADX INFO: renamed from: c */
    public void m4120c(boolean z) {
        m3975b(z, true);
    }

    /* JADX INFO: renamed from: b */
    private void m3975b(boolean z, boolean z2) {
        m4069a(z, z2, false);
    }

    /* JADX INFO: renamed from: a */
    public void m4069a(boolean z, boolean z2, boolean z3) {
        if (z3 || !m4081aI()) {
            this.f3206Q.m4675a(z);
            if (z) {
                if (this.f3208S) {
                    return;
                }
                C0861ab.m5530b("IMEGesture", "FCC enabled");
                if (m4148w()) {
                    this.f3260u.m6996a(z3);
                }
                this.f3208S = true;
                if (!z3) {
                    m3988bk();
                }
                AccessibilityUtils accessibilityUtils = AccessibilityUtils.getInstance();
                if (accessibilityUtils.m3755b()) {
                    accessibilityUtils.announceForAccessibility(this.f3253n, getText(R.string.spoken_fcc_turned_on));
                }
                InputConnection currentInputConnection = getCurrentInputConnection();
                if (currentInputConnection != null && this.f3195F != null && !m4095aj() && (!z3 || !this.f3252m.f3472h.m5855s())) {
                    if (this.f3195F.getSelectionEnd() != this.f3195F.getSelectionStart() || this.f3252m.f3472h.m5855s()) {
                        currentInputConnection.performPrivateCommand("com.blackberry.inputmethod.latin.FCC_ON", null);
                    } else {
                        this.f3196G.m5903a(this.f3195F, (ViewGroup) this.f3253n);
                    }
                    currentInputConnection.performPrivateCommand("com.blackberry.inputmethod.latin.FCC_OFF", null);
                }
                if (!z3) {
                    m3987bj();
                }
                if (m4092ag()) {
                    this.f3198I.getMainKeyboardView().m6332r();
                    return;
                }
                return;
            }
            if (this.f3208S) {
                C0861ab.m5530b("IMEGesture", "FCC disabled");
                this.f3208S = false;
                m4005f(z2);
                AccessibilityUtils accessibilityUtils2 = AccessibilityUtils.getInstance();
                if (accessibilityUtils2.m3755b()) {
                    accessibilityUtils2.announceForAccessibility(this.f3253n, getText(R.string.spoken_fcc_turned_off));
                }
                this.f3196G.m5901a();
                this.f3244b.removeCallbacks(this.f3250k);
            }
        }
    }

    /* JADX INFO: renamed from: bj */
    private void m3987bj() {
        this.f3244b.removeCallbacks(this.f3250k);
        if (m4095aj()) {
            return;
        }
        this.f3244b.postDelayed(this.f3250k, 4000L);
    }

    /* JADX INFO: renamed from: a */
    public void m4068a(boolean z, boolean z2) {
        this.f3248i.m4779c(z);
        if (!z2 || m4105at().f3472h.m5855s()) {
            return;
        }
        this.f3244b.m4168a(false, false);
    }

    /* JADX INFO: renamed from: f */
    private void m4005f(boolean z) {
        C0951a c0951a = this.f3264y;
        if (c0951a == null || !c0951a.m6417d()) {
            return;
        }
        this.f3264y.m6416c();
        if (m4143r() || m4146u() || m4145t()) {
            m4068a(false, z);
        }
    }

    /* JADX INFO: renamed from: bk */
    private void m3988bk() {
        C0951a c0951a = this.f3264y;
        if (c0951a == null || c0951a.m6417d()) {
            return;
        }
        m4045X();
        this.f3252m.m4506l();
        this.f3248i.m4801x();
        m3994bq();
        this.f3264y.m6415b();
    }

    /* JADX INFO: renamed from: bl */
    private void m3989bl() {
        C1011i c1011iM6838p;
        ControlModeNotificationStripView controlModeNotificationStripView = this.mControlModeNotificationStripView;
        if (controlModeNotificationStripView == null || !controlModeNotificationStripView.isShown()) {
            return;
        }
        this.mControlModeNotificationStripView.m4194a(false);
        if (m4143r() || m4146u() || m4145t()) {
            this.f3248i.m4773a(m4029H(), isFullscreenMode(), this.f3199J.m4261j());
            if (m4083aK() && (c1011iM6838p = KeyboardSwitcher.getInstance().m6838p()) != null) {
                c1011iM6838p.m7042a(false);
            }
            if (this.f3252m.f3472h.m5855s()) {
                return;
            }
            this.f3244b.m4168a(false, false);
        }
    }

    /* JADX INFO: renamed from: bm */
    private void m3990bm() {
        ControlModeNotificationStripView controlModeNotificationStripView = this.mControlModeNotificationStripView;
        if (controlModeNotificationStripView == null || controlModeNotificationStripView.isShown()) {
            return;
        }
        m4045X();
        m4120c(false);
        this.f3248i.m4801x();
        m3994bq();
        this.mControlModeNotificationStripView.m4194a(true);
    }

    /* JADX INFO: renamed from: R */
    public void m4039R() {
        boolean z = !m4104as();
        m3975b(z, true);
        this.f3222ae.m6167b().m6114a(z, SystemClock.uptimeMillis());
    }

    /* JADX INFO: renamed from: S */
    public boolean m4040S() {
        if (!this.f3252m.f3470f.m4354g() && this.f3252m.f3468d.m4804b()) {
            mo4052a(-5, -5, -5, -1L, false);
            return false;
        }
        boolean zM4481b = this.f3252m.m4481b(this.f3247h.getCurrent());
        if (zM4481b) {
            m4034M();
            this.f3244b.m4161a(5);
        }
        return zM4481b;
    }

    /* JADX INFO: renamed from: T */
    public boolean m4041T() {
        Locale currentSubtypeLocale = this.f3199J.getCurrentSubtypeLocale();
        String displayName = currentSubtypeLocale.getDisplayName(currentSubtypeLocale);
        if (displayName == null || displayName.length() <= 0) {
            return false;
        }
        byte directionality = Character.getDirectionality(displayName.charAt(0));
        return directionality == 1 || directionality == 2;
    }

    /* JADX INFO: renamed from: U */
    public boolean m4042U() {
        boolean z = (super.onEvaluateInputViewShown() && !C0863ad.m5560o()) || C0863ad.m5543a(this.f3210U) || C0863ad.m5555j() || m3995br() || m4043V();
        C0863ad.m5539a(z);
        return z;
    }

    @Override // android.inputmethodservice.InputMethodService
    @SuppressLint({"MissingSuperCall"})
    public boolean onEvaluateInputViewShown() {
        return this.f3201L || !C0863ad.m5541a(this) || ((WindowManager) getSystemService("window")).getDefaultDisplay().getRotation() == 0 || m4043V();
    }

    /* JADX INFO: renamed from: V */
    public boolean m4043V() {
        return !NuanceSDK.DEVICE_VENICE.equals(Build.DEVICE) && (getResources().getConfiguration().orientation == 2);
    }

    /* JADX INFO: renamed from: W */
    public boolean m4044W() {
        boolean zM5179d = this.f3247h.getCurrent().m5179d();
        IBinder iBinder = getWindow().getWindow().getAttributes().token;
        return iBinder == null ? zM5179d : this.f3197H.m5880a(iBinder);
    }

    @Override // android.inputmethodservice.InputMethodService
    public boolean onShowInputRequested(int i, boolean z) {
        boolean zOnShowInputRequested = super.onShowInputRequested(i, z);
        if (!zOnShowInputRequested && onEvaluateInputViewShown() && (i & 1) == 0) {
            zOnShowInputRequested = C0863ad.m5540a();
        }
        C0861ab.m5530b(f3189g, "onShowInputRequested(): flags=" + i + " configChange=" + z + " show=" + zOnShowInputRequested);
        return zOnShowInputRequested;
    }

    /* JADX INFO: renamed from: X */
    public void m4045X() {
        C0960a c0960a = this.f3263x;
        if (c0960a != null) {
            c0960a.m6574c();
        }
        DiacriticsBar diacriticsBar = this.f3190A;
        if (diacriticsBar != null) {
            diacriticsBar.m6581d();
        }
        C1011i c1011iM6838p = this.f3198I.m6838p();
        if (c1011iM6838p == null || m4082aJ()) {
            return;
        }
        c1011iM6838p.m7048e();
    }

    /* JADX INFO: renamed from: d */
    public void m4124d(boolean z) {
        if (z) {
            return;
        }
        if (isInputViewShown()) {
            this.f3198I.m6807a(m4131h(), m4133i(), false, true);
        } else {
            this.f3244b.post(new Runnable() { // from class: com.blackberry.inputmethod.core.BlackBerryIME.9
                @Override // java.lang.Runnable
                public void run() {
                    BlackBerryIME.this.f3198I.m6807a(BlackBerryIME.this.m4131h(), BlackBerryIME.this.m4133i(), false, true);
                }
            });
        }
        if (m4145t()) {
            this.mCjkSuggestionsGridView.m5254a(false);
        }
        if (m4146u()) {
            this.mCjkSuggestionStripView.m5269c();
        }
        this.f3222ae.m6167b().m6127e();
    }

    @Override // com.blackberry.inputmethod.keyboard.KeyboardActionListener
    /* JADX INFO: renamed from: Y */
    public void mo4046Y() {
        m4066a("com.blackberry.inputmethod.TYPED_ALT_CHAR_VKB", (Bundle) null);
    }

    /* JADX INFO: renamed from: a */
    public void m4055a(int i, MotionEvent motionEvent, MotionEvent motionEvent2) {
        int actionIndex = motionEvent.getActionIndex();
        String str = "";
        boolean zM5542a = C0863ad.m5542a(motionEvent);
        if ((m4043V() || C0863ad.m5543a(this.f3210U)) && zM5542a) {
            return;
        }
        boolean zM5299a = false;
        if (i == -18) {
            m4075aC();
            float rawX = motionEvent.getRawX();
            float y = motionEvent.getY(actionIndex);
            float rawX2 = motionEvent2.getRawX();
            if (this.f3252m.m4488c()) {
                m4049a(rawX, y, rawX2);
                if (m4040S()) {
                    if (C0863ad.m5542a(motionEvent)) {
                        C1097e c1097eM7830d = this.f3220ac.m7830d(this);
                        if (c1097eM7830d != null) {
                            c1097eM7830d.m7751a(this);
                        }
                        str = "com.blackberry.inputmethod.SWIPE_DELETE_CKB";
                    } else {
                        C1107o c1107oM7840n = this.f3220ac.m7840n(this);
                        if (c1107oM7840n != null) {
                            c1107oM7840n.m7863a(this);
                        }
                        str = "com.blackberry.inputmethod.SWIPE_DELETE_VKB";
                    }
                    zM5299a = true;
                } else {
                    C0861ab.m5533d("IMEGesture", "Delete gesture at valid position did nothing!");
                }
            }
        } else if (i == -19 && m4146u() && m4099an().isShown()) {
            m4075aC();
            if (m4087ab() != null) {
                m4087ab().m6574c();
            }
            zM5299a = this.mCjkSuggestionStripView.m5270d();
        } else if (i == -19 && (!C0863ad.m5542a(motionEvent) || this.f3247h.getCurrent().f4161v)) {
            m4075aC();
            if (m4087ab() != null) {
                m4087ab().m6574c();
            }
            if (m4145t()) {
                this.mCjkSuggestionsGridView.m5254a(false);
            }
            if (m4146u()) {
                this.mCjkSuggestionStripView.m5269c();
            }
            if (C0863ad.m5542a(motionEvent)) {
                str = "com.blackberry.inputmethod.SWIPE_SYMBOLS_CKB";
                zM5299a = true;
            } else {
                str = "com.blackberry.inputmethod.SWIPE_SYMBOLS_VKB";
            }
            if (zM5299a) {
                this.f3251l.m5985j();
            }
            zM5299a = this.f3198I.m6807a(m4131h(), m4133i(), true, zM5299a);
        } else if (i == -17) {
            m4075aC();
            boolean zM5542a2 = C0863ad.m5542a(motionEvent);
            if (m4146u() && m4099an().isShown()) {
                float x = motionEvent.getX(actionIndex);
                float y2 = motionEvent.getY(actionIndex);
                C0861ab.m5530b(f3189g, "Swipe for prediction selection: starting at x " + x + ", y " + y2);
                zM5299a = m4099an().m5267a(x, y2);
            } else if (this.mSuggestionStripView.isShown()) {
                if (m4087ab() != null) {
                    m4087ab().m6574c();
                }
                MainKeyboardView mainKeyboardView = this.f3198I.getMainKeyboardView();
                if (mainKeyboardView != null) {
                    if (zM5542a2) {
                        if (mainKeyboardView.mo6317c()) {
                            m3972b(this.f3252m.m4510p());
                        }
                    } else if (mainKeyboardView.mo6325k()) {
                        m3972b(this.f3252m.m4510p());
                    }
                }
                float range = 0.0f;
                if (motionEvent.getDevice() != null && motionEvent.getDevice().getMotionRange(0) != null) {
                    range = motionEvent.getDevice().getMotionRange(0).getRange();
                }
                zM5299a = this.mSuggestionStripView.m5319a((motionEvent.getX(actionIndex) + 1.0f) / (range + 1.0f));
            } else if (m4144s() && m4101ap().isShown() && !zM5542a2) {
                float x2 = motionEvent.getX(actionIndex);
                float y3 = motionEvent.getY(actionIndex);
                C0861ab.m5530b(f3189g, "Swipe for prediction selection: starting at x " + x2 + ", y " + y3);
                zM5299a = m4101ap().m5299a(x2, y3, this.f3247h.getCurrent().f4085aU);
            }
            str = zM5542a2 ? "com.blackberry.inputmethod.SWIPE_PREDICT_CKB" : "com.blackberry.inputmethod.SWIPE_PREDICT_VKB";
        }
        if (zM5299a) {
            AudioAndHapticFeedbackManager.getInstance().performAudioFeedback(i);
        }
        if (!str.equals("")) {
            m4066a(str, (Bundle) null);
        }
        this.f3222ae.m6167b().m6100a(i, motionEvent);
    }

    /* JADX INFO: renamed from: a */
    public void m4066a(String str, Bundle bundle) {
        InputConnection currentInputConnection;
        if (!this.f3221ad.booleanValue() || (currentInputConnection = getCurrentInputConnection()) == null || str == null) {
            return;
        }
        currentInputConnection.performPrivateCommand(str, bundle);
    }

    /* JADX INFO: renamed from: Z */
    public C0919f m4047Z() {
        return this.f3251l;
    }

    /* JADX INFO: renamed from: aa */
    public boolean m4086aa() {
        return this.f3251l.m5989n();
    }

    /* JADX INFO: renamed from: ab */
    public C0960a m4087ab() {
        return this.f3263x;
    }

    /* JADX INFO: renamed from: ac */
    public KeyboardSwitcher m4088ac() {
        return this.f3198I;
    }

    /* JADX INFO: renamed from: ad */
    public boolean m4089ad() {
        C0960a c0960a = this.f3263x;
        return c0960a != null && c0960a.m6570a();
    }

    /* JADX INFO: renamed from: ae */
    public boolean m4090ae() {
        DiacriticsBar diacriticsBar = this.f3190A;
        return diacriticsBar != null && diacriticsBar.m6578a();
    }

    /* JADX INFO: renamed from: a */
    public boolean m4070a(MotionEvent motionEvent) {
        boolean zM5542a = C0863ad.m5542a(motionEvent);
        return (zM5542a && Settings.getInstance().getCurrent().m5187h() && m4092ag()) || (!zM5542a && Settings.getInstance().getCurrent().m5185g() && m4093ah());
    }

    /* JADX INFO: renamed from: af */
    public boolean m4091af() {
        return this.f3247h.getCurrent().f4160u;
    }

    /* JADX INFO: renamed from: ag */
    public boolean m4092ag() {
        MainKeyboardView mainKeyboardView = this.f3198I.getMainKeyboardView();
        return (mainKeyboardView == null || !mainKeyboardView.mo6317c() || C0860aa.m5508a() || C0860aa.m5514d()) ? false : true;
    }

    /* JADX INFO: renamed from: ah */
    public boolean m4093ah() {
        MainKeyboardView mainKeyboardView = this.f3198I.getMainKeyboardView();
        return (mainKeyboardView == null || !mainKeyboardView.mo6325k() || C0860aa.m5508a() || C0860aa.m5514d()) ? false : true;
    }

    /* JADX INFO: renamed from: ai */
    public boolean m4094ai() {
        MainKeyboardView mainKeyboardView = this.f3198I.getMainKeyboardView();
        return mainKeyboardView != null && mainKeyboardView.m6333s();
    }

    /* JADX INFO: renamed from: aj */
    public boolean m4095aj() {
        C0919f c0919fM4047Z = m4047Z();
        return (!c0919fM4047Z.m5989n() && c0919fM4047Z.m5983h(256)) && !c0919fM4047Z.m5993r();
    }

    /* JADX INFO: renamed from: ak */
    public long m4096ak() {
        return this.f3209T;
    }

    /* JADX INFO: renamed from: al */
    public C1105m m4097al() {
        return this.f3220ac;
    }

    /* JADX INFO: renamed from: am */
    public SuggestionStripView m4098am() {
        return this.mSuggestionStripView;
    }

    /* JADX INFO: renamed from: an */
    public CJKSuggestionStripView m4099an() {
        return this.mCjkSuggestionStripView;
    }

    /* JADX INFO: renamed from: ao */
    public CJKSuggestionGridView m4100ao() {
        return this.mCjkSuggestionsGridView;
    }

    /* JADX INFO: renamed from: ap */
    public FlickSuggestionView m4101ap() {
        return this.mFlickSuggestionView;
    }

    /* JADX INFO: renamed from: aq */
    public C0960a m4102aq() {
        return this.f3263x;
    }

    /* JADX INFO: renamed from: ar */
    public C0951a m4103ar() {
        return this.f3264y;
    }

    /* JADX INFO: renamed from: as */
    public boolean m4104as() {
        return this.f3208S;
    }

    /* JADX INFO: renamed from: at */
    public InputLogic m4105at() {
        return this.f3252m;
    }

    /* JADX INFO: renamed from: au */
    public C0912a m4106au() {
        return this.f3196G;
    }

    /* JADX INFO: renamed from: av */
    public C1008f m4107av() {
        return this.f3260u;
    }

    /* JADX INFO: renamed from: aw */
    public C1005c m4108aw() {
        return this.f3261v;
    }

    /* JADX INFO: renamed from: ax */
    public C0712n m4109ax() {
        return this.f3248i;
    }

    /* JADX INFO: renamed from: ay */
    public C1081c m4110ay() {
        return this.f3194E;
    }

    /* JADX INFO: renamed from: az */
    public C1079a m4111az() {
        return this.f3193D;
    }

    /* JADX INFO: renamed from: aA */
    public IMEGestureDetector m4073aA() {
        return this.f3207R;
    }

    /* JADX INFO: renamed from: a */
    public void m4049a(float f, float f2, float f3) {
        MainKeyboardView mainKeyboardView = this.f3198I.getMainKeyboardView();
        this.mDeleteAnimationView.setCurrentKeyboardHeight(mainKeyboardView.getHeight());
        this.mDeleteAnimationView.setSuggestionStripShown(this.mSuggestionStripView.isShown());
        this.mDeleteAnimationView.setCurrentKeyboardWidth(mainKeyboardView.getWidth());
        if (m4041T()) {
            this.mDeleteAnimationView.setImageResource(R.drawable.sym_keyboard_delete_rtl_holo_dark);
        } else {
            this.mDeleteAnimationView.setImageResource(R.drawable.sym_keyboard_delete_holo_dark);
        }
        this.mDeleteAnimationView.m4223a(f, f2, f3);
    }

    @Override // com.blackberry.inputmethod.p058d.InterfaceC0913b
    /* JADX INFO: renamed from: f */
    public void mo4128f(int i) {
        if (!m4089ad()) {
            m3991bn();
            this.f3252m.m4456a(this.f3247h.getCurrent(), i, m4095aj());
            m4066a("com.blackberry.inputmethod.MOVE_RIGHT_CKB", (Bundle) null);
        } else {
            for (int i2 = 0; i2 < i; i2++) {
                m4087ab().m6569a(true);
            }
        }
    }

    @Override // com.blackberry.inputmethod.p058d.InterfaceC0913b
    /* JADX INFO: renamed from: g */
    public void mo4130g(int i) {
        if (!m4089ad()) {
            m3991bn();
            this.f3252m.m4477b(this.f3247h.getCurrent(), i, m4095aj());
            m4066a("com.blackberry.inputmethod.MOVE_LEFT_CKB", (Bundle) null);
        } else {
            for (int i2 = 0; i2 < i; i2++) {
                m4087ab().m6569a(false);
            }
        }
    }

    @Override // com.blackberry.inputmethod.p058d.InterfaceC0913b
    /* JADX INFO: renamed from: h */
    public void mo4132h(int i) {
        if (m4089ad()) {
            return;
        }
        m3991bn();
        this.f3252m.m4447a(i, m4095aj());
        m4066a("com.blackberry.inputmethod.MOVE_UP_CKB", (Bundle) null);
    }

    @Override // com.blackberry.inputmethod.p058d.InterfaceC0913b
    /* JADX INFO: renamed from: i */
    public void mo4134i(int i) {
        if (m4089ad()) {
            return;
        }
        m3991bn();
        this.f3252m.m4475b(i, m4095aj());
        m4066a("com.blackberry.inputmethod.MOVE_DOWN_CKB", (Bundle) null);
    }

    /* JADX INFO: renamed from: bn */
    private void m3991bn() {
        if (!m4095aj()) {
            if (m4104as()) {
                this.f3251l.m5986k();
            }
            this.f3251l.m5978a(0, true);
        }
        if (m4081aI()) {
            return;
        }
        m3987bj();
    }

    @Override // com.blackberry.inputmethod.core.ControlModeNotificationStripView.InterfaceC0652a
    /* JADX INFO: renamed from: aB */
    public void mo4074aB() {
        m4075aC();
    }

    /* JADX INFO: renamed from: aC */
    public void m4075aC() {
        this.f3237at = false;
        this.f3233ap = false;
        m3989bl();
    }

    /* JADX INFO: renamed from: bo */
    private void m3992bo() {
        this.f3238au = false;
        this.f3234aq = false;
        this.f3233ap = false;
        this.f3237at = false;
    }

    @Override // com.blackberry.inputmethod.keyboard.autofillintegration.AutoFillIntegrator.b
    /* JADX INFO: renamed from: aD */
    public String mo4076aD() {
        return this.f3252m.m4507m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bp */
    public void m3993bp() {
        if (isInputViewShown()) {
            this.f3197H.getInputMethodManager().hideSoftInputFromInputMethod(getWindow().getWindow().getAttributes().token, 2);
        }
    }

    @Override // com.blackberry.inputmethod.core.suggestions.CJKSuggestionStripView.InterfaceC0822a
    /* JADX INFO: renamed from: aE */
    public void mo4077aE() {
        int visibility = this.mCjkSuggestionsGridView.getVisibility();
        this.f3248i.m4771a(visibility);
        if (visibility == 8) {
            this.f3198I.m6800a(m4131h(), m4133i());
            m3984bg();
        }
    }

    /* JADX INFO: renamed from: aF */
    public void m4078aF() {
        C1114r c1114rM7842p = this.f3220ac.m7842p(this);
        if (c1114rM7842p != null) {
            c1114rM7842p.m7900b(this);
        }
    }

    /* JADX INFO: renamed from: aG */
    public C0929b m4079aG() {
        return this.f3225ah;
    }

    /* JADX INFO: renamed from: a */
    public void m4057a(Context context) {
        C1011i c1011iM6838p;
        if (m4029H() || (c1011iM6838p = KeyboardSwitcher.getInstance().m6838p()) == null || !c1011iM6838p.m7049f()) {
            return;
        }
        c1011iM6838p.m7053j();
    }

    /* JADX INFO: renamed from: aH */
    public VoiceInput m4080aH() {
        return this.f3227aj;
    }

    /* JADX INFO: renamed from: aI */
    public boolean m4081aI() {
        KeyboardSwitcher keyboardSwitcher = this.f3198I;
        return keyboardSwitcher != null && keyboardSwitcher.m6816ai();
    }

    /* JADX INFO: renamed from: aJ */
    public boolean m4082aJ() {
        return this.f3248i.m4799v();
    }

    /* JADX INFO: renamed from: aK */
    public boolean m4083aK() {
        return this.f3248i.m4800w();
    }

    /* JADX INFO: renamed from: bq */
    private void m3994bq() {
        this.f3248i.m4781d();
    }

    /* JADX INFO: renamed from: br */
    private boolean m3995br() {
        return (!m4081aI() || this.f3198I.getEmojiPalettesView().mo6439k() || this.f3265z.mo6439k()) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public void m4063a(HandlerC1013k handlerC1013k) {
        this.f3205P = handlerC1013k;
    }

    /* JADX INFO: renamed from: aL */
    public void m4084aL() {
        this.f3248i.m4773a(m4029H(), isFullscreenMode(), this.f3199J.m4261j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m4007g(boolean z) {
        this.f3215Z = z;
    }

    /* JADX INFO: renamed from: aM */
    public void m4085aM() {
        this.f3245c.m5795a();
    }
}
