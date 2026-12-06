package com.blackberry.inputmethod.voice;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.speech.RecognitionListener;
import android.speech.SpeechRecognizer;
import com.blackberry.inputmethod.core.SubtypeSwitcher;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.settings.SettingsValues;
import com.blackberry.inputmethod.core.utils.C0861ab;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.blackberry.inputmethod.voice.a */
/* JADX INFO: loaded from: classes.dex */
public class C1121a {

    /* JADX INFO: renamed from: a */
    private static final String f6668a = "a";

    /* JADX INFO: renamed from: b */
    private SpeechRecognizer f6669b;

    /* JADX INFO: renamed from: c */
    private c f6670c;

    /* JADX INFO: renamed from: d */
    private VoiceInput f6671d;

    /* JADX INFO: renamed from: e */
    private a f6672e;

    /* JADX INFO: renamed from: f */
    private final Handler f6673f;

    /* JADX INFO: renamed from: g */
    private final Runnable f6674g;

    /* JADX INFO: renamed from: h */
    private boolean f6675h;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.voice.a$a */
    public enum a {
        SEARCH,
        DICTATION,
        COMMAND,
        NONE
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.voice.a$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo7929a(a aVar, int i);

        /* JADX INFO: renamed from: a */
        void mo7930a(String str);

        /* JADX INFO: renamed from: b */
        void mo7931b(String str);

        /* JADX INFO: renamed from: c */
        void mo7932c(String str);

        /* JADX INFO: renamed from: d */
        void mo7933d();

        /* JADX INFO: renamed from: e */
        void mo7934e();
    }

    public C1121a(Context context, VoiceInput voiceInput) {
        this.f6669b = SpeechRecognizer.createSpeechRecognizer(context);
        this.f6669b.setRecognitionListener(new b());
        this.f6670c = voiceInput;
        this.f6671d = voiceInput;
        this.f6672e = a.NONE;
        this.f6673f = new Handler();
        this.f6674g = new Runnable() { // from class: com.blackberry.inputmethod.voice.a.1
            @Override // java.lang.Runnable
            public void run() {
                if (!C1121a.this.f6675h || C1121a.this.f6672e == a.NONE) {
                    return;
                }
                C1121a.this.m7926b();
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public void m7924a() {
        C0861ab.m5530b(f6668a, "Dictation button pressed");
        SettingsValues current = Settings.getInstance().getCurrent();
        Intent intent = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        if (current.f4136bs) {
            String locale = SubtypeSwitcher.getInstance().m4261j().getLocale();
            intent.putExtra("android.speech.extra.LANGUAGE", locale);
            intent.putExtra("android.speech.extra.LANGUAGE_PREFERENCE", locale);
        } else {
            intent.putExtra("android.speech.extra.LANGUAGE", current.mAccount);
            intent.putExtra("android.speech.extra.LANGUAGE_PREFERENCE", current.mAccount);
        }
        if (Build.VERSION.SDK_INT >= 23) {
            intent.putExtra("android.speech.extra.PREFER_OFFLINE", current.f4137bt);
        }
        intent.putExtra("android.speech.extra.PARTIAL_RESULTS", true);
        intent.putExtra("calling_package", "com.blackberry.keyboard");
        m7914a(a.DICTATION, intent);
    }

    /* JADX INFO: renamed from: b */
    public void m7926b() {
        C0861ab.m5530b(f6668a, "Stopped listening to mode " + this.f6672e);
        this.f6669b.stopListening();
        this.f6669b.cancel();
        this.f6672e = a.NONE;
        m7925a(3);
    }

    /* JADX INFO: renamed from: c */
    public void m7927c() {
        SpeechRecognizer speechRecognizer = this.f6669b;
        if (speechRecognizer != null) {
            speechRecognizer.destroy();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m7914a(a aVar, Intent intent) {
        this.f6672e = aVar;
        this.f6675h = false;
        m7925a(1);
        this.f6669b.startListening(intent);
        this.f6673f.removeCallbacks(this.f6674g);
        this.f6673f.postDelayed(this.f6674g, 6000L);
    }

    /* JADX INFO: renamed from: d */
    public a m7928d() {
        return this.f6672e;
    }

    /* JADX INFO: renamed from: a */
    public void m7925a(int i) {
        this.f6670c.mo7929a(this.f6672e, i);
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.voice.a$b */
    protected class b implements RecognitionListener {
        @Override // android.speech.RecognitionListener
        public void onBufferReceived(byte[] bArr) {
        }

        protected b() {
        }

        @Override // android.speech.RecognitionListener
        public void onBeginningOfSpeech() {
            C0861ab.m5532c(C1121a.f6668a, "onBeginningOfSpeech");
            C1121a.this.f6673f.removeCallbacks(C1121a.this.f6674g);
        }

        @Override // android.speech.RecognitionListener
        public void onEndOfSpeech() {
            C0861ab.m5530b(C1121a.f6668a, "onEndOfSpeech, ended mode = " + C1121a.this.f6672e);
            C1121a.this.f6675h = false;
            C1121a.this.m7925a(3);
        }

        @Override // android.speech.RecognitionListener
        public void onError(int i) {
            C0861ab.m5530b(C1121a.f6668a, "error = " + i);
            C1121a.this.f6672e = a.NONE;
            C1121a.this.f6675h = false;
            if (i != 5) {
                C1121a.this.m7925a(3);
            }
            switch (i) {
                case 4:
                    C1121a.this.f6670c.mo7934e();
                    break;
                case 5:
                    if (C1121a.this.f6671d.m7945n()) {
                        C1121a.this.f6672e = a.DICTATION;
                    }
                    break;
                case 6:
                    C1121a.this.f6669b.cancel();
                    break;
                case 8:
                    C1121a.this.f6669b.cancel();
                    break;
                case 9:
                    if (C1121a.this.f6671d.m7945n()) {
                        C1121a.this.f6670c.mo7933d();
                    }
                    break;
            }
        }

        @Override // android.speech.RecognitionListener
        public void onEvent(int i, Bundle bundle) {
            C0861ab.m5530b(C1121a.f6668a, "onEvent");
            C0861ab.m5530b(C1121a.f6668a, "Event type: " + i + "bundle: " + bundle.toString());
        }

        @Override // android.speech.RecognitionListener
        public void onPartialResults(Bundle bundle) {
            C0861ab.m5530b(C1121a.f6668a, "onPartialResults");
        }

        @Override // android.speech.RecognitionListener
        public void onReadyForSpeech(Bundle bundle) {
            C0861ab.m5530b(C1121a.f6668a, "onReadyForSpeech");
            C1121a.this.f6675h = true;
            C1121a.this.m7925a(2);
        }

        @Override // android.speech.RecognitionListener
        public void onResults(Bundle bundle) {
            C0861ab.m5530b(C1121a.f6668a, "onResults");
            ArrayList<String> stringArrayList = bundle.getStringArrayList("results_recognition");
            C0861ab.m5530b(C1121a.f6668a, stringArrayList != null ? stringArrayList.toString() : "Result matches were null");
            if (stringArrayList != null && stringArrayList.size() > 0) {
                String str = stringArrayList.get(0);
                if (C1121a.this.f6672e == a.SEARCH) {
                    C1121a.this.f6670c.mo7931b(str);
                } else if (C1121a.this.f6672e == a.COMMAND) {
                    C1121a.this.f6670c.mo7932c(str);
                } else if (C1121a.this.f6672e == a.DICTATION) {
                    C1121a.this.f6670c.mo7930a(str);
                }
            }
            C1121a.this.f6675h = false;
            C1121a.this.f6672e = a.NONE;
            C1121a.this.m7925a(3);
        }

        @Override // android.speech.RecognitionListener
        public void onRmsChanged(float f) {
            C0861ab.m5530b(C1121a.f6668a, "onRmsChanged:" + f);
        }
    }
}
