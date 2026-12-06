package com.blackberry.inputmethod.keyboard;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import com.blackberry.inputmethod.compat.CursorAnchorInfoCompatWrapper;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.utils.C0885e;
import com.blackberry.inputmethod.core.utils.LeakGuardHandlerWrapper;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.p */
/* JADX INFO: loaded from: classes.dex */
public class C1074p {

    /* JADX INFO: renamed from: a */
    private static final String f6328a = "p";

    /* JADX INFO: renamed from: p */
    private static final b f6329p = new b() { // from class: com.blackberry.inputmethod.keyboard.p.2
        @Override // com.blackberry.inputmethod.keyboard.C1074p.b
        /* JADX INFO: renamed from: a */
        public void mo4511a(String str) {
        }
    };

    /* JADX INFO: renamed from: q */
    private static final TextDecoratorUiOperator f6330q = new TextDecoratorUiOperator() { // from class: com.blackberry.inputmethod.keyboard.p.3
        @Override // com.blackberry.inputmethod.keyboard.TextDecoratorUiOperator
        /* JADX INFO: renamed from: a */
        public void mo7497a() {
        }

        @Override // com.blackberry.inputmethod.keyboard.TextDecoratorUiOperator
        /* JADX INFO: renamed from: a */
        public void layoutUi(Matrix matrix, RectF rectF, boolean z) {
        }

        @Override // com.blackberry.inputmethod.keyboard.TextDecoratorUiOperator
        /* JADX INFO: renamed from: a */
        public void setOnClickListener(Runnable runnable) {
        }

        @Override // com.blackberry.inputmethod.keyboard.TextDecoratorUiOperator
        /* JADX INFO: renamed from: b */
        public void mo7500b() {
        }
    };

    /* JADX INFO: renamed from: l */
    private final b f6341l;

    /* JADX INFO: renamed from: b */
    private int f6331b = 0;

    /* JADX INFO: renamed from: c */
    private String f6332c = null;

    /* JADX INFO: renamed from: d */
    private boolean f6333d = false;

    /* JADX INFO: renamed from: e */
    private RectF f6334e = new RectF();

    /* JADX INFO: renamed from: f */
    private boolean f6335f = false;

    /* JADX INFO: renamed from: g */
    private String f6336g = null;

    /* JADX INFO: renamed from: h */
    private int f6337h = 0;

    /* JADX INFO: renamed from: i */
    private int f6338i = -1;

    /* JADX INFO: renamed from: j */
    private int f6339j = -1;

    /* JADX INFO: renamed from: k */
    private CursorAnchorInfoCompatWrapper f6340k = null;

    /* JADX INFO: renamed from: m */
    private TextDecoratorUiOperator f6342m = f6330q;

    /* JADX INFO: renamed from: n */
    private final Runnable mOnClickHandler = new Runnable() { // from class: com.blackberry.inputmethod.keyboard.p.1
        @Override // java.lang.Runnable
        public void run() {
            C1074p.this.m7491e();
        }
    };

    /* JADX INFO: renamed from: o */
    private final a f6344o = new a(this);

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.p$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo4511a(String str);
    }

    public C1074p(b bVar) {
        this.f6341l = bVar == null ? f6329p : bVar;
    }

    /* JADX INFO: renamed from: a */
    public void m7494a(TextDecoratorUiOperator textDecoratorUiOperator) {
        this.f6342m.mo7497a();
        this.f6342m = textDecoratorUiOperator;
        this.f6342m.setOnClickListener(getOnClickHandler());
    }

    @UsedForTesting
    final Runnable getOnClickHandler() {
        return this.mOnClickHandler;
    }

    /* JADX INFO: renamed from: a */
    public void m7495a(String str, int i, int i2, int i3) {
        this.f6337h = i;
        this.f6336g = str;
        this.f6338i = i2;
        this.f6339j = i3;
        this.f6331b = 1;
        m7486b();
    }

    /* JADX INFO: renamed from: a */
    public void m7496a(boolean z) {
        boolean z2 = this.f6335f != z;
        this.f6335f = z;
        if (z2) {
            m7486b();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m7492a() {
        this.f6336g = null;
        this.f6337h = 0;
        this.f6331b = 0;
        this.f6338i = -1;
        this.f6339j = -1;
        m7488b("Resetting internal state.");
    }

    /* JADX INFO: renamed from: a */
    public void m7493a(CursorAnchorInfoCompatWrapper cursorAnchorInfoCompatWrapper) {
        this.f6340k = cursorAnchorInfoCompatWrapper;
        m7489c();
    }

    /* JADX INFO: renamed from: a */
    private void m7485a(String str) {
        this.f6342m.mo7500b();
        Log.d(f6328a, str);
    }

    /* JADX INFO: renamed from: b */
    private void m7488b(String str) {
        this.f6342m.mo7500b();
    }

    /* JADX INFO: renamed from: b */
    private void m7486b() {
        this.f6344o.m7501a();
    }

    /* JADX INFO: renamed from: c */
    private void m7489c() {
        this.f6344o.m7502b();
        m7490d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m7490d() {
        CursorAnchorInfoCompatWrapper cursorAnchorInfoCompatWrapper = this.f6340k;
        if (cursorAnchorInfoCompatWrapper == null || !cursorAnchorInfoCompatWrapper.isAvailable()) {
            m7488b("CursorAnchorInfo isn't available.");
            return;
        }
        Matrix matrix = cursorAnchorInfoCompatWrapper.getMatrix();
        if (matrix == null) {
            m7485a("Matrix is null");
        }
        CharSequence composingText = cursorAnchorInfoCompatWrapper.getComposingText();
        if (!TextUtils.isEmpty(composingText)) {
            int iM3895d = cursorAnchorInfoCompatWrapper.m3895d();
            int length = (composingText.length() + iM3895d) - 1;
            RectF characterBounds = cursorAnchorInfoCompatWrapper.getCharacterBounds(length);
            boolean z = (cursorAnchorInfoCompatWrapper.getCharacterBoundsFlags(length) & 2) != 0;
            if (characterBounds == null || matrix == null || z) {
                this.f6342m.mo7500b();
                return;
            }
            String string = composingText.toString();
            float f = characterBounds.top;
            float f2 = characterBounds.bottom;
            float f3 = characterBounds.left;
            float fMax = characterBounds.right;
            float fMin = f3;
            boolean z2 = false;
            for (int length2 = composingText.length() - 1; length2 >= 0; length2--) {
                int i = iM3895d + length2;
                RectF characterBounds2 = cursorAnchorInfoCompatWrapper.getCharacterBounds(i);
                int characterBoundsFlags = cursorAnchorInfoCompatWrapper.getCharacterBoundsFlags(i);
                if (characterBounds2 == null || characterBounds2.top != f || characterBounds2.bottom != f2) {
                    break;
                }
                if ((characterBoundsFlags & 4) != 0) {
                    z2 = true;
                }
                fMin = Math.min(characterBounds2.left, fMin);
                fMax = Math.max(characterBounds2.right, fMax);
            }
            this.f6332c = string;
            this.f6333d = z2;
            this.f6334e.set(fMin, f, fMax, f2);
        }
        int iM3890a = cursorAnchorInfoCompatWrapper.m3890a();
        int iM3892b = cursorAnchorInfoCompatWrapper.m3892b();
        switch (this.f6331b) {
            case 0:
                this.f6342m.mo7500b();
                return;
            case 1:
                if (iM3890a != this.f6338i || iM3892b != this.f6339j) {
                    this.f6342m.mo7500b();
                    return;
                }
                this.f6331b = 2;
                break;
            case 2:
                if (iM3890a != this.f6338i || iM3892b != this.f6339j) {
                    this.f6342m.mo7500b();
                    this.f6331b = 0;
                    this.f6338i = -1;
                    this.f6339j = -1;
                    return;
                }
                break;
            default:
                m7485a("Unexpected internal mode=" + this.f6331b);
                return;
        }
        if (!TextUtils.equals(this.f6332c, this.f6336g)) {
            m7485a("mLastComposingText doesn't match mWaitingWord");
        } else if ((cursorAnchorInfoCompatWrapper.m3897f() & 2) != 0) {
            this.f6342m.mo7500b();
        } else {
            this.f6342m.layoutUi(matrix, this.f6334e, this.f6333d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m7491e() {
        if (this.f6331b != 2) {
            return;
        }
        if (C0885e.m5679a(this.f6337h)) {
            this.f6341l.mo4511a(this.f6336g.toLowerCase(Settings.getInstance().getCurrent().mLocale));
        } else {
            this.f6341l.mo4511a(this.f6336g);
        }
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.p$a */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final HandlerC1675a f6346a;

        public a(C1074p c1074p) {
            this.f6346a = new HandlerC1675a(c1074p);
        }

        /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.p$a$a */
        private static final class HandlerC1675a extends LeakGuardHandlerWrapper<C1074p> {
            public HandlerC1675a(C1074p c1074p) {
                super(c1074p);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                C1074p c1074pV = getOwnerInstance();
                if (c1074pV != null && message.what == 0) {
                    c1074pV.m7490d();
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public void m7501a() {
            if (this.f6346a.hasMessages(0)) {
                return;
            }
            this.f6346a.obtainMessage(0).sendToTarget();
        }

        /* JADX INFO: renamed from: b */
        public void m7502b() {
            this.f6346a.removeMessages(0);
        }
    }
}
