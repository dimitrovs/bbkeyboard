package com.blackberry.inputmethod.keyboard.slideboard;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.blackberry.keyboard.R;
import java.util.List;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.slideboard.b */
/* JADX INFO: loaded from: classes.dex */
public class C1080b extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: a */
    private List<c> f6414a;

    /* JADX INFO: renamed from: b */
    private b f6415b;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.slideboard.b$b */
    interface b {
        /* JADX INFO: renamed from: a */
        void mo7546a(c cVar);
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.slideboard.b$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        final int f6421a = 0;

        /* JADX INFO: renamed from: b */
        final String f6422b;

        /** Not in the original app: what the row shows, if not the text it writes (see C1081c). */
        final String mShown;

        c(String str) {
            this(str, str);
        }

        c(String shown, String str) {
            this.mShown = shown;
            this.f6422b = str;
        }

        public String toString() {
            return this.mShown;
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.slideboard.b$a */
    private static class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: q */
        final TextView mQuickPhraseText;

        /* JADX INFO: renamed from: r */
        final RelativeLayout mQuickPhraseTextContainer;

        /* JADX INFO: renamed from: s */
        c f6420s;

        a(View view) {
            super(view);
            this.mQuickPhraseText = (TextView) view.findViewById(R.id.quick_phrase_text);
            this.mQuickPhraseTextContainer = (RelativeLayout) view.findViewById(R.id.quick_phrase_text_container);
        }
    }

    C1080b(List<c> list) {
        this.f6414a = list;
    }

    /* JADX INFO: renamed from: a */
    void m7559a(List<c> list) {
        this.f6414a = list;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a */
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (i == 0) {
            return new a(layoutInflaterFrom.inflate(R.layout.quick_phrase_list_item, viewGroup, false));
        }
        return null;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a */
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (this.f6414a.get(i).f6421a == 0) {
            m7557a((a) viewHolder, i);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a */
    public int getItemViewType(int i) {
        return this.f6414a.get(i).f6421a;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a */
    public int getItemCount() {
        return this.f6414a.size();
    }

    /* JADX INFO: renamed from: a */
    private void m7557a(a aVar, int i) {
        c cVar = this.f6414a.get(i);
        aVar.f6420s = cVar;
        aVar.mQuickPhraseText.setText(cVar.toString());
        ViewGroup.LayoutParams layoutParams = aVar.mQuickPhraseTextContainer.getLayoutParams();
        if (i == 0) {
            layoutParams.height = aVar.mQuickPhraseTextContainer.getResources().getDimensionPixelSize(R.dimen.quick_phrase_list_item_height_first_item);
            aVar.mQuickPhraseText.setPadding(0, aVar.mQuickPhraseTextContainer.getResources().getDimensionPixelSize(R.dimen.quick_phrase_list_item_top_padding_first_item), 0, 0);
        } else {
            layoutParams.height = aVar.mQuickPhraseTextContainer.getResources().getDimensionPixelSize(R.dimen.quick_phrase_list_item_height_normal_item);
            aVar.mQuickPhraseText.setPadding(0, aVar.mQuickPhraseTextContainer.getResources().getDimensionPixelSize(R.dimen.quick_phrase_list_item_top_padding_normal_item), 0, 0);
        }
        aVar.mQuickPhraseTextContainer.setLayoutParams(layoutParams);
        m7556a(aVar);
    }

    /* JADX INFO: renamed from: a */
    private void m7556a(final a aVar) {
        aVar.mQuickPhraseTextContainer.setOnClickListener(new View.OnClickListener() { // from class: com.blackberry.inputmethod.keyboard.slideboard.b.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C1080b.this.f6415b.mo7546a(aVar.f6420s);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m7558a(b bVar) {
        this.f6415b = bVar;
    }
}
