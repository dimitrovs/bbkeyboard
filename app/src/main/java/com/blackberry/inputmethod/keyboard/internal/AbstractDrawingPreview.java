package com.blackberry.inputmethod.keyboard.internal;

import android.graphics.Canvas;
import android.view.View;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractDrawingPreview {

    /* JADX INFO: renamed from: a */
    private View mDrawingView;

    /* JADX INFO: renamed from: b */
    private boolean mPreviewEnabled;

    /* JADX INFO: renamed from: c */
    private boolean mHasValidGeometry;

    /* JADX INFO: renamed from: a */
    public abstract void drawPreview(Canvas canvas);

    /* JADX INFO: renamed from: c */
    public abstract void mo7089c();

    /* JADX INFO: renamed from: a */
    public void setDrawingView(DrawingPreviewPlacerView drawingPreviewPlacerView) {
        this.mDrawingView = drawingPreviewPlacerView;
        drawingPreviewPlacerView.addPreview(this);
    }

    /* JADX INFO: renamed from: a */
    protected void m7083a() {
        View view = this.mDrawingView;
        if (view != null) {
            view.invalidate();
        }
    }

    /* JADX INFO: renamed from: b */
    protected final boolean isPreviewEnabled() {
        return this.mPreviewEnabled && this.mHasValidGeometry;
    }

    /* JADX INFO: renamed from: a */
    public final void setPreviewEnabled(boolean z) {
        this.mPreviewEnabled = z;
    }

    /* JADX INFO: renamed from: a */
    public void setKeyboardViewGeometry(int[] iArr, int i, int i2) {
        this.mHasValidGeometry = i > 0 && i2 > 0;
    }
}
