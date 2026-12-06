package com.blackberry.inputmethod.keyboard.inputboard;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import com.blackberry.inputmethod.core.utils.ResourceUtils;
import com.blackberry.inputmethod.keyboard.Keyboard;
import com.blackberry.inputmethod.keyboard.KeyboardSwitcher;
import com.blackberry.inputmethod.voice.C1121a;
import com.blackberry.keyboard.R;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class VoiceInputView extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    private ImageButton mVoiceInputBtn;

    /* JADX INFO: renamed from: b */
    private ImageButton mVoiceInputDeleteBtn;

    /* JADX INFO: renamed from: c */
    private ImageButton mVoiceInputSettingsBtn;

    /* JADX INFO: renamed from: d */
    private InterfaceC1002a mListener;

    /* JADX INFO: renamed from: e */
    private Map<C1121a.a, ImageButton> f5688e;

    /* JADX INFO: renamed from: f */
    private Map<ImageButton, Integer> f5689f;

    /* JADX INFO: renamed from: g */
    private Map<ImageButton, Integer> f5690g;

    /* JADX INFO: renamed from: h */
    private Handler f5691h;

    /* JADX INFO: renamed from: i */
    private boolean f5692i;

    /* JADX INFO: renamed from: j */
    private final KeyboardSwitcher f5693j;

    /* JADX INFO: renamed from: k */
    private final int f5694k;

    /* JADX INFO: renamed from: l */
    private final Context f5695l;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.inputboard.VoiceInputView$a */
    public interface InterfaceC1002a {
        /* JADX INFO: renamed from: a */
        void mo6937a();

        /* JADX INFO: renamed from: b */
        void mo6938b();

        /* JADX INFO: renamed from: c */
        void mo6939c();
    }

    public VoiceInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5691h = new Handler();
        m6933a();
        this.f5693j = KeyboardSwitcher.getInstance();
        this.f5695l = getContext();
        this.f5694k = ResourceUtils.m5595c(this.f5695l.getResources());
    }

    /* JADX INFO: renamed from: a */
    public void m6933a() {
        setVisibility(8);
    }

    /* JADX INFO: renamed from: b */
    public boolean m6935b() {
        return getVisibility() == 0;
    }

    /* JADX INFO: renamed from: c */
    public void m6936c() {
        setVisibility(0);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mVoiceInputBtn = (ImageButton) findViewById(R.id.voice_input_btn);
        this.mVoiceInputBtn.setOnClickListener(new View.OnClickListener() { // from class: com.blackberry.inputmethod.keyboard.inputboard.VoiceInputView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (VoiceInputView.this.f5692i) {
                    return;
                }
                VoiceInputView.this.mListener.mo6937a();
                VoiceInputView.this.m6931d();
            }
        });
        this.mVoiceInputDeleteBtn = (ImageButton) findViewById(R.id.voice_input_delete_btn);
        this.mVoiceInputDeleteBtn.setOnClickListener(new View.OnClickListener() { // from class: com.blackberry.inputmethod.keyboard.inputboard.VoiceInputView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VoiceInputView.this.mListener.mo6938b();
            }
        });
        this.mVoiceInputSettingsBtn = (ImageButton) findViewById(R.id.voice_input_settings_btn);
        this.mVoiceInputSettingsBtn.setOnClickListener(new View.OnClickListener() { // from class: com.blackberry.inputmethod.keyboard.inputboard.VoiceInputView.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VoiceInputView.this.mListener.mo6939c();
            }
        });
        m6932e();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        int iM5585a = ResourceUtils.m5585a(this.f5695l.getResources()) + getPaddingLeft() + getPaddingRight();
        Keyboard keyboardM6835m = this.f5693j.m6835m();
        if (keyboardM6835m != null && keyboardM6835m.f5308d != 0) {
            i3 = keyboardM6835m.f5308d;
        } else {
            i3 = this.f5694k;
        }
        setMeasuredDimension(iM5585a, i3 + getPaddingTop() + getPaddingBottom());
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m6931d() {
        this.f5692i = true;
        this.f5691h.postDelayed(new Runnable() { // from class: com.blackberry.inputmethod.keyboard.inputboard.VoiceInputView.4
            @Override // java.lang.Runnable
            public void run() {
                VoiceInputView.this.f5692i = false;
            }
        }, 350L);
    }

    public void setListener(InterfaceC1002a interfaceC1002a) {
        this.mListener = interfaceC1002a;
    }

    /* JADX INFO: renamed from: a */
    public void m6934a(C1121a.a aVar, int i) {
        if (aVar == C1121a.a.NONE) {
            m6923a((ImageButton) null);
            m6928b(null, false);
            setContentDescriptionMicOnOff(true);
        } else if ((i & 1) != 0) {
            ImageButton imageButton = this.f5688e.get(aVar);
            m6923a(imageButton);
            m6924a(imageButton, true);
            m6928b(imageButton, true);
            this.mVoiceInputBtn.setContentDescription(this.f5695l.getString(R.string.spoken_voice_input_microphone_on));
            setContentDescriptionMicOnOff(false);
        }
    }

    private void setContentDescriptionMicOnOff(boolean z) {
        if (z) {
            this.mVoiceInputBtn.setContentDescription(this.f5695l.getString(R.string.spoken_voice_input_microphone_on));
        } else {
            this.mVoiceInputBtn.setContentDescription(this.f5695l.getString(R.string.spoken_voice_input_microphone_off));
        }
    }

    /* JADX INFO: renamed from: a */
    private void m6924a(ImageButton imageButton, boolean z) {
        Integer num;
        if (imageButton != null) {
            if (z) {
                num = this.f5689f.get(imageButton);
            } else {
                num = this.f5690g.get(imageButton);
            }
            imageButton.setImageResource(num.intValue());
            imageButton.setBackgroundResource(R.drawable.ic_voice_input_btn_animation);
            AnimationDrawable animationDrawable = (AnimationDrawable) imageButton.getBackground();
            if (imageButton == this.mVoiceInputBtn && z) {
                animationDrawable.start();
            } else {
                animationDrawable.stop();
                imageButton.setBackgroundResource(R.drawable.ic_voice_input_btn_inactive_100dp);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m6923a(ImageButton imageButton) {
        for (ImageButton imageButton2 : this.f5688e.values()) {
            if (imageButton2 != imageButton) {
                m6924a(imageButton2, false);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m6928b(ImageButton imageButton, boolean z) {
        Iterator<ImageButton> it = this.f5688e.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ImageButton next = it.next();
            if (next != imageButton && next != null) {
                next.animate().alpha(z ? 0.3f : 1.0f).setDuration(100L);
            }
        }
        this.mVoiceInputDeleteBtn.animate().alpha(z ? 0.3f : 1.0f).setDuration(100L);
        this.mVoiceInputDeleteBtn.setEnabled(!z);
    }

    /* JADX INFO: renamed from: e */
    private void m6932e() {
        this.f5688e = new HashMap<C1121a.a, ImageButton>() { // from class: com.blackberry.inputmethod.keyboard.inputboard.VoiceInputView.5
            {
                put(C1121a.a.DICTATION, VoiceInputView.this.mVoiceInputBtn);
            }
        };
        this.f5689f = new HashMap<ImageButton, Integer>() { // from class: com.blackberry.inputmethod.keyboard.inputboard.VoiceInputView.6
            {
                put(VoiceInputView.this.mVoiceInputBtn, Integer.valueOf(R.drawable.ic_voice_input_btn_active_state1_100dp));
            }
        };
        this.f5690g = new HashMap<ImageButton, Integer>() { // from class: com.blackberry.inputmethod.keyboard.inputboard.VoiceInputView.7
            {
                put(VoiceInputView.this.mVoiceInputBtn, Integer.valueOf(R.drawable.ic_voice_input_btn_inactive_100dp));
            }
        };
    }
}
