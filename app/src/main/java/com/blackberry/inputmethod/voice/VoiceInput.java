package com.blackberry.inputmethod.voice;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.inputmethodservice.InputMethodService;
import android.support.v4.content.LocalBroadcastManager;
import android.view.View;
import com.blackberry.inputmethod.core.BlackBerryIME;
import com.blackberry.inputmethod.core.SubtypeSwitcher;
import com.blackberry.inputmethod.core.inputlogic.C0678e;
import com.blackberry.inputmethod.core.permissions.C0719a;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.settings.SettingsActivity;
import com.blackberry.inputmethod.core.settings.VoiceInputSettingsFragment;
import com.blackberry.inputmethod.core.utils.C0861ab;
import com.blackberry.inputmethod.core.utils.SubtypeLocaleUtils;
import com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j;
import com.blackberry.inputmethod.keyboard.inputboard.VoiceInputView;
import com.blackberry.inputmethod.p062h.C0933a;
import com.blackberry.inputmethod.p062h.C0940h;
import com.blackberry.keyboard.R;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.blackberry.inputmethod.voice.b */
/* JADX INFO: loaded from: classes.dex */
public class VoiceInput implements VoiceInputView.InterfaceC1002a, InterfaceC1012j, C1121a.c {

    /* JADX INFO: renamed from: a */
    public static final ComponentName f6683a = new ComponentName("com.google.android.googlequicksearchbox", "com.google.android.voicesearch.greco3.languagepack.InstallActivity");

    /* JADX INFO: renamed from: b */
    public static final ComponentName f6684b = new ComponentName("com.google.android.googlequicksearchbox", "com.google.android.apps.gsa.velvet.ui.settings.VoiceSearchPreferences");

    /* JADX INFO: renamed from: c */
    private static final List<String> f6685c = Arrays.asList("delete", "scratch that");

    /* JADX INFO: renamed from: d */
    private VoiceInputView mVoiceInputView;

    /* JADX INFO: renamed from: e */
    private C1121a f6687e;

    /* JADX INFO: renamed from: f */
    private BlackBerryIME f6688f;

    /* JADX INFO: renamed from: g */
    private a f6689g;

    /* JADX INFO: renamed from: h */
    private final C0940h f6690h;

    /* JADX INFO: renamed from: i */
    private Context f6691i;

    /* JADX INFO: renamed from: j */
    private BroadcastReceiver f6692j = null;

    /* JADX INFO: renamed from: k */
    private boolean f6693k;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.voice.b$a */
    public interface a {
        /* JADX INFO: renamed from: l */
        void mo4789l();

        /* JADX INFO: renamed from: m */
        void mo4790m();
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    public int getKeyCode() {
        return -27;
    }

    public VoiceInput(BlackBerryIME blackBerryIME, a aVar) {
        this.f6688f = blackBerryIME;
        this.f6689g = aVar;
        this.f6690h = this.f6688f.m4031J();
        this.f6691i = this.f6688f.getApplicationContext();
        this.f6687e = new C1121a(this.f6691i, this);
    }

    /* JADX INFO: renamed from: a */
    public void m7941a(View view) {
        this.mVoiceInputView = (VoiceInputView) view.findViewById(R.id.voice_input_view);
        this.mVoiceInputView.setListener(this);
    }

    /* JADX INFO: renamed from: g */
    public void m7942g() {
        if (!m7944m() || this.mVoiceInputView.m6935b()) {
            return;
        }
        this.f6693k = true;
        this.f6689g.mo4789l();
        this.mVoiceInputView.m6936c();
        this.f6693k = false;
        mo6937a();
        this.f6690h.m6167b().m6111a(C0933a.a.INPUT_BOARD_VOICE_MODE_INVOKED_COUNT);
    }

    /* JADX INFO: renamed from: j */
    public void m7943j() {
        if (m7944m() && this.mVoiceInputView.m6935b()) {
            C0861ab.m5530b("VoiceInput", "Hiding voice input view");
            this.mVoiceInputView.m6933a();
            this.f6687e.m7926b();
            this.f6689g.mo4790m();
            this.f6690h.m6167b().m6111a(C0933a.a.INPUT_BOARD_VOICE_MODE_HIDDEN_COUNT);
        }
    }

    /* JADX INFO: renamed from: m */
    public boolean m7944m() {
        return this.mVoiceInputView != null;
    }

    /* JADX INFO: renamed from: n */
    public boolean m7945n() {
        return m7944m() && (this.f6693k || this.mVoiceInputView.m6935b());
    }

    /* JADX INFO: renamed from: o */
    public void m7946o() {
        if (m7944m()) {
            this.mVoiceInputView.setOnClickListener(null);
            this.mVoiceInputView = null;
        }
        this.f6687e.m7927c();
        this.f6689g = null;
        this.f6688f = null;
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.VoiceInputView.InterfaceC1002a
    /* JADX INFO: renamed from: b */
    public void mo6938b() {
        BlackBerryIME blackBerryIME = this.f6688f;
        if (blackBerryIME != null) {
            blackBerryIME.m4040S();
        }
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.VoiceInputView.InterfaceC1002a
    /* JADX INFO: renamed from: c */
    public void mo6939c() {
        Intent intent = new Intent(this.f6691i, (Class<?>) SettingsActivity.class);
        intent.putExtra("fragment", VoiceInputSettingsFragment.class.getName());
        intent.setFlags(268435456);
        this.f6691i.startActivity(intent);
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.VoiceInputView.InterfaceC1002a
    /* JADX INFO: renamed from: a */
    public void mo6937a() {
        if (m7937a(this.f6687e.m7928d())) {
            return;
        }
        this.f6687e.m7924a();
        this.f6690h.m6167b().m6111a(C0933a.a.INPUT_BOARD_VOICE_DICTATION_BUTTON_PRESSED_COUNT);
    }

    /* JADX INFO: renamed from: a */
    private boolean m7937a(C1121a.a aVar) {
        if (aVar == C1121a.a.NONE) {
            return false;
        }
        this.f6687e.m7926b();
        return true;
    }

    @Override // com.blackberry.inputmethod.voice.C1121a.c
    /* JADX INFO: renamed from: c */
    public void mo7932c(String str) {
        if (f6685c.contains(str)) {
            mo6938b();
        }
    }

    @Override // com.blackberry.inputmethod.voice.C1121a.c
    /* JADX INFO: renamed from: a */
    public void mo7930a(String str) {
        BlackBerryIME blackBerryIME = this.f6688f;
        if (blackBerryIME == null) {
            return;
        }
        String strM4483c = blackBerryIME.m4105at().m4483c(str);
        this.f6688f.f3244b.m4165a(str + strM4483c);
    }

    @Override // com.blackberry.inputmethod.voice.C1121a.c
    /* JADX INFO: renamed from: a */
    public void mo7929a(C1121a.a aVar, int i) {
        this.mVoiceInputView.m6934a(aVar, i);
    }

    @Override // com.blackberry.inputmethod.voice.C1121a.c
    /* JADX INFO: renamed from: b */
    public void mo7931b(String str) {
        Intent intent = new Intent("android.intent.action.WEB_SEARCH");
        intent.setFlags(268435456);
        intent.putExtra("query", str);
        this.f6691i.startActivity(intent);
    }

    @Override // com.blackberry.inputmethod.voice.C1121a.c
    /* JADX INFO: renamed from: d */
    public void mo7933d() {
        new C0719a(this.f6691i, new C0719a.b() { // from class: com.blackberry.inputmethod.voice.b.1
            @Override // com.blackberry.inputmethod.core.permissions.C0719a.b
            /* JADX INFO: renamed from: a */
            public void mo3865a(String str, C0719a.c cVar) {
                boolean z = cVar == C0719a.c.PERMISSION_GRANTED;
                if (VoiceInput.this.f6688f != null) {
                    VoiceInput.this.f6688f.m4129g();
                }
                if (z && VoiceInput.this.f6687e.m7928d() == C1121a.a.NONE) {
                    VoiceInput.this.m7942g();
                }
            }
        }).m4819a("android.permission.RECORD_AUDIO", this.f6691i.getString(R.string.voice_input_permission_rationale));
    }

    @Override // com.blackberry.inputmethod.voice.C1121a.c
    /* JADX INFO: renamed from: e */
    public void mo7934e() {
        if (this.f6692j != null) {
            return;
        }
        this.f6692j = new BroadcastReceiver() { // from class: com.blackberry.inputmethod.voice.b.2
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if (intent.getAction().equals("language.mode.not.available.offline.dialog.result")) {
                    Intent intent2 = new Intent("android.intent.action.MAIN");
                    intent2.setComponent(VoiceInput.f6683a);
                    intent2.setFlags(268435456);
                    VoiceInput.this.f6691i.startActivity(intent2);
                    try {
                        VoiceInput.this.f6691i.unregisterReceiver(VoiceInput.this.f6692j);
                        VoiceInput.this.f6692j = null;
                    } catch (IllegalArgumentException e) {
                        C0861ab.m5531b("VoiceInput", e, "languageModelNotAvailableOffline dialog");
                    }
                }
            }
        };
        LocalBroadcastManager.getInstance(this.f6691i).registerReceiver(this.f6692j, new IntentFilter("language.mode.not.available.offline.dialog.result"));
        String str = String.format(this.f6691i.getString(R.string.voice_input_lang_pack_available_offline_mode), SubtypeLocaleUtils.m5620b(SubtypeSwitcher.getInstance().getCurrentSubtypeLocale().toString()));
        Intent intent = new Intent();
        intent.setClass(this.f6691i, VoiceInputDialog.class);
        intent.addFlags(813694976);
        intent.putExtra("explanation_text", str);
        intent.putExtra("result_receiver", "language.mode.not.available.offline.dialog.result");
        this.f6691i.startActivity(intent);
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    /* JADX INFO: renamed from: h */
    public void mo6436h() {
        m7943j();
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    /* JADX INFO: renamed from: i */
    public void mo6437i() {
        if (this.f6688f == null) {
            return;
        }
        C0861ab.m5530b("VoiceInput", "Showing voice input view");
        if (Settings.getInstance().getCurrent().f4052O) {
            m7942g();
        } else {
            C0678e.m4539a().m4546a((InputMethodService) this.f6688f);
        }
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    /* JADX INFO: renamed from: k */
    public boolean mo6439k() {
        return m7945n();
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    /* JADX INFO: renamed from: l */
    public boolean mo6440l() {
        return C0678e.m4542b();
    }

    @Override // com.blackberry.inputmethod.keyboard.inputboard.InterfaceC1012j
    /* JADX INFO: renamed from: f */
    public void mo6434f() {
        if (m7945n()) {
            this.mVoiceInputView.requestLayout();
        }
    }
}
