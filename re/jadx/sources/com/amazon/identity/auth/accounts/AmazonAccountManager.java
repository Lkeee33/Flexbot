package com.amazon.identity.auth.accounts;

import android.content.Context;
import android.text.TextUtils;
import com.amazon.identity.auth.device.o7;
import com.amazon.identity.auth.device.t7;
import com.amazon.identity.auth.device.ub;
import com.amazon.identity.auth.device.utils.AccountConstants;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class AmazonAccountManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.amazon.identity.auth.device.storage.f f605a;

    /* JADX INFO: compiled from: DCP */
    public enum AccountRegistrationStatus {
        Registered("Registered"),
        Deregistering("Deregistering"),
        NotFound("NotFound");

        private final String mValue;

        AccountRegistrationStatus(String str) {
            this.mValue = str;
        }

        public static AccountRegistrationStatus fromValue(String str) {
            for (AccountRegistrationStatus accountRegistrationStatus : values()) {
                if (accountRegistrationStatus.getValue().equals(str)) {
                    return accountRegistrationStatus;
                }
            }
            return null;
        }

        public String getValue() {
            return this.mValue;
        }
    }

    public AmazonAccountManager(Context context) {
        this(ub.a(context).a());
    }

    public AmazonAccountManager(com.amazon.identity.auth.device.storage.f fVar) {
        this.f605a = fVar;
    }

    public final String a(String str, String str2) {
        return this.f605a.e(str, str2);
    }

    public final Set<String> a() {
        this.f605a.b().size();
        o7.b("AmazonAccountManager");
        return this.f605a.b();
    }

    public final void a(String str, AccountRegistrationStatus accountRegistrationStatus) {
        this.f605a.e(str, AccountConstants.KEY_ACCOUNT_STATUS, accountRegistrationStatus.getValue());
    }

    public final void a(String str, String str2, String str3) {
        this.f605a.e(str, str2, str3);
    }

    public final boolean a(String str) {
        Iterator<String> it = a().iterator();
        while (it.hasNext()) {
            if (it.next().equals(str)) {
                return true;
            }
        }
        return false;
    }

    public final String b() {
        HashSet<String> hashSetC = c();
        if (hashSetC.size() <= 0) {
            return null;
        }
        for (String str : hashSetC) {
            if (!f(str)) {
                return str;
            }
        }
        return null;
    }

    public final boolean b(String str) {
        Iterator<String> it = a().iterator();
        while (it.hasNext()) {
            if (it.next().equals(str)) {
                if (AccountRegistrationStatus.fromValue(this.f605a.e(str, AccountConstants.KEY_ACCOUNT_STATUS)) != AccountRegistrationStatus.Deregistering) {
                    return true;
                }
                t7.a("AccountRemovedBecauseDeregisteringState");
                o7.b("AmazonAccountManager", "Removing account from database since database is stuck in bad state. Account status is Deregistering and registerAccount API is called");
                this.f605a.e(str);
            }
        }
        return false;
    }

    public final String c(String str) {
        if (TextUtils.isEmpty(str)) {
            o7.b("AmazonAccountManager");
            return null;
        }
        try {
            return this.f605a.e(str, "com.amazon.dcp.sso.token.device.accountpool");
        } catch (Exception unused) {
            o7.a("AmazonAccountManager", "Exception while getting AccountPool for directedId");
            return null;
        }
    }

    public final HashSet c() {
        Set<String> setA = a();
        HashSet hashSet = new HashSet();
        for (String str : setA) {
            if (!d(str)) {
                hashSet.add(str);
            }
        }
        return hashSet;
    }

    public final HashSet d() {
        HashSet hashSet = new HashSet();
        for (String str : a()) {
            if (g(str)) {
                hashSet.add(str);
            }
        }
        return hashSet;
    }

    public final boolean d(String str) {
        AccountRegistrationStatus accountRegistrationStatusFromValue = AccountRegistrationStatus.fromValue(this.f605a.e(str, AccountConstants.KEY_ACCOUNT_STATUS));
        if (accountRegistrationStatusFromValue == null) {
            accountRegistrationStatusFromValue = a(str) ? AccountRegistrationStatus.Registered : AccountRegistrationStatus.NotFound;
        }
        return accountRegistrationStatusFromValue == AccountRegistrationStatus.NotFound || accountRegistrationStatusFromValue == AccountRegistrationStatus.Deregistering;
    }

    public final boolean e() {
        return b() != null;
    }

    public final boolean e(String str) {
        return a(str) && !f(str);
    }

    public final boolean f(String str) {
        return this.f605a.e(str, AccountConstants.KEY_SECONDARY_AMAZON_ACCOUNT) != null;
    }

    public final boolean g(String str) {
        return this.f605a.e(str, AccountConstants.KEY_SESSION_USER_AMAZON_ACCOUNT) != null;
    }

    public final void h(String str) {
        this.f605a.e(str);
    }

    public final void i(String str) {
        this.f605a.e(str, AccountConstants.KEY_SESSION_USER_AMAZON_ACCOUNT, null);
    }

    public final void j(String str) {
        this.f605a.e(str, AccountConstants.KEY_SESSION_USER_AMAZON_ACCOUNT, "true");
    }
}
