package com.blackberry.inputmethod.compat;

import android.view.textservice.SuggestionsInfo;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: com.blackberry.inputmethod.compat.l */
/* JADX INFO: loaded from: classes.dex */
public final class SuggestionsInfoCompatUtils {

    /* JADX INFO: renamed from: a */
    private static final Field FIELD_RESULT_ATTR_HAS_RECOMMENDED_SUGGESTIONS = CompatUtils.getField((Class<?>) SuggestionsInfo.class, "RESULT_ATTR_HAS_RECOMMENDED_SUGGESTIONS");

    /* JADX INFO: renamed from: b */
    private static final Integer OBJ_RESULT_ATTR_HAS_RECOMMENDED_SUGGESTIONS = (Integer) CompatUtils.getFieldValue((Object) null, (Object) null, FIELD_RESULT_ATTR_HAS_RECOMMENDED_SUGGESTIONS);

    /* JADX INFO: renamed from: c */
    private static final int RESULT_ATTR_HAS_RECOMMENDED_SUGGESTIONS;

    static {
        Integer num = OBJ_RESULT_ATTR_HAS_RECOMMENDED_SUGGESTIONS;
        RESULT_ATTR_HAS_RECOMMENDED_SUGGESTIONS = num != null ? num.intValue() : 0;
    }

    /* JADX INFO: renamed from: a */
    public static int getValueOf_RESULT_ATTR_HAS_RECOMMENDED_SUGGESTIONS() {
        return RESULT_ATTR_HAS_RECOMMENDED_SUGGESTIONS;
    }
}
