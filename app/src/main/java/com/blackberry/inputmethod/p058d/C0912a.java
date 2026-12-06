package com.blackberry.inputmethod.p058d;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.inputmethod.CursorAnchorInfo;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.d.a */
/* JADX INFO: loaded from: classes.dex */
public class C0912a {

    /* JADX INFO: renamed from: a */
    private static final String f4616a = "a";

    /* JADX INFO: renamed from: b */
    private final WindowManager.LayoutParams f4617b = new WindowManager.LayoutParams(-2, -2, 2005, 8, -3);

    /* JADX INFO: renamed from: c */
    private final ViewGroup.LayoutParams f4618c = new ViewGroup.LayoutParams(-2, -2);

    /* JADX INFO: renamed from: d */
    private WindowManager f4619d;

    /* JADX INFO: renamed from: e */
    private ViewGroup f4620e;

    /* JADX INFO: renamed from: f */
    private View f4621f;

    /* JADX INFO: renamed from: g */
    private final Context f4622g;

    public C0912a(Context context) {
        this.f4617b.gravity = 8388659;
        this.f4622g = context;
    }

    /* JADX INFO: renamed from: b */
    private void m5899b(CursorAnchorInfo cursorAnchorInfo) {
        float[] fArr = {cursorAnchorInfo.getInsertionMarkerHorizontal(), cursorAnchorInfo.getInsertionMarkerTop()};
        cursorAnchorInfo.getMatrix().mapPoints(fArr);
        fArr[0] = fArr[0] - (this.f4621f.getMeasuredWidth() / 2);
        if (Log.isLoggable(f4616a, 3)) {
            Log.d(f4616a, "Positioning cursor tracker view for info: " + cursorAnchorInfo + ", at x=" + fArr[0] + ", y=" + fArr[1]);
        }
        if (this.f4620e != null) {
            this.f4621f.setTranslationX(fArr[0]);
            this.f4621f.setTranslationY(fArr[1]);
        } else {
            WindowManager.LayoutParams layoutParams = this.f4617b;
            layoutParams.x = (int) fArr[0];
            layoutParams.y = (int) fArr[1];
        }
    }

    /* JADX INFO: renamed from: a */
    public void m5903a(CursorAnchorInfo cursorAnchorInfo, ViewGroup viewGroup) {
        if (m5904b()) {
            Log.w(f4616a, "Show requested when already visible");
            m5901a();
        }
        this.f4620e = viewGroup;
        if (this.f4620e == null) {
            this.f4619d = (WindowManager) this.f4622g.getSystemService("window");
        }
        this.f4621f = m5900c();
        m5899b(cursorAnchorInfo);
        ViewGroup viewGroup2 = this.f4620e;
        if (viewGroup2 != null) {
            viewGroup2.addView(this.f4621f, 0, this.f4618c);
        } else {
            this.f4619d.addView(this.f4621f, this.f4617b);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m5902a(CursorAnchorInfo cursorAnchorInfo) {
        m5899b(cursorAnchorInfo);
        if (this.f4620e == null) {
            this.f4619d.updateViewLayout(this.f4621f, this.f4617b);
        }
    }

    /* JADX INFO: renamed from: c */
    private View m5900c() {
        View viewInflate = LayoutInflater.from(this.f4622g).inflate(R.layout.cursor_tracker, (ViewGroup) null);
        viewInflate.measure(0, 0);
        return viewInflate;
    }

    /* JADX INFO: renamed from: a */
    public void m5901a() {
        if (m5904b()) {
            ViewGroup viewGroup = this.f4620e;
            if (viewGroup != null) {
                viewGroup.removeView(this.f4621f);
            } else {
                this.f4619d.removeView(this.f4621f);
            }
        }
        this.f4620e = null;
        this.f4621f = null;
        this.f4619d = null;
    }

    /* JADX INFO: renamed from: b */
    public boolean m5904b() {
        View view;
        return ((this.f4619d == null && this.f4620e == null) || (view = this.f4621f) == null || view.getParent() == null) ? false : true;
    }
}
