package com.blackberry.inputmethod.core.suggestions;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.support.v4.view.ViewCompat;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blackberry.inputmethod.accessibility.AccessibilityUtils;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import com.blackberry.inputmethod.core.PunctuationSuggestions;
import com.blackberry.inputmethod.core.SuggestedWords;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.settings.SettingsValues;
import com.blackberry.inputmethod.core.utils.C0884d;
import com.blackberry.inputmethod.core.utils.ResourceUtils;
import com.blackberry.inputmethod.core.utils.SubtypeLocaleUtils;
import com.blackberry.keyboard.C1123a;
import com.blackberry.keyboard.R;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.suggestions.d */
/* JADX INFO: loaded from: classes.dex */
final class SuggestionStripLayoutHelper {

    /* JADX INFO: renamed from: w */
    private static final CharacterStyle BOLD_SPAN = new StyleSpan(1);

    /* JADX INFO: renamed from: x */
    private static final CharacterStyle UNDERLINE_SPAN = new UnderlineSpan();

    /* JADX INFO: renamed from: a */
    public final int f4368a;

    /* JADX INFO: renamed from: b */
    public final int f4369b;

    /* JADX INFO: renamed from: c */
    public final int mSuggestionsStripHeight;

    /* JADX INFO: renamed from: d */
    public final int f4371d;

    /* JADX INFO: renamed from: e */
    public final int mMoreSuggestionsRowHeight;

    /* JADX INFO: renamed from: f */
    public final float f4373f;

    /* JADX INFO: renamed from: g */
    public final int mMoreSuggestionsBottomGap;

    /* JADX INFO: renamed from: h */
    private int f4375h;

    /* JADX INFO: renamed from: i */
    private boolean mMoreSuggestionsAvailable;

    /* JADX INFO: renamed from: j */
    private final int mSuggestionVerticalPadding;

    /* JADX INFO: renamed from: k */
    private final ArrayList<TextView> mWordViews;

    /* JADX INFO: renamed from: l */
    private final ArrayList<View> mDividerViews;

    /* JADX INFO: renamed from: m */
    private final ArrayList<TextView> mDebugInfoViews;

    /* JADX INFO: renamed from: n */
    private final int mColorValidTypedWord;

    /* JADX INFO: renamed from: o */
    private final int mColorTypedWord;

    /* JADX INFO: renamed from: p */
    private final int mColorAutoCorrect;

    /* JADX INFO: renamed from: q */
    private final int mColorSuggested;

    /* JADX INFO: renamed from: r */
    private final float mAlphaObsoleted;

    /* JADX INFO: renamed from: s */
    private final float mCenterSuggestionWeight;

    /* JADX INFO: renamed from: t */
    private final int mCenterPositionInStrip;

    /* JADX INFO: renamed from: u */
    private final int mTypedWordPositionWhenAutocorrect;

    /* JADX INFO: renamed from: v */
    private final Drawable mMoreSuggestionsHint;

    /* JADX INFO: renamed from: y */
    private int f4390y;

    /* JADX INFO: renamed from: z */
    private final int f4391z;

    @UsedForTesting
    static boolean shouldOmitTypedWord(int i, boolean z) {
        return z && (i == 1);
    }

    public SuggestionStripLayoutHelper(Context context, AttributeSet attributeSet, int i, ArrayList<TextView> arrayList, ArrayList<View> arrayList2, ArrayList<TextView> arrayList3) {
        this.mWordViews = arrayList;
        this.mDividerViews = arrayList2;
        this.mDebugInfoViews = arrayList3;
        TextView textView = arrayList.get(0);
        View view = arrayList2.get(0);
        this.f4368a = textView.getCompoundPaddingLeft() + textView.getCompoundPaddingRight();
        view.measure(-1, -1);
        this.f4369b = view.getMeasuredWidth();
        Resources resources = textView.getResources();
        this.mSuggestionsStripHeight = resources.getDimensionPixelSize(R.dimen.config_suggestions_strip_height);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1123a.a.SuggestionStripView, i, R.style.SuggestionStripView);
        this.f4391z = typedArrayObtainStyledAttributes.getInt(8, 0);
        this.mAlphaObsoleted = ResourceUtils.getFraction(typedArrayObtainStyledAttributes, 0, 1.0f);
        this.mColorValidTypedWord = typedArrayObtainStyledAttributes.getColor(5, 0);
        this.mColorTypedWord = typedArrayObtainStyledAttributes.getColor(4, 0);
        this.mColorAutoCorrect = typedArrayObtainStyledAttributes.getColor(2, 0);
        this.mColorSuggested = typedArrayObtainStyledAttributes.getColor(3, 0);
        this.f4371d = typedArrayObtainStyledAttributes.getInt(9, 3);
        this.mCenterSuggestionWeight = ResourceUtils.getFraction(typedArrayObtainStyledAttributes, 1, 0.4f);
        this.f4375h = typedArrayObtainStyledAttributes.getInt(6, 2);
        this.f4373f = ResourceUtils.getFraction(typedArrayObtainStyledAttributes, 7, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        this.f4390y = 0;
        this.mMoreSuggestionsHint = getMoreSuggestionsHint(resources, resources.getDimension(R.dimen.config_more_suggestions_hint_text_size), this.mColorAutoCorrect);
        this.mCenterPositionInStrip = this.f4371d / 2;
        this.mSuggestionVerticalPadding = resources.getDimensionPixelOffset(R.dimen.config_suggestion_vertical_padding);
        this.mTypedWordPositionWhenAutocorrect = this.mCenterPositionInStrip - 1;
        this.mMoreSuggestionsBottomGap = resources.getDimensionPixelOffset(R.dimen.config_more_suggestions_bottom_gap);
        this.mMoreSuggestionsRowHeight = resources.getDimensionPixelSize(R.dimen.config_more_suggestions_row_height);
    }

    /* JADX INFO: renamed from: a */
    public int m5379a() {
        return this.f4375h;
    }

    /* JADX INFO: renamed from: c */
    private int m5376c() {
        return (this.f4375h * this.mMoreSuggestionsRowHeight) + this.mMoreSuggestionsBottomGap;
    }

    /* JADX INFO: renamed from: a */
    public void m5381a(int i) {
        if (m5376c() <= i) {
            return;
        }
        this.f4375h = (i - this.mMoreSuggestionsBottomGap) / this.mMoreSuggestionsRowHeight;
    }

    /* JADX INFO: renamed from: a */
    private static Drawable getMoreSuggestionsHint(Resources resources, float f, int i) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTextSize(f);
        paint.setColor(i);
        Rect rect = new Rect();
        paint.getTextBounds("…", 0, 1, rect);
        int iRound = Math.round(rect.width() + 0.5f);
        int iRound2 = Math.round(rect.height() + 0.5f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iRound, (iRound2 * 3) / 2, Bitmap.Config.ARGB_8888);
        new Canvas(bitmapCreateBitmap).drawText("…", iRound / 2.0f, iRound2, paint);
        return new BitmapDrawable(resources, bitmapCreateBitmap);
    }

    /* JADX INFO: renamed from: a */
    private CharSequence getStyledSuggestedWord(SuggestedWords suggestedWords, int i) {
        if (i >= suggestedWords.size()) {
            return null;
        }
        String strM5676a = C0884d.m5676a(suggestedWords.mo4286b(i));
        boolean z = suggestedWords.mWillAutoCorrect && i == 1;
        boolean z2 = suggestedWords.mTypedWordValid && i == 0;
        if (!z && !z2) {
            return strM5676a;
        }
        int length = strM5676a.length();
        SpannableString spannableString = new SpannableString(strM5676a);
        int i2 = this.f4391z;
        if ((z && (i2 & 1) != 0) || (z2 && (i2 & 4) != 0)) {
            spannableString.setSpan(BOLD_SPAN, 0, length, 17);
        }
        if (z && (i2 & 2) != 0) {
            spannableString.setSpan(UNDERLINE_SPAN, 0, length, 17);
        }
        return spannableString;
    }

    /* JADX INFO: renamed from: a */
    private int m5362a(int i, SuggestedWords suggestedWords) {
        SettingsValues current = Settings.getInstance().getCurrent();
        return getPositionInSuggestionStrip(i, suggestedWords.mWillAutoCorrect, current.f4040C && shouldOmitTypedWord(suggestedWords.mInputStyle, current.f4040C), this.mCenterPositionInStrip, this.mTypedWordPositionWhenAutocorrect);
    }

    @UsedForTesting
    static int getPositionInSuggestionStrip(int i, boolean z, boolean z2, int i2, int i3) {
        int i4;
        if (z2 && !z) {
            if (i == 0) {
                return -1;
            }
            if (i == 1) {
                return i2;
            }
            return i2 + (i % 2 == 0 ? -(i / 2) : i / 2);
        }
        int i5 = 0;
        if (z) {
            i4 = 0;
            i5 = 1;
        } else {
            i4 = 1;
        }
        if (i == i5) {
            return i2;
        }
        if (i == i4) {
            return i3;
        }
        int i6 = i + 1;
        return i2 + (i6 % 2 == 0 ? -(i6 / 2) : i6 / 2);
    }

    /* JADX INFO: renamed from: b */
    private int m5374b(SuggestedWords suggestedWords, int i) {
        int i2;
        boolean zIsKindOf = suggestedWords.getInfo(i).isKindOf(0);
        if (i == 1 && suggestedWords.mWillAutoCorrect) {
            i2 = this.mColorAutoCorrect;
        } else if (zIsKindOf && suggestedWords.mTypedWordValid) {
            i2 = this.mColorValidTypedWord;
        } else if (zIsKindOf) {
            i2 = this.mColorTypedWord;
        } else {
            i2 = this.mColorSuggested;
        }
        return (!suggestedWords.mIsObsoleteSuggestions || zIsKindOf) ? i2 : applyAlpha(i2, this.mAlphaObsoleted);
    }

    /* JADX INFO: renamed from: a */
    private static int applyAlpha(int i, float f) {
        return Color.argb((int) (Color.alpha(i) * f), Color.red(i), Color.green(i), Color.blue(i));
    }

    /* JADX INFO: renamed from: a */
    private static void addDivider(ViewGroup viewGroup, View view) {
        viewGroup.addView(view);
        ((LinearLayout.LayoutParams) view.getLayoutParams()).gravity = 17;
    }

    /* JADX INFO: renamed from: b */
    public int m5385b() {
        return this.f4390y;
    }

    /* JADX INFO: renamed from: a */
    public void m5383a(SuggestedWords suggestedWords, ViewGroup viewGroup, ViewGroup viewGroup2, boolean z) {
        this.f4390y = 0;
        m5371a(suggestedWords, this.f4371d, z);
        TextView textView = this.mWordViews.get(this.mCenterPositionInStrip);
        int width = viewGroup.getWidth();
        this.mMoreSuggestionsAvailable = false;
        layoutWord(this.mCenterPositionInStrip, width - this.f4368a);
        this.f4390y++;
        viewGroup.addView(textView);
        setLayoutWeight(textView, 1.0f, -1);
    }

    /* JADX INFO: renamed from: a */
    public int layoutAndReturnStartIndexOfMoreSuggestions(SuggestedWords suggestedWords, ViewGroup viewGroup, ViewGroup viewGroup2) {
        this.f4390y = 0;
        if (suggestedWords.isPunctuationSuggestions()) {
            return layoutPunctuationsAndReturnStartIndexOfMoreSuggestions((PunctuationSuggestions) suggestedWords, viewGroup);
        }
        int iM5377c = m5377c(suggestedWords, this.f4371d);
        TextView textView = this.mWordViews.get(this.mCenterPositionInStrip);
        int width = viewGroup.getWidth();
        int suggestionWidth = getSuggestionWidth(this.mCenterPositionInStrip, width);
        if (suggestedWords.size() == 1 || getTextScaleX(textView.getText(), suggestionWidth, textView.getPaint()) < 0.7f) {
            this.mMoreSuggestionsAvailable = suggestedWords.size() > 1;
            layoutWord(this.mCenterPositionInStrip, width - this.f4368a);
            this.f4390y++;
            viewGroup.addView(textView);
            setLayoutWeight(textView, 1.0f, -1);
            Integer num = (Integer) textView.getTag();
            return (num != null ? num.intValue() : 0) + 1;
        }
        int i = this.f4371d;
        this.mMoreSuggestionsAvailable = suggestedWords.size() > i;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 != 0) {
                View view = this.mDividerViews.get(i2);
                addDivider(viewGroup, view);
                view.getMeasuredWidth();
            }
            TextView textViewLayoutWord = layoutWord(i2, getSuggestionWidth(i2, width));
            if (textViewLayoutWord.isEnabled()) {
                this.f4390y++;
            }
            viewGroup.addView(textViewLayoutWord);
            setLayoutWeight(textViewLayoutWord, getSuggestionWeight(i2), -1);
            textViewLayoutWord.getMeasuredWidth();
        }
        return iM5377c;
    }

    /* JADX INFO: renamed from: a */
    private TextView layoutWord(int i, int i2) {
        TextView textView = this.mWordViews.get(i);
        CharSequence text = textView.getText();
        if (i == this.mCenterPositionInStrip && this.mMoreSuggestionsAvailable) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, this.mMoreSuggestionsHint);
            textView.setCompoundDrawablePadding(-this.mMoreSuggestionsHint.getIntrinsicHeight());
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        textView.setContentDescription(TextUtils.isEmpty(text) ? null : text.toString());
        CharSequence ellipsizedText = getEllipsizedText(text, i2, textView.getPaint());
        float textScaleX = getTextScaleX(text, i2, textView.getPaint());
        textView.setText(ellipsizedText);
        textView.setTextScaleX(Math.max(textScaleX, 0.7f));
        textView.setPadding(0, this.mSuggestionVerticalPadding, 0, 0);
        textView.setEnabled(!TextUtils.isEmpty(text) || AccessibilityUtils.getInstance().m3756c());
        return textView;
    }

    /* JADX INFO: renamed from: b */
    private int getSuggestionWidth(int i, int i2) {
        int i3 = this.f4368a;
        int i4 = this.f4371d;
        return (int) (((i2 - (i3 * i4)) - (this.f4369b * (i4 - 1))) * getSuggestionWeight(i));
    }

    /* JADX INFO: renamed from: b */
    private float getSuggestionWeight(int i) {
        if (i == this.mCenterPositionInStrip) {
            return this.mCenterSuggestionWeight;
        }
        return (1.0f - this.mCenterSuggestionWeight) / (this.f4371d - 1);
    }

    /* JADX INFO: renamed from: c */
    private void m5378c(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            TextView textView = this.mWordViews.get(i2);
            textView.setText((CharSequence) null);
            textView.setTag(null);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m5371a(SuggestedWords suggestedWords, int i, boolean z) {
        m5378c(i);
        TextView textView = this.mWordViews.get(this.mCenterPositionInStrip);
        textView.setTag(0);
        if (suggestedWords.size() > 0) {
            String strMo4286b = suggestedWords.mo4286b(0);
            if (z) {
                int length = strMo4286b.length();
                SpannableString spannableString = new SpannableString(strMo4286b);
                spannableString.setSpan(BOLD_SPAN, 0, length, 17);
                textView.setText(spannableString);
                textView.setTextColor(this.mColorAutoCorrect);
                return;
            }
            textView.setText(strMo4286b);
            textView.setTextColor(this.mColorSuggested);
        }
    }

    /* JADX INFO: renamed from: c */
    private int m5377c(SuggestedWords suggestedWords, int i) {
        m5378c(i);
        int i2 = 0;
        int i3 = 0;
        while (i2 < suggestedWords.size() && i3 < i) {
            int iM5362a = m5362a(i2, suggestedWords);
            if (iM5362a >= 0) {
                TextView textView = this.mWordViews.get(iM5362a);
                textView.setTag(Integer.valueOf(i2));
                textView.setText(getStyledSuggestedWord(suggestedWords, i2));
                textView.setTextColor(m5374b(suggestedWords, i2));
                i3++;
            }
            i2++;
        }
        return i2;
    }

    /* JADX INFO: renamed from: a */
    private int layoutPunctuationsAndReturnStartIndexOfMoreSuggestions(PunctuationSuggestions punctuationSuggestions, ViewGroup viewGroup) {
        int iMin = Math.min(punctuationSuggestions.size(), 5);
        for (int i = 0; i < iMin; i++) {
            if (i != 0) {
                addDivider(viewGroup, this.mDividerViews.get(i));
            }
            TextView textView = this.mWordViews.get(i);
            String strMo4286b = punctuationSuggestions.mo4286b(i);
            textView.setTag(Integer.valueOf(i));
            textView.setText(strMo4286b);
            textView.setContentDescription(strMo4286b);
            textView.setTextScaleX(1.0f);
            textView.setCompoundDrawables(null, null, null, null);
            textView.setTextColor(this.mColorAutoCorrect);
            viewGroup.addView(textView);
            setLayoutWeight(textView, 1.0f, this.mSuggestionsStripHeight);
        }
        this.mMoreSuggestionsAvailable = punctuationSuggestions.size() > iMin;
        return iMin;
    }

    /* JADX INFO: renamed from: a */
    public void layoutAddToDictionaryHint(String str, ViewGroup viewGroup) {
        StringBuilder sb;
        CharSequence string;
        boolean z = Settings.getInstance().getCurrent().f4040C;
        int width = viewGroup.getWidth();
        if (!z) {
            width = (width - this.f4369b) - (this.f4368a * 2);
        }
        TextView textView = (TextView) viewGroup.findViewById(R.id.word_to_save);
        textView.setTextColor(this.mColorTypedWord);
        int i = (int) (width * this.mCenterSuggestionWeight);
        CharSequence ellipsizedText = getEllipsizedText(str, i, textView.getPaint());
        float textScaleX = textView.getTextScaleX();
        textView.setText(ellipsizedText);
        textView.setTextScaleX(textScaleX);
        setLayoutWeight(textView, this.mCenterSuggestionWeight, -1);
        int i2 = z ? 8 : 0;
        textView.setVisibility(i2);
        viewGroup.findViewById(R.id.word_to_save_divider).setVisibility(i2);
        Resources resources = viewGroup.getResources();
        TextView textView2 = (TextView) viewGroup.findViewById(R.id.hint_add_to_dictionary);
        float f = 1.0f;
        if (z) {
            string = resources.getText(R.string.hint_add_to_dictionary_without_word);
            textView2.setGravity(17);
        } else {
            boolean z2 = ViewCompat.getLayoutDirection(viewGroup) == 1;
            String str2 = z2 ? "→" : "←";
            boolean zM5623b = SubtypeLocaleUtils.m5623b(resources.getConfiguration().locale);
            CharSequence text = resources.getText(R.string.hint_add_to_dictionary);
            if (z2 == zM5623b) {
                sb = new StringBuilder();
                sb.append(str2);
                sb.append((Object) text);
            } else {
                sb = new StringBuilder();
                sb.append((Object) text);
                sb.append(str2);
            }
            string = sb.toString();
            width -= i;
            f = 1.0f - this.mCenterSuggestionWeight;
            textView2.setGravity(8388627);
        }
        textView2.setTextColor(this.mColorAutoCorrect);
        float textScaleX2 = getTextScaleX(string, width, textView2.getPaint());
        textView2.setText(string);
        textView2.setTextScaleX(textScaleX2);
        setLayoutWeight(textView2, f, -1);
    }

    /* JADX INFO: renamed from: a */
    public void layoutImportantNotice(View view, String str) {
        TextView textView = (TextView) view.findViewById(R.id.important_notice_title);
        int width = (textView.getWidth() - textView.getPaddingLeft()) - textView.getPaddingRight();
        textView.setTextColor(this.mColorAutoCorrect);
        textView.setText(str);
        textView.setTextScaleX(1.0f);
        textView.setTextScaleX(getTextScaleX(str, width, textView.getPaint()));
    }

    /* JADX INFO: renamed from: a */
    static void setLayoutWeight(View view, float f, int i) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.weight = f;
            layoutParams2.width = 0;
            layoutParams2.height = i;
        }
    }

    /* JADX INFO: renamed from: a */
    private static float getTextScaleX(CharSequence charSequence, int i, TextPaint textPaint) {
        textPaint.setTextScaleX(1.0f);
        int textWidth = getTextWidth(charSequence, textPaint);
        if (textWidth <= i || i <= 0) {
            return 1.0f;
        }
        return i / textWidth;
    }

    /* JADX INFO: renamed from: b */
    private static CharSequence getEllipsizedText(CharSequence charSequence, int i, TextPaint textPaint) {
        if (charSequence == null) {
            return null;
        }
        float textScaleX = getTextScaleX(charSequence, i, textPaint);
        if (textScaleX >= 0.7f) {
            textPaint.setTextScaleX(textScaleX);
            return charSequence;
        }
        float f = i / 0.7f;
        CharSequence charSequenceEllipsize = TextUtils.ellipsize(charSequence, textPaint, f, TextUtils.TruncateAt.MIDDLE);
        float textWidth = getTextWidth(charSequenceEllipsize, textPaint);
        if (f <= textWidth) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequence, textPaint, (f - (textWidth - f)) - 2.0f, TextUtils.TruncateAt.MIDDLE);
        }
        textPaint.setTextScaleX(0.7f);
        return charSequenceEllipsize;
    }

    /* JADX INFO: renamed from: a */
    private static int getTextWidth(CharSequence charSequence, TextPaint textPaint) {
        if (TextUtils.isEmpty(charSequence)) {
            return 0;
        }
        Typeface typeface = textPaint.getTypeface();
        textPaint.setTypeface(getTextTypeface(charSequence));
        int length = charSequence.length();
        float[] fArr = new float[length];
        int textWidths = textPaint.getTextWidths(charSequence, 0, length, fArr);
        int iRound = 0;
        for (int i = 0; i < textWidths; i++) {
            iRound += Math.round(fArr[i] + 0.5f);
        }
        textPaint.setTypeface(typeface);
        return iRound;
    }

    /* JADX INFO: renamed from: a */
    private static Typeface getTextTypeface(CharSequence charSequence) {
        if (!(charSequence instanceof SpannableString)) {
            return Typeface.DEFAULT;
        }
        StyleSpan[] styleSpanArr = (StyleSpan[]) ((SpannableString) charSequence).getSpans(0, charSequence.length(), StyleSpan.class);
        if (styleSpanArr.length == 0) {
            return Typeface.DEFAULT;
        }
        if (styleSpanArr[0].getStyle() == 1) {
            return Typeface.DEFAULT_BOLD;
        }
        return Typeface.DEFAULT;
    }
}
