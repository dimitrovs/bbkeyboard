package com.blackberry.inputmethod.p060f;

import android.content.Context;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.blackberry.inputmethod.core.settings.Settings;
import com.blackberry.inputmethod.core.settings.SettingsValues;
import com.blackberry.inputmethod.core.suggestions.SuggestionStripView;
import com.blackberry.inputmethod.keyboard.inputboard.C1011i;

/* JADX INFO: renamed from: com.blackberry.inputmethod.f.d */
/* JADX INFO: loaded from: classes.dex */
public class C0927d extends GestureDetector.SimpleOnGestureListener {

    /* JADX INFO: renamed from: a */
    private static final String f4723a = SuggestionStripView.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    private SuggestionStripView f4724b;

    /* JADX INFO: renamed from: c */
    private C1011i f4725c;

    /* JADX INFO: renamed from: d */
    private final GestureDetector f4726d;

    /* JADX INFO: renamed from: e */
    private SettingsValues f4727e;

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    public C0927d(Context context, SuggestionStripView suggestionStripView, C1011i c1011i) {
        this.f4724b = suggestionStripView;
        this.f4725c = c1011i;
        this.f4726d = new GestureDetector(context, this);
        suggestionStripView.setGestureDetector(this.f4726d);
    }

    /* JADX INFO: renamed from: a */
    public void m6038a(SettingsValues settingsValues) {
        this.f4727e = settingsValues;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (Math.abs(f2) > this.f4727e.f4111au * ((double) Math.abs(f)) || f >= 0.0f || !Settings.getInstance().getCurrent().f4135br) {
            return false;
        }
        Log.d(f4723a, "launching the input bar!");
        this.f4725c.m7039a(this.f4724b, 0);
        this.f4724b.m5324f();
        return true;
    }
}
