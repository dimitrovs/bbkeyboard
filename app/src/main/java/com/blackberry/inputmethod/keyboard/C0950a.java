package com.blackberry.inputmethod.keyboard;

import android.content.res.TypedArray;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.blackberry.inputmethod.core.C0732s;
import com.blackberry.inputmethod.core.EnumC0690f;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.keyboard.internal.BatchInputArbiter;
import com.blackberry.inputmethod.keyboard.internal.GestureStrokeRecognitionParams;
import com.blackberry.inputmethod.keyboard.internal.InterfaceC1046e;
import com.blackberry.inputmethod.keyboard.internal.PointerTrackerQueue;
import com.blackberry.inputmethod.p059e.C0919f;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0950a extends AbstractC1072n {

    /* JADX INFO: renamed from: g */
    private static final String f5097g = "a";

    /* JADX INFO: renamed from: h */
    private static a f5098h;

    /* JADX INFO: renamed from: i */
    private static GestureStrokeRecognitionParams f5099i;

    /* JADX INFO: renamed from: m */
    private static InterfaceC1046e f5102m;

    /* JADX INFO: renamed from: o */
    private static b f5104o;

    /* JADX INFO: renamed from: q */
    private static long f5106q;

    /* JADX INFO: renamed from: r */
    private static boolean f5107r;

    /* JADX INFO: renamed from: j */
    private final BatchInputArbiter f5108j;

    /* JADX INFO: renamed from: k */
    private static KeyboardActionListener f5100k = KeyboardActionListener.f5539f;

    /* JADX INFO: renamed from: l */
    private static boolean f5101l = false;

    /* JADX INFO: renamed from: n */
    private static final PointerTrackerQueue f5103n = new PointerTrackerQueue();

    /* JADX INFO: renamed from: p */
    private static final ArrayList<C0950a> f5105p = new ArrayList<>();

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.a$a */
    public interface a {
        /* JADX INFO: renamed from: c */
        boolean mo6317c();
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.PointerTrackerQueue.Element
    /* JADX INFO: renamed from: e */
    public boolean mo6404e() {
        return false;
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.PointerTrackerQueue.Element
    /* JADX INFO: renamed from: f */
    public boolean mo6405f() {
        return false;
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.PointerTrackerQueue.Element
    /* JADX INFO: renamed from: g */
    public void mo6406g() {
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.PointerTrackerQueue.Element
    /* JADX INFO: renamed from: h */
    public boolean mo6407h() {
        return false;
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.a$b */
    static final class b {

        /* JADX INFO: renamed from: a */
        public final int f5109a;

        public b(TypedArray typedArray) {
            this.f5109a = typedArray.getInt(5, 0);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6382a(TypedArray typedArray, InterfaceC1046e interfaceC1046e, a aVar) {
        f5099i = new GestureStrokeRecognitionParams(typedArray);
        f5104o = new b(typedArray);
        f5102m = interfaceC1046e;
        f5098h = aVar;
    }

    @Override // com.blackberry.inputmethod.keyboard.AbstractC1072n
    /* JADX INFO: renamed from: a */
    public void mo6396a(long j) {
        this.f5108j.m7325a(j, this);
    }

    @Override // com.blackberry.inputmethod.keyboard.AbstractC1072n
    /* JADX INFO: renamed from: b */
    protected void mo6398b(long j) {
        m6394n();
        f5103n.releaseAllPointers(j);
    }

    /* JADX INFO: renamed from: n */
    private void m6394n() {
        m6379a();
        this.f6312a = false;
        m7480l();
        if (f5101l) {
            m6391c(false);
            this.f6313b = false;
            if (C0861ab.m5529a(f5097g, 3)) {
                Log.d(f5097g, String.format("[%d] onCancelBatchInput", Integer.valueOf(this.f6316f)));
            }
            f5100k.mo4140o();
            m6389b(false);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6379a() {
        f5103n.m7295c();
    }

    /* JADX INFO: renamed from: a */
    public static void m6384a(KeyboardActionListener keyboardActionListener) {
        f5100k = keyboardActionListener;
    }

    /* JADX INFO: renamed from: o */
    private static int m6395o() {
        return f5103n.size();
    }

    /* JADX INFO: renamed from: a */
    public static C0950a m6378a(int i) {
        ArrayList<C0950a> arrayList = f5105p;
        for (int size = arrayList.size(); size <= i; size++) {
            arrayList.add(new C0950a(size));
        }
        return arrayList.get(i);
    }

    private C0950a(int i) {
        super(i);
        this.f5108j = new BatchInputArbiter(i, f5099i);
        this.f5108j.setKeyboardGeometry(144, 610);
    }

    /* JADX INFO: renamed from: a */
    public void m6397a(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        long eventTime = motionEvent.getEventTime();
        if (actionMasked == 2) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i = 0; i < pointerCount; i++) {
                C0950a c0950aM6378a = m6378a(motionEvent.getPointerId(i));
                if (!f5101l || c0950aM6378a.m7479k()) {
                    c0950aM6378a.m6380a((int) motionEvent.getX(i), (int) motionEvent.getY(i), eventTime, motionEvent);
                }
            }
        }
        if (f5101l && !m7479k()) {
            mo6408i();
            return;
        }
        int actionIndex = motionEvent.getActionIndex();
        int x = (int) motionEvent.getX(actionIndex);
        int y = (int) motionEvent.getY(actionIndex);
        switch (actionMasked) {
            case 0:
            case 5:
                m6387b(x, y, eventTime);
                break;
            case 1:
            case 6:
                m6390c(x, y, eventTime);
                break;
            case 3:
                mo7477a(x, y, eventTime);
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6383a(KeyEvent keyEvent) {
        if (C0861ab.m5529a(f5097g, 3)) {
            Log.d(f5097g, "onKeyDown: " + keyEvent.getCharacters() + " time: " + keyEvent.getEventTime());
        }
        long downTime = C0919f.m5965d(keyEvent.getKeyCode()) ? keyEvent.getDownTime() : keyEvent.getEventTime();
        if (f5106q != downTime) {
            f5106q = downTime;
            m6386b();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m6388b(KeyEvent keyEvent) {
        if (C0861ab.m5529a(f5097g, 3)) {
            Log.d(f5097g, "onKeyUp: " + keyEvent.getCharacters() + " time: " + keyEvent.getEventTime());
        }
        f5106q = keyEvent.getEventTime();
        m6386b();
    }

    /* JADX INFO: renamed from: a */
    public static void m6385a(boolean z) {
        if (!z) {
            m6389b(false);
        } else if (f5101l) {
            m6389b(true);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m6386b() {
        for (int i = 0; i < f5105p.size(); i++) {
            f5105p.get(i).m7481m();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m6387b(int i, int i2, long j) {
        if (C0861ab.m5529a(f5097g, 3)) {
            printTouchEvent("onDownEvent:", i, i2, j);
        }
        if (j - f5106q < f5104o.f5109a) {
            mo6408i();
            return;
        }
        f5103n.m7290a(this);
        if (f5098h.mo6317c()) {
            this.f6314c = false;
            this.f6312a = Settings.getInstance().getCurrent().f4041D.f3636e;
            if (this.f6312a) {
                m7480l();
                this.f5108j.addDownEventPoint(i, i2, j, f5106q, m6395o());
            }
            C0732s.m4875a().touchStart(this.f6316f, i, i2, j);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m6381a(int i, int i2, long j, boolean z) {
        if (this.f6312a) {
            if (!this.f5108j.m7327a(this.f6313b, i, i2, j, z, this, this)) {
                m6394n();
                return;
            }
            if (!f5101l && this.f5108j.mayStartBatchInput(this)) {
                m6391c(true);
                this.f6313b = true;
                f5103n.m7293b(this, j);
            }
            if (m7479k()) {
                this.f5108j.m7328b(j, this);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m6380a(int i, int i2, long j, MotionEvent motionEvent) {
        if (C0861ab.m5529a(f5097g, 3)) {
            printTouchEvent("onMoveEvent:", i, i2, j);
        }
        if (this.f6314c) {
            return;
        }
        C0732s.m4875a().touchMove(this.f6316f, i, i2, j);
        if (!f5098h.mo6317c() || motionEvent == null) {
            return;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(this.f6316f);
        int historySize = motionEvent.getHistorySize();
        for (int i3 = 0; i3 < historySize; i3++) {
            m6381a((int) motionEvent.getHistoricalX(iFindPointerIndex, i3), (int) motionEvent.getHistoricalY(iFindPointerIndex, i3), motionEvent.getHistoricalEventTime(i3), false);
        }
        m6381a(i, i2, j, true);
    }

    /* JADX INFO: renamed from: c */
    private void m6390c(int i, int i2, long j) {
        if (C0861ab.m5529a(f5097g, 3)) {
            printTouchEvent("onUpEvent  :", i, i2, j);
        }
        f5102m.mo7332b(this);
        if (!f5101l) {
            f5103n.m7291a(this, j);
            C0732s.m4875a().touchCancel(this.f6316f);
        }
        C0732s.m4875a().touchEnd(this.f6316f, i, i2, j);
        m6392f(j);
        f5103n.m7292b(this);
    }

    /* JADX INFO: renamed from: f */
    private void m6392f(long j) {
        this.f6312a = false;
        if (m7479k()) {
            this.f5108j.m7329c(j, this);
            m6391c(false);
            this.f6313b = false;
        }
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.BatchInputArbiter.BatchInputArbiterListener
    /* JADX INFO: renamed from: c */
    public void mo6399c() {
        if (C0861ab.m5529a(f5097g, 3)) {
            Log.d(f5097g, String.format("[%d] onStartBatchInput", Integer.valueOf(this.f6316f)));
        }
        f5100k.mo4138m();
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.BatchInputArbiter.BatchInputArbiterListener
    /* JADX INFO: renamed from: c */
    public void mo6400c(long j) {
        if (C0861ab.m5529a(f5097g, 3)) {
            Log.d(f5097g, String.format("[%d] onUpdateBatchInput", Integer.valueOf(this.f6316f)));
        }
        f5100k.mo4139n();
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.BatchInputArbiter.BatchInputArbiterListener
    /* JADX INFO: renamed from: d */
    public void mo6401d() {
        f5102m.mo7331a(this);
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.BatchInputArbiter.BatchInputArbiterListener
    /* JADX INFO: renamed from: d */
    public void mo6402d(long j) {
        f6310d.m6167b().m6122c(this.f6315e);
        f5102m.mo7330a();
        if (this.f6314c) {
            return;
        }
        if (C0861ab.m5529a(f5097g, 3)) {
            Log.d(f5097g, String.format("[%d] onEndBatchInput", Integer.valueOf(this.f6316f)));
        }
        f5100k.mo4119c(EnumC0690f.HARDWARE);
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.PointerTrackerQueue.Element
    /* JADX INFO: renamed from: e */
    public void onPhantomUpEvent(long j) {
        f5102m.mo7332b(this);
        m6392f(j);
        mo6408i();
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.PointerTrackerQueue.Element
    /* JADX INFO: renamed from: i */
    public void mo6408i() {
        this.f6314c = true;
    }

    /* JADX INFO: renamed from: c */
    private static void m6391c(boolean z) {
        f5101l = z;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m6393j() {
        return f5107r;
    }

    /* JADX INFO: renamed from: b */
    public static void m6389b(boolean z) {
        f5107r = z;
    }
}
