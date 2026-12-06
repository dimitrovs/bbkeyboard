package com.blackberry.basl;

import android.content.ContentProviderClient;
import android.content.ContentProviderOperation;
import android.content.ContentProviderResult;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.OperationApplicationException;
import android.database.Cursor;
import android.net.Uri;
import android.os.RemoteException;
import android.provider.UserDictionary;
import com.blackberry.basl.exception.AudDeleteException;
import com.blackberry.basl.exception.AudLocaleException;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class AudWrapper {
    private static final String NO_SHORTCUT = " AND shortcut is null";
    private static final String SELECTION_ALL_LOCALES = "word=? AND locale is null";
    static final String SELECTION_ALL_LOCALE_NO_SHORTCUT = "word=? AND locale is null AND shortcut is null";
    static final String SELECTION_ALL_LOCALE_WITH_SHORTCUT = "word=? AND locale is null AND shortcut=?";
    private static final String SELECTION_ONE_LOCALE = "word=? AND locale=?";
    static final String SELECTION_ONE_LOCALE_NO_SHORTCUT = "word=? AND locale=? AND shortcut is null";
    static final String SELECTION_ONE_LOCALE_WITH_SHORTCUT = "word=? AND locale=? AND shortcut=?";
    private static final String TAG = "AudWrapper";
    private static final String WITH_SHORTCUT = " AND shortcut=?";

    @VisibleForTesting
    static String sAuthority = null;

    @VisibleForTesting
    static boolean sHasUnknownAuthority = false;
    static final String[] PROJECTION_WORD = {"word"};
    static final String[] PROJECTION_BASL_WORD = {"locale", "shortcut", "word"};

    private enum BatchOperation {
        INSERT,
        DELETE
    }

    private AudWrapper() {
    }

    static boolean add(Context context, DictionaryWord dictionaryWord) throws InterruptedException {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(dictionaryWord);
        if (!dictionaryWord.canBeSynchronised()) {
            return false;
        }
        String key = dictionaryWord instanceof WordSubstitution ? ((WordSubstitution) dictionaryWord).getKey() : null;
        try {
            Locale locale = LocaleUtil.parse(LocaleUtil.convertBaslLocaleToAudLocale(dictionaryWord.getLocale()));
            ThreadUtils.checkForInterrupts();
            LogUtil.m3602d(TAG, "Adding " + dictionaryWord + " to AUD");
            UserDictionary.Words.addWord(context, dictionaryWord.getWord(), 250, key, locale);
            return true;
        } catch (AudLocaleException unused) {
            dictionaryWord.setCanBeSynchronised(false);
            LogUtil.m3605w(TAG, "Invalid locale while adding DW to AUD: " + dictionaryWord);
            return false;
        }
    }

    static boolean addBatch(Context context, Collection<? extends DictionaryWord> collection) throws InterruptedException {
        return addBatchWithMaxBatchSize(context, collection, 500);
    }

    @VisibleForTesting
    static boolean addBatchWithMaxBatchSize(Context context, Collection<? extends DictionaryWord> collection, int i) throws InterruptedException {
        return performAudBatchOperation(context, collection, i, BatchOperation.INSERT);
    }

    static boolean deleteBatch(Context context, Collection<? extends DictionaryWord> collection) throws InterruptedException {
        return deleteBatchWithMaxBatchSize(context, collection, 500);
    }

    @VisibleForTesting
    static boolean deleteBatchWithMaxBatchSize(Context context, Collection<? extends DictionaryWord> collection, int i) throws InterruptedException {
        return performAudBatchOperation(context, collection, i, BatchOperation.DELETE);
    }

    private static boolean performAudBatchOperation(Context context, Collection<? extends DictionaryWord> collection, int i, BatchOperation batchOperation) throws InterruptedException {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(collection);
        Preconditions.checkArgument(i > 0, "maxBatchEditSize must be greater than 0");
        if (collection.isEmpty()) {
            return true;
        }
        Iterator<? extends DictionaryWord> it = collection.iterator();
        int iMin = Math.min(collection.size(), i);
        ArrayList<ContentProviderOperation> arrayList = new ArrayList<>(iMin);
        while (it.hasNext()) {
            for (int i2 = 0; i2 < iMin && it.hasNext(); i2++) {
                ThreadUtils.checkForInterrupts();
                DictionaryWord next = it.next();
                if (next != null) {
                    arrayList.add(getContentProviderOperation(UserDictionary.Words.CONTENT_URI, next, batchOperation));
                } else {
                    LogUtil.m3605w(TAG, "DW null in batch AUD operation (" + batchOperation + ")");
                }
            }
            ContentResolver contentResolver = context.getContentResolver();
            String authority = sAuthority;
            if (authority == null) {
                authority = UserDictionary.Words.CONTENT_URI.getAuthority();
            }
            ContentProviderClient contentProviderClientAcquireContentProviderClient = contentResolver.acquireContentProviderClient(authority);
            try {
                if (authority == null) {
                    LogUtil.m3603e(TAG, "Authority not found");
                    return false;
                }
                if (contentProviderClientAcquireContentProviderClient == null) {
                    return false;
                }
                ContentProviderResult[] contentProviderResultArrApplyBatch = contentResolver.applyBatch(authority, arrayList);
                if (contentProviderResultArrApplyBatch != null) {
                    for (ContentProviderResult contentProviderResult : contentProviderResultArrApplyBatch) {
                        if (contentProviderResult.count == null && contentProviderResult.uri == null) {
                            return false;
                        }
                    }
                }
            } catch (OperationApplicationException | RemoteException | IllegalArgumentException e) {
                LogUtil.m3604e(TAG, e);
                sHasUnknownAuthority = true;
                return false;
            } finally {
                if (contentProviderClientAcquireContentProviderClient != null) {
                    contentProviderClientAcquireContentProviderClient.release();
                }
            }
            arrayList.clear();
        }
        return true;
    }

    private static ContentProviderOperation getContentProviderOperation(Uri uri, DictionaryWord dictionaryWord, BatchOperation batchOperation) {
        switch (batchOperation) {
            case INSERT:
                return ContentProviderOperation.newInsert(uri).withValues(convertDictionaryWordToContentValues(dictionaryWord)).build();
            case DELETE:
                DictionaryWordSelectionArgument dictionaryWordSelectionArgument = new DictionaryWordSelectionArgument(dictionaryWord);
                return ContentProviderOperation.newDelete(uri).withSelection(dictionaryWordSelectionArgument.getSelection(), dictionaryWordSelectionArgument.getArguments()).build();
            default:
                throw new IllegalArgumentException();
        }
    }

    @VisibleForTesting
    static ContentValues convertDictionaryWordToContentValues(DictionaryWord dictionaryWord) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("locale", LocaleUtil.convertBaslLocaleToAudLocale(dictionaryWord.getLocale()));
        contentValues.put("word", dictionaryWord.getWord());
        contentValues.put("frequency", (Integer) 250);
        if (dictionaryWord instanceof WordSubstitution) {
            contentValues.put("shortcut", ((WordSubstitution) dictionaryWord).getKey());
        }
        return contentValues;
    }

    static int delete(Context context, DictionaryWord dictionaryWord) throws InterruptedException {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(dictionaryWord);
        DictionaryWordSelectionArgument dictionaryWordSelectionArgument = new DictionaryWordSelectionArgument(dictionaryWord);
        String selection = dictionaryWordSelectionArgument.getSelection();
        String[] arguments = dictionaryWordSelectionArgument.getArguments();
        ThreadUtils.checkForInterrupts();
        LogUtil.m3602d(TAG, "Deleting " + dictionaryWord.toString());
        return context.getContentResolver().delete(UserDictionary.Words.CONTENT_URI, selection, arguments);
    }

    static boolean update(Context context, DictionaryWord dictionaryWord, DictionaryWord dictionaryWord2) throws AudDeleteException, InterruptedException {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(dictionaryWord);
        Preconditions.checkNotNull(dictionaryWord2);
        if (delete(context, dictionaryWord) < 1) {
            throw new AudDeleteException("Failed to delete DW: " + dictionaryWord);
        }
        return add(context, dictionaryWord2);
    }

    static boolean isWordInAud(Context context, DictionaryWord dictionaryWord) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(dictionaryWord);
        DictionaryWordSelectionArgument dictionaryWordSelectionArgument = new DictionaryWordSelectionArgument(dictionaryWord);
        Cursor cursorQuery = context.getContentResolver().query(UserDictionary.Words.CONTENT_URI, PROJECTION_WORD, dictionaryWordSelectionArgument.getSelection(), dictionaryWordSelectionArgument.getArguments(), null);
        if (cursorQuery == null) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return false;
        }
        try {
            return cursorQuery.getCount() > 0;
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    private static class DictionaryWordSelectionArgument {
        private String[] mArguments;
        private String mSelection;
        private final DictionaryWord mTarget;

        private DictionaryWordSelectionArgument(DictionaryWord dictionaryWord) {
            Preconditions.checkNotNull(dictionaryWord);
            this.mTarget = dictionaryWord;
            generate();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String[] getArguments() {
            return this.mArguments;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String getSelection() {
            return this.mSelection;
        }

        private void generate() {
            DictionaryWord dictionaryWord = this.mTarget;
            if (dictionaryWord instanceof PersonalWord) {
                if (dictionaryWord.getLocale().equals(BaslConstants.LOCALE_ALL)) {
                    this.mSelection = AudWrapper.SELECTION_ALL_LOCALE_NO_SHORTCUT;
                    this.mArguments = new String[]{this.mTarget.getWord()};
                    return;
                } else {
                    this.mSelection = AudWrapper.SELECTION_ONE_LOCALE_NO_SHORTCUT;
                    this.mArguments = new String[]{this.mTarget.getWord(), this.mTarget.getLocale()};
                    return;
                }
            }
            if (dictionaryWord.getLocale().equals(BaslConstants.LOCALE_ALL)) {
                this.mSelection = AudWrapper.SELECTION_ALL_LOCALE_WITH_SHORTCUT;
                this.mArguments = new String[]{this.mTarget.getWord(), ((WordSubstitution) this.mTarget).getKey()};
            } else {
                this.mSelection = AudWrapper.SELECTION_ONE_LOCALE_WITH_SHORTCUT;
                this.mArguments = new String[]{this.mTarget.getWord(), this.mTarget.getLocale(), ((WordSubstitution) this.mTarget).getKey()};
            }
        }
    }

    static Set<String> getAudWordsAsTokenizedStringSet(Context context, boolean z, Locale locale) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(locale);
        ContentResolver contentResolver = context.getContentResolver();
        if (contentResolver == null) {
            return Collections.EMPTY_SET;
        }
        Cursor cursorQuery = contentResolver.query(UserDictionary.Words.CONTENT_URI, PROJECTION_WORD, null, null, null);
        if (cursorQuery == null) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet(cursorQuery.getCount());
        BlackBerryTokenizer blackBerryTokenizer = new BlackBerryTokenizer(locale);
        while (cursorQuery.moveToNext()) {
            String string = cursorQuery.getString(0);
            if (!Strings.isNullOrEmpty(string)) {
                if (z) {
                    string = string.toLowerCase(locale);
                }
                Iterator<String> it = BlackBerryTokenizer.toSequence(blackBerryTokenizer.split(string)).iterator();
                while (it.hasNext()) {
                    hashSet.add(it.next());
                }
            } else {
                LogUtil.m3605w(TAG, "AUD word is null or empty when tokenising");
            }
        }
        cursorQuery.close();
        return hashSet;
    }

    static List<DictionaryWord> getAudWordsWithoutSpacedKeys(Context context) {
        DictionaryWord personalWord;
        String str;
        Preconditions.checkNotNull(context);
        ContentResolver contentResolver = context.getContentResolver();
        if (contentResolver == null) {
            return Collections.EMPTY_LIST;
        }
        Cursor cursorQuery = contentResolver.query(UserDictionary.Words.CONTENT_URI, PROJECTION_BASL_WORD, null, null, null);
        if (cursorQuery == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(cursorQuery.getCount());
        while (cursorQuery.moveToNext()) {
            String strConvertAudLocaleToBaslLocale = LocaleUtil.convertAudLocaleToBaslLocale(cursorQuery.getString(0));
            String string = cursorQuery.getString(1);
            String string2 = cursorQuery.getString(2);
            if (string != null) {
                try {
                    if (string.contains(" ")) {
                        LogUtil.m3602d(TAG, "Skipping AUD entry that has a key with a space, locale: " + strConvertAudLocaleToBaslLocale + ", key: '" + string + "', word: '" + string2 + "'");
                        continue;
                    }
                    personalWord = WordSubstitution.createUserSubstitution(strConvertAudLocaleToBaslLocale, string, string2, false);
                } catch (IllegalArgumentException | NullPointerException unused) {
                    String str2 = TAG;
                    StringBuilder sb = new StringBuilder();
                    sb.append("Cannot create DW, locale: ");
                    sb.append(strConvertAudLocaleToBaslLocale);
                    sb.append(", word: ");
                    sb.append(string2);
                    if (string != null) {
                        str = ", key: " + string;
                    } else {
                        str = "";
                    }
                    sb.append(str);
                    LogUtil.m3605w(str2, sb.toString());
                    continue;
                }
            } else {
                personalWord = new PersonalWord(string2, strConvertAudLocaleToBaslLocale, false);
            }
            arrayList.add(personalWord);
        }
        cursorQuery.close();
        return arrayList;
    }
}
