package com.amazon.identity.auth.device.token;

import android.accounts.Account;
import android.accounts.AccountManagerCallback;
import android.accounts.AccountManagerFuture;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import android.os.Bundle;
import android.text.TextUtils;
import com.amazon.identity.auth.device.api.MAPError;
import com.amazon.identity.auth.device.hc;
import com.amazon.identity.auth.device.m6;
import com.amazon.identity.auth.device.o7;
import com.amazon.identity.auth.device.pc;
import com.amazon.identity.auth.device.t7;
import com.amazon.identity.auth.device.ub;
import com.amazon.identity.auth.device.y;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.crypto.BadPaddingException;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static ExecutorService f2707g = Executors.newSingleThreadExecutor(pc.a("MAP-TokenCacheThread"));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ub f2708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.amazon.identity.auth.device.s f2709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Account f2710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private y f2711d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ConcurrentHashMap<String, c> f2712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f2713f;

    /* JADX INFO: compiled from: DCP */
    public class a implements AccountManagerCallback<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Stack f2714a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f2715b;

        public a(Stack stack, b bVar) {
            this.f2714a = stack;
            this.f2715b = bVar;
        }

        @Override // android.accounts.AccountManagerCallback
        public final void run(AccountManagerFuture<Bundle> accountManagerFuture) {
            String str = (String) this.f2714a.peek();
            try {
                Bundle result = accountManagerFuture.getResult();
                if (!result.containsKey("authtoken")) {
                    this.f2715b.a(result, MAPError.TokenError.FETCH_TOKEN_FAILED);
                    return;
                }
                j.a(j.this, str, result.getString("authtoken"));
                j jVar = j.this;
                Account unused = jVar.f2710c;
                if (j.a(jVar, this.f2714a, this)) {
                    return;
                }
                this.f2715b.a();
            } catch (AuthenticatorException e2) {
                this.f2715b.a(MAPError.CommonError.INVALID_RESPONSE, "Authentication Exception occurred with message: " + e2.getMessage(), 5, e2.getMessage());
            } catch (OperationCanceledException e3) {
                this.f2715b.a(MAPError.CommonError.OPERATION_CANCELLED, "Operation was cancelled with message: " + e3.getMessage(), 4, e3.getMessage());
            } catch (IOException e4) {
                String message = e4.getMessage();
                m6.a(j.this.f2708a, message);
                t7.a("NetworkError7:TokenCache");
                this.f2715b.a(MAPError.CommonError.NETWORK_ERROR, j$a$$ExternalSyntheticOutline0.m(e4, new StringBuilder("Network Error occurred with message: ")), 3, message);
            } catch (IllegalArgumentException e5) {
                this.f2715b.a(MAPError.CommonError.BAD_REQUEST, j$a$$ExternalSyntheticOutline1.m(e5, new StringBuilder("IllegalArgumentException occurred with message: ")), 7, e5.getMessage());
            } catch (RuntimeException e6) {
                o7.a("TokenCache", "Generic error while fetching Tokens", e6);
                this.f2715b.a(MAPError.CommonError.INTERNAL_ERROR, "An internal error occurred while fetching token: " + e6.getMessage(), 1, e6.getMessage());
            }
        }
    }

    /* JADX INFO: compiled from: DCP */
    public interface b {
        void a();

        void a(Bundle bundle, MAPError.TokenError tokenError);

        void a(MAPError.CommonError commonError, String str, int i2, String str2);
    }

    /* JADX INFO: compiled from: DCP */
    public class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f2717a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f2718b;

        public c(String str, String str2) {
            this.f2717a = str;
            this.f2718b = str2;
        }

        public final String a() {
            return this.f2718b;
        }

        public final String b() {
            return this.f2717a;
        }
    }

    public j(ub ubVar, Account account) {
        if (ubVar == null || account == null) {
            throw new IllegalArgumentException("One or more arguments are null");
        }
        ub ubVarA = ub.a(ubVar);
        this.f2708a = ubVarA;
        this.f2713f = ubVarA.getPackageName();
        o7.b("TokenCache");
        this.f2709b = (com.amazon.identity.auth.device.s) this.f2708a.getSystemService("dcp_account_manager");
        this.f2710c = account;
        this.f2711d = new y(this.f2708a, account);
        this.f2712e = new ConcurrentHashMap<>();
    }

    public static void a(j jVar, String str, String str2) {
        jVar.f2712e.put(str, new c(str2, jVar.b(str2)));
    }

    public static boolean a(j jVar, Stack stack, AccountManagerCallback accountManagerCallback) {
        jVar.getClass();
        stack.pop();
        if (stack.size() == 0) {
            return false;
        }
        jVar.f2709b.a(jVar.f2710c, (String) stack.peek(), accountManagerCallback != null ? new k(accountManagerCallback) : null);
        return true;
    }

    public final String a(String str) throws OperationCanceledException, IOException, AuthenticatorException {
        c cVar;
        o7.b("TokenCache", this.f2713f + ": blockingFetchToken: " + str);
        Bundle bundle = (Bundle) this.f2709b.a(this.f2710c, str, (AccountManagerCallback) null).getResult();
        if (bundle == null) {
            return null;
        }
        String string = bundle.getString("authtoken");
        if (string == null) {
            this.f2712e.remove(str);
            cVar = null;
        } else if (this.f2712e.containsKey(str)) {
            cVar = this.f2712e.get(str);
            String strB = cVar.b();
            if (!(strB == null ? false : MessageDigest.isEqual(hc.c(string), hc.c(strB)))) {
                cVar = new c(string, b(string));
                this.f2712e.put(str, cVar);
            }
        } else {
            cVar = new c(string, b(string));
            this.f2712e.put(str, cVar);
        }
        if (cVar != null) {
            return cVar.a();
        }
        return null;
    }

    public final void a(String str, String str2) {
        o7.b("TokenCache", this.f2713f + ": setAuthToken: " + str);
        String strB = this.f2711d.b(str2);
        this.f2712e.put(str, new c(strB, str2));
        this.f2709b.a(this.f2710c, str, strB);
    }

    public final void a(String[] strArr, b bVar) {
        o7.b("TokenCache", this.f2713f + ": fetchTokens: " + TextUtils.join(",", strArr));
        if (strArr.length == 0) {
            bVar.a();
            return;
        }
        Stack stack = new Stack();
        stack.addAll(Arrays.asList(strArr));
        this.f2709b.a(this.f2710c, (String) stack.peek(), new k(new a(stack, bVar)));
    }

    public final String b(String str) {
        try {
            return this.f2711d.a(str);
        } catch (BadPaddingException unused) {
            o7.a("TokenCache", "The decrypt throw BadPaddingException. This should not happen in AccountTokenEncryptor!");
            return null;
        }
    }

    public final String c(String str) {
        String strB;
        c cVar;
        if (str == null) {
            strB = null;
        } else if (str.startsWith("com.amazon.dcp.sso.property.account.extratokens")) {
            strB = this.f2709b.a(this.f2710c, str);
        } else {
            strB = this.f2709b.b(this.f2710c, str);
        }
        if (strB == null) {
            this.f2712e.remove(str);
            cVar = null;
        } else if (this.f2712e.containsKey(str)) {
            cVar = this.f2712e.get(str);
            String strB2 = cVar.b();
            if (!(strB2 == null ? false : MessageDigest.isEqual(hc.c(strB), hc.c(strB2)))) {
                cVar = new c(strB, b(strB));
                this.f2712e.put(str, cVar);
            }
        } else {
            cVar = new c(strB, b(strB));
            this.f2712e.put(str, cVar);
        }
        if (cVar != null) {
            return cVar.a();
        }
        return null;
    }

    public final void d(String str) {
        o7.b("TokenCache", this.f2713f + ": invalidateAuthToken");
        this.f2709b.a(this.f2710c.type, this.f2711d.b(str));
    }

    public final void e(String str) {
        String strB;
        o7.b("TokenCache", this.f2713f + ": invalidateAuthTokenByType: " + str);
        if (str == null) {
            strB = null;
        } else if (str.startsWith("com.amazon.dcp.sso.property.account.extratokens")) {
            strB = this.f2709b.a(this.f2710c, str);
        } else {
            strB = this.f2709b.b(this.f2710c, str);
        }
        this.f2709b.a(this.f2710c.type, strB);
    }
}
