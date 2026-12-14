package com.amazon.identity.auth.device;

import android.os.Build;
import android.text.TextUtils;
import com.amazon.identity.auth.device.token.CentralTokenManagementCommunication;
import com.amazon.rabbit.android.delivery.util.StandardDeliveryMetrics;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class i9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashMap f1918c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f1919d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f1920e;

    public final h9 a() {
        LinkedList linkedList = new LinkedList();
        if (TextUtils.isEmpty(this.f1916a)) {
            linkedList.add("AccessToken");
        }
        if (TextUtils.isEmpty(this.f1917b)) {
            linkedList.add("CookieDomain");
        }
        if (!linkedList.isEmpty()) {
            o7.a("com.amazon.identity.auth.device.i9", "Missing arguments for Panda: " + TextUtils.join(",", linkedList));
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("access_token", this.f1916a);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("bearer", jSONObject2);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put(CentralTokenManagementCommunication.GetTokenForActorCommand.KEY_TOKEN_TYPE, "bearer");
            JSONArray jSONArray = new JSONArray();
            for (Map.Entry entry : this.f1918c.entrySet()) {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put(StandardDeliveryMetrics.NAME, entry.getKey());
                jSONObject5.put("Value", entry.getValue());
                jSONArray.put(jSONObject5);
            }
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("domain", this.f1917b);
            jSONObject6.put("existing_cookies", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(jSONObject6);
            JSONObject jSONObject7 = new JSONObject();
            jSONObject7.put(CentralTokenManagementCommunication.GetTokenForActorCommand.KEY_TOKEN_TYPE, "website_cookies");
            jSONObject7.put("website_cookies", jSONArray2);
            JSONArray jSONArray3 = new JSONArray();
            jSONArray3.put(jSONObject4);
            jSONArray3.put(jSONObject7);
            jSONObject.put("source_tokens", jSONObject3);
            jSONObject.put("requested_token_types", jSONArray3);
            jSONObject.put("device_hw_version", Build.MODEL);
            jSONObject.put("device_os_version", Build.FINGERPRINT);
            jSONObject.put("device_sdk_version", Integer.toString(Build.VERSION.SDK_INT));
            jSONObject.put("device_os_name", "android");
            jSONObject.putOpt("app_name", this.f1919d);
            jSONObject.putOpt("app_version", this.f1920e);
            return new h9(jSONObject);
        } catch (JSONException e2) {
            o7.a("com.amazon.identity.auth.device.i9", "Error creating JSON request: " + e2.getMessage());
            return null;
        }
    }

    public final i9 a(String str) {
        this.f1916a = str;
        return this;
    }

    public final void a(String str, String str2) {
        this.f1918c.put(str, str2);
    }

    public final void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f1919d = str;
    }

    public final i9 c(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f1920e = str;
        }
        return this;
    }

    public final i9 d(String str) {
        this.f1917b = str;
        return this;
    }
}
