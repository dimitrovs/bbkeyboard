package com.blackberry.inputmethod.core.suggestions;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import com.blackberry.inputmethod.core.SuggestedWords;
import com.blackberry.inputmethod.core.utils.TypefaceUtils;
import com.blackberry.inputmethod.keyboard.EnumC0963c;
import com.blackberry.inputmethod.keyboard.Key;
import com.blackberry.inputmethod.keyboard.Keyboard;
import com.blackberry.inputmethod.keyboard.internal.KeySpec;
import com.blackberry.inputmethod.keyboard.internal.KeyboardBuilder;
import com.blackberry.inputmethod.keyboard.internal.KeyboardIconsSet;
import com.blackberry.inputmethod.keyboard.internal.KeyboardParams;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.suggestions.a */
/* JADX INFO: loaded from: classes.dex */
public final class MoreSuggestions extends Keyboard {

    /* JADX INFO: renamed from: a */
    public final SuggestedWords f4340a;

    MoreSuggestions(d dVar, SuggestedWords suggestedWords) {
        super(dVar);
        this.f4340a = suggestedWords;
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.suggestions.a$d */
    private static final class d extends KeyboardParams {

        /* JADX INFO: renamed from: h */
        private static final int[][] f4347h = {new int[]{0}, new int[]{1, 0}, new int[]{1, 0, 2}};

        /* JADX INFO: renamed from: a */
        public Drawable mMoreKeysDivider;

        /* JADX INFO: renamed from: b */
        public int f4349b;

        /* JADX INFO: renamed from: c */
        private final int[] f4350c = new int[SuggestedWords.m4282g()];

        /* JADX INFO: renamed from: d */
        private final int[] f4351d = new int[SuggestedWords.m4282g()];

        /* JADX INFO: renamed from: e */
        private final int[] f4352e = new int[SuggestedWords.m4282g()];

        /* JADX INFO: renamed from: f */
        private final int[] f4353f = new int[SuggestedWords.m4282g()];

        /* JADX INFO: renamed from: g */
        private int f4354g;

        /* JADX INFO: renamed from: a */
        public int m5343a(SuggestedWords suggestedWords, int i, int i2, int i3, int i4, Paint paint, Resources resources) {
            String strMo4286b;
            m7170b();
            this.mMoreKeysDivider = resources.getDrawable(R.drawable.more_keys_divider);
            this.f4349b = this.mMoreKeysDivider.getIntrinsicWidth();
            float dimension = resources.getDimension(R.dimen.config_more_suggestions_key_horizontal_padding);
            int iMin = Math.min(suggestedWords.size(), 18);
            int i5 = i;
            int i6 = i5;
            int i7 = 0;
            while (i5 < iMin) {
                if (MoreSuggestions.isIndexSubjectToAutoCorrection(suggestedWords, i5)) {
                    strMo4286b = suggestedWords.mo4286b(0);
                } else {
                    strMo4286b = suggestedWords.mo4286b(i5);
                }
                this.f4350c[i5] = (int) (TypefaceUtils.getStringWidth(strMo4286b, paint) + dimension);
                int i8 = i5 - i6;
                int i9 = i8 + 1;
                int i10 = (i2 - (this.f4349b * (i9 - 1))) / i9;
                if (i9 > 3 || !m5341a(i6, i5 + 1, i10)) {
                    int i11 = i7 + 1;
                    if (i11 >= i4) {
                        break;
                    }
                    this.f4353f[i7] = i8;
                    i6 = i5;
                    i7 = i11;
                }
                this.f4352e[i5] = i5 - i6;
                this.f4351d[i5] = i7;
                i5++;
            }
            this.f4353f[i7] = i5 - i6;
            this.f4354g = i7 + 1;
            int iMax = Math.max(i3, m5340a(i, i5));
            this.mOccupiedWidth = iMax;
            this.mBaseWidth = iMax;
            int i12 = (this.f4354g * this.f5919u) + this.f5923y;
            this.mOccupiedHeight = i12;
            this.mBaseHeight = i12;
            return i5 - i;
        }

        /* JADX INFO: renamed from: a */
        private boolean m5341a(int i, int i2, int i3) {
            while (i < i2) {
                if (this.f4350c[i] > i3) {
                    return false;
                }
                i++;
            }
            return true;
        }

        /* JADX INFO: renamed from: a */
        private int m5340a(int i, int i2) {
            int i3 = i;
            int iMax = 0;
            for (int i4 = 0; i4 < this.f4354g; i4++) {
                int i5 = this.f4353f[i4];
                int iMax2 = 0;
                while (i3 < i2 && this.f4351d[i3] == i4) {
                    iMax2 = Math.max(iMax2, this.f4350c[i3]);
                    i3++;
                }
                iMax = Math.max(iMax, (iMax2 * i5) + (this.f4349b * (i5 - 1)));
            }
            return iMax;
        }

        /* JADX INFO: renamed from: a */
        public int m5342a(int i) {
            return this.f4353f[this.f4351d[i]];
        }

        /* JADX INFO: renamed from: b */
        public int m5345b(int i) {
            return f4347h[m5342a(i) - 1][this.f4352e[i]];
        }

        /* JADX INFO: renamed from: c */
        public int m5346c(int i) {
            return m5345b(i) * (m5348e(i) + this.f4349b);
        }

        /* JADX INFO: renamed from: d */
        public int m5347d(int i) {
            return (((this.f4354g - 1) - this.f4351d[i]) * this.f5919u) + this.mTopPadding;
        }

        /* JADX INFO: renamed from: e */
        public int m5348e(int i) {
            int iM5342a = m5342a(i);
            return (this.mOccupiedWidth - (this.f4349b * (iM5342a - 1))) / iM5342a;
        }

        /* JADX INFO: renamed from: a */
        public void m5344a(Key key, int i) {
            int i2 = this.f4351d[i];
            if (i2 == 0) {
                key.m6237d(this);
            }
            if (i2 == this.f4354g - 1) {
                key.m6234c(this);
            }
            int i3 = this.f4353f[i2];
            int iM5345b = m5345b(i);
            if (iM5345b == 0) {
                key.m6211a(this);
            }
            if (iM5345b == i3 - 1) {
                key.m6229b(this);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    static boolean isIndexSubjectToAutoCorrection(SuggestedWords suggestedWords, int i) {
        return suggestedWords.mWillAutoCorrect && i == 1;
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.suggestions.a$a */
    public static final class a extends KeyboardBuilder<d> {

        /* JADX INFO: renamed from: d */
        private final MoreSuggestionsView f4341d;

        /* JADX INFO: renamed from: e */
        private SuggestedWords f4342e;

        /* JADX INFO: renamed from: f */
        private int f4343f;

        /* JADX INFO: renamed from: g */
        private int f4344g;

        public a(Context context, MoreSuggestionsView moreSuggestionsView) {
            super(context, new d());
            this.f4341d = moreSuggestionsView;
        }

        /* JADX INFO: renamed from: a */
        public a m5336a(SuggestedWords suggestedWords, int i, int i2, int i3, int i4, Keyboard keyboard) {
            load(R.xml.kbd_suggestions_pane_template, keyboard.mId);
            d dVar = (d) this.f5867a;
            d dVar2 = (d) this.f5867a;
            int i5 = keyboard.f5315k / 2;
            dVar2.mTopPadding = i5;
            dVar.f5923y = i5;
            this.f4341d.updateKeyboardGeometry(((d) this.f5867a).f5919u);
            int iM5343a = ((d) this.f5867a).m5343a(suggestedWords, i, i2, i3, i4, this.f4341d.newLabelPaint((Key) null), this.mResources);
            this.f4343f = i;
            this.f4344g = i + iM5343a;
            this.f4342e = suggestedWords;
            return this;
        }

        @Override // com.blackberry.inputmethod.keyboard.internal.KeyboardBuilder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MoreSuggestions build() {
            String strMo4286b;
            String strM4290d;
            d dVar = (d) this.f5867a;
            for (int i = this.f4343f; i < this.f4344g; i++) {
                int iM5346c = dVar.m5346c(i);
                int iM5347d = dVar.m5347d(i);
                int iM5348e = dVar.m5348e(i);
                if (MoreSuggestions.isIndexSubjectToAutoCorrection(this.f4342e, i)) {
                    strMo4286b = this.f4342e.mo4286b(0);
                    strM4290d = this.f4342e.m4290d(0);
                } else {
                    strMo4286b = this.f4342e.mo4286b(i);
                    strM4290d = this.f4342e.m4290d(i);
                }
                c cVar = new c(strMo4286b, strM4290d, i, dVar);
                dVar.m5344a(cVar, i);
                dVar.m7169a(cVar);
                if (dVar.m5345b(i) < dVar.m5342a(i) - 1) {
                    dVar.m7169a(new b(dVar, dVar.mMoreKeysDivider, iM5346c + iM5348e, iM5347d, dVar.f4349b, dVar.f5919u));
                }
            }
            return new MoreSuggestions(dVar, this.f4342e);
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.suggestions.a$c */
    static final class c extends Key {

        /* JADX INFO: renamed from: a */
        public final int f4346a;

        public c(String str, String str2, int i, d dVar) {
            super(new KeySpec(str, 0, -4, str), KeySpec.m7444a(), EnumC0963c.HIDDEN, str2, 0, 1, dVar.m5346c(i), dVar.m5347d(i), dVar.m5348e(i), dVar.f5919u, dVar.f5922x, dVar.f5923y, null, null, null, 0, 2, -1);
            this.f4346a = i;
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.suggestions.a$b */
    private static final class b extends Key.C0943c {

        /* JADX INFO: renamed from: a */
        private final Drawable f4345a;

        public b(KeyboardParams keyboardParams, Drawable drawable, int i, int i2, int i3, int i4) {
            super(keyboardParams, i, i2, i3, i4);
            this.f4345a = drawable;
        }

        @Override // com.blackberry.inputmethod.keyboard.Key
        /* JADX INFO: renamed from: a */
        public Drawable getIcon(KeyboardIconsSet keyboardIconsSet, int i) {
            this.f4345a.setAlpha(128);
            return this.f4345a;
        }
    }
}
