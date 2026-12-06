package com.blackberry.inputmethod.keyboard.inputboard;

import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Handler;
import android.support.percent.PercentRelativeLayout;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.Toast;
import com.blackberry.inputmethod.core.AudioAndHapticFeedbackManager;
import com.blackberry.inputmethod.core.utils.ResourceUtils;
import com.blackberry.inputmethod.keyboard.Keyboard;
import com.blackberry.inputmethod.keyboard.KeyboardSwitcher;
import com.blackberry.inputmethod.p062h.C0933a;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.keyboard.R;

/* JADX INFO: loaded from: classes.dex */
public final class FccView extends PercentRelativeLayout {

    /* JADX INFO: renamed from: a */
    private static final String f5636a = "FccView";

    /* JADX INFO: renamed from: A */
    private boolean mClosing;

    /* JADX INFO: renamed from: B */
    private boolean f5638B;

    /* JADX INFO: renamed from: C */
    private boolean f5639C;

    /* JADX INFO: renamed from: D */
    private boolean mNeedsUnstuckShiftHack;

    /* JADX INFO: renamed from: E */
    private final C0940h f5641E;

    /* JADX INFO: renamed from: F */
    private final float f5642F;

    /* JADX INFO: renamed from: G */
    private final KeyboardSwitcher f5643G;

    /* JADX INFO: renamed from: H */
    private final int f5644H;

    /* JADX INFO: renamed from: b */
    private InterfaceC0993b mListener;

    /* JADX INFO: renamed from: c */
    private InterfaceC0994c f5646c;

    /* JADX INFO: renamed from: d */
    private ImageView f5647d;

    /* JADX INFO: renamed from: e */
    private ImageView f5648e;

    /* JADX INFO: renamed from: f */
    private ImageView f5649f;

    /* JADX INFO: renamed from: g */
    private ImageView f5650g;

    /* JADX INFO: renamed from: h */
    private ImageView mFccNub;

    /* JADX INFO: renamed from: i */
    private ImageView mCopy;

    /* JADX INFO: renamed from: j */
    private ImageView mPaste;

    /* JADX INFO: renamed from: k */
    private ImageView mSelect;

    /* JADX INFO: renamed from: l */
    private FccFloatingButtonMenu mFccFloatingButtonMenu;

    /* JADX INFO: renamed from: m */
    private boolean f5656m;

    /* JADX INFO: renamed from: n */
    private float mFccNubOriginalX;

    /* JADX INFO: renamed from: o */
    private float mFccNubOriginalY;

    /* JADX INFO: renamed from: p */
    private Handler mHandler;

    /* JADX INFO: renamed from: q */
    private Runnable mRepeatRunnable;

    /* JADX INFO: renamed from: r */
    private Runnable f5661r;

    /* JADX INFO: renamed from: s */
    private final long mKeyRepeatStartTimeout;

    /* JADX INFO: renamed from: t */
    private final long mKeyRepeatInterval;

    /* JADX INFO: renamed from: u */
    private Rect f5664u;

    /* JADX INFO: renamed from: v */
    private boolean f5665v;

    /* JADX INFO: renamed from: w */
    private EnumC0992a f5666w;

    /* JADX INFO: renamed from: x */
    private boolean f5667x;

    /* JADX INFO: renamed from: y */
    private boolean mNubDepressed;

    /* JADX INFO: renamed from: z */
    private boolean mOpening;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.inputboard.FccView$a */
    public enum EnumC0992a {
        LEFT,
        RIGHT,
        UP,
        DOWN
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.inputboard.FccView$b */
    public interface InterfaceC0993b {
        /* JADX INFO: renamed from: a */
        void mo6918a(int i);

        /* JADX INFO: renamed from: a */
        void mo6919a(EnumC0992a enumC0992a);

        /* JADX INFO: renamed from: b */
        void mo6920b(int i);

        /* JADX INFO: renamed from: c */
        void mo6921c(int i);
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.inputboard.FccView$c */
    public interface InterfaceC0994c {
        /* JADX INFO: renamed from: a */
        boolean mo6922a();
    }

    public InterfaceC0993b getListener() {
        return this.mListener;
    }

    public ImageView getLeftFccArrow() {
        return this.f5647d;
    }

    public ImageView getRightFccArrow() {
        return this.f5648e;
    }

    public ImageView getUpFccArrow() {
        return this.f5649f;
    }

    public ImageView getDownFccArrow() {
        return this.f5650g;
    }

    public ImageView getFccNub() {
        return this.mFccNub;
    }

    public float getFccNubOriginalX() {
        return this.mFccNubOriginalX;
    }

    public float getFccNubOriginalY() {
        return this.mFccNubOriginalY;
    }

    /* JADX INFO: renamed from: b */
    public boolean m6900b() {
        return this.f5656m;
    }

    @Override // android.view.View
    public Handler getHandler() {
        return this.mHandler;
    }

    public Runnable getRepeatRunnable() {
        return this.mRepeatRunnable;
    }

    public void setNubDepressed(boolean z) {
        this.mNubDepressed = z;
    }

    public void setRepeatRunnable(Runnable runnable) {
        this.mRepeatRunnable = runnable;
    }

    /* JADX INFO: renamed from: c */
    public boolean m6901c() {
        return this.mOpening;
    }

    public void setOpening(boolean z) {
        this.mOpening = z;
    }

    /* JADX INFO: renamed from: d */
    public boolean m6902d() {
        return this.mClosing;
    }

    public void setClosing(boolean z) {
        this.mClosing = z;
    }

    /* JADX INFO: renamed from: e */
    public boolean m6903e() {
        return this.f5638B;
    }

    /* JADX INFO: renamed from: f */
    public boolean m6904f() {
        return this.mNeedsUnstuckShiftHack;
    }

    public void setNeedsUnstuckShiftHack(boolean z) {
        this.mNeedsUnstuckShiftHack = z;
    }

    /* JADX INFO: renamed from: g */
    public boolean m6905g() {
        return this.f5639C;
    }

    /* JADX INFO: renamed from: a */
    public void m6899a(InterfaceC0993b interfaceC0993b, InterfaceC0994c interfaceC0994c) {
        if (interfaceC0993b == null) {
            FccFloatingButtonMenu fccFloatingButtonMenu = this.mFccFloatingButtonMenu;
            if (fccFloatingButtonMenu != null) {
                fccFloatingButtonMenu.setListener(null);
                this.mFccFloatingButtonMenu = null;
            }
            m6910l();
        }
        this.mListener = interfaceC0993b;
        this.f5646c = interfaceC0994c;
    }

    public FccView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mHandler = new Handler();
        this.f5641E = C0940h.m6146a(context.getApplicationContext());
        Resources resources = context.getResources();
        this.mKeyRepeatStartTimeout = resources.getInteger(R.integer.config_key_repeat_start_timeout);
        this.mKeyRepeatInterval = resources.getInteger(R.integer.config_key_repeat_interval);
        this.f5642F = TypedValue.applyDimension(1, 15.0f, getResources().getDisplayMetrics());
        this.f5661r = new Runnable() { // from class: com.blackberry.inputmethod.keyboard.inputboard.FccView.1
            @Override // java.lang.Runnable
            public void run() {
                FccView.this.m6898w();
            }
        };
        this.mNeedsUnstuckShiftHack = true;
        m6908j();
        this.f5643G = KeyboardSwitcher.getInstance();
        this.f5644H = ResourceUtils.m5595c(resources);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f5647d = (ImageView) findViewById(R.id.left_fcc_caret);
        this.f5648e = (ImageView) findViewById(R.id.right_fcc_caret);
        this.f5649f = (ImageView) findViewById(R.id.up_fcc_caret);
        this.f5650g = (ImageView) findViewById(R.id.down_fcc_caret);
        this.mFccNub = (ImageView) findViewById(R.id.fcc_nub);
        this.mCopy = (ImageView) findViewById(R.id.copy);
        this.mPaste = (ImageView) findViewById(R.id.paste);
        this.mSelect = (ImageView) findViewById(R.id.select);
        this.mFccFloatingButtonMenu = (FccFloatingButtonMenu) findViewById(R.id.fcc_floating_button_menu);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f5667x) {
            return;
        }
        this.f5667x = true;
        this.mFccNubOriginalX = this.mFccNub.getX();
        this.mFccNubOriginalY = this.mFccNub.getY();
        m6896u();
        m6897v();
        this.mFccNub.setOnTouchListener(new ViewOnTouchListenerC1009g(this));
        this.mFccFloatingButtonMenu.setListener(this);
    }

    @Override // android.support.percent.PercentRelativeLayout, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        int iM5585a = ResourceUtils.m5585a(getContext().getResources()) + getPaddingLeft() + getPaddingRight();
        Keyboard keyboardM6835m = this.f5643G.m6835m();
        if (keyboardM6835m != null && keyboardM6835m.f5308d != 0) {
            i3 = keyboardM6835m.f5308d;
        } else {
            i3 = this.f5644H;
        }
        setMeasuredDimension(iM5585a, i3 + getPaddingTop() + getPaddingBottom());
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
    }

    /* JADX INFO: renamed from: h */
    public boolean m6906h() {
        return getVisibility() == 0;
    }

    /* JADX INFO: renamed from: t */
    private boolean m6895t() {
        InterfaceC0994c interfaceC0994c = this.f5646c;
        return interfaceC0994c != null && interfaceC0994c.mo6922a();
    }

    /* JADX INFO: renamed from: i */
    public void m6907i() {
        m6912n();
        if (m6895t()) {
            m6878a(-1);
        }
        setVisibility(0);
    }

    /* JADX INFO: renamed from: j */
    public void m6908j() {
        setVisibility(8);
        m6910l();
        if (this.f5656m) {
            m6878a(-1);
        }
        FccFloatingButtonMenu fccFloatingButtonMenu = this.mFccFloatingButtonMenu;
        if (fccFloatingButtonMenu != null) {
            fccFloatingButtonMenu.m6874b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m6878a(int i) {
        this.f5638B = true;
        this.f5656m = true ^ this.f5656m;
        this.mListener.mo6921c(i);
        if (this.f5656m) {
            this.mSelect.setImageResource(R.drawable.ic_select_selecting_mode_45dp);
            this.f5647d.setImageResource(R.drawable.ic_arrow_active_left_33dp);
            this.f5648e.setImageResource(R.drawable.ic_arrow_active_right_33dp);
            this.f5649f.setImageResource(R.drawable.ic_arrow_active_up_33dp);
            this.f5650g.setImageResource(R.drawable.ic_arrow_active_down_33dp);
        } else {
            this.mSelect.setImageResource(R.drawable.ic_fcc_shift_active_45dp);
        }
        this.f5638B = false;
    }

    /* JADX INFO: renamed from: u */
    private void m6896u() {
        this.f5647d.setOnTouchListener(m6876a(EnumC0992a.LEFT));
        this.f5648e.setOnTouchListener(m6876a(EnumC0992a.RIGHT));
        this.f5649f.setOnTouchListener(m6876a(EnumC0992a.UP));
        this.f5650g.setOnTouchListener(m6876a(EnumC0992a.DOWN));
    }

    /* JADX INFO: renamed from: v */
    private void m6897v() {
        this.mCopy.setOnTouchListener(new View.OnTouchListener() { // from class: com.blackberry.inputmethod.keyboard.inputboard.FccView.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                switch (motionEvent.getAction()) {
                    case 0:
                        FccView.this.m6909k();
                        FccView.this.mListener.mo6918a(31);
                        return true;
                    case 1:
                        FccView.this.m6912n();
                        if (FccView.this.f5656m) {
                            FccView.this.m6878a(1);
                        }
                        if (FccView.this.mFccFloatingButtonMenu != null) {
                            FccView.this.mFccFloatingButtonMenu.m6874b();
                        }
                        FccView.this.f5641E.m6167b().m6111a(C0933a.a.INPUT_BOARD_FCC_COPY_BUTTON_PRESSED_COUNT);
                        FccView.this.mListener.mo6920b(31);
                        Toast.makeText(FccView.this.getContext(), R.string.clipboard_copy_toast_message, 0).show();
                        view.performClick();
                        return true;
                    default:
                        return true;
                }
            }
        });
        this.mPaste.setOnTouchListener(new View.OnTouchListener() { // from class: com.blackberry.inputmethod.keyboard.inputboard.FccView.3
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                switch (motionEvent.getAction()) {
                    case 0:
                        FccView.this.m6909k();
                        FccView.this.mListener.mo6918a(50);
                        break;
                    case 1:
                        if (FccView.this.f5656m) {
                            FccView.this.m6878a(-1);
                        }
                        FccView.this.m6912n();
                        if (FccView.this.mFccFloatingButtonMenu != null) {
                            FccView.this.mFccFloatingButtonMenu.m6874b();
                        }
                        FccView.this.f5641E.m6167b().m6111a(C0933a.a.INPUT_BOARD_FCC_PASTE_BUTTON_PRESSED_COUNT);
                        FccView.this.mListener.mo6920b(50);
                        view.performClick();
                        break;
                }
                return true;
            }
        });
        this.mSelect.setOnClickListener(new View.OnClickListener() { // from class: com.blackberry.inputmethod.keyboard.inputboard.FccView.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (FccView.this.f5656m && FccView.this.mFccFloatingButtonMenu != null) {
                    FccView.this.mFccFloatingButtonMenu.m6874b();
                }
                FccView.this.m6878a(1);
                FccView.this.m6909k();
                FccView.this.m6912n();
                FccView.this.f5641E.m6167b().m6111a(C0933a.a.INPUT_BOARD_FCC_SELECTION_MODE_BUTTON_PRESSED_COUNT);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private View.OnTouchListener m6876a(final EnumC0992a enumC0992a) {
        return new View.OnTouchListener() { // from class: com.blackberry.inputmethod.keyboard.inputboard.FccView.5
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                switch (motionEvent.getAction()) {
                    case 0:
                        if (FccView.this.mNubDepressed || FccView.this.mRepeatRunnable != null) {
                            return false;
                        }
                        FccView.this.m6879a(enumC0992a, true);
                        FccView.this.f5664u = new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                        if (FccView.this.mListener != null) {
                            FccView.this.mListener.mo6919a(enumC0992a);
                        }
                        FccView.this.m6885b(enumC0992a);
                        FccView.this.m6909k();
                        return true;
                    case 1:
                    case 3:
                        if (FccView.this.f5665v) {
                            FccView.this.m6898w();
                            FccView.this.f5665v = false;
                        }
                        FccView.this.m6910l();
                        view.performClick();
                        return true;
                    case 2:
                        if (!FccView.this.f5664u.contains(view.getLeft() + ((int) motionEvent.getX()), view.getTop() + ((int) motionEvent.getY()))) {
                            if (FccView.this.f5665v) {
                                FccView.this.m6898w();
                                FccView.this.f5665v = false;
                            }
                            FccView.this.m6910l();
                            view.performClick();
                        }
                        return true;
                    default:
                        return true;
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m6879a(EnumC0992a enumC0992a, boolean z) {
        ViewPropertyAnimator viewPropertyAnimatorY;
        this.f5666w = enumC0992a;
        switch (enumC0992a) {
            case UP:
                viewPropertyAnimatorY = this.mFccNub.animate().y(this.mFccNubOriginalY - this.f5642F);
                break;
            case RIGHT:
                viewPropertyAnimatorY = this.mFccNub.animate().x(this.mFccNubOriginalX + this.f5642F);
                break;
            case DOWN:
                viewPropertyAnimatorY = this.mFccNub.animate().y(this.mFccNubOriginalY + this.f5642F);
                break;
            case LEFT:
                viewPropertyAnimatorY = this.mFccNub.animate().x(this.mFccNubOriginalX - this.f5642F);
                break;
            default:
                viewPropertyAnimatorY = null;
                break;
        }
        if (viewPropertyAnimatorY != null) {
            viewPropertyAnimatorY.setDuration(75L);
            if (z) {
                viewPropertyAnimatorY.withEndAction(this.f5661r);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public ViewPropertyAnimator m6898w() {
        return this.mFccNub.animate().x(this.mFccNubOriginalX).y(this.mFccNubOriginalY).setDuration(125L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m6885b(final EnumC0992a enumC0992a) {
        this.mHandler.removeCallbacks(this.mRepeatRunnable);
        this.mRepeatRunnable = new Runnable() { // from class: com.blackberry.inputmethod.keyboard.inputboard.FccView.6
            @Override // java.lang.Runnable
            public void run() {
                if (FccView.this.mListener != null) {
                    if (!FccView.this.f5665v) {
                        FccView.this.m6879a(enumC0992a, false);
                        FccView.this.m6909k();
                        FccView.this.f5665v = true;
                    }
                    FccView.this.mListener.mo6919a(enumC0992a);
                }
                FccView.this.mHandler.postDelayed(this, FccView.this.mKeyRepeatInterval);
            }
        };
        this.mHandler.postDelayed(this.mRepeatRunnable, this.mKeyRepeatStartTimeout);
    }

    /* JADX INFO: renamed from: k */
    public void m6909k() {
        AudioAndHapticFeedbackManager.getInstance().performHapticAndAudioFeedback(-42, this);
    }

    /* JADX INFO: renamed from: l */
    public void m6910l() {
        this.mHandler.removeCallbacksAndMessages(null);
        this.mRepeatRunnable = null;
    }

    /* JADX INFO: renamed from: m */
    public boolean m6911m() {
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        ClipDescription primaryClipDescription = clipboardManager.getPrimaryClipDescription();
        boolean z = primaryClipDescription != null && (primaryClipDescription.hasMimeType("text/plain") || primaryClipDescription.hasMimeType("text/html"));
        String strM6964a = C1004b.a.m6964a(clipboardManager.getPrimaryClip());
        return (!z || strM6964a == null || strM6964a.equals("")) ? false : true;
    }

    /* JADX INFO: renamed from: n */
    public void m6912n() {
        boolean zM6911m = m6911m();
        boolean zM6895t = m6895t();
        this.mPaste.setEnabled(zM6911m);
        ImageView imageView = this.mPaste;
        imageView.setImageResource(imageView.isEnabled() ? R.drawable.ic_fcc_paste_active_45dp : R.drawable.ic_fcc_paste_45dp);
        this.mCopy.setEnabled(zM6895t);
        ImageView imageView2 = this.mCopy;
        imageView2.setImageResource(imageView2.isEnabled() ? R.drawable.ic_fcc_copy_active_45dp : R.drawable.ic_fcc_copy_45dp);
        this.mFccFloatingButtonMenu.m6873a(zM6895t);
    }

    /* JADX INFO: renamed from: o */
    public void m6913o() {
        InterfaceC0993b interfaceC0993b = this.mListener;
        if (interfaceC0993b != null) {
            interfaceC0993b.mo6918a(52);
            Toast.makeText(getContext(), R.string.clipboard_copy_toast_message, 0).show();
        }
    }

    /* JADX INFO: renamed from: p */
    public void m6914p() {
        InterfaceC0993b interfaceC0993b = this.mListener;
        if (interfaceC0993b != null) {
            interfaceC0993b.mo6920b(52);
            if (this.f5656m) {
                m6878a(0);
            }
            m6912n();
            this.f5641E.m6167b().m6111a(C0933a.a.INPUT_BOARD_FCC_CUT_BUTTON_PRESSED_COUNT);
        }
    }

    /* JADX INFO: renamed from: q */
    public void m6915q() {
        InterfaceC0993b interfaceC0993b = this.mListener;
        if (interfaceC0993b != null) {
            this.f5639C = true;
            interfaceC0993b.mo6918a(29);
        }
    }

    /* JADX INFO: renamed from: r */
    public void m6916r() {
        InterfaceC0993b interfaceC0993b = this.mListener;
        if (interfaceC0993b != null) {
            interfaceC0993b.mo6920b(29);
            this.f5641E.m6167b().m6111a(C0933a.a.INPUT_BOARD_FCC_SELECT_ALL_BUTTON_PRESSED_COUNT);
        }
    }

    /* JADX INFO: renamed from: s */
    public void m6917s() {
        this.f5639C = false;
        if (!m6895t() || this.f5656m) {
            return;
        }
        m6878a(-1);
    }
}
