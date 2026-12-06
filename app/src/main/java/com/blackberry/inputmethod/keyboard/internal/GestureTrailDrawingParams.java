package com.blackberry.inputmethod.keyboard.internal;

import android.content.res.TypedArray;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.o */
/* JADX INFO: loaded from: classes.dex */
final class GestureTrailDrawingParams {

    /* JADX INFO: renamed from: a */
    public final int mTrailColor;

    /* JADX INFO: renamed from: b */
    public final float mTrailStartWidth;

    /* JADX INFO: renamed from: c */
    public final float mTrailEndWidth;

    /* JADX INFO: renamed from: d */
    public final float mTrailBodyRatio;

    /* JADX INFO: renamed from: e */
    public boolean mTrailShadowEnabled;

    /* JADX INFO: renamed from: f */
    public final float mTrailShadowRatio;

    /* JADX INFO: renamed from: g */
    public final int mFadeoutStartDelay;

    /* JADX INFO: renamed from: h */
    public final int mFadeoutDuration;

    /* JADX INFO: renamed from: i */
    public final int mUpdateInterval;

    /* JADX INFO: renamed from: j */
    public final int mTrailLingerDuration;

    public GestureTrailDrawingParams(TypedArray typedArray) {
        this.mTrailColor = typedArray.getColor(18, 0);
        this.mTrailStartWidth = typedArray.getDimension(27, 0.0f);
        this.mTrailEndWidth = typedArray.getDimension(19, 0.0f);
        this.mTrailBodyRatio = typedArray.getInt(17, 100) / 100.0f;
        int i = typedArray.getInt(26, 0);
        this.mTrailShadowEnabled = i > 0;
        this.mTrailShadowRatio = i / 100.0f;
        this.mFadeoutStartDelay = typedArray.getInt(21, 0);
        this.mFadeoutDuration = typedArray.getInt(20, 0);
        this.mTrailLingerDuration = this.mFadeoutStartDelay + this.mFadeoutDuration;
        this.mUpdateInterval = typedArray.getInt(28, 0);
    }
}
