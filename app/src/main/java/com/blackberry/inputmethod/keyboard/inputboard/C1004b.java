package com.blackberry.inputmethod.keyboard.inputboard;

import android.content.ClipData;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.Patterns;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.blackberry.inputmethod.p052c.ClipboardManagerOnPrimaryClipChangedListenerC0626b;
import com.blackberry.keyboard.R;
import java.util.List;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.inputboard.b */
/* JADX INFO: loaded from: classes.dex */
public class C1004b extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: a */
    private List<a> f5703a;

    /* JADX INFO: renamed from: b */
    private c f5704b;

    /* JADX INFO: renamed from: c */
    private final ClipboardWebProvider f5705c;

    /* JADX INFO: renamed from: d */
    private int f5706d;

    /* JADX INFO: renamed from: e */
    private final Context f5707e;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.inputboard.b$c */
    interface c {
        /* JADX INFO: renamed from: a */
        void mo6852a(a aVar);

        /* JADX INFO: renamed from: b */
        void mo6853b(a aVar);

        /* JADX INFO: renamed from: c */
        void mo6855c(a aVar);
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.inputboard.b$e */
    interface e {
        /* JADX INFO: renamed from: a */
        void mo6963a(boolean[] zArr);
    }

    /* JADX INFO: renamed from: d */
    public ClipboardWebProvider m6962d() {
        return this.f5705c;
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.inputboard.b$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        final int f5729a;

        /* JADX INFO: renamed from: b */
        final ClipboardManagerOnPrimaryClipChangedListenerC0626b.a f5730b;

        /* JADX INFO: renamed from: c */
        ImageView f5731c;

        /* JADX INFO: renamed from: d */
        boolean f5732d;

        a(ClipboardManagerOnPrimaryClipChangedListenerC0626b.a aVar) {
            this.f5730b = aVar;
            this.f5729a = 0;
        }

        a() {
            this.f5729a = 1;
            this.f5730b = null;
        }

        /* JADX INFO: renamed from: a */
        public static String m6964a(ClipData clipData) {
            ClipData.Item itemAt;
            CharSequence text;
            if (clipData == null || (itemAt = clipData.getItemAt(0)) == null || (text = itemAt.getText()) == null) {
                return null;
            }
            return String.valueOf(text);
        }

        public String toString() {
            return m6964a(this.f5730b.f3130a);
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.inputboard.b$b */
    private static class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: q */
        final TextView mClipboardDataText;

        /* JADX INFO: renamed from: r */
        final ImageView mClipboardImage;

        /* JADX INFO: renamed from: s */
        final ImageView mClipboardExpandMenu;

        /* JADX INFO: renamed from: t */
        final LinearLayout mClipboardImageContainer;

        /* JADX INFO: renamed from: u */
        final LinearLayout mClipboardTextContainer;

        /* JADX INFO: renamed from: v */
        final RelativeLayout mRelativeLayout;

        /* JADX INFO: renamed from: w */
        a f5739w;

        b(View view) {
            super(view);
            this.mClipboardDataText = (TextView) view.findViewById(R.id.clipboard_data_text);
            this.mClipboardImage = (ImageView) view.findViewById(R.id.clipboard_image);
            this.mClipboardExpandMenu = (ImageView) view.findViewById(R.id.clipboard_expand_menu);
            this.mClipboardImageContainer = (LinearLayout) view.findViewById(R.id.clipboard_image_container);
            this.mClipboardTextContainer = (LinearLayout) view.findViewById(R.id.clipboard_text_container);
            this.mRelativeLayout = (RelativeLayout) view.findViewById(R.id.relativeLayout);
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.inputboard.b$d */
    private static class d extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: q */
        final ImageView mBtnDelete;

        /* JADX INFO: renamed from: r */
        final ImageView mBtnShare;

        /* JADX INFO: renamed from: s */
        final ImageView mBtnPaste;

        /* JADX INFO: renamed from: t */
        final ImageView mBtnCollapse;

        /* JADX INFO: renamed from: u */
        final LinearLayout mBtnLayout;

        /* JADX INFO: renamed from: v */
        public a f5745v;

        d(View view) {
            super(view);
            this.mBtnDelete = (ImageView) view.findViewById(R.id.btn_delete);
            this.mBtnShare = (ImageView) view.findViewById(R.id.btn_share);
            this.mBtnPaste = (ImageView) view.findViewById(R.id.btn_paste);
            this.mBtnCollapse = (ImageView) view.findViewById(R.id.btn_collapse);
            this.mBtnLayout = (LinearLayout) view.findViewById(R.id.btn_layout);
        }
    }

    C1004b(Context context, List<a> list) {
        this.f5703a = list;
        this.f5705c = new ClipboardWebProvider(context);
        this.f5707e = context;
        m6942a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m6942a(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(android.R.attr.listPreferredItemHeightLarge, typedValue, true);
        Resources resources = context.getResources();
        this.f5706d = TypedValue.complexToDimensionPixelSize(typedValue.data, resources.getDisplayMetrics()) + resources.getInteger(R.integer.config_clipboard_extra_header_height);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a */
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (i == 0) {
            return new b(layoutInflaterFrom.inflate(R.layout.clip_data_header, viewGroup, false));
        }
        if (i == 1) {
            return new d(layoutInflaterFrom.inflate(R.layout.clip_data_menu, viewGroup, false));
        }
        return null;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a */
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a aVar = this.f5703a.get(i);
        if (aVar.f5729a == 0) {
            m6945a((b) viewHolder, i);
        } else if (aVar.f5729a == 1) {
            m6949a((d) viewHolder, i);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m6943a(RecyclerView.ViewHolder viewHolder, int i, int i2) {
        a aVar;
        if (i2 == 0) {
            aVar = this.f5703a.get(i);
        } else {
            aVar = this.f5703a.get(i - 1);
        }
        String string = aVar.toString();
        if (i2 == 0) {
            ((b) viewHolder).mClipboardImageContainer.setContentDescription(this.f5707e.getString(R.string.spoken_clipboard_expand, string));
            return;
        }
        d dVar = (d) viewHolder;
        dVar.mBtnCollapse.setContentDescription(this.f5707e.getString(R.string.spoken_clipboard_collapse, string));
        dVar.mBtnDelete.setContentDescription(this.f5707e.getString(R.string.spoken_clipboard_delete, string));
        dVar.mBtnShare.setContentDescription(this.f5707e.getString(R.string.spoken_clipboard_share, string));
        dVar.mBtnPaste.setContentDescription(this.f5707e.getString(R.string.spoken_clipboard_paste, string));
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a */
    public int getItemViewType(int i) {
        return this.f5703a.get(i).f5729a;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a */
    public int getItemCount() {
        return this.f5703a.size();
    }

    /* JADX INFO: renamed from: a */
    private void m6945a(b bVar, int i) {
        String string;
        a aVar = this.f5703a.get(i);
        aVar.f5731c = bVar.mClipboardExpandMenu;
        bVar.f5739w = aVar;
        if (!aVar.f5732d) {
            bVar.mClipboardExpandMenu.setVisibility(0);
        }
        if (aVar.f5730b.f3131b) {
            bVar.mClipboardImage.setImageResource(R.drawable.ic_inputboard_text_icon_work);
        } else {
            bVar.mClipboardImage.setImageResource(R.drawable.ic_inputboard_text_icon_24dp);
        }
        String string2 = aVar.toString();
        if (string2 != null) {
            TextView textView = bVar.mClipboardDataText;
            if (ClipboardManagerOnPrimaryClipChangedListenerC0626b.m3869a(aVar.f5730b.f3130a, m6958e())) {
                string = m6959f();
            } else {
                string = string2.toString();
            }
            textView.setText(string);
            String strTrim = string2.toString().trim();
            if (Patterns.WEB_URL.matcher(strTrim).matches()) {
                C1014l c1014lM6983a = this.f5705c.m6983a(strTrim);
                if (c1014lM6983a != null) {
                    m6947a(bVar, c1014lM6983a);
                } else {
                    m6948a(bVar, strTrim);
                }
            }
        }
        m6944a(bVar);
        bVar.mRelativeLayout.setTag(this.f5703a.get(i));
        m6943a(bVar, i, 0);
    }

    /* JADX INFO: renamed from: e */
    private String m6958e() {
        return this.f5707e.getString(R.string.clip_password_keeper_add);
    }

    /* JADX INFO: renamed from: f */
    private String m6959f() {
        return this.f5707e.getString(R.string.clip_password_keeper_mask);
    }

    /* JADX INFO: renamed from: a */
    private void m6944a(final b bVar) {
        bVar.mClipboardTextContainer.setOnClickListener(new View.OnClickListener() { // from class: com.blackberry.inputmethod.keyboard.inputboard.b.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C1004b.this.f5704b.mo6855c(bVar.f5739w);
            }
        });
        bVar.mClipboardImageContainer.setOnClickListener(new View.OnClickListener() { // from class: com.blackberry.inputmethod.keyboard.inputboard.b.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int iIndexOf = C1004b.this.f5703a.indexOf(bVar.f5739w);
                if (iIndexOf >= 0) {
                    C1004b.this.m6956b(bVar, iIndexOf);
                }
            }
        });
        m6946a(bVar, new e() { // from class: com.blackberry.inputmethod.keyboard.inputboard.b.3
            @Override // com.blackberry.inputmethod.keyboard.inputboard.C1004b.e
            /* JADX INFO: renamed from: a */
            public void mo6963a(boolean[] zArr) {
                if (zArr[0]) {
                    bVar.mClipboardTextContainer.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.blackberry.inputmethod.keyboard.inputboard.b.3.1
                        @Override // android.view.View.OnLongClickListener
                        public boolean onLongClick(View view) {
                            C1004b.this.m6955b(bVar);
                            return true;
                        }
                    });
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m6955b(b bVar) {
        ViewGroup.LayoutParams layoutParams = bVar.mRelativeLayout.getLayoutParams();
        boolean z = layoutParams.height == -2;
        layoutParams.height = z ? this.f5706d : -2;
        bVar.mClipboardDataText.setMaxLines(z ? 3 : Integer.MAX_VALUE);
        bVar.mClipboardDataText.setEllipsize(z ? TextUtils.TruncateAt.END : null);
        bVar.mRelativeLayout.setBackgroundResource(z ? R.color.input_board_background_color : R.color.input_board_clipboard_expand_color);
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: a */
    private void m6946a(b bVar, final e eVar) {
        final TextView textView = bVar.mClipboardDataText;
        textView.post(new Runnable() { // from class: com.blackberry.inputmethod.keyboard.inputboard.b.4
            @Override // java.lang.Runnable
            public void run() {
                int lineCount = textView.getLineCount();
                if (lineCount > 0) {
                    if (textView.getLayout().getEllipsisCount(lineCount - 1) > 0) {
                        eVar.mo6963a(new boolean[]{true});
                    } else {
                        eVar.mo6963a(new boolean[]{false});
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private void m6949a(final d dVar, int i) {
        dVar.f5745v = this.f5703a.get(i);
        dVar.mBtnCollapse.setOnClickListener(new View.OnClickListener() { // from class: com.blackberry.inputmethod.keyboard.inputboard.b.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int iIndexOf = C1004b.this.f5703a.indexOf(dVar.f5745v) - 1;
                if (iIndexOf >= 0) {
                    ((a) C1004b.this.f5703a.get(iIndexOf)).f5731c.setVisibility(0);
                    int i2 = iIndexOf + 1;
                    C1004b.this.f5703a.remove(i2);
                    C1004b.this.notifyItemInserted(i2);
                }
            }
        });
        dVar.mBtnDelete.setOnClickListener(new View.OnClickListener() { // from class: com.blackberry.inputmethod.keyboard.inputboard.b.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int iIndexOf = C1004b.this.f5703a.indexOf(dVar.f5745v);
                if (iIndexOf >= 1) {
                    int i2 = iIndexOf - 1;
                    a aVar = (a) C1004b.this.f5703a.get(i2);
                    C1004b.this.f5704b.mo6852a(aVar);
                    C1004b.this.f5705c.m6984b(aVar.toString());
                    C1004b.this.f5703a.remove(iIndexOf);
                    C1004b.this.f5703a.remove(i2);
                    C1004b.this.notifyItemRangeInserted(i2, 2);
                }
            }
        });
        dVar.mBtnShare.setOnClickListener(new View.OnClickListener() { // from class: com.blackberry.inputmethod.keyboard.inputboard.b.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int iIndexOf = C1004b.this.f5703a.indexOf(dVar.f5745v) - 1;
                if (iIndexOf >= 0) {
                    C1004b.this.f5704b.mo6853b((a) C1004b.this.f5703a.get(iIndexOf));
                }
            }
        });
        dVar.mBtnPaste.setOnClickListener(new View.OnClickListener() { // from class: com.blackberry.inputmethod.keyboard.inputboard.b.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int iIndexOf = C1004b.this.f5703a.indexOf(dVar.f5745v) - 1;
                if (iIndexOf >= 0) {
                    C1004b.this.f5704b.mo6855c((a) C1004b.this.f5703a.get(iIndexOf));
                }
            }
        });
        m6943a(dVar, i, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public boolean m6956b(b bVar, int i) {
        int i2 = i + 1;
        a aVar = this.f5703a.get(i);
        if (i2 < this.f5703a.size() && this.f5703a.get(i2).f5729a == 1) {
            this.f5703a.remove(i2);
            notifyItemInserted(i2);
            bVar.mClipboardExpandMenu.setVisibility(0);
            aVar.f5732d = false;
        } else {
            this.f5703a.add(i2, new a());
            notifyItemChanged(i2);
            bVar.mClipboardExpandMenu.setVisibility(4);
            aVar.f5732d = true;
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    void m6961a(List<a> list) {
        this.f5703a = list;
    }

    /* JADX INFO: renamed from: a */
    public void m6960a(c cVar) {
        this.f5704b = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m6947a(b bVar, C1014l c1014l) {
        ImageView imageView = bVar.mClipboardImage;
        Bitmap bitmapM7076d = c1014l.m7076d();
        if (imageView != null && bitmapM7076d != null) {
            imageView.setImageBitmap(bitmapM7076d);
        }
        TextView textView = bVar.mClipboardDataText;
        StringBuilder sb = new StringBuilder();
        if (c1014l.m7069a() != null) {
            sb.append(c1014l.m7069a());
            sb.append("\n");
        }
        sb.append(c1014l.m7073b());
        if (textView != null) {
            textView.setText(sb.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m6948a(b bVar, String str) {
        C1014l c1014l = new C1014l();
        c1014l.m7071a(str);
        this.f5705c.m6982a(c1014l, m6953b(bVar, c1014l));
    }

    /* JADX INFO: renamed from: b */
    private InterfaceC1003a m6953b(final b bVar, final C1014l c1014l) {
        return new InterfaceC1003a() { // from class: com.blackberry.inputmethod.keyboard.inputboard.b.9
            @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1003a
            /* JADX INFO: renamed from: a */
            public void mo6940a() {
                C1004b.this.m6947a(bVar, c1014l);
            }
        };
    }
}
