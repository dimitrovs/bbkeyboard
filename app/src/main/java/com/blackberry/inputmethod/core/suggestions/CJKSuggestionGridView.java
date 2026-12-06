package com.blackberry.inputmethod.core.suggestions;

import android.content.Context;
import android.graphics.Rect;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.blackberry.inputmethod.core.SuggestedWords;
import com.blackberry.inputmethod.core.utils.C0860aa;
import com.blackberry.inputmethod.core.utils.TypefaceUtils;
import com.blackberry.keyboard.R;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class CJKSuggestionGridView extends RelativeLayout implements C0837b.a {

    /* JADX INFO: renamed from: a */
    private InterfaceC0817b mListener;

    /* JADX INFO: renamed from: b */
    private RecyclerView mRvCJKGrid;

    /* JADX INFO: renamed from: c */
    private final int f4247c;

    /* JADX INFO: renamed from: d */
    private int f4248d;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.suggestions.CJKSuggestionGridView$b */
    public interface InterfaceC0817b {
        /* JADX INFO: renamed from: a */
        void mo4059a(SuggestedWords.SuggestedWordInfo suggestedWordInfo);
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.suggestions.CJKSuggestionGridView$a */
    private class C0816a extends C0837b {
        C0816a(SuggestedWords suggestedWords) {
            super(suggestedWords);
        }

        @Override // com.blackberry.inputmethod.core.suggestions.C0837b, android.support.v7.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: a */
        public void onBindViewHolder(C0837b.b bVar, int i) {
            final SuggestedWords suggestedWordsD = m5354d();
            TextView textView = bVar.mSuggestedWord;
            View view = bVar.itemView;
            if (C0860aa.m5514d()) {
                textView.setTextLocale(Locale.JAPANESE);
            }
            textView.setTag(Integer.valueOf(i));
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.blackberry.inputmethod.core.suggestions.CJKSuggestionGridView.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    CJKSuggestionGridView.this.mListener.mo4059a(suggestedWordsD.getInfo(((Integer) view2.getTag()).intValue()));
                    CJKSuggestionGridView.this.m5254a(false);
                }
            });
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            view.setLayoutParams(layoutParams);
            textView.setLayoutParams(layoutParams);
            textView.setTextColor(CJKSuggestionGridView.this.getResources().getColor(R.color.suggested_word_color_lxx_dark));
            String strMo4284a = (suggestedWordsD == null || suggestedWordsD.m4287b()) ? null : suggestedWordsD.mo4284a(i);
            if (strMo4284a != null && strMo4284a.length() > 18) {
                TextPaint paint = textView.getPaint();
                paint.setTextSize(paint.getTextSize() * Math.min(1.0f, (CJKSuggestionGridView.this.mRvCJKGrid.getWidth() * 0.9f) / TypefaceUtils.getStringWidth(strMo4284a, paint)));
            }
            textView.setText(strMo4284a);
            textView.setContentDescription(strMo4284a);
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: a */
        public int getItemViewType(int i) {
            SuggestedWords suggestedWordsD = m5354d();
            if (suggestedWordsD.m4287b()) {
                return 1;
            }
            String strMo4284a = suggestedWordsD.mo4284a(i);
            int i2 = C0860aa.m5514d() ? 3 : 4;
            int length = strMo4284a.length();
            if (length <= i2) {
                return 1;
            }
            if (length <= i2 * 2) {
                return 2;
            }
            return length <= i2 * 3 ? 3 : 4;
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.suggestions.CJKSuggestionGridView$c */
    private class C0818c extends RecyclerView.ItemDecoration {

        /* JADX INFO: renamed from: b */
        private final int f4255b;

        public C0818c(int i) {
            this.f4255b = i;
        }

        @Override // android.support.v7.widget.RecyclerView.ItemDecoration
        /* JADX INFO: renamed from: a */
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            int i = this.f4255b;
            rect.top = i;
            rect.bottom = i;
        }
    }

    public CJKSuggestionGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.suggestionStripViewStyle);
    }

    public CJKSuggestionGridView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f4247c = (int) getResources().getDimension(R.dimen.config_cjk_suggestions_grid_min_height);
        this.f4248d = this.f4247c;
        LayoutInflater.from(context).inflate(R.layout.cjk_suggestions_grid, this);
        this.mRvCJKGrid = (RecyclerView) findViewById(R.id.rvCJKGrid);
        final C0816a c0816a = new C0816a(SuggestedWords.EMPTY);
        c0816a.m5352a(this);
        this.mRvCJKGrid.addItemDecoration(new C0818c(getResources().getDimensionPixelSize(R.dimen.config_cjk_grid_vertical_margin)));
        this.mRvCJKGrid.setAdapter(c0816a);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(context, 5);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.blackberry.inputmethod.core.suggestions.CJKSuggestionGridView.1
            @Override // android.support.v7.widget.GridLayoutManager.SpanSizeLookup
            /* JADX INFO: renamed from: a */
            public int getSpanSize(int i2) {
                return c0816a.getItemViewType(i2);
            }
        });
        this.mRvCJKGrid.setLayoutManager(gridLayoutManager);
        m5254a(false);
    }

    /* JADX INFO: renamed from: a */
    public void m5254a(boolean z) {
        setVisibility(z ? 0 : 8);
    }

    /* JADX INFO: renamed from: a */
    public boolean m5255a() {
        return getVisibility() == 0;
    }

    /* JADX INFO: renamed from: a */
    public void m5253a(SuggestedWords suggestedWords) {
        C0816a c0816a = (C0816a) this.mRvCJKGrid.getAdapter();
        c0816a.m5351a(suggestedWords);
        c0816a.notifyDataSetChanged();
        this.mRvCJKGrid.scrollToPosition(0);
    }

    public void setListener(InterfaceC0817b interfaceC0817b) {
        this.mListener = interfaceC0817b;
    }

    @Override // com.blackberry.inputmethod.core.suggestions.C0837b.a
    /* JADX INFO: renamed from: a */
    public void mo5252a(SuggestedWords.SuggestedWordInfo suggestedWordInfo) {
        this.mListener.mo4059a(suggestedWordInfo);
    }

    public void setVisibleHeight(int i) {
        this.f4248d = Math.max(i, this.f4247c);
    }

    public int getViewHeight() {
        if (this.mRvCJKGrid == null || !m5255a()) {
            return 0;
        }
        return this.mRvCJKGrid.getHeight();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(i, this.f4248d);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
    }
}
