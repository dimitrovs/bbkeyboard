package com.blackberry.inputmethod.keyboard.inputboard;

import android.content.Context;
import android.graphics.Canvas;
import android.support.percent.PercentRelativeLayout;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import com.blackberry.inputmethod.core.AudioAndHapticFeedbackManager;
import com.blackberry.inputmethod.core.utils.ResourceUtils;
import com.blackberry.inputmethod.keyboard.Keyboard;
import com.blackberry.inputmethod.keyboard.KeyboardSwitcher;
import com.blackberry.keyboard.R;

/* JADX INFO: loaded from: classes.dex */
public final class FccFloatingButtonMenu extends PercentRelativeLayout {

    /* JADX INFO: renamed from: a */
    private ImageView mMore;

    /* JADX INFO: renamed from: b */
    private ImageView mCut;

    /* JADX INFO: renamed from: c */
    private ImageView mSelectAll;

    /* JADX INFO: renamed from: d */
    private ImageView[] f5623d;

    /* JADX INFO: renamed from: e */
    private float f5624e;

    /* JADX INFO: renamed from: f */
    private float f5625f;

    /* JADX INFO: renamed from: g */
    private boolean f5626g;

    /* JADX INFO: renamed from: h */
    private boolean f5627h;

    /* JADX INFO: renamed from: i */
    private FccView mListener;

    /* JADX INFO: renamed from: j */
    private final float f5629j;

    /* JADX INFO: renamed from: k */
    private final float f5630k;

    /* JADX INFO: renamed from: l */
    private final KeyboardSwitcher f5631l;

    /* JADX INFO: renamed from: m */
    private final int f5632m;

    public void setListener(FccView fccView) {
        this.mListener = fccView;
    }

    public FccFloatingButtonMenu(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5629j = TypedValue.applyDimension(1, 50.0f, getResources().getDisplayMetrics());
        this.f5630k = TypedValue.applyDimension(1, 7.0f, getResources().getDisplayMetrics());
        this.f5631l = KeyboardSwitcher.getInstance();
        this.f5632m = ResourceUtils.m5595c(getContext().getResources());
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mMore = (ImageView) findViewById(R.id.more);
        this.mMore.setImageResource(R.drawable.ic_fcc_more_active_45dp);
        this.mCut = (ImageView) findViewById(R.id.cut);
        this.mSelectAll = (ImageView) findViewById(R.id.select_all);
        this.f5623d = new ImageView[]{this.mCut, this.mSelectAll};
        m6868c();
    }

    @Override // android.support.percent.PercentRelativeLayout, android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int iM5585a = ResourceUtils.m5585a(getContext().getResources()) + getPaddingLeft() + getPaddingRight();
        Keyboard keyboardM6835m = this.f5631l.m6835m();
        if (keyboardM6835m != null && keyboardM6835m.f5308d != 0) {
            i3 = keyboardM6835m.f5308d;
        } else {
            i3 = this.f5632m;
        }
        setMeasuredDimension(iM5585a, i3 + getPaddingTop() + getPaddingBottom());
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
    }

    /* JADX INFO: renamed from: c */
    private void m6868c() {
        this.mMore.setOnClickListener(new View.OnClickListener() { // from class: com.blackberry.inputmethod.keyboard.inputboard.FccFloatingButtonMenu.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                FccFloatingButtonMenu.this.m6872g();
                FccFloatingButtonMenu.this.m6869d();
            }
        });
        this.mCut.setOnTouchListener(getCutTouchListener());
        this.mSelectAll.setOnTouchListener(getSelectAllTouchListener());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f5627h) {
            return;
        }
        this.f5624e = this.mMore.getX();
        this.f5625f = this.mMore.getY();
        this.f5627h = true;
        m6871f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m6869d() {
        if (this.f5626g) {
            m6871f();
            m6862a(this.mMore, 1.0f);
            this.f5626g = false;
        } else {
            m6870e();
            m6862a(this.mMore, 0.8f);
            this.f5626g = true;
        }
    }

    /* JADX INFO: renamed from: e */
    private void m6870e() {
        for (ImageView imageView : this.f5623d) {
            if (imageView != null) {
                m6863a(imageView);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private void m6871f() {
        for (ImageView imageView : this.f5623d) {
            if (imageView != null) {
                m6865b(imageView);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m6874b() {
        if (this.f5626g) {
            m6869d();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m6863a(View view) {
        ViewPropertyAnimator viewPropertyAnimatorM6862a = m6862a(view, 1.0f);
        if (view == this.mCut) {
            viewPropertyAnimatorM6862a.x(this.f5624e - this.f5629j).y(this.f5625f - this.f5630k);
        } else if (view == this.mSelectAll) {
            viewPropertyAnimatorM6862a.x(this.f5624e - this.f5630k).y(this.f5625f - this.f5629j);
        }
    }

    /* JADX INFO: renamed from: a */
    private ViewPropertyAnimator m6862a(View view, float f) {
        return view.animate().scaleX(f).scaleY(f);
    }

    /* JADX INFO: renamed from: b */
    private void m6865b(View view) {
        view.animate().x(this.f5624e).y(this.f5625f).scaleX(0.0f).scaleY(0.0f);
    }

    /* JADX INFO: renamed from: a */
    public void m6873a(boolean z) {
        this.mCut.setEnabled(z);
        ImageView imageView = this.mCut;
        imageView.setImageResource(imageView.isEnabled() ? R.drawable.ic_fcc_cut_active_45dp : R.drawable.ic_fcc_cut_45dp);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m6872g() {
        AudioAndHapticFeedbackManager.getInstance().performHapticAndAudioFeedback(-42, this);
    }

    private View.OnTouchListener getCutTouchListener() {
        return new View.OnTouchListener() { // from class: com.blackberry.inputmethod.keyboard.inputboard.FccFloatingButtonMenu.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (FccFloatingButtonMenu.this.mListener == null) {
                    return true;
                }
                switch (motionEvent.getAction()) {
                    case 0:
                        FccFloatingButtonMenu.this.m6872g();
                        FccFloatingButtonMenu.this.mListener.m6913o();
                        break;
                    case 1:
                        FccFloatingButtonMenu.this.mListener.m6914p();
                        view.performClick();
                        FccFloatingButtonMenu.this.m6874b();
                        break;
                }
                return true;
            }
        };
    }

    private View.OnTouchListener getSelectAllTouchListener() {
        return new View.OnTouchListener() { // from class: com.blackberry.inputmethod.keyboard.inputboard.FccFloatingButtonMenu.3
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (FccFloatingButtonMenu.this.mListener == null) {
                    return true;
                }
                switch (motionEvent.getAction()) {
                    case 0:
                        FccFloatingButtonMenu.this.m6872g();
                        FccFloatingButtonMenu.this.mListener.m6915q();
                        break;
                    case 1:
                        FccFloatingButtonMenu.this.mListener.m6916r();
                        view.performClick();
                        break;
                }
                return true;
            }
        };
    }
}
