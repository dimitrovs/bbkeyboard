package com.blackberry.inputmethod.core;

import android.content.Context;
import android.content.res.Resources;
import android.media.AudioManager;
import android.media.SoundPool;
import android.os.Vibrator;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import com.blackberry.inputmethod.core.settings.SettingsValues;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.a */
/* JADX INFO: loaded from: classes.dex */
public final class AudioAndHapticFeedbackManager {

    /* JADX INFO: renamed from: a */
    static final String f3344a = "a";

    /* JADX INFO: renamed from: i */
    private static final AudioAndHapticFeedbackManager sInstance = new AudioAndHapticFeedbackManager();

    /* JADX INFO: renamed from: c */
    private AudioManager mAudioManager;

    /* JADX INFO: renamed from: d */
    private Vibrator mVibrator;

    /* JADX INFO: renamed from: e */
    private SettingsValues mSettingsValues;

    /* JADX INFO: renamed from: h */
    private boolean mSoundOn;

    /* JADX INFO: renamed from: f */
    private SoundPool f3350f = null;

    /* JADX INFO: renamed from: g */
    private final SparseIntArray f3351g = new SparseIntArray();

    /* JADX INFO: renamed from: b */
    final int[] f3346b = {R.raw.input_delswipe, R.raw.input_enter, R.raw.input_keypress, R.raw.input_aux, R.raw.input_predswipe, R.raw.input_space, R.raw.input_symswipe, R.raw.input_modifier, R.raw.input_correction};

    /* JADX INFO: renamed from: a */
    public static AudioAndHapticFeedbackManager getInstance() {
        return sInstance;
    }

    private AudioAndHapticFeedbackManager() {
    }

    /* JADX INFO: renamed from: a */
    public static void init(Context context) {
        sInstance.m4228b(context);
    }

    /* JADX INFO: renamed from: b */
    private void m4228b(Context context) {
        this.mAudioManager = (AudioManager) context.getSystemService("audio");
        this.mVibrator = (Vibrator) context.getSystemService("vibrator");
        m4230d();
    }

    /* JADX INFO: renamed from: c */
    private void m4229c(Context context) {
        if (this.f3350f == null) {
            this.f3350f = new SoundPool(4, 1, 0);
        }
        for (int i = 0; i < this.f3346b.length; i++) {
            try {
                if (this.f3351g.get(this.f3346b[i]) == 0) {
                    this.f3351g.put(this.f3346b[i], this.f3350f.load(context, this.f3346b[i], 1));
                }
            } catch (Resources.NotFoundException e) {
                m4230d();
                Log.e(f3344a, "Keyboard sound files failed to load", e);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m4230d() {
        int i = 0;
        while (true) {
            int[] iArr = this.f3346b;
            if (i >= iArr.length) {
                break;
            }
            int i2 = this.f3351g.get(iArr[i]);
            if (i2 != 0) {
                this.f3350f.unload(i2);
            }
            i++;
        }
        this.f3351g.clear();
        SoundPool soundPool = this.f3350f;
        if (soundPool != null) {
            soundPool.release();
            this.f3350f = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void performHapticAndAudioFeedback(int i, View view) {
        performHapticFeedback(view);
        performAudioFeedback(i);
    }

    /* JADX INFO: renamed from: b */
    public boolean m4237b() {
        Vibrator vibrator = this.mVibrator;
        return vibrator != null && vibrator.hasVibrator();
    }

    /* JADX INFO: renamed from: a */
    public void vibrate(long j) {
        Vibrator vibrator = this.mVibrator;
        if (vibrator == null) {
            return;
        }
        vibrator.vibrate(j);
    }

    /* JADX INFO: renamed from: e */
    private boolean m4231e() {
        AudioManager audioManager;
        SettingsValues settingsValues = this.mSettingsValues;
        return settingsValues != null && settingsValues.f4148i && (audioManager = this.mAudioManager) != null && audioManager.getRingerMode() == 2;
    }

    /* JADX INFO: renamed from: a */
    public void performAudioFeedback(int i) {
        int i2;
        if (!this.mSoundOn || this.f3350f == null) {
            return;
        }
        if (i == -29 || i == -27 || i == -23) {
            i2 = 0;
        } else if (i == -15 || i == -3) {
            i2 = this.f3351g.get(R.raw.input_aux);
        } else if (i == -1) {
            i2 = this.f3351g.get(R.raw.input_modifier);
        } else if (i == 10) {
            i2 = this.f3351g.get(R.raw.input_enter);
        } else if (i != 32) {
            switch (i) {
                case -21:
                    i2 = 0;
                    break;
                case -20:
                    i2 = this.f3351g.get(R.raw.input_correction);
                    break;
                case -19:
                    i2 = this.f3351g.get(R.raw.input_symswipe);
                    break;
                case -18:
                    i2 = this.f3351g.get(R.raw.input_delswipe);
                    break;
                case -17:
                    i2 = this.f3351g.get(R.raw.input_predswipe);
                    break;
                default:
                    i2 = this.f3351g.get(R.raw.input_keypress);
                    break;
            }
        } else {
            i2 = this.f3351g.get(R.raw.input_space);
        }
        if (i2 != 0) {
            this.f3350f.play(i2, this.mSettingsValues.f4043F, this.mSettingsValues.f4043F, 1, 0, 1.0f);
        }
    }

    /* JADX INFO: renamed from: a */
    public void performHapticFeedback(View view) {
        if (this.mSettingsValues.f4147h) {
            if (this.mSettingsValues.f4042E >= 0) {
                vibrate(this.mSettingsValues.f4042E);
            } else if (view != null) {
                view.performHapticFeedback(3, 2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m4236a(SettingsValues settingsValues, Context context) {
        this.mSettingsValues = settingsValues;
        this.mSoundOn = m4231e();
        if (this.mSoundOn) {
            m4229c(context);
        } else {
            m4230d();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m4238c() {
        this.mSoundOn = m4231e();
    }
}
