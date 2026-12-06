package com.blackberry.inputmethod.keyboard.internal;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.AppCompatTextView;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.blackberry.inputmethod.keyboard.Key;
import com.blackberry.keyboard.R;
import java.util.HashSet;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.w */
/* JADX INFO: loaded from: classes.dex */
public class KeyPreviewView extends AppCompatTextView {

    /* JADX INFO: renamed from: c */
    private static final HashSet<String> sNoScaleXTextSet = new HashSet<>();

    /* JADX INFO: renamed from: d */
    private static final int[][][] KEY_PREVIEW_BACKGROUND_STATE_TABLE = {new int[][]{new int[0], new int[]{R.attr.state_has_morekeys}}, new int[][]{new int[]{R.attr.state_left_edge}, new int[]{R.attr.state_left_edge, R.attr.state_has_morekeys}}, new int[][]{new int[]{R.attr.state_right_edge}, new int[]{R.attr.state_right_edge, R.attr.state_has_morekeys}}};

    /* JADX INFO: renamed from: b */
    private final Rect mBackgroundPadding;

    public KeyPreviewView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public KeyPreviewView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mBackgroundPadding = new Rect();
        setGravity(17);
    }

    /* JADX INFO: renamed from: a */
    public void setPreviewVisual(Key key, KeyboardIconsSet keyboardIconsSet, KeyDrawParams keyDrawParams) {
        if (key.m6200V() != 0) {
            setCompoundDrawables(null, null, null, key.m6227b(keyboardIconsSet));
            setText((CharSequence) null);
            return;
        }
        setCompoundDrawables(null, null, null, null);
        setTextColor(keyDrawParams.f6250r);
        setTextSize(0, key.m6240f(keyDrawParams));
        setTypeface(key.m6242g(keyDrawParams));
        setTextAndScaleX(key.m6262z());
    }

    private void setTextAndScaleX(String str) {
        Drawable background;
        setTextScaleX(1.0f);
        setText(str);
        if (sNoScaleXTextSet.contains(str) || (background = getBackground()) == null) {
            return;
        }
        background.getPadding(this.mBackgroundPadding);
        int intrinsicWidth = (background.getIntrinsicWidth() - this.mBackgroundPadding.left) - this.mBackgroundPadding.right;
        float textWidth = getTextWidth(str, getPaint());
        float f = intrinsicWidth;
        if (textWidth <= f) {
            sNoScaleXTextSet.add(str);
        } else {
            setTextScaleX(f / textWidth);
        }
    }

    /* JADX INFO: renamed from: a */
    private static float getTextWidth(String str, TextPaint textPaint) {
        float f = 0.0f;
        if (TextUtils.isEmpty(str)) {
            return 0.0f;
        }
        int length = str.length();
        float[] fArr = new float[length];
        int textWidths = textPaint.getTextWidths(str, 0, length, fArr);
        for (int i = 0; i < textWidths; i++) {
            f += fArr[i];
        }
        return f;
    }

    /* JADX INFO: renamed from: a */
    public void setPreviewBackground(boolean z, int i) {
        Drawable background = getBackground();
        if (background == null) {
            return;
        }
        background.setState(KEY_PREVIEW_BACKGROUND_STATE_TABLE[i][z ? 1 : 0]);
    }
}
