package com.blackberry.inputmethod.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public final class SuggestionSpanPickedNotificationReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    private static final String f3321a = "SuggestionSpanPickedNotificationReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        "android.text.style.SUGGESTION_PICKED".equals(intent.getAction());
    }
}
