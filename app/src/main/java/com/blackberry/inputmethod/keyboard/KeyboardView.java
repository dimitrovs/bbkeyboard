package com.blackberry.inputmethod.keyboard;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.blackberry.inputmethod.core.utils.C0860aa;
import com.blackberry.inputmethod.core.utils.TypefaceUtils;
import com.blackberry.inputmethod.keyboard.internal.KeyDrawParams;
import com.blackberry.inputmethod.keyboard.internal.KeyVisualAttributes;
import com.blackberry.keyboard.C1123a;
import com.blackberry.keyboard.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class KeyboardView extends View {

    /* JADX INFO: renamed from: x */
    private static final Paint f4976x = new Paint();

    /* JADX INFO: renamed from: A */
    private final HashSet<Key> mInvalidatedKeys;

    /* JADX INFO: renamed from: B */
    private final Rect f4978B;

    /* JADX INFO: renamed from: C */
    private final Rect f4979C;

    /* JADX INFO: renamed from: D */
    private Bitmap mOffscreenBuffer;

    /* JADX INFO: renamed from: E */
    private final Canvas mOffscreenCanvas;

    /* JADX INFO: renamed from: F */
    private final Paint mPaint;

    /* JADX INFO: renamed from: G */
    private final Paint.FontMetrics mFontMetrics;

    /* JADX INFO: renamed from: H */
    private boolean mHintsEnabled;

    /* JADX INFO: renamed from: I */
    private boolean mMappedMode;

    /* JADX INFO: renamed from: J */
    private Context f4986J;

    /* JADX INFO: renamed from: K */
    private SharedPreferences f4987K;

    /* JADX INFO: renamed from: L */
    private HashMap<String, KeyVisualAttributes> f4988L;

    /* JADX INFO: renamed from: a_ */
    protected final KeyDrawParams f4989a_;

    /* JADX INFO: renamed from: b */
    private final KeyVisualAttributes mKeyVisualAttributes;

    /* JADX INFO: renamed from: c */
    private final int mDefaultKeyLabelFlags;

    /* JADX INFO: renamed from: d */
    private final float f4992d;

    /* JADX INFO: renamed from: e */
    private final float f4993e;

    /* JADX INFO: renamed from: f */
    private final String mKeyPopupHintLetter;

    /* JADX INFO: renamed from: g */
    private final float mKeyPopupHintLetterPadding;

    /* JADX INFO: renamed from: h */
    private final float mKeyShiftedLetterHintPadding;

    /* JADX INFO: renamed from: i */
    private final float mKeyTextShadowRadius;

    /* JADX INFO: renamed from: j */
    private final float mVerticalCorrection;

    /* JADX INFO: renamed from: k */
    private final Drawable f4999k;

    /* JADX INFO: renamed from: l */
    private final Drawable f5000l;

    /* JADX INFO: renamed from: m */
    private final Drawable f5001m;

    /* JADX INFO: renamed from: n */
    private final Drawable f5002n;

    /* JADX INFO: renamed from: o */
    private final Drawable f5003o;

    /* JADX INFO: renamed from: p */
    private final Drawable f5004p;

    /* JADX INFO: renamed from: q */
    private final Drawable f5005q;

    /* JADX INFO: renamed from: r */
    private final float mSpacebarIconWidthRatio;

    /* JADX INFO: renamed from: s */
    private final Rect mKeyBackgroundPadding;

    /* JADX INFO: renamed from: t */
    private final int mPageSwitcherActiveColor;

    /* JADX INFO: renamed from: u */
    private final int mPageSwitcherInactiveColor;

    /* JADX INFO: renamed from: v */
    private int f5010v;

    /* JADX INFO: renamed from: w */
    private int f5011w;

    /* JADX INFO: renamed from: y */
    private Keyboard mKeyboard;

    /* JADX INFO: renamed from: z */
    private boolean mInvalidateAllKeys;

    static {
        f4976x.setTextAlign(Paint.Align.CENTER);
        f4976x.setAntiAlias(true);
    }

    public KeyboardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.keyboardViewStyle);
    }

    public KeyboardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mKeyBackgroundPadding = new Rect();
        this.f4989a_ = new KeyDrawParams();
        this.mInvalidatedKeys = new HashSet<>();
        this.f4978B = new Rect();
        this.f4979C = new Rect();
        this.mOffscreenCanvas = new Canvas();
        this.mPaint = new Paint();
        this.mFontMetrics = new Paint.FontMetrics();
        this.f4988L = new HashMap<>();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1123a.a.KeyboardView, i, R.style.KeyboardView);
        this.f4999k = typedArrayObtainStyledAttributes.getDrawable(3);
        this.f4999k.getPadding(this.mKeyBackgroundPadding);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(2);
        this.f5000l = drawable == null ? this.f4999k : drawable;
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(11);
        this.f5001m = drawable2 == null ? this.f4999k : drawable2;
        Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(10);
        this.f5002n = drawable3 == null ? this.f4999k : drawable3;
        Drawable drawable4 = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f5003o = drawable4 == null ? this.f4999k : drawable4;
        Drawable drawable5 = typedArrayObtainStyledAttributes.getDrawable(0);
        this.f5004p = drawable5 == null ? this.f4999k : drawable5;
        Drawable drawable6 = typedArrayObtainStyledAttributes.getDrawable(12);
        this.f5005q = drawable6 == null ? this.f4999k : drawable6;
        this.mSpacebarIconWidthRatio = typedArrayObtainStyledAttributes.getFloat(13, 1.0f);
        this.f4992d = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        this.f4993e = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        this.mKeyPopupHintLetter = typedArrayObtainStyledAttributes.getString(6);
        this.mKeyPopupHintLetterPadding = typedArrayObtainStyledAttributes.getDimension(7, 0.0f);
        this.mKeyShiftedLetterHintPadding = typedArrayObtainStyledAttributes.getDimension(8, 0.0f);
        this.mKeyTextShadowRadius = typedArrayObtainStyledAttributes.getFloat(9, -1.0f);
        this.mVerticalCorrection = typedArrayObtainStyledAttributes.getDimension(17, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, C1123a.a.Keyboard_Key, i, R.style.KeyboardView);
        this.mDefaultKeyLabelFlags = typedArrayObtainStyledAttributes2.getInt(17, 0);
        this.mKeyVisualAttributes = KeyVisualAttributes.newInstance(typedArrayObtainStyledAttributes2);
        typedArrayObtainStyledAttributes2.recycle();
        this.mPaint.setAntiAlias(true);
        Resources resources = context.getResources();
        this.mPageSwitcherActiveColor = resources.getColor(R.color.page_switcher_active_color);
        this.mPageSwitcherInactiveColor = resources.getColor(R.color.page_switcher_inactive_color);
        this.f4986J = context;
        this.f4987K = PreferenceManager.getDefaultSharedPreferences(this.f4986J);
    }

    public KeyVisualAttributes getKeyVisualAttribute() {
        return this.mKeyVisualAttributes;
    }

    /* JADX INFO: renamed from: a */
    private static void blendAlpha(Paint paint, int i) {
        int color = paint.getColor();
        paint.setARGB((paint.getAlpha() * i) / 255, Color.red(color), Color.green(color), Color.blue(color));
    }

    public void setHardwareAcceleratedDrawingEnabled(boolean z) {
        if (z) {
            setLayerType(2, null);
        }
    }

    public void setKeyboard(Keyboard keyboard) {
        this.mKeyboard = keyboard;
        if (this.mKeyboard.mId != null && C0860aa.m5511b(this.mKeyboard.mId.mLocale)) {
            this.f5010v = 7;
            this.f5011w = 107;
        } else {
            this.f5010v = 6;
            this.f5011w = 106;
        }
        if (getIsCustomSymbolPageEnabled()) {
            this.f5010v++;
        }
        if (getIsPkbCustomSymbolPageEnabled()) {
            this.f5011w++;
        }
        int i = keyboard.mMostCommonKeyHeight - keyboard.f5315k;
        this.f4989a_.updateParams(i, this.mKeyVisualAttributes);
        this.f4989a_.updateParams(i, keyboard.mKeyVisualAttributes);
        m6285e();
        requestLayout();
        for (Key key : this.mKeyboard.getSortedKeys()) {
            if (key.getVisualAttributes() != null) {
                this.f4988L.put(m6275d(key), new KeyVisualAttributes(key.getVisualAttributes()));
            }
        }
    }

    public Keyboard getKeyboard() {
        return this.mKeyboard;
    }

    protected float getVerticalCorrection() {
        return this.mVerticalCorrection;
    }

    /* JADX INFO: renamed from: b */
    protected void updateKeyDrawParams(int i) {
        this.f4989a_.updateParams(i, this.mKeyVisualAttributes);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        Keyboard keyboard = this.mKeyboard;
        if (keyboard == null) {
            super.onMeasure(i, i2);
        } else {
            setMeasuredDimension(keyboard.f5309e + getPaddingLeft() + getPaddingRight(), this.mKeyboard.f5308d + getPaddingTop() + getPaddingBottom());
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (canvas.isHardwareAccelerated()) {
            onDrawKeyboard(canvas);
            return;
        }
        if ((this.mInvalidateAllKeys || !this.mInvalidatedKeys.isEmpty()) || this.mOffscreenBuffer == null) {
            if (m6272a()) {
                this.mInvalidateAllKeys = true;
                this.mOffscreenCanvas.setBitmap(this.mOffscreenBuffer);
            }
            onDrawKeyboard(this.mOffscreenCanvas);
        }
        canvas.drawBitmap(this.mOffscreenBuffer, 0.0f, 0.0f, (Paint) null);
    }

    /* JADX INFO: renamed from: a */
    private boolean m6272a() {
        int width = getWidth();
        int height = getHeight();
        if (width == 0 || height == 0) {
            return false;
        }
        Bitmap bitmap = this.mOffscreenBuffer;
        if (bitmap != null && bitmap.getWidth() == width && this.mOffscreenBuffer.getHeight() == height) {
            return false;
        }
        m6273b();
        this.mOffscreenBuffer = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        return true;
    }

    /* JADX INFO: renamed from: b */
    private void m6273b() {
        this.mOffscreenCanvas.setBitmap(null);
        this.mOffscreenCanvas.setMatrix(null);
        Bitmap bitmap = this.mOffscreenBuffer;
        if (bitmap != null) {
            bitmap.recycle();
            this.mOffscreenBuffer = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private void onDrawKeyboard(Canvas canvas) {
        if (this.mKeyboard == null) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        Paint paint = this.mPaint;
        boolean z = this.mInvalidateAllKeys || this.mInvalidatedKeys.isEmpty();
        boolean zIsHardwareAccelerated = canvas.isHardwareAccelerated();
        if (z || zIsHardwareAccelerated) {
            this.f4979C.set(0, 0, width, height);
        } else {
            this.f4979C.setEmpty();
            for (Key key : this.mInvalidatedKeys) {
                if (this.mKeyboard.hasKey(key)) {
                    int iMo6216ab = key.mo6216ab() + getPaddingLeft();
                    int iMo6217ac = key.mo6217ac() + getPaddingTop();
                    this.f4978B.set(iMo6216ab, iMo6217ac, key.m6204Z() + iMo6216ab, key.m6215aa() + iMo6217ac);
                    this.f4979C.union(this.f4978B);
                }
            }
        }
        if (!zIsHardwareAccelerated) {
            canvas.clipRect(this.f4979C, Region.Op.INTERSECT);
            canvas.drawColor(-16777216, PorterDuff.Mode.CLEAR);
            Drawable background = getBackground();
            if (background != null) {
                background.draw(canvas);
            }
        }
        if (z || zIsHardwareAccelerated) {
            Iterator<Key> it = this.mKeyboard.getSortedKeys().iterator();
            while (it.hasNext()) {
                onDrawKey(it.next(), canvas, paint);
            }
        } else {
            for (Key key2 : this.mInvalidatedKeys) {
                if (this.mKeyboard.hasKey(key2)) {
                    onDrawKey(key2, canvas, paint);
                }
            }
        }
        this.mInvalidatedKeys.clear();
        this.mInvalidateAllKeys = false;
    }

    /* JADX INFO: renamed from: a */
    private void onDrawKey(Key key, Canvas canvas, Paint paint) {
        int iM6218ad = key.m6218ad() + getPaddingLeft();
        int iMo6217ac = key.mo6217ac() + getPaddingTop();
        canvas.translate(iM6218ad, iMo6217ac);
        KeyDrawParams keyDrawParamsMayCloneAndUpdateParams = this.f4989a_.mayCloneAndUpdateParams(this.mKeyboard.mMostCommonKeyHeight - this.mKeyboard.f5315k, this.f4988L.get(m6275d(key)));
        keyDrawParamsMayCloneAndUpdateParams.mAnimAlpha = 255;
        if (key.m6251o()) {
            onDrawKeyBackground(key, canvas, key.m6207a(this.f4999k, this.f5000l, this.f5005q, this.f5004p, this.f5001m, this.f5002n));
        }
        onDrawKeyUnderlay(key, canvas, iM6218ad, iMo6217ac);
        if (m6274c(key)) {
            m6269a(canvas, key);
        } else {
            mo6278a(key, canvas, paint, keyDrawParamsMayCloneAndUpdateParams, false);
        }
        canvas.translate(-iM6218ad, -iMo6217ac);
    }

    /**
     * Not in the original app: hook for drawing between a key's background and its label. The canvas
     * origin is the key's top-left corner, which is at (keyLeft, keyTop) in view coordinates.
     */
    protected void onDrawKeyUnderlay(Key key, Canvas canvas, int keyLeft, int keyTop) {
    }

    /* JADX INFO: renamed from: c */
    private boolean m6274c(Key key) {
        if (key.m6232c() != -15) {
            return false;
        }
        boolean zM5511b = C0860aa.m5511b(this.mKeyboard.mId.mLocale);
        boolean isCustomSymbolPageEnabled = getIsCustomSymbolPageEnabled();
        boolean isPkbCustomSymbolPageEnabled = getIsPkbCustomSymbolPageEnabled();
        if ((this.mKeyboard.mId.mElementId > this.f5010v || this.mKeyboard.mId.mElementId < 5) && (this.mKeyboard.mId.mElementId > this.f5011w || this.mKeyboard.mId.mElementId < 105)) {
            return (!zM5511b && isCustomSymbolPageEnabled && this.mKeyboard.mId.mElementId == this.f5010v + 1) || (isPkbCustomSymbolPageEnabled && this.mKeyboard.mId.mElementId == this.f5011w + 1);
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    private void m6269a(Canvas canvas, Key key) {
        int i;
        int i2 = 0;
        boolean z = this.mKeyboard.mId.mElementId >= 105;
        int i3 = z ? this.mKeyboard.mId.mElementId - 105 : 5;
        if (!z) {
            i = (this.f5010v - 5) + 1;
        } else {
            i = (this.f5011w - 105) + 1;
        }
        int iM6265a = m6265a(z, i3);
        float f = i;
        float fM6215aa = key.m6215aa() / f;
        if (i > 2) {
            fM6215aa = (float) (((double) fM6215aa) * ((((double) i) / 10.0d) + 1.0d));
        }
        f4976x.setTextSize(fM6215aa);
        float fMeasureText = f4976x.measureText("•");
        float fM6215aa2 = (key.m6215aa() - (f * fMeasureText)) / (i + 1);
        while (i2 < i) {
            f4976x.setColor(iM6265a == i2 ? this.mPageSwitcherActiveColor : this.mPageSwitcherInactiveColor);
            int i4 = i2 + 1;
            canvas.drawText("•", key.m6204Z() / 2.0f, (this.mKeyboard.f5315k / 2) + (i4 * fM6215aa2) + (i2 * fMeasureText) + (fM6215aa / 2.0f), f4976x);
            i2 = i4;
        }
    }

    /* JADX INFO: renamed from: a */
    private int m6265a(boolean z, int i) {
        int i2;
        if (z) {
            i2 = this.mKeyboard.mId.mElementId >= i ? this.mKeyboard.mId.mElementId - 105 : this.mKeyboard.mId.mElementId - i;
        } else {
            i2 = this.mKeyboard.mId.mElementId - 5;
        }
        if (z || !getIsCustomSymbolPageEnabled()) {
            return (z && getIsPkbCustomSymbolPageEnabled()) ? m6266a(z, i2, getIsPkbCustomSymbolPageFirst()) : i2;
        }
        return m6266a(z, i2, getIsCustomSymbolPageFirst());
    }

    /* JADX INFO: renamed from: a */
    private int m6266a(boolean z, int i, boolean z2) {
        boolean zM5511b = C0860aa.m5511b(this.mKeyboard.mId.mLocale);
        if (!z2) {
            return ((zM5511b || i != (this.f5010v + 1) + (-5)) && (zM5511b || i != (this.f5011w + 1) + (-105))) ? i : i - 1;
        }
        if ((!zM5511b || ((z || i != this.f5010v - 5) && !(z && i == this.f5011w - 105))) && (zM5511b || !(i == (this.f5010v + 1) - 5 || i == (this.f5011w + 1) - 105))) {
            return i + 1;
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    protected void onDrawKeyBackground(Key key, Canvas canvas, Drawable drawable) {
        int i;
        int i2;
        int i3;
        int i4;
        int iM6219ae = key.m6219ae();
        int iM6215aa = key.m6215aa();
        if (key.m6231b(this.mDefaultKeyLabelFlags) && !key.m6189K()) {
            float intrinsicWidth = drawable.getIntrinsicWidth();
            float intrinsicHeight = drawable.getIntrinsicHeight();
            float fMin = Math.min(iM6219ae / intrinsicWidth, iM6215aa / intrinsicHeight);
            i3 = (int) (intrinsicWidth * fMin);
            i = (int) (intrinsicHeight * fMin);
            i4 = (iM6219ae - i3) / 2;
            i2 = (iM6215aa - i) / 2;
        } else {
            Rect rect = this.mKeyBackgroundPadding;
            i = rect.bottom + iM6215aa + rect.top;
            i2 = -rect.top;
            i3 = iM6219ae;
            i4 = 0;
        }
        Rect bounds = drawable.getBounds();
        if (i3 != bounds.right || i != bounds.bottom) {
            drawable.setBounds(0, 0, i3, i);
        }
        canvas.translate(i4, i2);
        drawable.draw(canvas);
        canvas.translate(-i4, -i2);
    }

    /* JADX INFO: renamed from: a */
    protected void mo6278a(Key key, Canvas canvas, Paint paint, KeyDrawParams keyDrawParams, boolean z) {
        float f;
        float f2;
        int iMin;
        String strM6244h;
        float f3;
        float f4;
        int iM6219ae = key.m6219ae();
        int iM6215aa = key.m6215aa();
        float f5 = iM6219ae;
        float f6 = f5 * 0.5f;
        float f7 = iM6215aa * 0.5f;
        Drawable icon = key.getIcon(this.mKeyboard.mIconsSet, keyDrawParams.mAnimAlpha);
        float f8 = (keyDrawParams.f6253u + 1.0f) * f7;
        String strM6239e = key.m6239e();
        if (z || strM6239e == null) {
            f = f8;
            f2 = f6;
        } else {
            paint.setTypeface(key.m6206a(keyDrawParams));
            paint.setTextSize(key.m6226b(keyDrawParams));
            float fM5650a = TypefaceUtils.m5650a(paint);
            float fM5654b = TypefaceUtils.m5654b(paint);
            f = f8 + (fM5650a / 2.0f);
            if (key.m6180B()) {
                float f9 = f6 + (keyDrawParams.f6252t * fM5654b);
                paint.setTextAlign(Paint.Align.LEFT);
                f2 = f9;
            } else {
                paint.setTextAlign(Paint.Align.CENTER);
                f2 = f6;
            }
            if (key.m6187I()) {
                float fMin = Math.min(1.0f, (0.9f * f5) / TypefaceUtils.getStringWidth(strM6239e, paint));
                if (key.m6188J()) {
                    paint.setTextSize(paint.getTextSize() * fMin);
                } else {
                    paint.setTextScaleX(fMin);
                }
            }
            if (key.m6222ah()) {
                paint.setColor(key.m6233c(keyDrawParams));
                float f10 = this.mKeyTextShadowRadius;
                if (f10 > 0.0f) {
                    paint.setShadowLayer(f10, 0.0f, 0.0f, keyDrawParams.f6244l);
                } else {
                    paint.clearShadowLayer();
                }
            } else {
                paint.setColor(0);
                paint.clearShadowLayer();
            }
            blendAlpha(paint, keyDrawParams.mAnimAlpha);
            canvas.drawText(strM6239e, 0, strM6239e.length(), f2, f, paint);
            paint.clearShadowLayer();
            paint.setTextScaleX(1.0f);
        }
        if (this.mHintsEnabled && (strM6244h = key.m6244h()) != null) {
            paint.setTextSize(key.m6236d(keyDrawParams));
            paint.setColor(key.m6238e(keyDrawParams));
            paint.setTypeface(Typeface.DEFAULT_BOLD);
            blendAlpha(paint, keyDrawParams.mAnimAlpha);
            float fM5650a2 = TypefaceUtils.m5650a(paint);
            float fM5654b2 = TypefaceUtils.m5654b(paint);
            if (key.m6186H()) {
                String[] strArrSplit = strM6244h.split("\n");
                for (int i = 0; i < strArrSplit.length; i++) {
                    String str = strArrSplit[i];
                    float stringWidth = (f5 - this.f4993e) - (TypefaceUtils.getStringWidth(str, paint) / 2.0f);
                    paint.setTextAlign(Paint.Align.CENTER);
                    canvas.drawText(str, 0, str.length(), stringWidth, (fM5650a2 / 2.0f) + (keyDrawParams.f6255w * fM5650a2 * i) + this.f4993e, paint);
                }
            } else {
                if (key.m6185G()) {
                    float f11 = f2 + (keyDrawParams.f6254v * fM5654b2);
                    if (!key.m6213a(this.mDefaultKeyLabelFlags)) {
                        f = f7 + (fM5650a2 / 2.0f);
                    }
                    paint.setTextAlign(Paint.Align.LEFT);
                    f3 = f;
                    f4 = f11;
                } else if (key.m6184F()) {
                    float f12 = (f5 - this.mKeyShiftedLetterHintPadding) - (fM5654b2 / 2.0f);
                    paint.getFontMetrics(this.mFontMetrics);
                    f3 = -this.mFontMetrics.top;
                    paint.setTextAlign(Paint.Align.CENTER);
                    f4 = f12;
                } else {
                    float fMax = (f5 - this.f4992d) - (Math.max(TypefaceUtils.m5656c(paint), TypefaceUtils.getStringWidth(strM6244h, paint)) / 2.0f);
                    f3 = -paint.ascent();
                    paint.setTextAlign(Paint.Align.CENTER);
                    f4 = fMax;
                }
                canvas.drawText(strM6244h, 0, strM6244h.length(), f4, f3 + (keyDrawParams.f6251s * fM5650a2), paint);
            }
        }
        if (strM6239e == null && icon != null) {
            if (key.m6232c() == 32 && (icon instanceof NinePatchDrawable)) {
                iMin = (int) (f5 * this.mSpacebarIconWidthRatio);
            } else {
                iMin = Math.min(icon.getIntrinsicWidth(), iM6219ae);
            }
            int intrinsicHeight = icon.getIntrinsicHeight();
            int i2 = key.m6179A() ? iM6215aa - intrinsicHeight : (iM6215aa - intrinsicHeight) / 2;
            int i3 = (iM6219ae - iMin) / 2;
            if (!z) {
                drawIcon(canvas, icon, i3, i2, iMin, intrinsicHeight);
            }
        }
        if (key.m6181C()) {
            m6277a(key, canvas, paint, keyDrawParams);
        }
        if (!key.m6183E() || key.getMoreKeys() == null) {
            return;
        }
        m6283b(key, canvas, paint, keyDrawParams);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.getExtras().putBoolean("bbry.inputmethod.HintsEnabled", this.mHintsEnabled);
        accessibilityNodeInfo.getExtras().putBoolean("bbry.inputmethod.MappedMode", this.mMappedMode);
    }

    /* JADX INFO: renamed from: a */
    protected void m6280a(Key key, String str, Drawable drawable, EnumC0963c enumC0963c, Canvas canvas, Paint paint, KeyDrawParams keyDrawParams) {
        float fWidth;
        float fHeight;
        if (str == null && drawable == null) {
            throw new IllegalArgumentException("Both label and icon null. At least one must be non-null");
        }
        if (enumC0963c != EnumC0963c.HIDDEN) {
            int iM6219ae = key.m6219ae();
            int iM6215aa = key.m6215aa();
            Rect rect = new Rect();
            boolean z = !TextUtils.isEmpty(str);
            boolean z2 = drawable != null;
            paint.setColor(keyDrawParams.f6247o);
            if (z) {
                paint.setTypeface(keyDrawParams.mTypeface);
                paint.setTextSize(keyDrawParams.f6237e);
                paint.setTextAlign(Paint.Align.LEFT);
                paint.getTextBounds(str, 0, str.length(), rect);
            } else if (z2) {
                rect.set(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            }
            switch (enumC0963c) {
                case TOP_LEFT_CORNER:
                case BOTTOM_LEFT_CORNER:
                    fWidth = this.f4992d;
                    break;
                case TOP_RIGHT_CORNER:
                case BOTTOM_RIGHT_CORNER:
                    fWidth = (iM6219ae - this.f4992d) - rect.width();
                    break;
                default:
                    fWidth = 0.0f;
                    break;
            }
            switch (enumC0963c) {
                case TOP_LEFT_CORNER:
                case TOP_RIGHT_CORNER:
                    fHeight = this.mKeyPopupHintLetterPadding + (z ? rect.height() : 0);
                    break;
                case BOTTOM_LEFT_CORNER:
                case BOTTOM_RIGHT_CORNER:
                    fHeight = (iM6215aa - this.mKeyPopupHintLetterPadding) - (z2 ? rect.height() : 0);
                    break;
                default:
                    fHeight = 0.0f;
                    break;
            }
            canvas.translate(fWidth, fHeight);
            if (z) {
                paint.setColor(keyDrawParams.f6247o);
                canvas.drawText(str, 0.0f, 0.0f, paint);
            } else if (z2) {
                drawable.setColorFilter(keyDrawParams.f6247o, PorterDuff.Mode.SRC_IN);
                drawable.setBounds(rect);
                drawable.draw(canvas);
            }
            canvas.translate(-fWidth, -fHeight);
        }
    }

    /* JADX INFO: renamed from: a */
    private static final float INCOGNITO_HINT_SIZE_DP = 13.0f;
    private final IncognitoMark mIncognitoHint = new IncognitoMark();

    protected void m6277a(Key key, Canvas canvas, Paint paint, KeyDrawParams keyDrawParams) {
        if (key.m6182D() == EnumC0963c.HIDDEN) {
            // Not in the original app: the incognito toggle (long press on the voice key) has no icon
            // in the icon set. Its hint is a small hat-and-glasses mark drawn where the keyboard key
            // has its gear: top right corner, in the hint colour.
            if (key.m6235d() == com.blackberry.inputmethod.core.IncognitoMode.CODE_TOGGLE) {
                float size = INCOGNITO_HINT_SIZE_DP * getResources().getDisplayMetrics().density;
                this.mIncognitoHint.layout((key.m6219ae() - this.f4992d) - size, this.mKeyPopupHintLetterPadding, size, 9.0f);
                // The gear image is itself partly transparent; the same hint colour is toned down here
                // so that the two hints look alike.
                int color = keyDrawParams.f6247o;
                this.mIncognitoHint.draw(canvas, (color & 0x00ffffff) | (((color >>> 24) * 7 / 10) << 24));
            }
            return;
        }
        m6280a(key, key.m6241f(), key.m6208a(this.mKeyboard.mIconsSet), key.m6182D(), canvas, paint, keyDrawParams);
    }

    /* JADX INFO: renamed from: b */
    protected void m6283b(Key key, Canvas canvas, Paint paint, KeyDrawParams keyDrawParams) {
        if (TextUtils.isEmpty(this.mKeyPopupHintLetter)) {
            return;
        }
        m6280a(key, this.mKeyPopupHintLetter, null, EnumC0963c.BOTTOM_RIGHT_CORNER, canvas, paint, keyDrawParams);
    }

    /* JADX INFO: renamed from: a */
    protected static void drawIcon(Canvas canvas, Drawable drawable, int i, int i2, int i3, int i4) {
        canvas.translate(i, i2);
        drawable.setBounds(0, 0, i3, i4);
        drawable.draw(canvas);
        canvas.translate(-i, -i2);
    }

    /* JADX INFO: renamed from: d */
    public boolean m6284d() {
        return this.mMappedMode;
    }

    /* JADX INFO: renamed from: a */
    public Paint newLabelPaint(Key key) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        if (key == null) {
            paint.setTypeface(this.f4989a_.mTypeface);
            paint.setTextSize(this.f4989a_.f6235c);
        } else {
            paint.setColor(key.m6233c(this.f4989a_));
            paint.setTypeface(key.m6206a(this.f4989a_));
            paint.setTextSize(key.m6226b(this.f4989a_));
        }
        return paint;
    }

    /* JADX INFO: renamed from: e */
    public void m6285e() {
        this.mInvalidatedKeys.clear();
        this.mInvalidateAllKeys = true;
        invalidate();
    }

    /* JADX INFO: renamed from: b */
    public void invalidateKey(Key key) {
        if (this.mInvalidateAllKeys || key == null) {
            return;
        }
        this.mInvalidatedKeys.add(key);
        int iMo6216ab = key.mo6216ab() + getPaddingLeft();
        int iMo6217ac = key.mo6217ac() + getPaddingTop();
        invalidate(iMo6216ab, iMo6217ac, key.m6204Z() + iMo6216ab, key.m6215aa() + iMo6217ac);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m6273b();
    }

    protected boolean getIsCustomSymbolPageEnabled() {
        return this.f4987K.getBoolean("enable_symbol_customization_vkb", false);
    }

    protected boolean getIsPkbCustomSymbolPageEnabled() {
        return this.f4987K.getBoolean("enable_symbol_customization_pkb", false);
    }

    protected boolean getIsCustomSymbolPageFirst() {
        return this.f4987K.getBoolean("vkb_custom_page_first", false);
    }

    protected boolean getIsPkbCustomSymbolPageFirst() {
        return this.f4987K.getBoolean("pkb_custom_page_first", false);
    }

    /* JADX INFO: renamed from: f */
    public void mo6286f() {
        m6273b();
    }

    public void setHintsEnabled(boolean z) {
        this.mHintsEnabled = z;
    }

    public void setMappedMode(boolean z) {
        this.mMappedMode = z;
    }

    /* JADX INFO: renamed from: d */
    private String m6275d(Key key) {
        return key.m6232c() == -4 ? key.m6198T() : Character.toString((char) key.m6232c());
    }
}
