package com.blackberry.inputmethod.keyboard;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import com.blackberry.inputmethod.core.C0732s;
import com.blackberry.inputmethod.core.Constants;
import com.blackberry.inputmethod.core.EnumC0690f;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.settings.SettingsValues;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.core.utils.C0887g;
import com.blackberry.inputmethod.core.utils.ResourceUtils;
import com.blackberry.inputmethod.keyboard.internal.BatchInputArbiter;
import com.blackberry.inputmethod.keyboard.internal.BogusMoveEventDetector;
import com.blackberry.inputmethod.keyboard.internal.C1042ay;
import com.blackberry.inputmethod.keyboard.internal.C1053l;
import com.blackberry.inputmethod.keyboard.internal.GestureStrokeDrawingParams;
import com.blackberry.inputmethod.keyboard.internal.GestureStrokeRecognitionParams;
import com.blackberry.inputmethod.keyboard.internal.InterfaceC1046e;
import com.blackberry.inputmethod.keyboard.internal.PointerTrackerQueue;
import com.blackberry.inputmethod.keyboard.internal.TimerProxy;
import com.blackberry.keyboard.R;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.t */
/* JADX INFO: loaded from: classes.dex */
public final class PointerTracker extends AbstractC1072n {

    /* JADX INFO: renamed from: D */
    private static C1042ay f6450D = null;

    /* JADX INFO: renamed from: Y */
    private static boolean f6452Y = false;

    /* JADX INFO: renamed from: j */
    private static final String TAG = "t";

    /* JADX INFO: renamed from: k */
    private static GestureStrokeRecognitionParams f6454k;

    /* JADX INFO: renamed from: o */
    private static InterfaceC1046e f6457o;

    /* JADX INFO: renamed from: r */
    private static d f6459r;

    /* JADX INFO: renamed from: s */
    private static GestureStrokeDrawingParams sGestureStrokeDrawingParams;

    /* JADX INFO: renamed from: t */
    private static boolean sNeedsPhantomSuddenMoveEventHack;

    /* JADX INFO: renamed from: v */
    private static a f6463v;

    /* JADX INFO: renamed from: w */
    private static DrawingProxy sDrawingProxy;

    /* JADX INFO: renamed from: x */
    private static TimerProxy sTimerProxy;

    /* JADX INFO: renamed from: y */
    private static b f6466y;

    /* JADX INFO: renamed from: A */
    private Keyboard mKeyboard;

    /* JADX INFO: renamed from: B */
    private int mPhantomSuddenMoveThreshold;

    /* JADX INFO: renamed from: C */
    private final BogusMoveEventDetector mBogusMoveEventDetector;

    /* JADX INFO: renamed from: F */
    private long mDownTime;

    /* JADX INFO: renamed from: G */
    private int[] mDownCoordinates;

    /* JADX INFO: renamed from: H */
    private long f6472H;

    /* JADX INFO: renamed from: I */
    private long f6473I;

    /* JADX INFO: renamed from: J */
    private Key mCurrentKey;

    /* JADX INFO: renamed from: K */
    private int mKeyX;

    /* JADX INFO: renamed from: L */
    private int mKeyY;

    /* JADX INFO: renamed from: M */
    private float f6477M;

    /* JADX INFO: renamed from: N */
    private long f6478N;

    /* JADX INFO: renamed from: O */
    private int mLastX;

    /* JADX INFO: renamed from: P */
    private int mLastY;

    /* JADX INFO: renamed from: Q */
    private boolean f6481Q;

    /* JADX INFO: renamed from: R */
    private MoreKeysPanel mMoreKeysPanel;

    /* JADX INFO: renamed from: S */
    private boolean f6483S;

    /* JADX INFO: renamed from: T */
    private int f6484T;

    /* JADX INFO: renamed from: U */
    private boolean f6485U;

    /* JADX INFO: renamed from: V */
    private final C1053l f6486V;

    /* JADX INFO: renamed from: W */
    private boolean f6487W;

    /* JADX INFO: renamed from: X */
    private float f6488X;

    /* JADX INFO: renamed from: g */
    int f6489g;

    /* JADX INFO: renamed from: h */
    boolean f6490h;

    /* JADX INFO: renamed from: i */
    boolean f6491i;

    /* JADX INFO: renamed from: l */
    private final BatchInputArbiter f6492l;

    /* JADX INFO: renamed from: q */
    private boolean mIsVkbSlideBoardMoved;

    /* JADX INFO: renamed from: z */
    private KeyDetector mKeyDetector;

    /* JADX INFO: renamed from: m */
    private static KeyboardActionListener mKeyboardActionListener = KeyboardActionListener.f5539f;

    /* JADX INFO: renamed from: n */
    private static boolean f6456n = false;

    /* JADX INFO: renamed from: p */
    private static final PointerTrackerQueue f6458p = new PointerTrackerQueue();

    /* JADX INFO: renamed from: u */
    private static final ArrayList<PointerTracker> sTrackers = new ArrayList<>();

    /* JADX INFO: renamed from: E */
    private static boolean sInGesture = false;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.t$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo6304a(PointerTracker pointerTracker);

        /* JADX INFO: renamed from: b */
        void invalidateKey(Key key);

        /* JADX INFO: renamed from: b */
        void mo6311b(PointerTracker pointerTracker);

        /* JADX INFO: renamed from: c */
        void mo6314c(Key key);

        /* JADX INFO: renamed from: e */
        void mo6320e(Key key);

        /* JADX INFO: renamed from: j */
        void mo6324j();
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.t$b */
    public interface b {
        /* JADX INFO: renamed from: k */
        boolean mo6325k();
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.t$c */
    public interface DrawingProxy {

        /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.t$c$a */
        public enum a {
            CLOSED,
            OPEN_LEFT,
            OPEN_RIGHT,
            SLIDING
        }

        /* JADX INFO: renamed from: a */
        void mo6301a(float f, boolean z);

        float getTranslationX();

        /* JADX INFO: renamed from: t */
        void dismissSlidingKeyInputPreview();
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.t$d */
    static final class d {

        /* JADX INFO: renamed from: a */
        public final boolean f6500a;

        /* JADX INFO: renamed from: b */
        public final int f6501b;

        /* JADX INFO: renamed from: c */
        public final int f6502c;

        /* JADX INFO: renamed from: d */
        public final int f6503d;

        /* JADX INFO: renamed from: e */
        public final int f6504e;

        /* JADX INFO: renamed from: f */
        public final int f6505f;

        /* JADX INFO: renamed from: g */
        public final int f6506g;

        /* JADX INFO: renamed from: h */
        public final int f6507h;

        public d(TypedArray typedArray) {
            this.f6500a = typedArray.getBoolean(40, false);
            this.f6501b = typedArray.getInt(59, 0);
            this.f6502c = typedArray.getDimensionPixelSize(58, 0);
            this.f6503d = typedArray.getInt(57, 0);
            this.f6504e = typedArray.getInt(39, 0);
            this.f6505f = typedArray.getInt(38, 0);
            this.f6506g = typedArray.getInt(48, 0);
            this.f6507h = typedArray.getInt(47, 0);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m7601a(TypedArray typedArray, TimerProxy timerProxy, InterfaceC1046e interfaceC1046e, a aVar, b bVar, DrawingProxy drawingProxy) {
        f6459r = new d(typedArray);
        f6454k = new GestureStrokeRecognitionParams(typedArray);
        sGestureStrokeDrawingParams = new GestureStrokeDrawingParams(typedArray);
        f6450D = new C1042ay(f6454k.mStaticTimeThresholdAfterFastTyping, f6459r.f6503d);
        Resources resources = typedArray.getResources();
        sNeedsPhantomSuddenMoveEventHack = Boolean.parseBoolean(ResourceUtils.getDeviceOverrideValue(resources, R.array.phantom_sudden_move_event_device_list, Boolean.FALSE.toString()));
        BogusMoveEventDetector.init(resources);
        sTimerProxy = timerProxy;
        f6457o = interfaceC1046e;
        f6463v = aVar;
        f6466y = bVar;
        sDrawingProxy = drawingProxy;
    }

    @Override // com.blackberry.inputmethod.keyboard.AbstractC1072n
    /* JADX INFO: renamed from: a */
    public void mo6396a(long j) {
        this.f6492l.m7325a(j, this);
    }

    /* JADX INFO: renamed from: a */
    public static void m7597a() {
        f6458p.m7295c();
    }

    /* JADX INFO: renamed from: a */
    public static void setKeyboardActionListener(KeyboardActionListener keyboardActionListener) {
        mKeyboardActionListener = keyboardActionListener;
    }

    /* JADX INFO: renamed from: y */
    private static int getActivePointerTrackerCount() {
        return f6458p.size();
    }

    /* JADX INFO: renamed from: a */
    public static PointerTracker getPointerTracker(int i) {
        ArrayList<PointerTracker> arrayList = sTrackers;
        for (int size = arrayList.size(); size <= i; size++) {
            arrayList.add(new PointerTracker(size));
        }
        return arrayList.get(i);
    }

    /* JADX INFO: renamed from: b */
    public static boolean isAnyInDraggingFinger() {
        return f6458p.isAnyInDraggingFinger();
    }

    /* JADX INFO: renamed from: a */
    public static void setKeyDetector(KeyDetector keyDetector) {
        if (keyDetector.getKeyboard() == null) {
            return;
        }
        int size = sTrackers.size();
        for (int i = 0; i < size; i++) {
            sTrackers.get(i).setKeyDetectorInner(keyDetector);
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m7641j() {
        int size = sTrackers.size();
        for (int i = 0; i < size; i++) {
            PointerTracker pointerTracker = sTrackers.get(i);
            pointerTracker.m7616b(pointerTracker.getKey());
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m7642n() {
        int size = sTrackers.size();
        for (int i = 0; i < size; i++) {
            sTrackers.get(i).m7588C();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m7612a(Key key) {
        int size = sTrackers.size();
        for (int i = 0; i < size; i++) {
            if (key.equals(sTrackers.get(i).getKey())) {
                return true;
            }
        }
        return false;
    }

    private PointerTracker(int i) {
        super(i);
        this.f6489g = 0;
        this.mKeyDetector = new KeyDetector();
        this.mBogusMoveEventDetector = new BogusMoveEventDetector();
        this.mDownCoordinates = C0887g.m5687a();
        this.mCurrentKey = null;
        this.f6484T = -1;
        this.f6492l = new BatchInputArbiter(i, f6454k);
        this.f6486V = new C1053l(sGestureStrokeDrawingParams);
    }

    /* JADX INFO: renamed from: a */
    private boolean m7613a(Key key, int i, long j) {
        String str;
        String str2;
        if (f6456n || this.f6312a || this.f6314c) {
            return false;
        }
        boolean z = this.f6490h && key.m6256t();
        if (C0861ab.m5529a(TAG, 3)) {
            String str3 = TAG;
            Object[] objArr = new Object[5];
            objArr[0] = Integer.valueOf(this.f6316f);
            objArr[1] = key == null ? "none" : Constants.printableCode(key.m6232c());
            objArr[2] = z ? " ignoreModifier" : "";
            if (key == null) {
                str = "none";
            } else {
                str = key.m6222ah() ? "" : " disabled";
            }
            objArr[3] = str;
            if (i > 0) {
                str2 = " repeatCount=" + i;
            } else {
                str2 = "";
            }
            objArr[4] = str2;
            Log.d(str3, String.format("[%d] onPress    : %s%s%s%s", objArr));
        }
        if (z || key == null || !key.m6222ah()) {
            return false;
        }
        mKeyboardActionListener.onPressKey(key.m6232c(), i, getActivePointerTrackerCount() == 1);
        boolean z2 = this.f6481Q;
        this.f6481Q = false;
        sTimerProxy.startTypingStateTimer(key);
        return z2;
    }

    /* JADX INFO: renamed from: a */
    private void callListenerOnCodeInput(Key key, int i, int i2, int i3, long j, boolean z) {
        boolean z2 = this.f6490h && key.m6256t();
        boolean z3 = key.m6259w() && sTimerProxy.mo7114e();
        int iM6199U = z3 ? key.m6199U() : i;
        if (z2) {
            return;
        }
        if (key.m6222ah() || z3) {
            f6450D.m7308a(iM6199U, j);
            if (iM6199U == -4) {
                mKeyboardActionListener.mo4065a(key.m6198T(), j);
            } else if (iM6199U != -21) {
                if (this.mKeyboard.hasProximityCharsCorrection(iM6199U)) {
                    mKeyboardActionListener.mo4052a(iM6199U, i2, i3, j, z);
                } else {
                    mKeyboardActionListener.mo4052a(iM6199U, -1, -1, j, z);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void callListenerOnRelease(Key key, int i, boolean z) {
        if (!key.m6255s()) {
            if (f6456n || this.f6312a) {
                return;
            }
            if (this.f6314c && !key.m6254r()) {
                return;
            }
        }
        boolean z2 = this.f6490h && key.m6256t();
        if (C0861ab.m5529a(TAG, 3)) {
            String str = TAG;
            Object[] objArr = new Object[5];
            objArr[0] = Integer.valueOf(this.f6316f);
            objArr[1] = Constants.printableCode(i);
            objArr[2] = z ? " sliding" : "";
            objArr[3] = z2 ? " ignoreModifier" : "";
            objArr[4] = key.m6222ah() ? "" : " disabled";
            Log.d(str, String.format("[%d] onRelease  : %s%s%s%s", objArr));
        }
        if (!z2 && key.m6222ah()) {
            mKeyboardActionListener.onReleaseKey(i, z);
        }
    }

    /* JADX INFO: renamed from: z */
    private void m7644z() {
        if (C0861ab.m5529a(TAG, 3)) {
            Log.d(TAG, String.format("[%d] onFinishSlidingInput", Integer.valueOf(this.f6316f)));
        }
        mKeyboardActionListener.mo4141p();
    }

    /* JADX INFO: renamed from: A */
    private void m7586A() {
        if (C0861ab.m5529a(TAG, 3)) {
            Log.d(TAG, String.format("[%d] onCancelInput", Integer.valueOf(this.f6316f)));
        }
        mKeyboardActionListener.mo4142q();
    }

    /* JADX INFO: renamed from: b */
    private void setKeyDetectorInner(KeyDetector keyDetector) {
        Keyboard keyboard = keyDetector.getKeyboard();
        if (keyboard == null) {
            return;
        }
        if (keyDetector == this.mKeyDetector && keyboard == this.mKeyboard) {
            return;
        }
        this.mKeyDetector = keyDetector;
        this.mKeyboard = keyboard;
        this.f6481Q = true;
        int i = this.mKeyboard.mMostCommonKeyWidth;
        int i2 = this.mKeyboard.mMostCommonKeyHeight;
        this.f6492l.setKeyboardGeometry(i, this.mKeyboard.f5308d);
        this.mPhantomSuddenMoveThreshold = (int) (i * 0.25f);
        this.mBogusMoveEventDetector.m7337a(i, i2);
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.PointerTrackerQueue.Element
    /* JADX INFO: renamed from: e */
    public boolean mo6404e() {
        Key key = this.mCurrentKey;
        return key != null && key.m6256t();
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.PointerTrackerQueue.Element
    /* JADX INFO: renamed from: f */
    public boolean mo6405f() {
        Key key = this.mCurrentKey;
        return key != null && key.m6254r();
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.PointerTrackerQueue.Element
    /* JADX INFO: renamed from: g */
    public void mo6406g() {
        m7659v();
        mKeyboardActionListener.onPressKey(-2, 0, true);
        mKeyboardActionListener.mo4052a(-2, -1, -1, SystemClock.uptimeMillis(), false);
        mKeyboardActionListener.onReleaseKey(-2, false);
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.PointerTrackerQueue.Element
    /* JADX INFO: renamed from: h */
    public boolean mo6407h() {
        return this.f6490h;
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.PointerTrackerQueue.Element
    /* JADX INFO: renamed from: e */
    public void onPhantomUpEvent(long j) {
        if (C0861ab.m5529a(TAG, 3)) {
            printTouchEvent("onPhntEvent:", this.mLastX, this.mLastY, j);
        }
        f6457o.mo7332b(this);
        m7635e(this.mLastX, this.mLastY, j);
        mo6408i();
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.PointerTrackerQueue.Element
    /* JADX INFO: renamed from: i */
    public void mo6408i() {
        if (m7655r()) {
            return;
        }
        C0732s.m4875a().touchCancel(this.f6316f);
        this.f6314c = true;
    }

    /* JADX INFO: renamed from: o */
    public Key getKey() {
        return this.mCurrentKey;
    }

    /* JADX INFO: renamed from: a */
    public Key m7645a(int i, int i2) {
        return this.mKeyDetector.detectHitKey(i, i2);
    }

    /* JADX INFO: renamed from: b */
    private void m7616b(Key key) {
        f6463v.mo6320e(key);
        if (key == null) {
            return;
        }
        m7626c(key);
        if (key.m6254r()) {
            for (Key key2 : this.mKeyboard.f5322r) {
                if (key2 != key) {
                    m7626c(key2);
                }
            }
        }
        if (key.m6259w()) {
            int iM6199U = key.m6199U();
            Key keyM6604b = this.mKeyboard.getKey(iM6199U);
            if (keyM6604b != null) {
                m7626c(keyM6604b);
            }
            for (Key key3 : this.mKeyboard.f5323s) {
                if (key3 != key && key3.m6199U() == iM6199U) {
                    m7626c(key3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private static boolean needsToSuppressKeyPreviewPopup(long j) {
        if (f6466y.mo6325k()) {
            return f6450D.m7311c(j);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private void m7606a(Key key, long j) {
        if (key == null) {
            return;
        }
        boolean z = true;
        boolean z2 = key.m6259w() && sTimerProxy.mo7114e();
        if (!key.m6222ah() && !z2) {
            z = false;
        }
        if (z) {
            if (!key.m6258v() && !f6456n && !needsToSuppressKeyPreviewPopup(j)) {
                f6463v.mo6314c(key);
            }
            m7633d(key);
            if (key.m6254r()) {
                for (Key key2 : this.mKeyboard.f5322r) {
                    if (key2 != key) {
                        m7633d(key2);
                    }
                }
            }
            if (z2) {
                int iM6199U = key.m6199U();
                Key keyM6604b = this.mKeyboard.getKey(iM6199U);
                if (keyM6604b != null) {
                    m7633d(keyM6604b);
                }
                for (Key key3 : this.mKeyboard.f5323s) {
                    if (key3 != key && key3.m6199U() == iM6199U) {
                        m7633d(key3);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m7626c(Key key) {
        key.m6221ag();
        f6463v.invalidateKey(key);
    }

    /* JADX INFO: renamed from: d */
    private static void m7633d(Key key) {
        key.m6220af();
        f6463v.invalidateKey(key);
    }

    /* JADX INFO: renamed from: p */
    public C1053l m7653p() {
        return this.f6486V;
    }

    /* JADX INFO: renamed from: a */
    public void m7648a(int[] iArr) {
        C0887g.m5684a(iArr, this.mLastX, this.mLastY);
    }

    /* JADX INFO: renamed from: q */
    public long getDownTime() {
        return this.mDownTime;
    }

    /* JADX INFO: renamed from: b */
    public void m7650b(int[] iArr) {
        C0887g.m5686a(iArr, this.mDownCoordinates);
    }

    /* JADX INFO: renamed from: b */
    private Key onDownKey(int i, int i2, long j) {
        this.mDownTime = j;
        C0887g.m5684a(this.mDownCoordinates, i, i2);
        this.mBogusMoveEventDetector.onDownKey();
        return onMoveToNewKey(m7624c(i, i2), i, i2);
    }

    /* JADX INFO: renamed from: a */
    private static int getDistance(int i, int i2, int i3, int i4) {
        return (int) Math.hypot(i - i3, i2 - i4);
    }

    /* JADX INFO: renamed from: c */
    private Key m7624c(int i, int i2) {
        this.mBogusMoveEventDetector.onMoveKey(getDistance(i, i2, this.mLastX, this.mLastY));
        this.mLastX = i;
        this.mLastY = i2;
        return this.mKeyDetector.detectHitKey(i, i2);
    }

    /* JADX INFO: renamed from: d */
    private Key m7631d(int i, int i2) {
        return m7624c(i, i2);
    }

    /* JADX INFO: renamed from: a */
    private Key onMoveToNewKey(Key key, int i, int i2) {
        this.mCurrentKey = key;
        this.mKeyX = i;
        this.mKeyY = i2;
        return key;
    }

    /* JADX INFO: renamed from: B */
    private void m7587B() {
        if (this.f6314c) {
            return;
        }
        f6463v.mo6311b(this);
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.BatchInputArbiter.BatchInputArbiterListener
    /* JADX INFO: renamed from: c */
    public void mo6399c() {
        if (C0861ab.m5529a(TAG, 3)) {
            Log.d(TAG, String.format("[%d] onStartBatchInput", Integer.valueOf(this.f6316f)));
        }
        mKeyboardActionListener.mo4138m();
        m7642n();
        sTimerProxy.mo7107b(this);
        f6458p.m7297d();
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.BatchInputArbiter.BatchInputArbiterListener
    /* JADX INFO: renamed from: c */
    public void mo6400c(long j) {
        if (C0861ab.m5529a(TAG, 3)) {
            Log.d(TAG, String.format("[%d] onUpdateBatchInput", Integer.valueOf(this.f6316f)));
        }
        mKeyboardActionListener.mo4139n();
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.BatchInputArbiter.BatchInputArbiterListener
    /* JADX INFO: renamed from: d */
    public void mo6401d() {
        f6457o.mo7331a(this);
    }

    @Override // com.blackberry.inputmethod.keyboard.internal.BatchInputArbiter.BatchInputArbiterListener
    /* JADX INFO: renamed from: d */
    public void mo6402d(long j) {
        f6310d.m6167b().m6117b(this.f6315e);
        f6450D.m7310b(j);
        f6457o.mo7330a();
        if (this.f6314c) {
            return;
        }
        if (C0861ab.m5529a(TAG, 3)) {
            Log.d(TAG, String.format("[%d] onEndBatchInput", Integer.valueOf(this.f6316f)));
        }
        mKeyboardActionListener.mo4119c(EnumC0690f.SOFTWARE);
    }

    /* JADX INFO: renamed from: a */
    public void processMotionEvent(MotionEvent motionEvent, KeyDetector keyDetector) {
        int actionMasked = motionEvent.getActionMasked();
        long eventTime = motionEvent.getEventTime();
        if (actionMasked == 0) {
            this.f6489g = 0;
        }
        if (actionMasked == 2) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i = 0; i < pointerCount; i++) {
                PointerTracker pointerTracker = getPointerTracker(motionEvent.getPointerId(i));
                if ((!sInGesture || pointerTracker.m7655r()) && (!f6456n || pointerTracker.m7479k())) {
                    pointerTracker.m7598a((int) motionEvent.getX(i), (int) motionEvent.getY(i), eventTime, motionEvent);
                }
            }
        }
        if ((sInGesture && !m7655r()) || (f6456n && !m7479k())) {
            mo6408i();
            return;
        }
        int actionIndex = motionEvent.getActionIndex();
        int x = (int) motionEvent.getX(actionIndex);
        int y = (int) motionEvent.getY(actionIndex);
        switch (actionMasked) {
            case 0:
            case 5:
                this.f6477M = motionEvent.getRawX();
                this.f6478N = System.nanoTime();
                this.f6487W = false;
                m7628c(false);
                onDownEvent(x, y, eventTime, keyDetector);
                break;
            case 1:
            case 6:
                m7632d(x, y, eventTime);
                break;
            case 3:
                mo7477a(x, y, eventTime);
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    private void onDownEvent(int i, int i2, long j, KeyDetector keyDetector) {
        int distance;
        setKeyDetectorInner(keyDetector);
        if (C0861ab.m5529a(TAG, 3)) {
            printTouchEvent("onDownEvent:", i, i2, j);
        }
        long j2 = j - this.f6472H;
        if (j2 < f6459r.f6501b && (distance = getDistance(i, i2, this.mLastX, this.mLastY)) < f6459r.f6502c) {
            if (C0861ab.m5529a(TAG, 3)) {
                Log.d(TAG, String.format("[%d] onDownEvent: ignore potential noise: time=%d distance=%d", Integer.valueOf(this.f6316f), Long.valueOf(j2), Integer.valueOf(distance)));
            }
            mo6408i();
            return;
        }
        Key keyM7645a = m7645a(i, i2);
        this.mBogusMoveEventDetector.m7339b(i, i2);
        if (keyM7645a != null && keyM7645a.m6256t()) {
            f6458p.releaseAllPointers(j);
        }
        f6458p.m7290a(this);
        m7625c(i, i2, j);
        if (f6466y.mo6325k()) {
            C0732s.m4875a().touchStart(this.f6316f, i, i2, j);
            Keyboard keyboard = this.mKeyboard;
            this.f6312a = (keyboard == null || !keyboard.mId.m6709a() || !Settings.getInstance().getCurrent().f4041D.f3636e || keyM7645a == null || keyM7645a.m6256t()) ? false : true;
            if (this.f6312a) {
                m7480l();
                this.f6492l.addDownEventPoint(i, i2, j, f6450D.m7307a(), getActivePointerTrackerCount());
                this.f6486V.m7371a(i, i2, this.f6492l.getElapsedTimeSinceFirstDown(j));
            }
        }
    }

    /* JADX INFO: renamed from: r */
    boolean m7655r() {
        return this.mMoreKeysPanel != null;
    }

    /* JADX INFO: renamed from: C */
    private void m7588C() {
        if (m7655r()) {
            this.mMoreKeysPanel.mo6362b();
            this.mMoreKeysPanel = null;
            setInGesture(false);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m7625c(int i, int i2, long j) {
        Key keyOnDownKey = onDownKey(i, i2, j);
        this.f6485U = f6459r.f6500a || (keyOnDownKey != null && keyOnDownKey.m6256t()) || this.mKeyDetector.alwaysAllowsKeySelectionByDraggingFinger();
        this.f6481Q = false;
        this.f6314c = false;
        m7589D();
        if (keyOnDownKey != null) {
            if (m7613a(keyOnDownKey, 0, j)) {
                keyOnDownKey = onDownKey(i, i2, j);
            }
            m7640g(keyOnDownKey);
            m7620b(keyOnDownKey, j);
            m7593H();
            m7606a(keyOnDownKey, j);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m7636e(Key key) {
        this.f6490h = true;
    }

    /* JADX INFO: renamed from: D */
    private void m7589D() {
        this.f6490h = false;
        this.f6491i = false;
        f6463v.mo6324j();
    }

    /* JADX INFO: renamed from: a */
    private void onGestureMoveEvent(int i, int i2, long j, boolean z, Key key) {
        if (this.f6312a) {
            if (!this.f6492l.m7327a(this.f6313b, i, i2, j, z, this, this)) {
                m7590E();
                return;
            }
            this.f6486V.m7373b(i, i2, this.f6492l.getElapsedTimeSinceFirstDown(j));
            if (m7655r()) {
                return;
            }
            if (!f6456n && key != null && Character.isLetter(key.m6232c()) && this.f6492l.mayStartBatchInput(this)) {
                m7609a(true);
                this.f6313b = true;
                f6458p.m7293b(this, j);
            }
            if (m7479k()) {
                if (key != null) {
                    this.f6492l.m7328b(j, this);
                }
                m7587B();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m7598a(int i, int i2, long j, MotionEvent motionEvent) {
        if (C0861ab.m5529a(TAG, 3)) {
            printTouchEvent("onMoveEvent:", i, i2, j);
        }
        if (this.f6314c) {
            return;
        }
        if (f6466y.mo6325k() && motionEvent != null) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f6316f);
            int historySize = motionEvent.getHistorySize();
            for (int i3 = 0; i3 < historySize; i3++) {
                onGestureMoveEvent((int) motionEvent.getHistoricalX(iFindPointerIndex, i3), (int) motionEvent.getHistoricalY(iFindPointerIndex, i3), motionEvent.getHistoricalEventTime(i3), false, null);
            }
        }
        if (m7655r()) {
            this.mMoreKeysPanel.mo6363b(this.mMoreKeysPanel.mo6364c(i), this.mMoreKeysPanel.mo6367d(i2), this.f6316f, j);
            m7631d(i, i2);
            if (this.f6491i) {
                f6463v.mo6304a(this);
                return;
            }
            return;
        }
        m7615b(i, i2, j, motionEvent);
        C0732s.m4875a().touchMove(this.f6316f, i, i2, j);
    }

    /* JADX INFO: renamed from: a */
    private void m7603a(Key key, int i, int i2, long j) {
        if (m7613a(key, 0, j)) {
            key = m7631d(i, i2);
        }
        onMoveToNewKey(key, i, i2);
        if (this.f6314c) {
            return;
        }
        m7620b(key, j);
        m7606a(key, j);
    }

    /* JADX INFO: renamed from: a */
    private void m7604a(Key key, int i, int i2, long j, Key key2, int i3, int i4) {
        if (C0861ab.m5529a(TAG, 3)) {
            Log.d(TAG, String.format("[%d] onMoveEvent: phantom sudden move event (distance=%d) is translated to up[%d,%d,%s]/down[%d,%d,%s] events", Integer.valueOf(this.f6316f), Integer.valueOf(getDistance(i, i2, i3, i4)), Integer.valueOf(i3), Integer.valueOf(i4), Constants.printableCode(key2.m6232c()), Integer.valueOf(i), Integer.valueOf(i2), Constants.printableCode(key.m6232c())));
        }
        m7635e(i, i2, j);
        m7625c(i, i2, j);
    }

    /* JADX INFO: renamed from: b */
    private void m7619b(Key key, int i, int i2, long j, Key key2, int i3, int i4) {
        if (C0861ab.m5529a(TAG, 3)) {
            Log.d(TAG, String.format("[%d] onMoveEvent: bogus down-move-up event (raidus=%.2f key diagonal) is  translated to up[%d,%d,%s]/down[%d,%d,%s] events", Integer.valueOf(this.f6316f), Float.valueOf(this.mBogusMoveEventDetector.getDistanceFromDownEvent(i, i2) / ((float) Math.hypot(this.mKeyboard.mMostCommonKeyWidth, this.mKeyboard.mMostCommonKeyHeight))), Integer.valueOf(i3), Integer.valueOf(i4), Constants.printableCode(key2.m6232c()), Integer.valueOf(i), Integer.valueOf(i2), Constants.printableCode(key.m6232c())));
        }
        m7635e(i, i2, j);
        m7625c(i, i2, j);
    }

    /* JADX INFO: renamed from: f */
    private void m7638f(Key key) {
        m7616b(key);
        callListenerOnRelease(key, key.m6232c(), true);
        m7636e(key);
        sTimerProxy.mo7113d(this);
    }

    /* JADX INFO: renamed from: c */
    private void m7627c(Key key, int i, int i2, long j, Key key2, int i3, int i4) {
        if (this.f6483S) {
            m7638f(key2);
            m7640g(key);
            if (this.f6485U) {
                m7603a(key, i, i2, j);
                return;
            }
            if (sNeedsPhantomSuddenMoveEventHack && getDistance(i, i2, i3, i4) >= this.mPhantomSuddenMoveThreshold) {
                m7604a(key, i, i2, j, key2, i3, i4);
                return;
            }
            if (f6450D.m7309a(j) && this.mBogusMoveEventDetector.m7342e(i, i2)) {
                m7619b(key, i, i2, j, key2, i3, i4);
                return;
            }
            if (getActivePointerTrackerCount() > 1 && !f6458p.hasModifierKeyOlderThan(this)) {
                if (C0861ab.m5529a(TAG, 3)) {
                    Log.d(TAG, String.format("[%d] onMoveEvent: detected sliding finger while multi touching", Integer.valueOf(this.f6316f)));
                }
                m7632d(i, i2, j);
                mo6408i();
                m7616b(key2);
                return;
            }
            if (!this.f6312a) {
                mo6408i();
            }
            m7616b(key2);
        }
    }

    /* JADX INFO: renamed from: b */
    private void dragFingerOutFromOldKey(Key key, int i, int i2) {
        m7638f(key);
        if (this.f6485U) {
            onMoveToNewKey((Key) null, i, i2);
        } else {
            if (this.f6312a) {
                return;
            }
            mo6408i();
        }
    }

    /* JADX INFO: renamed from: s */
    public boolean m7656s() {
        return this.f6487W;
    }

    /* JADX INFO: renamed from: d */
    private double m7630d(int i) {
        float f = i;
        float f2 = this.f6477M;
        return Math.sqrt((f - f2) * (f - f2));
    }

    /* JADX INFO: renamed from: b */
    private void m7615b(int i, int i2, long j, MotionEvent motionEvent) {
        if (m7629c(i, i2, j, motionEvent)) {
            return;
        }
        int i3 = this.mLastX;
        int i4 = this.mLastY;
        Key key = this.mCurrentKey;
        Key keyM7631d = m7631d(i, i2);
        if (f6466y.mo6325k()) {
            onGestureMoveEvent(i, i2, j, true, keyM7631d);
            if (f6456n) {
                this.mCurrentKey = null;
                m7616b(key);
                return;
            }
        }
        if (keyM7631d != null) {
            if (key != null && isMajorEnoughMoveToBeOnNewKey(i, i2, j, keyM7631d)) {
                m7627c(keyM7631d, i, i2, j, key, i3, i4);
            } else if (key == null) {
                m7603a(keyM7631d, i, i2, j);
            }
        } else if (key != null && isMajorEnoughMoveToBeOnNewKey(i, i2, j, (Key) null)) {
            dragFingerOutFromOldKey(key, i, i2);
        }
        if (this.f6491i) {
            f6463v.mo6304a(this);
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m7629c(int i, int i2, long j, MotionEvent motionEvent) {
        long jNanoTime = System.nanoTime() - this.f6478N;
        this.mIsVkbSlideBoardMoved = false;
        if (!Settings.getInstance().getCurrent().f4053P || f6452Y || ((!this.f6487W && m7630d(i) <= 150.0d) || jNanoTime <= 200000000)) {
            return false;
        }
        if (!this.f6487W && m7611a(motionEvent)) {
            this.f6487W = true;
            this.f6488X = sDrawingProxy.getTranslationX();
            m7609a(true);
            this.f6313b = true;
            f6458p.m7293b(this, j);
            m7658u();
            m7661x();
            m7616b(this.mCurrentKey);
        }
        float rawX = (int) (motionEvent.getRawX() - this.f6477M);
        if (m7611a(motionEvent)) {
            sDrawingProxy.mo6301a(this.f6488X + rawX, false);
            this.mIsVkbSlideBoardMoved = true;
        }
        return true;
    }

    @Override // com.blackberry.inputmethod.keyboard.AbstractC1072n
    /* JADX INFO: renamed from: a */
    protected void mo7477a(int i, int i2, long j) {
        super.mo7477a(i, i2, j);
        if (this.f6487W) {
            sDrawingProxy.dismissSlidingKeyInputPreview();
        }
    }

    /* JADX INFO: renamed from: d */
    private void m7632d(int i, int i2, long j) {
        if (C0861ab.m5529a(TAG, 3)) {
            printTouchEvent("onUpEvent  :", i, i2, j);
        }
        this.f6472H = j;
        f6457o.mo7332b(this);
        if (this.f6487W) {
            sDrawingProxy.dismissSlidingKeyInputPreview();
            C0732s.m4875a().touchCancel(this.f6316f);
            m7481m();
        }
        if (!f6456n) {
            Key key = this.mCurrentKey;
            if (key != null && key.m6256t()) {
                f6458p.m7293b(this, j);
            } else {
                f6458p.m7291a(this, j);
            }
        }
        m7635e(i, i2, j);
        C0732s.m4875a().touchEnd(this.f6316f, i, i2, j);
        f6458p.m7292b(this);
    }

    /* JADX INFO: renamed from: e */
    private void m7635e(int i, int i2, long j) {
        sTimerProxy.mo7113d(this);
        boolean z = this.f6490h;
        boolean z2 = this.f6491i;
        m7589D();
        this.f6312a = false;
        Key key = this.mCurrentKey;
        this.mCurrentKey = null;
        int i3 = this.f6484T;
        this.f6484T = -1;
        m7616b(key);
        if (m7655r()) {
            if (!this.f6314c) {
                int iMo6364c = this.mMoreKeysPanel.mo6364c(i);
                int iMo6367d = this.mMoreKeysPanel.mo6367d(i2);
                C0732s.m4875a().touchCancel(this.f6316f);
                this.mMoreKeysPanel.mo6366c(iMo6364c, iMo6367d, this.f6316f, j);
            }
            m7588C();
            return;
        }
        if (f6456n) {
            if (key != null) {
                callListenerOnRelease(key, key.m6232c(), true);
            }
            if (m7479k()) {
                this.f6492l.m7329c(j, this);
                m7609a(false);
                this.f6313b = false;
            }
            m7587B();
            return;
        }
        if (this.f6314c) {
            if (key == null) {
                return;
            }
            if (!key.m6254r() && !key.m6255s()) {
                return;
            }
        }
        if (key == null || !key.m6257u() || key.m6232c() != i3 || z) {
            if (sInGesture) {
                if (key != null) {
                    callListenerOnRelease(key, key.m6232c(), true);
                }
            } else {
                C0732s.m4875a().touchCancel(this.f6316f);
                m7618b(key, this.mKeyX, this.mKeyY, j);
                if (z2) {
                    m7644z();
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void onShowMoreKeysPanel(MoreKeysPanel moreKeysPanel) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        m7616b(this.mCurrentKey);
        moreKeysPanel.mo6359a(moreKeysPanel.mo6364c(this.mLastX), moreKeysPanel.mo6367d(this.mLastY), this.f6316f, jUptimeMillis);
        this.mMoreKeysPanel = moreKeysPanel;
        setInGesture(m7655r());
        f6458p.m7293b(this, jUptimeMillis);
        m7628c(true);
    }

    /* JADX INFO: renamed from: t */
    public boolean m7657t() {
        return !this.f6314c;
    }

    /* JADX INFO: renamed from: u */
    public void m7658u() {
        sTimerProxy.mo7107b(this);
    }

    /* JADX INFO: renamed from: v */
    public void m7659v() {
        m7589D();
        mo6408i();
        m7616b(this.mCurrentKey);
        f6458p.m7292b(this);
    }

    /* JADX INFO: renamed from: E */
    private void m7590E() {
        m7597a();
        this.f6312a = false;
        if (f6456n) {
            m7609a(false);
            this.f6313b = false;
            if (C0861ab.m5529a(TAG, 3)) {
                Log.d(TAG, String.format("[%d] onCancelBatchInput", Integer.valueOf(this.f6316f)));
            }
            mKeyboardActionListener.mo4140o();
        }
    }

    @Override // com.blackberry.inputmethod.keyboard.AbstractC1072n
    /* JADX INFO: renamed from: b */
    protected void mo6398b(long j) {
        m7590E();
        m7597a();
        f6458p.releaseAllPointers(j);
        m7591F();
    }

    /* JADX INFO: renamed from: F */
    private void m7591F() {
        sTimerProxy.mo7113d(this);
        m7616b(this.mCurrentKey);
        m7589D();
        m7588C();
    }

    /* JADX INFO: renamed from: a */
    private boolean isMajorEnoughMoveToBeOnNewKey(int i, int i2, long j, Key key) {
        Key key2 = this.mCurrentKey;
        if (key == key2) {
            return false;
        }
        if (key2 == null) {
            return true;
        }
        int keyHysteresisDistanceSquared = this.mKeyDetector.getKeyHysteresisDistanceSquared(this.f6491i);
        int iSquaredDistanceToEdge = key2.squaredDistanceToEdge(i, i2);
        if (iSquaredDistanceToEdge >= keyHysteresisDistanceSquared) {
            if (C0861ab.m5529a(TAG, 3)) {
                Log.d(TAG, String.format("[%d] isMajorEnoughMoveToBeOnNewKey: %.2f key width from key edge", Integer.valueOf(this.f6316f), Float.valueOf(((float) Math.sqrt(iSquaredDistanceToEdge)) / this.mKeyboard.mMostCommonKeyWidth)));
            }
            return true;
        }
        if (this.f6485U || !f6450D.m7309a(j) || !this.mBogusMoveEventDetector.m7340c(i, i2)) {
            return false;
        }
        if (C0861ab.m5529a(TAG, 3)) {
            Log.d(TAG, String.format("[%d] isMajorEnoughMoveToBeOnNewKey: %.2f key diagonal from virtual down point", Integer.valueOf(this.f6316f), Float.valueOf(this.mBogusMoveEventDetector.getAccumulatedDistanceFromDownKey() / ((float) Math.hypot(this.mKeyboard.mMostCommonKeyWidth, this.mKeyboard.mMostCommonKeyHeight)))));
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    private void m7620b(Key key, long j) {
        int longPressTimeout;
        this.f6473I = j;
        sTimerProxy.mo7110c();
        if (f6456n || key == null || !key.m6260x()) {
            return;
        }
        if (!(this.f6490h && key.getMoreKeys() == null) && (longPressTimeout = getLongPressTimeout(key.m6232c())) > 0) {
            sTimerProxy.mo7105a(this, longPressTimeout);
        }
    }

    /* JADX INFO: renamed from: c */
    public long m7651c(int i) {
        return this.f6473I + ((long) getLongPressTimeout(i));
    }

    /* JADX INFO: renamed from: e */
    private int getLongPressTimeout(int i) {
        if (i == -1) {
            return f6459r.f6506g;
        }
        int i2 = Settings.getInstance().getCurrent().f4165z;
        if (this.f6491i) {
            return i2 * 3;
        }
        return Settings.getInstance().getCurrent().f4053P ? Settings.getInstance().getCurrent().mScreenMetrics : i2;
    }

    /* JADX INFO: renamed from: b */
    private void m7618b(Key key, int i, int i2, long j) {
        if (key == null) {
            m7586A();
            return;
        }
        int iM6232c = key.m6232c();
        callListenerOnCodeInput(key, iM6232c, i, i2, j, false);
        callListenerOnRelease(key, iM6232c, false);
    }

    /* JADX INFO: renamed from: w */
    public void m7660w() {
        this.f6483S = true;
    }

    /* JADX INFO: renamed from: x */
    public void m7661x() {
        sTimerProxy.mo7104a(this);
    }

    /* JADX INFO: renamed from: g */
    private void m7640g(Key key) {
        if (f6456n || key == null || !key.m6257u() || this.f6490h) {
            return;
        }
        startKeyRepeatTimer(1);
    }

    /* JADX INFO: renamed from: b */
    public void onKeyRepeat(int i, int i2) {
        m7628c(true);
        Key key = getKey();
        if (key == null || key.m6232c() != i) {
            this.f6484T = -1;
            return;
        }
        this.f6484T = i;
        this.f6312a = false;
        startKeyRepeatTimer(i2 + 1);
        m7613a(key, i2, SystemClock.uptimeMillis());
        callListenerOnCodeInput(key, i, this.mKeyX, this.mKeyY, SystemClock.uptimeMillis(), true);
    }

    /* JADX INFO: renamed from: G */
    private int m7592G() {
        if (Settings.getInstance().getCurrent().f4053P) {
            return Settings.getInstance().getCurrent().mScreenMetrics;
        }
        return f6459r.f6504e;
    }

    /* JADX INFO: renamed from: f */
    private void startKeyRepeatTimer(int i) {
        sTimerProxy.startKeyRepeatTimerOf(this, i, i == 1 ? m7592G() : f6459r.f6505f);
    }

    /* JADX INFO: renamed from: H */
    private void m7593H() {
        this.f6483S = false;
        sTimerProxy.mo7108b(this, f6459r.f6507h);
    }

    @Override // com.blackberry.inputmethod.keyboard.AbstractC1072n
    /* JADX INFO: renamed from: a */
    protected void printTouchEvent(String str, int i, int i2, long j) {
        Key keyDetectHitKey = this.mKeyDetector.detectHitKey(i, i2);
        String strPrintableCode = keyDetectHitKey == null ? "none" : Constants.printableCode(keyDetectHitKey.m6232c());
        String str2 = TAG;
        Object[] objArr = new Object[7];
        objArr[0] = Integer.valueOf(this.f6316f);
        objArr[1] = this.f6314c ? "-" : " ";
        objArr[2] = str;
        objArr[3] = Integer.valueOf(i);
        objArr[4] = Integer.valueOf(i2);
        objArr[5] = Long.valueOf(j);
        objArr[6] = strPrintableCode;
        Log.d(str2, String.format("[%d]%s%s %4d %4d %5d %s", objArr));
    }

    /* JADX INFO: renamed from: a */
    private static void m7609a(boolean z) {
        f6456n = z;
    }

    /* JADX INFO: renamed from: b */
    private static void setInGesture(boolean z) {
        sInGesture = z;
    }

    /* JADX INFO: renamed from: c */
    private static void m7628c(boolean z) {
        f6452Y = z;
    }

    /* JADX INFO: renamed from: a */
    private boolean m7611a(MotionEvent motionEvent) {
        int historySize = motionEvent.getHistorySize();
        if (motionEvent.getPointerCount() > 1 && historySize > 0) {
            this.f6489g = (int) (motionEvent.getX(1) - ((int) motionEvent.getHistoricalX(1, 0)));
        }
        SettingsValues current = Settings.getInstance().getCurrent();
        return (!current.f4158s && motionEvent.getPointerCount() == 1 && this.f6489g == 0) || (current.f4158s && motionEvent.getPointerCount() == 2);
    }

    @UsedForTesting
    public boolean isVkbSlideBoardMoved() {
        return this.mIsVkbSlideBoardMoved;
    }
}
