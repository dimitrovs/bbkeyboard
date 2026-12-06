package com.blackberry.inputmethod.keyboard.internal;

import com.blackberry.inputmethod.keyboard.Key;
import java.util.HashMap;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.an */
/* JADX INFO: loaded from: classes.dex */
public final class KeysCache {

    /* JADX INFO: renamed from: a */
    private final HashMap<Key, Key> f6074a = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public void clear() {
        this.f6074a.clear();
    }

    /* JADX INFO: renamed from: a */
    public Key get(Key key) {
        Key key2 = this.f6074a.get(key);
        if (key2 != null) {
            return key2;
        }
        this.f6074a.put(key, key);
        return key;
    }
}
