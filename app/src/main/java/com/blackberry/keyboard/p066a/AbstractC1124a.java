package com.blackberry.keyboard.p066a;

import android.databinding.DataBindingComponent;
import android.databinding.ViewDataBinding;
import android.view.View;
import android.widget.ImageView;
import com.blackberry.inputmethod.keyboard.inputboard.FccFloatingButtonMenu;

/* JADX INFO: renamed from: com.blackberry.keyboard.a.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1124a extends ViewDataBinding {

    /* JADX INFO: renamed from: c */
    public final ImageView f6704c;

    /* JADX INFO: renamed from: d */
    public final FccFloatingButtonMenu f6705d;

    /* JADX INFO: renamed from: e */
    public final ImageView f6706e;

    /* JADX INFO: renamed from: f */
    public final ImageView f6707f;

    protected AbstractC1124a(DataBindingComponent dataBindingComponent, View view, int i, ImageView imageView, FccFloatingButtonMenu fccFloatingButtonMenu, ImageView imageView2, ImageView imageView3) {
        super(dataBindingComponent, view, i);
        this.f6704c = imageView;
        this.f6705d = fccFloatingButtonMenu;
        this.f6706e = imageView2;
        this.f6707f = imageView3;
    }
}
