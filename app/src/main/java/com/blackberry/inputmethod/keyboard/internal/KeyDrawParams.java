package com.blackberry.inputmethod.keyboard.internal;

import android.graphics.Typeface;
import com.blackberry.inputmethod.core.utils.ResourceUtils;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.t */
/* JADX INFO: loaded from: classes.dex */
public final class KeyDrawParams {

    /* JADX INFO: renamed from: a */
    public Typeface mTypeface;

    /* JADX INFO: renamed from: b */
    public int f6234b;

    /* JADX INFO: renamed from: c */
    public int f6235c;

    /* JADX INFO: renamed from: d */
    public int f6236d;

    /* JADX INFO: renamed from: e */
    public int f6237e;

    /* JADX INFO: renamed from: f */
    public int f6238f;

    /* JADX INFO: renamed from: g */
    public int f6239g;

    /* JADX INFO: renamed from: h */
    public int f6240h;

    /* JADX INFO: renamed from: i */
    public int f6241i;

    /* JADX INFO: renamed from: j */
    public int f6242j;

    /* JADX INFO: renamed from: k */
    public int f6243k;

    /* JADX INFO: renamed from: l */
    public int f6244l;

    /* JADX INFO: renamed from: m */
    public int f6245m;

    /* JADX INFO: renamed from: n */
    public int f6246n;

    /* JADX INFO: renamed from: o */
    public int f6247o;

    /* JADX INFO: renamed from: p */
    public int f6248p;

    /* JADX INFO: renamed from: q */
    public int f6249q;

    /* JADX INFO: renamed from: r */
    public int f6250r;

    /* JADX INFO: renamed from: s */
    public float f6251s;

    /* JADX INFO: renamed from: t */
    public float f6252t;

    /* JADX INFO: renamed from: u */
    public float f6253u;

    /* JADX INFO: renamed from: v */
    public float f6254v;

    /* JADX INFO: renamed from: w */
    public float f6255w;

    /* JADX INFO: renamed from: x */
    public int mAnimAlpha;

    /* JADX INFO: renamed from: a */
    private static float selectFloatIfNonZero(float f, float f2) {
        return f != 0.0f ? f : f2;
    }

    /* JADX INFO: renamed from: a */
    private static int selectColor(int i, int i2) {
        return i != 0 ? i : i2;
    }

    public KeyDrawParams() {
    }

    private KeyDrawParams(KeyDrawParams keyDrawParams) {
        this.mTypeface = keyDrawParams.mTypeface;
        this.f6234b = keyDrawParams.f6234b;
        this.f6235c = keyDrawParams.f6235c;
        this.f6236d = keyDrawParams.f6236d;
        this.f6237e = keyDrawParams.f6237e;
        this.f6238f = keyDrawParams.f6238f;
        this.f6239g = keyDrawParams.f6239g;
        this.f6240h = keyDrawParams.f6240h;
        this.f6241i = keyDrawParams.f6241i;
        this.f6242j = keyDrawParams.f6242j;
        this.f6243k = keyDrawParams.f6243k;
        this.f6244l = keyDrawParams.f6244l;
        this.f6245m = keyDrawParams.f6245m;
        this.f6246n = keyDrawParams.f6246n;
        this.f6247o = keyDrawParams.f6247o;
        this.f6248p = keyDrawParams.f6248p;
        this.f6249q = keyDrawParams.f6249q;
        this.f6250r = keyDrawParams.f6250r;
        this.f6251s = keyDrawParams.f6251s;
        this.f6252t = keyDrawParams.f6252t;
        this.f6253u = keyDrawParams.f6253u;
        this.f6254v = keyDrawParams.f6254v;
        this.f6255w = keyDrawParams.f6255w;
        this.mAnimAlpha = keyDrawParams.mAnimAlpha;
    }

    /* JADX INFO: renamed from: a */
    public void updateParams(int i, KeyVisualAttributes keyVisualAttributes) {
        if (keyVisualAttributes == null) {
            return;
        }
        if (keyVisualAttributes.mTypeface != null) {
            this.mTypeface = keyVisualAttributes.mTypeface;
        }
        this.f6234b = selectTextSizeFromDimensionOrRatio(i, keyVisualAttributes.mLetterSize, keyVisualAttributes.mLetterRatio, this.f6234b);
        this.f6235c = selectTextSizeFromDimensionOrRatio(i, keyVisualAttributes.mLabelSize, keyVisualAttributes.mLabelRatio, this.f6235c);
        this.f6236d = selectTextSize(i, keyVisualAttributes.f5847f, this.f6236d);
        this.f6237e = selectTextSize(i, keyVisualAttributes.f5848g, this.f6237e);
        this.f6238f = selectTextSize(i, keyVisualAttributes.f5849h, this.f6238f);
        this.f6239g = selectTextSize(i, keyVisualAttributes.f5850i, this.f6239g);
        this.f6240h = selectTextSize(i, keyVisualAttributes.f5851j, this.f6240h);
        this.f6241i = selectTextSize(i, keyVisualAttributes.f5852k, this.f6241i);
        this.f6242j = selectColor(keyVisualAttributes.mTextColor, this.f6242j);
        this.f6243k = selectColor(keyVisualAttributes.mTextInactivatedColor, this.f6243k);
        this.f6244l = selectColor(keyVisualAttributes.mTextShadowColor, this.f6244l);
        this.f6245m = selectColor(keyVisualAttributes.mFunctionalTextColor, this.f6245m);
        this.f6246n = selectColor(keyVisualAttributes.mHintLetterColor, this.f6246n);
        this.f6247o = selectColor(keyVisualAttributes.mHintLabelColor, this.f6247o);
        this.f6248p = selectColor(keyVisualAttributes.mShiftedLetterHintInactivatedColor, this.f6248p);
        this.f6249q = selectColor(keyVisualAttributes.mShiftedLetterHintActivatedColor, this.f6249q);
        this.f6250r = selectColor(keyVisualAttributes.mPreviewTextColor, this.f6250r);
        this.f6251s = selectFloatIfNonZero(keyVisualAttributes.f5862u, this.f6251s);
        this.f6252t = selectFloatIfNonZero(keyVisualAttributes.f5864w, this.f6252t);
        this.f6253u = selectFloatIfNonZero(keyVisualAttributes.f5865x, this.f6253u);
        this.f6254v = selectFloatIfNonZero(keyVisualAttributes.f5866y, this.f6254v);
        this.f6255w = selectFloatIfNonZero(keyVisualAttributes.f5863v, this.f6255w);
    }

    /* JADX INFO: renamed from: b */
    public KeyDrawParams mayCloneAndUpdateParams(int i, KeyVisualAttributes keyVisualAttributes) {
        if (keyVisualAttributes == null) {
            return this;
        }
        KeyDrawParams keyDrawParams = new KeyDrawParams(this);
        keyDrawParams.updateParams(i, keyVisualAttributes);
        return keyDrawParams;
    }

    /* JADX INFO: renamed from: a */
    private static int selectTextSizeFromDimensionOrRatio(int i, int i2, float f, int i3) {
        if (ResourceUtils.m5589a(i2)) {
            return i2;
        }
        return ResourceUtils.isValidFraction(f) ? (int) (i * f) : i3;
    }

    /* JADX INFO: renamed from: a */
    private static int selectTextSize(int i, float f, int i2) {
        return ResourceUtils.isValidFraction(f) ? (int) (i * f) : i2;
    }
}
