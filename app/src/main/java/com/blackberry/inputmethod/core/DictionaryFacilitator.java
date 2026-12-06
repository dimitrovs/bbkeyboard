package com.blackberry.inputmethod.core;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import com.blackberry.inputmethod.core.settings.SettingsValuesForSuggestion;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.core.utils.ExecutorUtils;
import com.blackberry.inputmethod.core.utils.SubtypeLocaleUtils;
import com.blackberry.inputmethod.core.utils.SuggestionResults;
import com.blackberry.inputmethod.keyboard.ProximityInfo;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.g */
/* JADX INFO: loaded from: classes.dex */
public class DictionaryFacilitator {

    /* JADX INFO: renamed from: a */
    public static final String TAG = "g";

    /* JADX INFO: renamed from: e */
    private static final String[] f3601e = {"main"};

    /* JADX INFO: renamed from: b */
    private Dictionaries mDictionaries = new Dictionaries();

    /* JADX INFO: renamed from: c */
    private volatile CountDownLatch mLatchForWaitingLoadingMainDictionary = new CountDownLatch(0);

    /* JADX INFO: renamed from: d */
    private final Object mLock = new Object();

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.g$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo4067a(boolean z);

        /* JADX INFO: renamed from: d */
        void mo4122d();
    }

    /* JADX INFO: renamed from: a */
    public void m4646a(String str) {
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.g$a */
    private static class Dictionaries {

        /* JADX INFO: renamed from: a */
        public final Locale mLocale;

        /* JADX INFO: renamed from: b */
        private Set<Locale> f3615b;

        /* JADX INFO: renamed from: c */
        private Dictionary mMainDict;

        public Dictionaries() {
            this.f3615b = null;
            this.mLocale = null;
        }

        public Dictionaries(Locale locale, Dictionary dictionary, Set<Locale> set) {
            this.f3615b = null;
            this.mLocale = locale;
            this.f3615b = set;
            setMainDict(dictionary);
        }

        /* JADX INFO: renamed from: a */
        public void setMainDict(Dictionary dictionary) {
            this.mMainDict = dictionary;
        }

        /* JADX INFO: renamed from: a */
        public void m4658a(Set<Locale> set) {
            this.f3615b = set;
        }

        /* JADX INFO: renamed from: a */
        public Dictionary getDict(String str) {
            if ("main".equals(str)) {
                return this.mMainDict;
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public void closeDict(String str) {
            Dictionary dictionary;
            if (!"main".equals(str) || (dictionary = this.mMainDict) == null) {
                return;
            }
            dictionary.close();
        }
    }

    /* JADX INFO: renamed from: a */
    public Locale getLocale() {
        return this.mDictionaries.mLocale;
    }

    /* JADX INFO: renamed from: a */
    public boolean m4648a(Context context, Locale locale, boolean z, boolean z2, boolean z3, b bVar) {
        return m4649a(context, locale, z, z2, z3, bVar, "");
    }

    /* JADX INFO: renamed from: a */
    public boolean m4649a(Context context, Locale locale, boolean z, boolean z2, boolean z3, b bVar, String str) {
        boolean z4 = !(locale == null || locale.equals(this.mDictionaries.mLocale)) || (locale == null && this.mDictionaries.mLocale != null);
        Set<Locale> setM4260i = SubtypeSwitcher.getInstance().m4260i();
        boolean z5 = (z4 || ((setM4260i != null && !setM4260i.equals(this.mDictionaries.f3615b)) || (setM4260i == null && this.mDictionaries.f3615b != null))) || z3;
        Dictionary dict = this.mDictionaries.getDict("main");
        if (dict != null && !z5) {
            z5 = !dict.isInitialized();
        }
        if (z5) {
            dict = null;
        }
        Dictionaries dictionaries = new Dictionaries(locale, dict, dict != null ? setM4260i : null);
        synchronized (this.mLock) {
            Dictionaries dictionaries2 = this.mDictionaries;
            this.mDictionaries = dictionaries;
            if (z5) {
                if (str.equals("spellcheck_")) {
                    Log.i(TAG, "creating a new spellchecker main dictionary");
                    this.mDictionaries.setMainDict(C0692h.m4661a(context, locale, true));
                } else {
                    Log.i(TAG, "creating a new predictions main dictionary");
                    m4641a(context, locale, bVar, dictionaries2);
                }
            }
        }
        return z5;
    }

    /* JADX INFO: renamed from: a */
    private void m4641a(final Context context, final Locale locale, final b bVar, final Dictionaries dictionaries) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.mLatchForWaitingLoadingMainDictionary = countDownLatch;
        ExecutorUtils.getExecutor("InitializeBinaryDictionary").execute(new Runnable() { // from class: com.blackberry.inputmethod.core.g.1
            @Override // java.lang.Runnable
            public void run() {
                dictionaries.closeDict("main");
                C0861ab.m5532c(DictionaryFacilitator.TAG, "Initializing main dictionary");
                Dictionary dictionaryM4660a = C0692h.m4660a(context, locale);
                synchronized (DictionaryFacilitator.this.mLock) {
                    if (DictionaryFacilitator.this.mDictionaries.mLocale != null && DictionaryFacilitator.this.mDictionaries.mLocale.equals(locale)) {
                        DictionaryFacilitator.this.mDictionaries.setMainDict(dictionaryM4660a);
                    } else {
                        dictionaryM4660a.close();
                    }
                }
                b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.mo4067a(DictionaryFacilitator.this.m4654d());
                }
                countDownLatch.countDown();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public boolean m4651a(final Set<Locale> set, boolean z, final b bVar) {
        if (set == null) {
            return false;
        }
        if (z) {
            ExecutorUtils.getExecutor("InitializeBinaryDictionary").execute(new Runnable() { // from class: com.blackberry.inputmethod.core.g.2
                @Override // java.lang.Runnable
                public void run() {
                    DictionaryFacilitator.this.m4651a(set, false, bVar);
                }
            });
        } else {
            Dictionary dictionaryM4653c = m4653c();
            if (dictionaryM4653c == null || !dictionaryM4653c.isInitialized()) {
                Log.w(TAG, "updateAdditionalLocales() needs an initialized main dictionary");
                return false;
            }
            if (dictionaryM4653c.mo4201a(set)) {
                this.mDictionaries.m4658a(set);
                if (bVar == null) {
                    return true;
                }
                bVar.mo4122d();
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public void m4652b() {
        Dictionaries dictionaries;
        synchronized (this.mLock) {
            dictionaries = this.mDictionaries;
            this.mDictionaries = new Dictionaries();
        }
        for (String str : f3601e) {
            dictionaries.closeDict(str);
        }
    }

    /* JADX INFO: renamed from: c */
    public Dictionary m4653c() {
        return this.mDictionaries.getDict("main");
    }

    /* JADX INFO: renamed from: d */
    public boolean m4654d() {
        Dictionary dict = this.mDictionaries.getDict("main");
        return dict != null && dict.isInitialized();
    }

    /* JADX INFO: renamed from: a */
    public void waitForLoadingMainDictionary(long j, TimeUnit timeUnit) throws InterruptedException {
        this.mLatchForWaitingLoadingMainDictionary.await(j, timeUnit);
    }

    @UsedForTesting
    public void waitForLoadingDictionariesForTesting(long j, TimeUnit timeUnit) throws InterruptedException {
        waitForLoadingMainDictionary(j, timeUnit);
    }

    /* JADX INFO: renamed from: a */
    public SuggestionResults getSuggestionResults(WordComposer wordComposer, PrevWordsInfo prevWordsInfo, ProximityInfo proximityInfo, SettingsValuesForSuggestion settingsValuesForSuggestion, int i) {
        ArrayList<SuggestedWords.SuggestedWordInfo> arrayListMo4196a;
        Dictionaries dictionaries = this.mDictionaries;
        SuggestionResults suggestionResults = new SuggestionResults(dictionaries.mLocale, SuggestedWords.m4282g(), prevWordsInfo.mPrevWordsInfo[0].mIsBeginningOfSentence);
        final float[] weightOfLangModelVsSpatialModel = {-1.0f};
        for (String str : f3601e) {
            Dictionary dict = dictionaries.getDict(str);
            if (dict != null && !SubtypeLocaleUtils.isNoLanguage(dictionaries.mLocale) && (arrayListMo4196a = dict.mo4196a(wordComposer, prevWordsInfo, settingsValuesForSuggestion, i)) != null) {
                suggestionResults.m5640a(arrayListMo4196a);
                if (suggestionResults.mRawSuggestions != null) {
                    suggestionResults.mRawSuggestions.addAll(arrayListMo4196a);
                }
            }
        }
        return suggestionResults;
    }

    /* JADX INFO: renamed from: a */
    public boolean isValidWord(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Dictionaries dictionaries = this.mDictionaries;
        if (dictionaries.mLocale == null) {
            return false;
        }
        String lowerCase = str.toLowerCase(dictionaries.mLocale);
        for (String str2 : f3601e) {
            Dictionary dict = dictionaries.getDict(str2);
            if (dict != null) {
                if (dict.m4199a(str)) {
                    return true;
                }
                if (z && dict.m4199a(lowerCase)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m4647a(boolean z) {
        Dictionary dict = this.mDictionaries.getDict("main");
        if (dict != null) {
            dict.mo4198a(z);
        }
    }
}
