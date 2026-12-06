package com.blackberry.inputmethod.accessibility;

import android.content.Context;
import android.graphics.Rect;
import android.inputmethodservice.Keyboard;
import android.inputmethodservice.KeyboardView;
import android.os.Bundle;
import android.support.v4.view.ViewCompat;
import android.support.v4.view.accessibility.AccessibilityEventCompat;
import android.support.v4.view.accessibility.AccessibilityNodeInfoCompat;
import android.support.v4.view.accessibility.AccessibilityNodeProviderCompat;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.utils.C0887g;
import com.blackberry.keyboard.R;
import java.util.List;

/* JADX INFO: renamed from: com.blackberry.inputmethod.a.i */
/* JADX INFO: loaded from: classes.dex */
final class C0621i<KV extends KeyboardView> extends AccessibilityNodeProviderCompat {

    /* JADX INFO: renamed from: a */
    private static final String f3069a = KeyboardAccessibilityNodeProvider.class.getSimpleName();

    /* JADX INFO: renamed from: h */
    private final KV f3076h;

    /* JADX INFO: renamed from: i */
    private final C0619g<KV> f3077i;

    /* JADX INFO: renamed from: j */
    private Keyboard f3078j;

    /* JADX INFO: renamed from: d */
    private final Rect f3072d = new Rect();

    /* JADX INFO: renamed from: e */
    private final int[] f3073e = C0887g.m5687a();

    /* JADX INFO: renamed from: f */
    private int f3074f = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: g */
    private int f3075g = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: b */
    private final KeyCodeDescriptionMapper f3070b = KeyCodeDescriptionMapper.getInstance();

    /* JADX INFO: renamed from: c */
    private final AccessibilityUtils f3071c = AccessibilityUtils.getInstance();

    public C0621i(KV kv, C0619g<KV> c0619g) {
        this.f3076h = kv;
        this.f3077i = c0619g;
        m3812a(kv.getKeyboard());
    }

    /* JADX INFO: renamed from: a */
    public void m3812a(Keyboard keyboard) {
        this.f3078j = keyboard;
    }

    /* JADX INFO: renamed from: c */
    private Keyboard.Key m3809c(int i) {
        Keyboard keyboard = this.f3078j;
        if (keyboard == null) {
            return null;
        }
        List<Keyboard.Key> keys = keyboard.getKeys();
        if (i < 0 || i >= keys.size()) {
            return null;
        }
        return keys.get(i);
    }

    /* JADX INFO: renamed from: a */
    private int m3806a(Keyboard.Key key) {
        Keyboard keyboard = this.f3078j;
        if (keyboard == null) {
            return -1;
        }
        List<Keyboard.Key> keys = keyboard.getKeys();
        int size = keys.size();
        for (int i = 0; i < size; i++) {
            if (keys.get(i) == key) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public AccessibilityEvent m3810a(Keyboard.Key key, int i) {
        int iM3806a = m3806a(key);
        String strM3807b = m3807b(key);
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i);
        accessibilityEventObtain.setPackageName(this.f3076h.getContext().getPackageName());
        accessibilityEventObtain.setClassName(key.getClass().getName());
        accessibilityEventObtain.setContentDescription(strM3807b);
        accessibilityEventObtain.setEnabled(true);
        AccessibilityEventCompat.asRecord(accessibilityEventObtain).setSource(this.f3076h, iM3806a);
        return accessibilityEventObtain;
    }

    @Override // android.support.v4.view.accessibility.AccessibilityNodeProviderCompat
    /* JADX INFO: renamed from: a */
    public AccessibilityNodeInfoCompat createAccessibilityNodeInfo(int i) {
        if (i == Integer.MAX_VALUE) {
            return null;
        }
        if (i == -1) {
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompatObtain = AccessibilityNodeInfoCompat.obtain((View) this.f3076h);
            ViewCompat.onInitializeAccessibilityNodeInfo(this.f3076h, accessibilityNodeInfoCompatObtain);
            m3808b();
            List<Keyboard.Key> keys = this.f3078j.getKeys();
            int size = keys.size();
            for (int i2 = 0; i2 < size; i2++) {
                keys.get(i2);
                accessibilityNodeInfoCompatObtain.addChild(this.f3076h, i2);
            }
            return accessibilityNodeInfoCompatObtain;
        }
        Keyboard.Key keyM3809c = m3809c(i);
        if (keyM3809c == null) {
            Log.e(f3069a, "Invalid virtual view ID: " + i);
            return null;
        }
        String strM3807b = m3807b(keyM3809c);
        Log.d(f3069a, "key=" + ((Object) keyM3809c.label) + " desc=" + strM3807b);
        Rect rect = new Rect(keyM3809c.x, keyM3809c.y, keyM3809c.x + keyM3809c.width, keyM3809c.y + keyM3809c.height);
        this.f3072d.set(rect);
        this.f3072d.offset(C0887g.m5682a(this.f3073e), C0887g.m5690b(this.f3073e));
        Rect rect2 = this.f3072d;
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatObtain2 = AccessibilityNodeInfoCompat.obtain();
        accessibilityNodeInfoCompatObtain2.setText(keyM3809c.label.toString().trim());
        accessibilityNodeInfoCompatObtain2.setPackageName((CharSequence) this.f3076h.getContext().getPackageName());
        accessibilityNodeInfoCompatObtain2.setClassName((CharSequence) keyM3809c.getClass().getName());
        accessibilityNodeInfoCompatObtain2.setContentDescription(strM3807b);
        accessibilityNodeInfoCompatObtain2.setBoundsInParent(rect);
        accessibilityNodeInfoCompatObtain2.setBoundsInScreen(rect2);
        accessibilityNodeInfoCompatObtain2.setParent((View) this.f3076h);
        accessibilityNodeInfoCompatObtain2.setSource(this.f3076h, i);
        accessibilityNodeInfoCompatObtain2.setEnabled(true);
        accessibilityNodeInfoCompatObtain2.setVisibleToUser(true);
        accessibilityNodeInfoCompatObtain2.setClickable(true);
        if (i != this.f3075g) {
            accessibilityNodeInfoCompatObtain2.addAction(16);
        }
        if (this.f3074f == i) {
            accessibilityNodeInfoCompatObtain2.addAction(128);
        } else {
            accessibilityNodeInfoCompatObtain2.addAction(64);
        }
        return accessibilityNodeInfoCompatObtain2;
    }

    @Override // android.support.v4.view.accessibility.AccessibilityNodeProviderCompat
    /* JADX INFO: renamed from: a */
    public boolean performAction(int i, int i2, Bundle bundle) {
        Keyboard.Key keyM3809c = m3809c(i);
        if (keyM3809c == null) {
            return false;
        }
        return m3813b(keyM3809c, i2);
    }

    /* JADX INFO: renamed from: b */
    boolean m3813b(Keyboard.Key key, int i) {
        if (i == 16) {
            m3814c(key, 1);
            this.f3077i.m3791a(key);
            return true;
        }
        if (i == 32) {
            m3814c(key, 2);
            this.f3077i.m3795b(key);
            return true;
        }
        if (i == 64) {
            this.f3074f = m3806a(key);
            m3814c(key, 32768);
            return true;
        }
        if (i != 128) {
            return false;
        }
        this.f3074f = Integer.MAX_VALUE;
        m3814c(key, 65536);
        return true;
    }

    /* JADX INFO: renamed from: c */
    void m3814c(Keyboard.Key key, int i) {
        this.f3071c.requestSendAccessibilityEvent(m3810a(key, i));
    }

    /* JADX INFO: renamed from: b */
    private String m3807b(Keyboard.Key key) {
        String strM3811a = m3811a(this.f3076h.getContext(), key, false);
        return Settings.getInstance().getCurrent().m5172a(key.codes[0]) ? this.f3071c.getAutoCorrectionDescription(strM3811a, false) : strM3811a;
    }

    /* JADX INFO: renamed from: a */
    public String m3811a(Context context, Keyboard.Key key, boolean z) {
        String strM3770a;
        if (!TextUtils.isEmpty(key.text)) {
            if (Character.codePointCount(key.text, 0, key.text.length()) > 1) {
                strM3770a = key.text.toString();
            } else {
                strM3770a = this.f3070b.m3770a(context, Character.codePointAt(key.text, 0));
            }
            if (strM3770a != null) {
                return strM3770a;
            }
        }
        if (!TextUtils.isEmpty(key.label)) {
            return key.label.toString();
        }
        return context.getString(R.string.spoken_description_unknown);
    }

    /* JADX INFO: renamed from: b */
    private void m3808b() {
        this.f3076h.getLocationOnScreen(this.f3073e);
    }
}
