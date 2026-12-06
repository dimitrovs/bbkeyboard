package com.blackberry.inputmethod.compat;

import android.graphics.Matrix;
import android.graphics.RectF;
import com.blackberry.inputmethod.annotations.UsedForTesting;

/* JADX INFO: loaded from: classes.dex */
@UsedForTesting
public final class CursorAnchorInfoCompatWrapper {

    /* JADX INFO: renamed from: a */
    private static final CompatUtils.ClassWrapper sCursorAnchorInfoClass = CompatUtils.getClassWrapper("android.view.inputmethod.CursorAnchorInfo");

    /* JADX INFO: renamed from: b */
    private static final CompatUtils.ToIntMethodWrapper sGetSelectionStartMethod = sCursorAnchorInfoClass.getPrimitiveMethod("getSelectionStart", -1, new Class[0]);

    /* JADX INFO: renamed from: c */
    private static final CompatUtils.ToIntMethodWrapper sGetSelectionEndMethod = sCursorAnchorInfoClass.getPrimitiveMethod("getSelectionEnd", -1, new Class[0]);

    /* JADX INFO: renamed from: d */
    private static final CompatUtils.ToObjectMethodWrapper<RectF> sGetCharacterBoundsMethod = sCursorAnchorInfoClass.getMethod("getCharacterBounds", (RectF) null, Integer.TYPE);

    /* JADX INFO: renamed from: e */
    private static final CompatUtils.ToIntMethodWrapper sGetCharacterBoundsFlagsMethod = sCursorAnchorInfoClass.getPrimitiveMethod("getCharacterBoundsFlags", 0, Integer.TYPE);

    /* JADX INFO: renamed from: f */
    private static final CompatUtils.ToObjectMethodWrapper<CharSequence> sGetComposingTextMethod = sCursorAnchorInfoClass.getMethod("getComposingText", (CharSequence) null, new Class[0]);

    /* JADX INFO: renamed from: g */
    private static final CompatUtils.ToIntMethodWrapper sGetComposingTextStartMethod = sCursorAnchorInfoClass.getPrimitiveMethod("getComposingTextStart", -1, new Class[0]);

    /* JADX INFO: renamed from: h */
    private static final CompatUtils.ToFloatMethodWrapper sGetInsertionMarkerBaselineMethod = sCursorAnchorInfoClass.getPrimitiveMethod("getInsertionMarkerBaseline", 0.0f, new Class[0]);

    /* JADX INFO: renamed from: i */
    private static final CompatUtils.ToFloatMethodWrapper sGetInsertionMarkerBottomMethod = sCursorAnchorInfoClass.getPrimitiveMethod("getInsertionMarkerBottom", 0.0f, new Class[0]);

    /* JADX INFO: renamed from: j */
    private static final CompatUtils.ToFloatMethodWrapper sGetInsertionMarkerHorizontalMethod = sCursorAnchorInfoClass.getPrimitiveMethod("getInsertionMarkerHorizontal", 0.0f, new Class[0]);

    /* JADX INFO: renamed from: k */
    private static final CompatUtils.ToFloatMethodWrapper sGetInsertionMarkerTopMethod = sCursorAnchorInfoClass.getPrimitiveMethod("getInsertionMarkerTop", 0.0f, new Class[0]);

    /* JADX INFO: renamed from: l */
    private static final CompatUtils.ToObjectMethodWrapper<Matrix> sGetMatrixMethod = sCursorAnchorInfoClass.getMethod("getMatrix", (Matrix) null, new Class[0]);

    /* JADX INFO: renamed from: m */
    private static final CompatUtils.ToIntMethodWrapper sGetInsertionMarkerFlagsMethod = sCursorAnchorInfoClass.getPrimitiveMethod("getInsertionMarkerFlags", 0, new Class[0]);

    /* JADX INFO: renamed from: n */
    private Object mInstance;

    @UsedForTesting
    public boolean isAvailable() {
        return sCursorAnchorInfoClass.exists() && this.mInstance != null;
    }

    private CursorAnchorInfoCompatWrapper(Object obj) {
        this.mInstance = obj;
    }

    @UsedForTesting
    public static CursorAnchorInfoCompatWrapper fromObject(Object obj) {
        if (!sCursorAnchorInfoClass.exists()) {
            return new CursorAnchorInfoCompatWrapper(null);
        }
        return new CursorAnchorInfoCompatWrapper(obj);
    }

    /* JADX INFO: renamed from: a */
    public int m3890a() {
        return sGetSelectionStartMethod.invoke(this.mInstance, new Object[0]);
    }

    /* JADX INFO: renamed from: b */
    public int m3892b() {
        return sGetSelectionEndMethod.invoke(this.mInstance, new Object[0]);
    }

    /* JADX INFO: renamed from: c */
    public CharSequence getComposingText() {
        return sGetComposingTextMethod.invoke(this.mInstance, new Object[0]);
    }

    /* JADX INFO: renamed from: d */
    public int m3895d() {
        return sGetComposingTextStartMethod.invoke(this.mInstance, new Object[0]);
    }

    /* JADX INFO: renamed from: e */
    public Matrix getMatrix() {
        return sGetMatrixMethod.invoke(this.mInstance, new Object[0]);
    }

    /* JADX INFO: renamed from: a */
    public RectF getCharacterBounds(int i) {
        return sGetCharacterBoundsMethod.invoke(this.mInstance, Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: b */
    public int getCharacterBoundsFlags(int i) {
        return sGetCharacterBoundsFlagsMethod.invoke(this.mInstance, Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: f */
    public int m3897f() {
        return sGetInsertionMarkerFlagsMethod.invoke(this.mInstance, new Object[0]);
    }
}
