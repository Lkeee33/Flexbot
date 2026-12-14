package com.amazon.rabbit.android.data.gateway.translators;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import javax.inject.Inject;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class JSONHelper {
    @Inject
    public JSONHelper() {
    }

    public JSONObject getJSONObject(JSONObject jSONObject, String str) throws JSONException {
        if (jSONObject.isNull(str)) {
            throw new JSONException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Mapping null for ", str));
        }
        return jSONObject.getJSONObject(str);
    }

    public String getString(JSONObject jSONObject, String str) throws JSONException {
        if (jSONObject.isNull(str)) {
            throw new JSONException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Mapping null for ", str));
        }
        return jSONObject.getString(str);
    }

    public String optString(JSONObject jSONObject, String str) {
        return jSONObject.isNull(str) ? "" : jSONObject.optString(str);
    }

    public String optStringWithFallback(JSONObject jSONObject, String str, String str2) {
        return jSONObject.isNull(str) ? str2 : jSONObject.optString(str);
    }
}
