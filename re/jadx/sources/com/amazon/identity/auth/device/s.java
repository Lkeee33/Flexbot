package com.amazon.identity.auth.device;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AccountManagerCallback;
import android.accounts.AccountManagerFuture;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import com.amazon.identity.auth.device.utils.AccountConstants;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object[] f2343c = new Object[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AccountManager f2344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x f2345b;

    /* JADX INFO: compiled from: DCP */
    public static class a<T> implements AccountManagerCallback<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AccountManagerCallback<T> f2346a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ba f2347b;

        public a(AccountManagerCallback<T> accountManagerCallback, ba baVar) {
            this.f2346a = accountManagerCallback;
            this.f2347b = baVar;
        }

        @Override // android.accounts.AccountManagerCallback
        public final void run(AccountManagerFuture<T> accountManagerFuture) {
            this.f2347b.a();
            AccountManagerCallback<T> accountManagerCallback = this.f2346a;
            if (accountManagerCallback != null) {
                accountManagerCallback.run(accountManagerFuture);
            }
        }
    }

    /* JADX INFO: compiled from: DCP */
    public interface b {
    }

    /* JADX INFO: compiled from: DCP */
    public static class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CountDownLatch f2348a = new CountDownLatch(1);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f2349b = false;

        public final void a() {
            this.f2349b = true;
            this.f2348a.countDown();
        }

        public final void b() {
            this.f2349b = false;
            this.f2348a.countDown();
        }

        public final boolean c() {
            try {
                this.f2348a.await();
            } catch (InterruptedException unused) {
                o7.a("AccountManagerWrapper", "Interrupted waiting for defensive remove account.");
            }
            return this.f2349b;
        }
    }

    public s() {
        this.f2344a = null;
        this.f2345b = null;
    }

    private s(Context context, AccountManager accountManager) {
        this.f2344a = accountManager;
        this.f2345b = new x(context);
    }

    public static s a(Context context) {
        return new s(context, AccountManager.get(context));
    }

    public final AccountManagerFuture<Boolean> a(Account account, AccountManagerCallback<Boolean> accountManagerCallback, boolean z2) {
        x xVar;
        g4.a("removeAccount");
        if (this.f2344a == null) {
            return null;
        }
        if (z2 && (xVar = this.f2345b) != null) {
            xVar.a(account);
        }
        return this.f2344a.removeAccount(account, new a(accountManagerCallback, t7.c("AccountManagerWrapper", "removeAccount")), pc.a());
    }

    public final AccountManagerFuture a(Account account, String str, AccountManagerCallback accountManagerCallback) {
        g4.a("getAuthToken");
        if (this.f2344a == null) {
            return null;
        }
        return this.f2344a.getAuthToken(account, str, (Bundle) null, (Activity) null, new a(accountManagerCallback, t7.c("AccountManagerWrapper", "getAuthToken")), (Handler) null);
    }

    public final AccountManagerFuture a(Account account, String str, Bundle bundle, cc ccVar) {
        g4.a("updateCredentials");
        if (this.f2344a == null) {
            return null;
        }
        return this.f2344a.updateCredentials(account, str, bundle, null, new a(ccVar, t7.c("AccountManagerWrapper", "updateCredentials")), null);
    }

    public final String a(Account account, String str) {
        g4.a("getUserData");
        if (this.f2344a == null || !a(account)) {
            return null;
        }
        ba baVarC = t7.c("AccountManagerWrapper", "getUserData");
        try {
            return this.f2344a.getUserData(account, str);
        } finally {
            baVarC.a();
        }
    }

    public final void a(Account account, String str, String str2) {
        g4.a("setAuthToken");
        if (this.f2344a == null) {
            return;
        }
        ba baVarC = t7.c("AccountManagerWrapper", "setAuthToken");
        try {
            this.f2344a.setAuthToken(account, str, str2);
        } finally {
            baVarC.a();
        }
    }

    public final void a(Bundle bundle, cc ccVar) {
        g4.a("addAccount");
        this.f2344a.addAccount(AccountConstants.AMAZON_ACCOUNT_TYPE, null, null, bundle, null, new a(ccVar, t7.c("AccountManagerWrapper", "addAccount")), null);
    }

    @SuppressLint({"MissingPermission"})
    public final void a(String str, String str2) {
        g4.a("invalidateAuthToken");
        if (this.f2344a == null) {
            return;
        }
        ba baVarC = t7.c("AccountManagerWrapper", "invalidateAuthToken");
        try {
            this.f2344a.invalidateAuthToken(str, str2);
        } finally {
            baVarC.a();
        }
    }

    public final boolean a(Account account) {
        if (account == null) {
            return false;
        }
        for (Account account2 : a(account.type)) {
            if (account.equals(account2)) {
                return true;
            }
        }
        return false;
    }

    public final boolean a(Account account, Bundle bundle) {
        c cVar = new c();
        g4.a("addAccountExplicitly");
        a(account, (AccountManagerCallback<Boolean>) new q(this, account, bundle, cVar), true);
        return cVar.c();
    }

    public final Account[] a(String str) {
        g4.a("getAccountsByType");
        if (this.f2344a == null) {
            return new Account[0];
        }
        ba baVarC = t7.c("AccountManagerWrapper", "getAccountsByType");
        try {
            return this.f2344a.getAccountsByType(str);
        } finally {
            baVarC.a();
        }
    }

    public final String b(Account account, String str) {
        g4.a("peekAuthToken");
        if (this.f2344a == null) {
            return null;
        }
        ba baVarC = t7.c("AccountManagerWrapper", "peekAuthToken");
        try {
            return this.f2344a.peekAuthToken(account, str);
        } finally {
            baVarC.a();
        }
    }

    public final void b(Account account, String str, String str2) {
        g4.a("setUserData");
        if (this.f2344a == null) {
            return;
        }
        ba baVarC = t7.c("AccountManagerWrapper", "setUserData");
        try {
            this.f2344a.setUserData(account, str, str2);
        } finally {
            baVarC.a();
        }
    }

    public final String c(Account account, String str) {
        g4.a("unprotectedGetUserData");
        if (account == null) {
            throw new IllegalStateException("Account cannot be null");
        }
        if (this.f2344a == null) {
            return null;
        }
        ba baVarC = t7.c("AccountManagerWrapper", "getUserData");
        try {
            return this.f2344a.getUserData(account, str);
        } finally {
            baVarC.a();
        }
    }
}
