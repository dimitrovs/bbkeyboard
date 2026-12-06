package com.blackberry.basl;

import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class PersonalWordsMap extends DictionaryWordObservable {
    private final HashMap<String, PersonalWord> mPersonalWords = new HashMap<>();

    PersonalWordsMap(String str) {
        this.mFilename = str;
    }

    Map<String, PersonalWord> getBackingMap() {
        return this.mPersonalWords;
    }

    boolean putIfAbsent(PersonalWord personalWord) {
        Preconditions.checkNotNull(personalWord);
        String word = personalWord.getWord();
        if (this.mPersonalWords.containsKey(word)) {
            return false;
        }
        this.mPersonalWords.put(word, personalWord);
        setDirty(true);
        return true;
    }

    boolean put(PersonalWord personalWord) {
        Preconditions.checkNotNull(personalWord);
        this.mPersonalWords.put(personalWord.getWord(), personalWord);
        setDirty(true);
        return true;
    }

    boolean removeIfPresent(PersonalWord personalWord) {
        Preconditions.checkNotNull(personalWord);
        if (this.mPersonalWords.remove(personalWord.getWord()) == null) {
            return false;
        }
        setDirty(true);
        return true;
    }

    @Override // com.blackberry.basl.DictionaryWordObservable
    void clear() {
        this.mPersonalWords.clear();
    }

    @Override // com.blackberry.basl.DictionaryWordObservable
    Collection<? extends DictionaryWord> asCollection() {
        return this.mPersonalWords.values();
    }
}
