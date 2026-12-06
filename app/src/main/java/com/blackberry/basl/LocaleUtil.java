package com.blackberry.basl;

import com.blackberry.basl.exception.AudLocaleException;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
class LocaleUtil {
    private static final String SEPARATORS_REGEX = "_|-";

    static String convertAudLocaleToBaslLocale(String str) {
        return str == null ? BaslConstants.LOCALE_ALL : str;
    }

    private LocaleUtil() {
    }

    static Locale parse(String str) throws AudLocaleException {
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split(SEPARATORS_REGEX);
        Locale.Builder builder = new Locale.Builder();
        switch (strArrSplit.length) {
            case 3:
                builder.setVariant(strArrSplit[2]);
            case 2:
                builder.setRegion(strArrSplit[1]);
            case 1:
                builder.setLanguage(strArrSplit[0]);
                return builder.build();
            default:
                throw new AudLocaleException("Cannot parse locale: " + str);
        }
    }

    static String convertBaslLocaleToAudLocale(String str) {
        Preconditions.checkNotNull(str);
        if (BaslConstants.LOCALE_ALL.equals(str)) {
            return null;
        }
        return str;
    }

    static boolean isLocaleStringInLocaleList(List<Locale> list, String str) {
        DataUtil.checkCollectionNotEmptyOrNull(list);
        Preconditions.checkNotNull(str);
        Iterator<Locale> it = list.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().toString())) {
                return true;
            }
        }
        return false;
    }
}
