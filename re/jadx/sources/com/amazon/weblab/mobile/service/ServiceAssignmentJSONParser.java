package com.amazon.weblab.mobile.service;

import android.util.Log;
import com.amazon.weblab.mobile.utils.Constants;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes18.dex */
class ServiceAssignmentJSONParser {
    private static final String ALLOCATION_VERSION = "AllocationVersion";
    private static final String ASSIGNMENTS = "Assignments";
    private static final String INVALID_WEBLABS = "InvalidWeblabs";
    private static final String MAY_TRIGGER = "MayTrigger";
    private static final String TREATMENT = "Treatment";

    public static Map<String, ServiceAssignment> parse(String str, String str2) throws IOException {
        if (str == null) {
            return Collections.EMPTY_MAP;
        }
        try {
            HashMap map = new HashMap();
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = jSONObject.getJSONObject(INVALID_WEBLABS);
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String string = jSONObject2.getString(next);
                map.put(next, new ServiceAssignment(next, null, null, false));
                Log.e(Constants.TAG, "[ERROR] Invalid weblab detected: " + next + " - " + string);
            }
            JSONObject jSONObject3 = jSONObject.getJSONObject(ASSIGNMENTS);
            Iterator<String> itKeys2 = jSONObject3.keys();
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                map.put(next2, unwrapAssignment(next2, jSONObject3.getJSONObject(next2)));
            }
            return map;
        } catch (JSONException e2) {
            throw new IOException("Error parsing JSON.", e2);
        }
    }

    private static ServiceAssignment unwrapAssignment(String str, JSONObject jSONObject) throws JSONException {
        String string = null;
        String string2 = (!jSONObject.has(ALLOCATION_VERSION) || jSONObject.isNull(ALLOCATION_VERSION)) ? null : jSONObject.get(ALLOCATION_VERSION).toString();
        if (jSONObject.has(TREATMENT) && !jSONObject.isNull(TREATMENT)) {
            string = jSONObject.get(TREATMENT).toString();
        }
        return new ServiceAssignment(str, string, string2, jSONObject.getBoolean(MAY_TRIGGER));
    }
}
