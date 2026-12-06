package com.blackberry.ddt.config;

import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ConfigJSONConverter {
    private ConfigJSONConverter() {
    }

    public static HashMap<String, String> getMapOfConfig(String str) throws ConfigJSONConverterException {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Illegal argument value.");
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            ConfigRetValue configRetValueM3637a = m3637a(jSONObject);
            if (configRetValueM3637a.f2924a != 0) {
                throw new ConfigJSONConverterException(String.format("Something wrong.\nERROR_CODE: %d \nERROR_MSG: %s", Integer.valueOf(configRetValueM3637a.f2924a), configRetValueM3637a.f2925b));
            }
            HashMap<String, String> map = new HashMap<>();
            try {
                JSONArray jSONArray = jSONObject.getJSONArray(ConfigConstants.CONFIGURATION_PARAM_NAME);
                for (int length = jSONArray.length() - 1; length != -1; length--) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(length);
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString = jSONObjectOptJSONObject.optString(ConfigConstants.NAME_PARAM_NAME);
                        String strOptString2 = jSONObjectOptJSONObject.optString("value", "");
                        if (strOptString != null && strOptString2 != null && !strOptString.isEmpty()) {
                            map.put(strOptString, strOptString2);
                        }
                    }
                }
                return map;
            } catch (JSONException unused) {
                throw new ConfigJSONConverterException("Incorrect values in parameter: configuration");
            }
        } catch (JSONException unused2) {
            throw new ConfigJSONConverterException("Invalid parameter. Looks like not a JSON Object string.");
        }
    }

    public static String getJSONStrForSetParams(HashMap<String, String> map) {
        JSONArray jSONArray = new JSONArray();
        if (map != null) {
            for (String str : map.keySet()) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(ConfigConstants.NAME_PARAM_NAME, str);
                    jSONObject.put("value", map.get(str));
                    jSONArray.put(jSONObject);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(ConfigConstants.CONFIGURATION_PARAM_NAME, jSONArray);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject2.toString();
    }

    /* JADX INFO: renamed from: a */
    private static ConfigRetValue m3637a(JSONObject jSONObject) throws ConfigJSONConverterException {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONArray(ConfigConstants.RET_CODE_PARAM_NAME).getJSONObject(0);
            ConfigRetValue configRetValue = new ConfigRetValue();
            configRetValue.f2924a = jSONObject2.optInt(ConfigConstants.CODE_PARAM_NAME, -1);
            configRetValue.f2925b = jSONObject2.optString(ConfigConstants.MESSAGE_PARAM_NAME);
            return configRetValue;
        } catch (JSONException unused) {
            throw new ConfigJSONConverterException("Incorrect structure of JSON string.\nDon't have required parameter: ret_code");
        }
    }

    public static class ConfigJSONConverterException extends Exception {
        ConfigJSONConverterException(String str) {
            super(str);
        }
    }

    private static class ConfigRetValue {

        /* JADX INFO: renamed from: a */
        int f2924a;

        /* JADX INFO: renamed from: b */
        String f2925b;

        private ConfigRetValue() {
        }
    }
}
