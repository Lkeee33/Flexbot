package com.amazon.identity.auth.device;

import android.accounts.IAccountAuthenticatorResponse;
import android.os.Bundle;
import android.os.RemoteException;
import com.amazon.identity.auth.device.api.Callback;
import com.amazon.identity.auth.device.api.MAPError;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
final class f extends IAccountAuthenticatorResponse.Stub {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Callback f1556a;

    public f(Callback callback) {
        this.f1556a = callback;
    }

    @Override // android.accounts.IAccountAuthenticatorResponse
    public final void onError(int i2, String str) throws RemoteException {
        a0.a(this.f1556a, MAPError.CommonError.INTERNAL_ERROR, str, i2, str);
    }

    @Override // android.accounts.IAccountAuthenticatorResponse
    public final void onRequestContinued() throws RemoteException {
    }

    @Override // android.accounts.IAccountAuthenticatorResponse
    public final void onResult(Bundle bundle) throws RemoteException {
        Callback callback = this.f1556a;
        int i2 = a0.f1005b;
        if (callback == null) {
            return;
        }
        if (bundle != null && (bundle.containsKey("com.amazon.dcp.sso.ErrorCode") || bundle.containsKey("errorCode") || bundle.containsKey(MAPError.KEY_ERROR_CODE))) {
            callback.onError(bundle);
        } else {
            callback.onSuccess(bundle);
        }
    }
}
