package com.amazon.identity.auth.device.token;

import android.accounts.AccountManagerCallback;
import android.accounts.AccountManagerFuture;
import android.os.Bundle;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
final class k implements AccountManagerCallback<Bundle> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AccountManagerCallback f2719a;

    /* JADX INFO: compiled from: DCP */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AccountManagerFuture f2720a;

        public a(AccountManagerFuture accountManagerFuture) {
            this.f2720a = accountManagerFuture;
        }

        @Override // java.lang.Runnable
        public final void run() {
            k.this.f2719a.run(this.f2720a);
        }
    }

    public k(AccountManagerCallback accountManagerCallback) {
        this.f2719a = accountManagerCallback;
    }

    @Override // android.accounts.AccountManagerCallback
    public final void run(AccountManagerFuture<Bundle> accountManagerFuture) {
        j.f2707g.execute(new a(accountManagerFuture));
    }
}
