package com.blackberry.basl;

import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes.dex */
import org.json.JSONException;

public abstract class DictionaryWord {
    protected static final String JSON_AUTO_CAPS_ENABLED = "autoCapsEnabled";
    protected static final String JSON_LOCALE = "locale";
    protected static final String JSON_SERIALISATION_VERSION = "version";
    protected static final String JSON_WORD = "word";
    protected boolean mAutoCapsEnabled;
    private Boolean mCanBeSynchronised;
    protected final String mLocale;
    protected String mWord;

    abstract String toJson() throws JSONException;

    protected DictionaryWord(String str, String str2, boolean z) {
        Preconditions.checkNotNull(Boolean.valueOf(str != null));
        Preconditions.checkArgument(!str.isEmpty(), "word must not be empty");
        Preconditions.checkNotNull(Boolean.valueOf(str2 != null));
        Preconditions.checkArgument(!str2.isEmpty(), "locale must not be empty");
        this.mWord = str;
        this.mLocale = str2;
        this.mAutoCapsEnabled = z;
    }

    boolean canBeSynchronised() {
        if (this.mCanBeSynchronised == null) {
            this.mCanBeSynchronised = Boolean.valueOf(AudSyncer.shouldSync(this));
        }
        return this.mCanBeSynchronised.booleanValue();
    }

    void setCanBeSynchronised(boolean z) {
        this.mCanBeSynchronised = Boolean.valueOf(z);
    }

    public boolean isAutoCapsEnabled() {
        return this.mAutoCapsEnabled;
    }

    public String getLocale() {
        return this.mLocale;
    }

    public String getWord() {
        return this.mWord;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DictionaryWord)) {
            return false;
        }
        DictionaryWord dictionaryWord = (DictionaryWord) obj;
        if (this.mLocale.equals(dictionaryWord.mLocale)) {
            return this.mWord.equals(dictionaryWord.mWord);
        }
        return false;
    }

    public int hashCode() {
        return (this.mWord.hashCode() * 31) + this.mLocale.hashCode();
    }
}
