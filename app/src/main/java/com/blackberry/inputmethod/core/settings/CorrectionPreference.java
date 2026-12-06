package com.blackberry.inputmethod.core.settings;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Parcel;
import android.os.Parcelable;
import android.preference.DialogPreference;
import android.preference.Preference;
import android.preference.PreferenceManager;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.blackberry.keyboard.C1123a;
import com.blackberry.keyboard.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class CorrectionPreference extends DialogPreference implements DialogInterface.OnClickListener, SeekBar.OnSeekBarChangeListener {

    /* JADX INFO: renamed from: c */
    private static final String f3824c = "CorrectionPreference";

    /* JADX INFO: renamed from: a */
    SharedPreferences f3825a;

    /* JADX INFO: renamed from: b */
    SharedPreferences.Editor f3826b;

    /* JADX INFO: renamed from: d */
    private final Context f3827d;

    /* JADX INFO: renamed from: e */
    private ArrayList<C0741a> f3828e;

    /* JADX INFO: renamed from: f */
    private View f3829f;

    /* JADX INFO: renamed from: a */
    private int m4882a(int i) {
        if (i == 0) {
            return 0;
        }
        if (i > 0 && i <= 20) {
            return 1;
        }
        if (i <= 20 || i > 40) {
            return i > 40 ? 3 : 0;
        }
        return 2;
    }

    /* JADX INFO: renamed from: b */
    private int m4886b(int i) {
        switch (i) {
            case 0:
            default:
                return 0;
            case 1:
                return 20;
            case 2:
                return 40;
            case 3:
                return 60;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.settings.CorrectionPreference$a */
    static class C0741a {

        /* JADX INFO: renamed from: a */
        public CharSequence f3830a;

        /* JADX INFO: renamed from: b */
        public CharSequence f3831b;

        /* JADX INFO: renamed from: c */
        public CharSequence[] f3832c;

        /* JADX INFO: renamed from: d */
        public int f3833d;

        /* JADX INFO: renamed from: e */
        public boolean f3834e;

        /* JADX INFO: renamed from: f */
        public int f3835f = 0;

        public C0741a(CharSequence charSequence, CharSequence charSequence2, CharSequence[] charSequenceArr, int i, boolean z) {
            this.f3830a = charSequence;
            this.f3831b = charSequence2;
            this.f3832c = charSequenceArr;
            this.f3833d = i;
            this.f3834e = z;
        }
    }

    public CorrectionPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3829f = null;
        this.f3828e = new ArrayList<>();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1123a.a.CustomRadioGroupPreference);
        this.f3828e.add(new C0741a(typedArrayObtainStyledAttributes.getText(3), typedArrayObtainStyledAttributes.getText(2), typedArrayObtainStyledAttributes.getTextArray(0), typedArrayObtainStyledAttributes.getInt(1, 0), true));
        this.f3828e.add(new C0741a(typedArrayObtainStyledAttributes.getText(7), typedArrayObtainStyledAttributes.getText(6), typedArrayObtainStyledAttributes.getTextArray(4), typedArrayObtainStyledAttributes.getInt(5, 0), true));
        typedArrayObtainStyledAttributes.recycle();
        this.f3827d = context;
        this.f3825a = PreferenceManager.getDefaultSharedPreferences(this.f3827d);
        this.f3826b = this.f3825a.edit();
        m4887b();
    }

    @Override // android.preference.DialogPreference
    protected void onPrepareDialogBuilder(AlertDialog.Builder builder) {
        for (C0741a c0741a : this.f3828e) {
            if (c0741a.f3830a == null || c0741a.f3831b == null || c0741a.f3832c == null) {
                throw new IllegalStateException("CorrectionPreference requires two entry arrays with corresponding entry key and entry title");
            }
        }
        builder.setView(m4883a());
    }

    /* JADX INFO: renamed from: a */
    private View m4883a() {
        this.f3829f = LayoutInflater.from(this.f3827d).inflate(R.layout.correction_preference_dialog, (ViewGroup) null);
        LinearLayout linearLayout = (LinearLayout) this.f3829f.findViewById(R.id.mainLayout);
        for (C0741a c0741a : this.f3828e) {
            if (c0741a.f3834e) {
                TextView textView = new TextView(this.f3827d);
                textView.setPadding(0, 30, 0, 0);
                textView.setTextColor(Color.parseColor("#FF000000"));
                textView.setTextSize(2, 20.0f);
                textView.setTypeface(Typeface.DEFAULT_BOLD);
                textView.setText(c0741a.f3830a);
                SeekBar seekBar = new SeekBar(this.f3827d);
                seekBar.setOnSeekBarChangeListener(this);
                seekBar.setProgress(m4886b(c0741a.f3835f));
                seekBar.setMax(60);
                seekBar.setTag(c0741a.f3831b);
                TextView textView2 = new TextView(this.f3827d);
                textView2.setTextAppearance(this.f3827d, android.R.attr.textAppearanceListItem);
                textView2.setPadding(20, 0, 0, 0);
                textView2.setTextSize(2, 20.0f);
                textView2.setText(c0741a.f3832c[c0741a.f3835f]);
                textView2.setTag(c0741a.f3831b);
                linearLayout.addView(textView);
                linearLayout.addView(seekBar);
                linearLayout.addView(textView2);
            }
        }
        return this.f3829f;
    }

    /* JADX INFO: renamed from: a */
    private ArrayList<View> m4884a(View view) {
        if (!(view instanceof ViewGroup)) {
            ArrayList<View> arrayList = new ArrayList<>();
            arrayList.add(view);
            return arrayList;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(view);
            arrayList3.addAll(m4884a(childAt));
            arrayList2.addAll(arrayList3);
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: a */
    private ArrayList<View> m4885a(Object obj) {
        ArrayList<View> arrayList = new ArrayList<>();
        for (View view : m4884a(this.f3829f)) {
            Object tag = view.getTag();
            if (tag != null && tag.equals(obj)) {
                arrayList.add(view);
            }
        }
        return arrayList;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (seekBar == null) {
            return;
        }
        int iM4882a = m4882a(i);
        for (C0741a c0741a : this.f3828e) {
            String str = (String) seekBar.getTag();
            if (str != null && str.equals(c0741a.f3831b)) {
                c0741a.f3835f = iM4882a;
                for (View view : m4885a(seekBar.getTag())) {
                    if (view instanceof TextView) {
                        ((TextView) view).setText(c0741a.f3832c[c0741a.f3835f]);
                    }
                }
            }
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        if (seekBar.isIndeterminate()) {
            return;
        }
        int progress = seekBar.getProgress();
        if (progress > 0 && progress <= 20) {
            if (progress > 0 && progress < 10) {
                seekBar.setProgress(0);
                return;
            } else {
                seekBar.setProgress(20);
                return;
            }
        }
        if (progress > 20 && progress <= 40) {
            if (progress > 20 && progress < 30) {
                seekBar.setProgress(20);
                return;
            } else {
                seekBar.setProgress(40);
                return;
            }
        }
        if (progress > 40) {
            if (progress > 40 && progress < 50) {
                seekBar.setProgress(40);
            } else {
                seekBar.setProgress(60);
            }
        }
    }

    @Override // android.preference.DialogPreference, android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        switch (i) {
            case -2:
                break;
            case -1:
                m4888c();
                break;
            default:
                return;
        }
        m4887b();
    }

    /* JADX INFO: renamed from: b */
    private void m4887b() {
        for (C0741a c0741a : this.f3828e) {
            c0741a.f3835f = this.f3825a.getInt(c0741a.f3831b.toString(), c0741a.f3833d);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m4888c() {
        boolean z = false;
        for (C0741a c0741a : this.f3828e) {
            if (c0741a.f3835f != this.f3825a.getInt(c0741a.f3831b.toString(), c0741a.f3833d)) {
                this.f3826b.putInt(c0741a.f3831b.toString(), c0741a.f3835f);
                z = true;
            }
        }
        if (z) {
            this.f3826b.commit();
            notifyChanged();
        }
    }

    /* JADX INFO: renamed from: a */
    public int m4889a(CharSequence charSequence) {
        for (C0741a c0741a : this.f3828e) {
            if (c0741a.f3831b.equals(charSequence)) {
                return c0741a.f3835f;
            }
        }
        Log.e(f3824c, "getValue, key doesn't exist.");
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public void m4890a(CharSequence charSequence, boolean z) {
        for (C0741a c0741a : this.f3828e) {
            if (c0741a.f3831b.equals(charSequence)) {
                c0741a.f3834e = z;
            }
        }
    }

    @Override // android.preference.DialogPreference, android.preference.Preference
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (getDialog() == null || !getDialog().isShowing()) {
            return parcelableOnSaveInstanceState;
        }
        C0742b c0742b = new C0742b(parcelableOnSaveInstanceState);
        c0742b.f3836a = true;
        int[] iArr = new int[this.f3828e.size()];
        for (int i = 0; i < this.f3828e.size(); i++) {
            iArr[i] = this.f3828e.get(i).f3835f;
        }
        c0742b.f3837b = iArr;
        return c0742b;
    }

    @Override // android.preference.DialogPreference, android.preference.Preference
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(C0742b.class)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0742b c0742b = (C0742b) parcelable;
        if (c0742b.f3836a) {
            for (int i = 0; i < this.f3828e.size(); i++) {
                this.f3828e.get(i).f3835f = c0742b.f3837b[i];
            }
        }
        super.onRestoreInstanceState(c0742b.getSuperState());
    }

    /* JADX INFO: renamed from: com.blackberry.inputmethod.core.settings.CorrectionPreference$b */
    private static class C0742b extends Preference.BaseSavedState {
        public static final Parcelable.Creator<C0742b> CREATOR = new Parcelable.Creator<C0742b>() { // from class: com.blackberry.inputmethod.core.settings.CorrectionPreference.b.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C0742b createFromParcel(Parcel parcel) {
                return new C0742b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C0742b[] newArray(int i) {
                return new C0742b[i];
            }
        };

        /* JADX INFO: renamed from: a */
        boolean f3836a;

        /* JADX INFO: renamed from: b */
        int[] f3837b;

        public C0742b(Parcel parcel) {
            super(parcel);
            this.f3836a = parcel.readInt() == 1;
            parcel.readIntArray(this.f3837b);
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f3836a ? 1 : 0);
            parcel.writeIntArray(this.f3837b);
        }

        public C0742b(Parcelable parcelable) {
            super(parcelable);
        }
    }
}
