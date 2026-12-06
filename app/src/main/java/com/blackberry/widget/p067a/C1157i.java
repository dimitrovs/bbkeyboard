package com.blackberry.widget.p067a;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ImageButton;
import android.widget.ImageView;

/* JADX INFO: renamed from: com.blackberry.widget.a.i */
/* JADX INFO: loaded from: classes.dex */
final class C1157i {

    /* JADX INFO: renamed from: a */
    private static final String f6912a = "i";

    /* JADX INFO: renamed from: b */
    private final Context f6913b;

    C1157i(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("LayoutHelper cannot be instantiated with null Context");
        }
        this.f6913b = context;
    }

    /* JADX INFO: renamed from: a */
    void m8110a(ImageButton imageButton) {
        m8111a((ImageView) imageButton);
        imageButton.setBackgroundColor(0);
    }

    /* JADX INFO: renamed from: a */
    void m8111a(ImageView imageView) {
        imageView.setMaxHeight(100);
        imageView.setAdjustViewBounds(true);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
    }

    /* JADX INFO: renamed from: a */
    CharSequence m8109a(CharSequence charSequence, int i) {
        if (charSequence != null) {
            return charSequence;
        }
        if (i <= 0) {
            return null;
        }
        String string = this.f6913b.getString(i);
        if (string != null) {
            return string;
        }
        Log.e(f6912a, "Failed to load CharSequence with resource id " + i);
        throw new IllegalArgumentException("Could not resolve string with id " + i);
    }

    /* JADX INFO: renamed from: a */
    Drawable m8108a(Drawable drawable, int i) {
        if (drawable != null) {
            return drawable;
        }
        if (i > 0) {
            return this.f6913b.getDrawable(i);
        }
        return null;
    }
}
