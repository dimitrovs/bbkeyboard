package com.blackberry.inputmethod.keyboard.internal;

import android.util.SparseArray;
import android.util.SparseIntArray;
import com.blackberry.inputmethod.keyboard.Key;
import com.blackberry.inputmethod.keyboard.KeyboardId;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.SortedSet;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.ah */
/* JADX INFO: loaded from: classes.dex */
public class KeyboardParams {

    /* JADX INFO: renamed from: a */
    private static final Comparator<Key> f5887a = new Comparator<Key>() { // from class: com.blackberry.inputmethod.keyboard.internal.ah.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Key key, Key key2) {
            if (key.mo6217ac() < key2.mo6217ac()) {
                return -1;
            }
            if (key.mo6217ac() > key2.mo6217ac()) {
                return 1;
            }
            if (key.mo6216ab() < key2.mo6216ab()) {
                return -1;
            }
            return key.mo6216ab() > key2.mo6216ab() ? 1 : 0;
        }
    };

    /* JADX INFO: renamed from: A */
    public int f5888A;

    /* JADX INFO: renamed from: B */
    public int mKeyboardGridWidth;

    /* JADX INFO: renamed from: C */
    public int mKeyboardGridHeight;

    /* JADX INFO: renamed from: L */
    public KeysCache mKeysCache;

    /* JADX INFO: renamed from: O */
    public boolean mProximityCharsCorrectionEnabled;

    /* JADX INFO: renamed from: j */
    public KeyboardId mId;

    /* JADX INFO: renamed from: k */
    public int mThemeId;

    /* JADX INFO: renamed from: l */
    public int mOccupiedHeight;

    /* JADX INFO: renamed from: m */
    public int mOccupiedWidth;

    /* JADX INFO: renamed from: n */
    public int mBaseHeight;

    /* JADX INFO: renamed from: o */
    public int mBaseWidth;

    /* JADX INFO: renamed from: p */
    public int mTopPadding;

    /* JADX INFO: renamed from: q */
    public int mBottomPadding;

    /* JADX INFO: renamed from: r */
    public int mLeftPadding;

    /* JADX INFO: renamed from: s */
    public int mRightPadding;

    /* JADX INFO: renamed from: t */
    public KeyVisualAttributes mKeyVisualAttributes;

    /* JADX INFO: renamed from: u */
    public int f5919u;

    /* JADX INFO: renamed from: v */
    public int f5920v;

    /* JADX INFO: renamed from: w */
    public int f5921w;

    /* JADX INFO: renamed from: x */
    public int f5922x;

    /* JADX INFO: renamed from: y */
    public int f5923y;

    /* JADX INFO: renamed from: z */
    public int f5924z;

    /* JADX INFO: renamed from: D */
    public final SortedSet<Key> mSortedKeys = new TreeSet(f5887a);

    /* JADX INFO: renamed from: E */
    public final ArrayList<Key> mShiftKeys = new ArrayList<>();

    /* JADX INFO: renamed from: F */
    public final ArrayList<Key> mAltCodeKeysWhileTyping = new ArrayList<>();

    /* JADX INFO: renamed from: G */
    public final SparseArray<Key> f5894G = new SparseArray<>();

    /* JADX INFO: renamed from: H */
    public final KeyboardIconsSet mIconsSet = new KeyboardIconsSet();

    /* JADX INFO: renamed from: I */
    public final KeyboardTextsSet mTextsSet = new KeyboardTextsSet();

    /* JADX INFO: renamed from: J */
    public final C1018aa f5897J = new C1018aa(this.mTextsSet);

    /* JADX INFO: renamed from: K */
    public C1026ai f5898K = null;

    /* JADX INFO: renamed from: M */
    public int mMostCommonKeyHeight = 0;

    /* JADX INFO: renamed from: N */
    public int mMostCommonKeyWidth = 0;

    /* JADX INFO: renamed from: P */
    public final TouchPositionCorrection mTouchPositionCorrection = new TouchPositionCorrection();

    /* JADX INFO: renamed from: b */
    private int f5904b = 0;

    /* JADX INFO: renamed from: c */
    private int f5905c = 0;

    /* JADX INFO: renamed from: d */
    private final SparseIntArray f5906d = new SparseIntArray();

    /* JADX INFO: renamed from: e */
    private final SparseIntArray f5907e = new SparseIntArray();

    /* JADX INFO: renamed from: b */
    protected void m7170b() {
        this.mSortedKeys.clear();
        this.mShiftKeys.clear();
        m7167a();
    }

    /* JADX INFO: renamed from: a */
    public void m7169a(Key key) {
        KeysCache keysCache = this.mKeysCache;
        if (keysCache != null) {
            key = keysCache.get(key);
        }
        boolean zM6250n = key.m6250n();
        if (zM6250n && key.m6204Z() == 0) {
            return;
        }
        this.mSortedKeys.add(key);
        if (zM6250n) {
            return;
        }
        m7168b(key);
        if (key.m6232c() == -1) {
            this.mShiftKeys.add(key);
        }
        if (key.m6259w()) {
            this.mAltCodeKeysWhileTyping.add(key);
        }
        if (key.m6203Y()) {
            this.f5894G.append(key.m6202X(), key);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m7167a() {
        this.mMostCommonKeyHeight = 0;
        this.f5904b = 0;
        this.f5906d.clear();
        this.f5905c = 0;
        this.mMostCommonKeyWidth = 0;
        this.f5907e.clear();
    }

    /* JADX INFO: renamed from: a */
    private static int updateHistogramCounter(SparseIntArray sparseIntArray, int i) {
        int i2 = (sparseIntArray.indexOfKey(i) >= 0 ? sparseIntArray.get(i) : 0) + 1;
        sparseIntArray.put(i, i2);
        return i2;
    }

    /* JADX INFO: renamed from: b */
    private void m7168b(Key key) {
        int iM6215aa = key.m6215aa() + this.f5923y;
        int iUpdateHistogramCounter = updateHistogramCounter(this.f5906d, iM6215aa);
        if (iUpdateHistogramCounter > this.f5904b) {
            this.f5904b = iUpdateHistogramCounter;
            this.mMostCommonKeyHeight = iM6215aa;
        }
        int iM6204Z = key.m6204Z() + this.f5922x;
        int iUpdateHistogramCounter2 = updateHistogramCounter(this.f5907e, iM6204Z);
        if (iUpdateHistogramCounter2 > this.f5905c) {
            this.f5905c = iUpdateHistogramCounter2;
            this.mMostCommonKeyWidth = iM6204Z;
        }
    }
}
