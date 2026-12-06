package com.blackberry.inputmethod.compat;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.SuggestionSpan;
import com.blackberry.inputmethod.core.SuggestedWords;
import com.blackberry.inputmethod.core.SuggestionSpanPickedNotificationReceiver;
import com.blackberry.inputmethod.core.p075d.p057a.C0683c;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.blackberry.inputmethod.compat.k */
/* JADX INFO: loaded from: classes.dex */
public final class SuggestionSpanUtils {

    /* JADX INFO: renamed from: a */
    private static final Field FIELD_FLAG_AUTO_CORRECTION = CompatUtils.getField((Class<?>) SuggestionSpan.class, "FLAG_AUTO_CORRECTION");

    /* JADX INFO: renamed from: b */
    private static final Integer OBJ_FLAG_AUTO_CORRECTION = (Integer) CompatUtils.getFieldValue((Object) null, (Object) null, FIELD_FLAG_AUTO_CORRECTION);

    /* JADX INFO: renamed from: a */
    public static CharSequence getTextWithAutoCorrectionIndicatorUnderline(Context context, String str) {
        if (TextUtils.isEmpty(str) || OBJ_FLAG_AUTO_CORRECTION == null) {
            return str;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new SuggestionSpan(context, null, new String[0], OBJ_FLAG_AUTO_CORRECTION.intValue(), SuggestionSpanPickedNotificationReceiver.class), 0, str.length(), 289);
        return spannableString;
    }

    /* JADX INFO: renamed from: a */
    public static CharSequence m3932a(Context context, String str, SuggestedWords suggestedWords, boolean z) {
        if (TextUtils.isEmpty(str) || suggestedWords.m4287b() || suggestedWords.m4291d() || suggestedWords.isPunctuationSuggestions()) {
            return str;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < suggestedWords.size() && arrayList.size() < 5; i++) {
            SuggestedWords.SuggestedWordInfo info = suggestedWords.getInfo(i);
            if ((!info.isKindOf(8) || z) && !info.m4298b() && (!info.m4299c() || C0683c.m4581a(context))) {
                String strMo4284a = suggestedWords.mo4284a(i);
                if (!TextUtils.equals(str, strMo4284a)) {
                    arrayList.add(strMo4284a.toString());
                }
            }
        }
        SuggestionSpan suggestionSpan = new SuggestionSpan(context, null, (String[]) arrayList.toArray(new String[arrayList.size()]), 0, SuggestionSpanPickedNotificationReceiver.class);
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(suggestionSpan, 0, str.length(), 33);
        return spannableString;
    }
}
