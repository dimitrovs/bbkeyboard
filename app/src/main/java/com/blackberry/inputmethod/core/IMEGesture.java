package com.blackberry.inputmethod.core;

import android.util.Log;
import android.view.InputDevice;
import android.view.MotionEvent;
import android.view.inputmethod.EditorInfo;
import com.blackberry.inputmethod.core.settings.SettingsValues;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.core.utils.C0863ad;
import com.blackberry.inputmethod.keyboard.Key;
import com.blackberry.inputmethod.keyboard.KeyboardSwitcher;
import com.blackberry.inputmethod.p058d.InterfaceC0913b;
import com.blackberry.inputmethod.p059e.C0919f;
import com.blackberry.inputmethod.p060f.IMEGestureDetector;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.inputmethod.tutorial.C1098f;
import com.blackberry.inputmethod.tutorial.C1100h;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.j */
/* JADX INFO: loaded from: classes.dex */
public final class IMEGesture extends IMEGestureDetector.d {

    /* JADX INFO: renamed from: a */
    private BlackBerryIME f3618a;

    /* JADX INFO: renamed from: b */
    private SettingsValues f3619b;

    /* JADX INFO: renamed from: c */
    private int f3620c;

    /* JADX INFO: renamed from: d */
    private long f3621d;

    /* JADX INFO: renamed from: e */
    private long f3622e;

    /* JADX INFO: renamed from: f */
    private long f3623f;

    /* JADX INFO: renamed from: g */
    private long f3624g;

    /* JADX INFO: renamed from: h */
    private float f3625h;

    /* JADX INFO: renamed from: i */
    private float f3626i;

    /* JADX INFO: renamed from: j */
    private final C0940h f3627j;

    /* JADX INFO: renamed from: k */
    private final InterfaceC0913b f3628k;

    public IMEGesture(BlackBerryIME blackBerryIME, SettingsValues settingsValues, InterfaceC0913b interfaceC0913b) {
        this.f3618a = blackBerryIME;
        m4674a(settingsValues);
        this.f3627j = C0940h.m6146a(blackBerryIME.getApplicationContext());
        this.f3628k = interfaceC0913b;
    }

    @Override // com.blackberry.inputmethod.p060f.IMEGestureDetector.d, com.blackberry.inputmethod.p060f.IMEGestureDetector.c
    /* JADX INFO: renamed from: a */
    public void mo4673a(MotionEvent motionEvent) {
        C0861ab.m5527a("IMEGesture", "onLongPress: " + motionEvent);
    }

    @Override // com.blackberry.inputmethod.p060f.IMEGestureDetector.d, com.blackberry.inputmethod.p060f.IMEGestureDetector.c
    /* JADX INFO: renamed from: b */
    public boolean mo4678b(MotionEvent motionEvent) {
        C0861ab.m5527a("IMEGesture", "onDown: " + motionEvent);
        if (!C0863ad.m5542a(motionEvent)) {
            return false;
        }
        this.f3621d = motionEvent.getEventTime();
        return false;
    }

    /* JADX INFO: renamed from: a */
    private boolean m4666a(float f) {
        if (this.f3618a.m4041T()) {
            if (f > 0.0f) {
                return true;
            }
        } else if (f < 0.0f) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private boolean m4669a(MotionEvent motionEvent, MotionEvent motionEvent2, float f) {
        InputDevice.MotionRange motionRange;
        InputDevice device = InputDevice.getDevice(motionEvent.getDeviceId());
        if (device == null || f <= 0.0f || (motionRange = device.getMotionRange(1)) == null) {
            return false;
        }
        return C0863ad.m5542a(motionEvent) && ((double) (motionEvent2.getY(motionEvent2.getActionIndex()) / motionRange.getMax())) > 0.7d && !this.f3618a.m4070a(motionEvent);
    }

    @Override // com.blackberry.inputmethod.p060f.IMEGestureDetector.d, com.blackberry.inputmethod.p060f.IMEGestureDetector.c
    /* JADX INFO: renamed from: a */
    public boolean mo4676a(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (motionEvent == null || motionEvent2 == null || this.f3618a.m4096ak() > motionEvent.getEventTime()) {
            if (motionEvent == null || motionEvent2 == null) {
                C0861ab.m5530b("IMEGesture", "onFling: ignored. received null motion event event");
            } else {
                C0861ab.m5530b("IMEGesture", "onFling: ignored. latest physical key time is newer than event");
            }
            return false;
        }
        if (C0863ad.m5542a(motionEvent) && this.f3618a.m4092ag() && !this.f3618a.m4091af()) {
            C0861ab.m5530b("IMEGesture", "onFling: ignored. onFling is not supported under type by swiping mode");
            return false;
        }
        if (C0863ad.m5542a(motionEvent) && (this.f3618a.m4104as() || !this.f3618a.m4086aa())) {
            return false;
        }
        int actionIndex = motionEvent.getActionIndex();
        int actionIndex2 = motionEvent2.getActionIndex();
        float deltaX = motionEvent2.getX(actionIndex2) - motionEvent.getX(actionIndex);
        float deltaY = motionEvent2.getY(actionIndex2) - motionEvent.getY(actionIndex);
        float absDeltaX = Math.abs(deltaX);
        float absDeltaY = Math.abs(deltaY);
        double absDeltaYD = absDeltaY;
        double absDeltaXD = absDeltaX;
        if (absDeltaYD <= this.f3619b.f4111au * absDeltaXD) {
            // Horizontal swipe.
            if (this.f3618a.m4070a(motionEvent) && absDeltaYD > (this.f3619b.f4111au / 8.0d) * absDeltaXD) {
                C0861ab.m5530b("IMEGesture", "onFling: horizontal swipe ignored - exceeded flow typing's reduced threshold");
                return false;
            }
            if (this.f3618a.m4089ad()) {
                C0861ab.m5532c("IMEGesture", "onFling: horizontal swipe ignored - accents showing");
                return false;
            }
            if (this.f3618a.m4070a(motionEvent) && motionEvent2.getEventTime() - motionEvent.getEventTime() > this.f3619b.f4069aE) {
                C0861ab.m5530b("IMEGesture", "onFling: flow typing horizontal swipe ignored - too slow ");
                return false;
            }
            float absVelocityX = Math.abs(f);
            boolean fastEnough = (absDeltaX >= this.f3619b.f4113aw && absVelocityX >= this.f3619b.f4114ax) || (absDeltaX >= this.f3619b.f4115ay && absVelocityX >= this.f3619b.f4116az);
            if (!fastEnough) {
                C0861ab.m5530b("IMEGesture", "onFling: horizontal swipe ignored - too slow/short ");
                return false;
            }
            if (m4666a(deltaX)) {
                if (this.f3618a.m4088ac().getMainKeyboardView().getTranslationX() > 0.0f) {
                    this.f3618a.m4088ac().getMainKeyboardView().mo6301a(0.0f, true);
                    return true;
                }
                return m4667a(-18, motionEvent, motionEvent2);
            }
            if (m4668a(motionEvent, motionEvent2)) {
                boolean switched = m4677b();
                this.f3618a.m4078aF();
                return switched;
            }
            if (this.f3618a.m4088ac().getMainKeyboardView().getTranslationX() < 0.0f) {
                this.f3618a.m4088ac().getMainKeyboardView().mo6301a(0.0f, true);
                return true;
            }
            return false;
        }
        if (absDeltaXD >= this.f3619b.f4112av * absDeltaYD) {
            // Neither clearly horizontal nor clearly vertical.
            return false;
        }
        // Vertical swipe.
        float absVelocityY = Math.abs(f2);
        boolean accepted;
        if (this.f3618a.m4070a(motionEvent) && motionEvent2.getEventTime() - motionEvent.getEventTime() > this.f3619b.f4069aE) {
            C0861ab.m5530b("IMEGesture", "onFling: flow typing vertical swipe ignored - too slow");
            accepted = false;
        } else if (m4669a(motionEvent, motionEvent2, f2) || (absDeltaY >= this.f3619b.f4065aA && absVelocityY >= this.f3619b.f4066aB)) {
            C0861ab.m5530b("IMEGesture", "onFling: vertical fast swipe");
            accepted = true;
        } else if (absDeltaY >= this.f3619b.f4067aC && absVelocityY >= this.f3619b.f4116az) {
            C0861ab.m5530b("IMEGesture", "onFling: vertical slow swipe");
            accepted = true;
        } else {
            accepted = false;
        }
        if (!accepted) {
            return false;
        }
        if (deltaY > 0.0f) {
            if (this.f3618a.m4070a(motionEvent) && (absDeltaXD > (this.f3619b.f4112av / 8.0d) * absDeltaYD || absVelocityY <= this.f3619b.f4071aG)) {
                C0861ab.m5530b("IMEGesture", "onFling: vertical swipe ignored - exceeded flow typing's reduced threshold");
                return false;
            }
            C0861ab.m5530b("IMEGesture", "Cycle symbol pages");
            return m4667a(-19, motionEvent, motionEvent2);
        }
        if (deltaY < 0.0f && this.f3618a.isInputViewShown()) {
            C0861ab.m5530b("IMEGesture", "Swipe for prediction selection");
            return m4667a(-17, motionEvent, motionEvent2);
        }
        return false;
    }

    @Override // com.blackberry.inputmethod.p060f.IMEGestureDetector.d, com.blackberry.inputmethod.p060f.IMEGestureDetector.c
    /* JADX INFO: renamed from: c */
    public boolean mo4680c(MotionEvent motionEvent) {
        C0861ab.m5530b("IMEGesture", "onSingleTapUp: " + motionEvent);
        if (C0863ad.m5542a(motionEvent)) {
            this.f3622e = this.f3621d;
            return false;
        }
        if (!this.f3618a.m4144s() || !this.f3618a.m4101ap().isShown()) {
            return false;
        }
        this.f3618a.m4101ap().m5294a(motionEvent.getX(), motionEvent.getY());
        return false;
    }

    @Override // com.blackberry.inputmethod.p060f.IMEGestureDetector.d, com.blackberry.inputmethod.p060f.IMEGestureDetector.c
    /* JADX INFO: renamed from: d */
    public void mo4681d(MotionEvent motionEvent) {
        C0861ab.m5530b("IMEGesture", "onShowPress: " + motionEvent);
        if (C0863ad.m5542a(motionEvent)) {
            this.f3622e = this.f3621d;
        } else if (this.f3618a.m4144s() && this.f3618a.m4101ap().isShown()) {
            this.f3618a.m4101ap().m5301b(motionEvent.getX(), motionEvent.getY());
        }
    }

    @Override // com.blackberry.inputmethod.p060f.IMEGestureDetector.d, com.blackberry.inputmethod.p060f.IMEGestureDetector.b
    /* JADX INFO: renamed from: e */
    public boolean mo4682e(MotionEvent motionEvent) {
        C0861ab.m5530b("IMEGesture", "onDoubleTap: " + motionEvent);
        if (!C0863ad.m5542a(motionEvent)) {
            return false;
        }
        this.f3620c = motionEvent.getPointerId(motionEvent.getActionIndex());
        return false;
    }

    @Override // com.blackberry.inputmethod.p060f.IMEGestureDetector.d, com.blackberry.inputmethod.p060f.IMEGestureDetector.b
    /* JADX INFO: renamed from: f */
    public boolean mo4683f(MotionEvent motionEvent) {
        C0861ab.m5530b("IMEGesture", "onDoubleTapEvent: " + motionEvent);
        if (!C0863ad.m5542a(motionEvent)) {
            return false;
        }
        if ((!this.f3618a.m4095aj() && (!this.f3618a.m4047Z().m5989n() || this.f3618a.m4096ak() >= this.f3622e - ((long) this.f3619b.f4109as))) || !this.f3619b.f4162w) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1 && (actionMasked != 6 || motionEvent.getPointerId(motionEvent.getActionIndex()) != this.f3620c)) {
            if (actionMasked != 3) {
                return false;
            }
            C0861ab.m5530b("IMEGesture", "Cancelling double tap");
            return false;
        }
        this.f3618a.m4039R();
        C1098f c1098fM7831e = this.f3618a.m4097al().m7831e(this.f3618a);
        if (c1098fM7831e != null) {
            c1098fM7831e.m7757b(this.f3618a);
        }
        m4670c();
        C0861ab.m5530b("IMEGesture", "Double tap up, FCC enabled=" + this.f3618a.m4104as());
        if (this.f3618a.m4087ab() != null) {
            this.f3618a.m4087ab().m6574c();
        }
        return true;
    }

    @Override // com.blackberry.inputmethod.p060f.IMEGestureDetector.d, com.blackberry.inputmethod.p060f.IMEGestureDetector.b
    /* JADX INFO: renamed from: g */
    public boolean mo4684g(MotionEvent motionEvent) {
        C0861ab.m5530b("IMEGesture", "onSingleTapConfirmed: " + motionEvent);
        if (C0863ad.m5542a(motionEvent)) {
            C0919f c0919fM4047Z = this.f3618a.m4047Z();
            boolean z = (!c0919fM4047Z.m5989n() && c0919fM4047Z.m5983h(256)) && !c0919fM4047Z.m5993r();
            if ((this.f3618a.m4148w() && !this.f3618a.m4107av().m6998b() && this.f3618a.m4104as()) || z || (this.f3618a.m4089ad() && this.f3621d - this.f3618a.m4096ak() > this.f3619b.f4108ar)) {
                float x = motionEvent.getX(motionEvent.getActionIndex());
                float y = motionEvent.getY(motionEvent.getActionIndex());
                InputDevice device = motionEvent.getDevice();
                float range = device.getMotionRange(0).getRange();
                float range2 = device.getMotionRange(1).getRange();
                double dAbs = Math.abs(((double) y) - (((double) range2) * 0.5d));
                double dAbs2 = Math.abs(((double) x) - (((double) range) * 0.5d));
                boolean z2 = dAbs <= ((double) ((this.f3619b.f4072aH * range2) / 2.0f));
                boolean z3 = dAbs2 <= ((double) ((this.f3619b.f4075aK * range) / 2.0f));
                if (z2 && x <= this.f3619b.f4073aI * range) {
                    this.f3628k.mo4130g(1);
                } else if (z2 && x >= range * (1.0f - this.f3619b.f4073aI)) {
                    this.f3628k.mo4128f(1);
                } else if (z3 && y <= this.f3619b.f4074aJ * range2) {
                    this.f3628k.mo4132h(1);
                } else {
                    if (!z3 || y < range2 * (1.0f - this.f3619b.f4074aJ)) {
                        return true;
                    }
                    this.f3628k.mo4134i(1);
                }
                m4670c();
                this.f3627j.m6167b().m6099a(1);
                return true;
            }
        }
        return false;
    }

    @Override // com.blackberry.inputmethod.p060f.IMEGestureDetector.d, com.blackberry.inputmethod.p060f.IMEGestureDetector.c
    /* JADX INFO: renamed from: b */
    public boolean mo4679b(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        C0919f c0919fM4047Z = this.f3618a.m4047Z();
        boolean z = (!(!c0919fM4047Z.m5989n() && c0919fM4047Z.m5983h(256)) || c0919fM4047Z.m5993r() || this.f3618a.m4094ai()) ? false : true;
        boolean zM4089ad = this.f3618a.m4089ad();
        if (!C0863ad.m5542a(motionEvent) || !this.f3618a.m4148w() || this.f3618a.m4107av().m6998b()) {
            return false;
        }
        if (!this.f3618a.m4104as() && !z && (!zM4089ad || this.f3621d - this.f3618a.m4096ak() <= this.f3619b.f4108ar)) {
            return false;
        }
        long eventTime = motionEvent2.getEventTime();
        long jMax = eventTime - Math.max(this.f3621d, this.f3624g);
        this.f3624g = eventTime;
        int i = zM4089ad ? this.f3619b.f4084aT : this.f3619b.f4079aO;
        int pointerCount = motionEvent2.getPointerCount();
        double dMin = 1.0d;
        if (Math.abs(f) > Math.abs(f2)) {
            if (jMax > 0) {
                double d = i;
                dMin = Math.min(d, Math.max(1.0d, (((double) Math.abs((f * 1000.0f) / jMax)) * d) / ((double) this.f3619b.f4080aP)));
            }
            this.f3625h = (float) (((double) this.f3625h) + (((double) (pointerCount * f)) * dMin));
            int i2 = zM4089ad ? this.f3619b.f4083aS : this.f3619b.f4076aL;
            float f3 = this.f3625h;
            int i3 = (int) (f3 / i2);
            this.f3625h = f3 - (i3 * i2);
            if (i3 != 0) {
                this.f3626i = 0.0f;
                if (Log.isLoggable("IMEGesture", 3)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Scroll ");
                    sb.append(i3 > 0 ? "left" : "right");
                    sb.append(i3);
                    sb.append(", threshold=");
                    sb.append(i2);
                    sb.append(", scaleFactor=");
                    sb.append(dMin);
                    sb.append(", pointerCount=");
                    sb.append(pointerCount);
                    sb.append(", distanceX=");
                    sb.append(f);
                    C0861ab.m5530b("IMEGesture", sb.toString());
                }
                if (i3 > 0) {
                    this.f3628k.mo4130g(i3);
                } else {
                    this.f3628k.mo4128f(-i3);
                }
                m4670c();
                this.f3627j.m6167b().m6099a(i3);
            }
        } else if (!zM4089ad) {
            if (jMax > 0) {
                double d2 = i;
                dMin = Math.min(d2, Math.max(1.0d, (((double) Math.abs((f2 * 1000.0f) / jMax)) * d2) / ((double) this.f3619b.f4080aP)));
            }
            this.f3626i = (float) (((double) this.f3626i) + (((double) (pointerCount * f2)) * dMin));
            EditorInfo currentInputEditorInfo = this.f3618a.getCurrentInputEditorInfo();
            int i4 = (currentInputEditorInfo.inputType & 262144) == 0 && (currentInputEditorInfo.inputType & 131072) == 0 ? this.f3619b.f4078aN : this.f3619b.f4077aM;
            float f4 = this.f3626i;
            int i5 = (int) (f4 / i4);
            this.f3626i = f4 - (i5 * i4);
            if (i5 == 0) {
                return true;
            }
            this.f3625h = 0.0f;
            if (Log.isLoggable("IMEGesture", 3)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Scroll ");
                sb2.append(i5 > 0 ? "up" : "down");
                sb2.append(i5);
                sb2.append(", threshold=");
                sb2.append(i4);
                sb2.append(", scaleFactor=");
                sb2.append(dMin);
                sb2.append(", pointerCount=");
                sb2.append(pointerCount);
                sb2.append(", distanceY=");
                sb2.append(f2);
                C0861ab.m5530b("IMEGesture", sb2.toString());
            }
            if (i5 > 0) {
                this.f3628k.mo4132h(i5);
            } else {
                this.f3628k.mo4134i(-i5);
            }
            m4670c();
            this.f3627j.m6167b().m6099a(i5);
            return true;
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m4674a(SettingsValues settingsValues) {
        this.f3619b = settingsValues;
    }

    /* JADX INFO: renamed from: a */
    private boolean m4667a(int i, MotionEvent motionEvent, MotionEvent motionEvent2) {
        if ((C0863ad.m5542a(motionEvent2) ? this.f3619b.f4106ap : this.f3619b.f4107aq) <= (this.f3619b.f4110at ? motionEvent2.getEventTime() : motionEvent.getEventTime()) - this.f3623f) {
            this.f3618a.m4055a(i, motionEvent, motionEvent2);
            if (!C0863ad.m5542a(motionEvent)) {
                return true;
            }
            m4670c();
            return true;
        }
        C0861ab.m5530b("IMEGesture", "Suppressing gesture around key event");
        return false;
    }

    /* JADX INFO: renamed from: c */
    private void m4670c() {
        C1100h c1100hM7835i = this.f3618a.m4097al().m7835i(this.f3618a);
        if (c1100hM7835i != null) {
            c1100hM7835i.m7771c();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m4671a() {
        m4672a(0L);
    }

    /* JADX INFO: renamed from: a */
    public void m4672a(long j) {
        this.f3623f = j;
    }

    /* JADX INFO: renamed from: a */
    public void m4675a(boolean z) {
        if (z && this.f3618a.m4104as()) {
            this.f3625h = 0.0f;
            this.f3626i = 0.0f;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m4668a(MotionEvent motionEvent, MotionEvent motionEvent2) {
        RichInputMethodManager richInputMethodManager = RichInputMethodManager.getInstance();
        if (richInputMethodManager == null || !richInputMethodManager.m5889c(false) || !this.f3619b.f4050M) {
            return false;
        }
        float x = motionEvent.getX(motionEvent.getActionIndex());
        float y = motionEvent.getY(motionEvent.getActionIndex());
        float y2 = motionEvent2.getY(motionEvent2.getActionIndex());
        Key keyM6604b = KeyboardSwitcher.getInstance().m6834l().getKey(32);
        if (keyM6604b == null) {
            return false;
        }
        float fM6215aa = (keyM6604b.m6215aa() * 0.1f) / 2.0f;
        float fMo6216ab = keyM6604b.mo6216ab();
        float fMo6216ab2 = keyM6604b.mo6216ab() + keyM6604b.m6204Z();
        float fMo6217ac = keyM6604b.mo6217ac() - fM6215aa;
        float fMo6217ac2 = keyM6604b.mo6217ac() + keyM6604b.m6215aa() + fM6215aa;
        return y > fMo6217ac && y < fMo6217ac2 && y2 > fMo6217ac && y2 < fMo6217ac2 && x > fMo6216ab && x < fMo6216ab2;
    }

    /* JADX INFO: renamed from: b */
    public boolean m4677b() {
        return this.f3618a.m4117b(EnumC0690f.SOFTWARE);
    }
}
