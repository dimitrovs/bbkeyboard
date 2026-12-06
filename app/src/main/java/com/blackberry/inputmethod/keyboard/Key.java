package com.blackberry.inputmethod.keyboard;

import android.R;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import com.blackberry.inputmethod.core.Constants;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.utils.StringUtils;
import com.blackberry.inputmethod.keyboard.internal.KeySpec;
import com.blackberry.inputmethod.keyboard.internal.KeyDrawParams;
import com.blackberry.inputmethod.keyboard.internal.KeySpecParser;
import com.blackberry.inputmethod.keyboard.internal.KeyStyle;
import com.blackberry.inputmethod.keyboard.internal.KeyVisualAttributes;
import com.blackberry.inputmethod.keyboard.internal.KeyboardIconsSet;
import com.blackberry.inputmethod.keyboard.internal.KeyboardParams;
import com.blackberry.inputmethod.keyboard.internal.KeyboardRow;
import com.blackberry.inputmethod.keyboard.internal.MoreKeySpec;
import com.blackberry.nuanceshim.NuanceSDK;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@UsedForTesting
public class Key implements Comparable<Key> {

    /* JADX INFO: renamed from: a */
    private final KeySpec f4943a;

    /* JADX INFO: renamed from: b */
    protected int mCode;

    /* JADX INFO: renamed from: c */
    protected boolean f4945c;

    /* JADX INFO: renamed from: d */
    public String f4946d;

    /* JADX INFO: renamed from: e */
    public final int f4947e;

    /* JADX INFO: renamed from: f */
    private final String f4948f;

    /* JADX INFO: renamed from: g */
    private final int f4949g;

    /* JADX INFO: renamed from: h */
    private final int f4950h;

    /* JADX INFO: renamed from: i */
    private final int f4951i;

    /* JADX INFO: renamed from: j */
    private final int f4952j;

    /* JADX INFO: renamed from: k */
    private final int f4953k;

    /* JADX INFO: renamed from: l */
    private final Rect mHitBox;

    /* JADX INFO: renamed from: m */
    private final MoreKeySpec[] mMoreKeys;

    /* JADX INFO: renamed from: n */
    private final String[] f4956n;

    /* JADX INFO: renamed from: o */
    private final int f4957o;

    /* JADX INFO: renamed from: p */
    private final int f4958p;

    /* JADX INFO: renamed from: q */
    private final KeyVisualAttributes mKeyVisualAttributes;

    /* JADX INFO: renamed from: r */
    private final OptionalAttributes mOptionalAttributes;

    /* JADX INFO: renamed from: s */
    private final int mHashCode;

    /* JADX INFO: renamed from: t */
    private boolean f4962t;

    /* JADX INFO: renamed from: u */
    private boolean f4963u;

    /* JADX INFO: renamed from: v */
    private boolean f4964v;

    /* JADX INFO: renamed from: c */
    private static boolean needsToUpperCase(int i, int i2) {
        if ((i & 65536) != 0) {
            return false;
        }
        switch (i2) {
            case 1:
            case 2:
            case 3:
            case 4:
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.Key$b */
    private static final class OptionalAttributes {

        /* JADX INFO: renamed from: a */
        public final KeySpec f4968a;

        /* JADX INFO: renamed from: b */
        public final EnumC0963c f4969b;

        /* JADX INFO: renamed from: c */
        public final int f4970c;

        /* JADX INFO: renamed from: d */
        public final int f4971d;

        /* JADX INFO: renamed from: e */
        public final int f4972e;

        /* JADX INFO: renamed from: f */
        public final int[] f4973f = new int[10];

        /* JADX INFO: renamed from: g */
        public final int f4974g;

        /* JADX INFO: renamed from: h */
        public final int f4975h;

        private OptionalAttributes(KeySpec c1065x, EnumC0963c enumC0963c, int i, int i2, int i3, int[] iArr, int i4, int i5) {
            this.f4968a = c1065x;
            this.f4969b = enumC0963c;
            this.f4970c = i;
            this.f4971d = i2;
            this.f4972e = i3;
            for (int i6 = 0; i6 < iArr.length; i6++) {
                this.f4973f[i6] = iArr[i6];
            }
            this.f4974g = i4;
            this.f4975h = i5;
        }

        /* JADX INFO: renamed from: a */
        public static OptionalAttributes m6264a(KeySpec c1065x, EnumC0963c enumC0963c, int i, int i2, int i3, int[] iArr, int i4, int i5) {
            if ((c1065x == null || c1065x.equals(KeySpec.m7444a())) && enumC0963c == EnumC0963c.HIDDEN) {
                if (i == -21 && i2 == 0 && i4 == 0 && i5 == 0) {
                    boolean z = false;
                    for (int i6 : iArr) {
                        if (i6 != 0) {
                            z = true;
                        }
                    }
                    if (!z) {
                        return null;
                    }
                }
            }
            return new OptionalAttributes(c1065x, enumC0963c, i, i2, i3, iArr, i4, i5);
        }
    }

    public Key(KeySpec c1065x, KeySpec c1065x2, EnumC0963c enumC0963c, String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, String str2, MoreKeySpec[] moreKeySpecArr, String[] strArr, int i9, int i10, int i11) {
        this.mHitBox = new Rect();
        this.f4945c = true;
        this.f4963u = true;
        this.f4964v = false;
        if (c1065x == null) {
            throw new IllegalArgumentException("Invalid null keySpec argument.");
        }
        this.f4943a = c1065x;
        this.f4951i = i6 - i8;
        this.f4950h = i5 - i7;
        this.f4948f = str;
        this.f4949g = i;
        this.mCode = i2;
        this.f4958p = i10;
        if (moreKeySpecArr != null) {
            this.mMoreKeys = new MoreKeySpec[moreKeySpecArr.length];
            System.arraycopy(moreKeySpecArr, 0, this.mMoreKeys, 0, moreKeySpecArr.length);
        } else {
            this.mMoreKeys = null;
        }
        if (strArr != null) {
            this.f4956n = new String[strArr.length];
            System.arraycopy(strArr, 0, this.f4956n, 0, strArr.length);
        } else {
            this.f4956n = null;
        }
        this.f4957o = i9;
        this.mOptionalAttributes = OptionalAttributes.m6264a(c1065x2, enumC0963c, -21, 0, 0, new int[10], 0, 0);
        this.f4963u = this.f4943a.m7445b() != -21;
        this.f4952j = (i7 / 2) + i3;
        this.f4953k = i4;
        this.mHitBox.set(i3, i4, i3 + i5 + 1, i4 + i6);
        this.mKeyVisualAttributes = null;
        this.f4946d = str2;
        this.f4947e = i11;
        this.mHashCode = computeHashCode(this);
    }

    public Key(String str, String str2, EnumC0963c enumC0963c, TypedArray typedArray, KeyStyle keyStyle, KeyboardParams keyboardParams, KeyboardRow keyboardRow) {
        int iCodePointAt;
        String strM6198T;
        String strM6173a;
        MoreKeySpec[] moreKeySpecArr;
        KeySpec c1065x;
        this.mHitBox = new Rect();
        this.f4945c = true;
        this.f4963u = true;
        this.f4964v = false;
        float f = m6250n() ? 0.0f : keyboardParams.f5922x;
        int rowHeight = keyboardRow.getRowHeight();
        float keyX = keyboardRow.getKeyX(typedArray);
        float fM7181b = m6250n() ? keyboardRow.m7181b(typedArray, keyX) : keyboardRow.m7176a(typedArray, keyX);
        int currentY = keyboardRow.getCurrentY();
        float f2 = keyX + fM7181b;
        if (Math.round(f2) > f2) {
            this.f4950h = Math.round((fM7181b - f) + 0.5f);
        } else {
            this.f4950h = Math.round(fM7181b - f);
        }
        this.f4952j = Math.round((f / 2.0f) + keyX);
        this.f4953k = currentY;
        int iRound = Math.round(typedArray.getFraction(6, rowHeight, rowHeight, rowHeight));
        this.f4951i = iRound - keyboardParams.f5923y;
        this.mHitBox.set(Math.round(keyX), currentY, Math.round(f2) + 1, iRound + currentY);
        keyboardRow.setCurrentX(f2);
        this.mCode = keyStyle.getInt(typedArray, 2, keyboardRow.m7187f());
        int i = keyboardParams.mBaseWidth;
        int iRound2 = Math.round(typedArray.getFraction(45, i, i, 0.0f));
        int iRound3 = Math.round(typedArray.getFraction(46, i, i, 0.0f));
        int[] iArrM7451a = KeySpecParser.m7451a(keyStyle.m7463a(typedArray, 16));
        this.f4949g = keyboardRow.m7186e() | keyStyle.getFlags(typedArray, 17);
        boolean zNeedsToUpperCase = needsToUpperCase(this.f4949g, keyboardParams.mId.mElementId);
        Locale locale = keyboardParams.mId.mLocale;
        int iM7456d = KeySpecParser.m7456d(keyStyle.mo7100b(typedArray, 15));
        int iM7456d2 = KeySpecParser.m7456d(keyStyle.mo7100b(typedArray, 14));
        String str3 = (this.f4949g & 262144) != 0 ? keyboardParams.mId.f5552m : null;
        if ((this.f4949g & 1073741824) != 0) {
            this.f4948f = null;
        } else {
            this.f4948f = StringUtils.toUpperCaseOfStringForLocale(keyStyle.mo7100b(typedArray, 7), zNeedsToUpperCase, locale);
        }
        if (m6184F() && m6175al()) {
            String str4 = this.f4948f;
            iCodePointAt = str4 != null ? str4.codePointAt(0) : -21;
        } else {
            iCodePointAt = -21;
        }
        this.f4943a = new KeySpec(str, str3, iCodePointAt, zNeedsToUpperCase, locale);
        int flags = keyStyle.getFlags(typedArray, 4);
        String[] strArrMo7099a = keyStyle.mo7099a(typedArray, 40, true);
        int i2 = keyStyle.getInt(typedArray, 39, keyboardParams.f5888A) | 0;
        int intValue = MoreKeySpec.getIntValue(strArrMo7099a, "!autoColumnOrder!", -1);
        i2 = intValue > 0 ? (intValue & 255) | 256 : i2;
        int intValue2 = MoreKeySpec.getIntValue(strArrMo7099a, "!fixedColumnOrder!", -1);
        i2 = intValue2 > 0 ? (intValue2 & 255) | 768 : i2;
        i2 = MoreKeySpec.getBooleanValue(strArrMo7099a, "!hasLabels!") ? i2 | 1073741824 : i2;
        i2 = MoreKeySpec.getBooleanValue(strArrMo7099a, "!needsDividers!") ? i2 | 536870912 : i2;
        this.f4957o = MoreKeySpec.getBooleanValue(strArrMo7099a, "!noPanelAutoMoreKey!") ? i2 | 268435456 : i2;
        String[] strArrInsertAdditionalMoreKeys = MoreKeySpec.insertAdditionalMoreKeys(strArrMo7099a, (this.f4949g & Integer.MIN_VALUE) != 0 ? null : keyStyle.m7463a(typedArray, 0));
        if (m6232c() > 0) {
            String strNewSingleCodePointString = StringUtils.newSingleCodePointString(m6232c());
            String strM6173a2 = m6173a(strNewSingleCodePointString, zNeedsToUpperCase, locale, str);
            String str5 = zNeedsToUpperCase ? strNewSingleCodePointString : null;
            strM6173a = strM6173a2;
            strM6198T = str5;
        } else if (m6232c() == -4) {
            strM6173a = m6173a(m6198T(), zNeedsToUpperCase, locale, str);
            strM6198T = zNeedsToUpperCase ? m6198T() : null;
        } else {
            strM6198T = null;
            strM6173a = null;
        }
        int i3 = strM6173a != null ? 1 : 0;
        int length = strArrInsertAdditionalMoreKeys != null ? strArrInsertAdditionalMoreKeys.length : 0;
        if (length > 0 || i3 > 0) {
            flags |= 8;
            MoreKeySpec[] moreKeySpecArr2 = new MoreKeySpec[i3 + length];
            if (strM6173a != null) {
                moreKeySpecArr2[0] = new MoreKeySpec(strM6173a, false, locale);
            }
            int i4 = i3;
            for (int i5 = 0; i5 < length; i5++) {
                moreKeySpecArr2[i4] = new MoreKeySpec(strArrInsertAdditionalMoreKeys[i5], zNeedsToUpperCase, locale);
                if (strM6198T == null || !locale.getLanguage().equals("el") || !moreKeySpecArr2[i4].m7447d().equals(strM6198T)) {
                    i4++;
                }
            }
            if (i4 != moreKeySpecArr2.length) {
                moreKeySpecArr = new MoreKeySpec[i4];
                System.arraycopy(moreKeySpecArr2, 0, moreKeySpecArr, 0, i4);
            } else {
                moreKeySpecArr = moreKeySpecArr2;
            }
            this.mMoreKeys = moreKeySpecArr;
        } else {
            this.mMoreKeys = null;
        }
        this.f4956n = keyStyle.mo7099a(typedArray, 41, true);
        int upperCaseOfCodeForLocale = StringUtils.toUpperCaseOfCodeForLocale(KeySpecParser.parseCode(keyStyle.mo7100b(typedArray, 1), -21), zNeedsToUpperCase, locale);
        int i6 = keyStyle.getInt(typedArray, 23, -1);
        if (str2 == null) {
            c1065x = KeySpec.m7444a();
        } else {
            flags |= 8;
            c1065x = new KeySpec(str2, zNeedsToUpperCase, locale);
        }
        this.mOptionalAttributes = OptionalAttributes.m6264a(c1065x, enumC0963c, upperCaseOfCodeForLocale, iM7456d, iM7456d2, iArrM7451a, iRound2, iRound3);
        this.mKeyVisualAttributes = KeyVisualAttributes.newInstance(typedArray);
        this.f4958p = flags;
        this.f4963u = this.f4943a.m7445b() != -21;
        this.f4946d = keyStyle.mo7100b(typedArray, 32);
        this.f4947e = i6;
        this.mHashCode = computeHashCode(this);
    }

    protected Key(Key key) {
        this.mHitBox = new Rect();
        this.f4945c = true;
        this.f4963u = true;
        this.f4964v = false;
        this.f4943a = key.f4943a;
        this.f4948f = key.f4948f;
        this.f4949g = key.f4949g;
        this.f4950h = key.f4950h;
        this.f4951i = key.f4951i;
        this.f4952j = key.f4952j;
        this.f4953k = key.f4953k;
        this.mHitBox.set(key.mHitBox);
        this.mMoreKeys = (MoreKeySpec[]) key.mMoreKeys.clone();
        this.f4956n = key.f4956n;
        this.f4957o = key.f4957o;
        this.mCode = key.mCode;
        this.f4958p = key.f4958p;
        this.mKeyVisualAttributes = key.mKeyVisualAttributes;
        this.mOptionalAttributes = key.mOptionalAttributes;
        this.mHashCode = key.mHashCode;
        this.f4962t = key.f4962t;
        this.f4963u = key.f4963u;
        this.f4964v = key.f4964v;
        this.f4947e = -1;
    }

    public Key(Key key, KeySpec c1065x, MoreKeySpec[] moreKeySpecArr) {
        this.mHitBox = new Rect();
        this.f4945c = true;
        this.f4963u = true;
        this.f4964v = false;
        this.f4943a = c1065x;
        this.f4948f = key.f4948f;
        this.f4949g = key.f4949g;
        this.f4950h = key.f4950h;
        this.f4951i = key.f4951i;
        this.f4952j = key.f4952j;
        this.f4953k = key.f4953k;
        this.mHitBox.set(key.mHitBox);
        this.mMoreKeys = (MoreKeySpec[]) moreKeySpecArr.clone();
        this.f4956n = key.f4956n;
        this.f4957o = key.f4957o;
        this.mCode = key.mCode;
        this.f4958p = key.f4958p;
        this.mKeyVisualAttributes = key.mKeyVisualAttributes;
        this.mOptionalAttributes = key.mOptionalAttributes;
        this.mHashCode = key.mHashCode;
        this.f4962t = key.f4962t;
        this.f4963u = key.f4963u;
        this.f4964v = key.f4964v;
        this.f4947e = -1;
    }

    /* JADX INFO: renamed from: b */
    private static int computeHashCode(Key key) {
        Object[] objArr = new Object[13];
        int iHashCode = 0;
        objArr[0] = Integer.valueOf(key.f4952j);
        objArr[1] = Integer.valueOf(key.f4953k);
        objArr[2] = Integer.valueOf(key.f4950h);
        objArr[3] = Integer.valueOf(key.f4951i);
        objArr[4] = Integer.valueOf(key.f4943a.hashCode());
        objArr[5] = key.f4948f;
        objArr[6] = Integer.valueOf(key.mCode);
        objArr[7] = Integer.valueOf(Arrays.hashCode(key.mMoreKeys));
        objArr[8] = Integer.valueOf(Arrays.hashCode(key.f4956n));
        objArr[9] = key.m6198T();
        objArr[10] = Integer.valueOf(key.f4958p);
        objArr[11] = Integer.valueOf(key.f4949g);
        OptionalAttributes optionalAttributes = key.mOptionalAttributes;
        if (optionalAttributes != null && optionalAttributes.f4968a != null) {
            iHashCode = key.mOptionalAttributes.f4968a.hashCode();
        }
        objArr[12] = Integer.valueOf(iHashCode);
        return Arrays.hashCode(objArr);
    }

    /* JADX INFO: renamed from: c */
    private boolean equalsInternal(Key key) {
        if (this == key) {
            return true;
        }
        return key.f4952j == this.f4952j && key.f4953k == this.f4953k && key.f4950h == this.f4950h && key.f4951i == this.f4951i && this.f4943a.equals(key.f4943a) && TextUtils.equals(key.f4948f, this.f4948f) && key.mCode == this.mCode && Arrays.equals(key.mMoreKeys, this.mMoreKeys) && Arrays.equals(key.f4956n, this.f4956n) && key.f4958p == this.f4958p && key.f4949g == this.f4949g;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a */
    public int compareTo(Key key) {
        if (equalsInternal(key)) {
            return 0;
        }
        return this.mHashCode > key.mHashCode ? 1 : -1;
    }

    public int hashCode() {
        return this.mHashCode;
    }

    public boolean equals(Object obj) {
        return (obj instanceof Key) && equalsInternal((Key) obj);
    }

    public String toString() {
        return m6210a() + " " + mo6216ab() + "," + mo6217ac() + " " + m6204Z() + "x" + m6215aa();
    }

    /* JADX INFO: renamed from: a */
    public String m6210a() {
        int iM6232c = m6232c();
        if (iM6232c == -4) {
            return m6198T();
        }
        return Constants.printableCode(iM6232c);
    }

    /* JADX INFO: renamed from: b */
    public KeySpec m6228b() {
        return this.f4943a;
    }

    /* JADX INFO: renamed from: c */
    public int m6232c() {
        return this.f4943a.m7445b();
    }

    /* JADX INFO: renamed from: d */
    public int m6235d() {
        OptionalAttributes optionalAttributes = this.mOptionalAttributes;
        if (optionalAttributes != null) {
            return optionalAttributes.f4968a.m7445b();
        }
        return -21;
    }

    /* JADX INFO: renamed from: e */
    public String m6239e() {
        return this.f4943a.m7447d();
    }

    /* JADX INFO: renamed from: f */
    public String m6241f() {
        OptionalAttributes optionalAttributes = this.mOptionalAttributes;
        if (optionalAttributes != null) {
            return optionalAttributes.f4968a.m7447d();
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public String m6243g() {
        return this.f4946d;
    }

    /* JADX INFO: renamed from: h */
    public String m6244h() {
        return this.f4948f;
    }

    /* JADX INFO: renamed from: i */
    public MoreKeySpec[] getMoreKeys() {
        return this.mMoreKeys;
    }

    /* JADX INFO: renamed from: j */
    public int m6246j() {
        return this.f4958p;
    }

    /* JADX INFO: renamed from: k */
    public int m6247k() {
        return this.f4949g;
    }

    /* JADX INFO: renamed from: l */
    public int getCode() {
        return this.mCode;
    }

    /* JADX INFO: renamed from: m */
    public String[] m6249m() {
        String[] strArr = this.f4956n;
        if (strArr != null) {
            return (String[]) Arrays.copyOf(strArr, strArr.length);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m6211a(KeyboardParams keyboardParams) {
        this.mHitBox.left = keyboardParams.mLeftPadding;
    }

    /* JADX INFO: renamed from: b */
    public void m6229b(KeyboardParams keyboardParams) {
        this.mHitBox.right = keyboardParams.mOccupiedWidth - keyboardParams.mRightPadding;
    }

    /* JADX INFO: renamed from: c */
    public void m6234c(KeyboardParams keyboardParams) {
        this.mHitBox.top = keyboardParams.mTopPadding;
    }

    /* JADX INFO: renamed from: d */
    public void m6237d(KeyboardParams keyboardParams) {
        this.mHitBox.bottom = keyboardParams.mOccupiedHeight + keyboardParams.mBottomPadding;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m6250n() {
        return this instanceof C0943c;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m6251o() {
        return this.f4945c;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m6252p() {
        return this.mCode == 5;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m6253q() {
        return this.mCode == 1;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m6254r() {
        return m6232c() == -1;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m6255s() {
        return Settings.getInstance().getCurrent().f4123bf && m6232c() == -3;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m6256t() {
        int iM6232c = m6232c();
        return iM6232c == -1 || iM6232c == -3 || iM6232c == -15;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m6257u() {
        return (this.f4958p & 1) != 0;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m6258v() {
        return (this.f4958p & 2) != 0;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m6259w() {
        return (this.f4958p & 4) != 0;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m6260x() {
        return (this.f4958p & 8) != 0 && (this.f4949g & 131072) == 0;
    }

    /* JADX INFO: renamed from: y */
    public KeyVisualAttributes getVisualAttributes() {
        return this.mKeyVisualAttributes;
    }

    /* JADX INFO: renamed from: a */
    public final Typeface m6206a(KeyDrawParams keyDrawParams) {
        int i = this.f4949g & 48;
        if (i == 16) {
            return Typeface.DEFAULT;
        }
        if (i == 32) {
            return Typeface.MONOSPACE;
        }
        return keyDrawParams.mTypeface;
    }

    /* JADX INFO: renamed from: b */
    public final int m6226b(KeyDrawParams keyDrawParams) {
        int i = this.f4949g & 448;
        if (i == 64) {
            return keyDrawParams.f6236d;
        }
        if (i == 128) {
            return keyDrawParams.f6234b;
        }
        if (i == 192) {
            return keyDrawParams.f6235c;
        }
        if (i != 320) {
            return StringUtils.m5461a(m6239e()) == 1 ? keyDrawParams.f6234b : keyDrawParams.f6235c;
        }
        return keyDrawParams.f6240h;
    }

    /* JADX INFO: renamed from: c */
    public final int m6233c(KeyDrawParams keyDrawParams) {
        if ((this.f4949g & 524288) != 0) {
            return keyDrawParams.f6245m;
        }
        return m6175al() ? keyDrawParams.f6243k : keyDrawParams.f6242j;
    }

    /* JADX INFO: renamed from: d */
    public final int m6236d(KeyDrawParams keyDrawParams) {
        if (m6185G()) {
            return keyDrawParams.f6240h;
        }
        if (m6184F()) {
            return keyDrawParams.f6238f;
        }
        if (m6186H()) {
            return keyDrawParams.f6239g;
        }
        return keyDrawParams.f6237e;
    }

    /* JADX INFO: renamed from: e */
    public final int m6238e(KeyDrawParams keyDrawParams) {
        if (m6185G()) {
            return keyDrawParams.f6247o;
        }
        if (m6184F()) {
            return m6175al() ? keyDrawParams.f6249q : keyDrawParams.f6248p;
        }
        return keyDrawParams.f6246n;
    }

    /* JADX INFO: renamed from: z */
    public final String m6262z() {
        return m6175al() ? this.f4948f : m6239e();
    }

    /* JADX INFO: renamed from: ak */
    private boolean m6174ak() {
        return (this.f4949g & 128) != 0 || StringUtils.m5461a(m6262z()) == 1;
    }

    /* JADX INFO: renamed from: f */
    public final int m6240f(KeyDrawParams keyDrawParams) {
        if (m6174ak()) {
            return keyDrawParams.f6241i;
        }
        return keyDrawParams.f6234b;
    }

    /* JADX INFO: renamed from: g */
    public Typeface m6242g(KeyDrawParams keyDrawParams) {
        if (m6174ak()) {
            return m6206a(keyDrawParams);
        }
        return Typeface.DEFAULT_BOLD;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m6213a(int i) {
        return ((i | this.f4949g) & 2) != 0;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m6179A() {
        return (this.f4949g & 4) != 0;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m6180B() {
        return (this.f4949g & 8) != 0;
    }

    /* JADX INFO: renamed from: C */
    public final boolean m6181C() {
        OptionalAttributes optionalAttributes = this.mOptionalAttributes;
        return (optionalAttributes == null || optionalAttributes.f4968a == null || this.mOptionalAttributes.f4968a.equals(KeySpec.m7444a())) ? false : true;
    }

    /* JADX INFO: renamed from: D */
    public EnumC0963c m6182D() {
        OptionalAttributes optionalAttributes = this.mOptionalAttributes;
        return optionalAttributes != null ? optionalAttributes.f4969b : EnumC0963c.HIDDEN;
    }

    /* JADX INFO: renamed from: E */
    public final boolean m6183E() {
        return (this.f4949g & 512) != 0;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m6184F() {
        return ((this.f4949g & NuanceSDK.MAX_CONTEXT_LENGTH) == 0 || TextUtils.isEmpty(this.f4948f)) ? false : true;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m6185G() {
        return (this.f4949g & 2048) != 0;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m6186H() {
        return ((this.f4949g & 8192) == 0 || TextUtils.isEmpty(this.f4948f)) ? false : true;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m6187I() {
        return (this.f4949g & 16384) != 0;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m6188J() {
        return (this.f4949g & 49152) == 49152;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m6231b(int i) {
        return ((i | this.f4949g) & 1048576) != 0;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m6189K() {
        return (this.f4949g & 262144) != 0;
    }

    /* JADX INFO: renamed from: al */
    private final boolean m6175al() {
        return ((this.f4949g & 131072) == 0 || TextUtils.isEmpty(this.f4948f)) ? false : true;
    }

    /* JADX INFO: renamed from: L */
    public final int m6190L() {
        return this.f4957o & 255;
    }

    /* JADX INFO: renamed from: M */
    public final boolean m6191M() {
        return (this.f4957o & 256) != 0;
    }

    /* JADX INFO: renamed from: N */
    public final boolean m6192N() {
        return (this.f4957o & 512) != 0;
    }

    /* JADX INFO: renamed from: O */
    public final boolean m6193O() {
        return (this.f4957o & 1073741824) != 0;
    }

    /* JADX INFO: renamed from: P */
    public final int m6194P() {
        return (m6193O() ? 192 : 128) | 16384;
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m6195Q() {
        return (this.f4957o & 536870912) != 0;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m6196R() {
        return (this.f4957o & 268435456) != 0;
    }

    /* JADX INFO: renamed from: S */
    public int m6197S() {
        return this.f4957o;
    }

    /* JADX INFO: renamed from: T */
    public final String m6198T() {
        return this.f4943a.m7448e();
    }

    /* JADX INFO: renamed from: U */
    public final int m6199U() {
        OptionalAttributes optionalAttributes = this.mOptionalAttributes;
        if (optionalAttributes != null) {
            return optionalAttributes.f4970c;
        }
        return -21;
    }

    /* JADX INFO: renamed from: V */
    public int m6200V() {
        return this.f4943a.m7446c();
    }

    /* JADX INFO: renamed from: W */
    public int m6201W() {
        OptionalAttributes optionalAttributes = this.mOptionalAttributes;
        if (optionalAttributes != null) {
            return optionalAttributes.f4968a.m7446c();
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public Drawable m6208a(KeyboardIconsSet keyboardIconsSet) {
        return keyboardIconsSet.getIconDrawable(m6201W());
    }

    /* JADX INFO: renamed from: a */
    public Drawable getIcon(KeyboardIconsSet keyboardIconsSet, int i) {
        OptionalAttributes optionalAttributes = this.mOptionalAttributes;
        int iM6200V = optionalAttributes != null ? optionalAttributes.f4971d : 0;
        int i2 = optionalAttributes != null ? optionalAttributes.f4972e : 0;
        if (this.f4963u) {
            iM6200V = !this.f4964v ? m6200V() : i2;
        }
        Drawable iconDrawable = keyboardIconsSet.getIconDrawable(iM6200V);
        if (iconDrawable != null) {
            iconDrawable.setAlpha(i);
        }
        return iconDrawable;
    }

    /* JADX INFO: renamed from: a */
    public Drawable m6209a(KeyboardIconsSet keyboardIconsSet, int i, int i2) {
        OptionalAttributes optionalAttributes = this.mOptionalAttributes;
        if (optionalAttributes != null && optionalAttributes.f4973f[i2] != 0) {
            return keyboardIconsSet.getIconDrawable(optionalAttributes.f4973f[i2]);
        }
        return getIcon(keyboardIconsSet, i);
    }

    /* JADX INFO: renamed from: b */
    public Drawable m6227b(KeyboardIconsSet keyboardIconsSet) {
        return keyboardIconsSet.getIconDrawable(m6200V());
    }

    /* JADX INFO: renamed from: X */
    public final int m6202X() {
        return this.f4947e;
    }

    /* JADX INFO: renamed from: Y */
    public final boolean m6203Y() {
        return m6202X() != -1;
    }

    /* JADX INFO: renamed from: Z */
    public int m6204Z() {
        return this.f4950h;
    }

    /* JADX INFO: renamed from: aa */
    public int m6215aa() {
        return this.f4951i;
    }

    /* JADX INFO: renamed from: ab */
    public int mo6216ab() {
        return this.f4952j;
    }

    /* JADX INFO: renamed from: ac */
    public int mo6217ac() {
        return this.f4953k;
    }

    /* JADX INFO: renamed from: ad */
    public final int m6218ad() {
        int iMo6216ab = mo6216ab();
        OptionalAttributes optionalAttributes = this.mOptionalAttributes;
        return optionalAttributes == null ? iMo6216ab : iMo6216ab + optionalAttributes.f4974g;
    }

    /* JADX INFO: renamed from: ae */
    public final int m6219ae() {
        OptionalAttributes optionalAttributes = this.mOptionalAttributes;
        return optionalAttributes == null ? this.f4950h : (this.f4950h - optionalAttributes.f4974g) - optionalAttributes.f4975h;
    }

    /* JADX INFO: renamed from: af */
    public void m6220af() {
        this.f4962t = true;
    }

    /* JADX INFO: renamed from: ag */
    public void m6221ag() {
        this.f4962t = false;
    }

    /* JADX INFO: renamed from: ah */
    public final boolean m6222ah() {
        return this.f4963u;
    }

    /* JADX INFO: renamed from: a */
    public void m6212a(boolean z) {
        this.f4963u = z;
    }

    /* JADX INFO: renamed from: b */
    public void m6230b(boolean z) {
        this.f4964v = z;
    }

    /* JADX INFO: renamed from: ai */
    public Rect getHitBox() {
        return this.mHitBox;
    }

    /* JADX INFO: renamed from: a */
    public boolean isOnKey(int i, int i2) {
        return this.mHitBox.contains(i, i2);
    }

    /* JADX INFO: renamed from: b */
    public int squaredDistanceToEdge(int i, int i2) {
        int iMo6216ab = mo6216ab();
        int i3 = this.f4950h + iMo6216ab;
        int iMo6217ac = mo6217ac();
        int i4 = this.f4951i + iMo6217ac;
        if (i >= iMo6216ab) {
            iMo6216ab = i > i3 ? i3 : i;
        }
        if (i2 >= iMo6217ac) {
            iMo6217ac = i2 > i4 ? i4 : i2;
        }
        int i5 = i - iMo6216ab;
        int i6 = i2 - iMo6217ac;
        return (i5 * i5) + (i6 * i6);
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.Key$a */
    static class C0941a {

        /* JADX INFO: renamed from: a */
        public static final C0941a[] f4965a = {new C0941a(R.attr.state_empty), new C0941a(new int[0]), new C0941a(new int[0]), new C0941a(R.attr.state_checkable), new C0941a(R.attr.state_checkable, R.attr.state_checked), new C0941a(R.attr.state_active), new C0941a(new int[0]), new C0941a(new int[0]), new C0941a(new int[0]), new C0941a(new int[0])};

        /* JADX INFO: renamed from: b */
        private final int[] f4966b;

        /* JADX INFO: renamed from: c */
        private final int[] f4967c;

        private C0941a(int... iArr) {
            this.f4966b = iArr;
            this.f4967c = Arrays.copyOf(iArr, iArr.length + 1);
            this.f4967c[iArr.length] = 16842919;
        }

        /* JADX INFO: renamed from: a */
        public int[] m6263a(boolean z) {
            return z ? this.f4967c : this.f4966b;
        }
    }

    /* JADX INFO: renamed from: a */
    public final Drawable m6207a(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        int i = this.mCode;
        if (i != 2) {
            switch (i) {
                case 6:
                    drawable = drawable3;
                    break;
                case 7:
                    drawable = drawable4;
                    break;
                case 8:
                    drawable = drawable5;
                    break;
                case 9:
                    drawable = drawable6;
                    break;
            }
        } else {
            drawable = drawable2;
        }
        drawable.setState(C0941a.f4965a[this.mCode].m6263a(this.f4962t));
        return drawable;
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.Key$c */
    public static class C0943c extends Key {
        @Override // com.blackberry.inputmethod.keyboard.Key, java.lang.Comparable
        public /* synthetic */ int compareTo(Key key) {
            return super.compareTo(key);
        }

        public C0943c(TypedArray typedArray, KeyStyle keyStyle, KeyboardParams keyboardParams, KeyboardRow keyboardRow) {
            super(null, null, EnumC0963c.HIDDEN, typedArray, keyStyle, keyboardParams, keyboardRow);
            this.mCode = keyStyle.getInt(typedArray, 2, 0);
            this.f4945c = this.mCode != 0;
        }

        protected C0943c(KeyboardParams keyboardParams, int i, int i2, int i3, int i4) {
            super(KeySpec.m7444a(), KeySpec.m7444a(), EnumC0963c.HIDDEN, null, 0, 0, i, i2, i3, i4, keyboardParams.f5922x, keyboardParams.f5923y, null, null, null, 0, 2, -1);
        }
    }

    /* JADX INFO: renamed from: aj */
    public String m6224aj() {
        if (this.mMoreKeys == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (true) {
            MoreKeySpec[] moreKeySpecArr = this.mMoreKeys;
            if (i < moreKeySpecArr.length) {
                sb.append(moreKeySpecArr[i].m7447d());
                i++;
            } else {
                return sb.toString();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private String m6173a(String str, boolean z, Locale locale, String str2) {
        String upperCase;
        if (str == null) {
            return null;
        }
        if (z) {
            upperCase = (locale.getLanguage().equals("el") && str2.equals("ς")) ? "ς" : str.toLowerCase(locale);
        } else {
            upperCase = str.toUpperCase(locale);
        }
        if (upperCase == null || upperCase.equals(str)) {
            return null;
        }
        return upperCase;
    }
}
