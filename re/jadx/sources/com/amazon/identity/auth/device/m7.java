package com.amazon.identity.auth.device;

import com.amazon.identity.mobi.common.javascript.Promise;
import com.google.android.gms.tasks.OnFailureListener;
import org.json.JSONObject;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
final class m7 implements OnFailureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Promise f2089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ JSONObject f2090b;

    public m7(Promise promise, JSONObject jSONObject) {
        this.f2089a = promise;
        this.f2090b = jSONObject;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        o7.a("MAPJavaScriptBridgeV2", "Call to checkIsUVPAAvailable failed with onFailure", exc);
        this.f2089a.setResult(this.f2090b.toString());
    }
}
