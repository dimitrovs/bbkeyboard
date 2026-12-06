package com.blackberry.widget.p067a;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: com.blackberry.widget.a.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1153e extends AbstractC1149a {

    /* JADX INFO: renamed from: a */
    private static final String f6887a = "e";

    /* JADX INFO: renamed from: b */
    private final a f6888b;

    /* JADX INFO: renamed from: c */
    private final boolean f6889c;

    /* JADX INFO: renamed from: d */
    private final boolean f6890d;

    /* JADX INFO: renamed from: e */
    private b f6891e;

    /* JADX INFO: renamed from: f */
    private boolean f6892f;

    /* JADX INFO: renamed from: com.blackberry.widget.a.e$a */
    private static class a extends View {

        /* JADX INFO: renamed from: a */
        private final Paint f6893a;

        a(Context context) {
            super(context);
            this.f6893a = new Paint(1);
        }

        /* JADX INFO: renamed from: a */
        void m8097a(int i) {
            setWillNotDraw(false);
            this.f6893a.setColor(i);
            setVisibility(0);
            invalidate();
        }

        @Override // android.view.View
        @SuppressLint({"DrawAllocation"})
        protected void onDraw(Canvas canvas) {
            canvas.drawRect(canvas.getClipBounds(), this.f6893a);
        }

        @Override // android.view.View
        protected void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            setMeasuredDimension(View.MeasureSpec.getSize(i), getMinimumHeight());
        }
    }

    public C1153e(Context context) {
        this(context, null);
    }

    public C1153e(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C1153e(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setWillNotDraw(false);
        this.f6889c = (context.getApplicationInfo().flags & 2) != 0;
        this.f6890d = false;
        this.f6888b = new a(getContext());
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C1160l.c.AlertView, 0, C1160l.b.AlertView);
        mo8068a(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        addView(this.f6888b, new FrameLayout.LayoutParams(-1, -2));
    }

    @Override // com.blackberry.widget.p067a.AbstractC1149a
    /* JADX INFO: renamed from: a */
    void mo8068a(TypedArray typedArray) {
        int iComplexToDimensionPixelSize;
        if (isInEditMode() || typedArray.getType(C1160l.c.AlertView_closedHeight) == 0) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.listDivider});
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            int intrinsicHeight = drawable != null ? drawable.getIntrinsicHeight() : 0;
            typedArrayObtainStyledAttributes.recycle();
            iComplexToDimensionPixelSize = intrinsicHeight;
        } else {
            iComplexToDimensionPixelSize = typedArray.getDimensionPixelSize(C1160l.c.AlertView_closedHeight, -1);
        }
        if (iComplexToDimensionPixelSize == -1) {
            Log.e(f6887a, "WARNING - Could not read closedHeight attribute from style, defaulting to 2dp height");
            iComplexToDimensionPixelSize = TypedValue.complexToDimensionPixelSize(2, getContext().getResources().getDisplayMetrics());
        }
        setClosedHeight(iComplexToDimensionPixelSize);
        int color = typedArray.getColor(C1160l.c.AlertView_closedColor, -65281);
        setClosedColor(color);
        if (this.f6890d) {
            Log.d(f6887a, "closedHeight: " + iComplexToDimensionPixelSize);
            Log.d(f6887a, "closedColor: " + Integer.toHexString(color));
        }
        super.mo8068a(typedArray);
    }

    public void setStyle(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("Resource ID is not valid");
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(i, C1160l.c.AlertView);
        mo8068a(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    public void setClosedHeight(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("The height must be a positive number");
        }
        this.f6888b.setMinimumHeight(i);
    }

    public void setClosedColor(int i) {
        this.f6888b.m8097a(i);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
        b bVar = this.f6891e;
        if (bVar != null) {
            bVar.m8098a(getMeasuredHeight());
        }
    }

    @Override // com.blackberry.widget.p067a.AbstractC1149a
    public void setCurrentAlert(AbstractC1150b abstractC1150b) {
        super.setCurrentAlert(abstractC1150b);
        if (abstractC1150b == null) {
            mo8067a();
        } else {
            this.f6892f = abstractC1150b.m8077c();
        }
    }

    @Override // com.blackberry.widget.p067a.AbstractC1149a
    /* JADX INFO: renamed from: a */
    public void mo8067a() {
        super.mo8067a();
        this.f6892f = false;
    }

    public View getShadowView() {
        if (this.f6891e == null) {
            this.f6891e = new b(getContext());
            this.f6891e.m8098a(getMeasuredHeight());
        }
        return this.f6891e;
    }

    /* JADX INFO: renamed from: com.blackberry.widget.a.e$b */
    private static class b extends View {

        /* JADX INFO: renamed from: a */
        private int f6894a;

        b(Context context) {
            super(context);
            if (getVisibility() == 0) {
                setVisibility(4);
            }
        }

        /* JADX INFO: renamed from: a */
        void m8098a(int i) {
            this.f6894a = i;
            if (isInLayout()) {
                return;
            }
            requestLayout();
        }

        @Override // android.view.View
        protected void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            setMeasuredDimension(getMeasuredWidth(), this.f6894a);
        }
    }
}
