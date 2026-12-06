package com.blackberry.inputmethod.keyboard;

import android.content.Context;
import android.graphics.Paint;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import com.blackberry.inputmethod.core.utils.StringUtils;
import com.blackberry.inputmethod.core.utils.TypefaceUtils;
import com.blackberry.inputmethod.keyboard.internal.KeyboardBuilder;
import com.blackberry.inputmethod.keyboard.internal.KeyboardParams;
import com.blackberry.inputmethod.keyboard.internal.MoreKeySpec;
import com.blackberry.keyboard.R;

/* JADX INFO: loaded from: classes.dex */
public final class MoreKeysKeyboard extends Keyboard {

    /* JADX INFO: renamed from: a */
    private final int mDefaultCoordX;

    MoreKeysKeyboard(MoreKeysKeyboardParams moreKeysKeyboardParams) {
        super(moreKeysKeyboardParams);
        this.mDefaultCoordX = moreKeysKeyboardParams.m6348a() + (moreKeysKeyboardParams.f5920v / 2);
    }

    /* JADX INFO: renamed from: g */
    public int getDefaultCoordX() {
        return this.mDefaultCoordX;
    }

    @UsedForTesting
    static class MoreKeysKeyboardParams extends KeyboardParams {

        /* JADX INFO: renamed from: a */
        public boolean f5068a;

        /* JADX INFO: renamed from: b */
        int f5069b;

        /* JADX INFO: renamed from: c */
        public int f5070c;

        /* JADX INFO: renamed from: d */
        public int f5071d;

        /* JADX INFO: renamed from: e */
        public int f5072e;

        /* JADX INFO: renamed from: f */
        public int f5073f;

        /* JADX INFO: renamed from: g */
        public int f5074g;

        /* JADX INFO: renamed from: h */
        public int f5075h;

        /* JADX INFO: renamed from: i */
        public int f5076i;

        /* JADX INFO: renamed from: a */
        public void m6351a(int i, int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2, int i7) {
            int iM6344c;
            int iM6345d;
            this.f5068a = z2;
            if (i6 / i3 < Math.min(i, i2)) {
                throw new IllegalArgumentException("Keyboard is too small to hold more keys: " + i6 + " " + i3 + " " + i + " " + i2);
            }
            this.f5920v = i3;
            this.f5919u = i4;
            this.f5070c = ((i + i2) - 1) / i2;
            if (z) {
                iM6344c = Math.min(i, i2);
            } else {
                iM6344c = m6344c(i, i2);
            }
            this.f5071d = iM6344c;
            int i8 = i % iM6344c;
            if (i8 == 0) {
                i8 = iM6344c;
            }
            this.f5072e = i8;
            int i9 = (iM6344c - 1) / 2;
            int i10 = iM6344c - i9;
            int i11 = i5 / i3;
            int i12 = (i6 - i5) / i3;
            if (i9 > i11) {
                i10 = iM6344c - i11;
                i9 = i11;
            } else {
                int i13 = i12 + 1;
                if (i10 > i13) {
                    i9 = iM6344c - i13;
                    i10 = i13;
                }
            }
            if (i11 == i9 && i9 > 0) {
                i9--;
                i10++;
            }
            if (i12 == i10 - 1 && i10 > 1) {
                i9++;
                i10--;
            }
            this.f5073f = i9;
            this.f5074g = i10;
            if (z2) {
                iM6345d = m6342c();
            } else {
                iM6345d = m6345d();
            }
            this.f5069b = iM6345d;
            this.f5075h = i7;
            int i14 = this.f5920v;
            int i15 = this.f5075h;
            this.f5076i = i14 + i15;
            int i16 = (this.f5071d * this.f5076i) - i15;
            this.mOccupiedWidth = i16;
            this.mBaseWidth = i16;
            int i17 = ((this.f5070c * this.f5919u) - this.f5923y) + this.mTopPadding + this.mBottomPadding;
            this.mOccupiedHeight = i17;
            this.mBaseHeight = i17;
        }

        /* JADX INFO: renamed from: c */
        private int m6342c() {
            if (this.f5070c == 1) {
                return 0;
            }
            int i = this.f5072e;
            return (i % 2 == 1 || i == this.f5071d || this.f5073f == 0 || this.f5074g == 1) ? 0 : -1;
        }

        /* JADX INFO: renamed from: d */
        private int m6345d() {
            int i;
            return (this.f5070c == 1 || (i = this.f5072e) == 1 || this.f5071d % 2 == i % 2 || this.f5073f == 0 || this.f5074g == 1) ? 0 : -1;
        }

        /* JADX INFO: renamed from: a */
        int m6349a(int i) {
            return this.f5068a ? m6343c(i) : m6346d(i);
        }

        /* JADX INFO: renamed from: c */
        private int m6343c(int i) {
            int i2 = this.f5071d;
            int i3 = i % i2;
            if (!m6347e(i / i2)) {
                return i3 - this.f5073f;
            }
            int i4 = this.f5072e;
            int i5 = i4 / 2;
            int i6 = i4 - (i5 + 1);
            int i7 = i3 - i6;
            int i8 = this.f5073f + this.f5069b;
            int i9 = this.f5074g - 1;
            if (i9 < i5 || i8 < i6) {
                return i9 < i5 ? i7 - (i5 - i9) : i7 + (i6 - i8);
            }
            return i7;
        }

        /* JADX INFO: renamed from: d */
        private int m6346d(int i) {
            int i2 = this.f5071d;
            int i3 = i % i2;
            int i4 = i / i2;
            int i5 = this.f5073f;
            if (m6347e(i4)) {
                i5 += this.f5069b;
            }
            int i6 = 0;
            if (i3 == 0) {
                return 0;
            }
            int i7 = 1;
            int i8 = 0;
            int i9 = 0;
            do {
                if (i7 < this.f5074g) {
                    i6++;
                    i9 = i7;
                    i7++;
                }
                if (i6 >= i3) {
                    break;
                }
                if (i8 < i5) {
                    i8++;
                    i9 = -i8;
                    i6++;
                }
            } while (i6 < i3);
            return i9;
        }

        /* JADX INFO: renamed from: b */
        private static int m6341b(int i, int i2) {
            int i3 = i % i2;
            if (i3 == 0) {
                return 0;
            }
            return i2 - i3;
        }

        /* JADX INFO: renamed from: c */
        private int m6344c(int i, int i2) {
            int iMin = Math.min(i, i2);
            while (m6341b(i, iMin) >= this.f5070c) {
                iMin--;
            }
            return iMin;
        }

        /* JADX INFO: renamed from: a */
        public int m6348a() {
            return (this.f5073f * this.f5076i) + this.mLeftPadding;
        }

        /* JADX INFO: renamed from: a */
        public int m6350a(int i, int i2) {
            int iM6349a = (m6349a(i) * this.f5076i) + m6348a();
            return m6347e(i2) ? iM6349a + (this.f5069b * (this.f5076i / 2)) : iM6349a;
        }

        /* JADX INFO: renamed from: b */
        public int m6353b(int i) {
            return (((this.f5070c - 1) - i) * this.f5919u) + this.mTopPadding;
        }

        /* JADX INFO: renamed from: a */
        public void m6352a(Key key, int i) {
            if (i == 0) {
                key.m6234c(this);
            }
            if (m6347e(i)) {
                key.m6237d(this);
            }
        }

        /* JADX INFO: renamed from: e */
        private boolean m6347e(int i) {
            int i2 = this.f5070c;
            return i2 > 1 && i == i2 - 1;
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.MoreKeysKeyboard$a */
    public static class C0945a extends KeyboardBuilder<MoreKeysKeyboardParams> {

        /* JADX INFO: renamed from: d */
        private final Key f5077d;

        public C0945a(Context context, Key key, Keyboard keyboard, boolean z, int i, int i2, Paint paint) {
            super(context, new MoreKeysKeyboardParams());
            int iM6354a;
            int i3;
            load(keyboard.mMoreKeysTemplate, keyboard.mId);
            ((MoreKeysKeyboardParams) this.f5867a).f5923y = keyboard.f5315k / 2;
            this.f5077d = key;
            if (z) {
                iM6354a = i;
                i3 = i2 + ((MoreKeysKeyboardParams) this.f5867a).f5923y;
            } else {
                iM6354a = m6354a(key, ((MoreKeysKeyboardParams) this.f5867a).f5920v, context.getResources().getDimension(R.dimen.config_more_keys_keyboard_key_horizontal_padding) + (key.m6193O() ? ((MoreKeysKeyboardParams) this.f5867a).f5920v * 0.2f : 0.0f), paint);
                i3 = keyboard.mMostCommonKeyHeight;
            }
            ((MoreKeysKeyboardParams) this.f5867a).m6351a(key.getMoreKeys().length, key.m6190L(), iM6354a, i3, key.mo6216ab() + (key.m6204Z() / 2), keyboard.mId.mWidth, key.m6191M(), key.m6192N(), key.m6195Q() ? (int) (iM6354a * 0.2f) : 0);
        }

        /* JADX INFO: renamed from: a */
        private static int m6354a(Key key, int i, float f, Paint paint) {
            for (MoreKeySpec moreKeySpec : key.getMoreKeys()) {
                String strD = moreKeySpec.m7447d();
                if (strD != null && StringUtils.m5461a(strD) > 1) {
                    i = Math.max(i, (int) (TypefaceUtils.getStringWidth(strD, paint) + f));
                }
            }
            return i;
        }

        @Override // com.blackberry.inputmethod.keyboard.internal.KeyboardBuilder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MoreKeysKeyboard build() {
            MoreKeysKeyboardParams moreKeysKeyboardParams = (MoreKeysKeyboardParams) this.f5867a;
            int iM6194P = this.f5077d.m6194P();
            MoreKeySpec[] moreKeys = this.f5077d.getMoreKeys();
            for (int i = 0; i < moreKeys.length; i++) {
                MoreKeySpec moreKeySpec = moreKeys[i];
                int i2 = i / moreKeysKeyboardParams.f5071d;
                int iM6350a = moreKeysKeyboardParams.m6350a(i, i2);
                int iM6353b = moreKeysKeyboardParams.m6353b(i2);
                Key keyBuildKey = moreKeySpec.buildKey(iM6350a, iM6353b, iM6194P, moreKeysKeyboardParams);
                moreKeysKeyboardParams.m6352a(keyBuildKey, i2);
                moreKeysKeyboardParams.m7169a(keyBuildKey);
                int iM6349a = moreKeysKeyboardParams.m6349a(i);
                if (moreKeysKeyboardParams.f5075h > 0 && iM6349a != 0) {
                    moreKeysKeyboardParams.m7169a(new C0946b(moreKeysKeyboardParams, iM6349a > 0 ? iM6350a - moreKeysKeyboardParams.f5075h : iM6350a + moreKeysKeyboardParams.f5920v, iM6353b, moreKeysKeyboardParams.f5075h, moreKeysKeyboardParams.f5919u));
                }
            }
            return new MoreKeysKeyboard(moreKeysKeyboardParams);
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.MoreKeysKeyboard$b */
    public static class C0946b extends Key.C0943c {
        public C0946b(KeyboardParams keyboardParams, int i, int i2, int i3, int i4) {
            super(keyboardParams, i, i2, i3, i4);
        }
    }
}
