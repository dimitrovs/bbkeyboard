package com.blackberry.basl;

import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
abstract class DictionaryWordObservable {
    protected String mFilename;
    private volatile boolean mIsMapDirty = false;

    abstract Collection<? extends DictionaryWord> asCollection();

    abstract void clear();

    DictionaryWordObservable() {
    }

    boolean isDirty() {
        return this.mIsMapDirty;
    }

    void setDirty(boolean z) {
        this.mIsMapDirty = z;
    }

    String getFilename() {
        return this.mFilename;
    }
}
