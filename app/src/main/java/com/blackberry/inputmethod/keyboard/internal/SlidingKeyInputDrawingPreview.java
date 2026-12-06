package com.blackberry.inputmethod.keyboard.internal;

import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.blackberry.inputmethod.core.utils.C0887g;
import com.blackberry.inputmethod.keyboard.PointerTracker;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.aw */
/* JADX INFO: loaded from: classes.dex */
public final class SlidingKeyInputDrawingPreview extends AbstractDrawingPreview {

    /* JADX INFO: renamed from: a */
    private final float mPreviewBodyRadius;

    /* JADX INFO: renamed from: b */
    private boolean mShowsSlidingKeyInputPreview;

    /* JADX INFO: renamed from: c */
    private final int[] mPreviewFrom = C0887g.m5687a();

    /* JADX INFO: renamed from: d */
    private final int[] mPreviewTo = C0887g.m5687a();

    /* JADX INFO: renamed from: e */
    private final RoundedLine mRoundedLine = new RoundedLine();

    /* JADX INFO: renamed from: f */
    private final Paint mPaint = new Paint();

    @Override // com.blackberry.inputmethod.keyboard.internal.AbstractDrawingPreview
    /* JADX INFO: renamed from: c */
    public void mo7089c() {
    }

    public SlidingKeyInputDrawingPreview(TypedArray typedArray) {
        int color = typedArray.getColor(54, 0);
        float dimension = typedArray.getDimension(56, 0.0f) / 2.0f;
        this.mPreviewBodyRadius = (typedArray.getInt(53, 100) / 100.0f) * dimension;
        int i = typedArray.getInt(55, 0);
        if (i > 0) {
            this.mPaint.setShadowLayer(dimension * (i / 100.0f), 0.0f, 0.0f, color);
        }
        this.mPaint.setColor(color);
    }

    /* JADX INFO: renamed from: d */
    public void m7304d() {
        this.mShowsSlidingKeyInputPreview = false;
        m7083a();
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.AbstractDrawingPreview
    /* JADX INFO: renamed from: a */
    public void drawPreview(Canvas canvas) {
        if (isPreviewEnabled() && this.mShowsSlidingKeyInputPreview) {
            float f = this.mPreviewBodyRadius;
            canvas.drawPath(this.mRoundedLine.makePath(C0887g.m5682a(this.mPreviewFrom), C0887g.m5690b(this.mPreviewFrom), f, C0887g.m5682a(this.mPreviewTo), C0887g.m5690b(this.mPreviewTo), f), this.mPaint);
        }
    }

    /* JADX INFO: renamed from: a */
    public void setPreviewPosition(PointerTracker pointerTracker) {
        pointerTracker.m7650b(this.mPreviewFrom);
        pointerTracker.m7648a(this.mPreviewTo);
        this.mShowsSlidingKeyInputPreview = true;
        m7083a();
    }
}
