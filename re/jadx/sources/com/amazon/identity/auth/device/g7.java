package com.amazon.identity.auth.device;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.amazon.identity.auth.device.actor.ActorManagerCommunication;
import com.amazon.identity.auth.device.api.ActorInfo;
import com.amazon.identity.auth.device.api.MAPActorManager;
import com.amazon.identity.mobi.common.javascript.AsyncJavaScriptCall;
import com.amazon.identity.mobi.common.javascript.JavaScriptBridgeCommon;
import com.amazon.identity.mobi.common.javascript.Promise;
import com.amazon.identity.mobi.common.utils.json.JSONUtils;
import com.eze.api.EzeAPIConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class g7 extends k6 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i6 f1807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final MAPActorManager f1808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f1809e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f1810f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final yb f1811g;

    /* JADX INFO: compiled from: DCP */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f1812a;

        /* JADX INFO: renamed from: com.amazon.identity.auth.device.g7$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DCP */
        public class C0209a implements yb.a<wa> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ JSONObject f1814a;

            public C0209a(JSONObject jSONObject) {
                this.f1814a = jSONObject;
            }

            @Override // com.amazon.identity.auth.device.yb.a
            public final void consume(wa waVar) {
                String string;
                wa waVar2 = waVar;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("isRegistered", waVar2.b());
                    if (waVar2.a() != null) {
                        jSONObject.put("sms", waVar2.a());
                    }
                    string = jSONObject.toString();
                } catch (JSONException unused) {
                    string = JavaScriptBridgeCommon.GENERAL_ERROR;
                }
                g7.this.loadCallbackFunction("mapJSCallback", this.f1814a.toString(), string);
            }
        }

        public a(String str) {
            this.f1812a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                JSONObject validJson = JSONUtils.getValidJson(this.f1812a);
                if (g7.this.f1811g == null) {
                    g7.this.loadCallbackFunction("mapJSCallback", validJson.toString(), JavaScriptBridgeCommon.NOT_SUPPORTED_ERROR);
                } else {
                    g7.this.f1811g.a(new C0209a(validJson));
                }
            } catch (JSONException unused) {
                g7.this.loadCallbackFunction("mapJSCallback", "\"Invalid JSON Input\"", JavaScriptBridgeCommon.INPUT_ERROR);
            }
        }
    }

    /* JADX INFO: compiled from: DCP */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f1816a;

        public b(String str) {
            this.f1816a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (g7.a(g7.this)) {
                g7.a(g7.this, this.f1816a);
            }
        }
    }

    /* JADX INFO: compiled from: DCP */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f1818a;

        public c(String str) {
            this.f1818a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (g7.d(g7.this)) {
                g7.d(g7.this, this.f1818a);
            }
        }
    }

    /* JADX INFO: compiled from: DCP */
    public class d implements AsyncJavaScriptCall {
        public d() {
        }

        @Override // com.amazon.identity.mobi.common.javascript.AsyncJavaScriptCall
        public final void run(JSONObject jSONObject, Promise promise, String str) {
            try {
                o7.b("MAPJavaScriptBridge", "MAPJavaScriptBridge getCurrentAppInfo method is called");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("appIdentifier", g7.this.f1809e.getPackageName());
                int i2 = q7.f2263f;
                jSONObject2.put("mapVersion", "20251216N");
                jSONObject2.put("platform", "Android");
                promise.setResult(jSONObject2.toString());
            } catch (JSONException unused) {
                promise.setResultWithError(JavaScriptBridgeCommon.INPUT_ERROR, "JSONException while parsing input");
            } catch (Exception unused2) {
                promise.setResultWithError(JavaScriptBridgeCommon.GENERAL_ERROR, "Exception occurred while calling API");
            }
        }
    }

    /* JADX INFO: compiled from: DCP */
    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f1821a;

        public e(String str) {
            this.f1821a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (g7.f(g7.this)) {
                g7.e(g7.this, this.f1821a);
            }
        }
    }

    /* JADX INFO: compiled from: DCP */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            g7.this.loadCallbackFunction("mapJSCallback", "{}", JavaScriptBridgeCommon.NOT_SUPPORTED_ERROR);
        }
    }

    /* JADX INFO: compiled from: DCP */
    public class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f1824a;

        /* JADX INFO: compiled from: DCP */
        public class a implements yb.a<zb> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ JSONObject f1826a;

            public a(JSONObject jSONObject) {
                this.f1826a = jSONObject;
            }

            @Override // com.amazon.identity.auth.device.yb.a
            public final void consume(zb zbVar) {
                String string;
                zb zbVar2 = zbVar;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("isSupported", zbVar2.b());
                    if (zbVar2.a() != null) {
                        jSONObject.put("appHash", zbVar2.a());
                    }
                    string = jSONObject.toString();
                } catch (JSONException unused) {
                    string = JavaScriptBridgeCommon.GENERAL_ERROR;
                }
                g7.this.loadCallbackFunction("mapJSCallback", this.f1826a.toString(), string);
            }
        }

        public g(String str) {
            this.f1824a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                JSONObject validJson = JSONUtils.getValidJson(this.f1824a);
                if (g7.this.f1811g == null) {
                    g7.this.loadCallbackFunction("mapJSCallback", validJson.toString(), JavaScriptBridgeCommon.NOT_SUPPORTED_ERROR);
                } else {
                    g7.this.f1811g.b(new a(validJson));
                }
            } catch (JSONException unused) {
                g7.this.loadCallbackFunction("mapJSCallback", "\"Invalid JSON Input\"", JavaScriptBridgeCommon.INPUT_ERROR);
            }
        }
    }

    public g7(WebView webView, yb ybVar) {
        super(webView, "MAPJavaScriptBridge");
        Context applicationContext = webView.getContext().getApplicationContext();
        this.f1809e = applicationContext;
        this.f1807c = new i6(applicationContext);
        this.f1808d = new MAPActorManager(applicationContext);
        this.f1810f = null;
        this.f1811g = ybVar;
    }

    public static void a(g7 g7Var, String str) {
        g7Var.getClass();
        try {
            JSONObject validJson = JSONUtils.getValidJson(str);
            String strOptString = validJson.optString("cid");
            String strOptString2 = validJson.optString("pid");
            g7Var.f1810f = strOptString2;
            String strOptString3 = validJson.optString(EzeAPIConstants.KEY_AUTH_CODE);
            o7.b("MAPJavaScriptBridge", "MAP JS bridge upgradeToken is called with callbackId: " + validJson.optString("callingId") + ", callback name: " + validJson.optString("callbackFunctionNameKey", "mapJSCallback"));
            o7.b("MAPJavaScriptBridge");
            Bundle bundle = new Bundle();
            bundle.putString("key_auth_code", strOptString3);
            bundle.putString("key_token_type", "token_type_oauth_refresh_token");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("returnValue", "MAP_Native_Acknowledged");
            g7Var.f1807c.a(strOptString, strOptString2, bundle, new h7(), new i7(g7Var, validJson, jSONObject));
        } catch (JSONException unused) {
            g7Var.loadCallbackFunction("mapJSCallback", "\"Invalid JSON Input\"", JavaScriptBridgeCommon.INPUT_ERROR);
        }
    }

    public static /* synthetic */ boolean a(g7 g7Var) {
        return g7Var.isAmazonDomain("upgradeToken");
    }

    public static void d(g7 g7Var, String str) {
        g7Var.getClass();
        try {
            JSONObject validJson = JSONUtils.getValidJson(str);
            ActorInfo actorInfo = new ActorInfo(validJson.optString("program"), validJson.optString("cid"), validJson.optString("pid"), validJson.optString("actor_type"));
            MAPActorManager.ActorSwitchMode actorSwitchMode = TextUtils.equals(validJson.optString(ActorManagerCommunication.SwitchActorAction.KEY_ACTOR_SWITCH_MODE), "Force") ? MAPActorManager.ActorSwitchMode.Force : MAPActorManager.ActorSwitchMode.Normal;
            o7.b("MAPJavaScriptBridge", "MAP JS bridge switchActor is called with callbackId: " + validJson.optString("callingId") + ", callback name: " + validJson.optString("callbackFunctionNameKey", "mapJSCallback"));
            g7Var.f1808d.switchActor(actorSwitchMode, actorInfo, new Bundle(), new j7());
        } catch (JSONException unused) {
            g7Var.loadCallbackFunction("mapJSCallback", "\"Invalid JSON Input\"", JavaScriptBridgeCommon.INPUT_ERROR);
        }
    }

    public static /* synthetic */ boolean d(g7 g7Var) {
        return g7Var.isAmazonDomain("switchActor");
    }

    public static void e(g7 g7Var, String str) {
        g7Var.getClass();
        try {
            o7.b("MAPJavaScriptBridge", "MAP JS bridge getMAPAndroidBridgeVersion is called");
            JSONObject validJson = JSONUtils.getValidJson(str);
            o7.b("MAPJavaScriptBridge", "MAP JS bridge getMAPAndroidBridgeVersion is called. callbackId: " + validJson.optString("callingId") + " , callback name: " + validJson.optString("callbackFunctionNameKey", "mapJSCallback"));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("mapJSVersion", "MAP_Android_1");
            g7Var.loadCallbackFunction("mapJSCallback", validJson.toString(), jSONObject.toString());
        } catch (JSONException unused) {
            g7Var.loadCallbackFunction("mapJSCallback", "\"Invalid JSON Input\"", JavaScriptBridgeCommon.INPUT_ERROR);
        }
    }

    public static /* synthetic */ boolean f(g7 g7Var) {
        return g7Var.isAmazonDomain("getMAPAndroidBridgeVersion");
    }

    public final String b() {
        return this.f1810f;
    }

    @JavascriptInterface
    public void getCurrentAppInfo(String str) {
        invoke("getCurrentAppInfo", str, new d());
    }

    @JavascriptInterface
    public void getCustomerInformationHint(String str) {
        invoke("getCustomerInformationHint", new f());
    }

    @JavascriptInterface
    public void getMAPAndroidBridgeVersion(String str) {
        pc.b(new e(str));
    }

    @JavascriptInterface
    public void isSmsRetrieverEnabled(String str) {
        invoke("isSmsRetrieverEnabled", new g(str));
    }

    @JavascriptInterface
    public void registerMAPSmsReceiver(String str) {
        invoke("registerMAPSmsReceiver", new a(str));
    }

    @JavascriptInterface
    public void switchActor(String str) {
        pc.b(new c(str));
    }

    @JavascriptInterface
    public void upgradeToken(String str) {
        pc.b(new b(str));
    }
}
