package com.blackberry.inputmethod.core.utils;

import android.text.Spanned;
import android.text.TextUtils;
import android.util.Patterns;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import com.blackberry.inputmethod.core.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class StringUtils {

    /* JADX INFO: renamed from: a */
    private static final String f4453a = "StringUtils";

    /* JADX INFO: renamed from: b */
    private static final int[] f4454b = new int[0];

    /* JADX INFO: renamed from: c */
    private static final Pattern f4455c = Pattern.compile("^(com|org|edu|gov|uk|net|ca|de|jp|fr|au|us|ru|ch|it|nl|se|no|es|mil|fi|cn|br|be|at|info|pl|dk|cz|nz|hu|cl|il|ie|za|tw|mx|kr|gr|ar|hk|in|pt|sg|tr|sk|ro|tv|lv|biz|ua|ee|th|hr|lt|is|nu|vu|lu|my|fm|si|co|ni|ph|cc|li|bg|ae|yu|md|name|pk|ve|ma|pw|ws|eg|mk|ir|id|bz|sa|ba|pe|kz|uz|tc|ec|by|cy|vn|to|st|ge|tk|ms|am|cr|ac)(\\.|\\/|$)");

    /* JADX INFO: renamed from: d */
    private static final Pattern f4456d = Pattern.compile("(?:\\d[ -]*){13,}");

    private StringUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static int m5461a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        return str.codePointCount(0, str.length());
    }

    /* JADX INFO: renamed from: a */
    public static String newSingleCodePointString(int i) {
        if (Character.charCount(i) == 1) {
            return String.valueOf((char) i);
        }
        try {
            return new String(Character.toChars(i));
        } catch (IllegalArgumentException e) {
            C0861ab.m5531b(f4453a, e, "newSingleCodePointString exception");
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean containsInArray(String str, String[] strArr) {
        for (String str2 : strArr) {
            if (str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean containsInCommaSplittableText(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        return containsInArray(str, str2.split(","));
    }

    /* JADX INFO: renamed from: b */
    public static String removeFromCommaSplittableTextIfExists(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return "";
        }
        String[] strArrSplit = str2.split(",");
        if (!containsInArray(str, strArrSplit)) {
            return str2;
        }
        ArrayList arrayList = new ArrayList(strArrSplit.length - 1);
        for (String str3 : strArrSplit) {
            if (!str.equals(str3)) {
                arrayList.add(str3);
            }
        }
        return TextUtils.join(",", arrayList);
    }

    /* JADX INFO: renamed from: a */
    public static void removeDupes(ArrayList<String> arrayList) {
        if (arrayList.size() < 2) {
            return;
        }
        int i = 1;
        while (i < arrayList.size()) {
            String str = arrayList.get(i);
            for (int i2 = 0; i2 < i; i2++) {
                if (TextUtils.equals(str, arrayList.get(i2))) {
                    arrayList.remove(i);
                    i--;
                    break;
                }
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m5464a(String str, Locale locale) {
        if (str.length() <= 1) {
            return str.toUpperCase(locale);
        }
        int iOffsetByCodePoints = str.offsetByCodePoints(0, 1);
        return str.substring(0, iOffsetByCodePoints).toUpperCase(locale) + str.substring(iOffsetByCodePoints);
    }

    /* JADX INFO: renamed from: b */
    public static String m5477b(String str, Locale locale) {
        if (str.length() <= 1) {
            return str.toUpperCase(locale);
        }
        int iOffsetByCodePoints = str.offsetByCodePoints(0, 1);
        return str.substring(0, iOffsetByCodePoints).toUpperCase(locale) + str.substring(iOffsetByCodePoints).toLowerCase(locale);
    }

    /* JADX INFO: renamed from: a */
    public static int[] toCodePointArray(CharSequence charSequence) {
        return toCodePointArray(charSequence, 0, charSequence.length());
    }

    /* JADX INFO: renamed from: a */
    public static int[] toCodePointArray(CharSequence charSequence, int i, int i2) {
        if (charSequence.length() <= 0) {
            return f4454b;
        }
        int[] iArr = new int[Character.codePointCount(charSequence, i, i2)];
        copyCodePointsAndReturnCodePointCount(iArr, charSequence, i, i2, false);
        return iArr;
    }

    /* JADX INFO: renamed from: a */
    public static int copyCodePointsAndReturnCodePointCount(int[] iArr, CharSequence charSequence, int i, int i2, boolean z) {
        int i3 = 0;
        while (i < i2) {
            int iCodePointAt = Character.codePointAt(charSequence, i);
            if (z) {
                iCodePointAt = Character.toLowerCase(iCodePointAt);
            }
            iArr[i3] = iCodePointAt;
            i3++;
            i = Character.offsetByCodePoints(charSequence, i, 1);
        }
        return i3;
    }

    /* JADX INFO: renamed from: b */
    public static int[] toSortedCodePointArray(String str) {
        int[] codePointArray = toCodePointArray((CharSequence) str);
        Arrays.sort(codePointArray);
        return codePointArray;
    }

    /* JADX INFO: renamed from: c */
    public static int m5483c(String str) {
        int length = str.length();
        int iOffsetByCodePoints = 0;
        while (iOffsetByCodePoints < length && !Character.isLetter(str.codePointAt(iOffsetByCodePoints))) {
            iOffsetByCodePoints = str.offsetByCodePoints(iOffsetByCodePoints, 1);
        }
        if (iOffsetByCodePoints == length || !Character.isUpperCase(str.codePointAt(iOffsetByCodePoints))) {
            return 0;
        }
        int iOffsetByCodePoints2 = str.offsetByCodePoints(iOffsetByCodePoints, 1);
        int i = 1;
        int i2 = 1;
        while (iOffsetByCodePoints2 < length && (1 == i || i2 == i)) {
            int iCodePointAt = str.codePointAt(iOffsetByCodePoints2);
            if (Character.isUpperCase(iCodePointAt)) {
                i++;
                i2++;
            } else if (Character.isLetter(iCodePointAt)) {
                i2++;
            }
            iOffsetByCodePoints2 = str.offsetByCodePoints(iOffsetByCodePoints2, 1);
        }
        if (1 == i) {
            return 1;
        }
        return i2 == i ? 2 : 0;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m5479b(int i) {
        int type = Character.getType(i);
        return type == 24 || type == 25 || type == 20 || type == 21 || type == 22 || type == 23 || type == 26 || type == 27 || type == 28 || type == 29 || type == 30 || type == 7 || type == 6;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m5487d(String str) {
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (Character.isLetter(iCodePointAt) && !Character.isUpperCase(iCodePointAt)) {
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m5489e(String str) {
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (Character.isLetter(iCodePointAt) && !Character.isLowerCase(iCodePointAt)) {
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean isIdenticalAfterCapitalizeEachWord(String str, int[] iArr) {
        int length = str.length();
        int iOffsetByCodePoints = 0;
        boolean z = true;
        while (iOffsetByCodePoints < length) {
            int iCodePointAt = str.codePointAt(iOffsetByCodePoints);
            if (Character.isLetter(iCodePointAt) && ((z && !Character.isUpperCase(iCodePointAt)) || (!z && !Character.isLowerCase(iCodePointAt)))) {
                return false;
            }
            z = Arrays.binarySearch(iArr, iCodePointAt) >= 0;
            iOffsetByCodePoints = str.offsetByCodePoints(iOffsetByCodePoints, 1);
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m5480b(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i = 0;
        int i2 = 0;
        boolean z = false;
        boolean z2 = false;
        int iCodePointBefore = 0;
        while (length > 0) {
            try {
                iCodePointBefore = Character.codePointBefore(charSequence, length);
                if ((iCodePointBefore < 45 || iCodePointBefore > 122) && iCodePointBefore != 38 && iCodePointBefore != 35) {
                    break;
                }
                if (46 == iCodePointBefore) {
                    if (f4455c.matcher(charSequence.subSequence(length, charSequence.length())).matches()) {
                        return true;
                    }
                    z2 = true;
                }
                if (47 == iCodePointBefore) {
                    i2++;
                    if (2 == i2) {
                        return true;
                    }
                    z = true;
                } else {
                    i2 = 0;
                }
                i = 119 == iCodePointBefore ? i + 1 : 0;
                length = Character.offsetByCodePoints(charSequence, length, -1);
            } catch (IndexOutOfBoundsException unused) {
                return false;
            }
        }
        if (i >= 3 && z2) {
            return true;
        }
        if (1 == i2 && (length == 0 || Character.isWhitespace(iCodePointBefore))) {
            return true;
        }
        return z2 && z;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m5485c(CharSequence charSequence) {
        int length = charSequence.length();
        if (length < 2) {
            return false;
        }
        int iCodePointBefore = 0;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (length > 0) {
            iCodePointBefore = Character.codePointBefore(charSequence, length);
            if (i == 0) {
                if (iCodePointBefore == 64) {
                    i++;
                } else if ((iCodePointBefore < 48 || iCodePointBefore > 57) && ((iCodePointBefore < 65 || iCodePointBefore > 90) && ((iCodePointBefore < 97 || iCodePointBefore > 122) && iCodePointBefore != 46 && iCodePointBefore != 45))) {
                    return false;
                }
            } else {
                if (iCodePointBefore < 33 || iCodePointBefore > 126 || iCodePointBefore == 34 || iCodePointBefore == 40 || iCodePointBefore == 41 || iCodePointBefore == 44 || iCodePointBefore == 58 || iCodePointBefore == 59 || iCodePointBefore == 60 || iCodePointBefore == 62 || iCodePointBefore == 64 || iCodePointBefore == 91 || iCodePointBefore == 92 || iCodePointBefore == 93) {
                    return false;
                }
                if (iCodePointBefore != 46) {
                    i3 = 0;
                } else if (i2 == 0 || (i3 = i3 + 1) > 1) {
                    return false;
                }
                i2++;
            }
            length -= Character.charCount(iCodePointBefore);
        }
        return iCodePointBefore != 46 && i2 > 0;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m5486d(CharSequence charSequence) {
        return Patterns.EMAIL_ADDRESS.matcher(charSequence).matches();
    }

    /* JADX INFO: renamed from: e */
    public static boolean m5488e(CharSequence charSequence) {
        return Patterns.WEB_URL.matcher(charSequence).matches();
    }

    /* JADX INFO: renamed from: f */
    public static boolean m5490f(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int iCodePointBefore = Character.codePointBefore(charSequence, length);
        if (Character.isDigit(iCodePointBefore)) {
            return true;
        }
        int i = 0;
        while (length > 0) {
            iCodePointBefore = Character.codePointBefore(charSequence, length);
            if (34 == iCodePointBefore && Character.isWhitespace(i)) {
                return false;
            }
            if (Character.isWhitespace(iCodePointBefore) && 34 == i) {
                return true;
            }
            length -= Character.charCount(iCodePointBefore);
            i = iCodePointBefore;
        }
        return 34 == iCodePointBefore;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m5491f(String str) {
        int iM5461a = m5461a(str);
        for (int i = 0; i < iM5461a; i++) {
            if (!Character.isWhitespace(str.codePointAt(i))) {
                return false;
            }
        }
        return true;
    }

    @UsedForTesting
    public static String byteArrayToHexString(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(String.format("%02x", Integer.valueOf(b & 255)));
        }
        return sb.toString();
    }

    @UsedForTesting
    public static byte[] hexStringToByteArray(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int length = str.length();
        if (length % 2 != 0) {
            throw new NumberFormatException("Input hex string length must be an even number. Length = " + length);
        }
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) ((Character.digit(str.charAt(i), 16) << 4) + Character.digit(str.charAt(i + 1), 16));
        }
        return bArr;
    }

    /* JADX INFO: renamed from: a */
    public static String toUpperCaseOfStringForLocale(String str, boolean z, Locale locale) {
        return m5466a(str, z, locale, false);
    }

    /* JADX INFO: renamed from: a */
    public static String m5466a(String str, boolean z, Locale locale, boolean z2) {
        if (str == null || !z) {
            return str;
        }
        if (z2 && locale.getLanguage().equals("el")) {
            return m5484c(str, locale);
        }
        return str.toUpperCase(locale);
    }

    /* JADX INFO: renamed from: c */
    private static String m5484c(String str, Locale locale) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            int iIndexOf = "άέήίόύώϊϋΐΰ".indexOf(cCharAt);
            if (iIndexOf != -1) {
                sb.append("ΆΈΉΊΌΎΏΪΫΙΥ".charAt(iIndexOf));
            } else if ("ΆΈΉΊΌΎΏΪΫΙΥ".indexOf(cCharAt) != -1) {
                sb.append(cCharAt);
            } else {
                sb.append(Character.toString(cCharAt).toUpperCase(locale));
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static int toUpperCaseOfCodeForLocale(int i, boolean z, Locale locale) {
        return m5460a(i, z, locale, false);
    }

    /* JADX INFO: renamed from: a */
    public static int m5460a(int i, boolean z, Locale locale, boolean z2) {
        if (!Constants.m4375b(i) || !z) {
            return i;
        }
        String strM5466a = m5466a(newSingleCodePointString(i), z, locale, z2);
        if (m5461a(strM5466a) == 1) {
            return strM5466a.codePointAt(0);
        }
        return -21;
    }

    /* JADX INFO: renamed from: g */
    public static int getTrailingSingleQuotesCount(CharSequence charSequence) {
        int length = charSequence.length() - 1;
        int i = length;
        while (i >= 0 && charSequence.charAt(i) == '\'') {
            i--;
        }
        return length - i;
    }

    @UsedForTesting
    public static CharSequence[] split(CharSequence charSequence, String str, boolean z) {
        if (!(charSequence instanceof Spanned)) {
            return charSequence.toString().split(str, z ? -1 : 0);
        }
        ArrayList arrayList = new ArrayList();
        Matcher matcher = Pattern.compile(str).matcher(charSequence);
        boolean z2 = false;
        int iEnd = 0;
        while (matcher.find()) {
            arrayList.add(charSequence.subSequence(iEnd, matcher.start()));
            iEnd = matcher.end();
            z2 = true;
        }
        if (!z2) {
            return new CharSequence[]{charSequence};
        }
        arrayList.add(charSequence.subSequence(iEnd, charSequence.length()));
        if (!z) {
            for (int size = arrayList.size() - 1; size >= 0 && TextUtils.isEmpty((CharSequence) arrayList.get(size)); size--) {
                arrayList.remove(size);
            }
        }
        return (CharSequence[]) arrayList.toArray(new CharSequence[arrayList.size()]);
    }

    @UsedForTesting
    public static class Stringizer<E> {
        /* JADX INFO: renamed from: a */
        public String m5496a(E e) {
            return e != null ? e.toString() : "null";
        }

        @UsedForTesting
        public final String join(E[] eArr) {
            return m5497a(m5498a(eArr), null);
        }

        @UsedForTesting
        public final String join(E[] eArr, String str) {
            return m5497a(m5498a(eArr), str);
        }

        /* JADX INFO: renamed from: a */
        protected String[] m5498a(E[] eArr) {
            String[] strArr = new String[eArr.length];
            for (int i = 0; i < eArr.length; i++) {
                strArr[i] = m5496a(eArr[i]);
            }
            return strArr;
        }

        /* JADX INFO: renamed from: a */
        protected String m5497a(String[] strArr, String str) {
            if (strArr == null) {
                return "null";
            }
            if (str == null) {
                return Arrays.toString(strArr);
            }
            StringBuilder sb = new StringBuilder();
            int i = 0;
            while (i < strArr.length) {
                sb.append(i == 0 ? "[" : str);
                sb.append(strArr[i]);
                i++;
            }
            return ((Object) sb) + "]";
        }
    }

    @UsedForTesting
    public static boolean hasLineBreakCharacter(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (int length = str.length() - 1; length >= 0; length--) {
            char cCharAt = str.charAt(length);
            if (cCharAt != 133) {
                switch (cCharAt) {
                    case '\n':
                    case 11:
                    case '\f':
                    case '\r':
                        break;
                    default:
                        switch (cCharAt) {
                            case 8232:
                            case 8233:
                                break;
                            default:
                                break;
                        }
                        break;
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m5469a(String str, int i) {
        if (str != null) {
            int length = str.length();
            int iCharCount = 0;
            while (iCharCount < length) {
                int iCodePointAt = str.codePointAt(iCharCount);
                if (iCodePointAt == i) {
                    return true;
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static String m5493g(String str) {
        return new String(Character.toChars(Integer.parseInt(str, 16)));
    }

    /* JADX INFO: renamed from: h */
    public static String m5494h(String str) {
        String[] strArrSplit = str.split(",");
        StringBuilder sb = new StringBuilder("");
        for (String str2 : strArrSplit) {
            sb.append(m5493g(str2));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static HashMap<String, String> cssToStrValue(String[] strArr, Boolean bool) {
        HashMap<String, String> map = new HashMap<>();
        for (String str : strArr) {
            String[] strArrSplit = str.split(";");
            map.put(m5494h(strArrSplit[0]), bool.booleanValue() ? m5494h(strArrSplit[1]) : strArrSplit[1]);
        }
        return map;
    }

    /* JADX INFO: renamed from: b */
    public static HashMap<String, ArrayList<String>> cssToListValue(String[] strArr, Boolean bool) {
        HashMap<String, ArrayList<String>> map = new HashMap<>();
        for (String str : strArr) {
            ArrayList<String> arrayList = new ArrayList<>(Arrays.asList(str.split(";")));
            String strM5494h = m5494h(arrayList.get(0));
            arrayList.remove(0);
            if (bool.booleanValue()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    arrayList.set(i, m5494h(arrayList.get(i)));
                }
            }
            map.put(strM5494h, arrayList);
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m5471a(String str, String str2, Locale locale) {
        if (str == null || str2 == null || locale == null) {
            return false;
        }
        return str.toLowerCase(locale).equals(str2.toLowerCase(locale));
    }

    /* JADX INFO: renamed from: b */
    public static boolean m5481b(String str, String str2, Locale locale) {
        if (str == null || str2 == null || locale == null) {
            return false;
        }
        return str.toLowerCase(locale).startsWith(str2.toLowerCase(locale));
    }

    /* JADX INFO: renamed from: i */
    public static boolean m5495i(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (char c : str.toCharArray()) {
            if ((c <= 'a' || c >= 'z') && (c <= 'A' || c >= 'Z')) {
                return false;
            }
        }
        return true;
    }
}
