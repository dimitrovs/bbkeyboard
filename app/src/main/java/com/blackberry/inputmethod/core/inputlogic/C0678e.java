package com.blackberry.inputmethod.core.inputlogic;

import android.app.KeyguardManager;
import android.content.Context;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import com.blackberry.inputmethod.core.SubtypeSwitcher;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.settings.SettingsValues;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.keyboard.Keyboard;
import com.blackberry.inputmethod.keyboard.KeyboardSwitcher;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.c.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0678e {

    /* JADX INFO: renamed from: b */
    private static final String f3519b = "e";

    /* JADX INFO: renamed from: d */
    private static final C0678e f3520d = new C0678e();

    /* JADX INFO: renamed from: a */
    public boolean f3521a = false;

    /* JADX INFO: renamed from: c */
    private Context f3522c;

    private C0678e() {
    }

    /* JADX INFO: renamed from: i */
    private Context m4545i() {
        return this.f3522c;
    }

    /* JADX INFO: renamed from: a */
    public static C0678e m4539a() {
        return f3520d;
    }

    /* JADX INFO: renamed from: a */
    public static void m4540a(Context context) {
        f3520d.m4541b(context);
    }

    /* JADX INFO: renamed from: b */
    private void m4541b(Context context) {
        this.f3522c = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m4542b() {
        if (!Settings.getInstance().getCurrent().f4041D.f3641j) {
            C0861ab.m5530b(f3519b, "Voice Input Method is blocked in this control");
            return false;
        }
        switch (SubtypeSwitcher.getInstance().m4258g()) {
            case DISABLED:
                C0861ab.m5530b(f3519b, "Voice Input Method is disabled");
                return false;
            case ENABLED:
                C0861ab.m5530b(f3519b, "Voice Input Method is not ready");
                return false;
            case READY:
                C0861ab.m5527a(f3519b, "Voice Input Method is available");
                return true;
            default:
                return true;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m4543c() {
        if (!Settings.getInstance().getCurrent().f4150k) {
            C0861ab.m5530b(f3519b, "Voice Input Key is disabled in Settings");
            return false;
        }
        if (!m4542b()) {
            return false;
        }
        C0861ab.m5527a(f3519b, "Voice Input Key is enabled");
        return true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m4546a(InputMethodService inputMethodService) {
        if (!m4542b()) {
            return false;
        }
        SubtypeSwitcher.getInstance().switchToShortcutIME(inputMethodService);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public boolean m4547b(InputMethodService inputMethodService) {
        C0861ab.m5532c(f3519b, "Invoke rapid input IME");
        SubtypeSwitcher.getInstance().m4253b(inputMethodService);
        return true;
    }

    /* JADX INFO: renamed from: d */
    public boolean m4548d() {
        return C0676c.m4524a(this.f3522c);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m4544e() {
        KeyguardManager keyguardManager = (KeyguardManager) m4539a().m4545i().getSystemService("keyguard");
        return (Build.VERSION.SDK_INT >= 22 && keyguardManager.isDeviceLocked()) || keyguardManager.inKeyguardRestrictedInputMode();
    }

    /* JADX INFO: renamed from: f */
    public boolean m4549f() {
        return !m4544e();
    }

    /* JADX INFO: renamed from: g */
    public boolean m4550g() {
        Keyboard keyboardM6834l = KeyboardSwitcher.getInstance().m6834l();
        int i = keyboardM6834l != null ? keyboardM6834l.mId.mMode : 0;
        return i == 0 || i == 3;
    }

    /* JADX INFO: renamed from: h */
    public boolean m4551h() {
        SettingsValues current = Settings.getInstance().getCurrent();
        return !current.f4041D.f3634c && current.mDisplayOrientation == 1;
    }
}
