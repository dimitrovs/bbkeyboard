package com.blackberry.basl;

import com.google.common.base.Preconditions;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class PersonalWord extends DictionaryWord {
    protected static final long serialVersionUID = 1;

    public PersonalWord(String str, String str2, boolean z) {
        super(str, str2, z);
    }

    @Override // com.blackberry.basl.DictionaryWord
    String toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("word", this.mWord);
        jSONObject.put("locale", this.mLocale);
        jSONObject.put("autoCapsEnabled", this.mAutoCapsEnabled);
        jSONObject.put("version", serialVersionUID);
        return jSONObject.toString();
    }

    static DictionaryWord fromJson(String str) throws JSONException {
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(Boolean.valueOf(!str.isEmpty()), "json must not be empty");
        JSONObject jSONObject = new JSONObject(str);
        int i = jSONObject.getInt("version");
        if (i != serialVersionUID) {
            throw new JSONException("Unexpected version: " + i + ", json: " + str);
        }
        return new PersonalWord(jSONObject.getString("word"), jSONObject.getString("locale"), Boolean.valueOf(jSONObject.getBoolean("autoCapsEnabled")).booleanValue());
    }

    public String toString() {
        return "PersonalWord{mWord='" + this.mWord + "', mLocale='" + this.mLocale + "', mAutoCapsEnabled=" + this.mAutoCapsEnabled + "}";
    }
}
