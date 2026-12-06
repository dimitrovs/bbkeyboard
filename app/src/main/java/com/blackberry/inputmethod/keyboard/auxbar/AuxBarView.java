package com.blackberry.inputmethod.keyboard.auxbar;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.inputmethodservice.Keyboard;
import android.inputmethodservice.KeyboardView;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import com.blackberry.inputmethod.accessibility.C0619g;
import com.blackberry.keyboard.R;
import com.google.common.base.Strings;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class AuxBarView extends KeyboardView {

    /* JADX INFO: renamed from: a */
    private static final String f5250a = "AuxBarView";

    /* JADX INFO: renamed from: j */
    private static String f5251j = "•";

    /* JADX INFO: renamed from: m */
    private static final Paint f5252m = new Paint();

    /* JADX INFO: renamed from: b */
    private int f5253b;

    /* JADX INFO: renamed from: c */
    private int f5254c;

    /* JADX INFO: renamed from: d */
    private int f5255d;

    /* JADX INFO: renamed from: e */
    private Keyboard[] f5256e;

    /* JADX INFO: renamed from: f */
    private int f5257f;

    /* JADX INFO: renamed from: g */
    private int f5258g;

    /* JADX INFO: renamed from: h */
    private List<CharSequence> f5259h;

    /* JADX INFO: renamed from: i */
    private int[] f5260i;

    /* JADX INFO: renamed from: k */
    private int mPageSwitcherActiveColor;

    /* JADX INFO: renamed from: l */
    private int mPageSwitcherInactiveColor;

    /* JADX INFO: renamed from: n */
    private C0619g f5263n;

    static {
        f5252m.setTextAlign(Paint.Align.CENTER);
        f5252m.setAntiAlias(true);
    }

    public AuxBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, Resources.getSystem().getIdentifier("keyboardViewStyle", "attr", "android"));
    }

    public AuxBarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f5253b = -1;
        this.f5254c = 0;
        this.f5255d = 0;
        this.f5256e = null;
        this.f5257f = 0;
        this.f5258g = 0;
        this.f5259h = null;
        this.f5260i = null;
        setVisibility(8);
        setPreviewEnabled(false);
        Resources resources = context.getResources();
        this.mPageSwitcherActiveColor = resources.getColor(R.color.page_switcher_active_color);
        this.mPageSwitcherInactiveColor = resources.getColor(R.color.page_switcher_inactive_color);
    }

    /* JADX INFO: renamed from: a */
    public void m6556a() {
        setVisibility(8);
        requestLayout();
        m6553e();
        this.f5253b = -1;
        this.f5254c = 0;
        this.f5255d = 0;
        this.f5260i = null;
        this.f5256e = null;
    }

    /* JADX INFO: renamed from: a */
    private void m6549a(int i) {
        int i2;
        int i3;
        int size = this.f5257f;
        int i4 = (size - 1) * i;
        int i5 = this.f5258g / size;
        if (this.f5255d <= 1) {
            i2 = size;
            i3 = i5;
        } else if (i4 + size < this.f5259h.size()) {
            i2 = size - 1;
            i3 = i5;
        } else {
            int size2 = this.f5259h.size() - i4;
            i3 = ((this.f5257f - 1) * i5) / size2;
            i2 = size2;
            size = size2 + 1;
        }
        this.f5256e[i] = new Keyboard(getContext(), R.xml.accents_page, Strings.repeat(" ", size), -1, 0);
        int height = this.f5256e[i].getHeight();
        List<Keyboard.Key> keys = this.f5256e[i].getKeys();
        if (size != keys.size()) {
            Log.e(f5250a, "initKeyboard() custom generated keyboard has an inconsistent number of keys");
            size = keys.size();
        }
        int i6 = 0;
        int i7 = 0;
        while (i6 < i2) {
            Keyboard.Key key = keys.get(i6);
            key.text = this.f5259h.get(i4 + i6);
            key.label = " " + ((Object) key.text) + " ";
            key.codes = new int[]{Character.codePointAt(key.label, 0)};
            key.x = i7;
            key.width = i3;
            i6++;
            i7 += i3;
        }
        if (this.f5255d > 1) {
            Keyboard.Key key2 = keys.get(size - 1);
            key2.label = "";
            key2.codes = new int[]{-2};
            int i8 = this.f5258g - i5;
            key2.x = i8;
            key2.width = i5;
            Keyboard.Key key3 = keys.get(size - 2);
            key3.width = i8 - key3.x;
        }
        setKeyboard(this.f5256e[i]);
        onSizeChanged(this.f5258g, height, 0, 0);
    }

    /* JADX INFO: renamed from: b */
    private void m6551b(int i) {
        if (i < 0 || i >= this.f5255d) {
            Log.e(f5250a, "selectKeyboard() index " + i + " not in valid range [ 0, " + this.f5255d + " )");
            return;
        }
        Keyboard keyboard = this.f5256e[i];
        if (keyboard == null) {
            m6549a(i);
            Keyboard keyboard2 = this.f5256e[i];
        } else {
            setKeyboard(keyboard);
        }
        this.f5254c = i;
    }

    /* JADX INFO: renamed from: a */
    public CharSequence m6554a(List<CharSequence> list) {
        this.f5259h = list;
        int size = this.f5259h.size();
        this.f5255d = size == 10 ? 1 : ((size + 10) - 2) / 9;
        int i = this.f5255d;
        if (i > 1) {
            size = ((size + (i * 2)) - 1) / i;
        }
        this.f5257f = size;
        this.f5256e = new Keyboard[this.f5255d];
        this.f5258g = getContext().getResources().getDisplayMetrics().widthPixels;
        m6551b(this.f5254c);
        setVisibility(0);
        return m6552d();
    }

    /* JADX INFO: renamed from: a */
    public void m6557a(int[] iArr) {
        this.f5260i = iArr;
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        this.f5254c = 0;
        setKeyboard(new Keyboard(getContext(), iArr[0]));
        setVisibility(0);
    }

    /* JADX INFO: renamed from: b */
    public boolean m6558b() {
        return getVisibility() == 0;
    }

    /* JADX INFO: renamed from: a */
    public CharSequence m6555a(boolean z) {
        int i;
        if (!m6558b()) {
            return null;
        }
        Keyboard keyboard = getKeyboard();
        if (keyboard == null) {
            Log.e(f5250a, "hoverNext() no keyboard");
            return null;
        }
        List<Keyboard.Key> keys = keyboard.getKeys();
        if (keys == null || keys.isEmpty()) {
            Log.e(f5250a, "hoverNext() no keys");
            return null;
        }
        int i2 = this.f5253b;
        if (i2 == -1) {
            this.f5253b = 0;
        } else {
            if (i2 >= getKeyboard().getKeys().size() || (i = this.f5253b) < 0) {
                Log.e(f5250a, "hoverNext() invoked with invalid mHoveredIndex=" + this.f5253b);
                this.f5253b = -1;
                return m6555a(z);
            }
            if ((z && i < keys.size() - 1) || (!z && this.f5253b > 0)) {
                keys.get(this.f5253b).sticky = false;
                invalidateKey(this.f5253b);
                this.f5253b += z ? 1 : -1;
            }
        }
        Keyboard.Key key = keys.get(this.f5253b);
        if (key == null) {
            Log.e(f5250a, "hoverNext() key " + this.f5253b + " not found");
            return null;
        }
        if (key.codes[0] == -2) {
            return m6559c();
        }
        key.sticky = true;
        invalidateKey(this.f5253b);
        return key.text;
    }

    /* JADX INFO: renamed from: d */
    private CharSequence m6552d() {
        int i = this.f5253b;
        this.f5253b = -1;
        if (!m6558b()) {
            return null;
        }
        Keyboard keyboard = getKeyboard();
        if (keyboard == null) {
            Log.e(f5250a, "updateHoveredText() no keyboard");
            return null;
        }
        List<Keyboard.Key> keys = keyboard.getKeys();
        if (keys == null || keys.isEmpty()) {
            Log.e(f5250a, "updateHoveredText() no keys");
            return null;
        }
        if (i == -1) {
            i = 0;
        }
        if (i < 0 || i >= keys.size()) {
            Log.w(f5250a, "updateHoveredText() invalid index " + i + " not in range [0," + keys.size() + ")");
            i = 0;
        }
        Keyboard.Key key = keys.get(i);
        if (key == null) {
            Log.e(f5250a, "updateHoveredText() key " + i + " not found");
            return null;
        }
        this.f5253b = i;
        key.sticky = true;
        invalidateKey(this.f5253b);
        return key.text;
    }

    public CharSequence getHoveredText() {
        if (!m6558b() || this.f5253b == -1) {
            return null;
        }
        return getKeyboard().getKeys().get(this.f5253b).text;
    }

    /* JADX INFO: renamed from: e */
    private void m6553e() {
        if (getKeyboard() != null) {
            List<Keyboard.Key> keys = getKeyboard().getKeys();
            for (int i = 0; i < keys.size(); i++) {
                keys.get(i).pressed = false;
            }
            invalidateAllKeys();
        }
    }

    @Override // android.inputmethodservice.KeyboardView
    public void setKeyboard(Keyboard keyboard) {
        super.setKeyboard(keyboard);
        if (this.f5263n == null) {
            this.f5263n = new C0619g(this);
        }
        this.f5263n.m3792a(keyboard);
    }

    /* JADX INFO: renamed from: c */
    public CharSequence m6559c() {
        if (!m6558b()) {
            return null;
        }
        int[] iArr = this.f5260i;
        if (iArr != null && iArr.length != 0) {
            this.f5254c = (this.f5254c + 1) % iArr.length;
            setKeyboard(new Keyboard(getContext(), this.f5260i[this.f5254c]));
        } else {
            int i = this.f5255d;
            if (i > 0) {
                m6551b((this.f5254c + 1) % i);
            }
        }
        this.f5253b = -1;
        return m6555a(true);
    }

    @Override // android.inputmethodservice.KeyboardView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        for (Keyboard.Key key : getKeyboard().getKeys()) {
            int paddingLeft = key.x + getPaddingLeft();
            int paddingTop = key.y + getPaddingTop();
            canvas.translate(paddingLeft, paddingTop);
            if (key.codes[0] == -2) {
                m6550a(canvas, key);
            }
            canvas.translate(paddingLeft * (-1), paddingTop * (-1));
        }
    }

    /* JADX INFO: renamed from: a */
    private void m6550a(Canvas canvas, Keyboard.Key key) {
        int[] iArr = this.f5260i;
        int length = iArr == null ? this.f5255d : iArr.length;
        if (length <= 0) {
            return;
        }
        float f = length;
        float f2 = key.height / f;
        f5252m.setTextSize(f2);
        float fMeasureText = f5252m.measureText(f5251j);
        float f3 = (key.height - (f * fMeasureText)) / (length + 1);
        int i = 0;
        while (i < length) {
            f5252m.setColor(this.f5254c == i ? this.mPageSwitcherActiveColor : this.mPageSwitcherInactiveColor);
            int i2 = i + 1;
            canvas.drawText(f5251j, key.width / 2.0f, (i2 * f3) + (i * fMeasureText) + (f2 / 2.0f), f5252m);
            i = i2;
        }
    }

    @Override // android.inputmethodservice.KeyboardView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f5253b != -1 && (motionEvent.getAction() == 0 || motionEvent.getAction() == 9)) {
            getKeyboard().getKeys().get(this.f5253b).sticky = false;
            invalidateKey(this.f5253b);
            this.f5253b = -1;
        }
        return super.onTouchEvent(motionEvent);
    }
}
