package com.blackberry.inputmethod.keyboard.internal;

import android.content.res.TypedArray;
import android.util.SparseArray;
import com.blackberry.inputmethod.core.utils.XmlParseUtils;
import java.util.Arrays;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.aa */
/* JADX INFO: loaded from: classes.dex */
public final class C1018aa {

    /* JADX INFO: renamed from: a */
    private static final String f5832a = "aa";

    /* JADX INFO: renamed from: b */
    private final HashMap<String, KeyStyle> f5833b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    private final KeyboardTextsSet f5834c;

    /* JADX INFO: renamed from: d */
    private final KeyStyle f5835d;

    public C1018aa(KeyboardTextsSet keyboardTextsSet) {
        this.f5834c = keyboardTextsSet;
        this.f5835d = new b(keyboardTextsSet);
        this.f5833b.put("<empty>", this.f5835d);
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.aa$b */
    private static final class b extends KeyStyle {
        b(KeyboardTextsSet keyboardTextsSet) {
            super(keyboardTextsSet);
        }

        @Override // com.blackberry.inputmethod.keyboard.internal.KeyStyle
        /* JADX INFO: renamed from: a */
        public String[] mo7099a(TypedArray typedArray, int i, boolean z) {
            return m7464b(typedArray, i, z);
        }

        @Override // com.blackberry.inputmethod.keyboard.internal.KeyStyle
        /* JADX INFO: renamed from: b */
        public String mo7100b(TypedArray typedArray, int i) {
            return m7465d(typedArray, i);
        }

        @Override // com.blackberry.inputmethod.keyboard.internal.KeyStyle
        /* JADX INFO: renamed from: a */
        public int getInt(TypedArray typedArray, int i, int i2) {
            return typedArray.getInt(i, i2);
        }

        @Override // com.blackberry.inputmethod.keyboard.internal.KeyStyle
        /* JADX INFO: renamed from: c */
        public int getFlags(TypedArray typedArray, int i) {
            return typedArray.getInt(i, 0);
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.aa$a */
    private static final class a extends KeyStyle {

        /* JADX INFO: renamed from: a */
        private final HashMap<String, KeyStyle> f5836a;

        /* JADX INFO: renamed from: b */
        private final String f5837b;

        /* JADX INFO: renamed from: c */
        private final SparseArray<Object> f5838c;

        public a(String str, KeyboardTextsSet keyboardTextsSet, HashMap<String, KeyStyle> map) {
            super(keyboardTextsSet);
            this.f5838c = new SparseArray<>();
            this.f5837b = str;
            this.f5836a = map;
        }

        @Override // com.blackberry.inputmethod.keyboard.internal.KeyStyle
        /* JADX INFO: renamed from: a */
        public String[] mo7099a(TypedArray typedArray, int i, boolean z) {
            if (typedArray.hasValue(i)) {
                return m7464b(typedArray, i, z);
            }
            Object obj = this.f5838c.get(i);
            if (obj != null) {
                String[] strArr = (String[]) obj;
                return (String[]) Arrays.copyOf(strArr, strArr.length);
            }
            return this.f5836a.get(this.f5837b).mo7099a(typedArray, i, z);
        }

        @Override // com.blackberry.inputmethod.keyboard.internal.KeyStyle
        /* JADX INFO: renamed from: b */
        public String mo7100b(TypedArray typedArray, int i) {
            if (typedArray.hasValue(i)) {
                return m7465d(typedArray, i);
            }
            Object obj = this.f5838c.get(i);
            if (obj != null) {
                return (String) obj;
            }
            return this.f5836a.get(this.f5837b).mo7100b(typedArray, i);
        }

        @Override // com.blackberry.inputmethod.keyboard.internal.KeyStyle
        /* JADX INFO: renamed from: a */
        public int getInt(TypedArray typedArray, int i, int i2) {
            if (typedArray.hasValue(i)) {
                return typedArray.getInt(i, i2);
            }
            Object obj = this.f5838c.get(i);
            if (obj != null) {
                return ((Integer) obj).intValue();
            }
            return this.f5836a.get(this.f5837b).getInt(typedArray, i, i2);
        }

        @Override // com.blackberry.inputmethod.keyboard.internal.KeyStyle
        /* JADX INFO: renamed from: c */
        public int getFlags(TypedArray typedArray, int i) {
            int flags = this.f5836a.get(this.f5837b).getFlags(typedArray, i);
            Integer num = (Integer) this.f5838c.get(i);
            return typedArray.getInt(i, 0) | (num != null ? num.intValue() : 0) | flags;
        }

        /* JADX INFO: renamed from: a */
        public void m7098a(TypedArray typedArray) {
            m7093e(typedArray, 1);
            m7093e(typedArray, 31);
            m7093e(typedArray, 7);
            m7096h(typedArray, 40);
            m7096h(typedArray, 0);
            m7095g(typedArray, 17);
            m7093e(typedArray, 15);
            m7093e(typedArray, 14);
            m7094f(typedArray, 39);
            m7094f(typedArray, 2);
            m7095g(typedArray, 4);
        }

        /* JADX INFO: renamed from: e */
        private void m7093e(TypedArray typedArray, int i) {
            if (typedArray.hasValue(i)) {
                this.f5838c.put(i, m7465d(typedArray, i));
            }
        }

        /* JADX INFO: renamed from: f */
        private void m7094f(TypedArray typedArray, int i) {
            if (typedArray.hasValue(i)) {
                this.f5838c.put(i, Integer.valueOf(typedArray.getInt(i, 0)));
            }
        }

        /* JADX INFO: renamed from: g */
        private void m7095g(TypedArray typedArray, int i) {
            if (typedArray.hasValue(i)) {
                Integer num = (Integer) this.f5838c.get(i);
                this.f5838c.put(i, Integer.valueOf(typedArray.getInt(i, 0) | (num != null ? num.intValue() : 0)));
            }
        }

        /* JADX INFO: renamed from: h */
        private void m7096h(TypedArray typedArray, int i) {
            if (typedArray.hasValue(i)) {
                this.f5838c.put(i, m7464b(typedArray, i, false));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m7092a(TypedArray typedArray, TypedArray typedArray2, XmlPullParser xmlPullParser) throws XmlParseUtils.e {
        String string = typedArray.getString(1);
        String string2 = "<empty>";
        if (typedArray.hasValue(0)) {
            string2 = typedArray.getString(0);
            if (!this.f5833b.containsKey(string2)) {
                throw new XmlParseUtils.e("Unknown parentStyle " + string2, xmlPullParser);
            }
        }
        a aVar = new a(string2, this.f5834c, this.f5833b);
        aVar.m7098a(typedArray2);
        this.f5833b.put(string, aVar);
    }

    /* JADX INFO: renamed from: a */
    public KeyStyle m7091a(TypedArray typedArray, XmlPullParser xmlPullParser) throws XmlParseUtils.e {
        if (!typedArray.hasValue(32)) {
            return m7090a();
        }
        String string = typedArray.getString(32);
        if (!this.f5833b.containsKey(string)) {
            throw new XmlParseUtils.e("Unknown key style: " + string, xmlPullParser);
        }
        return this.f5833b.get(string);
    }

    /* JADX INFO: renamed from: a */
    public KeyStyle m7090a() {
        return this.f5835d;
    }
}
