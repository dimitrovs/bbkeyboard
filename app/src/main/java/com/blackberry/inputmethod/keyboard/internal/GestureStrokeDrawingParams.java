package com.blackberry.inputmethod.keyboard.internal;

import android.content.res.TypedArray;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.k */
/* JADX INFO: loaded from: classes.dex */
public final class GestureStrokeDrawingParams {

    /* JADX INFO: renamed from: a */
    public final double mMinSamplingDistance;

    /* JADX INFO: renamed from: b */
    public final double mMaxInterpolationAngularThreshold;

    /* JADX INFO: renamed from: c */
    public final double mMaxInterpolationDistanceThreshold;

    /* JADX INFO: renamed from: d */
    public final int mMaxInterpolationSegments;

    public GestureStrokeDrawingParams(TypedArray typedArray) {
        double radians;
        this.mMinSamplingDistance = typedArray.getDimension(25, 0.0f);
        int integer = typedArray.getInteger(22, 0);
        if (integer <= 0) {
            radians = Math.toRadians(15.0d);
        } else {
            radians = Math.toRadians(integer);
        }
        this.mMaxInterpolationAngularThreshold = radians;
        this.mMaxInterpolationDistanceThreshold = typedArray.getDimension(23, 0.0f);
        this.mMaxInterpolationSegments = typedArray.getInteger(24, 4);
    }
}
