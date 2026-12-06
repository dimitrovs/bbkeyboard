package com.blackberry.inputmethod.core.suggestions;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.blackberry.inputmethod.core.SuggestedWords;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.suggestions.b */
/* JADX INFO: loaded from: classes.dex */
class C0837b extends RecyclerView.Adapter<C0837b.b> {

    /* JADX INFO: renamed from: a */
    private a f4355a;

    /* JADX INFO: renamed from: b */
    private SuggestedWords f4356b;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.suggestions.b$a */
    interface a {
        /* JADX INFO: renamed from: a */
        void mo5252a(SuggestedWords.SuggestedWordInfo suggestedWordInfo);
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.suggestions.b$b */
    static class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: q */
        TextView mSuggestedWord;

        b(View view) {
            super(view);
            this.mSuggestedWord = (TextView) view.findViewById(R.id.suggested_word);
        }
    }

    C0837b(SuggestedWords suggestedWords) {
        this.f4356b = suggestedWords;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.cjk_suggested_word, viewGroup, false));
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i) {
        TextView textView = bVar.mSuggestedWord;
        textView.setTag(Integer.valueOf(i));
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.blackberry.inputmethod.core.suggestions.b.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C0837b.this.f4355a.mo5252a(C0837b.this.f4356b.getInfo(((Integer) view.getTag()).intValue()));
            }
        });
        textView.setText(this.f4356b.mo4284a(i));
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a */
    public int getItemCount() {
        return this.f4356b.size();
    }

    /* JADX INFO: renamed from: a */
    public void m5352a(a aVar) {
        this.f4355a = aVar;
    }

    /* JADX INFO: renamed from: d */
    public SuggestedWords m5354d() {
        return this.f4356b;
    }

    /* JADX INFO: renamed from: a */
    public void m5351a(SuggestedWords suggestedWords) {
        this.f4356b = suggestedWords;
    }
}
