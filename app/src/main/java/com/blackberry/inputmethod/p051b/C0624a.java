package com.blackberry.inputmethod.p051b;

import android.content.Context;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.view.inputmethod.EditorInfo;
import com.blackberry.basl.BASL;
import com.blackberry.basl.CompletionListener;
import com.blackberry.basl.DictionaryWord;
import com.blackberry.basl.LearnedWordsListener;
import com.blackberry.basl.PersonalDictionaryUtil;
import com.blackberry.basl.PersonalWord;
import com.blackberry.basl.WordSubstitution;
import com.blackberry.basl.exception.AudAddException;
import com.blackberry.basl.exception.AudDeleteException;
import com.blackberry.basl.exception.InitialisationIncompleteException;
import com.blackberry.basl.exception.KeyAlreadyDefinedException;
import com.blackberry.basl.exception.KeyNotFoundException;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import com.blackberry.inputmethod.core.C0732s;
import com.blackberry.inputmethod.core.permissions.C0719a;
import com.blackberry.inputmethod.core.permissions.C0721c;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.settings.SettingsValues;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.core.utils.C0902v;
import com.blackberry.keyboard.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.blackberry.inputmethod.b.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0624a {

    /* JADX INFO: renamed from: a */
    private static final String f3092a = "a";

    /* JADX INFO: renamed from: b */
    private static volatile C0624a f3093b;

    /* JADX INFO: renamed from: c */
    private volatile BASL mBasl;

    /* JADX INFO: renamed from: d */
    private volatile PersonalDictionaryUtil f3095d;

    /* JADX INFO: renamed from: e */
    private final Object f3096e = new Object();

    /* JADX INFO: renamed from: f */
    private AtomicBoolean f3097f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g */
    private volatile boolean f3098g = false;

    /* JADX INFO: renamed from: h */
    private boolean f3099h = false;

    /* JADX INFO: renamed from: i */
    private final ExecutorService f3100i = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: j */
    private boolean f3101j = false;

    /* JADX INFO: renamed from: k */
    private boolean f3102k = false;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.b.a$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo3866a(List<String> list);
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.b.a$b */
    public enum b {
        NO_CAPS,
        FIRST_LETTER_CAPS,
        ALL_CAPS
    }

    private C0624a() {
    }

    /* JADX INFO: renamed from: k */
    private static void m3839k() {
        f3093b = null;
    }

    /* JADX INFO: renamed from: a */
    public static void m3825a() {
        if (f3093b == null) {
            return;
        }
        f3093b.m3863h();
    }

    /* JADX INFO: renamed from: b */
    public static C0624a m3831b() {
        C0624a c0624a = f3093b;
        if (c0624a == null) {
            synchronized (C0624a.class) {
                c0624a = f3093b;
                if (c0624a == null) {
                    c0624a = new C0624a();
                    f3093b = c0624a;
                }
            }
        }
        return c0624a;
    }

    /* JADX INFO: renamed from: a */
    public void m3848a(Context context, List<Locale> list) {
        m3826a(context, list, true);
    }

    /* JADX INFO: renamed from: a */
    private void m3826a(final Context context, final List<Locale> list, final boolean z) {
        Iterator<Locale> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                NullPointerException nullPointerException = new NullPointerException();
                C0861ab.m5531b(f3092a, nullPointerException, "Null locale, initialisation or switch task rejected");
                throw nullPointerException;
            }
        }
        C0861ab.m5530b(f3092a, "doInitialiseOrSwitchLanguages");
        try {
            this.f3100i.submit(new Thread() { // from class: com.blackberry.inputmethod.b.a.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    if (C0624a.this.f3097f.compareAndSet(false, true)) {
                        C0624a.this.m3832b(context, list, z);
                        return;
                    }
                    if (z) {
                        C0624a.this.m3840l();
                    }
                    C0624a.this.m3829a((List<Locale>) list);
                }
            });
        } catch (RejectedExecutionException e) {
            C0861ab.m5534e(f3092a, "Initialisation or switch task rejected: " + e.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m3832b(Context context, List<Locale> list, final boolean z) {
        try {
            C0861ab.m5530b(f3092a, "Initialising BASL and PDU");
            this.mBasl = BASL.getInstance(C0732s.m4875a(), context, context.getFilesDir());
            this.f3095d = this.mBasl.getPersonalDictionaryUtil("substitution_macros", "primary-model");
            this.f3101j = C0721c.m4832b(context, "com.blackberry.pim.permission.READ_MESSAGES");
            this.f3095d.load(list, new CompletionListener() { // from class: com.blackberry.inputmethod.b.a.2
                @Override // com.blackberry.basl.CompletionListener
                public void complete(boolean z2) {
                    C0861ab.m5530b(C0624a.f3092a, "Load complete: " + z2);
                    if (z2) {
                        C0624a.this.m3841m();
                        if (z) {
                            C0624a.this.m3840l();
                            return;
                        }
                        return;
                    }
                    C0624a.this.f3097f.set(false);
                }
            }, false, false);
        } catch (IOException e) {
            this.f3097f.set(false);
            C0861ab.m5534e(f3092a, "IOException in doInitBasl(): " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m3840l() {
        if (!m3858c()) {
            C0861ab.m5530b(f3092a, "Not loaded - not registering observer");
            return;
        }
        try {
            this.f3095d.registerAudContentObserver();
        } catch (InitialisationIncompleteException e) {
            C0861ab.m5530b(f3092a, "registerAudContentObserver() got " + e.toString());
        } catch (SecurityException e2) {
            C0861ab.m5530b(f3092a, "registerAudContentObserver() got " + e2.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m3829a(List<Locale> list) {
        C0861ab.m5530b(f3092a, "Switching languages");
        this.f3095d.switchInputLanguages(list, new CompletionListener() { // from class: com.blackberry.inputmethod.b.a.3
            @Override // com.blackberry.basl.CompletionListener
            public void complete(boolean z) {
                C0861ab.m5530b(C0624a.f3092a, "Language switch completed: " + z);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    boolean m3858c() {
        return this.f3098g;
    }

    /* JADX INFO: renamed from: d */
    public PersonalDictionaryUtil m3859d() {
        return this.f3095d;
    }

    /* JADX INFO: renamed from: e */
    public Map<String, WordSubstitution> m3860e() {
        if (this.f3095d == null) {
            return null;
        }
        return this.f3095d.getWordSubstitutions();
    }

    /* JADX INFO: renamed from: a */
    public void m3850a(String str, String str2) {
        if (!m3858c()) {
            C0861ab.m5534e(f3092a, "BASL and PDU not loaded");
            return;
        }
        try {
            WordSubstitution wordSubstitution = this.f3095d.getWordSubstitutions().get(str);
            if (wordSubstitution != null) {
                this.f3095d.remove(wordSubstitution);
            }
        } catch (KeyNotFoundException unused) {
            C0861ab.m5534e(f3092a, "Not Found when trying to delete word substitution");
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m3853a(String str, String str2, String str3, String str4, String str5, boolean z) {
        if (!m3858c()) {
            C0861ab.m5534e(f3092a, "BASL and PDU not loaded");
            return false;
        }
        WordSubstitution wordSubstitution = TextUtils.isEmpty(str2) ? null : this.f3095d.getWordSubstitutions().get(str2);
        if (!TextUtils.isEmpty(str4)) {
            try {
                WordSubstitution wordSubstitutionCreateUserSubstitution = WordSubstitution.createUserSubstitution(str5.equals("") ? "all" : str5, str4, str3, !z);
                if (wordSubstitution != null) {
                    this.f3095d.update(wordSubstitution, wordSubstitutionCreateUserSubstitution);
                } else {
                    m3854a(str3, str4, str5, z);
                }
            } catch (AudAddException | AudDeleteException | KeyAlreadyDefinedException | KeyNotFoundException | IllegalArgumentException unused) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m3854a(String str, String str2, String str3, boolean z) {
        if (!m3858c()) {
            C0861ab.m5534e(f3092a, "BASL and PDU not loaded");
            return false;
        }
        if (str3.equals("")) {
            str3 = "all";
        }
        try {
            this.f3095d.add(WordSubstitution.createUserSubstitution(str3, str2, str, !z));
            return true;
        } catch (AudAddException | KeyAlreadyDefinedException | IllegalArgumentException unused) {
            return false;
        } catch (InitialisationIncompleteException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m3855a(String str, String str2, boolean z) {
        if (!m3858c()) {
            C0861ab.m5534e(f3092a, "BASL and PDU not loaded");
            return false;
        }
        try {
            this.f3095d.add(WordSubstitution.createUserSubstitution("all", str, str2, !z));
            return true;
        } catch (AudAddException e) {
            C0861ab.m5531b(f3092a, e, "BASL sync new word substitution, AudAddException");
            return false;
        } catch (InitialisationIncompleteException e2) {
            C0861ab.m5531b(f3092a, e2, "BASL sync new word substitution,InitialisationIncompleteException");
            return false;
        } catch (KeyAlreadyDefinedException e3) {
            C0861ab.m5528a(f3092a, e3, "BASL sync new word substitution, key already defined");
            return false;
        } catch (IllegalArgumentException e4) {
            C0861ab.m5531b(f3092a, e4, "BASL sync new word substitution, IllegalArgumentException");
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m3849a(final a aVar, boolean z) {
        LearnedWordsListener learnedWordsListener = new LearnedWordsListener() { // from class: com.blackberry.inputmethod.b.a.4
            @Override // com.blackberry.basl.LearnedWordsListener
            public void complete(List<String> list) {
                aVar.mo3866a(list);
            }
        };
        if (!m3858c()) {
            C0861ab.m5534e(f3092a, "BASL and PDU not loaded - returning empty list");
            learnedWordsListener.complete(new ArrayList(0));
        } else {
            synchronized (this.f3096e) {
                if (this.mBasl != null) {
                    this.mBasl.getLearnedWordsUtil("primary-model").getLearnedWords(learnedWordsListener, z);
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public Map<String, PersonalWord> m3861f() {
        Map<String, PersonalWord> personalDictionary;
        if (!m3858c()) {
            C0861ab.m5534e(f3092a, "BASL and PDU not loaded");
            return null;
        }
        synchronized (this.f3096e) {
            personalDictionary = this.f3095d.getPersonalDictionary();
        }
        return personalDictionary;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public void m3841m() {
        synchronized (this.f3096e) {
            this.f3098g = true;
            if (this.f3099h) {
                m3842n();
                m3843o();
            }
        }
    }

    /* JADX INFO: renamed from: n */
    private void m3842n() {
        try {
            this.f3095d.syncAudDifferencesToBasl();
        } catch (InitialisationIncompleteException unused) {
            C0861ab.m5530b(f3092a, "PersonalDictionaryUtil not initialised");
        }
    }

    /* JADX INFO: renamed from: g */
    public void m3862g() {
        synchronized (this.f3096e) {
            if (!this.f3098g) {
                C0861ab.m5534e(f3092a, "BASL and PDU not loaded - cannot save");
            } else {
                this.f3095d.save(new CompletionListener() { // from class: com.blackberry.inputmethod.b.a.5
                    @Override // com.blackberry.basl.CompletionListener
                    public void complete(boolean z) {
                        C0861ab.m5530b(C0624a.f3092a, "Save complete: " + z);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public void m3863h() {
        synchronized (this.f3096e) {
            this.f3098g = false;
            this.f3100i.shutdown();
            if (this.mBasl != null) {
                this.mBasl.shutDown(true);
                this.mBasl = null;
            }
            m3839k();
        }
    }

    @UsedForTesting
    BASL getBasl() {
        return this.mBasl;
    }

    /* JADX INFO: renamed from: a */
    public void m3852a(boolean z) {
        if (!m3858c()) {
            C0861ab.m5534e(f3092a, "BASL and PDU not loaded");
            return;
        }
        synchronized (this.f3096e) {
            if (this.mBasl != null) {
                if (z && this.f3101j) {
                    this.mBasl.startOutOfTheBoxLearning("primary-model");
                } else {
                    this.mBasl.stopOutOfTheBoxLearning();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public void m3843o() {
        SettingsValues current;
        if (!m3858c()) {
            C0861ab.m5534e(f3092a, "BASL and PDU not loaded");
            return;
        }
        if (this.f3101j) {
            synchronized (this.f3096e) {
                if (this.mBasl != null && (current = Settings.getInstance().getCurrent()) != null && current.f4048K && current.mUsePersonalizedDicts) {
                    this.mBasl.startOutOfTheBoxLearning("primary-model");
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public String m3845a(String str, b bVar, Locale locale) {
        PersonalDictionaryUtil.CapsMode capsMode;
        if (!m3858c()) {
            C0861ab.m5534e(f3092a, "BASL and PDU not loaded - returning verbatim!");
            return str;
        }
        switch (bVar) {
            case NO_CAPS:
                capsMode = PersonalDictionaryUtil.CapsMode.NO_CAPS;
                break;
            case FIRST_LETTER_CAPS:
                capsMode = PersonalDictionaryUtil.CapsMode.FIRST_LETTER_CAPS;
                break;
            case ALL_CAPS:
                capsMode = PersonalDictionaryUtil.CapsMode.ALL_CAPS;
                break;
            default:
                capsMode = null;
                break;
        }
        return this.f3095d.getWordSubstitutionForInput(str, capsMode, locale);
    }

    /* JADX INFO: renamed from: i */
    public void m3864i() {
        synchronized (this.f3096e) {
            if (this.mBasl != null) {
                this.mBasl.stopOutOfTheBoxLearning();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m3847a(final Context context, EditorInfo editorInfo) {
        if (C0721c.m4832b(context, "com.blackberry.pim.permission.READ_MESSAGES")) {
            m3843o();
            return;
        }
        if (this.f3101j || this.f3102k || !"com.blackberry.hub".equals(editorInfo.packageName) || !C0902v.m5777j(editorInfo.inputType)) {
            return;
        }
        this.f3102k = true;
        new C0719a(context, new C0719a.b() { // from class: com.blackberry.inputmethod.b.a.6
            @Override // com.blackberry.inputmethod.core.permissions.C0719a.b
            /* JADX INFO: renamed from: a */
            public void mo3865a(String str, C0719a.c cVar) {
                C0624a.this.f3101j = cVar == C0719a.c.PERMISSION_GRANTED;
                if (C0624a.this.f3101j) {
                    Settings.m5006d(PreferenceManager.getDefaultSharedPreferences(context));
                    C0624a.this.m3843o();
                }
                C0624a.this.f3102k = cVar != C0719a.c.OTHER;
            }
        }).m4819a("com.blackberry.pim.permission.READ_MESSAGES", context.getString(R.string.OOBL_read_messages_permission_rationale));
    }

    /* JADX INFO: renamed from: a */
    public void m3851a(Locale locale) {
        if (locale.getLanguage().equals("en")) {
            if (!m3858c()) {
                C0861ab.m5534e(f3092a, "BASL and PDU not loaded");
                return;
            }
            synchronized (this.f3096e) {
                if (!this.f3095d.getWordSubstitutions().containsKey("i")) {
                    m3854a("I", "i", locale.toString(), true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public DictionaryWord m3844a(Object obj) {
        return (DictionaryWord) obj;
    }

    /* JADX INFO: renamed from: b */
    public String m3856b(Object obj) {
        return m3844a(obj).getWord();
    }

    /* JADX INFO: renamed from: c */
    public String m3857c(Object obj) {
        DictionaryWord dictionaryWordM3844a = m3844a(obj);
        if (dictionaryWordM3844a instanceof WordSubstitution) {
            return ((WordSubstitution) dictionaryWordM3844a).getKey();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public List<DictionaryWord> m3846a(String str, boolean z) {
        Map<String, ? extends DictionaryWord> personalDictionary;
        PersonalDictionaryUtil personalDictionaryUtilM3859d = m3859d();
        ArrayList arrayList = new ArrayList();
        if (personalDictionaryUtilM3859d != null) {
            if (z) {
                personalDictionary = personalDictionaryUtilM3859d.getWordSubstitutions();
            } else {
                personalDictionary = personalDictionaryUtilM3859d.getPersonalDictionary();
            }
            for (DictionaryWord dictionaryWord : personalDictionary.values()) {
                if (dictionaryWord.getLocale().toString().equals(str) || (str.equals("") && dictionaryWord.getLocale().equals("all"))) {
                    arrayList.add(dictionaryWord);
                }
            }
        }
        return arrayList;
    }
}
