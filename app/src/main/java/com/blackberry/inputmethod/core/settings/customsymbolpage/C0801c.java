package com.blackberry.inputmethod.core.settings.customsymbolpage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.support.v4.content.ContextCompat;
import android.view.View;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.settings.customsymbolpage.c */
/* JADX INFO: loaded from: classes.dex */
public class C0801c extends View.DragShadowBuilder {

    /* JADX INFO: renamed from: a */
    private Context f4028a;

    public C0801c(View view, Context context) {
        super(view);
        this.f4028a = context;
    }

    @Override // android.view.View.DragShadowBuilder
    public void onDrawShadow(Canvas canvas) {
        canvas.drawColor(ContextCompat.getColor(this.f4028a, R.color.symbol_selected_background_color));
        getView().draw(canvas);
    }

    @Override // android.view.View.DragShadowBuilder
    public void onProvideShadowMetrics(Point point, Point point2) {
        int height = getView().getHeight();
        int width = getView().getWidth();
        point.set(width, height);
        point2.set(width / 2, height / 2);
    }
}
