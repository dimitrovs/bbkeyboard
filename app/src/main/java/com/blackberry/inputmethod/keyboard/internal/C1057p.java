package com.blackberry.inputmethod.keyboard.internal;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.SystemClock;
import com.blackberry.inputmethod.core.utils.ResizableIntArray;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.p */
/* JADX INFO: loaded from: classes.dex */
final class C1057p {

    /* JADX INFO: renamed from: f */
    private long f6201f;

    /* JADX INFO: renamed from: g */
    private int f6202g;

    /* JADX INFO: renamed from: h */
    private int f6203h;

    /* JADX INFO: renamed from: a */
    private final ResizableIntArray f6196a = new ResizableIntArray(256);

    /* JADX INFO: renamed from: b */
    private final ResizableIntArray f6197b = new ResizableIntArray(256);

    /* JADX INFO: renamed from: c */
    private final ResizableIntArray f6198c = new ResizableIntArray(256);

    /* JADX INFO: renamed from: d */
    private final ResizableIntArray f6199d = new ResizableIntArray(0);

    /* JADX INFO: renamed from: e */
    private int f6200e = -1;

    /* JADX INFO: renamed from: i */
    private final RoundedLine f6204i = new RoundedLine();

    /* JADX INFO: renamed from: j */
    private final Rect f6205j = new Rect();

    /* JADX INFO: renamed from: a */
    private static int m7391a(int i) {
        return (-128) - i;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m7395b(int i) {
        return i <= -128;
    }

    C1057p() {
    }

    /* JADX INFO: renamed from: c */
    private static int m7397c(int i) {
        return m7395b(i) ? (-128) - i : i;
    }

    /* JADX INFO: renamed from: a */
    public void m7398a(C1053l c1053l, long j) {
        synchronized (this.f6198c) {
            m7394b(c1053l, j);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m7394b(C1053l c1053l, long j) {
        int iM5570a = this.f6198c.m5570a();
        c1053l.m7372a(this.f6198c, this.f6196a, this.f6197b, this.f6199d);
        if (this.f6198c.m5570a() == iM5570a) {
            return;
        }
        int[] iArrM5577b = this.f6198c.m5577b();
        int iM7369a = c1053l.m7369a();
        this.f6203h = c1053l.m7370a(iM7369a == this.f6200e ? this.f6203h : iM5570a, this.f6198c, this.f6196a, this.f6197b, this.f6199d);
        if (iM7369a != this.f6200e) {
            int i = (int) (j - this.f6201f);
            for (int i2 = this.f6202g; i2 < iM5570a; i2++) {
                iArrM5577b[i2] = iArrM5577b[i2] - i;
            }
            int[] iArrM5577b2 = this.f6196a.m5577b();
            iArrM5577b2[iM5570a] = m7391a(iArrM5577b2[iM5570a]);
            this.f6201f = j - ((long) iArrM5577b[iM5570a]);
            this.f6200e = iM7369a;
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m7392a(int i, GestureTrailDrawingParams gestureTrailDrawingParams) {
        if (i < gestureTrailDrawingParams.mFadeoutStartDelay) {
            return 255;
        }
        return 255 - (((i - gestureTrailDrawingParams.mFadeoutStartDelay) * 255) / gestureTrailDrawingParams.mFadeoutDuration);
    }

    /* JADX INFO: renamed from: b */
    private static float m7393b(int i, GestureTrailDrawingParams gestureTrailDrawingParams) {
        return gestureTrailDrawingParams.mTrailStartWidth - (((gestureTrailDrawingParams.mTrailStartWidth - gestureTrailDrawingParams.mTrailEndWidth) * i) / gestureTrailDrawingParams.mTrailLingerDuration);
    }

    /* JADX INFO: renamed from: a */
    public boolean m7399a(Canvas canvas, Paint paint, Rect rect, GestureTrailDrawingParams gestureTrailDrawingParams) {
        boolean zM7396b;
        synchronized (this.f6198c) {
            zM7396b = m7396b(canvas, paint, rect, gestureTrailDrawingParams);
        }
        return zM7396b;
    }

    /* JADX INFO: renamed from: b */
    private boolean m7396b(Canvas canvas, Paint paint, Rect rect, GestureTrailDrawingParams gestureTrailDrawingParams) {
        boolean z;
        int i;
        int i2;
        int i3;
        rect.setEmpty();
        int iM5570a = this.f6198c.m5570a();
        if (iM5570a == 0) {
            return false;
        }
        int[] iArrM5577b = this.f6198c.m5577b();
        int[] iArrM5577b2 = this.f6196a.m5577b();
        int[] iArrM5577b3 = this.f6197b.m5577b();
        this.f6199d.m5577b();
        int iUptimeMillis = (int) (SystemClock.uptimeMillis() - this.f6201f);
        int i4 = this.f6202g;
        while (i4 < iM5570a && iUptimeMillis - iArrM5577b[i4] >= gestureTrailDrawingParams.mTrailLingerDuration) {
            i4++;
        }
        this.f6202g = i4;
        if (i4 < iM5570a) {
            paint.setColor(gestureTrailDrawingParams.mTrailColor);
            paint.setStyle(Paint.Style.FILL);
            RoundedLine roundedLine = this.f6204i;
            int iM7397c = m7397c(iArrM5577b2[i4]);
            int i5 = iArrM5577b3[i4];
            float fM7393b = m7393b(iUptimeMillis - iArrM5577b[i4], gestureTrailDrawingParams) / 2.0f;
            int i6 = i4 + 1;
            while (i6 < iM5570a) {
                int i7 = iUptimeMillis - iArrM5577b[i6];
                int iM7397c2 = m7397c(iArrM5577b2[i6]);
                int i8 = iUptimeMillis;
                int i9 = iArrM5577b3[i6];
                float fM7393b2 = m7393b(i7, gestureTrailDrawingParams) / 2.0f;
                if (m7395b(iArrM5577b2[i6])) {
                    i = iM7397c2;
                    i2 = i9;
                    i3 = i6;
                } else {
                    i = iM7397c2;
                    i2 = i9;
                    i3 = i6;
                    Path pathMakePath = roundedLine.makePath(iM7397c, i5, gestureTrailDrawingParams.mTrailBodyRatio * fM7393b, iM7397c2, i9, fM7393b2 * gestureTrailDrawingParams.mTrailBodyRatio);
                    if (!pathMakePath.isEmpty()) {
                        roundedLine.getBounds(this.f6205j);
                        if (gestureTrailDrawingParams.mTrailShadowEnabled) {
                            float f = gestureTrailDrawingParams.mTrailShadowRatio * fM7393b2;
                            paint.setShadowLayer(f, 0.0f, 0.0f, gestureTrailDrawingParams.mTrailColor);
                            int i10 = -((int) Math.ceil(f));
                            this.f6205j.inset(i10, i10);
                        }
                        rect.union(this.f6205j);
                        paint.setAlpha(m7392a(i7, gestureTrailDrawingParams));
                        canvas.drawPath(pathMakePath, paint);
                    }
                }
                i6 = i3 + 1;
                iUptimeMillis = i8;
                fM7393b = fM7393b2;
                iM7397c = i;
                i5 = i2;
            }
        }
        int i11 = iM5570a - i4;
        if (i11 < i4) {
            z = false;
            this.f6202g = 0;
            if (i11 > 0) {
                System.arraycopy(iArrM5577b, i4, iArrM5577b, 0, i11);
                System.arraycopy(iArrM5577b2, i4, iArrM5577b2, 0, i11);
                System.arraycopy(iArrM5577b3, i4, iArrM5577b3, 0, i11);
            }
            this.f6198c.m5578c(i11);
            this.f6196a.m5578c(i11);
            this.f6197b.m5578c(i11);
            this.f6203h = Math.max(this.f6203h - i4, 0);
        } else {
            z = false;
        }
        if (i11 > 0) {
            return true;
        }
        return z;
    }
}
