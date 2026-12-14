package com.amazon.identity.auth.device;

import android.accounts.AccountAuthenticatorResponse;
import android.os.Parcel;
import com.amazon.identity.auth.device.api.Callback;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class g {
    public static AccountAuthenticatorResponse a(Callback callback) {
        f fVar = new f(callback);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeStrongBinder(fVar.asBinder());
        parcelObtain.setDataPosition(0);
        return new AccountAuthenticatorResponse(parcelObtain);
    }
}
