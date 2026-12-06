package com.blackberry.inputmethod.core;

import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class PrevWordsInfo {

    /* JADX INFO: renamed from: a */
    public static final PrevWordsInfo EMPTY_PREV_WORDS_INFO = new PrevWordsInfo(WordInfo.EMPTY_WORD_INFO);

    /* JADX INFO: renamed from: b */
    public static final PrevWordsInfo BEGINNING_OF_SENTENCE = new PrevWordsInfo(WordInfo.BEGINNING_OF_SENTENCE);

    /* JADX INFO: renamed from: c */
    public WordInfo[] mPrevWordsInfo = new WordInfo[2];

    /* JADX INFO: renamed from: d */
    private String f3315d;

    /* JADX INFO: renamed from: e */
    private String f3316e;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.PrevWordsInfo$a */
    public static class WordInfo {

        /* JADX INFO: renamed from: a */
        public static final WordInfo EMPTY_WORD_INFO = new WordInfo(null);

        /* JADX INFO: renamed from: b */
        public static final WordInfo BEGINNING_OF_SENTENCE = new WordInfo();

        /* JADX INFO: renamed from: c */
        public final CharSequence mWord;

        /* JADX INFO: renamed from: d */
        public final boolean mIsBeginningOfSentence;

        public WordInfo() {
            this.mWord = "";
            this.mIsBeginningOfSentence = true;
        }

        public WordInfo(CharSequence charSequence) {
            this.mWord = charSequence;
            this.mIsBeginningOfSentence = false;
        }

        /* JADX INFO: renamed from: a */
        public boolean isValid() {
            return this.mWord != null;
        }

        public int hashCode() {
            return Arrays.hashCode(new Object[]{this.mWord, Boolean.valueOf(this.mIsBeginningOfSentence)});
        }

        public boolean equals(Object obj) {
            CharSequence charSequence;
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof WordInfo)) {
                return false;
            }
            WordInfo wordInfo = (WordInfo) obj;
            CharSequence charSequence2 = this.mWord;
            if (charSequence2 == null || (charSequence = wordInfo.mWord) == null) {
                return this.mWord == wordInfo.mWord && this.mIsBeginningOfSentence == wordInfo.mIsBeginningOfSentence;
            }
            return TextUtils.equals(charSequence2, charSequence) && this.mIsBeginningOfSentence == wordInfo.mIsBeginningOfSentence;
        }
    }

    public PrevWordsInfo(WordInfo wordInfo) {
        this.mPrevWordsInfo[0] = wordInfo;
        this.f3315d = "";
        this.f3316e = "";
    }

    /* JADX INFO: renamed from: a */
    public String m4217a() {
        return this.f3315d;
    }

    /* JADX INFO: renamed from: a */
    public void m4218a(String str) {
        this.f3315d = str;
    }

    /* JADX INFO: renamed from: b */
    public void m4219b(String str) {
        this.f3316e = str;
    }

    /* JADX INFO: renamed from: b */
    public boolean isValid() {
        return this.mPrevWordsInfo[0].isValid();
    }

    public int hashCode() {
        return Arrays.hashCode(this.mPrevWordsInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PrevWordsInfo) {
            return Arrays.equals(this.mPrevWordsInfo, ((PrevWordsInfo) obj).mPrevWordsInfo);
        }
        return false;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        int i = 0;
        while (true) {
            WordInfo[] wordInfoArr = this.mPrevWordsInfo;
            if (i < wordInfoArr.length) {
                WordInfo wordInfo = wordInfoArr[i];
                stringBuffer.append("PrevWord[");
                stringBuffer.append(i);
                stringBuffer.append("]: ");
                if (wordInfo == null || !wordInfo.isValid()) {
                    stringBuffer.append("Empty. ");
                } else {
                    stringBuffer.append(wordInfo.mWord);
                    stringBuffer.append(", isBeginningOfSentence: ");
                    stringBuffer.append(wordInfo.mIsBeginningOfSentence);
                    stringBuffer.append(". ");
                }
                i++;
            } else {
                return stringBuffer.toString();
            }
        }
    }
}
