package com.blackberry.ddt.logs;

import android.net.Uri;
import com.blackberry.util.C1146b;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class LogRunner {
    public static final String NON_RAMDUMP_TASKS_KEY = "nonramdump";
    public static final String RAMDUMP_TASK_KEY = LogTypeURI.getURI(5);

    /* JADX INFO: renamed from: b */
    private static final String f2940b = "com.blackberry.ddt.logs.LogRunner";

    /* JADX INFO: renamed from: a */
    HashMap<String, ArrayList<Object>> f2941a = new HashMap<>();

    public LogRunner() {
        try {
            Class.forName(UsrTasks.class.getName());
            Class.forName(SysTasks.class.getName());
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public HashMap<String, ArrayList<Object>> parse(int i, String str, Object obj) {
        this.f2941a.clear();
        String uri = LogTypeURI.getURI(i);
        if (uri.equals(LogTypeURI.SYS_UNKNOWN)) {
            C1146b.m8052b(f2940b, "Big bada boom... no match!");
            return this.f2941a;
        }
        if (str == null) {
            str = "";
        }
        try {
            parse(uri + "://" + str, (String) null, obj);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this.f2941a;
    }

    public Capturer<Object> parse(String str, String str2, Object obj) {
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        C1146b.m8050a(f2940b, "Got schema: " + scheme);
        String strSubstring = uri.getSchemeSpecificPart().substring(2);
        C1146b.m8050a(f2940b, "Got args: " + strSubstring);
        String strTrim = strSubstring.trim();
        if (LogTypeURI.getURI(11).equals(scheme) && (SysTasks.LEGACY_KERNEL_LOG_CMD.equals(strTrim) || SysTasks.LEGACY_FULL_KERNEL_LOG_CMD.equals(strTrim))) {
            strSubstring = "";
            scheme = LogTypeURI.getURI(14);
        }
        Capturer<Object> capturer = LogTaskRegistry.get(scheme);
        if (capturer != null) {
            Object objCall = capturer.call(strSubstring, str2, obj);
            if (objCall != null) {
                String str3 = RAMDUMP_TASK_KEY.equals(capturer.schema) ? RAMDUMP_TASK_KEY : NON_RAMDUMP_TASKS_KEY;
                if (!this.f2941a.containsKey(str3)) {
                    this.f2941a.put(str3, new ArrayList<>());
                }
                if (objCall instanceof ArrayList) {
                    this.f2941a.get(str3).addAll((ArrayList) objCall);
                } else if (!this.f2941a.get(str3).contains(objCall)) {
                    this.f2941a.get(str3).add(objCall);
                }
            }
        } else {
            C1146b.m8052b(f2940b, "No capturer for schema: " + scheme);
        }
        return capturer;
    }

    public HashMap<String, ArrayList<Object>> parseFromJSON(String str, Object obj) {
        JSONObject jSONObject;
        this.f2941a.clear();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    String string = jSONArray.getString(i);
                    String next = null;
                    try {
                        jSONObject = new JSONObject(string);
                    } catch (JSONException unused) {
                        jSONObject = null;
                    }
                    if (jSONObject != null) {
                        Iterator<String> itKeys = jSONObject.keys();
                        if (jSONObject.length() != 1 || !itKeys.hasNext()) {
                            C1146b.m8052b(f2940b, "Error: JSON object should have only one name/value pair (skipped): " + jSONObject.toString());
                        } else {
                            next = itKeys.next();
                            if (next.indexOf(File.separatorChar) != -1) {
                                C1146b.m8052b(f2940b, "Error: JSON object file name should not include the path (skipped): " + next);
                            } else {
                                try {
                                    string = jSONObject.getString(next);
                                    try {
                                        parse(string, next, obj);
                                    } catch (Exception e) {
                                        C1146b.m8053b(f2940b, "Failed to run task: " + string, e);
                                    }
                                } catch (JSONException e2) {
                                    C1146b.m8053b(f2940b, "Error parsing JSON object (skipped): ", e2);
                                }
                            }
                        }
                    } else {
                        parse(string, next, obj);
                    }
                } catch (JSONException e3) {
                    C1146b.m8053b(f2940b, "Error parsing JSON string (skipped): ", e3);
                }
            }
            return this.f2941a;
        } catch (JSONException e4) {
            C1146b.m8053b(f2940b, "Parsing JSON array failed: ", e4);
            return this.f2941a;
        }
    }

    public static void test() {
        new LogRunner().parseFromJSON("[ 'dumpsys://power', 'dumpsys://cpuinfo', 'pkg://apitest.sh' ]", null);
    }

    public static void test(String str) {
        new LogRunner().parseFromJSON(str, null);
    }

    public static void main(String[] strArr) {
        C1146b.m8050a(f2940b, "Starting...");
        test();
    }
}
