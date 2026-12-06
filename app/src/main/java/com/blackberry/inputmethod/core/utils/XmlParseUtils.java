package com.blackberry.inputmethod.core.utils;

import java.io.IOException;

import android.content.res.TypedArray;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.av */
/* JADX INFO: loaded from: classes.dex */
public final class XmlParseUtils {

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.av$e */
    public static class e extends XmlPullParserException {
        public e(String str, XmlPullParser xmlPullParser) {
            super(str + " at " + xmlPullParser.getPositionDescription());
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.av$c */
    public static final class c extends e {
        public c(XmlPullParser xmlPullParser, String str, String str2) {
            super("Illegal start tag " + str + " in " + str2, xmlPullParser);
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.av$b */
    public static final class b extends e {
        public b(XmlPullParser xmlPullParser, String str, String str2) {
            super("Illegal end tag " + str + " in " + str2, xmlPullParser);
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.av$a */
    public static final class a extends e {
        public a(XmlPullParser xmlPullParser, String str, String str2) {
            super("Tag " + str + " has illegal attribute " + str2, xmlPullParser);
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.av$d */
    public static final class d extends e {
        public d(XmlPullParser xmlPullParser, String str) {
            super(str + " must be empty tag", xmlPullParser);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void checkEndTag(String str, XmlPullParser xmlPullParser) throws d, IOException, XmlPullParserException {
        if (xmlPullParser.next() != 3 || !str.equals(xmlPullParser.getName())) {
            throw new d(xmlPullParser, str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void checkAttributeExists(TypedArray typedArray, int i, String str, String str2, XmlPullParser xmlPullParser) throws e {
        if (typedArray.hasValue(i)) {
            return;
        }
        throw new e("No " + str + " attribute found in <" + str2 + "/>", xmlPullParser);
    }
}
