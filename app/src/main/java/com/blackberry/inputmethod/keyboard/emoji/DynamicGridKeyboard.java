package com.blackberry.inputmethod.keyboard.emoji;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.utils.EmojiMasterTable;
import com.blackberry.inputmethod.core.utils.JsonUtils;
import com.blackberry.inputmethod.keyboard.Key;
import com.blackberry.inputmethod.keyboard.Keyboard;
import com.blackberry.inputmethod.keyboard.internal.KeySpec;
import com.blackberry.inputmethod.keyboard.internal.MoreKeySpec;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.emoji.a */
/* JADX INFO: loaded from: classes.dex */
public final class DynamicGridKeyboard extends Keyboard {

    /* JADX INFO: renamed from: a */
    private static final String TAG = "a";

    /* JADX INFO: renamed from: A */
    private final int mColumnsNum;

    /* JADX INFO: renamed from: B */
    private final int mMaxKeyCount;

    /* JADX INFO: renamed from: C */
    private final boolean mIsRecents;

    /* JADX INFO: renamed from: D */
    private final ArrayDeque<a> mGridKeys;

    /* JADX INFO: renamed from: E */
    private final ArrayDeque<String> mPendingKeys;

    /* JADX INFO: renamed from: F */
    private List<Key> mCachedGridKeys;

    /* JADX INFO: renamed from: G */
    private int f5394G;

    /* JADX INFO: renamed from: H */
    private final Locale f5395H;

    /* JADX INFO: renamed from: u */
    private final Key f5396u;

    /* JADX INFO: renamed from: v */
    private final Key f5397v;

    /* JADX INFO: renamed from: w */
    private final Object mLock;

    /* JADX INFO: renamed from: x */
    private final SharedPreferences mPrefs;

    /* JADX INFO: renamed from: y */
    private final int mHorizontalStep;

    /* JADX INFO: renamed from: z */
    private final int mVerticalStep;

    public DynamicGridKeyboard(SharedPreferences sharedPreferences, Keyboard keyboard, int i, int i2, Locale locale) {
        super(keyboard);
        this.mLock = new Object();
        this.mGridKeys = new ArrayDeque<>();
        this.mPendingKeys = new ArrayDeque<>();
        this.f5394G = 0;
        this.f5396u = getTemplateKey(48);
        this.f5397v = getTemplateKey(49);
        this.mHorizontalStep = Math.abs(this.f5397v.mo6216ab() - this.f5396u.mo6216ab());
        this.mVerticalStep = this.f5396u.m6215aa() + this.f5315k;
        this.mColumnsNum = this.f5311g / this.mHorizontalStep;
        this.mMaxKeyCount = i;
        this.mIsRecents = i2 == 0;
        this.mPrefs = sharedPreferences;
        this.f5395H = locale;
    }

    /* JADX INFO: renamed from: f */
    private Key getTemplateKey(int i) {
        for (Key key : super.getSortedKeys()) {
            if (key.m6232c() == i) {
                return key;
            }
        }
        throw new RuntimeException("Can't find template key: code=" + i);
    }

    /* JADX INFO: renamed from: d */
    public void m6651d(String str) {
        synchronized (this.mLock) {
            this.mPendingKeys.addLast(str);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m6653g() {
        synchronized (this.mLock) {
            while (!this.mPendingKeys.isEmpty()) {
                m6652e(this.mPendingKeys.pollFirst());
            }
            m6648i();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m6652e(String str) {
        if (str == null) {
            return;
        }
        synchronized (this.mLock) {
            this.mCachedGridKeys = null;
            a aVar = new a(new Key(this.f5396u, EmojiMasterTable.createKeySpec(str), EmojiMasterTable.createMoreKeySpec(str, this.f5395H)));
            ArrayDeque arrayDeque = new ArrayDeque();
            while (!this.mGridKeys.isEmpty()) {
                a aVarPollFirst = this.mGridKeys.pollFirst();
                if (!aVarPollFirst.m6656ak().equals(str)) {
                    arrayDeque.addLast(aVarPollFirst);
                }
            }
            this.mGridKeys.addAll(arrayDeque);
            this.mGridKeys.addFirst(aVar);
            while (this.mGridKeys.size() > this.mMaxKeyCount) {
                this.mGridKeys.removeLast();
            }
            this.f5394G = 0;
            Iterator<a> it = this.mGridKeys.iterator();
            while (it.hasNext()) {
                m6642a(it.next());
            }
            if (this.mIsRecents) {
                m6648i();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void addKeyLast(Key key) {
        if (key == null) {
            return;
        }
        synchronized (this.mLock) {
            this.mCachedGridKeys = null;
            if (this.mGridKeys.size() < this.mMaxKeyCount) {
                a aVar = new a(key);
                this.mGridKeys.addLast(aVar);
                m6642a(aVar);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m6642a(a aVar) {
        aVar.m6655a(m6645g(this.f5394G), m6647i(this.f5394G), m6646h(this.f5394G), m6649j(this.f5394G));
        this.f5394G++;
    }

    /* JADX INFO: renamed from: i */
    private void m6648i() {
        ArrayList arrayList = new ArrayList();
        for (a aVar : this.mGridKeys) {
            if (aVar.m6198T() != null) {
                arrayList.add(aVar.m6198T());
            } else {
                arrayList.add(Integer.valueOf(aVar.m6232c()));
            }
        }
        Settings.m4982a(this.mPrefs, JsonUtils.listToJsonStr(arrayList));
    }

    /* JADX INFO: renamed from: h */
    public void m6654h() {
        for (Object obj : JsonUtils.jsonStrToList(Settings.m4994b(this.mPrefs))) {
            if (obj instanceof String) {
                String str = (String) obj;
                KeySpec c1065xM5708b = EmojiMasterTable.createKeySpec(str);
                MoreKeySpec[] moreKeySpecArrM5707a = EmojiMasterTable.createMoreKeySpec(str, this.f5395H);
                if (c1065xM5708b == null) {
                    Log.w(TAG, "Invalid Code Point: " + m6644f(str));
                } else {
                    addKeyLast(new Key(this.f5396u, c1065xM5708b, moreKeySpecArrM5707a));
                }
            } else {
                Log.w(TAG, "Invalid object: " + obj);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private String m6644f(String str) {
        char[] charArray = str.toCharArray();
        StringBuilder sb = new StringBuilder();
        for (char c : charArray) {
            sb.append("\\u");
            sb.append(Integer.toHexString(c).toUpperCase());
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: g */
    private int m6645g(int i) {
        return (i % this.mColumnsNum) * this.mHorizontalStep;
    }

    /* JADX INFO: renamed from: h */
    private int m6646h(int i) {
        return ((i % this.mColumnsNum) + 1) * this.mHorizontalStep;
    }

    /* JADX INFO: renamed from: i */
    private int m6647i(int i) {
        return ((i / this.mColumnsNum) * this.mVerticalStep) + (this.f5315k / 2);
    }

    /* JADX INFO: renamed from: j */
    private int m6649j(int i) {
        return (((i / this.mColumnsNum) + 1) * this.mVerticalStep) + (this.f5315k / 2);
    }

    @Override // com.blackberry.inputmethod.keyboard.Keyboard
    /* JADX INFO: renamed from: c */
    public List<Key> getSortedKeys() {
        synchronized (this.mLock) {
            if (this.mCachedGridKeys != null) {
                return this.mCachedGridKeys;
            }
            this.mCachedGridKeys = Collections.unmodifiableList(new ArrayList(this.mGridKeys));
            return this.mCachedGridKeys;
        }
    }

    @Override // com.blackberry.inputmethod.keyboard.Keyboard
    /* JADX INFO: renamed from: a */
    public List<Key> getNearestKeys(int i, int i2) {
        return getSortedKeys();
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.emoji.a$a */
    static final class a extends Key {

        /* JADX INFO: renamed from: a */
        private int f5402a;

        /* JADX INFO: renamed from: f */
        private int f5403f;

        public a(Key key) {
            super(key);
        }

        /* JADX INFO: renamed from: a */
        public void m6655a(int i, int i2, int i3, int i4) {
            this.f5402a = i;
            this.f5403f = i2;
            getHitBox().set(i, i2, i3, i4);
        }

        @Override // com.blackberry.inputmethod.keyboard.Key
        /* JADX INFO: renamed from: ab */
        public int mo6216ab() {
            return this.f5402a;
        }

        @Override // com.blackberry.inputmethod.keyboard.Key
        /* JADX INFO: renamed from: ac */
        public int mo6217ac() {
            return this.f5403f;
        }

        @Override // com.blackberry.inputmethod.keyboard.Key
        public boolean equals(Object obj) {
            if (!(obj instanceof Key)) {
                return false;
            }
            Key key = (Key) obj;
            if (m6232c() == key.m6232c() && TextUtils.equals(m6239e(), key.m6239e())) {
                return TextUtils.equals(m6198T(), key.m6198T());
            }
            return false;
        }

        @Override // com.blackberry.inputmethod.keyboard.Key
        public String toString() {
            return "GridKey: " + super.toString();
        }

        /* JADX INFO: renamed from: ak */
        public String m6656ak() {
            return super.m6228b().m7448e();
        }
    }
}
