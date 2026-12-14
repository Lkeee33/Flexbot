package com.amazon.identity.auth.device;

import android.os.Bundle;
import org.json.JSONObject;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
final class i7 extends com.amazon.identity.auth.device.token.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ JSONObject f1912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ JSONObject f1913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ g7 f1914c;

    public i7(g7 g7Var, JSONObject jSONObject, JSONObject jSONObject2) {
        this.f1914c = g7Var;
        this.f1912a = jSONObject;
        this.f1913b = jSONObject2;
    }

    @Override // com.amazon.identity.auth.device.token.d
    public final void finish(Bundle bundle) {
        this.f1914c.loadCallbackFunction("mapJSCallback", this.f1912a.toString(), this.f1913b.toString());
    }
}
