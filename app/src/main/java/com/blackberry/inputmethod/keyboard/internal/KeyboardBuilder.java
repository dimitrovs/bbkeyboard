package com.blackberry.inputmethod.keyboard.internal;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import com.blackberry.inputmethod.core.SupportedInputLanguage;
import com.blackberry.inputmethod.core.utils.C0863ad;
import com.blackberry.inputmethod.core.utils.ResourceUtils;
import com.blackberry.inputmethod.core.utils.StringUtils;
import com.blackberry.inputmethod.core.utils.SubtypeLocaleUtils;
import com.blackberry.inputmethod.core.utils.XmlParseUtils;
import com.blackberry.inputmethod.keyboard.EnumC0963c;
import com.blackberry.inputmethod.keyboard.Key;
import com.blackberry.inputmethod.keyboard.Keyboard;
import com.blackberry.inputmethod.keyboard.KeyboardId;
import com.blackberry.inputmethod.keyboard.KeyboardTheme;
import com.blackberry.inputmethod.keyboard.autofillintegration.AutoFillIntegrator;
import com.blackberry.inputmethod.keyboard.internal.KeyboardParams;
import com.blackberry.keyboard.C1123a;
import com.blackberry.keyboard.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.ae */
/* JADX INFO: loaded from: classes.dex */
public class KeyboardBuilder<KP extends KeyboardParams> {

    /* JADX INFO: renamed from: a */
    protected final KP f5867a;

    /* JADX INFO: renamed from: b */
    protected final Context mContext;

    /* JADX INFO: renamed from: c */
    protected final Resources mResources;

    /* JADX INFO: renamed from: f */
    private boolean mLeftEdge;

    /* JADX INFO: renamed from: g */
    private boolean mTopEdge;

    /* JADX INFO: renamed from: i */
    private SupportedInputLanguage f5875i;

    /* JADX INFO: renamed from: d */
    private int mCurrentY = 0;

    /* JADX INFO: renamed from: e */
    private KeyboardRow mCurrentRow = null;

    /* JADX INFO: renamed from: h */
    private Key mRightEdgeKey = null;

    public KeyboardBuilder(Context context, KP kp) {
        this.mContext = context;
        Resources resources = context.getResources();
        this.mResources = resources;
        this.f5867a = kp;
        kp.mKeyboardGridWidth = resources.getInteger(R.integer.config_keyboard_grid_width);
        kp.mKeyboardGridHeight = resources.getInteger(R.integer.config_keyboard_grid_height);
        this.f5875i = new SupportedInputLanguage(context);
    }

    /* JADX INFO: renamed from: a */
    public void setAutoGenerate(KeysCache keysCache) {
        this.f5867a.mKeysCache = keysCache;
    }

    /* JADX INFO: renamed from: a */
    private String m7121a(int i) {
        try {
            return this.mResources.getResourceName(i);
        } catch (Resources.NotFoundException unused) {
            return "File not found";
        }
    }

    /* JADX INFO: renamed from: a */
    public KeyboardBuilder<KP> load(int i, KeyboardId keyboardId) {
        this.f5867a.mId = keyboardId;
        XmlResourceParser xml = this.mResources.getXml(i);
        try {
            try {
                try {
                    m7126a(xml);
                    xml.close();
                    return this;
                } catch (IOException e) {
                    Log.w("Keyboard.Builder", "keyboard XML parse error. xmlId: " + Integer.toString(i) + ", file: " + m7121a(i), e);
                    throw new RuntimeException(e.getMessage(), e);
                }
            } catch (XmlPullParserException e2) {
                Log.w("Keyboard.Builder", "keyboard XML parse error. xmlId: " + Integer.toString(i) + ", file: " + m7121a(i), e2);
                throw new IllegalArgumentException(e2.getMessage(), e2);
            }
        } catch (Throwable th) {
            xml.close();
            throw th;
        }
    }

    @UsedForTesting
    public void disableTouchPositionCorrectionDataForTest() {
        this.f5867a.mTouchPositionCorrection.setEnabled(false);
    }

    /* JADX INFO: renamed from: a */
    public void setProximityCharsCorrectionEnabled(boolean z) {
        this.f5867a.mProximityCharsCorrectionEnabled = z;
    }

    /* JADX INFO: renamed from: b */
    public Keyboard build() {
        return new Keyboard(this.f5867a);
    }

    /* JADX INFO: renamed from: a */
    private void m7126a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        while (xmlPullParser.getEventType() != 1) {
            if (xmlPullParser.next() == 2) {
                String name = xmlPullParser.getName();
                if ("Keyboard".equals(name)) {
                    m7137b(xmlPullParser);
                    m7122a();
                    m7130a(xmlPullParser, false);
                    return;
                }
                throw new XmlParseUtils.c(xmlPullParser, name, "Keyboard");
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m7137b(XmlPullParser xmlPullParser) {
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        TypedArray typedArrayObtainStyledAttributes = this.mContext.obtainStyledAttributes(attributeSetAsAttributeSet, C1123a.a.Keyboard, R.attr.keyboardStyle, R.style.Keyboard);
        TypedArray typedArrayObtainAttributes = this.mResources.obtainAttributes(attributeSetAsAttributeSet, C1123a.a.Keyboard_Key);
        try {
            KP kp = this.f5867a;
            int i = kp.mId.mHeight;
            int i2 = kp.mId.mWidth;
            kp.mOccupiedHeight = i;
            kp.mOccupiedWidth = i2;
            kp.mTopPadding = (int) typedArrayObtainStyledAttributes.getFraction(70, i, i, 0.0f);
            kp.mBottomPadding = (int) typedArrayObtainStyledAttributes.getFraction(67, i, i, 0.0f);
            kp.mLeftPadding = (int) typedArrayObtainStyledAttributes.getFraction(68, i2, i2, 0.0f);
            kp.mRightPadding = (int) typedArrayObtainStyledAttributes.getFraction(69, i2, i2, 0.0f);
            int i3 = (kp.mOccupiedWidth - kp.mLeftPadding) - kp.mRightPadding;
            kp.mBaseWidth = i3;
            kp.f5920v = (int) typedArrayObtainAttributes.getFraction(37, i3, i3, i3 / 10);
            kp.f5921w = (int) typedArrayObtainAttributes.getFraction(44, i3, i3, -1.0f);
            kp.f5922x = (int) typedArrayObtainStyledAttributes.getFraction(0, i3, i3, 0.0f);
            kp.f5923y = (int) typedArrayObtainStyledAttributes.getFraction(75, i, i, 0.0f);
            int i4 = ((kp.mOccupiedHeight - kp.mTopPadding) - kp.mBottomPadding) + kp.f5923y;
            kp.mBaseHeight = i4;
            kp.f5919u = (int) ResourceUtils.getDimensionOrFraction(typedArrayObtainStyledAttributes, 72, i4, i4 / 4);
            kp.mKeyVisualAttributes = KeyVisualAttributes.newInstance(typedArrayObtainAttributes);
            kp.f5924z = typedArrayObtainStyledAttributes.getResourceId(71, 0);
            kp.f5888A = typedArrayObtainAttributes.getInt(39, 5);
            kp.mThemeId = typedArrayObtainStyledAttributes.getInt(73, 0);
            kp.mIconsSet.loadIcons(typedArrayObtainStyledAttributes);
            kp.mTextsSet.m7261a(kp.mId.mLocale, SubtypeLocaleUtils.getAdditionalLocalesFromSubtype(kp.mId.mSubtype), this.mContext);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(74, 0);
            if (resourceId != 0) {
                kp.mTouchPositionCorrection.load(this.mResources.getStringArray(resourceId));
            }
        } finally {
            typedArrayObtainAttributes.recycle();
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m7130a(XmlPullParser xmlPullParser, boolean z) throws XmlPullParserException, IOException {
        boolean z2 = false;
        while (xmlPullParser.getEventType() != 1) {
            int next = xmlPullParser.next();
            if (next == 2) {
                String name = xmlPullParser.getName();
                if ("Row".equals(name)) {
                    KeyboardRow rowAttributes = parseRowAttributes(xmlPullParser);
                    if (!z) {
                        m7125a(rowAttributes);
                    }
                    m7129a(xmlPullParser, rowAttributes, z);
                } else if ("GridRows".equals(name)) {
                    m7140b(xmlPullParser, z);
                    z2 = true;
                } else if ("include".equals(name)) {
                    m7146c(xmlPullParser, z);
                } else if ("switch".equals(name)) {
                    m7149d(xmlPullParser, z);
                } else if ("key-style".equals(name)) {
                    m7152e(xmlPullParser, z);
                } else if ("PhysicalKeyboardExtension".equals(name)) {
                    KP kp = this.f5867a;
                    kp.f5898K = new C1026ai(this.mResources, kp, xmlPullParser);
                    m7127a(xmlPullParser, this.f5867a.f5898K, z);
                } else {
                    throw new XmlParseUtils.c(xmlPullParser, name, "Row");
                }
            } else if (next == 3) {
                String name2 = xmlPullParser.getName();
                if ("Keyboard".equals(name2)) {
                    if (z2) {
                        return;
                    }
                    m7143c();
                    return;
                } else {
                    if (!"case".equals(name2) && !"default".equals(name2) && !"merge".equals(name2)) {
                        throw new XmlParseUtils.b(xmlPullParser, name2, "Row");
                    }
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private KeyboardRow parseRowAttributes(XmlPullParser xmlPullParser) throws XmlParseUtils.a {
        TypedArray typedArrayObtainAttributes = this.mResources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), C1123a.a.Keyboard);
        try {
            if (typedArrayObtainAttributes.hasValue(0)) {
                throw new XmlParseUtils.a(xmlPullParser, "Row", "horizontalGap");
            }
            if (typedArrayObtainAttributes.hasValue(75)) {
                throw new XmlParseUtils.a(xmlPullParser, "Row", "verticalGap");
            }
            KeyboardRow keyboardRow = new KeyboardRow(this.mResources, this.f5867a, xmlPullParser, this.mCurrentY);
            typedArrayObtainAttributes.recycle();
            return keyboardRow;
        } catch (Throwable th) {
            typedArrayObtainAttributes.recycle();
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m7129a(XmlPullParser xmlPullParser, KeyboardRow keyboardRow, boolean z) throws XmlPullParserException, IOException {
        while (xmlPullParser.getEventType() != 1) {
            int next = xmlPullParser.next();
            if (next == 2) {
                String name = xmlPullParser.getName();
                if ("Key".equals(name)) {
                    m7139b(xmlPullParser, keyboardRow, z);
                } else if ("Spacer".equals(name)) {
                    m7145c(xmlPullParser, keyboardRow, z);
                } else if ("include".equals(name)) {
                    m7148d(xmlPullParser, keyboardRow, z);
                } else if ("switch".equals(name)) {
                    m7154g(xmlPullParser, keyboardRow, z);
                } else if ("key-style".equals(name)) {
                    m7152e(xmlPullParser, z);
                } else {
                    throw new XmlParseUtils.c(xmlPullParser, name, "Row");
                }
            } else if (next == 3) {
                String name2 = xmlPullParser.getName();
                if ("Row".equals(name2)) {
                    if (z) {
                        return;
                    }
                    m7136b(keyboardRow);
                    return;
                } else {
                    if (!"case".equals(name2) && !"default".equals(name2) && !"merge".equals(name2)) {
                        throw new XmlParseUtils.b(xmlPullParser, name2, "Row");
                    }
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m7140b(XmlPullParser xmlPullParser, boolean z) throws XmlParseUtils.e, IOException, XmlPullParserException {
        String str;
        int i;
        String str2;
        int iM7346d;
        int i2;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        if (z) {
            XmlParseUtils.checkEndTag("GridRows", xmlPullParser2);
            return;
        }
        KeyboardRow keyboardRow = new KeyboardRow(this.mResources, this.f5867a, xmlPullParser2, this.mCurrentY);
        TypedArray typedArrayObtainAttributes = this.mResources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), C1123a.a.Keyboard_GridRows);
        int resourceId = typedArrayObtainAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainAttributes.getResourceId(2, 0);
        int resourceId3 = typedArrayObtainAttributes.getResourceId(1, 0);
        typedArrayObtainAttributes.recycle();
        if (resourceId == 0 && resourceId2 == 0) {
            throw new XmlParseUtils.e("Missing codesArray or textsArray attributes", xmlPullParser2);
        }
        if (resourceId != 0 && resourceId2 != 0) {
            throw new XmlParseUtils.e("Both codesArray and textsArray attributes specifed", xmlPullParser2);
        }
        if (resourceId3 == 0) {
            throw new XmlParseUtils.e("Missing moreKeysGrid attributes", xmlPullParser2);
        }
        String[] stringArray = this.mResources.getStringArray(resourceId != 0 ? resourceId : resourceId2);
        String[] stringArray2 = this.mResources.getStringArray(resourceId3);
        int length = stringArray.length;
        float fM7176a = keyboardRow.m7176a(null, 0.0f);
        int i3 = (int) (this.f5867a.mOccupiedWidth / fM7176a);
        int i4 = 0;
        while (i4 < length) {
            KeyboardRow keyboardRow2 = new KeyboardRow(this.mResources, this.f5867a, xmlPullParser2, this.mCurrentY);
            m7125a(keyboardRow2);
            int i5 = 0;
            while (i5 < i3) {
                int i6 = i4 + i5;
                if (i6 >= length) {
                    break;
                }
                List arrayList = new ArrayList();
                if (resourceId != 0) {
                    String strM7344b = C1048g.m7344b(stringArray[i6]);
                    String strM7343a = C1048g.m7343a(strM7344b);
                    int iM7347e = C1048g.m7347e(strM7344b);
                    String strM7348f = C1048g.m7348f(strM7344b);
                    str = strM7343a;
                    iM7346d = C1048g.m7346d(strM7344b);
                    i = iM7347e;
                    str2 = strM7348f;
                } else {
                    str = stringArray[i6];
                    i = -4;
                    str2 = str + ' ';
                    iM7346d = 0;
                }
                if (Build.VERSION.SDK_INT < iM7346d) {
                    i2 = resourceId3;
                } else {
                    if (resourceId3 != 0) {
                        String str3 = stringArray2[i6];
                        if (resourceId2 == 0) {
                            arrayList = C1048g.m7345c(str3);
                        } else {
                            arrayList.add(str3);
                        }
                    }
                    int iM7186e = keyboardRow2.m7186e();
                    int iM7187f = keyboardRow2.m7187f();
                    int keyX = (int) keyboardRow2.getKeyX((TypedArray) null);
                    int currentY = keyboardRow2.getCurrentY();
                    int i7 = (int) fM7176a;
                    int rowHeight = keyboardRow2.getRowHeight();
                    KeySpec c1065x = new KeySpec(str, 0, i, str2);
                    MoreKeySpec[] moreKeySpecArr = new MoreKeySpec[arrayList.size()];
                    String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
                    int i8 = 0;
                    while (i8 < strArr.length) {
                        moreKeySpecArr[i8] = new MoreKeySpec(strArr[i8], false, this.f5867a.mId.mLocale);
                        i8++;
                        strArr = strArr;
                        resourceId3 = resourceId3;
                    }
                    i2 = resourceId3;
                    endKey(new Key(c1065x, KeySpec.m7444a(), EnumC0963c.HIDDEN, null, iM7186e, iM7187f, keyX, currentY, i7, rowHeight, this.f5867a.f5922x, this.f5867a.f5923y, null, moreKeySpecArr, null, this.mResources.getInteger(R.integer.more_key_flag_value_emoji), 2, -1));
                    keyboardRow2.m7183b(fM7176a);
                }
                i5++;
                stringArray = stringArray;
                length = length;
                resourceId = resourceId;
                resourceId2 = resourceId2;
                resourceId3 = i2;
            }
            m7136b(keyboardRow2);
            i4 += i3;
            stringArray = stringArray;
            length = length;
            resourceId = resourceId;
            resourceId2 = resourceId2;
            resourceId3 = resourceId3;
            xmlPullParser2 = xmlPullParser;
        }
        XmlParseUtils.checkEndTag("GridRows", xmlPullParser);
    }

    /* JADX INFO: renamed from: b */
    private void m7139b(XmlPullParser xmlPullParser, KeyboardRow keyboardRow, boolean z) throws XmlParseUtils.e, IOException, XmlPullParserException {
        if (z) {
            XmlParseUtils.checkEndTag("Key", xmlPullParser);
            return;
        }
        TypedArray typedArrayObtainAttributes = this.mResources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), C1123a.a.Keyboard_Key);
        KeyStyle keyStyleM7091a = this.f5867a.f5897J.m7091a(typedArrayObtainAttributes, xmlPullParser);
        String strMo7100b = keyStyleM7091a.mo7100b(typedArrayObtainAttributes, 31);
        if (TextUtils.isEmpty(strMo7100b)) {
            throw new XmlParseUtils.e("Empty keySpec", xmlPullParser);
        }
        String strMo7100b2 = keyStyleM7091a.mo7100b(typedArrayObtainAttributes, 43);
        EnumC0963c enumC0963cM6586a = EnumC0963c.m6586a(keyStyleM7091a.getInt(typedArrayObtainAttributes, 42, EnumC0963c.HIDDEN.m6587a()));
        String strM7450a = KeySpecParser.m7450a(strMo7100b);
        Key key = new Key((strM7450a == null || !strM7450a.toLowerCase().equals("lang_code")) ? strMo7100b : strMo7100b.replace("lang_code", this.f5875i.getDisplayElement(SubtypeLocaleUtils.getSubtypeLocale(this.f5867a.mId.mSubtype), SubtypeLocaleUtils.getAdditionalLocalesFromSubtype(this.f5867a.mId.mSubtype))), strMo7100b2, enumC0963cM6586a, typedArrayObtainAttributes, keyStyleM7091a, this.f5867a, keyboardRow);
        typedArrayObtainAttributes.recycle();
        XmlParseUtils.checkEndTag("Key", xmlPullParser);
        endKey(key);
    }

    /* JADX INFO: renamed from: c */
    private void m7145c(XmlPullParser xmlPullParser, KeyboardRow keyboardRow, boolean z) throws XmlParseUtils.d, IOException, XmlPullParserException {
        if (z) {
            XmlParseUtils.checkEndTag("Spacer", xmlPullParser);
            return;
        }
        TypedArray typedArrayObtainAttributes = this.mResources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), C1123a.a.Keyboard_Key);
        Key.C0943c c0943c = new Key.C0943c(typedArrayObtainAttributes, this.f5867a.f5897J.m7091a(typedArrayObtainAttributes, xmlPullParser), this.f5867a, keyboardRow);
        typedArrayObtainAttributes.recycle();
        XmlParseUtils.checkEndTag("Spacer", xmlPullParser);
        endKey(c0943c);
    }

    /* JADX INFO: renamed from: c */
    private void m7146c(XmlPullParser xmlPullParser, boolean z) throws XmlParseUtils.d, IOException, XmlPullParserException {
        m7151e(xmlPullParser, null, z);
    }

    /* JADX INFO: renamed from: d */
    private void m7148d(XmlPullParser xmlPullParser, KeyboardRow keyboardRow, boolean z) throws XmlParseUtils.d, IOException, XmlPullParserException {
        m7151e(xmlPullParser, keyboardRow, z);
    }

    /* JADX INFO: renamed from: e */
    private void m7151e(XmlPullParser xmlPullParser, KeyboardRow keyboardRow, boolean z) throws XmlParseUtils.d, IOException, XmlPullParserException {
        if (z) {
            XmlParseUtils.checkEndTag("include", xmlPullParser);
            return;
        }
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        TypedArray typedArrayObtainAttributes = this.mResources.obtainAttributes(attributeSetAsAttributeSet, C1123a.a.Keyboard_Include);
        TypedArray typedArrayObtainAttributes2 = this.mResources.obtainAttributes(attributeSetAsAttributeSet, C1123a.a.Keyboard_Key);
        try {
            XmlParseUtils.checkAttributeExists(typedArrayObtainAttributes, 0, "keyboardLayout", "include", xmlPullParser);
            int resourceId = typedArrayObtainAttributes.getResourceId(0, 0);
            if (keyboardRow != null) {
                keyboardRow.setCurrentX(keyboardRow.getKeyX(typedArrayObtainAttributes2));
                keyboardRow.pushRowAttributes(typedArrayObtainAttributes2);
            }
            typedArrayObtainAttributes.recycle();
            typedArrayObtainAttributes2.recycle();
            XmlParseUtils.checkEndTag("include", xmlPullParser);
            XmlResourceParser xml = this.mResources.getXml(resourceId);
            try {
                m7153f(xml, keyboardRow, z);
            } finally {
                if (keyboardRow != null) {
                    keyboardRow.popRowAttributes();
                }
                xml.close();
            }
        } catch (Throwable th) {
            typedArrayObtainAttributes.recycle();
            typedArrayObtainAttributes2.recycle();
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    private void m7153f(XmlPullParser xmlPullParser, KeyboardRow keyboardRow, boolean z) throws XmlPullParserException, IOException {
        while (xmlPullParser.getEventType() != 1) {
            if (xmlPullParser.next() == 2) {
                if (!"merge".equals(xmlPullParser.getName())) {
                    throw new XmlParseUtils.e("Included keyboard layout must have <merge> root element", xmlPullParser);
                }
                if (keyboardRow == null) {
                    m7130a(xmlPullParser, z);
                    return;
                } else {
                    m7129a(xmlPullParser, keyboardRow, z);
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m7149d(XmlPullParser xmlPullParser, boolean z) throws XmlPullParserException, IOException {
        m7128a(xmlPullParser, (KeyboardRow) null, (C1026ai) null, z);
    }

    /* JADX INFO: renamed from: g */
    private void m7154g(XmlPullParser xmlPullParser, KeyboardRow keyboardRow, boolean z) throws XmlPullParserException, IOException {
        m7128a(xmlPullParser, keyboardRow, (C1026ai) null, z);
    }

    /* JADX INFO: renamed from: a */
    private void m7128a(XmlPullParser xmlPullParser, KeyboardRow keyboardRow, C1026ai c1026ai, boolean z) throws XmlPullParserException, IOException {
        boolean zM7141b = false;
        while (true) {
            if (xmlPullParser.getEventType() == 1) {
                return;
            }
            int next = xmlPullParser.next();
            if (next == 2) {
                String name = xmlPullParser.getName();
                if ("case".equals(name)) {
                    zM7141b |= m7141b(xmlPullParser, keyboardRow, c1026ai, zM7141b ? true : z);
                } else if ("default".equals(name)) {
                    zM7141b |= m7147c(xmlPullParser, keyboardRow, c1026ai, zM7141b ? true : z);
                } else {
                    throw new XmlParseUtils.c(xmlPullParser, name, "switch");
                }
            } else if (next == 3) {
                String name2 = xmlPullParser.getName();
                if (!"switch".equals(name2)) {
                    throw new XmlParseUtils.b(xmlPullParser, name2, "switch");
                }
                return;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m7141b(XmlPullParser xmlPullParser, KeyboardRow keyboardRow, C1026ai c1026ai, boolean z) throws XmlPullParserException, IOException {
        boolean caseCondition = parseCaseCondition(xmlPullParser);
        if (keyboardRow == null && c1026ai == null) {
            if (!caseCondition) {
                z = true;
            }
            m7130a(xmlPullParser, z);
        } else if (c1026ai == null) {
            if (!caseCondition) {
                z = true;
            }
            m7129a(xmlPullParser, keyboardRow, z);
        } else {
            if (!caseCondition) {
                z = true;
            }
            m7127a(xmlPullParser, c1026ai, z);
        }
        return caseCondition;
    }

    /* JADX INFO: renamed from: d */
    private boolean parseCaseCondition(XmlPullParser xmlPullParser) {
        KeyboardId keyboardId = this.f5867a.mId;
        if (keyboardId == null) {
            return true;
        }
        TypedArray typedArrayObtainAttributes = this.mResources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), C1123a.a.Keyboard_Case);
        try {
            return matchString(typedArrayObtainAttributes, 7, SubtypeLocaleUtils.m5628e(keyboardId.mSubtype)) && matchTypedValue(typedArrayObtainAttributes, 8, keyboardId.mElementId, KeyboardId.m6701a(keyboardId.mElementId)) && matchTypedValue(typedArrayObtainAttributes, 9, this.f5867a.mThemeId, KeyboardTheme.getKeyboardThemeName(this.f5867a.mThemeId)) && matchTypedValue(typedArrayObtainAttributes, 14, keyboardId.mMode, KeyboardId.m6703b(keyboardId.mMode)) && matchBoolean(typedArrayObtainAttributes, 15, keyboardId.m6712d()) && matchBoolean(typedArrayObtainAttributes, 16, keyboardId.m6713e()) && matchBoolean(typedArrayObtainAttributes, 17, keyboardId.m6714f()) && matchBoolean(typedArrayObtainAttributes, 0, keyboardId.f5547h) && matchBoolean(typedArrayObtainAttributes, 20, keyboardId.f5548i) && matchBoolean(typedArrayObtainAttributes, 12, keyboardId.f5549j) && matchBoolean(typedArrayObtainAttributes, 11, keyboardId.f5550k) && matchBoolean(typedArrayObtainAttributes, 3, keyboardId.f5551l) && matchBoolean(typedArrayObtainAttributes, 6, keyboardId.m6718j()) && matchInteger(typedArrayObtainAttributes, 2, keyboardId.imeAction()) && isIconDefined(typedArrayObtainAttributes, 5, this.f5867a.mIconsSet) && matchString(typedArrayObtainAttributes, 13, keyboardId.mLocale.toString()) && matchString(typedArrayObtainAttributes, 10, keyboardId.mLocale.getLanguage()) && matchString(typedArrayObtainAttributes, 1, keyboardId.mLocale.getCountry()) && matchString(typedArrayObtainAttributes, 19, C0863ad.m5551f()) && matchString(typedArrayObtainAttributes, 18, C0863ad.m5552g()) && matchBoolean(typedArrayObtainAttributes, 4, AutoFillIntegrator.m6423a(this.mContext).m6441m());
        } finally {
            typedArrayObtainAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean matchInteger(TypedArray typedArray, int i, int i2) {
        return !typedArray.hasValue(i) || typedArray.getInt(i, 0) == i2;
    }

    /* JADX INFO: renamed from: a */
    private static boolean matchBoolean(TypedArray typedArray, int i, boolean z) {
        return !typedArray.hasValue(i) || typedArray.getBoolean(i, false) == z;
    }

    /* JADX INFO: renamed from: a */
    private static boolean matchString(TypedArray typedArray, int i, String str) {
        return !typedArray.hasValue(i) || StringUtils.containsInArray(str, typedArray.getString(i).split("\\|"));
    }

    /* JADX INFO: renamed from: a */
    private static boolean matchTypedValue(TypedArray typedArray, int i, int i2, String str) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue == null) {
            return true;
        }
        if (ResourceUtils.m5596c(typedValuePeekValue)) {
            return i2 == typedArray.getInt(i, 0);
        }
        if (ResourceUtils.m5597d(typedValuePeekValue)) {
            return StringUtils.containsInArray(str, typedArray.getString(i).split("\\|"));
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static boolean isIconDefined(TypedArray typedArray, int i, KeyboardIconsSet keyboardIconsSet) {
        return (typedArray.hasValue(i) && keyboardIconsSet.getIconDrawable(KeyboardIconsSet.getIconId(typedArray.getString(i))) == null) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    private boolean m7147c(XmlPullParser xmlPullParser, KeyboardRow keyboardRow, C1026ai c1026ai, boolean z) throws XmlPullParserException, IOException {
        if (keyboardRow == null && c1026ai == null) {
            m7130a(xmlPullParser, z);
            return true;
        }
        if (c1026ai == null) {
            m7129a(xmlPullParser, keyboardRow, z);
            return true;
        }
        m7127a(xmlPullParser, c1026ai, z);
        return true;
    }

    /* JADX INFO: renamed from: e */
    private void m7152e(XmlPullParser xmlPullParser, boolean z) throws XmlParseUtils.d, IOException, XmlPullParserException {
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        TypedArray typedArrayObtainAttributes = this.mResources.obtainAttributes(attributeSetAsAttributeSet, C1123a.a.Keyboard_KeyStyle);
        TypedArray typedArrayObtainAttributes2 = this.mResources.obtainAttributes(attributeSetAsAttributeSet, C1123a.a.Keyboard_Key);
        try {
            if (!typedArrayObtainAttributes.hasValue(1)) {
                throw new XmlParseUtils.e("<key-style/> needs styleName attribute", xmlPullParser);
            }
            if (!z) {
                this.f5867a.f5897J.m7092a(typedArrayObtainAttributes, typedArrayObtainAttributes2, xmlPullParser);
            }
            typedArrayObtainAttributes.recycle();
            typedArrayObtainAttributes2.recycle();
            XmlParseUtils.checkEndTag("key-style", xmlPullParser);
        } catch (Throwable th) {
            typedArrayObtainAttributes.recycle();
            typedArrayObtainAttributes2.recycle();
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m7127a(XmlPullParser xmlPullParser, C1026ai c1026ai, boolean z) throws XmlPullParserException, IOException {
        while (xmlPullParser.getEventType() != 1) {
            int next = xmlPullParser.next();
            if (next == 2) {
                String name = xmlPullParser.getName();
                if ("PhysicalKey".equals(name)) {
                    m7144c(xmlPullParser, c1026ai, z);
                } else if ("switch".equals(name)) {
                    m7138b(xmlPullParser, c1026ai, z);
                } else {
                    throw new XmlParseUtils.c(xmlPullParser, name, "Row");
                }
            } else if (next == 3) {
                String name2 = xmlPullParser.getName();
                if (!"PhysicalKeyboardExtension".equals(name2) && !"case".equals(name2) && !"default".equals(name2)) {
                    throw new XmlParseUtils.b(xmlPullParser, name2, "Row");
                }
                return;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m7138b(XmlPullParser xmlPullParser, C1026ai c1026ai, boolean z) throws XmlPullParserException, IOException {
        m7128a(xmlPullParser, (KeyboardRow) null, c1026ai, z);
    }

    /* JADX INFO: renamed from: c */
    private void m7144c(XmlPullParser xmlPullParser, C1026ai c1026ai, boolean z) throws XmlParseUtils.e, IOException, XmlPullParserException {
        if (z) {
            XmlParseUtils.checkEndTag("PhysicalKey", xmlPullParser);
            return;
        }
        TypedArray typedArrayObtainAttributes = this.mResources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), C1123a.a.Keyboard_PhysicalKey);
        KeyStyle keyStyleM7090a = this.f5867a.f5897J.m7090a();
        String strMo7100b = keyStyleM7090a.mo7100b(typedArrayObtainAttributes, 1);
        if (TextUtils.isEmpty(strMo7100b)) {
            throw new XmlParseUtils.e("Empty keySpec", xmlPullParser);
        }
        C1036as c1036as = new C1036as(strMo7100b, typedArrayObtainAttributes, keyStyleM7090a);
        typedArrayObtainAttributes.recycle();
        XmlParseUtils.checkEndTag("PhysicalKey", xmlPullParser);
        c1026ai.m7172a(c1036as);
    }

    /* JADX INFO: renamed from: a */
    private void m7122a() {
        this.mCurrentY += this.f5867a.mTopPadding;
        this.mTopEdge = true;
    }

    /* JADX INFO: renamed from: a */
    private void m7125a(KeyboardRow keyboardRow) {
        addEdgeSpace(this.f5867a.mLeftPadding, keyboardRow);
        this.mCurrentRow = keyboardRow;
        this.mLeftEdge = true;
        this.mRightEdgeKey = null;
    }

    /* JADX INFO: renamed from: b */
    private void m7136b(KeyboardRow keyboardRow) {
        if (this.mCurrentRow == null) {
            throw new RuntimeException("orphan end row tag");
        }
        Key key = this.mRightEdgeKey;
        if (key != null) {
            key.m6229b(this.f5867a);
            this.mRightEdgeKey = null;
        }
        addEdgeSpace(this.f5867a.mRightPadding, keyboardRow);
        this.mCurrentY += keyboardRow.getRowHeight();
        this.mCurrentRow = null;
        this.mTopEdge = false;
    }

    /* JADX INFO: renamed from: a */
    private void endKey(Key key) {
        this.f5867a.m7169a(key);
        if (this.mLeftEdge) {
            key.m6211a(this.f5867a);
            this.mLeftEdge = false;
        }
        if (this.mTopEdge) {
            key.m6234c(this.f5867a);
        }
        this.mRightEdgeKey = key;
    }

    /* JADX INFO: renamed from: c */
    private void m7143c() {
        int i = this.mCurrentY - this.f5867a.f5923y;
        if (i <= 0) {
            this.f5867a.mOccupiedHeight = 0;
        } else {
            KP kp = this.f5867a;
            kp.mOccupiedHeight = i + kp.mBottomPadding;
        }
    }

    /* JADX INFO: renamed from: a */
    private void addEdgeSpace(float f, KeyboardRow keyboardRow) {
        keyboardRow.m7183b(f);
        this.mLeftEdge = false;
        this.mRightEdgeKey = null;
    }
}
