package com.blackberry.inputmethod.keyboard.internal;

import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Handler;
import android.util.SparseArray;
import com.blackberry.inputmethod.keyboard.PointerTracker;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.q */
/* JADX INFO: loaded from: classes.dex */
public final class GestureTrailsDrawingPreview extends AbstractDrawingPreview implements Runnable {

    /* JADX INFO: renamed from: b */
    private final GestureTrailDrawingParams mDrawingParams;

    /* JADX INFO: renamed from: c */
    private final Paint mGesturePaint;

    /* JADX INFO: renamed from: d */
    private int mOffscreenWidth;

    /* JADX INFO: renamed from: e */
    private int mOffscreenHeight;

    /* JADX INFO: renamed from: f */
    private int mOffscreenOffsetY;

    /* JADX INFO: renamed from: g */
    private Bitmap mOffscreenBuffer;

    /* JADX INFO: renamed from: a */
    private final SparseArray<C1057p> mGestureTrails = new SparseArray<>();

    /* JADX INFO: renamed from: h */
    private final Canvas mOffscreenCanvas = new Canvas();

    /* JADX INFO: renamed from: i */
    private final Rect mOffscreenSrcRect = new Rect();

    /* JADX INFO: renamed from: j */
    private final Rect mDirtyRect = new Rect();

    /* JADX INFO: renamed from: k */
    private final Rect mGestureTrailBoundsRect = new Rect();

    /* JADX INFO: renamed from: l */
    private final Handler mDrawingHandler = new Handler();

    public GestureTrailsDrawingPreview(TypedArray typedArray) {
        this.mDrawingParams = new GestureTrailDrawingParams(typedArray);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.mGesturePaint = paint;
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.AbstractDrawingPreview
    /* JADX INFO: renamed from: a */
    public void setKeyboardViewGeometry(int[] iArr, int i, int i2) {
        super.setKeyboardViewGeometry(iArr, i, i2);
        this.mOffscreenOffsetY = (int) (i2 * 0.25f);
        this.mOffscreenWidth = i;
        this.mOffscreenHeight = this.mOffscreenOffsetY + i2;
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.AbstractDrawingPreview
    /* JADX INFO: renamed from: c */
    public void mo7089c() {
        m7401d();
    }

    /* JADX INFO: renamed from: d */
    private void m7401d() {
        this.mOffscreenCanvas.setBitmap(null);
        this.mOffscreenCanvas.setMatrix(null);
        Bitmap bitmap = this.mOffscreenBuffer;
        if (bitmap != null) {
            bitmap.recycle();
            this.mOffscreenBuffer = null;
        }
    }

    /* JADX INFO: renamed from: e */
    private void m7402e() {
        Bitmap bitmap = this.mOffscreenBuffer;
        if (bitmap != null && bitmap.getWidth() == this.mOffscreenWidth && this.mOffscreenBuffer.getHeight() == this.mOffscreenHeight) {
            return;
        }
        m7401d();
        this.mOffscreenBuffer = Bitmap.createBitmap(this.mOffscreenWidth, this.mOffscreenHeight, Bitmap.Config.ARGB_8888);
        this.mOffscreenCanvas.setBitmap(this.mOffscreenBuffer);
        this.mOffscreenCanvas.translate(0.0f, this.mOffscreenOffsetY);
    }

    /* JADX INFO: renamed from: a */
    private boolean drawGestureTrails(Canvas canvas, Paint paint, Rect rect) {
        boolean zM7399a;
        if (!rect.isEmpty()) {
            paint.setColor(0);
            paint.setStyle(Paint.Style.FILL);
            canvas.drawRect(rect, paint);
        }
        rect.setEmpty();
        synchronized (this.mGestureTrails) {
            int size = this.mGestureTrails.size();
            zM7399a = false;
            for (int i = 0; i < size; i++) {
                zM7399a |= this.mGestureTrails.valueAt(i).m7399a(canvas, paint, this.mGestureTrailBoundsRect, this.mDrawingParams);
                rect.union(this.mGestureTrailBoundsRect);
            }
        }
        return zM7399a;
    }

    @Override // java.lang.Runnable
    public void run() {
        m7083a();
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.AbstractDrawingPreview
    /* JADX INFO: renamed from: a */
    public void drawPreview(Canvas canvas) {
        if (isPreviewEnabled()) {
            m7402e();
            if (drawGestureTrails(this.mOffscreenCanvas, this.mGesturePaint, this.mDirtyRect)) {
                this.mDrawingHandler.removeCallbacks(this);
                this.mDrawingHandler.postDelayed(this, this.mDrawingParams.mUpdateInterval);
            }
            if (this.mDirtyRect.isEmpty()) {
                return;
            }
            this.mOffscreenSrcRect.set(this.mDirtyRect);
            this.mOffscreenSrcRect.offset(0, this.mOffscreenOffsetY);
            canvas.drawBitmap(this.mOffscreenBuffer, this.mOffscreenSrcRect, this.mDirtyRect, (Paint) null);
        }
    }

    /* JADX INFO: renamed from: a */
    public void setPreviewPosition(PointerTracker pointerTracker) {
        C1057p c1057p;
        if (isPreviewEnabled()) {
            synchronized (this.mGestureTrails) {
                c1057p = this.mGestureTrails.get(pointerTracker.f6316f);
                if (c1057p == null) {
                    c1057p = new C1057p();
                    this.mGestureTrails.put(pointerTracker.f6316f, c1057p);
                }
            }
            c1057p.m7398a(pointerTracker.m7653p(), pointerTracker.getDownTime());
            m7083a();
        }
    }
}
