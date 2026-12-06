package com.blackberry.inputmethod.core;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.inputmethodservice.InputMethodService;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.AsyncTask;
import android.os.Build;
import android.os.IBinder;
import android.os.LocaleList;
import android.util.Log;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import com.blackberry.inputmethod.compat.InputMethodSubtypeCompatUtils;
import com.blackberry.inputmethod.core.multilanguageinput.C0708c;
import com.blackberry.inputmethod.core.utils.C0860aa;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.core.utils.SubtypeLocaleUtils;
import com.blackberry.inputmethod.keyboard.KeyboardSwitcher;
import com.blackberry.inputmethod.keyboard.internal.LanguageOnSpacebarHelper;
import com.blackberry.keyboard.R;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.MissingResourceException;
import java.util.Set;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.aa */
/* JADX INFO: loaded from: classes.dex */
public final class SubtypeSwitcher {

    /* JADX INFO: renamed from: a */
    private static final String TAG = "aa";

    /* JADX INFO: renamed from: b */
    private static final SubtypeSwitcher sInstance = new SubtypeSwitcher();

    /* JADX INFO: renamed from: m */
    private static final InputMethodSubtype f3355m = InputMethodSubtypeCompatUtils.newInputMethodSubtype(R.string.subtype_no_language_qwerty, R.drawable.ic_ime_switcher_dark, "zz", "keyboard", "KeyboardLayoutSet=qwerty,AsciiCapable,EnabledWhenDefaultIsNotAsciiCapable,EmojiCapable", false, false, -572473389);

    /* JADX INFO: renamed from: n */
    private static final InputMethodSubtype f3356n = InputMethodSubtypeCompatUtils.newInputMethodSubtype(R.string.subtype_emoji, R.drawable.ic_ime_switcher_dark, "zz", "keyboard", "KeyboardLayoutSet=emoji,EmojiCapable", false, false, -678744368);

    /* JADX INFO: renamed from: c */
    private RichInputMethodManager mRichImm;

    /* JADX INFO: renamed from: d */
    private Resources mResources;

    /* JADX INFO: renamed from: f */
    private InputMethodInfo mShortcutInputMethodInfo;

    /* JADX INFO: renamed from: g */
    private InputMethodSubtype f3361g;

    /* JADX INFO: renamed from: h */
    private InputMethodSubtype f3362h;

    /* JADX INFO: renamed from: i */
    private InputMethodSubtype f3363i;

    /* JADX INFO: renamed from: j */
    private InputMethodSubtype f3364j;

    /* JADX INFO: renamed from: k */
    private boolean f3365k;

    /* JADX INFO: renamed from: e */
    private final LanguageOnSpacebarHelper mLanguageOnSpacebarHelper = new LanguageOnSpacebarHelper();

    /* JADX INFO: renamed from: l */
    private boolean f3366l = false;

    /* JADX INFO: renamed from: o */
    private InputMethodSubtype f3367o = null;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.aa$a */
    public enum a {
        DISABLED,
        ENABLED,
        READY
    }

    /* JADX INFO: renamed from: a */
    public static SubtypeSwitcher getInstance() {
        return sInstance;
    }

    /* JADX INFO: renamed from: c */
    private static void m4243c(Context context) {
        SubtypeLocaleUtils.m5616a(context);
        RichInputMethodManager.init(context);
    }

    /* JADX INFO: renamed from: a */
    public static void m4240a(Context context) {
        m4243c(context);
        sInstance.m4245e(context);
    }

    /* JADX INFO: renamed from: b */
    public static void m4242b(Context context) {
        m4243c(context);
        sInstance.m4244d(context);
    }

    private SubtypeSwitcher() {
    }

    /* JADX INFO: renamed from: d */
    private void m4244d(Context context) {
        if (this.mResources == null) {
            m4245e(context);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m4245e(Context context) {
        this.mResources = context.getResources();
        this.mRichImm = RichInputMethodManager.getInstance();
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        this.f3365k = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        onSubtypeChanged(this.mRichImm.getCurrentInputMethodSubtype(m4262k()));
        m4254c();
        this.f3366l = true;
    }

    /* JADX INFO: renamed from: b */
    public boolean m4252b() {
        return this.f3366l;
    }

    /* JADX INFO: renamed from: c */
    public void m4254c() {
        this.mLanguageOnSpacebarHelper.updateEnabledSubtypes(this.mRichImm.getMyEnabledInputMethodSubtypeList(true));
        m4247o();
    }

    /* JADX INFO: renamed from: o */
    private void m4247o() {
        Map<InputMethodInfo, List<InputMethodSubtype>> shortcutInputMethodsAndSubtypes;
        try {
            shortcutInputMethodsAndSubtypes = this.mRichImm.getInputMethodManager().getShortcutInputMethodsAndSubtypes();
        } catch (SecurityException e) {
            HashMap map = new HashMap();
            Log.i(TAG, "Caught SecurityException. Running as background user? Ignoring.", e);
            shortcutInputMethodsAndSubtypes = map;
        }
        this.mShortcutInputMethodInfo = null;
        this.f3362h = null;
        Iterator<InputMethodInfo> it = shortcutInputMethodsAndSubtypes.keySet().iterator();
        if (it.hasNext()) {
            InputMethodInfo next = it.next();
            List<InputMethodSubtype> list = shortcutInputMethodsAndSubtypes.get(next);
            this.mShortcutInputMethodInfo = next;
            this.f3362h = list.size() > 0 ? list.get(0) : null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void onSubtypeChanged(InputMethodSubtype inputMethodSubtype) {
        Locale subtypeLocale = SubtypeLocaleUtils.getSubtypeLocale(inputMethodSubtype);
        Locale locale = this.mResources.getConfiguration().locale;
        this.mLanguageOnSpacebarHelper.updateIsSystemLanguageSameAsInputLanguage(locale.equals(subtypeLocale) || (locale.getLanguage().equals(subtypeLocale.getLanguage()) && this.mRichImm.m5884b(inputMethodSubtype)));
        this.f3361g = inputMethodSubtype;
        m4247o();
    }

    /* JADX INFO: renamed from: a */
    public void switchToShortcutIME(InputMethodService inputMethodService) {
        InputMethodInfo inputMethodInfo = this.mShortcutInputMethodInfo;
        if (inputMethodInfo == null) {
            C0861ab.m5534e(TAG, "Voice Input IME cannot be launched because it is not initialized");
        } else {
            switchToTargetIME(inputMethodInfo.getId(), this.f3362h, inputMethodService);
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m4253b(InputMethodService inputMethodService) {
        IBinder iBinder;
        String strM4255d = m4255d();
        if (strM4255d.isEmpty() || (iBinder = inputMethodService.getWindow().getWindow().getAttributes().token) == null) {
            return false;
        }
        this.mRichImm.getInputMethodManager().setInputMethod(iBinder, strM4255d);
        return true;
    }

    /* JADX INFO: renamed from: d */
    public String m4255d() {
        for (InputMethodInfo inputMethodInfo : this.mRichImm.getInputMethodManager().getEnabledInputMethodList()) {
            if (inputMethodInfo.getId().endsWith("/.RapidInput")) {
                return inputMethodInfo.getId();
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    private void switchToTargetIME(final String str, final InputMethodSubtype inputMethodSubtype, InputMethodService inputMethodService) {
        final IBinder iBinder = inputMethodService.getWindow().getWindow().getAttributes().token;
        if (iBinder == null) {
            C0861ab.m5534e(TAG, "Unable to switch IME to [" + str + "] with subtype [" + inputMethodSubtype.getMode() + "] because window attributes are unavailable");
            return;
        }
        final InputMethodManager inputMethodManager = this.mRichImm.getInputMethodManager();
        new AsyncTask<Void, Void, Void>() { // from class: com.blackberry.inputmethod.core.aa.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void doInBackground(Void... voidArr) {
                try {
                    inputMethodManager.setInputMethodAndSubtype(iBinder, str, inputMethodSubtype);
                    return null;
                } catch (RuntimeException e) {
                    C0861ab.m5531b(SubtypeSwitcher.TAG, e, "Exception while invoking InputMethodManager.setInputMethodAndSubtype(" + iBinder + ", " + str + ", " + inputMethodSubtype.getMode() + ")");
                    return null;
                }
            }
        }.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    /* JADX INFO: renamed from: e */
    public boolean m4256e() {
        m4247o();
        InputMethodInfo inputMethodInfo = this.mShortcutInputMethodInfo;
        if (inputMethodInfo == null) {
            return false;
        }
        InputMethodSubtype inputMethodSubtype = this.f3362h;
        if (inputMethodSubtype == null) {
            return true;
        }
        return this.mRichImm.checkIfSubtypeBelongsToImeAndEnabled(inputMethodInfo, inputMethodSubtype);
    }

    /* JADX INFO: renamed from: f */
    public boolean m4257f() {
        m4247o();
        if (this.mShortcutInputMethodInfo == null) {
            return false;
        }
        InputMethodSubtype inputMethodSubtype = this.f3362h;
        if (inputMethodSubtype != null && inputMethodSubtype.containsExtraValueKey("requireNetworkConnectivity")) {
            return this.f3365k;
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public a m4258g() {
        if (!m4256e()) {
            return a.DISABLED;
        }
        InputMethodSubtype inputMethodSubtype = this.f3362h;
        if (inputMethodSubtype == null) {
            return a.READY;
        }
        if (inputMethodSubtype.containsExtraValueKey("requireNetworkConnectivity")) {
            return this.f3365k ? a.READY : a.ENABLED;
        }
        return a.READY;
    }

    /* JADX INFO: renamed from: a */
    public void onNetworkStateChanged(Intent intent) {
        this.f3365k = !intent.getBooleanExtra("noConnectivity", false);
        KeyboardSwitcher.getInstance().m6794X();
    }

    /* JADX INFO: renamed from: a */
    public boolean m4251a(Context context, LocaleList localeList) {
        if (Build.VERSION.SDK_INT < 24 || !C0708c.m4748a(context)) {
            return false;
        }
        Locale currentSubtypeLocale = getCurrentSubtypeLocale();
        for (int i = 0; i < localeList.size(); i++) {
            try {
                if (currentSubtypeLocale.getISO3Language().equals(localeList.get(i).getISO3Language())) {
                    return false;
                }
            } catch (MissingResourceException unused) {
                C0861ab.m5532c(TAG, "The active locale or system locale doesn't have a 3 letter region code to compare so assume it is correct.");
                return false;
            }
        }
        C0861ab.m5532c(TAG, "The currently active locale " + currentSubtypeLocale + " and system locales " + localeList + " do not match therefore we need to remove the active keyboard locale.");
        return true;
    }

    @UsedForTesting
    public void forceSubtype(InputMethodSubtype inputMethodSubtype) {
        this.f3367o = inputMethodSubtype;
    }

    /* JADX INFO: renamed from: h */
    public Locale getCurrentSubtypeLocale() {
        InputMethodSubtype inputMethodSubtype = this.f3367o;
        if (inputMethodSubtype != null) {
            return C0860aa.m5507a(inputMethodSubtype.getLocale());
        }
        return SubtypeLocaleUtils.getSubtypeLocale(m4261j());
    }

    /* JADX INFO: renamed from: i */
    public Set<Locale> m4260i() {
        return SubtypeLocaleUtils.getAdditionalLocalesFromSubtype(m4261j());
    }

    /* JADX INFO: renamed from: j */
    public InputMethodSubtype m4261j() {
        InputMethodSubtype inputMethodSubtype = this.f3367o;
        return inputMethodSubtype != null ? inputMethodSubtype : this.f3361g;
    }

    /* JADX INFO: renamed from: k */
    public InputMethodSubtype m4262k() {
        if (this.f3363i == null) {
            this.f3363i = this.mRichImm.findSubtypeByLocaleAndKeyboardLayoutSet("zz", "qwerty");
        }
        InputMethodSubtype inputMethodSubtype = this.f3363i;
        if (inputMethodSubtype != null) {
            return inputMethodSubtype;
        }
        Log.w(TAG, "Can't find any language with QWERTY subtype");
        Log.w(TAG, "No input method subtype found; returning dummy subtype: " + f3355m);
        return f3355m;
    }

    /* JADX INFO: renamed from: l */
    public InputMethodSubtype m4263l() {
        if (this.f3364j == null) {
            this.f3364j = this.mRichImm.findSubtypeByLocaleAndKeyboardLayoutSet("zz", "emoji");
        }
        InputMethodSubtype inputMethodSubtype = this.f3364j;
        if (inputMethodSubtype != null) {
            return inputMethodSubtype;
        }
        Log.w(TAG, "Can't find emoji subtype");
        Log.w(TAG, "No input method subtype found; returning dummy subtype: " + f3356n);
        return f3356n;
    }

    /* JADX INFO: renamed from: m */
    public String m4264m() {
        return SubtypeLocaleUtils.m5632g(m4261j());
    }
}
