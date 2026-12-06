package com.blackberry.inputmethod.keyboard;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.preference.PreferenceManager;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodSubtype;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import com.blackberry.inputmethod.compat.EditorInfoCompatUtils;
import com.blackberry.inputmethod.compat.InputMethodSubtypeCompatUtils;
import com.blackberry.inputmethod.core.InputAttributes;
import com.blackberry.inputmethod.core.SubtypeSwitcher;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.settings.customsymbolpage.CustomSymbolPageFragment;
import com.blackberry.inputmethod.core.utils.C0902v;
import com.blackberry.inputmethod.core.utils.SubtypeLocaleUtils;
import com.blackberry.inputmethod.core.utils.XmlParseUtils;
import com.blackberry.inputmethod.keyboard.internal.KeySpec;
import com.blackberry.inputmethod.keyboard.internal.KeyboardBuilder;
import com.blackberry.inputmethod.keyboard.internal.KeyboardParams;
import com.blackberry.inputmethod.keyboard.internal.KeysCache;
import com.blackberry.inputmethod.keyboard.internal.MoreKeySpec;
import com.blackberry.keyboard.C1123a;
import com.blackberry.keyboard.R;
import java.io.IOException;
import java.lang.ref.SoftReference;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.h */
/* JADX INFO: loaded from: classes.dex */
public final class KeyboardLayoutSet {

    /* JADX INFO: renamed from: a */
    private static final String TAG = "h";

    /* JADX INFO: renamed from: f */
    private static boolean mLowerRightCornerIsEnter = false;

    /* JADX INFO: renamed from: g */
    private static final Keyboard[] sForcibleKeyboardCache = new Keyboard[4];

    /* JADX INFO: renamed from: h */
    private static final HashMap<KeyboardId, SoftReference<Keyboard>> sKeyboardCache = new HashMap<>();

    /* JADX INFO: renamed from: i */
    private static final KeysCache sKeysCache = new KeysCache();

    /* JADX INFO: renamed from: b */
    private final Context mContext;

    /* JADX INFO: renamed from: c */
    private final Params mParams;

    /* JADX INFO: renamed from: d */
    private final SharedPreferences f5561d;

    /* JADX INFO: renamed from: e */
    private int f5562e = 0;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.h$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        int f5568a;

        /* JADX INFO: renamed from: b */
        boolean f5569b;
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.h$d */
    public static final class Params {

        /* JADX INFO: renamed from: a */
        String mKeyboardLayoutSetName;

        /* JADX INFO: renamed from: b */
        int mMode;

        /* JADX INFO: renamed from: c */
        boolean mDisableTouchPositionCorrectionDataForTest;

        /* JADX INFO: renamed from: d */
        EditorInfo mEditorInfo;

        /* JADX INFO: renamed from: e */
        boolean f5575e;

        /* JADX INFO: renamed from: f */
        boolean f5576f;

        /* JADX INFO: renamed from: g */
        boolean f5577g;

        /* JADX INFO: renamed from: h */
        boolean f5578h;

        /* JADX INFO: renamed from: i */
        boolean f5579i;

        /* JADX INFO: renamed from: j */
        boolean f5580j;

        /* JADX INFO: renamed from: k */
        InputMethodSubtype mSubtype;

        /* JADX INFO: renamed from: l */
        boolean mIsSpellChecker;

        /* JADX INFO: renamed from: m */
        int mKeyboardWidth;

        /* JADX INFO: renamed from: n */
        int mKeyboardHeight;

        /* JADX INFO: renamed from: o */
        int mScriptId = 14;

        /* JADX INFO: renamed from: p */
        final SparseArray<b> mKeyboardLayoutSetElementIdToParamsMap = new SparseArray<>();
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.h$c */
    public static final class c extends RuntimeException {

        /* JADX INFO: renamed from: a */
        public final KeyboardId f5570a;

        public c(Throwable th, KeyboardId keyboardId) {
            super(th);
            this.f5570a = keyboardId;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6723a() {
        m6732h();
    }

    /* JADX INFO: renamed from: b */
    public static void m6727b() {
        m6732h();
    }

    /* JADX INFO: renamed from: c */
    public static void m6729c() {
        m6732h();
    }

    /* JADX INFO: renamed from: h */
    private static void m6732h() {
        sKeyboardCache.clear();
        sKeysCache.clear();
    }

    KeyboardLayoutSet(Context context, Params params) {
        this.mContext = context;
        this.mParams = params;
        this.f5561d = PreferenceManager.getDefaultSharedPreferences(this.mContext);
    }

    /* JADX INFO: renamed from: a */
    public Keyboard getKeyboard(int i) {
        return m6734a(i, false);
    }

    /* JADX INFO: renamed from: a */
    public Keyboard m6734a(int i, boolean z) {
        return m6735b(i, z);
    }

    /* JADX INFO: renamed from: b */
    public Keyboard m6735b(int i, boolean z) {
        int i2;
        switch (this.mParams.mMode) {
            case 1:
            case 2:
                if (i != 38) {
                    switch (i) {
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                            i2 = i;
                            break;
                        default:
                            i2 = !z ? i : 35;
                            break;
                    }
                } else {
                    i2 = i;
                    break;
                }
                break;
            case 3:
            case 9:
            default:
                i2 = i;
                break;
            case 4:
                if (i != 5) {
                    i2 = 9;
                } else {
                    z = false;
                    i2 = 10;
                }
                break;
            case 5:
            case 6:
            case 7:
            case 8:
                i2 = 11;
                break;
            case 10:
                if (i != 38) {
                    switch (i) {
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                            i2 = i;
                            break;
                        default:
                            i2 = !z ? i : 37;
                            break;
                    }
                } else {
                    i2 = i;
                    break;
                }
                break;
            case 11:
                if (i != 38) {
                    switch (i) {
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                            i2 = i;
                            break;
                        default:
                            i2 = !z ? i : 36;
                            break;
                    }
                } else {
                    i2 = i;
                    break;
                }
                break;
        }
        int i3 = z ? i2 + 100 : i2;
        b bVar = this.mParams.mKeyboardLayoutSetElementIdToParamsMap.get(i3);
        if (bVar == null) {
            if (i3 != 100 && z) {
                bVar = this.mParams.mKeyboardLayoutSetElementIdToParamsMap.get(100);
            }
            if (bVar == null) {
                if (z) {
                    bVar = this.mParams.mKeyboardLayoutSetElementIdToParamsMap.get(i2);
                    i3 = i2;
                }
                if (bVar == null) {
                    bVar = this.mParams.mKeyboardLayoutSetElementIdToParamsMap.get(0);
                }
            }
        }
        m6730c(i);
        KeyboardId keyboardId = new KeyboardId(i3, this.mParams);
        try {
            return m6722a(bVar, keyboardId);
        } catch (RuntimeException e) {
            Log.e(TAG, "Can't create keyboard:" + e.toString());
            throw new c(e, keyboardId);
        }
    }

    /* JADX INFO: renamed from: a */
    private Keyboard m6722a(b bVar, KeyboardId keyboardId) {
        Keyboard keyboard;
        boolean zM6720l = keyboardId.m6720l();
        SoftReference<Keyboard> softReference = zM6720l ? sKeyboardCache.get(keyboardId) : null;
        if (softReference != null && (keyboard = softReference.get()) != null) {
            if ((keyboardId.mElementId == 8 || keyboardId.mElementId == 108) && this.f5562e != 0) {
                m6728b(keyboard, this.f5562e, keyboardId.mElementId == 108);
            }
            return keyboard;
        }
        KeyboardBuilder keyboardBuilder = new KeyboardBuilder(this.mContext, new KeyboardParams());
        if (keyboardId.m6709a()) {
            keyboardBuilder.setAutoGenerate(sKeysCache);
        }
        keyboardBuilder.load(bVar.f5568a, keyboardId);
        if (this.mParams.mDisableTouchPositionCorrectionDataForTest) {
            keyboardBuilder.disableTouchPositionCorrectionDataForTest();
        }
        keyboardBuilder.setProximityCharsCorrectionEnabled(bVar.f5569b);
        Keyboard keyboardBuild = keyboardBuilder.build();
        if (zM6720l) {
            sKeyboardCache.put(keyboardId, new SoftReference<>(keyboardBuild));
        }
        if ((keyboardId.mElementId == 0 || keyboardId.mElementId == 2) && !this.mParams.mIsSpellChecker) {
            for (int length = sForcibleKeyboardCache.length - 1; length >= 1; length--) {
                Keyboard[] keyboardArr = sForcibleKeyboardCache;
                keyboardArr[length] = keyboardArr[length - 1];
            }
            sForcibleKeyboardCache[0] = keyboardBuild;
        } else if (keyboardId.mElementId == 8) {
            m6724a(keyboardBuild, this.f5562e, false);
        } else if (keyboardId.mElementId == 108) {
            m6724a(keyboardBuild, this.f5562e, true);
        }
        return keyboardBuild;
    }

    @UsedForTesting
    public Keyboard getKeyboard(int i, List<String> list) {
        b bVar = this.mParams.mKeyboardLayoutSetElementIdToParamsMap.get(i);
        if (bVar == null) {
            bVar = this.mParams.mKeyboardLayoutSetElementIdToParamsMap.get(0);
        }
        KeyboardId keyboardId = new KeyboardId(i, this.mParams);
        try {
            KeyboardBuilder keyboardBuilder = new KeyboardBuilder(this.mContext, new KeyboardParams());
            if (keyboardId.m6709a()) {
                keyboardBuilder.setAutoGenerate(sKeysCache);
            }
            keyboardBuilder.load(bVar.f5568a, keyboardId);
            if (this.mParams.mDisableTouchPositionCorrectionDataForTest) {
                keyboardBuilder.disableTouchPositionCorrectionDataForTest();
            }
            keyboardBuilder.setProximityCharsCorrectionEnabled(bVar.f5569b);
            Keyboard keyboardBuild = keyboardBuilder.build();
            if (keyboardId.mElementId == 8 || keyboardId.mElementId == 108) {
                createCustomLayout(keyboardBuild, this.f5562e, list);
            }
            return keyboardBuild;
        } catch (RuntimeException e) {
            Log.e(TAG, "Can't create keyboard: " + keyboardId, e);
            throw new c(e, keyboardId);
        }
    }

    @UsedForTesting
    private void createCustomLayout(Keyboard keyboard, int i, List<String> list) {
        if (list != null) {
            int i2 = 0;
            for (Key key : keyboard.getSortedKeys()) {
                String strM6243g = key.m6243g();
                if (strM6243g != null && strM6243g.equals("customSymbolKeyStyle")) {
                    String str = list.get(i2);
                    if (!str.equals(key.m6239e())) {
                        if (!keyboard.m6602a(key, m6721a(key, str, str.toCharArray().length == 1 && Character.isLetter(str.charAt(0)) && i == 1, keyboard))) {
                            Log.e(TAG, "Cannot replace custom key: " + str + " on keyboard");
                        }
                    }
                    i2++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m6724a(Keyboard keyboard, int i, boolean z) {
        List<String> listM5056a;
        if (z) {
            listM5056a = CustomSymbolPageFragment.m5056a("pref_pkb_symbol_page_layout", this.f5561d);
        } else {
            listM5056a = CustomSymbolPageFragment.m5056a("pref_vkb_symbol_page_layout", this.f5561d);
        }
        if (listM5056a != null) {
            int i2 = 0;
            for (Key key : keyboard.getSortedKeys()) {
                String strM6243g = key.m6243g();
                if (strM6243g != null && strM6243g.equals("customSymbolKeyStyle")) {
                    String str = listM5056a.get(i2);
                    if (!str.equals(key.m6239e())) {
                        if (!keyboard.m6602a(key, m6721a(key, str, str.toCharArray().length == 1 && Character.isLetter(str.charAt(0)) && i == 1, keyboard))) {
                            Log.e(TAG, "Cannot replace custom key: " + str + " on keyboard");
                        }
                    }
                    i2++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m6728b(Keyboard keyboard, int i, boolean z) {
        List<String> listM5056a;
        if (z) {
            listM5056a = CustomSymbolPageFragment.m5056a("pref_pkb_symbol_page_layout", this.f5561d);
        } else {
            listM5056a = CustomSymbolPageFragment.m5056a("pref_vkb_symbol_page_layout", this.f5561d);
        }
        if (listM5056a != null) {
            List<Key> sortedKeys = keyboard.getSortedKeys();
            int size = sortedKeys.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                Key key = sortedKeys.get(i3);
                String strM6243g = key.m6243g();
                if (strM6243g != null && strM6243g.equals("customSymbolKeyStyle")) {
                    int i4 = i2 + 1;
                    String str = listM5056a.get(i2);
                    if (!keyboard.m6602a(key, m6721a(key, str, i == 1, keyboard))) {
                        Log.e(TAG, "Cannot replace custom key: " + str + " on keyboard");
                    }
                    i2 = i4;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private Key m6721a(Key key, String str, boolean z, Keyboard keyboard) {
        Key key2 = new Key(new KeySpec(str, z, keyboard.mId.mLocale), KeySpec.m7444a(), EnumC0963c.HIDDEN, key.m6244h(), 0, 1, key.mo6216ab(), key.mo6217ac(), key.m6204Z() + keyboard.f5316l, key.m6215aa() + keyboard.f5315k, keyboard.f5316l, keyboard.f5315k, "customSymbolKeyStyle", m6726a(str, !z, keyboard.mId.mLocale), null, key.m6197S(), 8, key.m6202X());
        if (str.equals("\u0000")) {
            key2.m6212a(false);
        }
        return key2;
    }

    /* JADX INFO: renamed from: a */
    private MoreKeySpec[] m6726a(String str, boolean z, Locale locale) {
        char[] charArray = str.toCharArray();
        if (charArray.length > 1 || charArray.length == 0) {
            return null;
        }
        if (Character.isLetter(charArray[0])) {
            return new MoreKeySpec[]{new MoreKeySpec(str, z, locale)};
        }
        Keyboard keyboardM6734a = m6734a(5, false);
        Key keyM6604b = keyboardM6734a.getKey(charArray[0]);
        if (keyM6604b != null) {
            return keyM6604b.getMoreKeys();
        }
        Key keyM6604b2 = m6734a(6, false).getKey(charArray[0]);
        if (keyM6604b2 != null) {
            return keyM6604b2.getMoreKeys();
        }
        if (Arrays.asList(this.mContext.getResources().getStringArray(R.array.currency_array)).contains(String.valueOf(charArray[0]))) {
            return keyboardM6734a.m6597a("currencyExtendedKeyStyle").getMoreKeys();
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public int getScriptId() {
        return this.mParams.mScriptId;
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.h$a */
    public static final class a {

        /* JADX INFO: renamed from: e */
        private static final EditorInfo f5563e = new EditorInfo();

        /* JADX INFO: renamed from: a */
        private final Context f5564a;

        /* JADX INFO: renamed from: b */
        private final String f5565b;

        /* JADX INFO: renamed from: c */
        private final Resources f5566c;

        /* JADX INFO: renamed from: d */
        private final Params f5567d = new Params();

        public a(Context context, EditorInfo editorInfo) {
            this.f5564a = context;
            this.f5565b = context.getPackageName();
            this.f5566c = context.getResources();
            Params params = this.f5567d;
            boolean unused = KeyboardLayoutSet.mLowerRightCornerIsEnter = this.f5566c.getBoolean(R.bool.lower_right_corner_is_enter);
            editorInfo = editorInfo == null ? f5563e : editorInfo;
            params.mMode = m6740a(editorInfo);
            params.mEditorInfo = editorInfo;
            params.f5575e = C0902v.m5772e(editorInfo.inputType);
            params.f5577g = InputAttributes.inPrivateImeOptions(this.f5565b, "noSettingsKey", editorInfo);
        }

        /* JADX INFO: renamed from: a */
        public a m6745a(int i, int i2) {
            Params params = this.f5567d;
            params.mKeyboardWidth = i;
            params.mKeyboardHeight = i2;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m6746a(InputMethodSubtype inputMethodSubtype) {
            boolean zIsAsciiCapable = InputMethodSubtypeCompatUtils.isAsciiCapable(inputMethodSubtype);
            if ((EditorInfoCompatUtils.hasFlagForceAscii(this.f5567d.mEditorInfo.imeOptions) || InputAttributes.inPrivateImeOptions(this.f5565b, "forceAscii", this.f5567d.mEditorInfo)) && !zIsAsciiCapable) {
                inputMethodSubtype = SubtypeSwitcher.getInstance().m4262k();
            }
            Params params = this.f5567d;
            params.mSubtype = inputMethodSubtype;
            params.mKeyboardLayoutSetName = "keyboard_layout_set_" + SubtypeLocaleUtils.m5628e(inputMethodSubtype);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m6747a(boolean z) {
            this.f5567d.mIsSpellChecker = z;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public a m6750b(boolean z) {
            this.f5567d.f5576f = z;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m6752c(boolean z) {
            this.f5567d.f5578h = z;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public a m6753d(boolean z) {
            this.f5567d.f5579i = z;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public a m6754e(boolean z) {
            this.f5567d.f5580j = z;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public void m6748a() {
            this.f5567d.mDisableTouchPositionCorrectionDataForTest = true;
        }

        /* JADX INFO: renamed from: a */
        public void m6749a(int i) {
            this.f5567d.mScriptId = i;
        }

        /* JADX INFO: renamed from: b */
        public KeyboardLayoutSet m6751b() {
            if (this.f5567d.mSubtype == null) {
                throw new RuntimeException("KeyboardLayoutSet subtype is not specified");
            }
            String resourcePackageName = this.f5566c.getResourcePackageName(R.xml.keyboard_layout_set_qwerty);
            String str = this.f5567d.mKeyboardLayoutSetName;
            try {
                m6741a(this.f5566c, this.f5566c.getIdentifier(str, "xml", resourcePackageName));
                return new KeyboardLayoutSet(this.f5564a, this.f5567d);
            } catch (IOException e) {
                throw new RuntimeException(e.getMessage() + " in " + str, e);
            } catch (XmlPullParserException e2) {
                throw new RuntimeException(e2.getMessage() + " in " + str, e2);
            }
        }

        /* JADX INFO: renamed from: a */
        private void m6741a(Resources resources, int i) throws IOException, XmlPullParserException {
            XmlResourceParser xml = resources.getXml(i);
            while (xml.getEventType() != 1) {
                try {
                    if (xml.next() == 2) {
                        String name = xml.getName();
                        if ("KeyboardLayoutSet".equals(name)) {
                            m6742a(xml);
                        } else {
                            throw new XmlParseUtils.c(xml, name, "KeyboardLayoutSet");
                        }
                    }
                } catch (Throwable th) {
                    xml.close();
                    throw th;
                }
            }
            xml.close();
        }

        /* JADX INFO: renamed from: a */
        private void m6742a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
            while (xmlPullParser.getEventType() != 1) {
                int next = xmlPullParser.next();
                if (next == 2) {
                    String name = xmlPullParser.getName();
                    if ("Element".equals(name)) {
                        m6743b(xmlPullParser);
                    } else if ("Feature".equals(name)) {
                        m6744c(xmlPullParser);
                    } else {
                        throw new XmlParseUtils.c(xmlPullParser, name, "KeyboardLayoutSet");
                    }
                } else if (next == 3) {
                    String name2 = xmlPullParser.getName();
                    if (!"KeyboardLayoutSet".equals(name2)) {
                        throw new XmlParseUtils.b(xmlPullParser, name2, "KeyboardLayoutSet");
                    }
                    return;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        private void m6743b(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
            TypedArray typedArrayObtainAttributes = this.f5566c.obtainAttributes(Xml.asAttributeSet(xmlPullParser), C1123a.a.KeyboardLayoutSet_Element);
            try {
                XmlParseUtils.checkAttributeExists(typedArrayObtainAttributes, 1, "elementName", "Element", xmlPullParser);
                XmlParseUtils.checkAttributeExists(typedArrayObtainAttributes, 0, "elementKeyboard", "Element", xmlPullParser);
                XmlParseUtils.checkEndTag("Element", xmlPullParser);
                b bVar = new b();
                int i = typedArrayObtainAttributes.getInt(1, 0);
                bVar.f5568a = typedArrayObtainAttributes.getResourceId(0, 0);
                bVar.f5569b = typedArrayObtainAttributes.getBoolean(2, false);
                this.f5567d.mKeyboardLayoutSetElementIdToParamsMap.put(i, bVar);
            } finally {
                typedArrayObtainAttributes.recycle();
            }
        }

        /* JADX INFO: renamed from: c */
        private void m6744c(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
            TypedArray typedArrayObtainAttributes = this.f5566c.obtainAttributes(Xml.asAttributeSet(xmlPullParser), C1123a.a.KeyboardLayoutSet_Feature);
            try {
                int i = typedArrayObtainAttributes.getInt(0, 14);
                XmlParseUtils.checkEndTag("Feature", xmlPullParser);
                m6749a(i);
            } finally {
                typedArrayObtainAttributes.recycle();
            }
        }

        /* JADX INFO: renamed from: a */
        private static int m6740a(EditorInfo editorInfo) {
            int i = editorInfo.inputType;
            int i2 = i & 4080;
            switch (i & 15) {
                case 1:
                    if (C0902v.m5767a(i2)) {
                        return 2;
                    }
                    if (i2 == 16) {
                        return 1;
                    }
                    if (i2 == 64) {
                        return KeyboardLayoutSet.mLowerRightCornerIsEnter ? 9 : 3;
                    }
                    if (i2 == 176) {
                        return 0;
                    }
                    if (i2 == 112) {
                        return 10;
                    }
                    return (C0902v.m5772e(i) || C0902v.m5773f(i)) ? 11 : 0;
                case 2:
                    return 5;
                case 3:
                    return 4;
                case 4:
                    if (i2 != 16) {
                        return i2 != 32 ? 8 : 7;
                    }
                    return 6;
                default:
                    return 0;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m6738e() {
        return this.mParams.mKeyboardLayoutSetElementIdToParamsMap.get(100) != null;
    }

    /* JADX INFO: renamed from: b */
    public void m6736b(int i) {
        this.f5562e = i;
    }

    /* JADX INFO: renamed from: c */
    private void m6730c(int i) {
        if (i != 38) {
            switch (i) {
                case 5:
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    this.mParams.f5579i = Settings.m5008d();
                    break;
            }
        }
        this.mParams.f5579i = false;
    }

    /* JADX INFO: renamed from: f */
    public Params getmParams() {
        return this.mParams;
    }
}
