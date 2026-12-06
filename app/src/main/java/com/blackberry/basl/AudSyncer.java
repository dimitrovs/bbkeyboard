package com.blackberry.basl;

import android.content.Context;
import com.blackberry.basl.exception.InitialisationIncompleteException;
import com.blackberry.basl.exception.KeyAlreadyDefinedException;
import com.blackberry.basl.exception.KeyNotFoundException;
import com.blackberry.basl.exception.TermAlreadyDefinedException;
import com.blackberry.basl.exception.TermNotFoundException;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import com.google.common.collect.Sets;
import com.google.common.collect.UnmodifiableIterator;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
final class AudSyncer {
    static final ReentrantLock AUD_SYNC_LOCK = new ReentrantLock(true);
    private static final int EXTRA_SPACE_FOR_MAPS = 30;
    private static final boolean FAIR_LOCK = true;
    private static final String TAG = "AudSyncer";
    private static volatile AudSyncer sInstance;
    private final ThreadPoolExecutor mUserWordsSyncExecutor = new ThreadPoolExecutor(1, 1, 0, TimeUnit.MILLISECONDS, new ArrayBlockingQueue(1));

    static AudSyncer getInstance() {
        AudSyncer audSyncer = sInstance;
        if (audSyncer == null) {
            synchronized (AudSyncer.class) {
                audSyncer = sInstance;
                if (audSyncer == null) {
                    audSyncer = new AudSyncer();
                    sInstance = audSyncer;
                }
            }
        }
        return audSyncer;
    }

    private AudSyncer() {
    }

    boolean syncDifferencesToBasl(final Context context, final PersonalDictionaryUtil personalDictionaryUtil, final CompletionListener completionListener) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(personalDictionaryUtil);
        Preconditions.checkNotNull(completionListener);
        try {
            this.mUserWordsSyncExecutor.execute(new Runnable() { // from class: com.blackberry.basl.AudSyncer.1
                @Override // java.lang.Runnable
                public void run() {
                    boolean z;
                    AudSyncer.AUD_SYNC_LOCK.lock();
                    try {
                        ThreadUtils.checkForInterrupts();
                        AudSyncer.this.doSyncDifferencesToBasl(context, personalDictionaryUtil);
                        z = true;
                    } catch (IllegalStateException unused) {
                        LogUtil.m3605w(AudSyncer.TAG, "SDK session may have been disposed");
                        z = false;
                    } catch (InitialisationIncompleteException unused2) {
                        LogUtil.m3603e(AudSyncer.TAG, "Initialisation incomplete");
                        z = false;
                    } catch (InterruptedException unused3) {
                        LogUtil.m3605w(AudSyncer.TAG, "Sync interrupted");
                        z = false;
                    } finally {
                        AudSyncer.AUD_SYNC_LOCK.unlock();
                    }
                    completionListener.complete(z);
                }
            });
            LogUtil.m3602d(TAG, "Submitted sync task");
            return true;
        } catch (RejectedExecutionException unused) {
            LogUtil.m3605w(TAG, "Sync is already queued");
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doSyncDifferencesToBasl(Context context, PersonalDictionaryUtil personalDictionaryUtil) throws InterruptedException, InitialisationIncompleteException {
        LogUtil.m3602d(TAG, "Syncing diffs to BASL");
        ThreadUtils.checkForInterrupts();
        HashMap<String, TreeMap<String, WordSubstitution>> allUserAndEnabledDefaultWs = personalDictionaryUtil.getAllUserAndEnabledDefaultWs();
        Iterator<TreeMap<String, WordSubstitution>> it = allUserAndEnabledDefaultWs.values().iterator();
        int size = 0;
        while (it.hasNext()) {
            size += it.next().size();
        }
        int size2 = personalDictionaryUtil.getPersonalDictionary().size() + 30;
        HashMap<String, TreeMap<String, WordSubstitution>> map = new HashMap<>(size + 30);
        HashMap<String, PersonalWord> map2 = new HashMap<>(size2);
        populateAudData(context, map2, map, personalDictionaryUtil.getImmutableLastActiveLocales());
        syncWordSubstitutions(personalDictionaryUtil, map, allUserAndEnabledDefaultWs);
        syncPersonalWords(personalDictionaryUtil, map2);
    }

    private void populateAudData(Context context, HashMap<String, PersonalWord> map, HashMap<String, TreeMap<String, WordSubstitution>> map2, List<Locale> list) throws InterruptedException {
        LogUtil.m3602d(TAG, "Checking AUD...");
        ThreadUtils.checkForInterrupts();
        for (DictionaryWord dictionaryWord : AudWrapper.getAudWordsWithoutSpacedKeys(context)) {
            if (dictionaryWord instanceof WordSubstitution) {
                String locale = dictionaryWord.getLocale();
                if (BaslConstants.LOCALE_ALL.equals(locale) || LocaleUtil.isLocaleStringInLocaleList(list, locale)) {
                    TreeMap<String, WordSubstitution> treeMap = map2.get(locale);
                    if (treeMap == null) {
                        treeMap = new TreeMap<>();
                        map2.put(locale, treeMap);
                    }
                    WordSubstitution wordSubstitution = (WordSubstitution) dictionaryWord;
                    treeMap.put(wordSubstitution.getKey(), wordSubstitution);
                }
            } else {
                map.put(dictionaryWord.getWord(), (PersonalWord) dictionaryWord);
            }
        }
    }

    private void syncWordSubstitutions(PersonalDictionaryUtil personalDictionaryUtil, Map<String, TreeMap<String, WordSubstitution>> map, Map<String, TreeMap<String, WordSubstitution>> map2) throws InterruptedException, InitialisationIncompleteException {
        UnmodifiableIterator it = Sets.union((Set) map2.keySet(), (Set) map.keySet()).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            TreeMap<String, WordSubstitution> treeMap = map2.get(str);
            TreeMap<String, WordSubstitution> treeMap2 = map.get(str);
            if (treeMap == null) {
                ThreadUtils.checkForInterrupts();
                addWsLocalesOnlyInAudToBasl(personalDictionaryUtil, treeMap2);
            }
            if (treeMap2 == null) {
                ThreadUtils.checkForInterrupts();
                removeWsLocalesOnlyInBasl(personalDictionaryUtil, treeMap);
            }
            if (treeMap2 != null && treeMap != null) {
                ThreadUtils.checkForInterrupts();
                syncWsForMatchingLocales(personalDictionaryUtil, treeMap, treeMap2);
            }
        }
    }

    private void removeWsLocalesOnlyInBasl(PersonalDictionaryUtil personalDictionaryUtil, TreeMap<String, WordSubstitution> treeMap) throws InterruptedException {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (WordSubstitution wordSubstitution : treeMap.values()) {
            if (wordSubstitution.canBeSynchronised()) {
                linkedHashSet.add(wordSubstitution);
            }
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            try {
                personalDictionaryUtil.removeFromBasl((WordSubstitution) it.next(), false);
            } catch (KeyNotFoundException unused) {
                LogUtil.m3605w(TAG, "WordSubstitution went missing during sync, could be due to deliberate user action");
            }
        }
    }

    private void addWsLocalesOnlyInAudToBasl(PersonalDictionaryUtil personalDictionaryUtil, TreeMap<String, WordSubstitution> treeMap) throws InitialisationIncompleteException {
        for (WordSubstitution wordSubstitution : treeMap.values()) {
            try {
                wordSubstitution.setCanBeSynchronised(true);
                personalDictionaryUtil.addToBasl(wordSubstitution, true);
            } catch (KeyAlreadyDefinedException unused) {
                LogUtil.m3603e(TAG, "Key already defined: " + wordSubstitution.getKey());
            }
        }
    }

    private void syncWsForMatchingLocales(PersonalDictionaryUtil personalDictionaryUtil, TreeMap<String, WordSubstitution> treeMap, TreeMap<String, WordSubstitution> treeMap2) throws InitialisationIncompleteException, InterruptedException {
        HashSet hashSet = new HashSet(treeMap.values());
        HashSet hashSet2 = new HashSet(treeMap2.values());
        Sets.SetView setViewDifference = Sets.difference(hashSet, hashSet2);
        Sets.SetView setViewDifference2 = Sets.difference(hashSet2, hashSet);
        UnmodifiableIterator it = setViewDifference.iterator();
        while (it.hasNext()) {
            WordSubstitution wordSubstitution = (WordSubstitution) it.next();
            if (wordSubstitution.canBeSynchronised()) {
                try {
                    personalDictionaryUtil.removeFromBasl(wordSubstitution, false);
                } catch (KeyNotFoundException unused) {
                    LogUtil.m3603e(TAG, "Could not find key while syncing matching locales: " + wordSubstitution.getKey());
                }
            }
        }
        UnmodifiableIterator it2 = setViewDifference2.iterator();
        while (it2.hasNext()) {
            WordSubstitution wordSubstitution2 = (WordSubstitution) it2.next();
            wordSubstitution2.setCanBeSynchronised(true);
            try {
                personalDictionaryUtil.addToBasl(wordSubstitution2, true);
            } catch (KeyAlreadyDefinedException unused2) {
                LogUtil.m3603e(TAG, "Key already defined while syncing matching locales: " + wordSubstitution2.getKey());
            }
        }
    }

    private void syncPersonalWords(PersonalDictionaryUtil personalDictionaryUtil, Map<String, PersonalWord> map) throws InterruptedException, InitialisationIncompleteException {
        ThreadUtils.checkForInterrupts();
        Map<String, PersonalWord> personalDictionary = personalDictionaryUtil.getPersonalDictionary();
        Sets.SetView setViewDifference = Sets.difference(personalDictionary.keySet(), map.keySet());
        ThreadUtils.checkForInterrupts();
        Sets.SetView setViewDifference2 = Sets.difference(map.keySet(), personalDictionary.keySet());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        UnmodifiableIterator it = setViewDifference.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(personalDictionary.get((String) it.next()));
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            try {
                personalDictionaryUtil.removeFromBasl((PersonalWord) it2.next());
            } catch (TermNotFoundException unused) {
                LogUtil.m3603e(TAG, "Personal word not found while syncing PWs");
            }
        }
        ThreadUtils.checkForInterrupts();
        UnmodifiableIterator it3 = setViewDifference2.iterator();
        while (it3.hasNext()) {
            try {
                personalDictionaryUtil.addToBasl(map.get((String) it3.next()), true);
            } catch (TermAlreadyDefinedException unused2) {
                LogUtil.m3603e(TAG, "Personal word already defined while syncing PWs");
            }
        }
    }

    boolean syncDefaultWordSubstitutions(Context context, String str, List<Locale> list, List<Locale> list2, Set<String> set) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(list);
        Preconditions.checkNotNull(list2);
        Preconditions.checkArgument(list2.size() > 0);
        Preconditions.checkNotNull(set);
        AUD_SYNC_LOCK.lock();
        try {
            try {
                try {
                    LogUtil.m3602d(TAG, "Starting default WS sync");
                    ThreadUtils.checkForInterrupts();
                    doSyncDefaultWordSubstitutions(context, str, list, list2, set);
                    AUD_SYNC_LOCK.unlock();
                    return true;
                } catch (InterruptedException unused) {
                    LogUtil.m3605w(TAG, "Sync interrupted");
                    AUD_SYNC_LOCK.unlock();
                    return false;
                }
            } catch (IllegalStateException unused2) {
                LogUtil.m3605w(TAG, "SDK session may have been disposed");
                AUD_SYNC_LOCK.unlock();
                return false;
            }
        } catch (Throwable th) {
            AUD_SYNC_LOCK.unlock();
            throw th;
        }
    }

    private void doSyncDefaultWordSubstitutions(Context context, String str, List<Locale> list, List<Locale> list2, Set<String> set) throws InterruptedException {
        ThreadUtils.checkForInterrupts();
        if (list.size() > 0) {
            LogUtil.m3602d(TAG, "Removing WS from locales: " + list);
            Collection<WordSubstitution> collectionLoadAndFilterDefaultWs = loadAndFilterDefaultWs(context, str, list, set);
            ThreadUtils.checkForInterrupts();
            if (!AudWrapper.deleteBatch(context, collectionLoadAndFilterDefaultWs)) {
                LogUtil.m3605w(TAG, "Batch delete from AUD during sync failed");
            }
        }
        ThreadUtils.checkForInterrupts();
        LogUtil.m3602d(TAG, "Adding WS from locales: " + list2);
        Collection<WordSubstitution> collectionLoadAndFilterDefaultWs2 = loadAndFilterDefaultWs(context, str, list2, set);
        duplicateDefaultWsWorkaround(context, collectionLoadAndFilterDefaultWs2);
        ThreadUtils.checkForInterrupts();
        if (AudWrapper.addBatch(context, collectionLoadAndFilterDefaultWs2)) {
            return;
        }
        LogUtil.m3605w(TAG, "Batch add to AUD during sync failed");
    }

    private void duplicateDefaultWsWorkaround(Context context, Collection<WordSubstitution> collection) throws InterruptedException {
        ThreadUtils.checkForInterrupts();
        if (AudWrapper.deleteBatch(context, collection)) {
            return;
        }
        LogUtil.m3605w(TAG, "Batch delete from AUD during sync failed");
    }

    private Collection<WordSubstitution> loadAndFilterDefaultWs(Context context, String str, List<Locale> list, Set<String> set) {
        Map<String, WordSubstitution> mapLoad = DefaultWSLoader.load(context, str, list, set, true);
        HashSet hashSet = new HashSet(mapLoad.size());
        for (WordSubstitution wordSubstitution : mapLoad.values()) {
            if (shouldSync(wordSubstitution)) {
                hashSet.add(wordSubstitution);
            }
        }
        return hashSet;
    }

    static boolean shouldSync(DictionaryWord dictionaryWord) {
        Preconditions.checkNotNull(dictionaryWord);
        for (AudFilterType audFilterType : AudFilterType.values()) {
            AudFilter filter = audFilterType.getFilter();
            if (filter.filter(dictionaryWord)) {
                LogUtil.m3602d(TAG, "Filtered DW will not be synced to AUD, filter: " + filter.getClass().getSimpleName() + ", target: " + dictionaryWord);
                return false;
            }
        }
        return true;
    }

    @VisibleForTesting
    ThreadPoolExecutor getUserWordsSyncExecutor() {
        return this.mUserWordsSyncExecutor;
    }

    void shutDown(boolean z) {
        sInstance = null;
        ThreadUtils.shutDownExecutor(z, this.mUserWordsSyncExecutor);
    }
}
