package com.blackberry.inputmethod.keyboard;

import android.util.SparseArray;
import android.view.KeyEvent;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import com.blackberry.inputmethod.core.utils.C0863ad;
import com.blackberry.inputmethod.core.utils.C0887g;
import com.blackberry.inputmethod.core.utils.StringUtils;
import com.blackberry.inputmethod.keyboard.internal.C1026ai;
import com.blackberry.inputmethod.keyboard.internal.KeyVisualAttributes;
import com.blackberry.inputmethod.keyboard.internal.KeyboardIconsSet;
import com.blackberry.inputmethod.keyboard.internal.KeyboardParams;
import com.blackberry.inputmethod.keyboard.internal.MoreKeySpec;
import com.blackberry.inputmethod.p059e.InterfaceC0922i;
import com.blackberry.nuanceshim.NuanceSDK;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.e */
/* JADX INFO: loaded from: classes.dex */
public class Keyboard {

    /* JADX INFO: renamed from: A */
    private final InterfaceC0922i.a f5304A;

    /* JADX INFO: renamed from: a */
    private final List<Key> mSortedKeys;

    /* JADX INFO: renamed from: b */
    public final KeyboardId mId;

    /* JADX INFO: renamed from: c */
    public final int f5307c;

    /* JADX INFO: renamed from: d */
    public final int f5308d;

    /* JADX INFO: renamed from: e */
    public final int f5309e;

    /* JADX INFO: renamed from: f */
    public final int f5310f;

    /* JADX INFO: renamed from: g */
    public final int f5311g;

    /* JADX INFO: renamed from: h */
    public final int f5312h;

    /* JADX INFO: renamed from: i */
    public final int f5313i;

    /* JADX INFO: renamed from: j */
    public final int f5314j;

    /* JADX INFO: renamed from: k */
    public final int f5315k;

    /* JADX INFO: renamed from: l */
    public final int f5316l;

    /* JADX INFO: renamed from: m */
    public final KeyVisualAttributes mKeyVisualAttributes;

    /* JADX INFO: renamed from: n */
    public final int mMostCommonKeyHeight;

    /* JADX INFO: renamed from: o */
    public final int mMostCommonKeyWidth;

    /* JADX INFO: renamed from: p */
    public final int mMoreKeysTemplate;

    /* JADX INFO: renamed from: q */
    public final int mMaxMoreKeysKeyboardColumn;

    /* JADX INFO: renamed from: r */
    public final List<Key> f5322r;

    /* JADX INFO: renamed from: s */
    public final List<Key> f5323s;

    /* JADX INFO: renamed from: t */
    public final KeyboardIconsSet mIconsSet;

    /* JADX INFO: renamed from: u */
    private final SparseArray<Key> f5325u;

    /* JADX INFO: renamed from: v */
    private final SparseArray<Key> f5326v;

    /* JADX INFO: renamed from: w */
    private final ProximityInfo mProximityInfo;

    /* JADX INFO: renamed from: x */
    private final boolean mProximityCharsCorrectionEnabled;

    /* JADX INFO: renamed from: y */
    private final C1026ai f5329y;

    /* JADX INFO: renamed from: z */
    private final Locale f5330z;

    public Keyboard(KeyboardParams keyboardParams) {
        this.f5325u = new SparseArray<>();
        this.mId = keyboardParams.mId;
        this.f5307c = keyboardParams.mThemeId;
        this.f5308d = keyboardParams.mOccupiedHeight;
        this.f5309e = keyboardParams.mOccupiedWidth;
        this.f5310f = keyboardParams.mBaseHeight;
        this.f5311g = keyboardParams.mBaseWidth;
        this.mMostCommonKeyHeight = keyboardParams.mMostCommonKeyHeight;
        this.mMostCommonKeyWidth = keyboardParams.mMostCommonKeyWidth;
        this.mMoreKeysTemplate = keyboardParams.f5924z;
        this.mMaxMoreKeysKeyboardColumn = keyboardParams.f5888A;
        this.mKeyVisualAttributes = keyboardParams.mKeyVisualAttributes;
        this.f5312h = keyboardParams.mTopPadding;
        this.f5313i = keyboardParams.mLeftPadding;
        this.f5314j = keyboardParams.mRightPadding;
        this.f5315k = keyboardParams.f5923y;
        this.f5316l = keyboardParams.f5922x;
        this.f5326v = keyboardParams.f5894G;
        this.f5330z = keyboardParams.mId.mLocale;
        this.mSortedKeys = new ArrayList(keyboardParams.mSortedKeys);
        this.f5322r = Collections.unmodifiableList(keyboardParams.mShiftKeys);
        this.f5323s = Collections.unmodifiableList(keyboardParams.mAltCodeKeysWhileTyping);
        this.mIconsSet = keyboardParams.mIconsSet;
        this.mProximityInfo = new ProximityInfo(this.f5330z.toString(), keyboardParams.mKeyboardGridWidth, keyboardParams.mKeyboardGridHeight, this.f5309e, this.f5308d, this.mMostCommonKeyWidth, this.mMostCommonKeyHeight, this.mSortedKeys, keyboardParams.mTouchPositionCorrection);
        this.mProximityCharsCorrectionEnabled = keyboardParams.mProximityCharsCorrectionEnabled;
        this.f5329y = keyboardParams.f5898K;
        int iM6595g = m6595g();
        this.f5304A = new InterfaceC0922i.a(iM6595g, iM6595g);
    }

    protected Keyboard(Keyboard keyboard) {
        this.f5325u = new SparseArray<>();
        this.mId = keyboard.mId;
        this.f5307c = keyboard.f5307c;
        this.f5308d = keyboard.f5308d;
        this.f5309e = keyboard.f5309e;
        this.f5310f = keyboard.f5310f;
        this.f5311g = keyboard.f5311g;
        this.mMostCommonKeyHeight = keyboard.mMostCommonKeyHeight;
        this.mMostCommonKeyWidth = keyboard.mMostCommonKeyWidth;
        this.mMoreKeysTemplate = keyboard.mMoreKeysTemplate;
        this.mMaxMoreKeysKeyboardColumn = keyboard.mMaxMoreKeysKeyboardColumn;
        this.mKeyVisualAttributes = keyboard.mKeyVisualAttributes;
        this.f5312h = keyboard.f5312h;
        this.f5313i = keyboard.f5313i;
        this.f5314j = keyboard.f5314j;
        this.f5315k = keyboard.f5315k;
        this.f5316l = keyboard.f5316l;
        this.f5326v = keyboard.f5326v;
        this.f5330z = Locale.getDefault();
        this.mSortedKeys = keyboard.mSortedKeys;
        this.f5322r = keyboard.f5322r;
        this.f5323s = keyboard.f5323s;
        this.mIconsSet = keyboard.mIconsSet;
        this.mProximityInfo = keyboard.mProximityInfo;
        this.mProximityCharsCorrectionEnabled = keyboard.mProximityCharsCorrectionEnabled;
        this.f5329y = keyboard.f5329y;
        this.f5304A = keyboard.f5304A;
    }

    /* JADX INFO: renamed from: a */
    public boolean hasProximityCharsCorrection(int i) {
        if (this.mProximityCharsCorrectionEnabled) {
            return (this.mId.mElementId == 0 || this.mId.mElementId == 2) || Character.isLetter(i);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public boolean m6599a() {
        return (this.mId.m6714f() || this.mId.m6715g() || this.mId.m6716h() || this.mId.m6717i()) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public ProximityInfo getProximityInfo() {
        return this.mProximityInfo;
    }

    /* JADX INFO: renamed from: c */
    public List<Key> getSortedKeys() {
        return this.mSortedKeys;
    }

    /* JADX INFO: renamed from: a */
    public Key m6597a(String str) {
        if (str == null) {
            return null;
        }
        for (Key key : getSortedKeys()) {
            if (str.equals(key.m6243g())) {
                return key;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public Key getKey(int i) {
        if (i == -21) {
            return null;
        }
        synchronized (this.f5325u) {
            int iIndexOfKey = this.f5325u.indexOfKey(i);
            if (iIndexOfKey >= 0) {
                return this.f5325u.valueAt(iIndexOfKey);
            }
            for (Key key : getSortedKeys()) {
                if (key.m6232c() == i) {
                    this.f5325u.put(i, key);
                    return key;
                }
            }
            this.f5325u.put(i, null);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public Key m6607c(int i) {
        String strM6239e;
        for (Key key : getSortedKeys()) {
            if (key.m6253q() && (strM6239e = key.m6239e()) != null && strM6239e.length() > 0) {
                if (StringUtils.m5469a(strM6239e, i)) {
                    return key;
                }
                MoreKeySpec[] moreKeys = key.getMoreKeys();
                if (moreKeys != null && moreKeys.length > 0) {
                    for (MoreKeySpec moreKeySpec : moreKeys) {
                        String strD = moreKeySpec.m7447d();
                        if (strD != null && strD.length() > 0 && StringUtils.m5469a(strD, i)) {
                            return key;
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public boolean hasKey(Key key) {
        synchronized (this.f5325u) {
            if (this.f5325u.indexOfValue(key) >= 0) {
                return true;
            }
            for (Key key2 : getSortedKeys()) {
                if (key2 == key) {
                    this.f5325u.put(key2.m6232c(), key2);
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m6602a(Key key, Key key2) {
        int iIndexOf = this.mSortedKeys.indexOf(key);
        if (iIndexOf <= -1) {
            return false;
        }
        this.mSortedKeys.set(iIndexOf, key2);
        this.mProximityInfo.m7483a();
        int iIndexOfKey = this.f5326v.indexOfKey(key.m6202X());
        if (iIndexOfKey > -1) {
            this.f5326v.setValueAt(iIndexOfKey, key2);
        }
        synchronized (this.f5325u) {
            this.f5325u.put(key2.m6232c(), key2);
        }
        return true;
    }

    public String toString() {
        return this.mId.toString();
    }

    /* JADX INFO: renamed from: a */
    public List<Key> getNearestKeys(int i, int i2) {
        return this.mProximityInfo.getNearestKeys(Math.max(0, Math.min(i, this.f5309e - 1)), Math.max(0, Math.min(i2, this.f5308d - 1)));
    }

    /* JADX INFO: renamed from: a */
    public int[] getCoordinates(int[] iArr) {
        int length = iArr.length;
        int[] iArrM5688a = C0887g.m5688a(length);
        for (int i = 0; i < length; i++) {
            Key keyM6604b = getKey(iArr[i]);
            if (keyM6604b != null) {
                C0887g.m5685a(iArrM5688a, i, keyM6604b.mo6216ab() + (keyM6604b.m6204Z() / 2), keyM6604b.mo6217ac() + (keyM6604b.m6215aa() / 2));
            } else {
                C0887g.m5685a(iArrM5688a, i, -1, -1);
            }
        }
        return iArrM5688a;
    }

    /* JADX INFO: renamed from: d */
    public Key m6611d(int i) {
        return this.f5326v.get(i);
    }

    /* JADX INFO: renamed from: b */
    public String[] m6606b(String str) {
        C1026ai c1026ai = this.f5329y;
        if (c1026ai != null) {
            return c1026ai.m7174b(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public String[] m6609c(String str) {
        C1026ai c1026ai = this.f5329y;
        if (c1026ai != null) {
            return c1026ai.m7175c(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public String[] m6613e(int i) {
        Key keyM6604b = getKey(i);
        if (keyM6604b == null || !keyM6604b.m6222ah()) {
            return null;
        }
        return keyM6604b.m6249m();
    }

    @UsedForTesting
    public HashMap<String, String[]> getMultiTapHash() {
        C1026ai c1026ai = this.f5329y;
        if (c1026ai != null) {
            return c1026ai.getMultiTapHash();
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC0922i.a m6610d() {
        return this.f5304A;
    }

    /* JADX INFO: renamed from: g */
    private int m6595g() {
        int i;
        int i2 = this.mId.mElementId;
        switch (i2) {
            case 5:
                i = 512;
                break;
            case 6:
            case 7:
            case 8:
                i = NuanceSDK.MAX_CONTEXT_LENGTH;
                break;
            default:
                switch (i2) {
                    case 105:
                        i = NuanceSDK.MAX_CONTEXT_LENGTH;
                        break;
                    case 106:
                    case 107:
                    case 108:
                        i = 512;
                        break;
                    default:
                        i = 0;
                        break;
                }
                break;
        }
        if (!"unknown".equals(C0863ad.m5552g())) {
            switch (this.mId.mMode) {
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    i = 512;
                    break;
            }
        }
        return KeyEvent.normalizeMetaState(i);
    }

    /* JADX INFO: renamed from: a */
    public int m6596a(KeyEvent keyEvent) {
        if (!"unknown".equals(C0863ad.m5552g())) {
            return 0;
        }
        switch (this.mId.mMode) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return keyEvent.getNumber();
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m6612e() {
        switch (this.mId.mMode) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m6614f() {
        KeyboardId keyboardId = this.mId;
        return keyboardId != null && keyboardId.mElementId >= 100;
    }
}
