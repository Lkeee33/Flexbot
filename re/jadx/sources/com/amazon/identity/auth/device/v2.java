package com.amazon.identity.auth.device;

import a.F$$ExternalSyntheticOutline3;
import android.os.Bundle;
import com.amazon.identity.auth.device.api.DefaultCallback;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
final class v2 extends DefaultCallback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f2871b;

    public v2(String str) {
        this.f2871b = str;
    }

    @Override // com.amazon.identity.auth.device.api.DefaultCallback, com.amazon.identity.auth.device.api.Callback
    public final void onError(Bundle bundle) {
        int i2 = bundle.getInt("com.amazon.dcp.sso.ErrorCode");
        String string = bundle.getString("com.amazon.dcp.sso.ErrorMessage");
        StringBuilder sb = new StringBuilder("Error while deregistering account in ");
        F$$ExternalSyntheticOutline3.m(i2, this.f2871b, " flow. ErrorCode:", " ErrorMessage:", sb);
        sb.append(string);
        o7.b("CBLLogic", sb.toString());
    }

    @Override // com.amazon.identity.auth.device.api.DefaultCallback, com.amazon.identity.auth.device.api.Callback
    public final void onSuccess(Bundle bundle) {
        o7.b("CBLLogic", "Successfully completed deregistering account in " + this.f2871b + " flow");
    }
}
