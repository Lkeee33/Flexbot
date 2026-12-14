package com.amazon.identity.auth.device.api;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.BackStackRecord$$ExternalSyntheticOutline0;
import com.amazon.fireos.sdk.annotations.FireOsSdk;
import com.amazon.identity.auth.device.bd;
import com.amazon.identity.auth.device.f6;
import com.amazon.identity.auth.device.o7;
import com.amazon.identity.auth.device.t7;
import com.amazon.identity.auth.device.tc;
import com.amazon.identity.auth.device.ub;
import com.amazon.identity.auth.device.uc;
import com.amazon.identity.auth.device.wc;
import com.amazon.identity.auth.device.x2;
import com.amazon.identity.auth.device.y2;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public class TokenManagement {

    @FireOsSdk
    public static final int ERROR_INVALID_PARAMETER = 1;

    @FireOsSdk
    public static final String KEY_ACCESS_TOKEN_FROM_CACHE = "access_token_from_cache";

    @FireOsSdk
    public static final String KEY_ACCOUNT_RECOVER_CONTEXT_BUNDLE = "com.amazon.identity.mobi.account.recover.context";

    @FireOsSdk
    public static final String KEY_ERROR_CODE = "com.amazon.dcp.sso.ErrorCode";

    @FireOsSdk
    public static final String KEY_ERROR_MESSAGE = "com.amazon.dcp.sso.ErrorMessage";
    public static final String TAG = "TokenManagement";

    @FireOsSdk
    public static final String VALUE_KEY = "value_key";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    tc f1287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ub f1288b;

    @FireOsSdk
    public TokenManagement(Context context) {
        MAPInit.getInstance(context).initialize();
        this.f1288b = ub.a(context);
    }

    public final synchronized tc a() {
        try {
            if (this.f1287a == null) {
                this.f1287a = uc.a(this.f1288b);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f1287a;
    }

    @FireOsSdk
    public MAPFuture<Bundle> getCookies(Activity activity, final String str, final Bundle bundle, Callback callback) {
        wc wcVarA = wc.a("TokenManagement:GetCookiesWithChallengeUrl");
        f6 f6Var = new f6(this.f1288b);
        x2 x2VarA = x2.a(callback);
        String string = bundle.getString(CookieKeys.Options.KEY_SIGN_IN_URL);
        final String account = f6Var.getAccount();
        final Callback callbackA = t7.a(wcVarA, x2VarA, this.f1288b, true);
        if (TextUtils.isEmpty(string) || !string.contains("/ap/signin") || MAPAndroidWebViewHelper.shouldIntercept(bd.a(string))) {
            return a().b(account, str, bundle, callbackA, wcVarA);
        }
        String string2 = bundle.getString(CookieKeys.Options.KEY_ASSOC_HANDLE);
        String string3 = bundle.getString(CookieKeys.Options.KEY_PAGE_ID);
        bundle.remove(CookieKeys.Options.KEY_ASSOC_HANDLE);
        bundle.remove(CookieKeys.Options.KEY_PAGE_ID);
        bundle.putBundle(MAPAccountManager.AuthPortalOptions.KEY_REQUEST_PARAMETERS, y2.a("openid.assoc_handle", string2, "pageId", string3));
        f6Var.a(activity, account, string, bundle, new Callback() { // from class: com.amazon.identity.auth.device.api.TokenManagement.1
            @Override // com.amazon.identity.auth.device.api.Callback
            public void onError(Bundle bundle2) {
                callbackA.onError(bundle2);
            }

            @Override // com.amazon.identity.auth.device.api.Callback
            public void onSuccess(Bundle bundle2) {
                bundle.putBoolean(CookieKeys.Options.KEY_FORCE_REFRESH, true);
                TokenManagement.this.a().b(account, str, bundle, callbackA, wc.a("TokenManagement:GetCookiesWithChallengeUrl:GetCookies"));
            }
        });
        return x2VarA;
    }

    @FireOsSdk
    public MAPFuture<Bundle> getCookies(String str, String str2, Bundle bundle, Callback callback) {
        wc wcVarA = wc.a("TokenManagement:GetCookies");
        return a().b(str, str2, bundle, t7.a(wcVarA, callback), wcVarA);
    }

    @FireOsSdk
    public MAPFuture<Bundle> getCookiesForActor(String str, String str2, String str3, Bundle bundle, Callback callback) {
        wc wcVarA = wc.a("TokenManagement:GetCookiesForActor");
        return a().a(bundle, t7.a(wcVarA, callback), wcVarA, str, str2, str3);
    }

    @FireOsSdk
    public MAPFuture<Bundle> getToken(String str, String str2, Bundle bundle, Callback callback) {
        wc wcVarA = wc.a("TokenManagement:GetToken");
        return a().a(str, str2, bundle, t7.a(wcVarA, callback), wcVarA);
    }

    @FireOsSdk
    public MAPFuture<Bundle> getTokenForActor(Context context, String str, String str2, String str3, String str4, Bundle bundle, Callback callback) {
        wc wcVarA = wc.a("TokenManagement:GetTokenForActor");
        return a().a(context, str, str2, str3, str4, bundle, t7.a(wcVarA, callback), wcVarA);
    }

    @FireOsSdk
    public String getValue(String str, String str2, Bundle bundle, long j2) throws ExecutionException, MAPCallbackErrorException, InterruptedException, TimeoutException {
        return getToken(str, str2, bundle, null).get(j2, TimeUnit.MILLISECONDS).getString("value_key");
    }

    @FireOsSdk
    public MAPFuture<Bundle> invalidateCookies(String str, String str2, Bundle bundle, Callback callback) {
        wc wcVarA = wc.a("TokenManagement:InvalidateCookies");
        return a().c(str, str2, bundle, t7.a(wcVarA, callback), wcVarA);
    }

    @FireOsSdk
    public MAPFuture<Bundle> peekCookies(String str, String str2, Callback callback) {
        wc wcVarA = wc.a("TokenManagement:PeekCookies");
        if (TextUtils.isEmpty(str)) {
            o7.a(TAG, "Directed Id given was null. Cannot peek cookies for a deregistered device");
            throw new IllegalArgumentException("Directed Id given was null. Cannot peek cookies for a deregistered device");
        }
        return a().b(str, str2, BackStackRecord$$ExternalSyntheticOutline0.m("com.amazon.identity.auth.device.internal.cookiekeys.options.ignorefresh", true), t7.a(wcVarA, callback), wcVarA);
    }
}
