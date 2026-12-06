package com.blackberry.inputmethod.accessibility;

import android.app.ActivityManager;
import android.content.Context;
import android.media.AudioManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.inputmethod.EditorInfo;
import com.blackberry.inputmethod.compat.SettingsSecureCompatUtils;
import com.blackberry.inputmethod.core.SuggestedWords;
import com.blackberry.inputmethod.core.utils.C0902v;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.a.d */
/* JADX INFO: loaded from: classes.dex */
public final class AccessibilityUtils {

    /* JADX INFO: renamed from: a */
    private static final String TAG = "d";

    /* JADX INFO: renamed from: b */
    private static final String CLASS = AccessibilityUtils.class.getClass().getName();

    /* JADX INFO: renamed from: c */
    private static final String PACKAGE = AccessibilityUtils.class.getClass().getPackage().getName();

    /* JADX INFO: renamed from: d */
    private static final AccessibilityUtils sInstance = new AccessibilityUtils();

    /* JADX INFO: renamed from: e */
    private Context mContext;

    /* JADX INFO: renamed from: f */
    private AccessibilityManager mAccessibilityManager;

    /* JADX INFO: renamed from: g */
    private AudioManager mAudioManager;

    /* JADX INFO: renamed from: h */
    private String mAutoCorrectionWord;

    /* JADX INFO: renamed from: i */
    private String mTypedWord;

    /* JADX INFO: renamed from: a */
    public static void init(Context context) {
        sInstance.initInternal(context);
    }

    /* JADX INFO: renamed from: a */
    public static AccessibilityUtils getInstance() {
        return sInstance;
    }

    private AccessibilityUtils() {
    }

    /* JADX INFO: renamed from: b */
    private void initInternal(Context context) {
        this.mContext = context;
        this.mAccessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
        this.mAudioManager = (AudioManager) context.getSystemService("audio");
    }

    /* JADX INFO: renamed from: b */
    public boolean m3755b() {
        return this.mAccessibilityManager.isEnabled();
    }

    /* JADX INFO: renamed from: c */
    public boolean m3756c() {
        return m3755b() && this.mAccessibilityManager.isTouchExplorationEnabled();
    }

    /* JADX INFO: renamed from: a */
    public boolean shouldObscureInput(EditorInfo editorInfo) {
        if (editorInfo == null) {
            return false;
        }
        if (SettingsSecureCompatUtils.f3178a != null) {
            if (Settings.Secure.getInt(this.mContext.getContentResolver(), SettingsSecureCompatUtils.f3178a, 0) != 0) {
                return false;
            }
        }
        if (this.mAudioManager.isWiredHeadsetOn() || this.mAudioManager.isBluetoothA2dpOn() || ActivityManager.isUserAMonkey()) {
            return false;
        }
        return C0902v.m5772e(editorInfo.inputType);
    }

    /* JADX INFO: renamed from: a */
    public void setAutoCorrection(SuggestedWords suggestedWords, String str) {
        if (suggestedWords.mWillAutoCorrect) {
            this.mAutoCorrectionWord = suggestedWords.mo4284a(1);
            this.mTypedWord = str;
        } else {
            this.mAutoCorrectionWord = null;
            this.mTypedWord = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public String getAutoCorrectionDescription(String str, boolean z) {
        if (TextUtils.isEmpty(this.mAutoCorrectionWord) || TextUtils.equals(this.mAutoCorrectionWord, this.mTypedWord)) {
            return str;
        }
        return z ? this.mContext.getString(R.string.spoken_auto_correct_obscured, str) : this.mContext.getString(R.string.spoken_auto_correct, str, this.mTypedWord, this.mAutoCorrectionWord);
    }

    /* JADX INFO: renamed from: a */
    public void announceForAccessibility(View view, CharSequence charSequence) {
        if (!this.mAccessibilityManager.isEnabled()) {
            Log.e(TAG, "Attempted to speak when accessibility was disabled!");
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        accessibilityEventObtain.setPackageName(PACKAGE);
        accessibilityEventObtain.setClassName(CLASS);
        accessibilityEventObtain.setEventTime(SystemClock.uptimeMillis());
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.getText().add(charSequence);
        accessibilityEventObtain.setEventType(16384);
        ViewParent parent = view.getParent();
        if (parent == null || !(parent instanceof ViewGroup)) {
            Log.e(TAG, "Failed to obtain ViewParent in announceForAccessibility");
        } else {
            parent.requestSendAccessibilityEvent(view, accessibilityEventObtain);
        }
    }

    /* JADX INFO: renamed from: a */
    public void onStartInputViewInternal(View view, EditorInfo editorInfo, boolean z) {
        if (shouldObscureInput(editorInfo)) {
            announceForAccessibility(view, this.mContext.getText(R.string.spoken_use_headphones));
        }
    }

    /* JADX INFO: renamed from: a */
    public void requestSendAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (this.mAccessibilityManager.isEnabled()) {
            this.mAccessibilityManager.sendAccessibilityEvent(accessibilityEvent);
        }
    }
}
