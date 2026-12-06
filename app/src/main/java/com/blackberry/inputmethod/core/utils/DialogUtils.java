package com.blackberry.inputmethod.core.utils;

import android.content.Context;
import android.view.ContextThemeWrapper;
import com.blackberry.keyboard.R;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.j */
/* JADX INFO: loaded from: classes.dex */
public final class DialogUtils {
    /* JADX INFO: renamed from: a */
    public static Context getPlatformDialogThemeContext(Context context) {
        return new ContextThemeWrapper(context, R.style.platformDialogTheme);
    }
}
