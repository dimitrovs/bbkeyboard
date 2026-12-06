package com.blackberry.nuanceshim;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class KeyboardOverlayView extends View {

    /* JADX INFO: renamed from: a */
    Rect f6744a;

    /* JADX INFO: renamed from: b */
    ArrayList<Pair<Rect, KeyInfo>> f6745b;

    /* JADX INFO: renamed from: c */
    Paint f6746c;

    /* JADX INFO: renamed from: d */
    Paint f6747d;

    public KeyboardOverlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6746c = new Paint();
        this.f6746c.setColor(getResources().getColor(C1138e.a.Teal));
        this.f6746c.setStyle(Paint.Style.STROKE);
        this.f6746c.setStrokeWidth(3.0f);
        this.f6747d = new Paint();
        this.f6747d.setColor(getResources().getColor(C1138e.a.Teal));
        this.f6747d.setTextAlign(Paint.Align.CENTER);
        this.f6747d.setTextSize(40.0f);
        this.f6744a = new Rect(0, 0, getWidth(), getHeight());
        this.f6745b = new ArrayList<>();
    }

    public void setKeys(KeyInfo[] keyInfoArr) {
        if (keyInfoArr == null) {
            this.f6745b.clear();
            requestLayout();
            invalidate();
            return;
        }
        this.f6745b.clear();
        int i = 0;
        int i2 = 0;
        for (KeyInfo keyInfo : keyInfoArr) {
            Rect rect = new Rect(keyInfo.left, keyInfo.top, keyInfo.right, keyInfo.bottom);
            this.f6745b.add(new Pair<>(rect, keyInfo));
            if (rect.right > i) {
                i = rect.right;
            }
            if (rect.bottom > i2) {
                i2 = rect.bottom;
            }
        }
        this.f6744a = new Rect(0, 0, i, i2);
        requestLayout();
        invalidate();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(this.f6744a.width(), this.f6744a.height());
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawRect(this.f6744a, this.f6746c);
        for (Pair<Rect, KeyInfo> pair : this.f6745b) {
            canvas.drawRect((Rect) pair.first, this.f6746c);
            canvas.drawText(Character.toString((char) ((KeyInfo) pair.second).keyCode), ((KeyInfo) pair.second).x, ((KeyInfo) pair.second).y, this.f6747d);
        }
    }
}
