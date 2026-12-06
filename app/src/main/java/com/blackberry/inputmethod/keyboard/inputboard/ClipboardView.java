package com.blackberry.inputmethod.keyboard.inputboard;

import android.content.Context;
import android.content.Intent;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import com.blackberry.inputmethod.core.AudioAndHapticFeedbackManager;
import com.blackberry.inputmethod.core.utils.ResourceUtils;
import com.blackberry.inputmethod.keyboard.Keyboard;
import com.blackberry.inputmethod.keyboard.KeyboardSwitcher;
import com.blackberry.inputmethod.p052c.ClipboardManagerOnPrimaryClipChangedListenerC0626b;
import com.blackberry.inputmethod.p062h.C0933a;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.keyboard.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ClipboardView extends RelativeLayout implements ClipboardManagerOnPrimaryClipChangedListenerC0626b.c, C1004b.c {

    /* JADX INFO: renamed from: a */
    private InterfaceC0980a mListener;

    /* JADX INFO: renamed from: b */
    private final RecyclerView mClipboardView;

    /* JADX INFO: renamed from: c */
    private ClipboardManagerOnPrimaryClipChangedListenerC0626b f5611c;

    /* JADX INFO: renamed from: d */
    private boolean mOpening;

    /* JADX INFO: renamed from: e */
    private Context f5613e;

    /* JADX INFO: renamed from: f */
    private final C0940h f5614f;

    /* JADX INFO: renamed from: g */
    private final KeyboardSwitcher f5615g;

    /* JADX INFO: renamed from: h */
    private final int f5616h;

    /* JADX INFO: renamed from: i */
    private boolean f5617i;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.inputboard.ClipboardView$a */
    public interface InterfaceC0980a {
        /* JADX INFO: renamed from: j */
        void mo6860j();
    }

    public ClipboardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.suggestionStripViewStyle);
        this.f5613e = context;
    }

    public ClipboardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f5617i = false;
        LayoutInflater.from(context).inflate(R.layout.clipboard, this);
        this.mClipboardView = (RecyclerView) findViewById(R.id.clipboardView);
        this.mClipboardView.setLayoutManager(new LinearLayoutManager(context));
        this.f5614f = C0940h.m6146a(context.getApplicationContext());
        m6858e();
        this.f5615g = KeyboardSwitcher.getInstance();
        this.f5616h = ResourceUtils.m5595c(getContext().getResources());
    }

    public void setManaged(boolean z) {
        if (this.f5617i != z) {
            this.f5617i = z;
            mo3889a();
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m6854b() {
        return getVisibility() == 0;
    }

    /* JADX INFO: renamed from: c */
    public boolean m6856c() {
        return this.mOpening;
    }

    public void setOpening(boolean z) {
        this.mOpening = z;
    }

    /* JADX INFO: renamed from: d */
    public void m6857d() {
        setVisibility(0);
        m6850g();
    }

    /* JADX INFO: renamed from: e */
    public void m6858e() {
        setVisibility(8);
    }

    public void setListener(InterfaceC0980a interfaceC0980a) {
        this.mListener = interfaceC0980a;
    }

    public int getViewHeight() {
        if (this.mClipboardView == null || !m6854b()) {
            return 0;
        }
        return this.mClipboardView.getHeight();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int iM5585a = ResourceUtils.m5585a(getContext().getResources()) + getPaddingLeft() + getPaddingRight();
        Keyboard keyboardM6835m = this.f5615g.m6835m();
        if (keyboardM6835m != null && keyboardM6835m.f5308d != 0) {
            i3 = keyboardM6835m.f5308d;
        } else {
            i3 = this.f5616h;
        }
        setMeasuredDimension(iM5585a, i3 + getPaddingTop() + getPaddingBottom());
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
    }

    @Override // com.blackberry.inputmethod.p052c.ClipboardManagerOnPrimaryClipChangedListenerC0626b.c
    /* JADX INFO: renamed from: a */
    public void mo3889a() {
        ClipboardManagerOnPrimaryClipChangedListenerC0626b clipboardManagerOnPrimaryClipChangedListenerC0626b;
        C1004b c1004b = (C1004b) this.mClipboardView.getAdapter();
        if (c1004b == null || (clipboardManagerOnPrimaryClipChangedListenerC0626b = this.f5611c) == null) {
            return;
        }
        c1004b.m6961a(m6849a(clipboardManagerOnPrimaryClipChangedListenerC0626b.m3879a(), this.f5617i));
        c1004b.notifyDataSetChanged();
        m6850g();
    }

    /* JADX INFO: renamed from: a */
    public void m6851a(ClipboardManagerOnPrimaryClipChangedListenerC0626b clipboardManagerOnPrimaryClipChangedListenerC0626b, Context context, boolean z) {
        this.f5611c = clipboardManagerOnPrimaryClipChangedListenerC0626b;
        C1004b c1004b = new C1004b(context, m6849a(this.f5611c.m3879a(), z));
        this.mClipboardView.setAdapter(c1004b);
        c1004b.m6960a(this);
        this.f5611c.m3883a(this);
        this.f5611c.m3882a(c1004b.m6962d());
        this.f5617i = z;
    }

    /* JADX INFO: renamed from: f */
    public void m6859f() {
        this.f5611c.m3887b(this);
    }

    /* JADX INFO: renamed from: a */
    private List<C1004b.a> m6849a(List<ClipboardManagerOnPrimaryClipChangedListenerC0626b.a> list, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (ClipboardManagerOnPrimaryClipChangedListenerC0626b.a aVar : list) {
            if (z || !aVar.f3131b) {
                arrayList.add(new C1004b.a(aVar));
            }
        }
        return arrayList;
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.C1004b.c
    /* JADX INFO: renamed from: a */
    public void mo6852a(C1004b.a aVar) {
        this.f5611c.m3881a(aVar.f5730b);
        m6850g();
        this.f5614f.m6167b().m6111a(C0933a.a.INPUT_BOARD_CLIPBOARD_DELETE_BUTTON_PRESSED_COUNT);
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.C1004b.c
    /* JADX INFO: renamed from: b */
    public void mo6853b(C1004b.a aVar) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", aVar.toString());
        intent.setType("text/plain");
        intent.addFlags(268435456);
        this.f5613e.startActivity(Intent.createChooser(intent, getResources().getText(R.string.send_to)).addFlags(268435456));
        this.f5614f.m6167b().m6111a(C0933a.a.INPUT_BOARD_CLIPBOARD_SHARE_BUTTON_PRESSED_COUNT);
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.C1004b.c
    /* JADX INFO: renamed from: c */
    public void mo6855c(C1004b.a aVar) {
        this.f5611c.m3886b(aVar.f5730b.f3130a);
        this.mListener.mo6860j();
        this.f5614f.m6167b().m6111a(C0933a.a.INPUT_BOARD_CLIPBOARD_PASTE_BUTTON_PRESSED_COUNT);
        AudioAndHapticFeedbackManager.getInstance().performHapticAndAudioFeedback(-1, this);
    }

    /* JADX INFO: renamed from: g */
    private void m6850g() {
        findViewById(R.id.empty_clipboard).setVisibility(this.mClipboardView.getAdapter().getItemCount() == 0 ? 0 : 8);
    }
}
