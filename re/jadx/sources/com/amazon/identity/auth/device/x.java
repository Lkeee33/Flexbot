package com.amazon.identity.auth.device;

import android.accounts.Account;
import android.content.Context;
import com.amazon.identity.auth.device.utils.AccountConstants;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object[] f2971b = new Object[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y6 f2972a;

    public x(Context context) {
        this.f2972a = y6.a(ub.a(context), "account_removed_flag_store");
    }

    public final void a(Account account) {
        synchronized (f2971b) {
            try {
                if (!AccountConstants.AMAZON_ACCOUNT_TYPE.equals(account.type)) {
                    throw new IllegalStateException("Not valid for accounts of type: " + account.type);
                }
                if (this.f2972a.b("Account_To_Remove_" + account.name, Boolean.TRUE)) {
                    return;
                }
                o7.a("AccountRemovedFlagStore", "Could not write account removed flag to disk");
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
