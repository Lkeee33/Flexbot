package com.amazon.identity.auth.device;

import android.accounts.AccountManagerFuture;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import android.os.Bundle;
import com.amazon.identity.auth.device.api.MAPCallbackErrorException;
import com.amazon.identity.auth.device.api.MAPFuture;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public abstract class o<T> implements MAPFuture<Bundle> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AccountManagerFuture<T> f2155a;

    public o(AccountManagerFuture<T> accountManagerFuture) {
        this.f2155a = accountManagerFuture;
    }

    @Override // com.amazon.identity.auth.device.api.MAPFuture
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Bundle get() throws ExecutionException, MAPCallbackErrorException, InterruptedException {
        try {
            return a(this.f2155a.getResult());
        } catch (AuthenticatorException e2) {
            o7.d("AccountManagerFutureAdapter", "AccountManager request failed because of AuthenticatorException: " + e2.getMessage());
            throw new ExecutionException(e2);
        } catch (OperationCanceledException e3) {
            o7.d("AccountManagerFutureAdapter", "AccountManager request failed because of OperationCanceledException: " + e3.getMessage());
            throw new ExecutionException(e3);
        } catch (IOException e4) {
            o7.d("AccountManagerFutureAdapter", "AccountManager request failed because of IOException: " + e4.getMessage());
            throw new ExecutionException(e4);
        }
    }

    @Override // com.amazon.identity.auth.device.api.MAPFuture
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Bundle get(long j2, TimeUnit timeUnit) throws ExecutionException, MAPCallbackErrorException, InterruptedException, TimeoutException {
        try {
            return a(this.f2155a.getResult(j2, timeUnit));
        } catch (AuthenticatorException e2) {
            o7.d("AccountManagerFutureAdapter", "AccountManager request failed because of AuthenticatorException: " + e2.getMessage());
            throw new ExecutionException(e2);
        } catch (OperationCanceledException e3) {
            o7.d("AccountManagerFutureAdapter", "AccountManager request failed because of OperationCanceledException: " + e3.getMessage());
            throw new ExecutionException(e3);
        } catch (IOException e4) {
            o7.d("AccountManagerFutureAdapter", "AccountManager request failed because of IOException: " + e4.getMessage());
            throw new ExecutionException(e4);
        }
    }

    public abstract Bundle a(T t2) throws MAPCallbackErrorException;
}
