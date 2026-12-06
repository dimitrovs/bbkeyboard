package com.blackberry.inputmethod.core.utils;

import android.util.JsonReader;
import android.util.JsonWriter;
import android.util.Log;
import java.io.Closeable;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.blackberry.inputmethod.core.utils.x */
/* JADX INFO: loaded from: classes.dex */
public final class JsonUtils {

    /* JADX INFO: renamed from: a */
    private static final String TAG = "x";

    /* JADX INFO: renamed from: b */
    private static final String INTEGER_CLASS_NAME = Integer.class.getSimpleName();

    /* JADX INFO: renamed from: c */
    private static final String STRING_CLASS_NAME = String.class.getSimpleName();

    private JsonUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static List<Object> jsonStrToList(String str) {
        ArrayList arrayList = new ArrayList();
        JsonReader jsonReader = new JsonReader(new StringReader(str));
        try {
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName = jsonReader.nextName();
                    if (strNextName.equals(INTEGER_CLASS_NAME)) {
                        arrayList.add(Integer.valueOf(jsonReader.nextInt()));
                    } else if (strNextName.equals(STRING_CLASS_NAME)) {
                        arrayList.add(jsonReader.nextString());
                    } else {
                        Log.w(TAG, "Invalid name: " + strNextName);
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
            }
            jsonReader.endArray();
            return arrayList;
        } catch (IOException unused) {
            return Collections.emptyList();
        } finally {
            close(jsonReader);
        }
    }

    /* JADX INFO: renamed from: a */
    public static String listToJsonStr(List<Object> list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        StringWriter stringWriter = new StringWriter();
        JsonWriter jsonWriter = new JsonWriter(stringWriter);
        try {
            jsonWriter.beginArray();
            for (Object obj : list) {
                jsonWriter.beginObject();
                if (obj instanceof Integer) {
                    jsonWriter.name(INTEGER_CLASS_NAME).value((Integer) obj);
                } else if (obj instanceof String) {
                    jsonWriter.name(STRING_CLASS_NAME).value((String) obj);
                }
                jsonWriter.endObject();
            }
            jsonWriter.endArray();
            return stringWriter.toString();
        } catch (IOException unused) {
            return "";
        } finally {
            close(jsonWriter);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void close(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }
}
