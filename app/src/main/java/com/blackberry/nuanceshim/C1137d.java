package com.blackberry.nuanceshim;

import android.content.Context;
import android.util.JsonReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;

/* JADX INFO: renamed from: com.blackberry.nuanceshim.d */
/* JADX INFO: loaded from: classes.dex */
public class C1137d {
    /* JADX INFO: renamed from: a */
    public static C1136c m7993a(Context context) throws IOException {
        String str = "ldb" + File.separator + "manifest.json";
        C1136c c1136c = new C1136c();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(context.getAssets().open(str)));
        Throwable th = null;
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (strNextName.equals("server_uri")) {
                    c1136c.f6780a = jsonReader.nextString();
                } else if (strNextName.equals("languages")) {
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        c1136c.m7991a(m7992a(jsonReader, str));
                    }
                    jsonReader.endArray();
                } else {
                    throw new IOException("Unrecognized tag " + strNextName + " in file " + str);
                }
            }
            jsonReader.endObject();
            jsonReader.close();
            return c1136c;
        } catch (Throwable th2) {
            if (0 != 0) {
                try {
                    jsonReader.close();
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                }
            } else {
                jsonReader.close();
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    private static C1135b m7992a(JsonReader jsonReader, String str) throws IOException {
        C1135b c1135b = new C1135b();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals("language")) {
                c1135b.mLanguage = jsonReader.nextString();
            } else if (strNextName.equals("country")) {
                c1135b.mCountry = jsonReader.nextString();
            } else if (strNextName.equals("name")) {
                c1135b.mName = jsonReader.nextString();
            } else if (strNextName.equals("preinstalled")) {
                c1135b.m7985a(jsonReader.nextBoolean());
            } else if (strNextName.equals("sha256")) {
                c1135b.mSha265 = jsonReader.nextString().toLowerCase();
            } else if (strNextName.equals("path")) {
                c1135b.mPath = jsonReader.nextString();
            } else if (strNextName.equals("version")) {
                c1135b.mVersion = jsonReader.nextDouble();
            } else if (strNextName.equals("default")) {
                c1135b.mIsDefault = jsonReader.nextBoolean();
            } else {
                throw new IOException("Unrecognized tag " + strNextName + " in file " + str);
            }
        }
        jsonReader.endObject();
        if (c1135b.m7987b()) {
            return c1135b;
        }
        throw new IOException("Encountered incomplete language specification in file " + str);
    }
}
