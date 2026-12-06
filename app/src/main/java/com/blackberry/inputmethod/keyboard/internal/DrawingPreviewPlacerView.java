package com.blackberry.inputmethod.keyboard.internal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.blackberry.inputmethod.core.utils.C0887g;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.i */
/* JADX INFO: loaded from: classes.dex */
public final class DrawingPreviewPlacerView extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    private final int[] mKeyboardViewOrigin;

    /* JADX INFO: renamed from: b */
    private final ArrayList<AbstractDrawingPreview> mPreviews;

    public DrawingPreviewPlacerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mKeyboardViewOrigin = C0887g.m5687a();
        this.mPreviews = new ArrayList<>();
        setWillNotDraw(false);
        setLayoutDirection(0);
    }

    public void setHardwareAcceleratedDrawingEnabled(boolean z) {
        if (z) {
            Paint paint = new Paint();
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
            setLayerType(2, paint);
        }
    }

    /* JADX INFO: renamed from: a */
    public void addPreview(AbstractDrawingPreview abstractDrawingPreview) {
        if (this.mPreviews.indexOf(abstractDrawingPreview) < 0) {
            this.mPreviews.add(abstractDrawingPreview);
        }
    }

    /* JADX INFO: renamed from: a */
    public void setKeyboardViewGeometry(int[] iArr, int i, int i2) {
        C0887g.m5686a(this.mKeyboardViewOrigin, iArr);
        int size = this.mPreviews.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.mPreviews.get(i3).setKeyboardViewGeometry(iArr, i, i2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void deallocateMemory() {
        int size = this.mPreviews.size();
        for (int i = 0; i < size; i++) {
            this.mPreviews.get(i).mo7089c();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        deallocateMemory();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int iM5682a = C0887g.m5682a(this.mKeyboardViewOrigin);
        int iM5690b = C0887g.m5690b(this.mKeyboardViewOrigin);
        canvas.translate(iM5682a, iM5690b);
        int size = this.mPreviews.size();
        for (int i = 0; i < size; i++) {
            this.mPreviews.get(i).drawPreview(canvas);
        }
        canvas.translate(-iM5682a, -iM5690b);
    }
}
