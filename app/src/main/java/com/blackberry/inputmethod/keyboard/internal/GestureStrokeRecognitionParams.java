package com.blackberry.inputmethod.keyboard.internal;

import android.content.res.TypedArray;
import com.blackberry.inputmethod.core.utils.ResourceUtils;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.m */
/* JADX INFO: loaded from: classes.dex */
public final class GestureStrokeRecognitionParams {

    /* JADX INFO: renamed from: k */
    public static final GestureStrokeRecognitionParams DEFAULT = new GestureStrokeRecognitionParams();

    /* JADX INFO: renamed from: a */
    public final int mStaticTimeThresholdAfterFastTyping;

    /* JADX INFO: renamed from: b */
    public final float mDetectFastMoveSpeedThreshold;

    /* JADX INFO: renamed from: c */
    public final int mDynamicThresholdDecayDuration;

    /* JADX INFO: renamed from: d */
    public final int mDynamicTimeThresholdFrom;

    /* JADX INFO: renamed from: e */
    public final int mDynamicTimeThresholdTo;

    /* JADX INFO: renamed from: f */
    public final float mDynamicDistanceThresholdFrom;

    /* JADX INFO: renamed from: g */
    public final float mDynamicDistanceThresholdTo;

    /* JADX INFO: renamed from: h */
    public final float mSamplingMinimumDistance;

    /* JADX INFO: renamed from: i */
    public final int mRecognitionMinimumTime;

    /* JADX INFO: renamed from: j */
    public final float mRecognitionSpeedThreshold;

    private GestureStrokeRecognitionParams() {
        this.mStaticTimeThresholdAfterFastTyping = 350;
        this.mDetectFastMoveSpeedThreshold = 1.5f;
        this.mDynamicThresholdDecayDuration = 450;
        this.mDynamicTimeThresholdFrom = 300;
        this.mDynamicTimeThresholdTo = 20;
        this.mDynamicDistanceThresholdFrom = 6.0f;
        this.mDynamicDistanceThresholdTo = 0.35f;
        this.mSamplingMinimumDistance = 0.16666667f;
        this.mRecognitionMinimumTime = 100;
        this.mRecognitionSpeedThreshold = 5.5f;
    }

    public GestureStrokeRecognitionParams(TypedArray typedArray) {
        this.mStaticTimeThresholdAfterFastTyping = typedArray.getInt(16, DEFAULT.mStaticTimeThresholdAfterFastTyping);
        this.mDetectFastMoveSpeedThreshold = ResourceUtils.getFraction(typedArray, 6, DEFAULT.mDetectFastMoveSpeedThreshold);
        this.mDynamicThresholdDecayDuration = typedArray.getInt(9, DEFAULT.mDynamicThresholdDecayDuration);
        this.mDynamicTimeThresholdFrom = typedArray.getInt(10, DEFAULT.mDynamicTimeThresholdFrom);
        this.mDynamicTimeThresholdTo = typedArray.getInt(11, DEFAULT.mDynamicTimeThresholdTo);
        this.mDynamicDistanceThresholdFrom = ResourceUtils.getFraction(typedArray, 7, DEFAULT.mDynamicDistanceThresholdFrom);
        this.mDynamicDistanceThresholdTo = ResourceUtils.getFraction(typedArray, 8, DEFAULT.mDynamicDistanceThresholdTo);
        this.mSamplingMinimumDistance = ResourceUtils.getFraction(typedArray, 15, DEFAULT.mSamplingMinimumDistance);
        this.mRecognitionMinimumTime = typedArray.getInt(12, DEFAULT.mRecognitionMinimumTime);
        this.mRecognitionSpeedThreshold = ResourceUtils.getFraction(typedArray, 13, DEFAULT.mRecognitionSpeedThreshold);
    }
}
