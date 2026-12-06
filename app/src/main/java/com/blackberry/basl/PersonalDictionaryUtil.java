package com.blackberry.basl;

import android.content.Context;
import com.blackberry.basl.exception.AudAddException;
import com.blackberry.basl.exception.AudDeleteException;
import com.blackberry.basl.exception.AudLocaleException;
import com.blackberry.basl.exception.InitialisationIncompleteException;
import com.blackberry.basl.exception.KeyAlreadyDefinedException;
import com.blackberry.basl.exception.KeyNotFoundException;
import com.blackberry.basl.exception.TermAlreadyDefinedException;
import com.blackberry.basl.exception.TermNotFoundException;
import com.blackberry.nuanceshim.NuanceSDK;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSortedMap;
import com.google.common.collect.Lists;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class PersonalDictionaryUtil {
    private static final String TAG = "PersonalDictionaryUtil";
    private AudContentObserver mAudContentObserver;
    private AudSyncer mAudSyncer;
    private final Context mContext;
    private NuanceSDK mNuanceSDK;
    private File mPduDir;
    private String mResourceDir;
    private static final Object CACHED_ENABLED_WS_LOCK = new Object();
    private static volatile PersonalDictionaryUtil sInstance = null;
    static final String PERSONAL_DICTIONARY_UTIL_DIR = File.separator + "com.blackberry.basl.pdu";
    private static final Object mObserverLock = new Object();
    private final ExecutorService mExecutor = Executors.newSingleThreadExecutor();
    private final TreeMap<String, WordSubstitution> mEnabledWordSubstitutions = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
    private Map<String, WordSubstitution> mCachedEnabledWordSubstitutions = new TreeMap(String.CASE_INSENSITIVE_ORDER);
    private final LocaleWordSubstitutionMap mAllUserWordSubstitutions = new LocaleWordSubstitutionMap("substitutions");
    private final LocaleWordSubstitutionMap mDeletedDefaultWordSubstitutions = new LocaleWordSubstitutionMap("deleted_substitutions");
    private final PersonalWordsMap mPersonalWords = new PersonalWordsMap("personal_words");
    private final ArrayList<Locale> mLastActiveLocales = new ArrayList<>();
    private volatile boolean mLoadComplete = false;
    private boolean mSyncDefaultWsToAud = true;

    public enum CapsMode {
        NO_CAPS,
        FIRST_LETTER_CAPS,
        ALL_CAPS
    }

    PersonalDictionaryUtil(Context context, String str, String str2, NuanceSDK nuanceSDK) throws IOException {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(str);
        Preconditions.checkArgument(!str.isEmpty(), "baseDir should not be empty");
        Preconditions.checkNotNull(str2);
        Preconditions.checkArgument(true ^ str2.isEmpty(), "resourceDir should not be empty");
        setupPduDir(str);
        this.mContext = context;
        this.mResourceDir = str2;
        this.mAudSyncer = AudSyncer.getInstance();
        this.mNuanceSDK = nuanceSDK;
    }

    static PersonalDictionaryUtil getInstance(Context context, String str, String str2, NuanceSDK nuanceSDK) throws IOException {
        PersonalDictionaryUtil personalDictionaryUtil = sInstance;
        if (personalDictionaryUtil == null) {
            synchronized (PersonalDictionaryUtil.class) {
                personalDictionaryUtil = sInstance;
                if (personalDictionaryUtil == null) {
                    personalDictionaryUtil = new PersonalDictionaryUtil(context, str, str2, nuanceSDK);
                    sInstance = personalDictionaryUtil;
                }
            }
        }
        return personalDictionaryUtil;
    }

    @VisibleForTesting
    void enableDefaultWsSync(boolean z) {
        this.mSyncDefaultWsToAud = z;
    }

    void shutDown(boolean z) {
        unregisterAudContentObserver();
        sInstance = null;
        ThreadUtils.shutDownExecutor(z, this.mExecutor);
    }

    void setupPduDir(String str) throws IOException {
        this.mPduDir = new File(str, PERSONAL_DICTIONARY_UTIL_DIR);
        this.mPduDir.mkdirs();
        if (this.mPduDir.isDirectory()) {
            return;
        }
        throw new IOException("Could not create personal dictionary directory: " + this.mPduDir.getPath());
    }

    public Map<String, WordSubstitution> getWordSubstitutions() {
        Map<String, WordSubstitution> mapUnmodifiableMap;
        synchronized (CACHED_ENABLED_WS_LOCK) {
            mapUnmodifiableMap = Collections.unmodifiableMap(this.mCachedEnabledWordSubstitutions);
        }
        return mapUnmodifiableMap;
    }

    public Map<String, PersonalWord> getPersonalDictionary() {
        return Collections.unmodifiableMap(this.mPersonalWords.getBackingMap());
    }

    @VisibleForTesting
    void setLoadComplete(boolean z) {
        this.mLoadComplete = z;
    }

    @VisibleForTesting
    Map<String, TreeMap<String, WordSubstitution>> getDeletedMapForTest() {
        return this.mDeletedDefaultWordSubstitutions.getBackingMap();
    }

    @VisibleForTesting
    Map<String, TreeMap<String, WordSubstitution>> getAllUserWordSubstitutions() {
        return this.mAllUserWordSubstitutions.getBackingMap();
    }

    @VisibleForTesting
    void setAllDataNotDirty() {
        this.mAllUserWordSubstitutions.setDirty(false);
        this.mDeletedDefaultWordSubstitutions.setDirty(false);
        this.mPersonalWords.setDirty(false);
    }

    @VisibleForTesting
    boolean isAllUserWsMapDirty() {
        return this.mAllUserWordSubstitutions.isDirty();
    }

    @VisibleForTesting
    boolean isDeletedDefaultWsMapDirty() {
        return this.mDeletedDefaultWordSubstitutions.isDirty();
    }

    @VisibleForTesting
    boolean isPersonalWordsDirty() {
        return this.mPersonalWords.isDirty();
    }

    HashMap<String, TreeMap<String, WordSubstitution>> getAllUserAndEnabledDefaultWs() {
        HashMap<String, TreeMap<String, WordSubstitution>> map = new HashMap<>();
        Set<String> deletedDefaultWsKeys;
        List<Locale> immutableLastActiveLocales;
        AudSyncer.AUD_SYNC_LOCK.lock();
        try {
            deletedDefaultWsKeys = getDeletedDefaultWsKeys();
            immutableLastActiveLocales = getImmutableLastActiveLocales();
            LogUtil.m3602d(TAG, "Currently active locales: " + immutableLastActiveLocales);
            Map<String, TreeMap<String, WordSubstitution>> backingMap = this.mAllUserWordSubstitutions.getBackingMap();
            for (String str : backingMap.keySet()) {
                if (BaslConstants.LOCALE_ALL.equals(str) || LocaleUtil.isLocaleStringInLocaleList(immutableLastActiveLocales, str)) {
                    map.put(str, backingMap.get(str));
                }
            }
        } finally {
            AudSyncer.AUD_SYNC_LOCK.unlock();
        }
        for (WordSubstitution wordSubstitution : DefaultWSLoader.load(this.mContext, this.mResourceDir, immutableLastActiveLocales, deletedDefaultWsKeys, true).values()) {
            String locale = wordSubstitution.getLocale();
            String key = wordSubstitution.getKey();
            TreeMap<String, WordSubstitution> treeMap = map.get(locale);
            if (treeMap == null) {
                TreeMap<String, WordSubstitution> treeMap2 = new TreeMap<>();
                map.put(locale, treeMap2);
                treeMap2.put(key, wordSubstitution);
            } else if (!treeMap.containsKey(key)) {
                treeMap.put(key, wordSubstitution);
            }
        }
        return map;
    }

    @VisibleForTesting
    Map<String, WordSubstitution> getEnabledWSMapForTest() {
        return this.mEnabledWordSubstitutions;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void verifyLoadingComplete() throws InitialisationIncompleteException {
        if (!this.mLoadComplete) {
            throw new InitialisationIncompleteException();
        }
    }

    private void addWsToAllUserMap(WordSubstitution wordSubstitution) {
        if (wordSubstitution.getType() == WordSubstitution.Type.DEFAULT) {
            LogUtil.m3602d(TAG, "Default types should not be serialised");
        } else {
            this.mAllUserWordSubstitutions.put(wordSubstitution);
        }
    }

    private void removeFromAllUserWsMapIfUserType(WordSubstitution wordSubstitution) throws KeyNotFoundException {
        if (!wordSubstitution.getType().equals(WordSubstitution.Type.USER)) {
            LogUtil.m3602d(TAG, "WordSubstitution is not user type");
            return;
        }
        String key = wordSubstitution.getKey();
        String locale = wordSubstitution.getLocale();
        if (this.mAllUserWordSubstitutions.removeIfPresent(wordSubstitution)) {
            return;
        }
        throw new KeyNotFoundException(key + " not found in " + locale);
    }

    private void enableUserSubstitutions(List<Locale> list) {
        enableUserSubstitutionsForLocales(list);
        enableUserSubstitutionsForLocales(Lists.newArrayList(new Locale(BaslConstants.LOCALE_ALL)));
    }

    private void enableUserSubstitutionsForLocales(List<Locale> list) {
        for (WordSubstitution wordSubstitution : this.mAllUserWordSubstitutions.getWordSubstitutionsSet(list)) {
            String key = wordSubstitution.getKey();
            if (!this.mEnabledWordSubstitutions.containsKey(key)) {
                this.mEnabledWordSubstitutions.put(key, wordSubstitution);
            }
        }
    }

    void addToBasl(PersonalWord personalWord, boolean z) throws InitialisationIncompleteException, TermAlreadyDefinedException {
        doAddToBasl(personalWord, z, true);
    }

    private void addToBaslNotSdk(PersonalWord personalWord) throws InitialisationIncompleteException, TermAlreadyDefinedException {
        doAddToBasl(personalWord, false, false);
    }

    private void doAddToBasl(PersonalWord personalWord, boolean z, boolean z2) throws InitialisationIncompleteException, TermAlreadyDefinedException {
        Preconditions.checkNotNull(personalWord);
        AudSyncer.AUD_SYNC_LOCK.lock();
        try {
            verifyLoadingComplete();
            if (z) {
                this.mPersonalWords.put(personalWord);
            } else if (!this.mPersonalWords.putIfAbsent(personalWord)) {
                throw new TermAlreadyDefinedException();
            }
            if (z2) {
                this.mNuanceSDK.addWord(personalWord.getWord());
            }
            AudSyncer.AUD_SYNC_LOCK.unlock();
        } catch (Throwable th) {
            AudSyncer.AUD_SYNC_LOCK.unlock();
            throw th;
        }
    }

    public void add(WordSubstitution wordSubstitution) throws AudAddException, InitialisationIncompleteException, KeyAlreadyDefinedException {
        Preconditions.checkNotNull(wordSubstitution);
        AudSyncer.AUD_SYNC_LOCK.lock();
        try {
            try {
                HashSet hashSet = new HashSet(1);
                hashSet.add(wordSubstitution);
                if (!AudWrapper.addBatch(this.mContext, hashSet)) {
                    throw new AudAddException("Batch add to AUD failed");
                }
                addToBasl(wordSubstitution, false);
            } catch (InterruptedException unused) {
                LogUtil.m3605w(TAG, "Add interrupted");
            }
        } finally {
            AudSyncer.AUD_SYNC_LOCK.unlock();
        }
    }

    void addToBasl(WordSubstitution wordSubstitution, boolean z) throws InitialisationIncompleteException, KeyAlreadyDefinedException {
        Preconditions.checkNotNull(wordSubstitution);
        AudSyncer.AUD_SYNC_LOCK.lock();
        try {
            verifyLoadingComplete();
            String key = wordSubstitution.getKey();
            if (!z && this.mEnabledWordSubstitutions.containsKey(key)) {
                throw new KeyAlreadyDefinedException(key + " already defined");
            }
            if (wordSubstitution.getType() == WordSubstitution.Type.USER) {
                this.mNuanceSDK.addWord(wordSubstitution.getWord());
            }
            this.mEnabledWordSubstitutions.put(key, wordSubstitution);
            addWsToAllUserMap(wordSubstitution);
            updateCachedEnabledWordSubstitutionMap();
            AudSyncer.AUD_SYNC_LOCK.unlock();
        } catch (Throwable th) {
            AudSyncer.AUD_SYNC_LOCK.unlock();
            throw th;
        }
    }

    private void addToDeletedMap(WordSubstitution wordSubstitution) throws InitialisationIncompleteException, KeyAlreadyDefinedException {
        AudSyncer.AUD_SYNC_LOCK.lock();
        try {
            verifyLoadingComplete();
            if (this.mDeletedDefaultWordSubstitutions.putIfAbsent(wordSubstitution)) {
                LogUtil.m3602d(TAG, "Default WS deleted");
                AudSyncer.AUD_SYNC_LOCK.unlock();
            } else {
                throw new KeyAlreadyDefinedException("Key: " + wordSubstitution.getKey());
            }
        } catch (Throwable th) {
            AudSyncer.AUD_SYNC_LOCK.unlock();
            throw th;
        }
    }

    public void update(WordSubstitution wordSubstitution, WordSubstitution wordSubstitution2) throws AudAddException, KeyAlreadyDefinedException, AudDeleteException, KeyNotFoundException {
        Preconditions.checkNotNull(wordSubstitution);
        Preconditions.checkNotNull(wordSubstitution2);
        String key = wordSubstitution.getKey();
        String key2 = wordSubstitution2.getKey();
        AudSyncer.AUD_SYNC_LOCK.lock();
        try {
            try {
                if (!this.mEnabledWordSubstitutions.containsKey(key)) {
                    throw new KeyNotFoundException(key + " not found");
                }
                if (AudWrapper.delete(this.mContext, wordSubstitution) == 0 && AudWrapper.isWordInAud(this.mContext, wordSubstitution)) {
                    throw new AudDeleteException("Could not delete WS from AUD: " + wordSubstitution);
                }
                removeFromAllUserWsMapIfUserType(wordSubstitution);
                putWsInDeletedMapIfDefault(wordSubstitution);
                if (!key.equalsIgnoreCase(key2)) {
                    if (this.mEnabledWordSubstitutions.containsKey(key2)) {
                        throw new KeyAlreadyDefinedException(key2 + " already defined");
                    }
                    this.mEnabledWordSubstitutions.remove(key);
                }
                if (wordSubstitution.canBeSynchronised() && AudFilterType.DYNAMIC_WORD_SUBSTITUTION.getFilter().filter(wordSubstitution)) {
                    wordSubstitution2.setCanBeSynchronised(true);
                }
                HashSet hashSet = new HashSet(1);
                hashSet.add(wordSubstitution2);
                if (!AudWrapper.addBatch(this.mContext, hashSet)) {
                    throw new AudAddException("Batch add to AUD failed");
                }
                this.mEnabledWordSubstitutions.put(key2, wordSubstitution2);
                addWsToAllUserMap(wordSubstitution2);
                updateCachedEnabledWordSubstitutionMap();
            } catch (InterruptedException unused) {
                LogUtil.m3605w(TAG, "Update interrupted");
            }
        } finally {
            AudSyncer.AUD_SYNC_LOCK.unlock();
        }
    }

    void removeFromBasl(PersonalWord personalWord) throws InitialisationIncompleteException, TermNotFoundException {
        Preconditions.checkNotNull(personalWord);
        AudSyncer.AUD_SYNC_LOCK.lock();
        try {
            verifyLoadingComplete();
            if (!this.mPersonalWords.removeIfPresent(personalWord)) {
                throw new TermNotFoundException();
            }
            updateCachedEnabledWordSubstitutionMap();
            AudSyncer.AUD_SYNC_LOCK.unlock();
        } catch (Throwable th) {
            AudSyncer.AUD_SYNC_LOCK.unlock();
            throw th;
        }
    }

    public void remove(WordSubstitution wordSubstitution) throws KeyNotFoundException {
        try {
            removeFromBasl(wordSubstitution, true);
        } catch (InterruptedException unused) {
            LogUtil.m3605w(TAG, "Remove interrupted");
        }
    }

    void removeFromBasl(WordSubstitution wordSubstitution, boolean z) throws KeyNotFoundException, InterruptedException {
        Preconditions.checkNotNull(wordSubstitution);
        String key = wordSubstitution.getKey();
        AudSyncer.AUD_SYNC_LOCK.lock();
        try {
            if (!this.mEnabledWordSubstitutions.containsKey(key)) {
                throw new KeyNotFoundException(key + " not found");
            }
            if (z && AudWrapper.delete(this.mContext, wordSubstitution) < 1) {
                LogUtil.m3602d(TAG, "Nothing deleted in AUD when deleting WS");
            }
            this.mEnabledWordSubstitutions.remove(key);
            removeFromAllUserWsMapIfUserType(wordSubstitution);
            putWsInDeletedMapIfDefault(wordSubstitution);
            updateCachedEnabledWordSubstitutionMap();
            AudSyncer.AUD_SYNC_LOCK.unlock();
        } catch (Throwable th) {
            AudSyncer.AUD_SYNC_LOCK.unlock();
            throw th;
        }
    }

    private void putWsInDeletedMapIfDefault(WordSubstitution wordSubstitution) {
        if (isWsDefaultForLocale(wordSubstitution)) {
            this.mDeletedDefaultWordSubstitutions.putIfAbsent(wordSubstitution);
        }
    }

    private boolean isWsDefaultForLocale(WordSubstitution wordSubstitution) {
        try {
            return DefaultWSLoader.load(this.mContext, this.mResourceDir, Lists.newArrayList(LocaleUtil.parse(wordSubstitution.getLocale())), getDeletedDefaultWsKeys(), true).containsValue(wordSubstitution);
        } catch (AudLocaleException e) {
            LogUtil.m3605w(TAG, "Error parsing locale " + wordSubstitution.getLocale() + ": " + e.getMessage());
            return false;
        }
    }

    public void switchInputLanguages(List<Locale> list, CompletionListener completionListener) {
        DataUtil.checkCollectionNotEmptyOrNull(list);
        Preconditions.checkNotNull(completionListener);
        doSwitchInputLanguages(list, completionListener);
    }

    @VisibleForTesting
    boolean doSwitchInputLanguages(final List<Locale> list, final CompletionListener completionListener) {
        try {
            this.mExecutor.execute(new Runnable() { // from class: com.blackberry.basl.PersonalDictionaryUtil.1
                @Override // java.lang.Runnable
                public void run() {
                    AudSyncer.AUD_SYNC_LOCK.lock();
                    LogUtil.m3602d(PersonalDictionaryUtil.TAG, "Switching input languages to: " + list.toString());
                    try {
                        List<Locale> immutableLastActiveLocales;
                        try {
                            PersonalDictionaryUtil.this.verifyLoadingComplete();
                            DataUtil.moveObjectToFrontOfList(Locale.getDefault(), list);
                            immutableLastActiveLocales = PersonalDictionaryUtil.this.getImmutableLastActiveLocales();
                            if (immutableLastActiveLocales.equals(list)) {
                                LogUtil.m3602d(PersonalDictionaryUtil.TAG, "Switching to the same locales - ignoring");
                                PersonalDictionaryUtil.this.completeOnNewThread(completionListener, false);
                                return;
                            }
                            PersonalDictionaryUtil.this.setLastActiveLocales(list);
                            PersonalDictionaryUtil.this.loadWordSubstitutions(list);
                            PersonalDictionaryUtil.this.updateCachedEnabledWordSubstitutionMap();
                            PersonalDictionaryUtil.this.completeOnNewThread(completionListener, true);
                        } catch (Exception e2) {
                            PersonalDictionaryUtil.this.completeOnNewThread(completionListener, false);
                            LogUtil.m3606w(PersonalDictionaryUtil.TAG, e2);
                            return;
                        }
                        try {
                            if (PersonalDictionaryUtil.this.mSyncDefaultWsToAud) {
                                PersonalDictionaryUtil.this.syncDefaultWsToAud(immutableLastActiveLocales);
                                PersonalDictionaryUtil.this.syncAudDifferencesToBasl();
                            }
                        } catch (Exception e) {
                            LogUtil.m3606w(PersonalDictionaryUtil.TAG, e);
                        }
                    } finally {
                        AudSyncer.AUD_SYNC_LOCK.unlock();
                    }
                }
            });
            LogUtil.m3602d(TAG, "Switch input language sync task submitted successfully");
            return true;
        } catch (RejectedExecutionException unused) {
            LogUtil.m3605w(TAG, "Switch input language sync task rejected");
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.blackberry.basl.PersonalDictionaryUtil$2] */
    public void completeOnNewThread(final CompletionListener completionListener, final boolean z) {
        new Thread() { // from class: com.blackberry.basl.PersonalDictionaryUtil.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                completionListener.complete(z);
            }
        }.start();
    }

    @VisibleForTesting
    void loadWordSubstitutions(List<Locale> list) {
        AudSyncer.AUD_SYNC_LOCK.lock();
        try {
            this.mEnabledWordSubstitutions.clear();
            enableUserSubstitutions(list);
            addDefaultWordSubstitutions(list);
        } finally {
            AudSyncer.AUD_SYNC_LOCK.unlock();
        }
    }

    void addDefaultWordSubstitutions(List<Locale> list) {
        Map<String, WordSubstitution> mapLoad = DefaultWSLoader.load(this.mContext, this.mResourceDir, list, getDeletedDefaultWsKeys(), true);
        Iterator<String> it = mapLoad.keySet().iterator();
        AudSyncer.AUD_SYNC_LOCK.lock();
        try {
            while (it.hasNext()) {
                String string = it.next().toString();
                if (!this.mEnabledWordSubstitutions.containsKey(string)) {
                    this.mEnabledWordSubstitutions.put(string, mapLoad.get(string));
                }
            }
        } finally {
            AudSyncer.AUD_SYNC_LOCK.unlock();
        }
    }

    private Set<String> getDeletedDefaultWsKeys() {
        AudSyncer.AUD_SYNC_LOCK.lock();
        try {
            return this.mDeletedDefaultWordSubstitutions.getWordSubstitutionsKeySet();
        } finally {
            AudSyncer.AUD_SYNC_LOCK.unlock();
        }
    }

    @VisibleForTesting
    public void reset() {
        AudSyncer.AUD_SYNC_LOCK.lock();
        try {
            this.mLoadComplete = false;
            this.mEnabledWordSubstitutions.clear();
            this.mDeletedDefaultWordSubstitutions.clear();
            this.mAllUserWordSubstitutions.clear();
            this.mPersonalWords.clear();
            updateCachedEnabledWordSubstitutionMap();
        } finally {
            AudSyncer.AUD_SYNC_LOCK.unlock();
        }
    }

    public void load(List<Locale> list, CompletionListener completionListener, boolean z, boolean z2) {
        DataUtil.checkCollectionNotEmptyOrNull(list);
        Preconditions.checkNotNull(completionListener);
        submitLoadTask(list, completionListener, z, z2);
    }

    @VisibleForTesting
    boolean submitLoadTask(final List<Locale> list, final CompletionListener completionListener, final boolean z, final boolean z2) {
        try {
            this.mExecutor.execute(new Runnable() { // from class: com.blackberry.basl.PersonalDictionaryUtil.3
                @Override // java.lang.Runnable
                public void run() {
                    LogUtil.m3602d(PersonalDictionaryUtil.TAG, "Loading locales:" + list);
                    if (PersonalDictionaryUtil.this.mLoadComplete) {
                        LogUtil.m3603e(PersonalDictionaryUtil.TAG, "Attempted to load multiple times");
                        completionListener.complete(true);
                        return;
                    }
                    AudSyncer.AUD_SYNC_LOCK.lock();
                    try {
                        try {
                            PersonalDictionaryUtil.this.doLoad(list);
                            PersonalDictionaryUtil.this.completeOnNewThread(completionListener, true);
                            if (z) {
                                PersonalDictionaryUtil.this.registerAudContentObserver();
                            }
                            if (PersonalDictionaryUtil.this.mSyncDefaultWsToAud) {
                                PersonalDictionaryUtil.this.syncDefaultWsToAudThenAudDifferencesToBasl(z2, new ArrayList());
                            } else if (z2) {
                                PersonalDictionaryUtil.this.syncAudDifferencesToBasl();
                            }
                        } catch (InitialisationIncompleteException unused) {
                        } catch (IOException e) {
                            LogUtil.m3603e(PersonalDictionaryUtil.TAG, "An I/O exception occurred while loading the AUD and WS: " + e.getMessage());
                            PersonalDictionaryUtil.this.completeOnNewThread(completionListener, false);
                        }
                    } finally {
                        AudSyncer.AUD_SYNC_LOCK.unlock();
                    }
                }
            });
            LogUtil.m3602d(TAG, "Load sync task submitted successfully");
            return true;
        } catch (RejectedExecutionException unused) {
            LogUtil.m3605w(TAG, "Load sync task rejected");
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLastActiveLocales(List<Locale> list) {
        AudSyncer.AUD_SYNC_LOCK.lock();
        try {
            LogUtil.m3602d(TAG, "Setting last active locales to " + list.toString());
            this.mLastActiveLocales.clear();
            this.mLastActiveLocales.addAll(list);
        } finally {
            AudSyncer.AUD_SYNC_LOCK.unlock();
        }
    }

    @VisibleForTesting
    List<Locale> getImmutableLastActiveLocales() {
        AudSyncer.AUD_SYNC_LOCK.lock();
        try {
            return ImmutableList.copyOf((Collection) this.mLastActiveLocales);
        } finally {
            AudSyncer.AUD_SYNC_LOCK.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syncDefaultWsToAud(List<Locale> list) throws InitialisationIncompleteException {
        syncDefaultWsToAudThenAudDifferencesToBasl(false, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syncDefaultWsToAudThenAudDifferencesToBasl(boolean z, List<Locale> list) throws InitialisationIncompleteException {
        verifyLoadingComplete();
        if (this.mAudSyncer.syncDefaultWordSubstitutions(this.mContext, this.mResourceDir, list, getImmutableLastActiveLocales(), getDeletedDefaultWsKeys())) {
            LogUtil.m3602d(TAG, "Default WS sync successful");
            if (z) {
                try {
                    syncAudDifferencesToBasl();
                    return;
                } catch (InitialisationIncompleteException unused) {
                    LogUtil.m3602d(TAG, "Initialisation incomplete");
                    return;
                }
            }
            return;
        }
        LogUtil.m3603e(TAG, "Default WS sync failed");
    }

    public void syncAudDifferencesToBasl() throws InitialisationIncompleteException {
        verifyLoadingComplete();
        if (this.mAudSyncer.syncDifferencesToBasl(this.mContext, this, new CompletionListener() { // from class: com.blackberry.basl.PersonalDictionaryUtil.4
            @Override // com.blackberry.basl.CompletionListener
            public void complete(boolean z) {
                LogUtil.m3602d(PersonalDictionaryUtil.TAG, "AUD sync completed: " + z);
            }
        })) {
            return;
        }
        LogUtil.m3605w(TAG, "AUD sync queue already full");
    }

    @VisibleForTesting
    AudContentObserver getAudContentObserver() {
        return this.mAudContentObserver;
    }

    public void registerAudContentObserver() throws InitialisationIncompleteException {
        synchronized (mObserverLock) {
            if (this.mAudContentObserver == null) {
                verifyLoadingComplete();
                this.mAudContentObserver = new AudContentObserver(this.mContext, this, null);
                this.mAudContentObserver.register();
            }
        }
    }

    public void unregisterAudContentObserver() {
        synchronized (mObserverLock) {
            if (this.mAudContentObserver != null) {
                this.mAudContentObserver.unregister();
                this.mAudContentObserver = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doLoad(List<Locale> list) throws IOException {
        AudSyncer.AUD_SYNC_LOCK.lock();
        try {
            if (this.mLoadComplete) {
                return;
            }
            this.mLoadComplete = true;
            DataUtil.moveObjectToFrontOfList(Locale.getDefault(), list);
            setLastActiveLocales(list);
            loadJsonForConfig(LoadConfig.DELETED_WORD_SUBSTITUTIONS);
            loadJsonForConfig(LoadConfig.WORD_SUBSTITUTIONS);
            loadWordSubstitutions(list);
            loadJsonForConfig(LoadConfig.PERSONAL_WORDS);
            setDataNotDirty();
            updateCachedEnabledWordSubstitutionMap();
        } finally {
            AudSyncer.AUD_SYNC_LOCK.unlock();
        }
    }

    private void setDataNotDirty() {
        this.mDeletedDefaultWordSubstitutions.setDirty(false);
        this.mAllUserWordSubstitutions.setDirty(false);
        this.mPersonalWords.setDirty(false);
    }

    private void loadJsonForConfig(LoadConfig loadConfig) throws IOException {
        try {
            doLoadJsonForConfig(loadConfig);
        } catch (FileNotFoundException unused) {
            LogUtil.m3605w(TAG, "JSON file not found: " + loadConfig.getFilename());
        }
    }

    private void doLoadJsonForConfig(LoadConfig loadConfig) throws IOException {
        String fileToString = FileUtils.readFileToString(loadConfig.getFile(this.mPduDir).getPath());
        if (Strings.isNullOrEmpty(fileToString)) {
            LogUtil.m3605w(TAG, "No JSON found while loading (either first time use or a severe problem)");
            return;
        }
        for (DictionaryWord dictionaryWord : parseJson(fileToString, loadConfig.equals(LoadConfig.WORD_SUBSTITUTIONS) || loadConfig.equals(LoadConfig.DELETED_WORD_SUBSTITUTIONS))) {
            try {
                switch (loadConfig) {
                    case WORD_SUBSTITUTIONS:
                        addWsToAllUserMap((WordSubstitution) dictionaryWord);
                        break;
                    case DELETED_WORD_SUBSTITUTIONS:
                        addToDeletedMap((WordSubstitution) dictionaryWord);
                        break;
                    case PERSONAL_WORDS:
                        addToBaslNotSdk((PersonalWord) dictionaryWord);
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid LoadConfig: " + loadConfig);
                }
            } catch (InitialisationIncompleteException unused) {
                LogUtil.m3603e(TAG, "Initialisation incomplete");
            } catch (KeyAlreadyDefinedException unused2) {
                LogUtil.m3603e(TAG, "Key already defined: " + ((WordSubstitution) dictionaryWord).getKey());
            } catch (TermAlreadyDefinedException unused3) {
                LogUtil.m3603e(TAG, "Term already defined: " + dictionaryWord.getWord());
            }
        }
    }

    public boolean areDataDirty() {
        return this.mAllUserWordSubstitutions.isDirty() || this.mDeletedDefaultWordSubstitutions.isDirty() || this.mPersonalWords.isDirty();
    }

    public void save(final CompletionListener completionListener) {
        Preconditions.checkNotNull(completionListener);
        this.mExecutor.execute(new Runnable() { // from class: com.blackberry.basl.PersonalDictionaryUtil.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    PersonalDictionaryUtil.this.doSave();
                    completionListener.complete(true);
                } catch (InitialisationIncompleteException unused) {
                    LogUtil.m3603e(PersonalDictionaryUtil.TAG, "Initialisation incomplete");
                    completionListener.complete(false);
                } catch (IOException | JSONException e) {
                    LogUtil.m3603e(PersonalDictionaryUtil.TAG, e.getClass().getSimpleName() + ": " + e.getMessage());
                    completionListener.complete(false);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doSave() throws InitialisationIncompleteException, IOException, JSONException {
        verifyLoadingComplete();
        AudSyncer.AUD_SYNC_LOCK.lock();
        try {
            saveDictionaryWords(this.mAllUserWordSubstitutions);
            saveDictionaryWords(this.mDeletedDefaultWordSubstitutions);
            saveDictionaryWords(this.mPersonalWords);
        } finally {
            AudSyncer.AUD_SYNC_LOCK.unlock();
        }
    }

    private void saveDictionaryWords(DictionaryWordObservable dictionaryWordObservable) throws IOException, JSONException {
        String filename = dictionaryWordObservable.getFilename();
        if (!dictionaryWordObservable.isDirty()) {
            LogUtil.m3602d(TAG, "No changes to save to " + filename);
            return;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<? extends DictionaryWord> it = dictionaryWordObservable.asCollection().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().toJson());
        }
        LogUtil.m3602d(TAG, "Writing to file: " + filename);
        FileUtils.writeStringToFile(filename, jSONArray.toString(), this.mPduDir);
        dictionaryWordObservable.setDirty(false);
    }

    private static List<DictionaryWord> parseJson(String str, boolean z) {
        try {
            return extractDictionaryWordFromJsonArray(z, new JSONArray(str));
        } catch (JSONException unused) {
            LogUtil.m3603e(TAG, "Error parsing JSON: " + str + ", isWordSubstitution: " + z);
            return Collections.EMPTY_LIST;
        }
    }

    @VisibleForTesting
    static List<DictionaryWord> extractDictionaryWordFromJsonArray(boolean z, JSONArray jSONArray) throws JSONException {
        Object objFromJson;
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object obj = jSONArray.get(i);
            if (z) {
                objFromJson = WordSubstitution.fromJson(obj.toString());
            } else {
                objFromJson = PersonalWord.fromJson(obj.toString());
            }
            arrayList.add(objFromJson);
        }
        return arrayList;
    }

    public String getWordSubstitutionForInput(String str, CapsMode capsMode, Locale locale) {
        WordSubstitution wordSubstitution;
        Preconditions.checkNotNull(str);
        Preconditions.checkArgument(!str.isEmpty(), "input should not be empty");
        Preconditions.checkNotNull(capsMode);
        Preconditions.checkNotNull(locale);
        synchronized (CACHED_ENABLED_WS_LOCK) {
            wordSubstitution = this.mCachedEnabledWordSubstitutions.get(str);
        }
        if (wordSubstitution == null) {
            return str;
        }
        String strHandleDynamicContent = DynamicContentHandler.handleDynamicContent(this.mContext, wordSubstitution, locale);
        return wordSubstitution.isAutoCapsEnabled() ? handleCapitalisation(capsMode, locale, strHandleDynamicContent) : strHandleDynamicContent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateCachedEnabledWordSubstitutionMap() {
        AudSyncer.AUD_SYNC_LOCK.lock();
        ImmutableSortedMap immutableSortedMapCopyOf = ImmutableSortedMap.copyOf((Map) this.mEnabledWordSubstitutions, String.CASE_INSENSITIVE_ORDER);
        synchronized (CACHED_ENABLED_WS_LOCK) {
            this.mCachedEnabledWordSubstitutions = immutableSortedMapCopyOf;
        }
        AudSyncer.AUD_SYNC_LOCK.unlock();
    }

    @VisibleForTesting
    String handleCapitalisation(CapsMode capsMode, Locale locale, String str) {
        if (Strings.isNullOrEmpty(str)) {
            return str;
        }
        switch (capsMode) {
            case NO_CAPS:
                return str;
            case FIRST_LETTER_CAPS:
                return str.substring(0, 1).toUpperCase(locale) + str.substring(1);
            case ALL_CAPS:
                return str.toUpperCase(locale);
            default:
                throw new IllegalStateException();
        }
    }

    @VisibleForTesting
    ExecutorService getExecutor() {
        return this.mExecutor;
    }
}
