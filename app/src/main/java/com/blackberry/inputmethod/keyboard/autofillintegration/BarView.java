package com.blackberry.inputmethod.keyboard.autofillintegration;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.blackberry.inputmethod.core.utils.C0905y;
import com.blackberry.inputmethod.core.utils.TypefaceUtils;
import com.blackberry.inputmethod.keyboard.Key;
import com.blackberry.inputmethod.keyboard.SimplifiedKeyboardView;
import com.blackberry.inputmethod.keyboard.internal.KeyDrawParams;
import com.blackberry.keyboard.R;

/* JADX INFO: loaded from: classes.dex */
public class BarView extends SimplifiedKeyboardView {

    /* JADX INFO: renamed from: A */
    private final float mPasswordKeeeperDividerHeightRatio;

    /* JADX INFO: renamed from: d */
    private String mFillLabel;

    /* JADX INFO: renamed from: e */
    private final float mPasswordKeeperTextSize;

    /* JADX INFO: renamed from: f */
    private final int mPasswordKeeperRecordTextColor;

    /* JADX INFO: renamed from: g */
    private final int f5126g;

    /* JADX INFO: renamed from: h */
    private final float mMinimumScaleOfPasswordKeeperRecord;

    /* JADX INFO: renamed from: i */
    private InterfaceC0953a mVisibilityListener;

    /* JADX INFO: renamed from: j */
    private Drawable f5129j;

    /* JADX INFO: renamed from: k */
    private Drawable f5130k;

    /* JADX INFO: renamed from: l */
    private Drawable mIcUnlockFingerprintIconPk;

    /* JADX INFO: renamed from: m */
    private Drawable mIcUnlockFingerprintCorrectIconPk;

    /* JADX INFO: renamed from: n */
    private Drawable mIcUnlockFingerprintErrorIconPk;

    /* JADX INFO: renamed from: o */
    private Drawable mIcPkAddIconWhite;

    /* JADX INFO: renamed from: p */
    private Drawable mIcPkFormfillIconWhite;

    /* JADX INFO: renamed from: q */
    private Drawable mIcPkFormfillIconSmWhite;

    /* JADX INFO: renamed from: r */
    private Drawable mPasswordKeeperDivider;

    /* JADX INFO: renamed from: s */
    private Drawable mIcInputboardHamburgerIcon;

    /* JADX INFO: renamed from: t */
    private final float mPasswordKeeperFillIconToNamePadding;

    /* JADX INFO: renamed from: u */
    private final int mPasswordKeeperLockedLabelAlpha;

    /* JADX INFO: renamed from: v */
    private final int mPasswordKeeperUnlockedLabelAlpha;

    /* JADX INFO: renamed from: w */
    private final int mPasswordKeeperLockIconAlpha;

    /* JADX INFO: renamed from: x */
    private final int mPasswordKeeperDisabledIconAlpha;

    /* JADX INFO: renamed from: y */
    private final int mPasswordKeeperBackIconAlpha;

    /* JADX INFO: renamed from: z */
    private boolean mAddEnabled;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.autofillintegration.BarView$a */
    public interface InterfaceC0953a {
        /* JADX INFO: renamed from: a */
        void mo6422a(View view, int i);
    }

    public BarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.mainKeyboardViewStyle);
    }

    public BarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mFillLabel = "";
        Resources resources = getResources();
        this.mPasswordKeeperRecordTextColor = resources.getColor(R.color.password_keeper_record_text_color);
        this.mPasswordKeeperLockedLabelAlpha = resources.getInteger(R.integer.config_password_keeper_locked_label_alpha);
        this.mPasswordKeeperUnlockedLabelAlpha = resources.getInteger(R.integer.config_password_keeper_unlocked_label_alpha);
        this.mPasswordKeeperLockIconAlpha = resources.getInteger(R.integer.config_password_keeper_lock_icon_alpha);
        this.mPasswordKeeperDisabledIconAlpha = resources.getInteger(R.integer.config_password_keeper_disabled_icon_alpha);
        this.mPasswordKeeperBackIconAlpha = resources.getInteger(R.integer.config_password_keeper_back_icon_alpha);
        this.f5126g = (int) resources.getDimension(R.dimen.config_password_keeper_record_horizontal_margin);
        this.mMinimumScaleOfPasswordKeeperRecord = resources.getFraction(R.fraction.config_minimum_scale_of_password_keeper_record, 1, 1);
        this.mPasswordKeeperTextSize = resources.getDimensionPixelSize(R.dimen.config_password_keeper_text_size);
        setLockedIconDrawable(R.drawable.ic_pk_locked_icon);
        setUnlockedIconDrawable(R.drawable.ic_pk_unlocked_icon);
        this.mIcUnlockFingerprintIconPk = resources.getDrawable(R.drawable.ic_unlock_fingerprint_icon_pk, null);
        this.mIcUnlockFingerprintCorrectIconPk = resources.getDrawable(R.drawable.ic_unlock_fingerprint_correct_icon_pk, null);
        this.mIcUnlockFingerprintErrorIconPk = resources.getDrawable(R.drawable.ic_unlock_fingerprint_error_icon_pk, null);
        this.mIcPkAddIconWhite = resources.getDrawable(R.drawable.ic_pk_add_icon_white, null);
        this.mIcPkFormfillIconWhite = resources.getDrawable(R.drawable.ic_pk_formfill_icon_white, null);
        this.mIcPkFormfillIconSmWhite = resources.getDrawable(R.drawable.ic_pk_formfill_icon_sm_white, null);
        this.mIcPkFormfillIconSmWhite.setAlpha(this.mPasswordKeeperUnlockedLabelAlpha);
        this.mPasswordKeeperFillIconToNamePadding = resources.getDimension(R.dimen.config_password_keeper_fill_icon_to_name_padding);
        this.mPasswordKeeperDivider = resources.getDrawable(R.drawable.password_keeper_divider, null);
        this.mPasswordKeeeperDividerHeightRatio = resources.getFraction(R.fraction.config_password_keeeper_divider_height_ratio, 1, 1);
        this.mIcInputboardHamburgerIcon = resources.getDrawable(R.drawable.ic_inputboard_hamburger_icon, null);
    }

    public void setLockedIconDrawable(int i) {
        if (i != 0) {
            this.f5129j = getResources().getDrawable(i, null);
        }
    }

    public void setUnlockedIconDrawable(int i) {
        if (i != 0) {
            this.f5130k = getResources().getDrawable(i, null);
        }
    }

    public void setVisibilityListener(InterfaceC0953a interfaceC0953a) {
        this.mVisibilityListener = interfaceC0953a;
    }

    public void setFillLabel(String str) {
        this.mFillLabel = str;
    }

    public void setAddEnabled(boolean z) {
        this.mAddEnabled = z;
    }

    @Override // com.blackberry.inputmethod.keyboard.KeyboardView
    /* JADX INFO: renamed from: a */
    protected void mo6278a(Key key, Canvas canvas, Paint paint, KeyDrawParams keyDrawParams, boolean z) {
        int i;
        int iM6232c = key.m6232c();
        if (iM6232c == -44) {
            m6421b(key, canvas, this.mIcInputboardHamburgerIcon, this.mPasswordKeeperBackIconAlpha);
        }
        if (iM6232c == -38) {
            m6420a(key, canvas, getLockUnlockIcon(), this.mPasswordKeeperLockIconAlpha);
            return;
        }
        switch (iM6232c) {
            case -36:
                Drawable drawable = this.mIcPkAddIconWhite;
                if (this.mAddEnabled) {
                    i = AutoFillIntegrator.m6423a(getContext()).m6443o() ? this.mPasswordKeeperLockedLabelAlpha : this.mPasswordKeeperUnlockedLabelAlpha;
                } else {
                    i = this.mPasswordKeeperDisabledIconAlpha;
                }
                m6420a(key, canvas, drawable, i);
                break;
            case -35:
                m6419a(key, canvas, paint);
                break;
            default:
                super.mo6278a(key, canvas, paint, keyDrawParams, false);
                break;
        }
    }

    private Drawable getLockUnlockIcon() {
        switch (AutoFillIntegrator.m6423a(getContext()).m6448t()) {
            case STATE_RECORD:
            case STATE_SELECT:
                return this.f5130k;
            case STATE_LOCKED_FP_READY:
                return this.mIcUnlockFingerprintIconPk;
            case STATE_LOCKED_FP_CORRECT:
                return this.mIcUnlockFingerprintCorrectIconPk;
            case STATE_LOCKED_FP_INCORRECT:
                return this.mIcUnlockFingerprintErrorIconPk;
            default:
                return this.f5129j;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m6419a(Key key, Canvas canvas, Paint paint) {
        int iM6204Z = key.m6204Z();
        int iM6215aa = key.m6215aa();
        String str = this.mFillLabel;
        if (str == null || str.length() == 0) {
            m6420a(key, canvas, this.mIcPkFormfillIconWhite, AutoFillIntegrator.m6423a(getContext()).m6443o() ? this.mPasswordKeeperLockedLabelAlpha : this.mPasswordKeeperUnlockedLabelAlpha);
        } else {
            int intrinsicWidth = this.mIcPkFormfillIconSmWhite.getIntrinsicWidth();
            int intrinsicHeight = this.mIcPkFormfillIconSmWhite.getIntrinsicHeight();
            float f = iM6204Z - intrinsicWidth;
            int i = (int) ((f - this.mPasswordKeeperFillIconToNamePadding) - (this.f5126g * 2));
            paint.setTypeface(Typeface.DEFAULT_BOLD);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setColor(this.mPasswordKeeperRecordTextColor);
            paint.setAlpha(this.mPasswordKeeperUnlockedLabelAlpha);
            String strM6418a = m6418a(paint, i, this.mFillLabel);
            float stringWidth = (int) TypefaceUtils.getStringWidth(strM6418a, paint);
            int i2 = (int) (((f - this.mPasswordKeeperFillIconToNamePadding) - stringWidth) / 2.0f);
            drawIcon(canvas, this.mIcPkFormfillIconSmWhite, i2, (iM6215aa - intrinsicHeight) / 2, intrinsicWidth, intrinsicHeight);
            float fDescent = paint.descent();
            float f2 = iM6215aa;
            float f3 = (f2 / 2.0f) + (((-paint.ascent()) + fDescent) / 2.0f);
            canvas.drawText(strM6418a, i2 + intrinsicWidth + this.mPasswordKeeperFillIconToNamePadding + (stringWidth / 2.0f), f3 - fDescent, paint);
            paint.setTextSize(this.mPasswordKeeperTextSize);
            canvas.drawText("…", iM6204Z / 2.0f, (f3 + f2) / 2.0f, paint);
        }
        int i3 = (int) (iM6215aa * this.mPasswordKeeeperDividerHeightRatio);
        int intrinsicWidth2 = this.mPasswordKeeperDivider.getIntrinsicWidth();
        int i4 = (iM6215aa - i3) / 2;
        drawIcon(canvas, this.mPasswordKeeperDivider, (-intrinsicWidth2) / 2, i4, intrinsicWidth2, i3);
        drawIcon(canvas, this.mPasswordKeeperDivider, iM6204Z - (intrinsicWidth2 / 2), i4, intrinsicWidth2, i3);
    }

    /* JADX INFO: renamed from: a */
    private void m6420a(Key key, Canvas canvas, Drawable drawable, int i) {
        int iM6204Z = key.m6204Z();
        int iM6215aa = key.m6215aa();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        drawable.setAlpha(i);
        drawIcon(canvas, drawable, (iM6204Z - intrinsicWidth) / 2, (iM6215aa - intrinsicHeight) / 2, intrinsicWidth, intrinsicHeight);
    }

    /* JADX INFO: renamed from: b */
    private void m6421b(Key key, Canvas canvas, Drawable drawable, int i) {
        int iM6215aa = key.m6215aa();
        int iM6215aa2 = key.m6215aa();
        drawable.setAlpha(i);
        drawIcon(canvas, drawable, 0, 0, iM6215aa, iM6215aa2);
    }

    /* JADX INFO: renamed from: a */
    private String m6418a(Paint paint, int i, String str) {
        return C0905y.m5791a(i, str, this.mPasswordKeeperTextSize, this.mMinimumScaleOfPasswordKeeperRecord, paint);
    }

    @Override // com.blackberry.inputmethod.keyboard.SimplifiedKeyboardView, android.view.View
    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        InterfaceC0953a interfaceC0953a = this.mVisibilityListener;
        if (interfaceC0953a != null) {
            interfaceC0953a.mo6422a(view, i);
        }
    }
}
