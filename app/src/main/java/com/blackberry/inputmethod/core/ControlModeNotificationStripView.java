package com.blackberry.inputmethod.core;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.blackberry.keyboard.R;

/* JADX INFO: loaded from: classes.dex */
public final class ControlModeNotificationStripView extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    private InterfaceC0652a mListener;

    /* JADX INFO: renamed from: b */
    private View mControlModeNotificationStrip;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.ControlModeNotificationStripView$a */
    public interface InterfaceC0652a {
        /* JADX INFO: renamed from: aB */
        void mo4074aB();
    }

    public ControlModeNotificationStripView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.suggestionStripViewStyle);
    }

    public ControlModeNotificationStripView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(R.layout.control_mode_notification_strip, this);
        this.mControlModeNotificationStrip = findViewById(R.id.control_mode_notification_strip);
        setVisibility(8);
        TextView textView = (TextView) findViewById(R.id.text_view_id);
        textView.setClickable(true);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.blackberry.inputmethod.core.ControlModeNotificationStripView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ControlModeNotificationStripView.this.mListener.mo4074aB();
            }
        });
    }

    public int getViewHeight() {
        if (this.mControlModeNotificationStrip == null || !m4195a()) {
            return 0;
        }
        return this.mControlModeNotificationStrip.getHeight();
    }

    public void setListener(InterfaceC0652a interfaceC0652a) {
        this.mListener = interfaceC0652a;
    }

    /* JADX INFO: renamed from: a */
    public void m4194a(boolean z) {
        setVisibility(z ? 0 : 8);
    }

    /* JADX INFO: renamed from: a */
    public boolean m4195a() {
        return getVisibility() == 0;
    }
}
