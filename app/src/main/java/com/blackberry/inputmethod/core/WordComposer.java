package com.blackberry.inputmethod.core;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import com.blackberry.inputmethod.core.utils.C0860aa;
import com.blackberry.inputmethod.core.utils.C0887g;
import com.blackberry.inputmethod.core.utils.ScriptUtils;
import com.blackberry.inputmethod.core.utils.StringUtils;
import com.blackberry.inputmethod.p059e.C0914a;
import com.blackberry.nuanceshim.NuanceSDK;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.ag */
/* JADX INFO: loaded from: classes.dex */
public final class WordComposer {

    /* JADX INFO: renamed from: A */
    private static final HashMap<String, Class<? extends InterfaceC0673c>> f3413A;

    /* JADX INFO: renamed from: a */
    private static final Map<Character, Character> f3414a = new HashMap();

    /* JADX INFO: renamed from: b */
    private static final Map<Character, Character> f3415b;

    /* JADX INFO: renamed from: d */
    private String f3417d;

    /* JADX INFO: renamed from: f */
    private String f3419f;

    /* JADX INFO: renamed from: g */
    private int f3420g;

    /* JADX INFO: renamed from: h */
    private SuggestedWords.SuggestedWordInfo mAutoCorrection;

    /* JADX INFO: renamed from: i */
    private boolean mIsResumed;

    /* JADX INFO: renamed from: j */
    private int f3423j;

    /* JADX INFO: renamed from: k */
    private int f3424k;

    /* JADX INFO: renamed from: l */
    private String f3425l;

    /* JADX INFO: renamed from: m */
    private String f3426m;

    /* JADX INFO: renamed from: n */
    private boolean mIsBatchMode;

    /* JADX INFO: renamed from: o */
    private String mRejectedBatchModeSuggestion;

    /* JADX INFO: renamed from: p */
    private boolean f3429p;

    /* JADX INFO: renamed from: q */
    private int mCapsCount;

    /* JADX INFO: renamed from: r */
    private int mDigitsCount;

    /* JADX INFO: renamed from: s */
    private int mCapitalizedMode;

    /* JADX INFO: renamed from: t */
    private a f3433t;

    /* JADX INFO: renamed from: u */
    private a f3434u;

    /* JADX INFO: renamed from: v */
    private int mCodePointSize;

    /* JADX INFO: renamed from: w */
    private int mCursorPositionWithinWord;

    /* JADX INFO: renamed from: x */
    private boolean mIsOnlyFirstCharCapitalized;

    /* JADX INFO: renamed from: y */
    private InterfaceC0673c f3438y;

    /* JADX INFO: renamed from: z */
    private NuanceSDK f3439z;

    /* JADX INFO: renamed from: c */
    private SpannableStringBuilder f3416c = new SpannableStringBuilder();

    /* JADX INFO: renamed from: e */
    private C0697m f3418e = new C0697m(48);

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.ag$a */
    public enum a {
        NOT_INITIALIZED,
        FALSE,
        TRUE
    }

    static {
        f3414a.put((char) 19968, (char) 1);
        f3414a.put((char) 20008, (char) 2);
        f3414a.put((char) 20031, (char) 3);
        f3414a.put((char) 20022, (char) 4);
        f3414a.put((char) 20059, (char) 5);
        f3414a.put('*', (char) 6);
        f3415b = new HashMap();
        f3415b.put((char) 65287, Character.valueOf(NuanceSDK.ET9CPSYLLABLEDELIMITER));
        f3415b.put((char) 25163, 'Q');
        f3415b.put((char) 30000, 'W');
        f3415b.put((char) 27700, 'E');
        f3415b.put((char) 21475, 'R');
        f3415b.put((char) 24319, 'T');
        f3415b.put((char) 21340, 'Y');
        f3415b.put((char) 23665, 'U');
        f3415b.put((char) 25096, 'I');
        f3415b.put((char) 20154, 'O');
        f3415b.put((char) 24515, 'P');
        f3415b.put((char) 26085, 'A');
        f3415b.put((char) 23608, 'S');
        f3415b.put((char) 26408, 'D');
        f3415b.put((char) 28779, 'F');
        f3415b.put((char) 22303, 'G');
        f3415b.put((char) 31481, 'H');
        f3415b.put((char) 21313, 'J');
        f3415b.put((char) 22823, 'K');
        f3415b.put((char) 20013, 'L');
        f3415b.put((char) 37325, 'Z');
        f3415b.put((char) 38627, 'X');
        f3415b.put((char) 37329, 'C');
        f3415b.put((char) 22899, 'V');
        f3415b.put((char) 26376, 'B');
        f3415b.put((char) 24339, 'N');
        f3415b.put((char) 19968, 'M');
        f3413A = new HashMap<>();
        f3413A.put("VietnameseTelexConverter", C0668ae.class);
        f3413A.put("HangulConverter", C0693i.class);
        f3413A.put("RomajiConverter", C0911z.class);
    }

    public WordComposer(NuanceSDK nuanceSDK) {
        this.f3439z = nuanceSDK;
        this.f3416c.clear();
        m4339a((String) null, 0);
        this.mIsResumed = false;
        this.f3423j = -1;
        this.f3424k = 0;
        this.mIsBatchMode = false;
        this.mCursorPositionWithinWord = 0;
        this.mRejectedBatchModeSuggestion = null;
        this.f3429p = false;
        m4320b(false);
        this.f3438y = null;
    }

    /* JADX INFO: renamed from: a */
    public synchronized boolean m4343a() {
        return this.f3438y != null;
    }

    /* JADX INFO: renamed from: a */
    public void m4335a(AbstractC0679d abstractC0679d) {
        this.f3438y = abstractC0679d;
    }

    /* JADX INFO: renamed from: b */
    public synchronized InterfaceC0673c.b m4344b() {
        return this.f3438y != null ? this.f3438y.mo4305b() : InterfaceC0673c.b.NOT_DEFINED;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m4338a(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f3417d = "";
            this.f3438y = null;
            return;
        }
        if (!str.equals(this.f3417d)) {
            this.f3417d = str;
            try {
                try {
                    this.f3438y = f3413A.get(this.f3417d).newInstance();
                } catch (IllegalAccessException e) {
                    throw new RuntimeException("Unable to instantiate converter: " + str, e);
                }
            } catch (InstantiationException e2) {
                throw new RuntimeException("Unable to instantiate converter: " + str, e2);
            } catch (NullPointerException e3) {
                throw new RuntimeException("Converter " + str + " is requested, but it is not listed in IME", e3);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m4347c() {
        this.f3416c.clear();
        this.f3418e.m4693a();
        if (this.f3438y != null) {
            this.f3438y.mo4302a();
        }
        m4339a((String) null, 0);
        this.mCapsCount = 0;
        this.mDigitsCount = 0;
        this.mIsOnlyFirstCharCapitalized = false;
        this.mIsResumed = false;
        this.mIsBatchMode = false;
        this.mCursorPositionWithinWord = 0;
        this.mRejectedBatchModeSuggestion = null;
        this.f3429p = false;
        this.mAutoCorrection = null;
        this.mCodePointSize = 0;
        this.mCapitalizedMode = 0;
        C0732s.m4875a().setShiftState(0);
        m4320b(false);
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m4349d() {
        if (this.mCursorPositionWithinWord < this.mCodePointSize) {
            int i = this.mCodePointSize;
            int i2 = this.mCursorPositionWithinWord;
            this.f3416c.delete(this.mCursorPositionWithinWord, this.f3416c.length());
            m4320b(true);
            this.f3418e.m4694a(this.mCodePointSize);
        }
    }

    /* JADX INFO: renamed from: b */
    private final synchronized void m4320b(boolean z) {
        int i = this.mCodePointSize;
        a aVar = a.NOT_INITIALIZED;
        this.f3433t = aVar;
        this.f3434u = aVar;
        int length = this.f3416c.length();
        int iCharCount = 0;
        this.mCodePointSize = Character.codePointCount(this.f3416c, 0, length);
        if (z || i > this.mCodePointSize) {
            this.mDigitsCount = 0;
            this.mCapsCount = 0;
            while (iCharCount < length) {
                int iCodePointAt = Character.codePointAt(this.f3416c, iCharCount);
                if (Character.isUpperCase(iCodePointAt)) {
                    this.mCapsCount++;
                } else if (Character.isDigit(iCodePointAt)) {
                    this.mDigitsCount++;
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public synchronized int getCodePointSize() {
        return this.mCodePointSize;
    }

    /* JADX INFO: renamed from: f */
    public synchronized boolean m4353f() {
        return getCodePointSize() == 1;
    }

    /* JADX INFO: renamed from: g */
    public synchronized boolean m4354g() {
        return getCodePointSize() > 0;
    }

    /* JADX INFO: renamed from: h */
    public synchronized boolean m4355h() {
        if (getCodePointSize() > 0) {
            return this.mDigitsCount == this.f3416c.toString().replaceAll("\\s+", "").length();
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public synchronized C0697m m4356i() {
        return this.f3418e;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m4336a(C0914a c0914a) {
        m4337a(c0914a, 0);
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m4337a(C0914a c0914a, int i) {
        int iM4319b;
        boolean z;
        if (c0914a == null) {
            return;
        }
        int length = this.f3416c.length();
        if (-5 == c0914a.f4625c) {
            boolean zM4314I = this.f3438y != null ? m4314I() : false;
            if (zM4314I || length <= 0) {
                z = zM4314I;
                iM4319b = 0;
            } else {
                m4321f(length);
                z = zM4314I;
                iM4319b = -1;
            }
        } else {
            iM4319b = m4319b(c0914a);
            z = false;
        }
        m4320b(false);
        this.mCursorPositionWithinWord = this.mCodePointSize;
        if (this.mCodePointSize == 0) {
            this.mIsOnlyFirstCharCapitalized = false;
        }
        m4317a(c0914a, iM4319b, length);
        m4339a((String) null, 0);
        if (length == 0) {
            this.f3439z.clear();
            if (iM4319b == 1) {
                m4348c(i);
            }
        }
        m4318a(z ? false : true, c0914a, iM4319b);
    }

    /* JADX INFO: renamed from: f */
    private void m4321f(int i) {
        int iCodePointBefore = this.f3416c.toString().codePointBefore(i);
        if (i == 1 && !C0693i.m4663a(iCodePointBefore)) {
            this.f3416c.clear();
            this.f3418e.m4694a(0);
            this.f3439z.clear();
        } else {
            this.f3416c.delete(i - Character.charCount(iCodePointBefore), i);
            this.f3439z.clearOneSymbol();
            C0697m c0697m = this.f3418e;
            c0697m.m4694a(c0697m.m4698b() - 1);
        }
    }

    /* JADX INFO: renamed from: I */
    private boolean m4314I() {
        InterfaceC0673c.a aVarMo4304b = this.f3438y.mo4304b(this.f3416c, this.f3418e, this.f3439z);
        if (aVarMo4304b == null) {
            return false;
        }
        this.f3416c = new SpannableStringBuilder(aVarMo4304b.f3444a);
        if (!this.mIsBatchMode) {
            this.f3418e = aVarMo4304b.f3445b;
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    private int m4319b(C0914a c0914a) {
        CharSequence charSequenceM5933n = c0914a.m5933n();
        int iCodePointCount = Character.codePointCount(charSequenceM5933n, 0, charSequenceM5933n.length());
        if (!TextUtils.isEmpty(charSequenceM5933n)) {
            this.f3416c.append(charSequenceM5933n);
        }
        return iCodePointCount;
    }

    /* JADX INFO: renamed from: a */
    private void m4317a(C0914a c0914a, int i, int i2) {
        boolean z;
        if (i > 0) {
            boolean z2 = false;
            if (this.mIsBatchMode) {
                z = false;
            } else {
                int i3 = c0914a.f4626d;
                int i4 = c0914a.f4627e;
                boolean zM5931l = c0914a.m5931l();
                int iCharCount = i2;
                z = false;
                int i5 = 0;
                while (i5 < i && iCharCount < this.f3416c.length()) {
                    int iCodePointAt = Character.codePointAt(this.f3416c, iCharCount);
                    boolean zIsUpperCase = Character.isUpperCase(iCodePointAt);
                    if (zIsUpperCase) {
                        this.mCapsCount++;
                    }
                    if (Character.isDigit(iCodePointAt)) {
                        this.mDigitsCount++;
                    }
                    this.f3418e.addPointer(iCodePointAt, i3, i4, 0, 0, zM5931l ? 1 : 0);
                    i5++;
                    iCharCount += Character.charCount(iCodePointAt);
                    z = zIsUpperCase;
                }
            }
            if (1 == this.mCodePointSize) {
                this.mIsOnlyFirstCharCapitalized = z;
                return;
            }
            if (this.mIsOnlyFirstCharCapitalized && !z) {
                z2 = true;
            }
            this.mIsOnlyFirstCharCapitalized = z2;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m4318a(boolean z, C0914a c0914a, int i) {
        InterfaceC0673c interfaceC0673c;
        InterfaceC0673c interfaceC0673c2;
        CharSequence charSequenceM5933n = c0914a.m5933n();
        if (i > 0) {
            if (m4344b() == InterfaceC0673c.b.HANGUL && (interfaceC0673c2 = this.f3438y) != null) {
                interfaceC0673c2.mo4303a(charSequenceM5933n, this.f3439z);
            } else if (m4344b() == InterfaceC0673c.b.VIETNAMESE_TELEX && (interfaceC0673c = this.f3438y) != null) {
                interfaceC0673c.mo4303a(charSequenceM5933n, this.f3439z);
            } else {
                int scriptFromSpellCheckerLocale = ScriptUtils.getScriptFromSpellCheckerLocale(this.f3439z.getPrimaryLanguage());
                for (int i2 = 0; i2 < charSequenceM5933n.length(); i2++) {
                    char cCharAt = charSequenceM5933n.charAt(i2);
                    if (this.f3439z.isChineseStrokeMode() && f3414a.containsKey(Character.valueOf(cCharAt))) {
                        this.f3439z.processKeyBySymbol(f3414a.get(Character.valueOf(cCharAt)).charValue());
                    } else if (f3415b.containsKey(Character.valueOf(cCharAt))) {
                        this.f3439z.processKeyBySymbol(f3415b.get(Character.valueOf(cCharAt)).charValue());
                    } else if (scriptFromSpellCheckerLocale == 14 && cCharAt > 127 && cCharAt != 305) {
                        this.f3439z.addExplicitSymb(cCharAt);
                    } else {
                        this.f3439z.processKeyBySymbol(cCharAt);
                    }
                }
            }
        }
        m4322A();
        InterfaceC0673c interfaceC0673c3 = this.f3438y;
        if (interfaceC0673c3 != null && z) {
            this.f3416c = new SpannableStringBuilder(interfaceC0673c3.mo4378a(this.f3416c, this.f3418e, this.f3439z).f3444a);
            m4320b(true);
            this.mCursorPositionWithinWord = this.mCodePointSize;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void setCursorPositionWithinWord(int i) {
        this.mCursorPositionWithinWord = i;
    }

    /* JADX INFO: renamed from: j */
    public synchronized boolean m4357j() {
        return this.mCursorPositionWithinWord != this.mCodePointSize;
    }

    /* JADX INFO: renamed from: b */
    public synchronized boolean moveCursorByAndReturnIfInsideComposingWord(int i) {
        int i2;
        int iCharCount;
        if (this.f3438y != null) {
            this.f3438y.mo4302a();
        }
        int i3 = this.mCursorPositionWithinWord;
        int[] codePointArray = StringUtils.toCodePointArray(this.f3416c);
        if (i >= 0) {
            i2 = i3;
            iCharCount = 0;
            while (iCharCount < i && i2 < this.mCodePointSize) {
                iCharCount += Character.charCount(codePointArray[i2]);
                i2++;
            }
        } else {
            if (i3 > this.mCodePointSize) {
                return false;
            }
            i2 = i3;
            iCharCount = 0;
            while (iCharCount > i && i2 > 0) {
                i2--;
                iCharCount -= Character.charCount(codePointArray[i2]);
            }
        }
        if (iCharCount != i) {
            return false;
        }
        this.mCursorPositionWithinWord = i2;
        return this.mCursorPositionWithinWord != 0;
    }

    /* JADX INFO: renamed from: k */
    public synchronized void m4358k() {
        this.mIsBatchMode = true;
        this.mIsResumed = false;
        this.f3429p = false;
    }

    /* JADX INFO: renamed from: l */
    public synchronized void m4359l() {
        this.mIsResumed = false;
        this.mIsBatchMode = false;
        this.mRejectedBatchModeSuggestion = null;
        this.f3429p = false;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m4342a(int[] iArr, int[] iArr2, int[] iArr3) {
        m4347c();
        int length = iArr.length;
        int length2 = iArr3.length;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= length) {
                break;
            }
            if (i >= length2 || iArr3[i] == 0) {
                z = false;
            }
            m4336a(C0914a.m5908a(iArr[i], C0887g.m5683a(iArr2, i), C0887g.m5691b(iArr2, i), z));
            i++;
        }
        if (m4360m().length() > 0) {
            this.mIsResumed = true;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void setComposingWord(int[] iArr, int[] iArr2) {
        m4342a(iArr, iArr2, new int[0]);
    }

    /* JADX INFO: renamed from: m */
    public synchronized String m4360m() {
        return this.f3416c.toString();
    }

    /* JADX INFO: renamed from: n */
    public synchronized String m4361n() {
        if (this.mCursorPositionWithinWord >= this.mCodePointSize) {
            return m4360m();
        }
        return this.f3416c.subSequence(0, Character.offsetByCodePoints(this.f3416c, 0, this.mCursorPositionWithinWord)).toString();
    }

    /* JADX INFO: renamed from: o */
    public synchronized boolean m4362o() {
        boolean z;
        if (m4354g()) {
            z = this.mIsOnlyFirstCharCapitalized;
        } else {
            z = this.mCapitalizedMode != 0;
        }
        return z;
    }

    /* JADX INFO: renamed from: p */
    public synchronized boolean m4363p() {
        if (getCodePointSize() <= 1) {
            return this.mCapitalizedMode == 7 || this.mCapitalizedMode == 3;
        }
        return this.mCapsCount == getCodePointSize();
    }

    /* JADX INFO: renamed from: q */
    public synchronized boolean m4364q() {
        boolean z;
        z = true;
        if (this.mCapitalizedMode != 5 && this.mCapitalizedMode != 1) {
            z = false;
        }
        return z;
    }

    /* JADX INFO: renamed from: r */
    public synchronized boolean m4365r() {
        return this.mCapsCount > 1;
    }

    /* JADX INFO: renamed from: s */
    public synchronized boolean m4366s() {
        return this.mDigitsCount > 0;
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m4348c(int i) {
        if (this.mCapitalizedMode != i) {
            this.mCapitalizedMode = i;
            this.f3439z.setShiftState(m4315J());
        }
    }

    /* JADX INFO: renamed from: J */
    private int m4315J() {
        int i = this.mCapitalizedMode;
        if (i == 3) {
            return 2;
        }
        if (i == 5) {
            return 1;
        }
        if (i == 7) {
            return 2;
        }
        switch (i) {
            case 0:
                return 0;
            case 1:
                return 1;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: d */
    public synchronized void m4350d(int i) {
        if (!m4354g()) {
            this.mCapitalizedMode = i;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m4339a(String str, int i) {
        this.f3419f = str;
        this.f3420g = i;
    }

    /* JADX INFO: renamed from: t */
    public synchronized String m4367t() {
        return this.f3419f;
    }

    /* JADX INFO: renamed from: u */
    public synchronized int m4368u() {
        return this.f3420g;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void setAutoCorrection(SuggestedWords.SuggestedWordInfo suggestedWordInfo) {
        this.mAutoCorrection = suggestedWordInfo;
    }

    /* JADX INFO: renamed from: v */
    public synchronized SuggestedWords.SuggestedWordInfo getAutoCorrectionOrNull() {
        return this.mAutoCorrection;
    }

    /* JADX INFO: renamed from: w */
    public synchronized boolean m4370w() {
        if (this.f3433t == a.NOT_INITIALIZED) {
            this.f3433t = StringUtils.m5480b(this.f3416c) ? a.TRUE : a.FALSE;
        }
        return this.f3433t == a.TRUE;
    }

    /* JADX INFO: renamed from: x */
    public synchronized boolean m4371x() {
        if (this.f3434u == a.NOT_INITIALIZED) {
            this.f3434u = StringUtils.m5485c(this.f3416c) ? a.TRUE : a.FALSE;
        }
        return this.f3434u == a.TRUE;
    }

    /* JADX INFO: renamed from: y */
    public synchronized boolean getIsResumed() {
        return this.mIsResumed;
    }

    /* JADX INFO: renamed from: z */
    public synchronized void m4373z() {
        this.f3423j = -1;
        this.f3425l = null;
        this.f3426m = null;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m4333a(int i, String str) {
        this.f3423j = i;
        this.f3425l = str;
    }

    /* JADX INFO: renamed from: A */
    public synchronized void m4322A() {
        if (this.f3423j != -1 && this.f3425l != null && this.f3423j == this.f3424k) {
            this.f3426m = this.f3416c.toString();
        }
    }

    /* JADX INFO: renamed from: B */
    public synchronized boolean m4323B() {
        return (this.f3426m == null || this.f3426m.equals(this.f3425l)) ? false : true;
    }

    /* JADX INFO: renamed from: C */
    public int m4324C() {
        return this.f3423j;
    }

    /* JADX INFO: renamed from: D */
    public String m4325D() {
        return this.f3425l;
    }

    /* JADX INFO: renamed from: E */
    public String m4326E() {
        return this.f3426m;
    }

    /* JADX INFO: renamed from: e */
    public void m4352e(int i) {
        this.f3424k = i;
    }

    /* JADX INFO: renamed from: a */
    public synchronized C0713o m4331a(C0713o.a aVar, CharSequence charSequence, String str, PrevWordsInfo prevWordsInfo) {
        C0713o c0713o;
        c0713o = new C0713o(this.f3418e, this.f3416c.toString(), charSequence, str, prevWordsInfo, this.mCapitalizedMode, aVar, false);
        if (aVar != C0713o.a.DECIDED_WORD && aVar != C0713o.a.MANUAL_PICK && aVar != C0713o.a.BATCH_INPUT_WORD) {
            c0713o.m4803a();
        }
        m4347c();
        return c0713o;
    }

    /* JADX INFO: renamed from: a */
    public synchronized C0713o m4330a(C0713o.a aVar, SuggestedWords.SuggestedWordInfo suggestedWordInfo, PrevWordsInfo prevWordsInfo, C0841t c0841t, boolean z) {
        String string;
        int iIndexOf;
        C0713o c0713o;
        if (suggestedWordInfo.f3402i != null) {
            string = suggestedWordInfo.f3402i.spell;
        } else {
            string = this.f3416c.toString();
        }
        if (C0860aa.m5514d()) {
            String inlineWord = this.f3439z.getInlineWord();
            if (!TextUtils.isEmpty(inlineWord)) {
                string = this.f3416c.subSequence(0, this.f3416c.toString().length() - inlineWord.length()).toString();
            }
        }
        String str = suggestedWordInfo.mWord;
        String string2 = str.toString();
        if (!z) {
            c0841t.m5386a();
        }
        c0841t.m5387a(string, string2);
        boolean z2 = string.length() < this.f3416c.length();
        if (z2) {
            Locale locale = Locale.getDefault();
            if (this.f3439z.isCurrLocaleChinese() && suggestedWordInfo.f3402i != null && !TextUtils.isEmpty(suggestedWordInfo.f3402i.spell)) {
                iIndexOf = m4316a(string, suggestedWordInfo);
            } else {
                iIndexOf = this.f3416c.toString().toLowerCase(locale).indexOf(string.toLowerCase(locale)) + string.length();
            }
        } else {
            iIndexOf = -1;
        }
        if (iIndexOf > -1 && this.f3418e.m4698b() > iIndexOf) {
            C0697m c0697mM4701c = this.f3418e.m4701c(iIndexOf);
            String string3 = this.f3416c.toString();
            if (string3.length() > iIndexOf) {
                string3 = string3.substring(0, iIndexOf);
            }
            C0713o c0713o2 = new C0713o(c0697mM4701c, string3, str, "", prevWordsInfo, this.mCapitalizedMode, aVar, z2);
            this.f3418e.m4699b(iIndexOf);
            this.f3416c.delete(0, iIndexOf);
            this.mCodePointSize = this.f3416c.length();
            this.mCursorPositionWithinWord = this.mCodePointSize;
            c0713o = c0713o2;
        } else {
            c0713o = new C0713o(this.f3418e, this.f3416c.toString(), str, "", prevWordsInfo, this.mCapitalizedMode, aVar, z2);
            if (aVar != C0713o.a.DECIDED_WORD && aVar != C0713o.a.MANUAL_PICK && aVar != C0713o.a.BATCH_INPUT_WORD) {
                c0713o.m4803a();
            }
            m4347c();
        }
        return c0713o;
    }

    /* JADX INFO: renamed from: a */
    private synchronized int m4316a(String str, SuggestedWords.SuggestedWordInfo suggestedWordInfo) {
        if (this.f3439z.isChineseStrokeMode()) {
            suggestedWordInfo.f3402i.spell = str + this.f3416c.toString().charAt(str.length());
            return str.length() + 1;
        }
        if (this.f3439z.isChineseCangjieMode()) {
            return suggestedWordInfo.f3402i.spell.length();
        }
        if (this.f3439z.isChineseBPMFMode()) {
            StringBuilder sb = new StringBuilder();
            for (char c : suggestedWordInfo.f3402i.spell.toCharArray()) {
                if (this.f3439z.isBpmfUpperCaseSymbol(c)) {
                    sb.append(this.f3439z.convertBpmfSymbolToLower(c));
                } else {
                    sb.append(c);
                }
            }
            suggestedWordInfo.f3402i.spell = sb.toString();
            return sb.length();
        }
        return this.f3416c.toString().toLowerCase(Locale.getDefault()).indexOf(str.toLowerCase(Locale.getDefault())) + str.length();
    }

    /* JADX INFO: renamed from: F */
    public synchronized boolean getIsBatchMode() {
        return this.mIsBatchMode;
    }

    /* JADX INFO: renamed from: b */
    public synchronized void setRejectedBatchModeSuggestion(String str) {
        this.mRejectedBatchModeSuggestion = str;
    }

    /* JADX INFO: renamed from: G */
    public synchronized String getRejectedBatchModeSuggestion() {
        return this.mRejectedBatchModeSuggestion;
    }

    /* JADX INFO: renamed from: H */
    public synchronized boolean m4329H() {
        return this.f3429p;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m4340a(boolean z) {
        this.f3429p = z;
    }
}
