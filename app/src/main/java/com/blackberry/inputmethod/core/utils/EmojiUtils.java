package com.blackberry.inputmethod.core.utils;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.Log;
import com.google.common.base.Strings;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.o */
/* JADX INFO: loaded from: classes.dex */
public final class EmojiUtils {

    /* JADX INFO: renamed from: a */
    private static final Pattern f4561a = Pattern.compile("/::\\)|/::~|/::B|/::\\||/:8-\\)|/::<|/::\\$|/::X|/::Z|/::'\\(|/::-\\||/::@|/::P|/::D|/::O|/::\\(|/::\\+|/:--b|/::Q|/::T|/:,@P|/:,@-D|/::d|/:,@o|/::g|/:\\|-\\)|/::!|/::L|/::>|/::,@|/:,@f|/::-S|/:\\?|/:,@x|/:,@@|/:,@|/::8|/:,@!|/:!!!|/:xx|\\[Bye\\]|/:wipe|/:dig|/:handclap|/:&-\\(|/:B-\\)|/:<@|/:@>|/::-O|/:>-\\||/:P-\\(|/::'\\||/:X-\\)|/::\\*|/:@x|/:8\\*|/:pd|/:<W>|/:beer|/:basketb|/:oo|/:coffee|/:eat|/:pig|/:rose|/:fade|/:showlove|/:heart|/:break|/:cake|/:li|/:bome|/:kn|/:footb|/:ladybug|/:shit|/:moon|/:sun|/:gift|/:hug|/:strong|/:weak|/:share|/:v|/:@\\)|/:jj|/:@@|/:bad|/:lvu|/:no|/:ok|/:love|/:<L>|/:jump|/:shake|/:<O>|/:circle|/:kotow|/:turn|/:skip|/:oY|/:#-0|/:hiphot|/:kiss|/:<&|/:&>|\\[Salute\\]|\ue415|\ue40c|\ue412|\ue409|\ue40d|\ue107|\ue403|\ue40e|\\[Yeah!\\]|\\[Facepalm\\]|\\[Hey\\]|\\[Smirk\\]|\\[Smart\\]|\\[Concerned\\]|\ue11b|\ue41d|\ue14c|\ue00d|\ue427|\ue51f|\ue30c|\ue312|\ue112|\\[Packet\\]|\\[Candle\\]");

    /* JADX INFO: renamed from: a */
    public static boolean m5741a(String str) {
        if (!Strings.isNullOrEmpty(str) && str.length() <= 2) {
            return EmojiJavaCaller.isEmojiCodePoint(str);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m5740a(int i) {
        if (i < 0) {
            return false;
        }
        return EmojiJavaCaller.isEmojiCodePoint(new String(Character.toChars(i)));
    }

    /* JADX INFO: renamed from: a */
    public static int m5738a(CharSequence charSequence, int i) {
        if (charSequence == null) {
            throw new NullPointerException();
        }
        int iM5747d = m5747d(charSequence, i);
        if (iM5747d != 0) {
            return iM5747d;
        }
        int iM5739a = m5739a(true, charSequence, i);
        if (iM5739a != 0) {
            return iM5739a;
        }
        String string = charSequence.toString();
        String strSubstring = "";
        String str = "";
        Integer numM5701b = EmojiJavaCaller.getLongestString();
        int length = string.length() - 1;
        if (numM5701b == null) {
            Log.w("EmojiUtils", "Emoji Table is not populated");
            return 1;
        }
        while (strSubstring.length() < numM5701b.intValue() && length >= 0) {
            strSubstring = string.substring(length, string.length());
            length--;
            if (EmojiMasterTable.noVariationMatching(strSubstring) != null) {
                if (length >= 0 && !string.substring(length, string.length()).contains("\u200d")) {
                    return strSubstring.length();
                }
                str = strSubstring;
            }
        }
        strSubstring = str;
        return strSubstring.length();
    }

    /* JADX INFO: renamed from: b */
    public static int m5742b(CharSequence charSequence, int i) {
        if (charSequence == null) {
            throw new NullPointerException();
        }
        int iM5745c = m5745c(charSequence, i);
        if (iM5745c > 0) {
            return iM5745c;
        }
        int iM5739a = m5739a(false, charSequence, i);
        if (iM5739a != 0) {
            return iM5739a;
        }
        String string = charSequence.toString();
        String strSubstring = "";
        Integer numM5701b = EmojiJavaCaller.getLongestString();
        if (numM5701b == null) {
            Log.w("EmojiUtils", "Emoji Table is not populated");
            return 1;
        }
        String str = "";
        int i2 = 0;
        while (strSubstring.length() < numM5701b.intValue() && i2 < charSequence.length()) {
            i2++;
            strSubstring = string.substring(0, i2);
            if (EmojiMasterTable.noVariationMatching(strSubstring) != null) {
                str = strSubstring;
            }
        }
        return str.length();
    }

    /* JADX INFO: renamed from: c */
    public static int m5745c(CharSequence charSequence, int i) {
        if (i == 91) {
            int i2 = 0;
            while (i2 < charSequence.length() && Character.codePointAt(charSequence, i2) != 93) {
                i2++;
            }
            if (i2 == charSequence.length() || charSequence.length() <= 1) {
                return 0;
            }
            CharSequence charSequenceSubSequence = charSequence.subSequence(1, i2);
            String lowerCase = charSequenceSubSequence.toString().toLowerCase(Locale.getDefault());
            if (EmojiTable.f4558e.contains(charSequenceSubSequence) || EmojiTable.f4559f.contains(lowerCase)) {
                return charSequenceSubSequence.length() + 2;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public static int m5747d(CharSequence charSequence, int i) {
        if (i == 93) {
            int length = charSequence.length() - 1;
            while (length >= 0 && Character.codePointAt(charSequence, length) != 91) {
                length--;
            }
            if (length < 0) {
                return 0;
            }
            CharSequence charSequenceSubSequence = charSequence.subSequence(length + 1, charSequence.length() - 1);
            String lowerCase = charSequenceSubSequence.toString().toLowerCase(Locale.getDefault());
            if (EmojiTable.f4558e.contains(charSequenceSubSequence) || EmojiTable.f4559f.contains(lowerCase)) {
                return charSequenceSubSequence.length() + 2;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m5739a(boolean z, CharSequence charSequence, int i) {
        if (charSequence == null || charSequence.length() == 0) {
            return 0;
        }
        int i2 = 3;
        if (!z) {
            if (i == 47 && charSequence.length() >= 2 && Character.codePointAt(charSequence, 1) == 58) {
                int i3 = 0;
                while (i2 < 9 && i2 < charSequence.length()) {
                    i2++;
                    if (m5746c(charSequence.subSequence(0, i2).toString())) {
                        i3 = i2;
                    }
                }
                return i3;
            }
        } else {
            int length = charSequence.length() - 1;
            while (length >= 0 && Character.codePointAt(charSequence, length) != 58 && Character.codePointAt(charSequence, length) != 91 && !m5743b(Character.codePointAt(charSequence, length))) {
                length--;
            }
            if (length < 0 || charSequence.length() < 3) {
                return 0;
            }
            if (length > 0) {
                int i4 = length - 1;
                if (Character.codePointAt(charSequence, i4) == 47) {
                    return m5748e(charSequence, i4);
                }
            }
            if (length > 1 && Character.codePointAt(charSequence, length - 1) == 58) {
                int i5 = length - 2;
                if (Character.codePointAt(charSequence, i5) == 47) {
                    return m5748e(charSequence, i5);
                }
            }
            if (((length > 0 || length == 0) && Character.codePointAt(charSequence, length) == 91) || (length > 0 && m5743b(Character.codePointAt(charSequence, length)))) {
                return m5748e(charSequence, length);
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m5743b(int i) {
        for (int i2 = 0; i2 < EmojiTable.f4560g.length; i2++) {
            if (i == EmojiTable.f4560g[i2]) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    private static int m5748e(CharSequence charSequence, int i) {
        CharSequence charSequenceSubSequence = charSequence.subSequence(i, charSequence.length());
        if (m5746c(charSequenceSubSequence.toString())) {
            return charSequenceSubSequence.length();
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m5746c(String str) {
        return f4561a.matcher(str).matches();
    }

    /* JADX INFO: renamed from: b */
    public static boolean isEmojiRenderable(String str) {
        int[] iArr = new int[100];
        int[] iArr2 = new int[100];
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(10, 10, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        TextPaint textPaint = new TextPaint();
        float fMeasureText = textPaint.measureText("m");
        StaticLayout staticLayout = new StaticLayout(str, new TextPaint(textPaint), 10, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        StaticLayout staticLayout2 = new StaticLayout("\ufffe", new TextPaint(textPaint), 10, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        canvas.drawColor(-16777216);
        staticLayout2.draw(canvas);
        bitmapCreateBitmap.getPixels(iArr, 0, 10, 0, 0, 10, 10);
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException();
        }
        if (textPaint.measureText(str) == 0.0f) {
            return false;
        }
        if (str.codePointCount(0, str.length()) > 1) {
            if (textPaint.measureText(str) > fMeasureText * 2.0f) {
                return false;
            }
            int length = str.length();
            int i = 0;
            float fMeasureText2 = 0.0f;
            while (i < length) {
                int iCharCount = Character.charCount(str.codePointAt(i)) + i;
                fMeasureText2 += textPaint.measureText(str, i, iCharCount);
                i = iCharCount;
            }
            if (textPaint.measureText(str) >= fMeasureText2) {
                return false;
            }
        }
        try {
            canvas.drawColor(-16777216);
            staticLayout.draw(canvas);
            bitmapCreateBitmap.getPixels(iArr2, 0, 10, 0, 0, 10, 10);
            return !Arrays.equals(iArr2, iArr);
        } catch (NullPointerException unused) {
            Log.e("Error: ", "NullPointerException");
            return true;
        }
    }
}
