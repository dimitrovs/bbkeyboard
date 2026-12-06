package com.blackberry.inputmethod.core.suggestions;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.DividerItemDecoration;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.blackberry.inputmethod.core.SuggestedWords;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.utils.C0860aa;
import com.blackberry.inputmethod.core.utils.C0884d;
import com.blackberry.keyboard.R;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class CJKSuggestionStripView extends RelativeLayout implements C0837b.a {

    /* JADX INFO: renamed from: a */
    private InterfaceC0822a f4256a;

    /* JADX INFO: renamed from: b */
    private InterfaceC0824c f4257b;

    /* JADX INFO: renamed from: c */
    private RecyclerView mRvCJkStrip;

    /* JADX INFO: renamed from: d */
    private ImageButton mCjkSuggestionsButton;

    /* JADX INFO: renamed from: e */
    private ImageButton mCjkSuggestionsBackButton;

    /* JADX INFO: renamed from: f */
    private C0838c f4261f;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.suggestions.CJKSuggestionStripView$a */
    public interface InterfaceC0822a {
        /* JADX INFO: renamed from: a */
        void mo4059a(SuggestedWords.SuggestedWordInfo suggestedWordInfo);

        /* JADX INFO: renamed from: aE */
        void mo4077aE();
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.suggestions.CJKSuggestionStripView$c */
    public interface InterfaceC0824c {
        /* JADX INFO: renamed from: f */
        void mo4783f();

        /* JADX INFO: renamed from: h */
        void mo4785h();

        /* JADX INFO: renamed from: i */
        void mo4786i();
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.suggestions.CJKSuggestionStripView$b */
    private class C0823b extends C0837b {
        C0823b(SuggestedWords suggestedWords) {
            super(suggestedWords);
        }

        @Override // com.blackberry.inputmethod.core.suggestions.C0837b, android.support.v7.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: a */
        public void onBindViewHolder(C0837b.b bVar, int i) {
            final SuggestedWords suggestedWordsD = m5354d();
            TextView textView = bVar.mSuggestedWord;
            if (C0860aa.m5514d()) {
                textView.setTextLocale(Locale.JAPANESE);
            }
            textView.setTag(Integer.valueOf(i));
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.blackberry.inputmethod.core.suggestions.CJKSuggestionStripView.b.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    CJKSuggestionStripView.this.f4256a.mo4059a(suggestedWordsD.getInfo(((Integer) view.getTag()).intValue()));
                }
            });
            if (suggestedWordsD.mTypedWord != null && i == 0) {
                textView.setTextColor(CJKSuggestionStripView.this.getResources().getColor(R.color.autocorrection_on_spacebar_text_color));
            } else {
                textView.setTextColor(CJKSuggestionStripView.this.getResources().getColor(R.color.suggested_word_color_lxx_dark));
            }
            String strM5676a = C0884d.m5676a(suggestedWordsD.mo4284a(i));
            textView.setText(strM5676a);
            textView.setContentDescription(strM5676a);
        }
    }

    public CJKSuggestionStripView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.suggestionStripViewStyle);
        this.f4261f = new C0838c(context, attributeSet);
    }

    public CJKSuggestionStripView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(R.layout.cjk_suggestions_strip, this);
        this.mRvCJkStrip = (RecyclerView) findViewById(R.id.rvCJkStrip);
        C0823b c0823b = new C0823b(SuggestedWords.EMPTY);
        c0823b.m5352a(this);
        this.mRvCJkStrip.setAdapter(c0823b);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context, 0, false);
        this.mRvCJkStrip.setLayoutManager(linearLayoutManager);
        DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(this.mRvCJkStrip.getContext(), linearLayoutManager.getOrientation());
        dividerItemDecoration.setDrawable(ContextCompat.getDrawable(this.mRvCJkStrip.getContext(), R.drawable.suggestions_strip_divider_holo));
        this.mRvCJkStrip.addItemDecoration(dividerItemDecoration);
        this.mCjkSuggestionsBackButton = (ImageButton) findViewById(R.id.cjk_suggestions_back_button);
        this.mCjkSuggestionsBackButton.setClickable(true);
        this.mCjkSuggestionsBackButton.setOnClickListener(new View.OnClickListener() { // from class: com.blackberry.inputmethod.core.suggestions.CJKSuggestionStripView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CJKSuggestionStripView.this.f4257b.mo4783f();
            }
        });
        this.mCjkSuggestionsBackButton.setContentDescription(getResources().getString(R.string.spoken_description_password_keeper_uim_hide));
        this.mCjkSuggestionsButton = (ImageButton) findViewById(R.id.cjk_suggestions_button);
        this.mCjkSuggestionsButton.setClickable(true);
        this.mCjkSuggestionsButton.setOnClickListener(new View.OnClickListener() { // from class: com.blackberry.inputmethod.core.suggestions.CJKSuggestionStripView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CJKSuggestionStripView.this.mCjkSuggestionsButton.setRotation(CJKSuggestionStripView.this.mCjkSuggestionsButton.getRotation() + 180.0f);
                CJKSuggestionStripView.this.f4256a.mo4077aE();
            }
        });
        this.mCjkSuggestionsButton.setContentDescription(getResources().getString(R.string.cjk_show_more_suggestions));
    }

    public int getViewHeight() {
        if (this.mRvCJkStrip == null || !m5268b()) {
            return 0;
        }
        return this.mRvCJkStrip.getHeight();
    }

    /* JADX INFO: renamed from: a */
    public void m5262a() {
        this.mRvCJkStrip.removeAllViews();
    }

    /* JADX INFO: renamed from: a */
    public void m5266a(boolean z, float f, int i) {
        m5265a(z);
        setAlpha(0.0f);
        setTranslationX(-f);
        setTranslationY(0.0f);
        animate().translationXBy(f).setDuration(i).setInterpolator(new AccelerateDecelerateInterpolator()).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: com.blackberry.inputmethod.core.suggestions.CJKSuggestionStripView.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                CJKSuggestionStripView.this.f4257b.mo4785h();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                CJKSuggestionStripView.this.f4257b.mo4786i();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m5265a(boolean z) {
        m5261e();
        int i = z ? 0 : 8;
        if (i != getVisibility()) {
            setVisibility(i);
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m5268b() {
        return getVisibility() == 0;
    }

    /* JADX INFO: renamed from: a */
    public void m5263a(SuggestedWords suggestedWords) {
        C0823b c0823b = (C0823b) this.mRvCJkStrip.getAdapter();
        c0823b.m5351a(suggestedWords);
        c0823b.notifyDataSetChanged();
        this.mRvCJkStrip.scrollToPosition(0);
    }

    /* JADX INFO: renamed from: a */
    public void m5264a(InterfaceC0822a interfaceC0822a, InterfaceC0824c interfaceC0824c) {
        this.f4256a = interfaceC0822a;
        this.f4257b = interfaceC0824c;
    }

    @Override // com.blackberry.inputmethod.core.suggestions.C0837b.a
    /* JADX INFO: renamed from: a */
    public void mo5252a(SuggestedWords.SuggestedWordInfo suggestedWordInfo) {
        this.f4256a.mo4059a(suggestedWordInfo);
    }

    /* JADX INFO: renamed from: c */
    public void m5269c() {
        ImageButton imageButton = this.mCjkSuggestionsButton;
        if (imageButton != null) {
            imageButton.setRotation(0.0f);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m5261e() {
        this.mCjkSuggestionsBackButton.setVisibility(Settings.getInstance().getCurrent().f4135br ? 0 : 8);
    }

    /* JADX INFO: renamed from: a */
    public boolean m5267a(float f, float f2) {
        Resources resources = getContext().getResources();
        int iM5258b = m5258b(f, f2);
        if (iM5258b < 0) {
            return false;
        }
        C0823b c0823b = (C0823b) this.mRvCJkStrip.getAdapter();
        if (iM5258b >= c0823b.m5354d().size()) {
            return false;
        }
        SuggestedWords.SuggestedWordInfo info = c0823b.m5354d().getInfo(iM5258b);
        String strMo4284a = c0823b.m5354d().mo4284a(iM5258b);
        int iFindFirstVisibleItemPosition = ((LinearLayoutManager) this.mRvCJkStrip.getLayoutManager()).findFirstVisibleItemPosition();
        this.f4256a.mo4059a(info);
        this.f4261f.m5357a(strMo4284a, resources.getColor(R.color.flick_suggestion_prediction_color), this.mRvCJkStrip.getChildAt(iM5258b - iFindFirstVisibleItemPosition), getParent());
        return true;
    }

    /* JADX INFO: renamed from: b */
    private int m5258b(float f, float f2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.mRvCJkStrip.getLayoutManager();
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        for (int i = 0; i < this.mRvCJkStrip.getChildCount(); i++) {
            View childAt = this.mRvCJkStrip.getChildAt(i);
            Rect rect = new Rect();
            childAt.getGlobalVisibleRect(rect);
            arrayList.add(Integer.valueOf((int) rect.exactCenterX()));
            arrayList2.add(Integer.valueOf(childAt.getWidth()));
            arrayList3.add(Integer.valueOf(rect.right));
        }
        if (arrayList.size() == 0) {
            return -1;
        }
        if (f < ((Integer) arrayList.get(0)).intValue()) {
            return iFindFirstVisibleItemPosition;
        }
        int childCount = this.mRvCJkStrip.getChildCount() - 1;
        int left = this.mCjkSuggestionsButton.getLeft();
        for (int i2 = childCount; i2 >= 0; i2--) {
            float fIntValue = ((left - ((Integer) arrayList.get(i2)).intValue()) * 2) / linearLayoutManager.getDecoratedMeasuredWidth(this.mRvCJkStrip.getChildAt(i2));
            if (((Integer) arrayList3.get(i2)).intValue() < left || fIntValue > 0.6d) {
                childCount = i2;
                break;
            }
        }
        if (f >= left) {
            return childCount;
        }
        for (int i3 = 0; i3 <= childCount; i3++) {
            if (Math.abs(f - ((Integer) arrayList.get(i3)).intValue()) <= ((Integer) arrayList2.get(i3)).intValue() / 2) {
                return i3 + iFindFirstVisibleItemPosition;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public boolean m5270d() {
        return this.mCjkSuggestionsButton.callOnClick();
    }
}
