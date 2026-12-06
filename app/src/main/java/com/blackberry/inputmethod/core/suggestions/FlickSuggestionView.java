package com.blackberry.inputmethod.core.suggestions;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.os.SystemClock;
import android.support.v7.widget.AppCompatTextView;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.blackberry.inputmethod.core.C0732s;
import com.blackberry.inputmethod.core.EnumC0690f;
import com.blackberry.inputmethod.core.SuggestedWords;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.settings.SettingsValues;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.core.utils.C0863ad;
import com.blackberry.inputmethod.core.utils.C0891k;
import com.blackberry.inputmethod.core.utils.ScriptUtils;
import com.blackberry.inputmethod.core.utils.StringUtils;
import com.blackberry.inputmethod.keyboard.Key;
import com.blackberry.inputmethod.keyboard.Keyboard;
import com.blackberry.inputmethod.keyboard.KeyboardSwitcher;
import com.blackberry.inputmethod.keyboard.MainKeyboardView;
import com.blackberry.inputmethod.tutorial.C1105m;
import com.blackberry.inputmethod.tutorial.C1113q;
import com.blackberry.keyboard.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class FlickSuggestionView extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    private static final String f4268a = "FlickSuggestionView";

    /* JADX INFO: renamed from: b */
    private float f4269b;

    /* JADX INFO: renamed from: c */
    private float f4270c;

    /* JADX INFO: renamed from: d */
    private float mFlickPredictionMinimumHorizontalWordDistance;

    /* JADX INFO: renamed from: e */
    private float mFlickPredictionMinimumVerticalWordDistance;

    /* JADX INFO: renamed from: f */
    private final int mFlickSuggestionDefaultTextColor;

    /* JADX INFO: renamed from: g */
    private final int mFlickSuggestionPredictionColor;

    /* JADX INFO: renamed from: h */
    private final int mFlickSuggestionShadowColor;

    /* JADX INFO: renamed from: i */
    private final float mFlickPredictionLetterSize;

    /* JADX INFO: renamed from: j */
    private final float mFlickPredictionMinimumHorizontalWordDistanceFactor;

    /* JADX INFO: renamed from: k */
    private final float mFlickPredictionMinimumVerticalWordDistanceFactor;

    /* JADX INFO: renamed from: l */
    private final float mFlickPredictionHorizontalOffsetFactor;

    /* JADX INFO: renamed from: m */
    private final float mFlickPredictionTextVerticalPaddingFactor;

    /* JADX INFO: renamed from: n */
    private final float mFlickPredictionShadowRadius;

    /* JADX INFO: renamed from: o */
    private final ForegroundColorSpan f4282o;

    /* JADX INFO: renamed from: p */
    private final ForegroundColorSpan f4283p;

    /* JADX INFO: renamed from: q */
    private ArrayList<C0826b> f4284q;

    /* JADX INFO: renamed from: r */
    private int f4285r;

    /* JADX INFO: renamed from: s */
    private boolean f4286s;

    /* JADX INFO: renamed from: t */
    private MainKeyboardView f4287t;

    /* JADX INFO: renamed from: u */
    private SuggestedWords f4288u;

    /* JADX INFO: renamed from: v */
    private long f4289v;

    /* JADX INFO: renamed from: w */
    private C0838c f4290w;

    /* JADX INFO: renamed from: x */
    private InterfaceC0825a f4291x;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.suggestions.FlickSuggestionView$a */
    public interface InterfaceC0825a {
        /* JADX INFO: renamed from: a */
        void mo4060a(SuggestedWords.SuggestedWordInfo suggestedWordInfo, EnumC0690f enumC0690f);
    }

    public FlickSuggestionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4269b = 0.0f;
        this.f4270c = 0.0f;
        this.mFlickPredictionMinimumHorizontalWordDistance = 0.0f;
        this.mFlickPredictionMinimumVerticalWordDistance = 0.0f;
        this.f4284q = new ArrayList<>();
        this.f4285r = 0;
        this.f4288u = SuggestedWords.EMPTY;
        Resources resources = context.getResources();
        this.mFlickSuggestionDefaultTextColor = resources.getColor(R.color.flick_suggestion_default_text_color);
        this.mFlickSuggestionPredictionColor = resources.getColor(R.color.flick_suggestion_prediction_color);
        this.mFlickSuggestionShadowColor = resources.getColor(R.color.flick_suggestion_shadow_color);
        this.mFlickPredictionLetterSize = resources.getDimension(R.dimen.config_flick_prediction_letter_size);
        this.mFlickPredictionMinimumHorizontalWordDistanceFactor = resources.getFraction(R.fraction.config_flick_prediction_minimum_horizontal_word_distance_factor, 1, 1);
        this.mFlickPredictionMinimumVerticalWordDistanceFactor = resources.getFraction(R.fraction.config_flick_prediction_minimum_vertical_word_distance_factor, 1, 1);
        this.mFlickPredictionHorizontalOffsetFactor = resources.getFraction(R.fraction.config_flick_prediction_horizontal_offset_factor, 1, 1);
        this.mFlickPredictionTextVerticalPaddingFactor = resources.getFraction(R.fraction.config_flick_prediction_text_vertical_padding_factor, 1, 1);
        this.mFlickPredictionShadowRadius = resources.getDimension(R.dimen.config_flick_prediction_shadow_radius);
        this.mFlickPredictionMinimumHorizontalWordDistance = resources.getDimension(R.dimen.config_flick_prediction_minimum_horizontal_word_distance);
        this.mFlickPredictionMinimumVerticalWordDistance = resources.getDimension(R.dimen.config_flick_prediction_minimum_vertical_word_distance);
        this.f4282o = new ForegroundColorSpan(this.mFlickSuggestionDefaultTextColor);
        this.f4283p = new ForegroundColorSpan(this.mFlickSuggestionPredictionColor);
        for (int i = 0; i < 7; i++) {
            C0826b c0826b = new C0826b(context);
            this.f4284q.add(c0826b);
            addView(c0826b);
        }
        this.f4290w = new C0838c(context, attributeSet);
    }

    /* JADX INFO: renamed from: a */
    public void m5296a(InterfaceC0825a interfaceC0825a, MainKeyboardView mainKeyboardView) {
        this.f4291x = interfaceC0825a;
        this.f4287t = mainKeyboardView;
    }

    private Keyboard getKeyboard() {
        return KeyboardSwitcher.getInstance().getMainKeyboardView().getKeyboard();
    }

    /* JADX INFO: renamed from: c */
    private boolean m5281c() {
        Keyboard keyboard = getKeyboard();
        return keyboard != null && keyboard.mId.m6709a();
    }

    /* JADX INFO: renamed from: d */
    private boolean m5283d() {
        Keyboard keyboard = getKeyboard();
        return keyboard != null && keyboard.mId.m6710b();
    }

    /* JADX INFO: renamed from: e */
    private boolean m5285e() {
        Keyboard keyboard = getKeyboard();
        return keyboard != null && keyboard.mId.m6711c();
    }

    /* JADX INFO: renamed from: f */
    private boolean m5287f() {
        return m5281c() || m5283d() || (C0863ad.m5554i() && C0863ad.m5541a(getContext()) && m5285e());
    }

    /* JADX INFO: renamed from: g */
    private boolean m5289g() {
        return Settings.getInstance().getCurrent().f4047J;
    }

    /* JADX INFO: renamed from: h */
    private boolean m5290h() {
        return KeyboardSwitcher.getInstance().m6786P();
    }

    /* JADX INFO: renamed from: i */
    private boolean m5291i() {
        SettingsValues current = Settings.getInstance().getCurrent();
        return current.f4046I && current.f4045H;
    }

    /* JADX INFO: renamed from: j */
    private boolean m5292j() {
        return Settings.getInstance().getCurrent().m5185g();
    }

    /* JADX INFO: renamed from: a */
    public void m5297a(String str) {
        m5295a(SuggestedWords.EMPTY, this.f4286s);
    }

    /* JADX INFO: renamed from: a */
    public void m5298a(boolean z) {
        Keyboard keyboard;
        this.f4269b = this.mFlickPredictionMinimumHorizontalWordDistance;
        this.f4270c = this.mFlickPredictionMinimumVerticalWordDistance;
        if (this.f4290w.m5358b()) {
            this.f4290w.m5359c();
        }
        if (m5287f() && (keyboard = getKeyboard()) != null) {
            Key key = keyboard.getSortedKeys().get(1);
            this.f4269b = key.m6215aa() * this.mFlickPredictionMinimumHorizontalWordDistanceFactor;
            this.f4270c = key.m6215aa() * this.mFlickPredictionMinimumVerticalWordDistanceFactor;
        }
        if (z) {
            return;
        }
        m5295a(this.f4288u, this.f4286s);
    }

    /* JADX INFO: renamed from: a */
    public void m5293a() {
        m5300b();
        this.f4288u = SuggestedWords.EMPTY;
    }

    /* JADX INFO: renamed from: b */
    public void m5300b() {
        if (this.f4287t == null) {
            return;
        }
        setVisibility(8);
        for (int i = 0; i < this.f4285r; i++) {
            this.f4284q.get(i).setVisibility(8);
        }
        this.f4285r = 0;
        this.f4287t.m6305a("");
    }

    /* JADX INFO: renamed from: a */
    public void m5295a(SuggestedWords suggestedWords, boolean z) {
        MainKeyboardView mainKeyboardView = this.f4287t;
        if (mainKeyboardView != null && mainKeyboardView.getX() == 0.0f) {
            m5293a();
            this.f4286s = z;
            Keyboard keyboard = this.f4287t.getKeyboard();
            if (keyboard == null) {
                return;
            }
            if (suggestedWords == null || suggestedWords.size() > 0) {
                this.f4288u = suggestedWords;
                if (m5287f() && m5291i() && !m5290h()) {
                    m5277b(this.f4288u, keyboard);
                } else {
                    if (m5290h()) {
                        return;
                    }
                    m5272a(this.f4288u, keyboard);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m5272a(SuggestedWords suggestedWords, Keyboard keyboard) {
        if (suggestedWords.mTypedWord != null && suggestedWords.mWillAutoCorrect) {
            Key keyM6604b = keyboard.getKey(32);
            if (keyM6604b != null) {
                this.f4287t.m6305a(suggestedWords.mo4284a(1));
                if (m5292j()) {
                    return;
                }
                String strMo4284a = suggestedWords.mo4284a(0);
                this.f4284q.get(this.f4285r).m5303a(0, (keyM6604b.m6204Z() / 2) + keyM6604b.mo6216ab(), keyM6604b.mo6217ac(), true, strMo4284a, strMo4284a);
                this.f4284q.get(this.f4285r).setVisibility(0);
                this.f4285r = 1;
                setVisibility(0);
                return;
            }
            return;
        }
        this.f4287t.m6305a("");
    }

    /* JADX INFO: renamed from: b */
    private static int[] m5278b(String str) {
        if (!TextUtils.isEmpty(str) && ScriptUtils.isLetterPartOfScript(str.charAt(0), 8)) {
            str = C0732s.m4875a().decodeHangul(str, true);
        }
        return StringUtils.toCodePointArray(str, 0, str.length());
    }

    /* JADX INFO: renamed from: b */
    private void m5277b(SuggestedWords suggestedWords, Keyboard keyboard) {
        String typedWord = "";
        ArrayList<Integer> usedKeyCodes = new ArrayList<>();
        int typedWordIndex;
        if (suggestedWords.mTypedWord != null) {
            typedWord = suggestedWords.mo4284a(0).toString();
            typedWordIndex = 0;
        } else {
            typedWordIndex = -1;
        }
        int[] typedCodes = m5278b(typedWord);
        int typedLength = typedCodes.length;
        int autoCorrectionIndex;
        if (suggestedWords.mWillAutoCorrect) {
            this.f4287t.m6305a(suggestedWords.mo4284a(1).toString());
            autoCorrectionIndex = 1;
        } else {
            this.f4287t.m6305a("");
            autoCorrectionIndex = -1;
        }
        boolean typedWordShown = false;
        int placedCount = 0;
        for (int i = 0; i < suggestedWords.size(); i++) {
            if (suggestedWords.getInfo(i).isKindOf(11)) {
                continue;
            }
            String word = suggestedWords.mo4284a(i);
            int[] codes = m5278b(word);
            int length = codes.length;
            boolean matchesTyped = typedCodes.length != 0 && word.startsWith(typedWord);
            boolean searchKey = i != autoCorrectionIndex && length > 1 && placedCount < 5;
            Key key = null;
            int keyCode = -1;
            if (i == typedWordIndex) {
                if (autoCorrectionIndex >= 0 && autoCorrectionIndex != typedWordIndex) {
                    key = keyboard.getKey(32);
                    keyCode = 32;
                }
                searchKey = false;
                typedWordShown = true;
            }
            if (searchKey) {
                int spaces = 0;
                int fallbackCode = -1;
                for (int j = 0; j < length; j++) {
                    int c = codes[j];
                    int k = j - spaces;
                    if (k < typedLength && c != typedCodes[k]) {
                        if (c == 32) {
                            spaces++;
                        }
                        matchesTyped = false;
                    }
                    if (c == 32) {
                        if (j != length - 1) {
                            continue;
                        }
                        if (autoCorrectionIndex < 0) {
                            key = keyboard.getKey(32);
                            keyCode = 32;
                        }
                        break;
                    }
                    key = keyboard.m6607c(c);
                    if (key == null) {
                        continue;
                    }
                    int codeOfKey = key.m6232c();
                    if (k >= typedLength) {
                        if (!usedKeyCodes.contains(Integer.valueOf(codeOfKey))) {
                            keyCode = codeOfKey;
                        }
                        break;
                    }
                    int candidate;
                    boolean differs;
                    if (typedCodes[k] != c) {
                        candidate = codeOfKey;
                        differs = true;
                    } else {
                        differs = j == length - 1 && spaces > 0;
                        if (!differs) {
                            candidate = codeOfKey;
                        } else if (fallbackCode >= 0) {
                            candidate = fallbackCode;
                        } else if (autoCorrectionIndex < 0) {
                            candidate = 32;
                        } else {
                            candidate = codeOfKey;
                            differs = false;
                        }
                    }
                    if (differs) {
                        if (length - spaces <= typedLength) {
                            if (!usedKeyCodes.contains(Integer.valueOf(candidate))) {
                                keyCode = candidate;
                            }
                            break;
                        }
                        if (fallbackCode >= 0) {
                            candidate = fallbackCode;
                        }
                    } else {
                        candidate = fallbackCode;
                    }
                    fallbackCode = candidate;
                }
            }
            if (keyCode >= 0 && key != null) {
                this.f4284q.get(this.f4285r).m5303a(i, key.mo6216ab() + (key.m6204Z() / 2), key.mo6217ac(), matchesTyped, word, typedWord);
                boolean show = i == typedWordIndex;
                if (!show && !m5274a(this.f4284q.get(this.f4285r))) {
                    show = true;
                }
                if (show) {
                    usedKeyCodes.add(Integer.valueOf(keyCode));
                    this.f4284q.get(this.f4285r).setVisibility(0);
                    this.f4285r++;
                    if (i != typedWordIndex) {
                        placedCount++;
                    }
                    if (placedCount == 5 && (typedWordIndex < 0 || typedWordShown)) {
                        break;
                    }
                }
            }
        }
        if (keyboard.getKey(46) != null && !usedKeyCodes.contains(Integer.valueOf(46))) {
            m5273a(suggestedWords, keyboard, typedWord);
        }
        if (this.f4285r > 0) {
            setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m5273a(SuggestedWords suggestedWords, Keyboard keyboard, String str) {
        Key keyM6604b;
        String strMo4284a;
        if (this.f4285r <= 0 || !m5289g() || (keyM6604b = keyboard.getKey(46)) == null) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= suggestedWords.size()) {
                strMo4284a = null;
                break;
            } else {
                if (suggestedWords.getInfo(i).isKindOf(11)) {
                    strMo4284a = suggestedWords.mo4284a(i);
                    break;
                }
                i++;
            }
        }
        if (strMo4284a != null) {
            this.f4284q.get(this.f4285r).m5303a(i, keyM6604b.mo6216ab() + (keyM6604b.m6204Z() / 2), keyM6604b.mo6217ac(), false, strMo4284a, str);
            if (m5274a(this.f4284q.get(this.f4285r))) {
                return;
            }
            this.f4284q.get(this.f4285r).setVisibility(0);
            this.f4285r++;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m5274a(C0826b c0826b) {
        if (this.f4285r <= 0) {
            return false;
        }
        float y = c0826b.getY() + c0826b.getMeasuredHeight();
        float x = c0826b.getX() + c0826b.getMeasuredWidth();
        float f = this.f4269b * this.mFlickPredictionHorizontalOffsetFactor;
        for (int i = 0; i < this.f4285r; i++) {
            C0826b c0826b2 = this.f4284q.get(i);
            float y2 = c0826b2.getY() - this.f4270c;
            if (c0826b2.getY() + c0826b2.getMeasuredHeight() + this.f4270c >= c0826b.getY() && y2 <= y) {
                float x2 = c0826b2.getX() - this.f4269b;
                if (c0826b2.getX() + c0826b2.getMeasuredWidth() + this.f4269b >= c0826b.getX() && x2 <= x) {
                    float x3 = c0826b2.getX() + (c0826b2.getMeasuredWidth() / 2.0f);
                    float x4 = c0826b.getX() + (c0826b.getMeasuredWidth() / 2.0f);
                    if (Math.abs(c0826b2.getY() - c0826b.getY()) > this.f4270c && Math.abs(x3 - x4) > f) {
                        C0861ab.m5530b(f4268a, "\"" + ((Object) c0826b.getText()) + "\" and \"" + ((Object) c0826b2.getText()) + "\" are not in the same column.");
                    } else {
                        C0861ab.m5530b(f4268a, "\"" + ((Object) c0826b.getText()) + "\" and \"" + ((Object) c0826b2.getText()) + "\" are colliding. Remove: \"" + ((Object) c0826b.getText()) + "\"");
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private int m5275b(float f, float f2, float f3) {
        int[] iArr = new int[2];
        this.f4287t.getLocationInWindow(iArr);
        float f4 = f + iArr[0];
        float f5 = f2 + iArr[1];
        float f6 = f3 + 1.0f;
        int i = -1;
        for (int i2 = 0; i2 < this.f4285r; i2++) {
            float y = this.f4284q.get(i2).getY() + (this.f4284q.get(i2).getMeasuredHeight() * this.mFlickPredictionTextVerticalPaddingFactor);
            if (y <= f5) {
                float fM5698a = C0891k.m5698a(f4, f5, this.f4284q.get(i2).getX(), y, this.f4284q.get(i2).getMeasuredWidth(), this.f4284q.get(i2).getMeasuredHeight());
                if (fM5698a < f6) {
                    i = i2;
                    f6 = fM5698a;
                }
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: a */
    public boolean m5299a(float f, float f2, float f3) {
        int iM5275b;
        int iM5302a;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (jUptimeMillis < this.f4289v + 200 || (iM5275b = m5275b(f, f2, f3)) < 0 || (iM5302a = this.f4284q.get(iM5275b).m5302a()) >= this.f4288u.size()) {
            return false;
        }
        this.f4289v = jUptimeMillis;
        this.f4291x.mo4060a(this.f4288u.getInfo(iM5302a), EnumC0690f.SOFTWARE);
        this.f4284q.get(iM5275b).setVisibility(4);
        this.f4290w.m5356a(this.f4284q.get(iM5275b), this.mFlickSuggestionPredictionColor, getParent());
        C1113q c1113qM7839m = C1105m.m7822a().m7839m(getContext());
        if (c1113qM7839m == null) {
            return true;
        }
        c1113qM7839m.m7896b(getContext());
        return true;
    }

    /* JADX INFO: renamed from: c */
    private void m5280c(float f, float f2) {
        C1113q c1113qM7839m;
        if (this.f4287t.mo6325k() || (c1113qM7839m = C1105m.m7822a().m7839m(getContext())) == null || m5275b(f, f2, 0.0f) <= -1) {
            return;
        }
        c1113qM7839m.m7893a(getContext());
    }

    /* JADX INFO: renamed from: a */
    public void m5294a(float f, float f2) {
        m5280c(f, f2);
    }

    /* JADX INFO: renamed from: b */
    public void m5301b(float f, float f2) {
        m5280c(f, f2);
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.suggestions.FlickSuggestionView$b */
    private class C0826b extends AppCompatTextView {

        /* JADX INFO: renamed from: c */
        private int f4293c;

        /* JADX INFO: renamed from: d */
        private SpannableStringBuilder f4294d;

        public C0826b(Context context) {
            super(context);
            setVisibility(8);
            setTextSize(0, FlickSuggestionView.this.mFlickPredictionLetterSize);
            this.f4294d = new SpannableStringBuilder();
        }

        /* JADX INFO: renamed from: a */
        public int m5302a() {
            return this.f4293c;
        }

        /* JADX INFO: renamed from: a */
        public void m5303a(int i, int i2, int i3, boolean z, String str, String str2) {
            this.f4293c = i;
            int[] iArr = new int[2];
            FlickSuggestionView.this.f4287t.getLocationInWindow(iArr);
            this.f4294d.clear();
            this.f4294d.clearSpans();
            this.f4294d.append((CharSequence) str);
            if (z) {
                if (FlickSuggestionView.this.getCurrentKeyboardLocale().equals("hi")) {
                    this.f4294d.setSpan(FlickSuggestionView.this.f4282o, 0, str.length(), 17);
                } else {
                    this.f4294d.setSpan(FlickSuggestionView.this.f4282o, 0, str2.length(), 17);
                    this.f4294d.setSpan(FlickSuggestionView.this.f4283p, str2.length(), str.length(), 17);
                }
            } else {
                this.f4294d.setSpan(FlickSuggestionView.this.f4283p, 0, str.length(), 17);
            }
            setText(this.f4294d);
            measure(0, 0);
            setX(i2 - (getMeasuredWidth() / 2));
            setY((i3 + iArr[1]) - (getMeasuredHeight() * FlickSuggestionView.this.mFlickPredictionTextVerticalPaddingFactor));
            int width = iArr[0] + FlickSuggestionView.this.f4287t.getWidth();
            if (getX() < iArr[0]) {
                setX(iArr[0]);
            } else if (getX() + getMeasuredWidth() > width) {
                setX(width - getMeasuredWidth());
            }
            setShadowLayer(FlickSuggestionView.this.mFlickPredictionShadowRadius, 0.0f, 0.0f, FlickSuggestionView.this.mFlickSuggestionShadowColor);
        }

        @Override // android.widget.TextView, android.view.View
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
        }
    }

    public String getCurrentKeyboardLocale() {
        Settings settings = this.f4287t.getmSettings();
        return settings != null ? settings.getCurrent().mLocale.getLanguage() : "";
    }
}
