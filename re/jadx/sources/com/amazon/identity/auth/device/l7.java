package com.amazon.identity.auth.device;

import com.amazon.identity.mobi.common.javascript.Promise;
import com.google.android.gms.tasks.OnSuccessListener;
import org.json.JSONObject;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
final class l7 implements OnSuccessListener<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ JSONObject f2065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Promise f2066b;

    public l7(Promise promise, JSONObject jSONObject) {
        this.f2065a = jSONObject;
        this.f2066b = promise;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Boolean bool) {
        Boolean bool2 = bool;
        try {
            try {
                o7.b("MAPJavaScriptBridgeV2", "checkIsUVPAAvailable onSuccess called with result " + bool2.toString());
                this.f2065a.getJSONObject("platformInfo").put("isUserVerifyingPlatformAuthenticatorAvailable", bool2.booleanValue());
            } catch (Exception e2) {
                o7.a("MAPJavaScriptBridgeV2", "checkIsUVPAAvailable onSuccess called with error", e2);
            }
        } finally {
            this.f2066b.setResult(this.f2065a.toString());
        }
    }
}
