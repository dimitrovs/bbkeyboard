package com.blackberry.inputmethod.keyboard.internal;

import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.SparseIntArray;
import com.blackberry.inputmethod.core.utils.ResourceUtils;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.ad */
/* JADX INFO: loaded from: classes.dex */
public final class KeyVisualAttributes {

    /* JADX INFO: renamed from: a */
    public final Typeface mTypeface;

    /* JADX INFO: renamed from: b */
    public final float mLetterRatio;

    /* JADX INFO: renamed from: c */
    public final int mLetterSize;

    /* JADX INFO: renamed from: d */
    public final float mLabelRatio;

    /* JADX INFO: renamed from: e */
    public final int mLabelSize;

    /* JADX INFO: renamed from: f */
    public final float f5847f;

    /* JADX INFO: renamed from: g */
    public final float f5848g;

    /* JADX INFO: renamed from: h */
    public final float f5849h;

    /* JADX INFO: renamed from: i */
    public final float f5850i;

    /* JADX INFO: renamed from: j */
    public final float f5851j;

    /* JADX INFO: renamed from: k */
    public final float f5852k;

    /* JADX INFO: renamed from: l */
    public final int mTextColor;

    /* JADX INFO: renamed from: m */
    public final int mTextInactivatedColor;

    /* JADX INFO: renamed from: n */
    public final int mTextShadowColor;

    /* JADX INFO: renamed from: o */
    public final int mFunctionalTextColor;

    /* JADX INFO: renamed from: p */
    public final int mHintLetterColor;

    /* JADX INFO: renamed from: q */
    public final int mHintLabelColor;

    /* JADX INFO: renamed from: r */
    public final int mShiftedLetterHintInactivatedColor;

    /* JADX INFO: renamed from: s */
    public final int mShiftedLetterHintActivatedColor;

    /* JADX INFO: renamed from: t */
    public final int mPreviewTextColor;

    /* JADX INFO: renamed from: u */
    public final float f5862u;

    /* JADX INFO: renamed from: v */
    public final float f5863v;

    /* JADX INFO: renamed from: w */
    public final float f5864w;

    /* JADX INFO: renamed from: x */
    public final float f5865x;

    /* JADX INFO: renamed from: y */
    public final float f5866y;

    /* JADX INFO: renamed from: z */
    private static final int[] VISUAL_ATTRIBUTE_IDS = {36, 22, 19, 21, 13, 30, 24, 10, 27, 33, 34, 35, 3, 12, 8, 29, 28, 26, 11, 18, 20, 9};

    /* JADX INFO: renamed from: A */
    private static final SparseIntArray sVisualAttributeIds = new SparseIntArray();

    static {
        for (int i : VISUAL_ATTRIBUTE_IDS) {
            sVisualAttributeIds.put(i, 1);
        }
    }

    /* JADX INFO: renamed from: a */
    public static KeyVisualAttributes newInstance(TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            if (sVisualAttributeIds.get(typedArray.getIndex(i), 0) != 0) {
                return new KeyVisualAttributes(typedArray);
            }
        }
        return null;
    }

    private KeyVisualAttributes(TypedArray typedArray) {
        if (typedArray.hasValue(36)) {
            this.mTypeface = Typeface.create(typedArray.getString(5), typedArray.getInt(36, 0));
        } else {
            this.mTypeface = null;
        }
        this.mLetterRatio = ResourceUtils.getFraction(typedArray, 22);
        this.mLetterSize = ResourceUtils.getDimensionPixelSize(typedArray, 22);
        this.mLabelRatio = ResourceUtils.getFraction(typedArray, 19);
        this.mLabelSize = ResourceUtils.getDimensionPixelSize(typedArray, 19);
        this.f5847f = ResourceUtils.getFraction(typedArray, 21);
        this.f5848g = ResourceUtils.getFraction(typedArray, 13);
        this.f5849h = ResourceUtils.getFraction(typedArray, 30);
        this.f5850i = ResourceUtils.getFraction(typedArray, 24);
        this.f5851j = ResourceUtils.getFraction(typedArray, 10);
        this.f5852k = ResourceUtils.getFraction(typedArray, 27);
        this.mTextColor = typedArray.getColor(33, 0);
        this.mTextInactivatedColor = typedArray.getColor(34, 0);
        this.mTextShadowColor = typedArray.getColor(35, 0);
        this.mFunctionalTextColor = typedArray.getColor(3, 0);
        this.mHintLetterColor = typedArray.getColor(12, 0);
        this.mHintLabelColor = typedArray.getColor(8, 0);
        this.mShiftedLetterHintInactivatedColor = typedArray.getColor(29, 0);
        this.mShiftedLetterHintActivatedColor = typedArray.getColor(28, 0);
        this.mPreviewTextColor = typedArray.getColor(26, 0);
        this.f5862u = ResourceUtils.getFraction(typedArray, 11, 0.0f);
        this.f5863v = ResourceUtils.getFraction(typedArray, 25, 0.0f);
        this.f5864w = ResourceUtils.getFraction(typedArray, 18, 0.0f);
        this.f5865x = ResourceUtils.getFraction(typedArray, 20, 0.0f);
        this.f5866y = ResourceUtils.getFraction(typedArray, 9, 0.0f);
    }

    public KeyVisualAttributes(KeyVisualAttributes keyVisualAttributes) {
        Typeface typeface = keyVisualAttributes.mTypeface;
        this.mTypeface = typeface == null ? null : Typeface.create(typeface, typeface.getStyle());
        this.mLetterRatio = keyVisualAttributes.mLetterRatio;
        this.mLetterSize = keyVisualAttributes.mLetterSize;
        this.mLabelRatio = keyVisualAttributes.mLabelRatio;
        this.mLabelSize = keyVisualAttributes.mLabelSize;
        this.f5847f = keyVisualAttributes.f5847f;
        this.f5848g = keyVisualAttributes.f5848g;
        this.f5849h = keyVisualAttributes.f5849h;
        this.f5850i = keyVisualAttributes.f5849h;
        this.f5851j = keyVisualAttributes.f5851j;
        this.f5852k = keyVisualAttributes.f5852k;
        this.mTextColor = keyVisualAttributes.mTextColor;
        this.mTextInactivatedColor = keyVisualAttributes.mTextInactivatedColor;
        this.mTextShadowColor = keyVisualAttributes.mTextShadowColor;
        this.mFunctionalTextColor = keyVisualAttributes.mFunctionalTextColor;
        this.mHintLetterColor = keyVisualAttributes.mHintLetterColor;
        this.mHintLabelColor = keyVisualAttributes.mHintLabelColor;
        this.mShiftedLetterHintInactivatedColor = keyVisualAttributes.mShiftedLetterHintInactivatedColor;
        this.mShiftedLetterHintActivatedColor = keyVisualAttributes.mShiftedLetterHintActivatedColor;
        this.mPreviewTextColor = keyVisualAttributes.mPreviewTextColor;
        this.f5862u = keyVisualAttributes.f5862u;
        this.f5863v = keyVisualAttributes.f5863v;
        this.f5864w = keyVisualAttributes.f5864w;
        this.f5865x = keyVisualAttributes.f5865x;
        this.f5866y = keyVisualAttributes.f5866y;
    }
}
