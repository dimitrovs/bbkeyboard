package com.blackberry.inputmethod.accessibility;

import android.graphics.Rect;
import android.os.Bundle;
import android.support.v4.view.ViewCompat;
import android.support.v4.view.accessibility.AccessibilityEventCompat;
import android.support.v4.view.accessibility.AccessibilityNodeInfoCompat;
import android.support.v4.view.accessibility.AccessibilityNodeProviderCompat;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.settings.SettingsValues;
import com.blackberry.inputmethod.core.utils.C0887g;
import com.blackberry.inputmethod.keyboard.Key;
import com.blackberry.inputmethod.keyboard.Keyboard;
import com.blackberry.inputmethod.keyboard.KeyboardView;
import java.util.List;

/* JADX INFO: renamed from: com.blackberry.inputmethod.a.h */
/* JADX INFO: loaded from: classes.dex */
final class KeyboardAccessibilityNodeProvider<KV extends KeyboardView> extends AccessibilityNodeProviderCompat {

    /* JADX INFO: renamed from: a */
    private static final String TAG = "h";

    /* JADX INFO: renamed from: h */
    private final KV f3066h;

    /* JADX INFO: renamed from: i */
    private final KeyboardAccessibilityDelegate<KV> mDelegate;

    /* JADX INFO: renamed from: j */
    private Keyboard mKeyboard;

    /* JADX INFO: renamed from: d */
    private final Rect mTempBoundsInScreen = new Rect();

    /* JADX INFO: renamed from: e */
    private final int[] mParentLocation = C0887g.m5687a();

    /* JADX INFO: renamed from: f */
    private int mAccessibilityFocusedView = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: g */
    private int mHoveringNodeId = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: b */
    private final KeyCodeDescriptionMapper mKeyCodeDescriptionMapper = KeyCodeDescriptionMapper.getInstance();

    /* JADX INFO: renamed from: c */
    private final AccessibilityUtils mAccessibilityUtils = AccessibilityUtils.getInstance();

    public KeyboardAccessibilityNodeProvider(KV kv, KeyboardAccessibilityDelegate<KV> keyboardAccessibilityDelegate) {
        this.f3066h = kv;
        this.mDelegate = keyboardAccessibilityDelegate;
        setKeyboard(kv.getKeyboard());
    }

    /* JADX INFO: renamed from: a */
    public void setKeyboard(Keyboard keyboard) {
        this.mKeyboard = keyboard;
    }

    /* JADX INFO: renamed from: c */
    private Key getKeyOf(int i) {
        Keyboard keyboard = this.mKeyboard;
        if (keyboard == null) {
            return null;
        }
        List<Key> sortedKeys = keyboard.getSortedKeys();
        if (i < 0 || i >= sortedKeys.size()) {
            return null;
        }
        return sortedKeys.get(i);
    }

    /* JADX INFO: renamed from: c */
    private int getVirtualViewIdOf(Key key) {
        Keyboard keyboard = this.mKeyboard;
        if (keyboard == null) {
            return -1;
        }
        List<Key> sortedKeys = keyboard.getSortedKeys();
        int size = sortedKeys.size();
        for (int i = 0; i < size; i++) {
            if (sortedKeys.get(i) == key) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public AccessibilityEvent createAccessibilityEvent(Key key, int i) {
        int virtualViewIdOf = getVirtualViewIdOf(key);
        String keyDescription = getKeyDescription(key);
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i);
        accessibilityEventObtain.setPackageName(this.f3066h.getContext().getPackageName());
        accessibilityEventObtain.setClassName(key.getClass().getName());
        accessibilityEventObtain.setContentDescription(keyDescription);
        accessibilityEventObtain.setEnabled(true);
        AccessibilityEventCompat.asRecord(accessibilityEventObtain).setSource(this.f3066h, virtualViewIdOf);
        return accessibilityEventObtain;
    }

    /* JADX INFO: renamed from: a */
    public void m3801a(Key key) {
        int virtualViewIdOf = getVirtualViewIdOf(key);
        if (virtualViewIdOf == -1) {
            return;
        }
        this.mHoveringNodeId = virtualViewIdOf;
        sendAccessibilityEventForKey(key, 2048);
        sendAccessibilityEventForKey(key, 128);
    }

    /* JADX INFO: renamed from: b */
    public void m3803b(Key key) {
        this.mHoveringNodeId = Integer.MAX_VALUE;
        sendAccessibilityEventForKey(key, 2048);
        sendAccessibilityEventForKey(key, 256);
    }

    @Override // android.support.v4.view.accessibility.AccessibilityNodeProviderCompat
    /* JADX INFO: renamed from: a */
    public AccessibilityNodeInfoCompat createAccessibilityNodeInfo(int i) {
        if (i == Integer.MAX_VALUE) {
            return null;
        }
        if (i == -1) {
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompatObtain = AccessibilityNodeInfoCompat.obtain((View) this.f3066h);
            ViewCompat.onInitializeAccessibilityNodeInfo(this.f3066h, accessibilityNodeInfoCompatObtain);
            updateParentLocation();
            List<Key> sortedKeys = this.mKeyboard.getSortedKeys();
            int size = sortedKeys.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (!sortedKeys.get(i2).m6250n()) {
                    accessibilityNodeInfoCompatObtain.addChild(this.f3066h, i2);
                }
            }
            return accessibilityNodeInfoCompatObtain;
        }
        Key keyOf = getKeyOf(i);
        if (keyOf == null) {
            Log.e(TAG, "Invalid virtual view ID: " + i);
            return null;
        }
        String keyDescription = getKeyDescription(keyOf);
        Log.d(TAG, "key=" + keyOf.m6239e() + " desc=" + keyDescription);
        Rect hitBox = keyOf.getHitBox();
        this.mTempBoundsInScreen.set(hitBox);
        this.mTempBoundsInScreen.offset(C0887g.m5682a(this.mParentLocation), C0887g.m5690b(this.mParentLocation));
        Rect rect = this.mTempBoundsInScreen;
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatObtain2 = AccessibilityNodeInfoCompat.obtain();
        accessibilityNodeInfoCompatObtain2.setText(keyOf.m6239e());
        accessibilityNodeInfoCompatObtain2.setPackageName((CharSequence) this.f3066h.getContext().getPackageName());
        accessibilityNodeInfoCompatObtain2.setClassName((CharSequence) keyOf.getClass().getName());
        accessibilityNodeInfoCompatObtain2.setContentDescription(keyDescription);
        accessibilityNodeInfoCompatObtain2.setBoundsInParent(hitBox);
        accessibilityNodeInfoCompatObtain2.setBoundsInScreen(rect);
        accessibilityNodeInfoCompatObtain2.setParent((View) this.f3066h);
        accessibilityNodeInfoCompatObtain2.setSource(this.f3066h, i);
        accessibilityNodeInfoCompatObtain2.setEnabled(keyOf.m6222ah());
        accessibilityNodeInfoCompatObtain2.setVisibleToUser(true);
        accessibilityNodeInfoCompatObtain2.setClickable(true);
        if (this.f3066h.m6284d() && keyOf.m6244h() != null) {
            ((AccessibilityNodeInfo) accessibilityNodeInfoCompatObtain2.getInfo()).getExtras().putString("bbry.inputmethod.MappedKey", keyOf.m6244h());
        }
        if (i != this.mHoveringNodeId) {
            accessibilityNodeInfoCompatObtain2.addAction(16);
            if (keyOf.m6260x()) {
                accessibilityNodeInfoCompatObtain2.addAction(32);
            }
        }
        if (this.mAccessibilityFocusedView == i) {
            accessibilityNodeInfoCompatObtain2.addAction(128);
        } else {
            accessibilityNodeInfoCompatObtain2.addAction(64);
        }
        return accessibilityNodeInfoCompatObtain2;
    }

    @Override // android.support.v4.view.accessibility.AccessibilityNodeProviderCompat
    /* JADX INFO: renamed from: a */
    public boolean performAction(int i, int i2, Bundle bundle) {
        Key keyOf = getKeyOf(i);
        if (keyOf == null) {
            return false;
        }
        return performActionForKey(keyOf, i2);
    }

    /* JADX INFO: renamed from: b */
    boolean performActionForKey(Key key, int i) {
        if (i == 16) {
            sendAccessibilityEventForKey(key, 1);
            this.mDelegate.mo3786e(key);
            return true;
        }
        if (i == 32) {
            sendAccessibilityEventForKey(key, 2);
            this.mDelegate.performLongClickOn(key);
            return true;
        }
        if (i == 64) {
            this.mAccessibilityFocusedView = getVirtualViewIdOf(key);
            sendAccessibilityEventForKey(key, 32768);
            return true;
        }
        if (i != 128) {
            return false;
        }
        this.mAccessibilityFocusedView = Integer.MAX_VALUE;
        sendAccessibilityEventForKey(key, 65536);
        return true;
    }

    /* JADX INFO: renamed from: c */
    void sendAccessibilityEventForKey(Key key, int i) {
        this.mAccessibilityUtils.requestSendAccessibilityEvent(createAccessibilityEvent(key, i));
    }

    /* JADX INFO: renamed from: d */
    private String getKeyDescription(Key key) {
        boolean zShouldObscureInput = this.mAccessibilityUtils.shouldObscureInput(this.mKeyboard.mId.mEditorInfo);
        SettingsValues current = Settings.getInstance().getCurrent();
        String descriptionForKey = this.mKeyCodeDescriptionMapper.getDescriptionForKey(this.f3066h.getContext(), this.mKeyboard, key, zShouldObscureInput);
        return current.m5172a(key.m6232c()) ? this.mAccessibilityUtils.getAutoCorrectionDescription(descriptionForKey, zShouldObscureInput) : descriptionForKey;
    }

    /* JADX INFO: renamed from: b */
    private void updateParentLocation() {
        this.f3066h.getLocationOnScreen(this.mParentLocation);
    }
}
