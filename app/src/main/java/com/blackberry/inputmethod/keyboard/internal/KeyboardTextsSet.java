package com.blackberry.inputmethod.keyboard.internal;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.blackberry.inputmethod.annotations.UsedForTesting;
import com.blackberry.inputmethod.core.utils.RunInLocale;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: com.blackberry.inputmethod.keyboard.internal.al */
/* JADX INFO: loaded from: classes.dex */
public final class KeyboardTextsSet {

    /* JADX INFO: renamed from: a */
    static final String[] f5979a = {"label_go_key", "label_send_key", "label_next_key", "label_done_key", "label_search_key", "label_previous_key", "label_pause_key", "label_wait_key"};

    /* JADX INFO: renamed from: b */
    private String[] mTextsTable;

    /* JADX INFO: renamed from: c */
    private ArrayList<String[]> f5981c = new ArrayList<>();

    /* JADX INFO: renamed from: d */
    private HashMap<String, String> mResourceNameToTextsMap = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public void setLocale(Locale locale, Context context) {
        m7261a(locale, null, context);
    }

    /* JADX INFO: renamed from: a */
    public void m7261a(Locale locale, Set<Locale> set, Context context) {
        this.mTextsTable = KeyboardTextsTable.getTextsTable(locale);
        this.f5981c.clear();
        if (set != null) {
            Iterator<Locale> it = set.iterator();
            while (it.hasNext()) {
                this.f5981c.add(KeyboardTextsTable.getTextsTable(it.next()));
            }
        }
        final Resources resources = context.getResources();
        final String resourcePackageName = resources.getResourcePackageName(context.getApplicationInfo().labelRes);
        RunInLocale<Void> runInLocale = new RunInLocale<Void>() { // from class: com.blackberry.inputmethod.keyboard.internal.al.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.blackberry.inputmethod.core.utils.RunInLocale
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void job(Resources resources2) {
                KeyboardTextsSet.this.loadStringResourcesInternal(resources, KeyboardTextsSet.f5979a, resourcePackageName);
                return null;
            }
        };
        if ("zz".equals(locale.toString())) {
            locale = null;
        }
        runInLocale.runInLocale(resources, locale);
    }

    /* JADX INFO: renamed from: a */
    public boolean m7262a() {
        return !this.f5981c.isEmpty();
    }

    @UsedForTesting
    void loadStringResourcesInternal(Resources resources, String[] strArr, String str) {
        for (String str2 : strArr) {
            this.mResourceNameToTextsMap.put(str2, resources.getString(resources.getIdentifier(str2, "string", str)));
        }
    }

    /* JADX INFO: renamed from: a */
    public String m7257a(String str) {
        return m7259a(str, this.mTextsTable);
    }

    /* JADX INFO: renamed from: a */
    public String m7259a(String str, String[] strArr) {
        String str2 = this.mResourceNameToTextsMap.get(str);
        return str2 != null ? str2 : KeyboardTextsTable.getText(str, strArr);
    }

    /* JADX INFO: renamed from: a */
    private static int searchTextNameEnd(String str, int i) {
        int length = str.length();
        while (i < length) {
            char cCharAt = str.charAt(i);
            if ((cCharAt < 'a' || cCharAt > 'z') && cCharAt != '_' && (cCharAt < '0' || cCharAt > '9')) {
                return i;
            }
            i++;
        }
        return length;
    }

    /* JADX INFO: renamed from: b */
    public String m7263b(String str) {
        return m7258a(str, false);
    }

    /* JADX INFO: renamed from: a */
    public String m7258a(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strM7256b = m7256b(str, this.mTextsTable);
        if (!z) {
            return strM7256b;
        }
        StringBuilder sb = strM7256b != null ? new StringBuilder(strM7256b) : null;
        Iterator<String[]> it = this.f5981c.iterator();
        while (it.hasNext()) {
            String strM7256b2 = m7256b(str, it.next());
            if (strM7256b2 != null) {
                if (sb == null) {
                    sb = new StringBuilder();
                }
                sb.append(',');
                sb.append(strM7256b2);
            }
        }
        return sb != null ? sb.toString() : strM7256b;
    }

    /* JADX INFO: renamed from: b */
    private String m7256b(String str, String[] strArr) {
        StringBuilder sb;
        String string = str;
        int i = 0;
        do {
            i++;
            if (i >= 10) {
                throw new RuntimeException("Too many !text/name indirection: " + string);
            }
            int length = string.length();
            if (length < 6) {
                break;
            }
            sb = null;
            int i2 = 0;
            while (i2 < length) {
                char cCharAt = string.charAt(i2);
                if (string.startsWith("!text/", i2)) {
                    if (sb == null) {
                        sb = new StringBuilder(string.substring(0, i2));
                    }
                    int i3 = i2 + 6;
                    int iSearchTextNameEnd = searchTextNameEnd(string, i3);
                    sb.append(m7259a(string.substring(i3, iSearchTextNameEnd), strArr));
                    i2 = iSearchTextNameEnd - 1;
                } else if (cCharAt == '\\') {
                    if (sb != null) {
                        sb.append(string.substring(i2, Math.min(i2 + 2, length)));
                    }
                    i2++;
                } else if (sb != null) {
                    sb.append(cCharAt);
                }
                i2++;
            }
            if (sb != null) {
                string = sb.toString();
            }
        } while (sb != null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return string;
    }
}
