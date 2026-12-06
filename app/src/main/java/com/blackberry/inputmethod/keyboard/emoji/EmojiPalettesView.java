package com.blackberry.inputmethod.keyboard.emoji;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.CountDownTimer;
import android.preference.PreferenceManager;
import android.support.v4.view.ViewPager;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TabHost;
import android.widget.TabWidget;
import com.blackberry.inputmethod.core.AudioAndHapticFeedbackManager;
import com.blackberry.inputmethod.core.SubtypeSwitcher;
import com.blackberry.inputmethod.core.inputlogic.C0678e;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.core.utils.C0879at;
import com.blackberry.inputmethod.core.utils.ResourceUtils;
import com.blackberry.inputmethod.keyboard.Key;
import com.blackberry.inputmethod.keyboard.Keyboard;
import com.blackberry.inputmethod.keyboard.KeyboardActionListener;
import com.blackberry.inputmethod.keyboard.KeyboardLayoutSet;
import com.blackberry.inputmethod.keyboard.KeyboardSwitcher;
import com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j;
import com.blackberry.inputmethod.keyboard.internal.KeyVisualAttributes;
import com.blackberry.inputmethod.keyboard.internal.KeyboardIconsSet;
import com.blackberry.inputmethod.p062h.C0933a;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.keyboard.C1123a;
import com.blackberry.keyboard.R;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class EmojiPalettesView extends LinearLayout implements ViewPager.OnPageChangeListener, View.OnClickListener, View.OnTouchListener, TabHost.OnTabChangeListener, EmojiPageKeyboardView.OnKeyEventListener, InterfaceC1012j {

    /* JADX INFO: renamed from: a */
    private static final String f5354a = "EmojiPalettesView";

    /* JADX INFO: renamed from: b */
    private final int f5355b;

    /* JADX INFO: renamed from: c */
    private final int f5356c;

    /* JADX INFO: renamed from: d */
    private final int f5357d;

    /* JADX INFO: renamed from: e */
    private final boolean mCategoryIndicatorEnabled;

    /* JADX INFO: renamed from: f */
    private final int f5359f;

    /* JADX INFO: renamed from: g */
    private final int f5360g;

    /* JADX INFO: renamed from: h */
    private final int f5361h;

    /* JADX INFO: renamed from: i */
    private final int f5362i;

    /* JADX INFO: renamed from: j */
    private final int f5363j;

    /* JADX INFO: renamed from: k */
    private final float f5364k;

    /* JADX INFO: renamed from: l */
    private final float f5365l;

    /* JADX INFO: renamed from: m */
    private final DeleteKeyOnTouchListener mDeleteKeyOnTouchListener;

    /* JADX INFO: renamed from: n */
    private EmojiPalettesAdapter mEmojiPalettesAdapter;

    /* JADX INFO: renamed from: o */
    private final EmojiLayoutParams mEmojiLayoutParams;

    /* JADX INFO: renamed from: p */
    private final KeyboardSwitcher f5369p;

    /* JADX INFO: renamed from: q */
    private ImageButton mDeleteKey;

    /* JADX INFO: renamed from: r */
    private TabHost mTabHost;

    /* JADX INFO: renamed from: s */
    private ViewPager mEmojiPager;

    /* JADX INFO: renamed from: t */
    private int mCurrentPagerPosition;

    /* JADX INFO: renamed from: u */
    private EmojiCategoryPageIndicatorView mEmojiCategoryPageIndicatorView;

    /* JADX INFO: renamed from: v */
    private KeyboardActionListener mKeyboardActionListener;

    /* JADX INFO: renamed from: w */
    private final EmojiCategory mEmojiCategory;

    /* JADX INFO: renamed from: x */
    private final C0940h f5377x;

    /* JADX INFO: renamed from: y */
    private InterfaceC0969b mViewListener;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.emoji.EmojiPalettesView$b */
    public interface InterfaceC0969b {
        /* JADX INFO: renamed from: p */
        void mo4793p();

        /* JADX INFO: renamed from: q */
        void mo4794q();
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    public int getKeyCode() {
        return -11;
    }

    public EmojiPalettesView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.emojiPalettesViewStyle);
    }

    public EmojiPalettesView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mCurrentPagerPosition = 0;
        this.mKeyboardActionListener = KeyboardActionListener.f5539f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1123a.a.KeyboardView, i, R.style.KeyboardView);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        this.f5356c = typedArrayObtainStyledAttributes.getResourceId(2, resourceId);
        this.f5355b = typedArrayObtainStyledAttributes.getResourceId(1, resourceId);
        this.f5357d = typedArrayObtainStyledAttributes.getResourceId(12, resourceId);
        typedArrayObtainStyledAttributes.recycle();
        KeyboardLayoutSet.a aVar = new KeyboardLayoutSet.a(context, null);
        Resources resources = context.getResources();
        this.mEmojiLayoutParams = new EmojiLayoutParams(resources);
        aVar.m6746a(SubtypeSwitcher.getInstance().m4263l());
        aVar.m6745a(ResourceUtils.m5585a(resources), this.mEmojiLayoutParams.f5439c);
        KeyboardLayoutSet keyboardLayoutSetM6751b = aVar.m6751b();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, C1123a.a.EmojiPalettesView, i, R.style.EmojiPalettesView);
        this.mEmojiCategory = new EmojiCategory(PreferenceManager.getDefaultSharedPreferences(context), context, keyboardLayoutSetM6751b, typedArrayObtainStyledAttributes2);
        this.mCategoryIndicatorEnabled = typedArrayObtainStyledAttributes2.getBoolean(2, false);
        this.f5359f = typedArrayObtainStyledAttributes2.getResourceId(1, 0);
        this.f5360g = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
        this.f5361h = typedArrayObtainStyledAttributes2.getColor(4, 0);
        this.f5362i = typedArrayObtainStyledAttributes2.getColor(5, 0);
        this.f5363j = typedArrayObtainStyledAttributes2.getColor(3, 0);
        this.f5364k = typedArrayObtainStyledAttributes2.getFloat(7, 0.0f);
        this.f5365l = typedArrayObtainStyledAttributes2.getFloat(6, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
        this.mDeleteKeyOnTouchListener = new DeleteKeyOnTouchListener(context);
        this.f5377x = C0940h.m6146a(context.getApplicationContext());
        this.f5369p = KeyboardSwitcher.getInstance();
    }

    public void setViewListener(InterfaceC0969b interfaceC0969b) {
        this.mViewListener = interfaceC0969b;
    }

    /* JADX INFO: renamed from: a */
    public void m6632a() {
        this.mViewListener = null;
        setKeyboardActionListener(KeyboardActionListener.f5539f);
        m6634b();
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        super.onMeasure(i, i2);
        int iM5585a = ResourceUtils.m5585a(getContext().getResources()) + getPaddingLeft() + getPaddingRight();
        Keyboard keyboardM6835m = this.f5369p.m6835m();
        if (keyboardM6835m != null && keyboardM6835m.f5308d != 0) {
            i3 = keyboardM6835m.f5308d;
        } else {
            i3 = this.mEmojiLayoutParams.f5438b;
        }
        setMeasuredDimension(iM5585a, i3 + getPaddingTop() + getPaddingBottom());
    }

    /* JADX INFO: renamed from: a */
    private void addTab(TabHost tabHost, int i) {
        TabHost.TabSpec tabSpecNewTabSpec = tabHost.newTabSpec(this.mEmojiCategory.getCategoryName(i, 0));
        tabSpecNewTabSpec.setContent(R.id.emoji_keyboard_dummy);
        ImageView imageView = (ImageView) LayoutInflater.from(getContext()).inflate(R.layout.emoji_keyboard_tab_icon, (ViewGroup) null);
        imageView.setImageResource(this.mEmojiCategory.m6660a(i));
        imageView.setContentDescription(this.mEmojiCategory.m6666b(i));
        tabSpecNewTabSpec.setIndicator(imageView);
        tabHost.addTab(tabSpecNewTabSpec);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mTabHost = (TabHost) findViewById(R.id.emoji_category_tabhost);
        this.mTabHost.setup();
        Iterator<EmojiCategory.a> it = this.mEmojiCategory.getShownCategories().iterator();
        while (it.hasNext()) {
            addTab(this.mTabHost, it.next().f5421a);
        }
        this.mTabHost.setOnTabChangedListener(this);
        TabWidget tabWidget = this.mTabHost.getTabWidget();
        tabWidget.setStripEnabled(this.mCategoryIndicatorEnabled);
        if (this.mCategoryIndicatorEnabled) {
            tabWidget.setBackgroundResource(this.f5359f);
            tabWidget.setLeftStripDrawable(this.f5360g);
            tabWidget.setRightStripDrawable(this.f5360g);
        }
        this.mEmojiPalettesAdapter = new EmojiPalettesAdapter(this.mEmojiCategory, this);
        this.mEmojiPager = (ViewPager) findViewById(R.id.emoji_keyboard_pager);
        this.mEmojiPager.setAdapter(this.mEmojiPalettesAdapter);
        this.mEmojiPager.setOnPageChangeListener(this);
        this.mEmojiPager.setOffscreenPageLimit(0);
        this.mEmojiPager.setPersistentDrawingCache(0);
        this.mEmojiLayoutParams.setPagerProperties(this.mEmojiPager);
        this.mEmojiCategoryPageIndicatorView = (EmojiCategoryPageIndicatorView) findViewById(R.id.emoji_category_page_id_view);
        this.mEmojiCategoryPageIndicatorView.m6617a(this.f5361h, this.f5362i, this.f5363j);
        this.mEmojiCategoryPageIndicatorView.m6615a(this.f5364k, this.f5365l);
        this.mEmojiLayoutParams.m6688a(this.mEmojiCategoryPageIndicatorView);
        setCurrentCategoryId(this.mEmojiCategory.m6664b(), true);
        this.mDeleteKey = (ImageButton) findViewById(R.id.emoji_keyboard_delete);
        this.mDeleteKey.setBackgroundResource(this.f5355b);
        this.mDeleteKey.setTag(-5);
        this.mDeleteKey.setOnTouchListener(this.mDeleteKeyOnTouchListener);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.widget.TabHost.OnTabChangeListener
    public void onTabChanged(String str) {
        AudioAndHapticFeedbackManager.getInstance().performHapticAndAudioFeedback(-21, this);
        int categoryId = this.mEmojiCategory.getCategoryId(str);
        if (isShown()) {
            setTabChanged(true);
        }
        setCurrentCategoryId(categoryId, false);
        m6631c();
    }

    public void setTabChanged(boolean z) {
        this.mEmojiPalettesAdapter.m6691b(z);
    }

    public void setSwitchingToEmoji(boolean z) {
        this.mEmojiPalettesAdapter.m6694d(z);
        this.mEmojiPalettesAdapter.m6692c(false);
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    /* JADX INFO: renamed from: b */
    public void onPageSelected(int i) {
        Pair<Integer, Integer> categoryIdAndPageIdFromPagePosition = this.mEmojiCategory.getCategoryIdAndPageIdFromPagePosition(i);
        setCurrentCategoryId(((Integer) categoryIdAndPageIdFromPagePosition.first).intValue(), false);
        this.mEmojiCategory.m6671e(((Integer) categoryIdAndPageIdFromPagePosition.second).intValue());
        m6631c();
        this.mCurrentPagerPosition = i;
        if (isAttachedToWindow()) {
            this.f5377x.m6162a(C0940h.b.EMOJI, this.mEmojiCategory.getCategoryName(((Integer) categoryIdAndPageIdFromPagePosition.first).intValue(), ((Integer) categoryIdAndPageIdFromPagePosition.second).intValue()));
        }
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    /* JADX INFO: renamed from: a */
    public void onPageScrollStateChanged(int i) {
        if (i == 1) {
            this.mEmojiPalettesAdapter.m6695e();
        }
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    /* JADX INFO: renamed from: a */
    public void onPageScrolled(int i, float f, int i2) {
        this.mEmojiPalettesAdapter.m6696f();
        Pair<Integer, Integer> categoryIdAndPageIdFromPagePosition = this.mEmojiCategory.getCategoryIdAndPageIdFromPagePosition(i);
        int iIntValue = ((Integer) categoryIdAndPageIdFromPagePosition.first).intValue();
        int iM6668c = this.mEmojiCategory.m6668c(iIntValue);
        int iM6664b = this.mEmojiCategory.m6664b();
        int iM6669d = this.mEmojiCategory.m6669d();
        int iM6667c = this.mEmojiCategory.m6667c();
        if (iIntValue == iM6664b) {
            this.mEmojiCategoryPageIndicatorView.setCategoryPageId(iM6668c, ((Integer) categoryIdAndPageIdFromPagePosition.second).intValue(), f);
        } else if (iIntValue > iM6664b) {
            this.mEmojiCategoryPageIndicatorView.setCategoryPageId(iM6667c, iM6669d, f);
        } else if (iIntValue < iM6664b) {
            this.mEmojiCategoryPageIndicatorView.setCategoryPageId(iM6667c, iM6669d, f - 1.0f);
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0) {
            return false;
        }
        Object tag = view.getTag();
        if (!(tag instanceof Integer)) {
            return false;
        }
        this.mKeyboardActionListener.onPressKey(((Integer) tag).intValue(), 0, true);
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof Integer) {
            int iIntValue = ((Integer) tag).intValue();
            this.mKeyboardActionListener.mo4052a(iIntValue, -1, -1, 0L, false);
            this.mKeyboardActionListener.onReleaseKey(iIntValue, false);
        }
    }

    @Override // com.blackberry.inputmethod.keyboard.emoji.EmojiPageKeyboardView.OnKeyEventListener
    /* JADX INFO: renamed from: a */
    public void mo6627a(Key key) {
        this.mKeyboardActionListener.onPressKey(key.m6232c(), 0, true);
    }

    @Override // com.blackberry.inputmethod.keyboard.emoji.EmojiPageKeyboardView.OnKeyEventListener
    /* JADX INFO: renamed from: b */
    public void mo6628b(Key key) {
        this.f5377x.m6169b(key.m6239e());
        this.mEmojiPalettesAdapter.m6689a(key.m6198T());
        int iM6232c = key.m6232c();
        if (iM6232c == -4) {
            int iM5661a = C0879at.m5661a(key.m6198T());
            if (iM5661a != 0) {
                this.mKeyboardActionListener.mo4052a(iM5661a, -1, -1, 0L, false);
            } else {
                this.mKeyboardActionListener.mo4065a(key.m6198T(), 0L);
            }
        } else {
            this.mKeyboardActionListener.mo4052a(iM6232c, -1, -1, 0L, false);
        }
        this.mKeyboardActionListener.onReleaseKey(iM6232c, false);
    }

    public void setHardwareAcceleratedDrawingEnabled(boolean z) {
        if (z) {
            setLayerType(2, null);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m6633a(String str, String str2, KeyVisualAttributes keyVisualAttributes, KeyboardIconsSet keyboardIconsSet, String str3) {
        int iconResourceId;
        if (str3.equals("ar") || str3.equals("fa") || str3.equals("iw")) {
            iconResourceId = keyboardIconsSet.getIconResourceId("delete_rtl_key");
        } else {
            iconResourceId = keyboardIconsSet.getIconResourceId("delete_key");
        }
        if (iconResourceId != 0) {
            this.mDeleteKey.setImageResource(iconResourceId);
        }
        this.mEmojiPager.setAdapter(this.mEmojiPalettesAdapter);
        this.mEmojiPager.setCurrentItem(this.mCurrentPagerPosition);
    }

    /* JADX INFO: renamed from: b */
    public void m6634b() {
        this.mEmojiPalettesAdapter.m6690a(true);
        this.mEmojiPalettesAdapter.m6693d();
        this.mEmojiPager.setAdapter(null);
    }

    public void setKeyboardActionListener(KeyboardActionListener keyboardActionListener) {
        this.mKeyboardActionListener = keyboardActionListener;
        this.mDeleteKeyOnTouchListener.setKeyboardActionListener(this.mKeyboardActionListener);
    }

    /* JADX INFO: renamed from: c */
    private void m6631c() {
        EmojiCategoryPageIndicatorView emojiCategoryPageIndicatorView = this.mEmojiCategoryPageIndicatorView;
        if (emojiCategoryPageIndicatorView == null) {
            return;
        }
        emojiCategoryPageIndicatorView.setCategoryPageId(this.mEmojiCategory.m6667c(), this.mEmojiCategory.m6669d(), 0.0f);
    }

    /* JADX INFO: renamed from: a */
    private void setCurrentCategoryId(int i, boolean z) {
        int iM6664b = this.mEmojiCategory.m6664b();
        if (iM6664b != i || z) {
            if (iM6664b == 0) {
                this.mEmojiPalettesAdapter.m6693d();
            }
            this.mEmojiCategory.m6670d(i);
            this.f5377x.m6163a(this.mEmojiCategory.m6677h(i));
            int iM6674f = this.mEmojiCategory.m6674f(i);
            int iM6676g = this.mEmojiCategory.m6676g(i);
            if (z || ((Integer) this.mEmojiCategory.getCategoryIdAndPageIdFromPagePosition(this.mEmojiPager.getCurrentItem()).first).intValue() != i) {
                this.mEmojiPager.setCurrentItem(iM6676g, false);
            }
            if (z || this.mTabHost.getCurrentTab() != iM6674f) {
                this.mTabHost.setCurrentTab(iM6674f);
            }
        }
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    /* JADX INFO: renamed from: h */
    public void mo6436h() {
        if (mo6439k()) {
            C0861ab.m5530b(f5354a, "Hiding the emoji keyboard");
            this.f5377x.m6167b().m6111a(C0933a.a.INPUT_BOARD_EMOJI_KEYBOARD_HIDDEN_COUNT);
        }
        setVisibility(8);
        this.mEmojiPalettesAdapter.m6694d(false);
        this.mViewListener.mo4794q();
        this.f5377x.m6163a((String) null);
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    /* JADX INFO: renamed from: i */
    public void mo6437i() {
        if (!mo6439k()) {
            C0861ab.m5530b(f5354a, "Showing the emoji keyboard");
            this.f5377x.m6167b().m6111a(C0933a.a.INPUT_BOARD_EMOJI_KEYBOARD_INVOKED_COUNT);
        }
        setVisibility(0);
        this.mViewListener.mo4793p();
        C0940h c0940h = this.f5377x;
        EmojiCategory emojiCategory = this.mEmojiCategory;
        c0940h.m6163a(emojiCategory.m6677h(emojiCategory.m6664b()));
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    /* JADX INFO: renamed from: k */
    public boolean mo6439k() {
        return isShown();
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    /* JADX INFO: renamed from: l */
    public boolean mo6440l() {
        C0678e c0678eM4539a = C0678e.m4539a();
        return c0678eM4539a != null && c0678eM4539a.m4550g();
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    /* JADX INFO: renamed from: f */
    public void mo6434f() {
        if (mo6439k()) {
            requestLayout();
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.emoji.EmojiPalettesView$a */
    private static class DeleteKeyOnTouchListener implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        static final long MAX_REPEAT_COUNT_TIME = TimeUnit.SECONDS.toMillis(30);

        /* JADX INFO: renamed from: b */
        final long mKeyRepeatStartTimeout;

        /* JADX INFO: renamed from: c */
        final long mKeyRepeatInterval;

        /* JADX INFO: renamed from: e */
        private final CountDownTimer mTimer;

        /* JADX INFO: renamed from: d */
        private KeyboardActionListener mKeyboardActionListener = KeyboardActionListener.f5539f;

        /* JADX INFO: renamed from: f */
        private int mState = 0;

        /* JADX INFO: renamed from: g */
        private int mRepeatCount = 0;

        public DeleteKeyOnTouchListener(Context context) {
            Resources resources = context.getResources();
            this.mKeyRepeatStartTimeout = resources.getInteger(R.integer.config_key_repeat_start_timeout);
            this.mKeyRepeatInterval = resources.getInteger(R.integer.config_key_repeat_interval);
            this.mTimer = new CountDownTimer(MAX_REPEAT_COUNT_TIME, this.mKeyRepeatInterval) { // from class: com.blackberry.inputmethod.keyboard.emoji.EmojiPalettesView.a.1
                @Override // android.os.CountDownTimer
                public void onTick(long j) {
                    if (DeleteKeyOnTouchListener.MAX_REPEAT_COUNT_TIME - j < DeleteKeyOnTouchListener.this.mKeyRepeatStartTimeout) {
                        return;
                    }
                    DeleteKeyOnTouchListener.this.m6640a();
                }

                @Override // android.os.CountDownTimer
                public void onFinish() {
                    DeleteKeyOnTouchListener.this.m6640a();
                }
            };
        }

        /* JADX INFO: renamed from: a */
        public void setKeyboardActionListener(KeyboardActionListener keyboardActionListener) {
            this.mKeyboardActionListener = keyboardActionListener;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            switch (motionEvent.getActionMasked()) {
                case 0:
                    m6635a(view);
                    return true;
                case 1:
                case 3:
                    m6637b(view);
                    return true;
                case 2:
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    if (x < 0.0f || view.getWidth() < x || y < 0.0f || view.getHeight() < y) {
                        m6639c(view);
                    }
                    return true;
                default:
                    return false;
            }
        }

        /* JADX INFO: renamed from: b */
        private void m6636b() {
            this.mKeyboardActionListener.onPressKey(-5, this.mRepeatCount, true);
        }

        /* JADX INFO: renamed from: c */
        private void m6638c() {
            this.mKeyboardActionListener.mo4052a(-5, -1, -1, 0L, false);
            this.mKeyboardActionListener.onReleaseKey(-5, false);
            this.mRepeatCount++;
        }

        /* JADX INFO: renamed from: a */
        private void m6635a(View view) {
            this.mTimer.cancel();
            this.mRepeatCount = 0;
            m6636b();
            view.setPressed(true);
            this.mState = 1;
            this.mTimer.start();
        }

        /* JADX INFO: renamed from: b */
        private void m6637b(View view) {
            this.mTimer.cancel();
            if (this.mState == 1) {
                m6638c();
            }
            view.setPressed(false);
            this.mState = 0;
        }

        /* JADX INFO: renamed from: c */
        private void m6639c(View view) {
            this.mTimer.cancel();
            view.setBackgroundColor(0);
            this.mState = 0;
        }

        /* JADX INFO: renamed from: a */
        void m6640a() {
            switch (this.mState) {
                case 1:
                    m6638c();
                    this.mState = 2;
                    break;
                case 2:
                    m6636b();
                    m6638c();
                    break;
            }
        }
    }
}
