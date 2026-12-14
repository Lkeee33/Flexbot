package com.amazon.identity.auth.device;

import android.net.Uri;
import android.os.Bundle;
import com.amazon.identity.auth.device.api.Callback;
import com.amazon.identity.auth.device.api.CustomerAttributeStore;
import com.amazon.identity.auth.device.api.MAPError;
import com.amazon.identity.auth.device.framework.RemoteMAPException;
import com.amazon.rabbitkirchhoff.locationcadence.LocationCadenceMessageParser;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class d3 implements z3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Uri f1436d = Uri.parse("content://amazon_customer_attribute_store");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Uri f1437e = Uri.parse("content://amazon_customer_attribute_store_directboot");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final List<String> f1438f = Arrays.asList("bundle_value");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ub f1439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final da f1440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final rb f1441c;

    public d3(ub ubVar) {
        this(ubVar, (da) ubVar.getSystemService("sso_platform"), new rb(ubVar));
    }

    public d3(ub ubVar, da daVar, rb rbVar) {
        this.f1439a = ubVar;
        this.f1440b = daVar;
        this.f1441c = rbVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bundle a(JSONObject jSONObject) throws RemoteMAPException {
        String string = jSONObject.toString();
        if (!this.f1440b.l()) {
            this.f1439a.getPackageName();
            jSONObject.optString("key");
            o7.b("CentralCustomerAttributeStoreCommunication");
            rb rbVar = this.f1441c;
            Uri uri = f1436d;
            return (Bundle) rbVar.a(uri, new c3(uri, string));
        }
        o7.b("CentralCustomerAttributeStoreCommunication", this.f1439a.getPackageName() + " try get customer attribute in direct mode for " + jSONObject.optString("key"));
        rb rbVar2 = this.f1441c;
        Uri uri2 = f1437e;
        return (Bundle) rbVar2.a(uri2, new c3(uri2, string));
    }

    public static JSONObject a(d3 d3Var, String str, String str2, String str3, Bundle bundle, EnumSet enumSet) {
        d3Var.getClass();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(LocationCadenceMessageParser.KEY_COMMAND, str);
            jSONObject.put("directedId", str2);
            jSONObject.put("key", str3);
            jSONObject.put("bundleInfo", l9.a(bundle));
            if (enumSet != null) {
                jSONObject.put("getOptions", CustomerAttributeStore.GetAttributeOptions.serializeList(enumSet));
            }
            return jSONObject;
        } catch (JSONException e2) {
            o7.a("CentralCustomerAttributeStoreCommunication", "Error creating Customer Attribute IPC Command", e2);
            return null;
        }
    }

    @Override // com.amazon.identity.auth.device.z3
    public final Bundle a(String str, String str2) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            jSONObject.put(LocationCadenceMessageParser.KEY_COMMAND, "peekAttribute");
            jSONObject.put("directedId", str);
            jSONObject.put("key", str2);
            jSONObject.put("bundleInfo", l9.a((Bundle) null));
        } catch (JSONException e2) {
            o7.a("CentralCustomerAttributeStoreCommunication", "Error creating Customer Attribute IPC Command", e2);
            jSONObject = null;
        }
        if (jSONObject == null) {
            o7.a("CentralCustomerAttributeStoreCommunication", "Failed to construct peek attribute command");
            return null;
        }
        try {
            Bundle bundleA = a(jSONObject);
            return bundleA == null ? v1.a(MAPError.AttributeError.GET_ATTRIBUTE_FAILED, "CustomerAttributeStore returned null", 4, "CustomerAttributeStore returned null") : bundleA;
        } catch (RemoteMAPException e3) {
            o7.a("CentralCustomerAttributeStoreCommunication", "Failed to call peekAttribute", e3);
            return v1.a(MAPError.AttributeError.GET_ATTRIBUTE_FAILED, "Failed to call peekAttribute", 4, "Failed to call peekAttribute");
        }
    }

    @Override // com.amazon.identity.auth.device.z3
    public final x2 a(String str, String str2, Callback callback, Bundle bundle, EnumSet enumSet, wc wcVar) {
        x2 x2Var = new x2(callback);
        pc.c(new a3(this, str, str2, bundle, enumSet, x2Var));
        return x2Var;
    }

    @Override // com.amazon.identity.auth.device.z3
    public final x2 a(String str, String str2, String str3, Callback callback) {
        x2 x2Var = new x2(callback);
        pc.c(new b3(this, str2, str3, str, x2Var));
        return x2Var;
    }
}
