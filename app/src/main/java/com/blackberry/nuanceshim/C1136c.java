package com.blackberry.nuanceshim;

import android.util.ArrayMap;
import android.util.Log;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.blackberry.nuanceshim.c */
/* JADX INFO: loaded from: classes.dex */
public class C1136c {

    /* JADX INFO: renamed from: c */
    private static Map<String, String> f6779c = new ArrayMap(20);

    /* JADX INFO: renamed from: a */
    public String f6780a;

    /* JADX INFO: renamed from: b */
    public Map<String, List<C1135b>> f6781b;

    static {
        f6779c.put("es-MX", "es-419");
        f6779c.put("en-NZ", "en-AU");
        f6779c.put("en-SG", "en-UK");
        f6779c.put("en-IE", "en-UK");
        f6779c.put("en-ZA", "en-UK");
    }

    /* JADX INFO: renamed from: a */
    public synchronized C1135b m7990a(String str, String str2) {
        return m7988a(str, str2, true);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized String m7989a(String str) {
        for (Map.Entry<String, String> entry : f6779c.entrySet()) {
            if (Objects.equals(str, entry.getValue())) {
                return entry.getKey();
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    private C1135b m7988a(String str, String str2, boolean z) {
        if (str2 != null && str2.isEmpty()) {
            str2 = null;
        }
        String str3 = str2 != null ? str + "-" + str2 : str;
        Log.d("NuanceShim", "Looking for language: " + str3 + ", fallback: " + z);
        Map<String, List<C1135b>> map = this.f6781b;
        if (map == null) {
            return null;
        }
        List<C1135b> list = map.get(str);
        if (list != null) {
            for (C1135b c1135b : list) {
                if (Objects.equals(c1135b.mCountry, str2)) {
                    Log.d("NuanceShim", "Found exact match for " + str + ", " + str2);
                    return c1135b;
                }
            }
        }
        if (!z) {
            Log.d("NuanceShim", "No exact match found for " + str3);
            return null;
        }
        String str4 = f6779c.get(str3);
        if (str4 != null) {
            String[] strArrSplit = str4.split("-");
            return m7988a(strArrSplit[0], strArrSplit.length > 1 ? strArrSplit[1] : null, false);
        }
        String str5 = f6779c.get(str);
        if (str5 != null) {
            Log.d("NuanceShim", "Found language-only fallback: " + str5);
            String[] strArrSplit2 = str5.split("-");
            String str6 = strArrSplit2[0];
            if (strArrSplit2.length >= 2) {
                str2 = strArrSplit2[1];
            }
            C1135b c1135bM7988a = m7988a(str6, str2, strArrSplit2.length < 2);
            if (c1135bM7988a != null) {
                return c1135bM7988a;
            }
        }
        if (list != null) {
            for (C1135b c1135b2 : list) {
                if (c1135b2.mIsDefault) {
                    return c1135b2;
                }
            }
        }
        Log.d("NuanceShim", "No support found for " + str3);
        return null;
    }

    /* JADX INFO: renamed from: a */
    synchronized void m7991a(C1135b c1135b) throws IOException {
        if (m7988a(c1135b.mLanguage, c1135b.mCountry, false) != null) {
            throw new IOException("Duplicate entry for language " + c1135b.mLanguage + "_" + c1135b.mCountry);
        }
        if (this.f6781b == null) {
            this.f6781b = new ArrayMap(100);
        }
        List<C1135b> linkedList = this.f6781b.get(c1135b.mLanguage);
        if (linkedList == null) {
            linkedList = new LinkedList<>();
            this.f6781b.put(c1135b.mLanguage, linkedList);
        }
        linkedList.add(c1135b);
    }
}
