package com.blackberry.inputmethod.keyboard;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/**
 * Not in the original app: the hat-and-glasses mark of incognito mode (see
 * com.blackberry.inputmethod.core.IncognitoMode), drawn in code so that it needs no image files.
 */
final class IncognitoMark {
    private final Paint mFillPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint mStrokePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Path mHat = new Path();
    private final Path mGlasses = new Path();
    private float mLeft = Float.NaN;
    private float mTop = Float.NaN;
    private float mSize = Float.NaN;

    IncognitoMark() {
        this.mFillPaint.setStyle(Paint.Style.FILL);
        this.mStrokePaint.setStyle(Paint.Style.STROKE);
    }

    /**
     * Places the mark in the square at (left, top) with the given side length. The shape is described
     * on a 100 x 100 grid; lineWidth is the thickness of the glasses on that grid.
     */
    void layout(float left, float top, float size, float lineWidth) {
        if (left == this.mLeft && top == this.mTop && size == this.mSize) {
            return;
        }
        this.mLeft = left;
        this.mTop = top;
        this.mSize = size;
        Path hat = this.mHat;
        hat.rewind();
        hat.moveTo(29.0f, 47.0f);
        hat.lineTo(37.0f, 17.0f);
        hat.quadTo(50.0f, 10.0f, 63.0f, 17.0f);
        hat.lineTo(71.0f, 47.0f);
        hat.close();
        hat.addRoundRect(new RectF(6.0f, 46.0f, 94.0f, 54.0f), 4.0f, 4.0f, Path.Direction.CW);
        Path glasses = this.mGlasses;
        glasses.rewind();
        glasses.addCircle(31.0f, 75.0f, 12.0f, Path.Direction.CW);
        glasses.addCircle(69.0f, 75.0f, 12.0f, Path.Direction.CW);
        glasses.moveTo(43.0f, 73.0f);
        glasses.quadTo(50.0f, 67.0f, 57.0f, 73.0f);
        float scale = size / 100.0f;
        Matrix matrix = new Matrix();
        matrix.setScale(scale, scale);
        matrix.postTranslate(left, top);
        hat.transform(matrix);
        glasses.transform(matrix);
        this.mStrokePaint.setStrokeWidth(lineWidth * scale);
    }

    void draw(Canvas canvas, int color) {
        this.mFillPaint.setColor(color);
        this.mStrokePaint.setColor(color);
        canvas.drawPath(this.mHat, this.mFillPaint);
        canvas.drawPath(this.mGlasses, this.mStrokePaint);
    }
}
