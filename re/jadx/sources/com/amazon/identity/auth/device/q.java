package com.amazon.identity.auth.device;

import android.accounts.Account;
import android.accounts.AccountManagerCallback;
import android.accounts.AccountManagerFuture;
import android.os.Bundle;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
final class q implements AccountManagerCallback<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Account f2225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f2226b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Bundle f2227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ s.b f2228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ s f2229e;

    public q(s sVar, Account account, Bundle bundle, s.b bVar) {
        this.f2229e = sVar;
        this.f2225a = account;
        this.f2227c = bundle;
        this.f2228d = bVar;
    }

    @Override // android.accounts.AccountManagerCallback
    public final void run(AccountManagerFuture<Boolean> accountManagerFuture) {
        synchronized (s.f2343c) {
            try {
                ba baVarC = t7.c("AccountManagerWrapper", "addAccountExplicitly");
                boolean zAddAccountExplicitly = this.f2229e.f2344a.addAccountExplicitly(this.f2225a, this.f2226b, this.f2227c);
                baVarC.a();
                if (zAddAccountExplicitly) {
                    ((s.c) this.f2228d).a();
                } else {
                    ((s.c) this.f2228d).b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
