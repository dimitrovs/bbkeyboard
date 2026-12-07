package com.blackberry.inputmethod.keyboard.slideboard;

import android.content.Context;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import com.blackberry.inputmethod.core.utils.ResourceUtils;
import com.blackberry.inputmethod.keyboard.Keyboard;
import com.blackberry.inputmethod.keyboard.KeyboardSwitcher;
import com.blackberry.keyboard.R;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class QuickPhrasesView extends RelativeLayout implements C1080b.b, InterfaceC1082d {

    /* JADX INFO: renamed from: a */
    private InterfaceC1078a mQuickPhrasesListener;

    /* JADX INFO: renamed from: b */
    private InterfaceC1082d.a mListener;

    /* JADX INFO: renamed from: c */
    private final RecyclerView mQuickPhraseList;

    /* JADX INFO: renamed from: d */
    private final KeyboardSwitcher f6406d;

    /* JADX INFO: renamed from: e */
    private final int f6407e;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.slideboard.QuickPhrasesView$a */
    public interface InterfaceC1078a {
        /* JADX INFO: renamed from: a */
        void mo7547a(CharSequence charSequence, Context context);
    }

    @Override // com.blackberry.inputmethod.keyboard.slideboard.InterfaceC1082d
    public String getSlideBoardType() {
        return "quick_phrase";
    }

    @Override // com.blackberry.inputmethod.keyboard.slideboard.C1080b.b
    /* JADX INFO: renamed from: a */
    public void mo7546a(C1080b.c cVar) {
        if (cVar.f6422b == null) {
            return;  // the row that only says that phrases are on their way
        }
        this.mQuickPhrasesListener.mo7547a(cVar.f6422b, getContext());
        this.mListener.mo7569a();
    }

    public QuickPhrasesView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.suggestionStripViewStyle);
    }

    public QuickPhrasesView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(R.layout.quickphrases, this);
        this.mQuickPhraseList = (RecyclerView) findViewById(R.id.quick_phrase_list);
        this.mQuickPhraseList.setLayoutManager(new LinearLayoutManager(context));
        setVisibility(8);
        this.f6406d = KeyboardSwitcher.getInstance();
        this.f6407e = ResourceUtils.m5595c(getContext().getResources());
    }

    public void setQuickPhrases(List<C1080b.c> list) {
        C1080b c1080b = (C1080b) this.mQuickPhraseList.getAdapter();
        if (c1080b == null) {
            C1080b c1080b2 = new C1080b(list);
            c1080b2.m7558a(this);
            this.mQuickPhraseList.setAdapter(c1080b2);
        } else {
            c1080b.m7559a(list);
            c1080b.notifyDataSetChanged();
        }
    }

    public void setQuickPhrasesListener(InterfaceC1078a interfaceC1078a) {
        this.mQuickPhrasesListener = interfaceC1078a;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int iM5585a = ResourceUtils.m5585a(getContext().getResources()) / 2;
        Keyboard keyboardM6834l = this.f6406d.m6834l();
        if (keyboardM6834l != null && keyboardM6834l.f5308d != 0) {
            i3 = keyboardM6834l.f5308d;
        } else {
            i3 = this.f6407e;
        }
        setMeasuredDimension(iM5585a, i3 + getPaddingTop() + getPaddingBottom());
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
    }

    @Override // com.blackberry.inputmethod.keyboard.slideboard.InterfaceC1082d
    /* JADX INFO: renamed from: a */
    public boolean mo7542a() {
        return getVisibility() == 0;
    }

    @Override // com.blackberry.inputmethod.keyboard.slideboard.InterfaceC1082d
    /* JADX INFO: renamed from: b */
    public void mo7543b() {
        setVisibility(8);
    }

    @Override // com.blackberry.inputmethod.keyboard.slideboard.InterfaceC1082d
    /* JADX INFO: renamed from: c */
    public void mo7545c() {
        setVisibility(0);
    }

    @Override // com.blackberry.inputmethod.keyboard.slideboard.InterfaceC1082d
    public int getSlideBoardWidth() {
        return ResourceUtils.m5585a(getResources()) / 2;
    }

    @Override // com.blackberry.inputmethod.keyboard.slideboard.InterfaceC1082d
    public void setXTranslation(float f) {
        setTranslationX(f);
    }

    @Override // com.blackberry.inputmethod.keyboard.slideboard.InterfaceC1082d
    public void setListener(InterfaceC1082d.a aVar) {
        this.mListener = aVar;
    }
}
