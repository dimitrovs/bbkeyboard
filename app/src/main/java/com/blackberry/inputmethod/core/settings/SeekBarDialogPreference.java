package com.blackberry.inputmethod.core.settings;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.preference.DialogPreference;
import android.util.AttributeSet;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import com.blackberry.keyboard.C1123a;
import com.blackberry.keyboard.R;

/* JADX INFO: loaded from: classes.dex */
public final class SeekBarDialogPreference extends DialogPreference implements SeekBar.OnSeekBarChangeListener {

    /* JADX INFO: renamed from: a */
    private final int mMaxValue;

    /* JADX INFO: renamed from: b */
    private final int mMinValue;

    /* JADX INFO: renamed from: c */
    private final int mStepValue;

    /* JADX INFO: renamed from: d */
    private TextView mValueView;

    /* JADX INFO: renamed from: e */
    private SeekBar mSeekBar;

    /* JADX INFO: renamed from: f */
    private ValueProxy mValueProxy;

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.settings.SeekBarDialogPreference$a */
    public interface ValueProxy {
        /* JADX INFO: renamed from: a */
        String getValueText(int i);

        /* JADX INFO: renamed from: a */
        void writeValue(int i, String str);

        /* JADX INFO: renamed from: a */
        void writeDefaultValue(String str);

        /* JADX INFO: renamed from: b */
        int mo4918b(String str);

        /* JADX INFO: renamed from: b */
        void feedbackValue(int i);

        /* JADX INFO: renamed from: c */
        int mo4920c(String str);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    public SeekBarDialogPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1123a.a.SeekBarDialogPreference, 0, 0);
        this.mMaxValue = typedArrayObtainStyledAttributes.getInt(0, 0);
        this.mMinValue = typedArrayObtainStyledAttributes.getInt(1, 0);
        this.mStepValue = typedArrayObtainStyledAttributes.getInt(2, 0);
        typedArrayObtainStyledAttributes.recycle();
        setDialogLayoutResource(R.layout.seek_bar_dialog);
    }

    /* JADX INFO: renamed from: a */
    public void setInterface(ValueProxy valueProxy) {
        this.mValueProxy = valueProxy;
        setSummary(this.mValueProxy.getValueText(this.mValueProxy.mo4918b(getKey())));
    }

    @Override // android.preference.DialogPreference
    protected View onCreateDialogView() {
        View viewOnCreateDialogView = super.onCreateDialogView();
        this.mSeekBar = (SeekBar) viewOnCreateDialogView.findViewById(R.id.seek_bar_dialog_bar);
        this.mSeekBar.setMax(this.mMaxValue - this.mMinValue);
        this.mSeekBar.setOnSeekBarChangeListener(this);
        this.mValueView = (TextView) viewOnCreateDialogView.findViewById(R.id.seek_bar_dialog_value);
        return viewOnCreateDialogView;
    }

    /* JADX INFO: renamed from: a */
    private int m4930a(int i) {
        return i - this.mMinValue;
    }

    /* JADX INFO: renamed from: b */
    private int m4931b(int i) {
        return i + this.mMinValue;
    }

    /* JADX INFO: renamed from: c */
    private int m4932c(int i) {
        int iMin = Math.min(this.mMaxValue, Math.max(this.mMinValue, i));
        int i2 = this.mStepValue;
        return i2 <= 1 ? iMin : iMin - (iMin % i2);
    }

    /* JADX INFO: renamed from: d */
    private int m4933d(int i) {
        return m4932c(m4931b(i));
    }

    @Override // android.preference.DialogPreference
    protected void onBindDialogView(View view) {
        super.onBindDialogView(view);
        int iMo4918b = this.mValueProxy.mo4918b(getKey());
        this.mValueView.setText(this.mValueProxy.getValueText(iMo4918b));
        this.mSeekBar.setProgress(m4930a(m4932c(iMo4918b)));
    }

    @Override // android.preference.DialogPreference
    protected void onPrepareDialogBuilder(AlertDialog.Builder builder) {
        builder.setPositiveButton(android.R.string.ok, this).setNegativeButton(android.R.string.cancel, this).setNeutralButton(R.string.button_default, this);
    }

    @Override // android.preference.DialogPreference, android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        super.onClick(dialogInterface, i);
        String key = getKey();
        String valueText = this.mValueProxy.getValueText(this.mValueProxy.mo4920c(key));
        if (i == -3 || (i == -1 && valueText.equals(this.mValueView.getText()))) {
            setSummary(valueText);
            this.mValueProxy.writeDefaultValue(key);
        } else if (i == -1) {
            int iM4933d = m4933d(this.mSeekBar.getProgress());
            setSummary(this.mValueProxy.getValueText(iM4933d));
            this.mValueProxy.writeValue(iM4933d, key);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        int iM4933d = m4933d(i);
        this.mValueView.setText(this.mValueProxy.getValueText(iM4933d));
        if (z) {
            return;
        }
        this.mSeekBar.setProgress(m4930a(iM4933d));
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        this.mValueProxy.feedbackValue(m4933d(seekBar.getProgress()));
    }
}
