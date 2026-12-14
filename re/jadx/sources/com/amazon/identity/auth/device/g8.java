package com.amazon.identity.auth.device;

import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.annotation.VisibleForTesting;
import com.amazon.identity.auth.device.api.MAPAccountManager;
import com.amazon.identity.mobi.common.javascript.AsyncJavaScriptCall;
import com.amazon.identity.mobi.common.javascript.JavaScriptBridgeCommon;
import com.amazon.identity.mobi.common.javascript.Promise;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class g8 extends l6 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bundle f1828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Runnable f1829d;

    /* JADX INFO: compiled from: DCP */
    public class a implements AsyncJavaScriptCall {
        public a() {
        }

        @Override // com.amazon.identity.mobi.common.javascript.AsyncJavaScriptCall
        public final void run(JSONObject jSONObject, Promise promise, String str) {
            o7.b("NavigationJavaScriptBridge", "cancelWithNavigationUrl invoked");
            g8.this.a(promise, jSONObject);
        }
    }

    public g8(WebView webView, Bundle bundle, Runnable runnable) {
        super(webView, "NavigationJavaScriptBridge");
        this.f1829d = runnable;
        this.f1828c = bundle;
    }

    @VisibleForTesting
    public final void a(Promise promise, JSONObject jSONObject) {
        if (this.f1828c == null) {
            return;
        }
        try {
            String string = jSONObject.getString("navigateToUrl");
            if (TextUtils.isEmpty(string)) {
                o7.b("NavigationJavaScriptBridge", "Navigate to url is empty");
            } else {
                this.f1828c.putString(MAPAccountManager.CANCEL_WITH_NAVIGATION_URL_BUNDLE_KEY, string);
                pc.a(new h8(this));
            }
        } catch (JSONException e2) {
            o7.a("NavigationJavaScriptBridge", "cancelWithNavigationUrl failed with exception: ", e2);
            promise.setResultWithError(JavaScriptBridgeCommon.GENERAL_ERROR, "JSONException occurred while retrieving navigate to URL");
        }
    }

    @JavascriptInterface
    public void cancelWithNavigationUrl(String str) {
        invokeWithEncoding("IDENTITY_MOBILE_NAVIGATION", MAPAccountManager.CANCEL_WITH_NAVIGATION_URL_BUNDLE_KEY, str, new a());
    }
}
