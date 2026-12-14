package com.amazon.identity.auth.device;

import android.accounts.AccountManagerCallback;
import android.accounts.AccountManagerFuture;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import com.amazon.identity.auth.device.api.Callback;
import com.amazon.identity.auth.device.api.MAPError;
import java.io.IOException;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public abstract class m<T> implements AccountManagerCallback<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Callback f2076a;

    public m(Callback callback) {
        this.f2076a = callback;
    }

    public abstract void a(Callback callback, T t2);

    @Override // android.accounts.AccountManagerCallback
    public final void run(AccountManagerFuture<T> accountManagerFuture) {
        String message;
        MAPError.CommonError commonError;
        MAPError.CommonError commonError2;
        int i2;
        MAPError.CommonError commonError3 = MAPError.CommonError.NETWORK_ERROR;
        try {
            a(this.f2076a, accountManagerFuture.getResult());
        } catch (AuthenticatorException e2) {
            message = e2.getMessage();
            commonError = MAPError.CommonError.INVALID_RESPONSE;
            MAPError.CommonError commonError4 = commonError;
            i2 = 5;
            commonError2 = commonError4;
            a0.a(this.f2076a, commonError2, message, i2, message);
        } catch (OperationCanceledException e3) {
            message = e3.getMessage();
            commonError2 = MAPError.CommonError.OPERATION_CANCELLED;
            i2 = 4;
            a0.a(this.f2076a, commonError2, message, i2, message);
        } catch (IOException e4) {
            message = e4.getMessage();
            t7.a("NetworkError12:AccountManagerCallbackAdapter");
            commonError2 = MAPError.CommonError.NETWORK_ERROR;
            i2 = 3;
            a0.a(this.f2076a, commonError2, message, i2, message);
        } catch (IllegalArgumentException e5) {
            message = e5.getMessage();
            commonError = MAPError.CommonError.INVALID_RESPONSE;
            MAPError.CommonError commonError5 = commonError;
            i2 = 5;
            commonError2 = commonError5;
            a0.a(this.f2076a, commonError2, message, i2, message);
        }
    }
}
