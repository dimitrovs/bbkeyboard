package com.blackberry.inputmethod.keyboard.emoji;

import android.support.v4.view.PagerAdapter;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.emoji.e */
/* JADX INFO: loaded from: classes.dex */
final class EmojiPalettesAdapter extends PagerAdapter {

    /* JADX INFO: renamed from: a */
    private static final String TAG = "e";

    /* JADX INFO: renamed from: b */
    private final EmojiPageKeyboardView.OnKeyEventListener mListener;

    /* JADX INFO: renamed from: c */
    private final DynamicGridKeyboard mRecentsKeyboard;

    /* JADX INFO: renamed from: e */
    private final EmojiCategory mEmojiCategory;

    /* JADX INFO: renamed from: g */
    private boolean f5453g;

    /* JADX INFO: renamed from: h */
    private boolean f5454h;

    /* JADX INFO: renamed from: i */
    private boolean f5455i;

    /* JADX INFO: renamed from: j */
    private int f5456j;

    /* JADX INFO: renamed from: k */
    private int f5457k;

    /* JADX INFO: renamed from: d */
    private final SparseArray<EmojiPageKeyboardView> mActiveKeyboardViews = new SparseArray<>();

    /* JADX INFO: renamed from: f */
    private int f5452f = 0;

    @Override // android.support.v4.view.PagerAdapter
    /* JADX INFO: renamed from: a */
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    public EmojiPalettesAdapter(EmojiCategory emojiCategory, EmojiPageKeyboardView.OnKeyEventListener onKeyEventListener) {
        this.mEmojiCategory = emojiCategory;
        this.mListener = onKeyEventListener;
        this.mRecentsKeyboard = this.mEmojiCategory.getKeyboard(0, 0);
    }

    /* JADX INFO: renamed from: d */
    public void m6693d() {
        this.mRecentsKeyboard.m6653g();
        EmojiPageKeyboardView emojiPageKeyboardView = this.mActiveKeyboardViews.get(this.mEmojiCategory.m6673f());
        if (emojiPageKeyboardView != null) {
            emojiPageKeyboardView.m6285e();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m6689a(String str) {
        if (this.mEmojiCategory.isInRecentTab()) {
            this.mRecentsKeyboard.m6651d(str);
            return;
        }
        this.mRecentsKeyboard.m6652e(str);
        EmojiPageKeyboardView emojiPageKeyboardView = this.mActiveKeyboardViews.get(this.mEmojiCategory.m6673f());
        if (emojiPageKeyboardView != null) {
            emojiPageKeyboardView.m6285e();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m6695e() {
        EmojiPageKeyboardView emojiPageKeyboardView = this.mActiveKeyboardViews.get(this.f5452f);
        this.f5453g = true;
        if (emojiPageKeyboardView != null) {
            emojiPageKeyboardView.m6626m();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m6696f() {
        m6690a(false);
    }

    /* JADX INFO: renamed from: a */
    public void m6690a(boolean z) {
        if (this.mActiveKeyboardViews.get(this.f5452f) == null) {
        }
    }

    @Override // android.support.v4.view.PagerAdapter
    /* JADX INFO: renamed from: a */
    public int getCount() {
        return this.mEmojiCategory.m6675g();
    }

    @Override // android.support.v4.view.PagerAdapter
    /* JADX INFO: renamed from: b */
    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        int i2 = this.f5452f;
        if (i2 == i) {
            return;
        }
        EmojiPageKeyboardView emojiPageKeyboardView = this.mActiveKeyboardViews.get(i2);
        if (emojiPageKeyboardView != null) {
            emojiPageKeyboardView.mo6286f();
            emojiPageKeyboardView.m6626m();
        }
        this.f5452f = i;
    }

    @Override // android.support.v4.view.PagerAdapter
    /* JADX INFO: renamed from: a */
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        EmojiPageKeyboardView emojiPageKeyboardView = this.mActiveKeyboardViews.get(i);
        if (emojiPageKeyboardView != null) {
            emojiPageKeyboardView.mo6286f();
            this.mActiveKeyboardViews.remove(i);
            emojiPageKeyboardView.m6626m();
        }
        DynamicGridKeyboard keyboardFromPagePosition = this.mEmojiCategory.getKeyboardFromPagePosition(i);
        EmojiPageKeyboardView emojiPageKeyboardView2 = (EmojiPageKeyboardView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.emoji_keyboard_page, viewGroup, false);
        emojiPageKeyboardView2.setKeyboard(keyboardFromPagePosition);
        emojiPageKeyboardView2.setOnKeyEventListener(this.mListener);
        viewGroup.addView(emojiPageKeyboardView2);
        this.mActiveKeyboardViews.put(i, emojiPageKeyboardView2);
        this.f5456j++;
        return emojiPageKeyboardView2;
    }

    @Override // android.support.v4.view.PagerAdapter
    /* JADX INFO: renamed from: a */
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        EmojiPageKeyboardView emojiPageKeyboardView = this.mActiveKeyboardViews.get(i);
        if (emojiPageKeyboardView != null) {
            emojiPageKeyboardView.mo6286f();
            this.mActiveKeyboardViews.remove(i);
        }
        if ((obj instanceof EmojiPageKeyboardView) && this.f5455i) {
            Log.w(TAG, "Switching to Emoji page, Emoji palette already destroyed.");
            return;
        }
        boolean z = obj instanceof View;
        if (z && !this.f5455i) {
            viewGroup.removeView((View) obj);
            return;
        }
        if (z && (this.f5453g || this.f5454h)) {
            viewGroup.removeView((View) obj);
            this.f5453g = false;
            if (this.f5454h) {
                int i2 = this.f5457k;
                if (i2 != this.f5456j) {
                    this.f5457k = i2 + 1;
                    return;
                }
                this.f5456j = 0;
                this.f5457k = 0;
                this.f5454h = false;
                return;
            }
            return;
        }
        Log.w(TAG, "Warning!!! Emoji palette may be leaking. " + obj);
    }

    /* JADX INFO: renamed from: b */
    public void m6691b(boolean z) {
        this.f5454h = z;
    }

    /* JADX INFO: renamed from: c */
    public void m6692c(boolean z) {
        this.f5453g = z;
    }

    /* JADX INFO: renamed from: d */
    public void m6694d(boolean z) {
        this.f5455i = z;
    }
}
