package com.amazon.identity.auth.device;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class o8 {
    public static String a(String str, String str2, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("public_code", str);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("code_pair", jSONObject);
        jSONObject2.put("access_token", str2);
        jSONObject2.put("actor_id", str3);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("auth_data", jSONObject2);
        return jSONObject3.toString();
    }
}
