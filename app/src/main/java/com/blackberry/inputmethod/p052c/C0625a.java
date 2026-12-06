package com.blackberry.inputmethod.p052c;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.util.Log;
import com.blackberry.inputmethod.annotations.UsedForTesting;

/* JADX INFO: renamed from: com.blackberry.inputmethod.c.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0625a {

    /* JADX INFO: renamed from: a */
    private static final String f3120a = "a";

    private C0625a() {
    }

    /* JADX INFO: renamed from: a */
    public static CharSequence m3867a(Context context) {
        CharSequence label;
        ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
        if (clipboardManager == null || !clipboardManager.hasPrimaryClip()) {
            Log.e(f3120a, "primary clipboard is not accessible");
            return null;
        }
        ClipData primaryClip = clipboardManager.getPrimaryClip();
        if (primaryClip == null) {
            Log.e(f3120a, "primary clipboard is null");
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < primaryClip.getItemCount(); i++) {
            ClipData.Item itemAt = primaryClip.getItemAt(i);
            if (itemAt != null) {
                String string = itemAt.coerceToText(context).toString();
                if (string.length() > 0) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append((CharSequence) string);
                }
            }
        }
        if (sb.length() > 0) {
            return sb.toString();
        }
        ClipDescription description = primaryClip.getDescription();
        if (description != null && (label = description.getLabel()) != null && label.length() > 0) {
            Log.w(f3120a, "primary clipboard has no text data; pasting the label");
            return label;
        }
        Log.w(f3120a, "primary clipboard has no text data");
        return null;
    }

    @UsedForTesting
    static boolean set(ClipData clipData, Context context) {
        ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
        if (clipboardManager == null || clipData == null) {
            return false;
        }
        clipboardManager.setPrimaryClip(clipData);
        return clipboardManager.hasPrimaryClip();
    }

    @UsedForTesting
    static boolean setString(CharSequence charSequence, Context context) {
        return set(ClipData.newPlainText(charSequence, charSequence), context);
    }
}
