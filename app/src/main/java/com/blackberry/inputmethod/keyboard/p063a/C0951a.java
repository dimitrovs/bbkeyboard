package com.blackberry.inputmethod.keyboard.p063a;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.view.ContextThemeWrapper;
import android.view.View;
import com.blackberry.inputmethod.core.utils.C0859a;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.core.utils.ResourceUtils;
import com.blackberry.inputmethod.keyboard.Key;
import com.blackberry.inputmethod.keyboard.KeyboardLayoutSet;
import com.blackberry.inputmethod.keyboard.KeyboardTheme;
import com.blackberry.inputmethod.keyboard.SimplifiedKeyboardView;
import com.blackberry.inputmethod.p058d.InterfaceC0913b;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.keyboard.R;
import java.util.Locale;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.a.a */
/* JADX INFO: loaded from: classes.dex */
public class C0951a implements SimplifiedKeyboardView.InterfaceC0949a {

    /* JADX INFO: renamed from: a */
    private static final String f5110a = "a";

    /* JADX INFO: renamed from: b */
    private final Context f5111b;

    /* JADX INFO: renamed from: c */
    private final SimplifiedKeyboardView mArrowBarView;

    /* JADX INFO: renamed from: d */
    private final KeyboardLayoutSet f5113d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC0913b f5114e;

    /* JADX INFO: renamed from: f */
    private final C0940h f5115f;

    /* JADX INFO: renamed from: g */
    private Handler f5116g = new Handler();

    /* JADX INFO: renamed from: h */
    private final long mKeyRepeatStartTimeout;

    /* JADX INFO: renamed from: i */
    private final long mKeyRepeatInterval;

    /* JADX INFO: renamed from: j */
    private Runnable f5119j;

    @Override // com.blackberry.inputmethod.keyboard.SimplifiedKeyboardView.InterfaceC0949a
    /* JADX INFO: renamed from: b */
    public void mo6376b(Key key) {
    }

    public C0951a(Context context, InterfaceC0913b interfaceC0913b, View view) {
        this.mArrowBarView = (SimplifiedKeyboardView) view.findViewById(R.id.arrow_bar_view);
        this.mArrowBarView.setVisibility(8);
        this.mArrowBarView.setOnKeyEventListener(this);
        this.f5111b = new ContextThemeWrapper(context, KeyboardTheme.m7466a(PreferenceManager.getDefaultSharedPreferences(context)).mStyleId);
        Resources resources = context.getResources();
        this.mKeyRepeatStartTimeout = resources.getInteger(R.integer.config_key_repeat_start_timeout);
        this.mKeyRepeatInterval = resources.getInteger(R.integer.config_key_repeat_interval);
        this.f5113d = m6413e();
        this.f5114e = interfaceC0913b;
        this.f5115f = C0940h.m6146a(context.getApplicationContext());
    }

    /* JADX INFO: renamed from: a */
    public int m6414a() {
        if (this.mArrowBarView.isShown()) {
            return this.mArrowBarView.getHeight();
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public void m6415b() {
        C0861ab.m5530b(f5110a, "Showing ArrowBar");
        this.mArrowBarView.setKeyboard(this.f5113d.m6734a(39, true));
        this.mArrowBarView.setVisibility(0);
    }

    /* JADX INFO: renamed from: c */
    public void m6416c() {
        C0861ab.m5530b(f5110a, "Hiding ArrowBar");
        this.mArrowBarView.setVisibility(8);
    }

    /* JADX INFO: renamed from: d */
    public boolean m6417d() {
        return this.mArrowBarView.getVisibility() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m6412c(Key key) {
        switch (key.m6232c()) {
            case -33:
                this.f5114e.mo4134i(1);
                break;
            case -32:
                this.f5114e.mo4132h(1);
                break;
            case -31:
                this.f5114e.mo4128f(1);
                break;
            case -30:
                this.f5114e.mo4130g(1);
                break;
        }
        this.f5115f.m6167b().m6116b(1);
    }

    @Override // com.blackberry.inputmethod.keyboard.SimplifiedKeyboardView.InterfaceC0949a
    /* JADX INFO: renamed from: a */
    public void mo6374a(final Key key) {
        this.f5116g.removeCallbacks(this.f5119j);
        this.f5119j = new Runnable() { // from class: com.blackberry.inputmethod.keyboard.a.a.1
            @Override // java.lang.Runnable
            public void run() {
                C0951a.this.m6412c(key);
                C0951a.this.f5116g.postDelayed(this, C0951a.this.mKeyRepeatInterval);
            }
        };
        this.f5116g.postDelayed(this.f5119j, this.mKeyRepeatStartTimeout);
    }

    @Override // com.blackberry.inputmethod.keyboard.SimplifiedKeyboardView.InterfaceC0949a
    /* JADX INFO: renamed from: a */
    public void mo6375a(Key key, boolean z) {
        this.f5116g.removeCallbacks(this.f5119j);
        this.f5119j = null;
        if (z) {
            m6412c(key);
        }
    }

    /* JADX INFO: renamed from: e */
    private KeyboardLayoutSet m6413e() {
        KeyboardLayoutSet.a aVar = new KeyboardLayoutSet.a(this.f5111b, null);
        aVar.m6746a(C0859a.m5499a(Locale.ENGLISH.toString(), "arrows"));
        Resources resources = this.f5111b.getResources();
        aVar.m6745a(ResourceUtils.m5585a(resources), resources.getDimensionPixelSize(R.dimen.config_suggestions_strip_height));
        aVar.m6748a();
        return aVar.m6751b();
    }
}
