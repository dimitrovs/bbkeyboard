package com.blackberry.inputmethod.keyboard.internal;

import android.content.res.Resources;
import android.view.KeyCharacterMap;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.utils.C0863ad;
import com.blackberry.inputmethod.core.utils.StringUtils;
import java.util.HashMap;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.ai */
/* JADX INFO: loaded from: classes.dex */
public class C1026ai {

    /* JADX INFO: renamed from: a */
    private final HashMap<String, String[]> f5925a = new HashMap<>();

    /* JADX INFO: renamed from: b */
    private HashMap<String, String[]> mMultiTapHash;

    /* JADX INFO: renamed from: c */
    private HashMap<String, String[]> f5927c;

    /* JADX INFO: renamed from: d */
    private Locale f5928d;

    public C1026ai(Resources resources, KeyboardParams keyboardParams, XmlPullParser xmlPullParser) {
        this.f5928d = keyboardParams.mId.mLocale;
    }

    /* JADX INFO: renamed from: a */
    public void m7172a(C1036as c1036as) {
        String[] strArr;
        String str = c1036as.f6087a;
        String[] strArr2 = c1036as.f6088b;
        if (strArr2 != null) {
            this.f5925a.put(str, strArr2);
            String upperCase = str.toUpperCase(this.f5928d);
            if (!upperCase.equals(str)) {
                int length = strArr2.length;
                String[] strArr3 = new String[length];
                int i = 0;
                for (String str2 : strArr2) {
                    strArr3[i] = StringUtils.m5466a(str2, true, this.f5928d, true);
                    if (!strArr3[i].equals(upperCase)) {
                        i++;
                    }
                }
                if (i != length) {
                    strArr = new String[i];
                    System.arraycopy(strArr3, 0, strArr, 0, i);
                } else {
                    strArr = strArr3;
                }
                this.f5925a.put(upperCase, strArr);
            }
        }
        String[] strArr4 = c1036as.f6089c;
        if (strArr4 != null) {
            if (this.mMultiTapHash == null) {
                this.mMultiTapHash = new HashMap<>();
            }
            this.mMultiTapHash.put(str, strArr4);
            String upperCase2 = str.toUpperCase(this.f5928d);
            if (!upperCase2.equals(str)) {
                int length2 = strArr4.length;
                String[] strArr5 = new String[length2];
                for (int i2 = 0; i2 < length2; i2++) {
                    strArr5[i2] = strArr4[i2].toUpperCase(this.f5928d);
                }
                this.mMultiTapHash.put(upperCase2, strArr5);
            }
        }
        String[] strArr6 = c1036as.f6090d == null ? c1036as.f6089c : c1036as.f6090d;
        if (strArr6 != null) {
            if (this.f5927c == null) {
                this.f5927c = new HashMap<>();
            }
            this.f5927c.put(str, strArr6);
            String upperCase3 = str.toUpperCase(this.f5928d);
            if (upperCase3.equals(str)) {
                return;
            }
            int length3 = strArr6.length;
            String[] strArr7 = new String[length3];
            for (int i3 = 0; i3 < length3; i3++) {
                strArr7[i3] = strArr6[i3].toUpperCase(this.f5928d);
            }
            this.f5927c.put(upperCase3, strArr7);
        }
    }

    /* JADX INFO: renamed from: a */
    public String[] m7173a(String str) {
        int i;
        String[] strArr = this.f5925a.get(str);
        KeyCharacterMap keyCharacterMapM5553h = C0863ad.m5553h();
        String str2 = Settings.getInstance().getCurrent().f4051N;
        if (!str2.isEmpty()) {
            int i2 = 0;
            if (Character.getType(str.charAt(0)) == 26 && strArr != null && strArr.length > 0 && (!strArr[0].equals(String.valueOf((char) keyCharacterMapM5553h.get(11, 0))) || str.equals(str2))) {
                String[] strArr2 = null;
                int length = strArr.length;
                if (StringUtils.containsInArray(str2, strArr)) {
                    length--;
                }
                if (StringUtils.containsInArray(str, strArr) || str2.equals(str)) {
                    i = 0;
                } else {
                    length++;
                    strArr2 = new String[length];
                    strArr2[0] = str;
                    i = 1;
                }
                if (strArr2 == null) {
                    strArr2 = new String[length];
                }
                while (i2 < strArr.length) {
                    if (!strArr[i2].equals(str2)) {
                        strArr2[i] = strArr[i2];
                    } else {
                        int i3 = i2 + 1;
                        if (i3 < strArr.length) {
                            strArr2[i] = strArr[i3];
                            i2 = i3;
                        }
                    }
                    i2++;
                    i++;
                }
                this.f5925a.put(str, strArr2);
                return strArr2;
            }
        }
        return strArr;
    }

    /* JADX INFO: renamed from: b */
    public String[] m7174b(String str) {
        return m7173a(str);
    }

    /* JADX INFO: renamed from: c */
    public String[] m7175c(String str) {
        HashMap<String, String[]> map = this.mMultiTapHash;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    @UsedForTesting
    public HashMap<String, String[]> getMultiTapHash() {
        return this.mMultiTapHash;
    }
}
