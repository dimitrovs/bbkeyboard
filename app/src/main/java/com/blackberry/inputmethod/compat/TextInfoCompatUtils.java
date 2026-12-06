package com.blackberry.inputmethod.compat;

import android.view.textservice.TextInfo;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@UsedForTesting
public final class TextInfoCompatUtils {

    /* JADX INFO: renamed from: a */
    private static final Method TEXT_INFO_GET_CHAR_SEQUENCE = CompatUtils.getMethod((Class<?>) TextInfo.class, "getCharSequence", (Class<?>[]) new Class[0]);

    /* JADX INFO: renamed from: b */
    private static final Constructor<?> TEXT_INFO_CONSTRUCTOR_FOR_CHAR_SEQUENCE = CompatUtils.getConstructor((Class<?>) TextInfo.class, (Class<?>[]) new Class[]{CharSequence.class, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});

    @UsedForTesting
    public static boolean isCharSequenceSupported() {
        return (TEXT_INFO_GET_CHAR_SEQUENCE == null || TEXT_INFO_CONSTRUCTOR_FOR_CHAR_SEQUENCE == null) ? false : true;
    }

    @UsedForTesting
    public static TextInfo newInstance(CharSequence charSequence, int i, int i2, int i3, int i4) {
        Constructor<?> constructor = TEXT_INFO_CONSTRUCTOR_FOR_CHAR_SEQUENCE;
        if (constructor != null) {
            return (TextInfo) CompatUtils.newInstance(constructor, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        }
        return new TextInfo(charSequence.subSequence(i, i2).toString(), i3, i4);
    }

    @UsedForTesting
    public static CharSequence getCharSequenceOrString(TextInfo textInfo) {
        return (CharSequence) CompatUtils.invoke(textInfo, textInfo == null ? null : textInfo.getText(), TEXT_INFO_GET_CHAR_SEQUENCE, new Object[0]);
    }
}
