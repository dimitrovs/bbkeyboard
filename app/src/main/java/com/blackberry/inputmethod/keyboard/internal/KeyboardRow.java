package com.blackberry.inputmethod.keyboard.internal;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Xml;
import com.blackberry.inputmethod.core.utils.ResourceUtils;
import com.blackberry.keyboard.C1123a;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.aj */
/* JADX INFO: loaded from: classes.dex */
public final class KeyboardRow {

    /* JADX INFO: renamed from: a */
    private final KeyboardParams mParams;

    /* JADX INFO: renamed from: b */
    private final int mRowHeight;

    /* JADX INFO: renamed from: c */
    private final ArrayDeque<a> mRowAttributesStack = new ArrayDeque<>();

    /* JADX INFO: renamed from: d */
    private final int mCurrentY;

    /* JADX INFO: renamed from: e */
    private float mCurrentX;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.aj$a */
    private static class a {

        /* JADX INFO: renamed from: a */
        public final float f5934a;

        /* JADX INFO: renamed from: b */
        public final float f5935b;

        /* JADX INFO: renamed from: c */
        public final int f5936c;

        /* JADX INFO: renamed from: d */
        public final int f5937d;

        public a(TypedArray typedArray, float f, float f2, int i) {
            this.f5934a = typedArray.getFraction(37, i, i, f);
            this.f5935b = typedArray.getFraction(44, i, i, f2);
            this.f5936c = typedArray.getInt(17, 0);
            this.f5937d = typedArray.getInt(2, 1);
        }

        public a(TypedArray typedArray, a aVar, int i) {
            this.f5934a = typedArray.getFraction(37, i, i, aVar.f5934a);
            this.f5935b = typedArray.getFraction(44, i, i, aVar.f5935b);
            this.f5936c = typedArray.getInt(17, 0) | aVar.f5936c;
            this.f5937d = typedArray.getInt(2, aVar.f5937d);
        }
    }

    public KeyboardRow(Resources resources, KeyboardParams keyboardParams, XmlPullParser xmlPullParser, int i) {
        this.mParams = keyboardParams;
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), C1123a.a.Keyboard);
        this.mRowHeight = (int) ResourceUtils.getDimensionOrFraction(typedArrayObtainAttributes, 72, keyboardParams.mBaseHeight, keyboardParams.f5919u);
        typedArrayObtainAttributes.recycle();
        TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), C1123a.a.Keyboard_Key);
        this.mRowAttributesStack.push(new a(typedArrayObtainAttributes2, keyboardParams.f5920v, keyboardParams.f5921w, keyboardParams.mBaseWidth));
        typedArrayObtainAttributes2.recycle();
        this.mCurrentY = i;
        this.mCurrentX = 0.0f;
    }

    /* JADX INFO: renamed from: a */
    public int getRowHeight() {
        return this.mRowHeight;
    }

    /* JADX INFO: renamed from: a */
    public void pushRowAttributes(TypedArray typedArray) {
        this.mRowAttributesStack.push(new a(typedArray, this.mRowAttributesStack.peek(), this.mParams.mBaseWidth));
    }

    /* JADX INFO: renamed from: b */
    public void popRowAttributes() {
        this.mRowAttributesStack.pop();
    }

    /* JADX INFO: renamed from: c */
    public float m7184c() {
        return this.mRowAttributesStack.peek().f5934a;
    }

    /* JADX INFO: renamed from: d */
    public float m7185d() {
        return this.mRowAttributesStack.peek().f5935b;
    }

    /* JADX INFO: renamed from: e */
    public int m7186e() {
        return this.mRowAttributesStack.peek().f5936c;
    }

    /* JADX INFO: renamed from: f */
    public int m7187f() {
        return this.mRowAttributesStack.peek().f5937d;
    }

    /* JADX INFO: renamed from: a */
    public void setCurrentX(float f) {
        this.mCurrentX = f;
    }

    /* JADX INFO: renamed from: b */
    public void m7183b(float f) {
        this.mCurrentX += f;
    }

    /* JADX INFO: renamed from: g */
    public int getCurrentY() {
        return this.mCurrentY;
    }

    /* JADX INFO: renamed from: b */
    public float getKeyX(TypedArray typedArray) {
        if (typedArray == null || !typedArray.hasValue(38)) {
            return this.mCurrentX;
        }
        float fraction = typedArray.getFraction(38, this.mParams.mBaseWidth, this.mParams.mBaseWidth, 0.0f);
        if (fraction >= 0.0f) {
            return fraction + this.mParams.mLeftPadding;
        }
        return Math.max(fraction + (this.mParams.mOccupiedWidth - this.mParams.mRightPadding), this.mCurrentX);
    }

    /* JADX INFO: renamed from: a */
    public float m7176a(TypedArray typedArray, float f) {
        if (typedArray == null) {
            return m7184c();
        }
        if (ResourceUtils.getEnumValue(typedArray, 37, 0) == -1) {
            return (this.mParams.mOccupiedWidth - this.mParams.mRightPadding) - f;
        }
        return typedArray.getFraction(37, this.mParams.mBaseWidth, this.mParams.mBaseWidth, m7184c());
    }

    /* JADX INFO: renamed from: b */
    public float m7181b(TypedArray typedArray, float f) {
        if (typedArray == null) {
            return m7184c();
        }
        float fraction = typedArray.getFraction(44, this.mParams.mBaseWidth, this.mParams.mBaseWidth, m7185d());
        return fraction < 0.0f ? m7176a(typedArray, f) : fraction;
    }
}
