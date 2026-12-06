package com.blackberry.inputmethod.keyboard.emoji;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class EmojiCategoryPageIndicatorView extends View {

    /* JADX INFO: renamed from: a */
    private final Paint f5331a;

    /* JADX INFO: renamed from: b */
    private final Paint f5332b;

    /* JADX INFO: renamed from: c */
    private float f5333c;

    /* JADX INFO: renamed from: d */
    private float f5334d;

    /* JADX INFO: renamed from: e */
    private int mCategoryPageSize;

    /* JADX INFO: renamed from: f */
    private int mCurrentCategoryPageId;

    /* JADX INFO: renamed from: g */
    private float mOffset;

    public EmojiCategoryPageIndicatorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public EmojiCategoryPageIndicatorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f5331a = new Paint();
        this.f5332b = new Paint();
        this.mCategoryPageSize = 0;
        this.mCurrentCategoryPageId = 0;
        this.mOffset = 0.0f;
    }

    /* JADX INFO: renamed from: a */
    public void m6617a(int i, int i2, int i3) {
        this.f5331a.setColor(i);
        this.f5332b.setColor(i2);
        setBackgroundColor(i3);
    }

    /* JADX INFO: renamed from: a */
    public void m6615a(float f, float f2) {
        this.f5333c = f;
        this.f5334d = f2;
    }

    /* JADX INFO: renamed from: a */
    public void setCategoryPageId(int i, int i2, float f) {
        this.mCategoryPageSize = i;
        this.mCurrentCategoryPageId = i2;
        this.mOffset = f;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float f;
        if (this.mCategoryPageSize <= 1) {
            canvas.drawColor(0);
            return;
        }
        float width = getWidth();
        float height = (getHeight() / 2) * this.f5333c;
        float f2 = this.f5334d * width;
        int i = this.mCategoryPageSize;
        if (i % 2 == 0) {
            float f3 = f2 / 2.0f;
            f = (width / 2.0f) - (((i * height) + (i * f3)) + f3);
        } else {
            f = (width / 2.0f) - (((i * height) + ((i / 2) * f2)) + f2);
        }
        float f4 = f + f2 + height;
        float height2 = (getHeight() / 2) - height;
        for (int i2 = 0; i2 < this.mCategoryPageSize; i2++) {
            if (i2 == this.mCurrentCategoryPageId) {
                canvas.drawCircle(f4, height2, height, this.f5331a);
            } else {
                canvas.drawCircle(f4, height2, height, this.f5332b);
            }
            f4 = f4 + (height * 2.0f) + f2;
        }
    }
}
