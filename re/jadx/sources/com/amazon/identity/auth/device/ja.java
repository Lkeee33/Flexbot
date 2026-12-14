package com.amazon.identity.auth.device;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.annotation.VisibleForTesting;
import com.amazon.identity.auth.device.api.MAPAccountManager;
import com.amazon.identity.auth.device.api.MAPActorManager;
import com.amazon.identity.auth.device.api.MAPError;
import com.amazon.identity.auth.device.api.MAPErrorCallbackHelper;
import com.amazon.identity.auth.device.api.SigninOption;
import com.amazon.identity.auth.device.callback.RemoteCallbackWrapper;
import com.amazon.identity.mobi.common.javascript.AsyncJavaScriptCall;
import com.amazon.identity.mobi.common.javascript.JavaScriptBridgeErrorConstants;
import com.amazon.identity.mobi.common.javascript.Promise;
import com.amazon.rabbit.android.react.NativeModuleInitializer$$ExternalSyntheticLambda42;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class ja extends l6 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MAPActorManager f1967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MAPAccountManager f1968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f1969e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Bundle f1970f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final RemoteCallbackWrapper f1971g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Activity f1972h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Runnable f1973i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f1974j;

    /* JADX INFO: compiled from: DCP */
    public class a implements AsyncJavaScriptCall {
        public a() {
        }

        @Override // com.amazon.identity.mobi.common.javascript.AsyncJavaScriptCall
        public final void run(JSONObject jSONObject, Promise promise, String str) {
            o7.b("ProfilePickerJavaScriptBridge", "profileSelected invoked");
            ja.this.a(jSONObject);
        }
    }

    /* JADX INFO: compiled from: DCP */
    public class b implements AsyncJavaScriptCall {
        public b() {
        }

        @Override // com.amazon.identity.mobi.common.javascript.AsyncJavaScriptCall
        public final void run(JSONObject jSONObject, Promise promise, String str) {
            Bundle errorBundle;
            try {
                String string = jSONObject.getString("errorMessage");
                o7.b("ProfilePickerJavaScriptBridge", "profilePickerDidFailToLoad invoked. Profile Picker failed to load with error: " + string);
                errorBundle = MAPErrorCallbackHelper.getErrorBundle(MAPError.CommonError.SERVER_ERROR, string);
            } catch (JSONException e2) {
                o7.a("ProfilePickerJavaScriptBridge", "Failed to parse error in profilePickerDidFailToLoad json response: " + e2);
                errorBundle = MAPErrorCallbackHelper.getErrorBundle(MAPError.CommonError.PARSE_ERROR, "JSONException occurred in profilePickerDidFailToLoad");
            }
            ja.a(ja.this, errorBundle);
        }
    }

    /* JADX INFO: compiled from: DCP */
    public class c implements AsyncJavaScriptCall {
        public c() {
        }

        @Override // com.amazon.identity.mobi.common.javascript.AsyncJavaScriptCall
        public final void run(JSONObject jSONObject, Promise promise, String str) {
            o7.b("ProfilePickerJavaScriptBridge", "getCurrentActorInformation invoked");
            ja jaVar = ja.this;
            jaVar.a(jaVar.f1969e, promise);
        }
    }

    public ja(WebView webView, Bundle bundle, Activity activity, RemoteCallbackWrapper remoteCallbackWrapper, Runnable runnable) {
        super(webView, "ProfilePickerJavaScriptBridge");
        Context applicationContext = webView.getContext().getApplicationContext();
        this.f1967c = new MAPActorManager(applicationContext);
        this.f1968d = new MAPAccountManager(applicationContext);
        this.f1969e = bundle.getString("actor_mapping");
        this.f1972h = activity;
        this.f1971g = remoteCallbackWrapper;
        this.f1973i = runnable;
        this.f1970f = a(bundle);
    }

    private Bundle a(Bundle bundle) {
        if (bundle == null) {
            return new Bundle();
        }
        Bundle bundle2 = bundle.getBundle("authenticationResult");
        if (bundle2 != null) {
            this.f1974j = true;
            return bundle2;
        }
        this.f1974j = false;
        return bundle;
    }

    public static void a(ja jaVar, Bundle bundle) {
        jaVar.getClass();
        pc.a(new la(jaVar, bundle));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2) {
        MAPActorManager mAPActorManager = this.f1967c;
        String string = this.f1970f.getString("com.amazon.dcp.sso.property.account.acctId");
        if (TextUtils.isEmpty(string)) {
            string = this.f1968d.getAccount();
        }
        Bundle actorMapping = mAPActorManager.setActorMapping(string, str, str2);
        if (actorMapping.getInt("result_code") != 1) {
            o7.a("ProfilePickerJavaScriptBridge", "Set actor for mapping failed: " + actorMapping.getString(MAPActorManager.KEY_ERROR_MESSAGE));
            pc.a(new la(this, actorMapping));
            return;
        }
        o7.b("ProfilePickerJavaScriptBridge", "Set actor for mapping succeeds.");
        if (!this.f1974j) {
            pc.a(new ma(this, actorMapping));
        } else {
            this.f1970f.putBundle(MAPAccountManager.PROFILE_PICKER_RESULT_BUNDLE_KEY, actorMapping);
            pc.a(new ma(this, this.f1970f));
        }
    }

    public static void i(ja jaVar) {
        jaVar.f1972h.runOnUiThread(new oa(jaVar));
        jaVar.f1967c = null;
        jaVar.f1968d = null;
        jaVar.f1972h = null;
        jaVar.f1973i = null;
    }

    @VisibleForTesting
    public final void a(String str, Promise promise) {
        MAPActorManager mAPActorManager = this.f1967c;
        String string = this.f1970f.getString("com.amazon.dcp.sso.property.account.acctId");
        if (TextUtils.isEmpty(string)) {
            string = this.f1968d.getAccount();
        }
        Bundle actorForMapping = mAPActorManager.getActorForMapping(string, str);
        if (actorForMapping.getInt("result_code") != 1) {
            String string2 = actorForMapping.getString(MAPActorManager.KEY_ERROR_MESSAGE);
            NativeModuleInitializer$$ExternalSyntheticLambda42.m("Failed to get actor mapping with error: ", string2, "ProfilePickerJavaScriptBridge");
            promise.setResultWithError(JavaScriptBridgeErrorConstants.GENERAL_ERROR.toString(), "An error occurred when calling getActorMapping: " + string2);
            return;
        }
        String string3 = actorForMapping.getString("actor_id");
        o7.b("ProfilePickerJavaScriptBridge", "Get actor for mapping succeeds.");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("actorId", string3);
            promise.setResult(jSONObject.toString());
        } catch (JSONException unused) {
            promise.setResultWithError(JavaScriptBridgeErrorConstants.GENERAL_ERROR.toString(), "JSONException while creating result");
        }
    }

    @VisibleForTesting
    public final void a(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("actorId");
            if (!jSONObject.optBoolean("requiresAuthentication", false)) {
                a(string, this.f1969e);
                return;
            }
            o7.b("ProfilePickerJavaScriptBridge", "Re-authentication is required");
            Bundle bundle = this.f1970f;
            String string2 = bundle.getString("com.amazon.dcp.sso.property.account.acctId");
            if (TextUtils.isEmpty(string2)) {
                string2 = this.f1968d.getAccount();
            }
            bundle.putString("com.amazon.dcp.sso.property.account.acctId", string2);
            this.f1968d.authenticateAccountWithUI(this.f1972h, SigninOption.WebviewConfirmCredentials, this.f1970f, new ka(this, string));
        } catch (JSONException e2) {
            o7.a("ProfilePickerJavaScriptBridge", "profileSelected failed with exception: ", e2);
            pc.a(new la(this, MAPErrorCallbackHelper.getErrorBundle(MAPError.CommonError.PARSE_ERROR, "JSONException occurred while handling profileSelected")));
        }
    }

    @JavascriptInterface
    public void getCurrentActorInformation(String str) {
        invokeWithEncoding("AndroidJavaScriptBridge", "getCurrentActorInformation", str, new c());
    }

    @JavascriptInterface
    public void profilePickerDidFailToLoad(String str) {
        invokeWithEncoding("AndroidJavaScriptBridge", "profilePickerDidFailToLoad", str, new b());
    }

    @JavascriptInterface
    public void profileSelected(String str) {
        invokeWithEncoding("AndroidJavaScriptBridge", "profileSelected", str, new a());
    }
}
