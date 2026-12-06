package com.blackberry.inputmethod.core.utils;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.text.Layout;
import android.text.Spannable;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.widget.TextView;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.h */
/* JADX INFO: loaded from: classes.dex */
public final class CursorAnchorInfoUtils {
    /* JADX INFO: renamed from: a */
    private static boolean isPositionVisible(View view, float f, float f2) {
        float[] fArr = {f, f2};
        View view2 = view;
        while (view2 != null) {
            if (view2 != view) {
                fArr[0] = fArr[0] - view2.getScrollX();
                fArr[1] = fArr[1] - view2.getScrollY();
            }
            if (fArr[0] < 0.0f || fArr[1] < 0.0f || fArr[0] > view2.getWidth() || fArr[1] > view2.getHeight()) {
                return false;
            }
            if (!view2.getMatrix().isIdentity()) {
                view2.getMatrix().mapPoints(fArr);
            }
            fArr[0] = fArr[0] + view2.getLeft();
            fArr[1] = fArr[1] + view2.getTop();
            Object parent = view2.getParent();
            view2 = parent instanceof View ? (View) parent : null;
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static CursorAnchorInfo getCursorAnchorInfo(TextView textView) {
        float f;
        Layout layout = textView.getLayout();
        if (layout == null) {
            return null;
        }
        CursorAnchorInfo.Builder builder = new CursorAnchorInfo.Builder();
        int selectionStart = textView.getSelectionStart();
        builder.setSelectionRange(selectionStart, textView.getSelectionEnd());
        Matrix matrix = new Matrix(textView.getMatrix());
        int[] iArr = new int[2];
        textView.getLocationOnScreen(iArr);
        int i = 1;
        matrix.postTranslate(iArr[0], iArr[1]);
        builder.setMatrix(matrix);
        if (layout.getLineCount() == 0) {
            return null;
        }
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        layout.getLineBounds(0, rect);
        textView.getLineBounds(0, rect2);
        float scrollX = (rect2.left - rect.left) - textView.getScrollX();
        float scrollY = (rect2.top - rect.top) - textView.getScrollY();
        CharSequence text = textView.getText();
        if (text instanceof Spannable) {
            int length = text.length();
            Spannable spannable = (Spannable) text;
            int iMin = length;
            int iMax = 0;
            for (Object obj : spannable.getSpans(0, text.length(), Object.class)) {
                if ((spannable.getSpanFlags(obj) & 256) != 0) {
                    iMin = Math.min(iMin, spannable.getSpanStart(obj));
                    iMax = Math.max(iMax, spannable.getSpanEnd(obj));
                }
            }
            if (iMin >= 0 && iMin < iMax) {
                builder.setComposingText(iMin, text.subSequence(iMin, iMax));
                int lineForOffset = layout.getLineForOffset(iMin);
                int lineForOffset2 = layout.getLineForOffset(iMax - 1);
                int i2 = lineForOffset;
                while (i2 <= lineForOffset2) {
                    int lineStart = layout.getLineStart(i2);
                    int lineEnd = layout.getLineEnd(i2);
                    int iMax2 = Math.max(lineStart, iMin);
                    int iMin2 = Math.min(lineEnd, iMax);
                    boolean z = layout.getParagraphDirection(i2) == i;
                    float[] fArr = new float[iMin2 - iMax2];
                    layout.getPaint().getTextWidths(text, iMax2, iMin2, fArr);
                    float lineTop = layout.getLineTop(i2);
                    float lineBottom = layout.getLineBottom(i2);
                    int i3 = lineForOffset2;
                    int i4 = iMax2;
                    while (i4 < iMin2) {
                        float f2 = fArr[i4 - iMax2];
                        boolean zIsRtlCharAt = layout.isRtlCharAt(i4);
                        float primaryHorizontal = layout.getPrimaryHorizontal(i4);
                        float secondaryHorizontal = layout.getSecondaryHorizontal(i4);
                        if (z) {
                            if (zIsRtlCharAt) {
                                primaryHorizontal = secondaryHorizontal - f2;
                                f = secondaryHorizontal;
                            } else {
                                f = primaryHorizontal + f2;
                            }
                        } else if (zIsRtlCharAt) {
                            primaryHorizontal -= f2;
                            f = primaryHorizontal;
                        } else {
                            f = secondaryHorizontal + f2;
                            primaryHorizontal = secondaryHorizontal;
                        }
                        float f3 = primaryHorizontal + scrollX;
                        int i5 = i2;
                        float f4 = f + scrollX;
                        int i6 = iMax2;
                        float f5 = lineTop + scrollY;
                        int i7 = iMax;
                        float f6 = lineBottom + scrollY;
                        boolean zIsPositionVisible = isPositionVisible(textView, f3, f5);
                        boolean zIsPositionVisible2 = isPositionVisible(textView, f4, f6);
                        int i8 = (zIsPositionVisible || zIsPositionVisible2) ? 1 : 0;
                        if (!zIsPositionVisible || !zIsPositionVisible2) {
                            i8 |= 2;
                        }
                        if (zIsRtlCharAt) {
                            i8 |= 4;
                        }
                        builder.addCharacterBounds(i4, f3, f5, f4, f6, i8);
                        i4++;
                        iMax2 = i6;
                        lineTop = lineTop;
                        i2 = i5;
                        iMin2 = iMin2;
                        iMax = i7;
                        fArr = fArr;
                        iMin = iMin;
                    }
                    i2++;
                    lineForOffset2 = i3;
                    i = 1;
                }
            }
        }
        if (selectionStart >= 0) {
            int lineForOffset3 = layout.getLineForOffset(selectionStart);
            float primaryHorizontal2 = layout.getPrimaryHorizontal(selectionStart) + scrollX;
            float lineTop2 = layout.getLineTop(lineForOffset3) + scrollY;
            float lineBaseline = layout.getLineBaseline(lineForOffset3) + scrollY;
            float lineBottom2 = layout.getLineBottom(lineForOffset3) + scrollY;
            boolean zIsPositionVisible3 = isPositionVisible(textView, primaryHorizontal2, lineTop2);
            boolean zIsPositionVisible4 = isPositionVisible(textView, primaryHorizontal2, lineBottom2);
            int i9 = (zIsPositionVisible3 || zIsPositionVisible4) ? 1 : 0;
            if (!zIsPositionVisible3 || !zIsPositionVisible4) {
                i9 |= 2;
            }
            builder.setInsertionMarkerLocation(primaryHorizontal2, lineTop2, lineBaseline, lineBottom2, layout.isRtlCharAt(selectionStart) ? i9 | 4 : i9);
        }
        return builder.build();
    }
}
