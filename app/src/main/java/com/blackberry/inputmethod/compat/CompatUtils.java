package com.blackberry.inputmethod.compat;

import android.text.TextUtils;
import android.util.Log;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.blackberry.inputmethod.compat.d */
/* JADX INFO: loaded from: classes.dex */
public final class CompatUtils {

    /* JADX INFO: renamed from: a */
    private static final String f3156a = "d";

    private CompatUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static Class<?> getClass(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Method getMethod(Class<?> cls, String str, Class<?>... clsArr) {
        if (cls == null || TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException | SecurityException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Field getField(Class<?> cls, String str) {
        if (cls == null || TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return cls.getField(str);
        } catch (NoSuchFieldException | SecurityException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Constructor<?> getConstructor(Class<?> cls, Class<?>... clsArr) {
        if (cls == null || clsArr == null) {
            return null;
        }
        try {
            return cls.getConstructor(clsArr);
        } catch (NoSuchMethodException | SecurityException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object newInstance(Constructor<?> constructor, Object... objArr) {
        if (constructor == null) {
            return null;
        }
        try {
            return constructor.newInstance(objArr);
        } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | InvocationTargetException e) {
            Log.e(f3156a, "Exception in newInstance", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object invoke(Object obj, Object obj2, Method method, Object... objArr) {
        if (method == null) {
            return obj2;
        }
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            Log.e(f3156a, "Exception in invoke", e);
            return obj2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object getFieldValue(Object obj, Object obj2, Field field) {
        if (field == null) {
            return obj2;
        }
        try {
            return field.get(obj);
        } catch (IllegalAccessException | IllegalArgumentException e) {
            Log.e(f3156a, "Exception in getFieldValue", e);
            return obj2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static ClassWrapper getClassWrapper(String str) {
        return new ClassWrapper(getClass(str));
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.compat.d$a */
    public static final class ClassWrapper {

        /* JADX INFO: renamed from: a */
        private final Class<?> f3157a;

        public ClassWrapper(Class<?> cls) {
            this.f3157a = cls;
        }

        /* JADX INFO: renamed from: a */
        public boolean exists() {
            return this.f3157a != null;
        }

        /* JADX INFO: renamed from: a */
        public <T> ToObjectMethodWrapper<T> getMethod(String str, T t, Class<?>... clsArr) {
            return new ToObjectMethodWrapper<>(CompatUtils.getMethod(this.f3157a, str, clsArr), t);
        }

        /* JADX INFO: renamed from: a */
        public ToIntMethodWrapper getPrimitiveMethod(String str, int i, Class<?>... clsArr) {
            return new ToIntMethodWrapper(CompatUtils.getMethod(this.f3157a, str, clsArr), i);
        }

        /* JADX INFO: renamed from: a */
        public ToFloatMethodWrapper getPrimitiveMethod(String str, float f, Class<?>... clsArr) {
            return new ToFloatMethodWrapper(CompatUtils.getMethod(this.f3157a, str, clsArr), f);
        }

        /* JADX INFO: renamed from: a */
        public ToBooleanMethodWrapper getPrimitiveMethod(String str, boolean z, Class<?>... clsArr) {
            return new ToBooleanMethodWrapper(CompatUtils.getMethod(this.f3157a, str, clsArr), z);
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.compat.d$e */
    public static final class ToObjectMethodWrapper<T> {

        /* JADX INFO: renamed from: a */
        private final Method mMethod;

        /* JADX INFO: renamed from: b */
        private final T mDefaultValue;

        public ToObjectMethodWrapper(Method method, T t) {
            this.mMethod = method;
            this.mDefaultValue = t;
        }

        /* JADX INFO: renamed from: a */
        public T invoke(Object obj, Object... objArr) {
            return (T) CompatUtils.invoke(obj, this.mDefaultValue, this.mMethod, objArr);
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.compat.d$d */
    public static final class ToIntMethodWrapper {

        /* JADX INFO: renamed from: a */
        private final Method mMethod;

        /* JADX INFO: renamed from: b */
        private final int mDefaultValue;

        public ToIntMethodWrapper(Method method, int i) {
            this.mMethod = method;
            this.mDefaultValue = i;
        }

        /* JADX INFO: renamed from: a */
        public int invoke(Object obj, Object... objArr) {
            return ((Integer) CompatUtils.invoke(obj, Integer.valueOf(this.mDefaultValue), this.mMethod, objArr)).intValue();
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.compat.d$c */
    public static final class ToFloatMethodWrapper {

        /* JADX INFO: renamed from: a */
        private final Method mMethod;

        /* JADX INFO: renamed from: b */
        private final float mDefaultValue;

        public ToFloatMethodWrapper(Method method, float f) {
            this.mMethod = method;
            this.mDefaultValue = f;
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.compat.d$b */
    public static final class ToBooleanMethodWrapper {

        /* JADX INFO: renamed from: a */
        private final Method mMethod;

        /* JADX INFO: renamed from: b */
        private final boolean mDefaultValue;

        public ToBooleanMethodWrapper(Method method, boolean z) {
            this.mMethod = method;
            this.mDefaultValue = z;
        }

        /* JADX INFO: renamed from: a */
        public boolean invoke(Object obj, Object... objArr) {
            return ((Boolean) CompatUtils.invoke(obj, Boolean.valueOf(this.mDefaultValue), this.mMethod, objArr)).booleanValue();
        }
    }
}
