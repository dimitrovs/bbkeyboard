package com.blackberry.ddt.logs;

import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class LogTaskRegistry {

    /* JADX INFO: renamed from: a */
    private static final String f2942a = LogRunner.class.getName();

    /* JADX INFO: renamed from: b */
    private static HashMap<String, Capturer<Object>> f2943b = new HashMap<>();

    public static boolean register(String str, Capturer<Object> capturer) {
        if (f2943b.containsKey(str)) {
            return false;
        }
        f2943b.put(str, capturer);
        return true;
    }

    public static Capturer<Object> get(String str) {
        if (f2943b.containsKey(str)) {
            return f2943b.get(str);
        }
        return null;
    }

    public static void list() {
        Iterator<String> it = f2943b.keySet().iterator();
        while (it.hasNext()) {
            f2943b.get(it.next());
        }
    }
}
