package com.amazon.identity.auth.device.endpoint;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.URLUtil;
import androidx.annotation.NonNull;
import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.api.AccountStatusPolicy;
import com.amazon.identity.auth.device.api.FederatedAuthConfig;
import com.amazon.identity.auth.device.api.MAPAccountManager;
import com.amazon.identity.auth.device.env.EnvironmentUtils;
import com.amazon.identity.auth.device.h4;
import com.amazon.identity.auth.device.o7;
import com.amazon.identity.auth.device.utils.AccountConstants;
import com.amazon.identity.auth.device.z6;
import com.amazon.identity.mobi.common.utils.UrlCommonUtils;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import com.amazon.rabbit.android.reusablephotocomponent.capturephoto.takephoto.TakePhotoTaskHandlerContractKt;
import com.amazon.switchyard.sdk.core.device.DeviceInformationInspector;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.webrtc.WebrtcBuildVersion;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class OpenIdRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f1550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final REQUEST_TYPE f1551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bundle f1552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f1553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Uri.Builder f1554e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<String, String> f1555f;

    /* JADX INFO: compiled from: DCP */
    public enum REQUEST_TYPE {
        SIGN_IN,
        REGISTER,
        CONFIRM_CREDENTIAL,
        AUTHENTICATE,
        FORGOT_PASSWORD,
        CALLBACK_FOR_3P_LOGIN,
        CNEP
    }

    /* JADX INFO: compiled from: DCP */
    public enum TOKEN_SCOPE {
        ACCESS,
        REFRESH
    }

    public OpenIdRequest(String str, REQUEST_TYPE request_type, Bundle bundle) throws IllegalArgumentException, NullPointerException {
        HashMap map = new HashMap();
        this.f1550a = map;
        this.f1551b = request_type;
        Bundle bundle2 = bundle != null ? bundle : new Bundle();
        this.f1552c = bundle2;
        Uri uriB = b(bundle2);
        if (uriB == null) {
            this.f1554e = new Uri.Builder();
        } else {
            this.f1554e = uriB.buildUpon();
        }
        this.f1554e.encodedAuthority(a(uriB));
        this.f1554e.scheme("https");
        if (TextUtils.isEmpty(this.f1554e.build().getPath())) {
            if (request_type == REQUEST_TYPE.REGISTER) {
                this.f1554e.path("/ap/register");
            } else if (request_type == REQUEST_TYPE.FORGOT_PASSWORD) {
                this.f1554e.path("/ap/forgotpassword");
            } else if (request_type == REQUEST_TYPE.CNEP) {
                this.f1554e.path("/ap/cnep");
            } else if (request_type == REQUEST_TYPE.CALLBACK_FOR_3P_LOGIN) {
                this.f1554e.path("/ap/3p_callback");
            } else {
                this.f1554e.path("/ap/signin");
            }
        }
        c("amzn_device_na");
        map.put(DeviceInformationInspector.LANGUAGE, z6.a());
        if (bundle2.containsKey("app_name")) {
            map.put("app_name", bundle2.getString("app_name"));
        }
        if (bundle2.containsKey("domain_hint")) {
            map.put("domain_hint", bundle2.getString("domain_hint"));
        }
        if (bundle2.containsKey("ab_federated_auth")) {
            map.put("ab_federated_auth", bundle2.getString("ab_federated_auth"));
        }
        if (bundle2.containsKey("age")) {
            map.put("age", bundle2.getString("age"));
        }
        c(bundle);
        map.put("openid.ns", "http://specs.openid.net/auth/2.0");
        map.put("openid.mode", "checkid_setup");
        map.put("openid.claimed_id", "http://specs.openid.net/auth/2.0/identifier_select");
        map.put("openid.identity", "http://specs.openid.net/auth/2.0/identifier_select");
        map.put("openid.ns.pape", "http://specs.openid.net/extensions/pape/1.0");
        map.put("openid.oa2.response_type", EzetapConstants.CODE);
        map.put("openid.oa2.code_challenge", bundle2.getString(AccountConstants.KEY_CODE_CHALLENGE));
        map.put("openid.oa2.code_challenge_method", bundle2.getString(AccountConstants.KEY_CODE_CHALLENGE_METHOD));
        map.put("openid.ns.oa2", "http://www.amazon.com/ap/ext/oauth/2");
        map.put("accountStatusPolicy", a(bundle2));
        map.put("openid.oa2.scope", "device_auth_access");
        if (!bundle2.getBoolean("isAccountStateFixUpFlow")) {
            j();
        }
        f(b());
        if (!TextUtils.isEmpty(str)) {
            e(str);
        }
        Objects.toString(request_type);
        c();
        o7.b("OpenIdRequest");
    }

    private String a(Uri uri) throws NullPointerException {
        String authority = (uri == null || TextUtils.isEmpty(uri.getHost())) ? null : uri.getAuthority();
        if (TextUtils.isEmpty(authority) || TextUtils.isEmpty(authority.trim())) {
            authority = EnvironmentUtils.getInstance().getCompleteAuthPortalEndpoint(this.f1552c);
            o7.b("OpenIdRequest", "AuthPortal Host: " + authority);
        }
        if (!TextUtils.isEmpty(authority) && !TextUtils.isEmpty(authority.trim())) {
            return authority.trim();
        }
        o7.a("OpenIdRequest", "An unexpected error has occurred! Received null for URI host. This should not happen");
        throw new NullPointerException("An unexpected error has occurred! Received null for URI host. This should not happen");
    }

    private static String a(Bundle bundle) {
        AccountStatusPolicy accountStatusPolicy = (AccountStatusPolicy) bundle.getParcelable(MAPAccountManager.KEY_ACCOUNT_STATUS_POLICY);
        return AccountStatusPolicy.Policy.DEFAULT.equals(accountStatusPolicy != null ? accountStatusPolicy.getAccountStatusPolicy() : null) ? TakePhotoTaskHandlerContractKt.DEFAULT : "P1";
    }

    public static String a(@NonNull String str) {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("https");
        String authPortalHostFromPartialDomain = EnvironmentUtils.getInstance().getAuthPortalHostFromPartialDomain(str);
        EnvironmentUtils.getInstance();
        if (EnvironmentUtils.isCurrentEnvironmentProd()) {
            builder.authority(authPortalHostFromPartialDomain);
        } else {
            builder.encodedAuthority(authPortalHostFromPartialDomain);
        }
        builder.path("/ap/mapcancel");
        return builder.build().toString();
    }

    public static String a(String str, String str2) {
        return String.format("%x", new BigInteger(Exif$$ExternalSyntheticOutline0.m(str, "#", str2).getBytes()));
    }

    public static Uri b(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(MAPAccountManager.KEY_AUTHENTICATION_CHALLENGE);
        String string = bundle2 == null ? null : bundle2.getString("com.amazon.identity.auth.ChallengeException.oAuthURI");
        if (TextUtils.isEmpty(string)) {
            string = bundle.getString(MAPAccountManager.KEY_RESUME_AUTHENTICATION_URL);
            if (!UrlCommonUtils.isAmazonOwnedDomain(string)) {
                string = null;
            }
        }
        if (TextUtils.isEmpty(string)) {
            string = bundle.getString(AccountConstants.KEY_REAUTHENTICATE_CHALLENGE_URL);
        }
        if (string == null) {
            return null;
        }
        if (!URLUtil.isValidUrl(string) || !URLUtil.isHttpsUrl(string)) {
            o7.d("OpenIdRequest", "Unusable OpenID URL received");
            "Unusable OpenID URL received: ".concat(string);
            h4.e();
            return null;
        }
        Uri uri = Uri.parse(string);
        if (!uri.isAbsolute() || !uri.isHierarchical() || TextUtils.isEmpty(uri.getAuthority())) {
            o7.d("OpenIdRequest", "Unusable OpenID URL received");
            "Unusable OpenID URL received: ".concat(string);
            h4.e();
            return null;
        }
        if (!TextUtils.isEmpty(uri.getHost()) && !TextUtils.isEmpty(uri.getPath())) {
            return uri;
        }
        o7.d("OpenIdRequest", "Unusable OpenID URL received");
        "Unusable OpenID URL received: ".concat(string);
        h4.e();
        return null;
    }

    private String b() {
        String string = this.f1552c.getString(MAPAccountManager.KEY_OVERRIDE_RETURN_TO_DOMAIN);
        String authPortalHostFromPartialDomain = !TextUtils.isEmpty(string) ? EnvironmentUtils.getInstance().getAuthPortalHostFromPartialDomain(string) : c();
        Uri.Builder builder = new Uri.Builder();
        if (this.f1552c.containsKey("ab_federated_auth") && this.f1552c.containsKey("domain_hint") && this.f1552c.containsKey("app_name")) {
            builder.scheme(this.f1552c.getString("app_name"));
        } else {
            builder.scheme("https");
        }
        EnvironmentUtils.getInstance();
        if (EnvironmentUtils.isCurrentEnvironmentProd()) {
            builder.authority(authPortalHostFromPartialDomain);
        } else {
            builder.encodedAuthority(authPortalHostFromPartialDomain);
        }
        builder.path("/ap/maplanding");
        return builder.build().toString();
    }

    public static String b(@NonNull String str) {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("https");
        String authPortalHostFromPartialDomain = EnvironmentUtils.getInstance().getAuthPortalHostFromPartialDomain(str);
        EnvironmentUtils.getInstance();
        if (EnvironmentUtils.isCurrentEnvironmentProd()) {
            builder.authority(authPortalHostFromPartialDomain);
        } else {
            builder.encodedAuthority(authPortalHostFromPartialDomain);
        }
        builder.path("/ap/maplanding");
        return builder.build().toString();
    }

    private void c(Bundle bundle) throws IllegalArgumentException {
        String string;
        if (bundle == null) {
            return;
        }
        String string2 = bundle.getString("com.amazon.identity.ap.pageid");
        if (string2 != null) {
            this.f1550a.put("pageId", string2);
        }
        if (bundle.getString("com.amazon.identity.ap.assoc_handle") == null) {
            String strC = c();
            string = (strC != null && strC.endsWith("amazon.co.jp")) ? "amzn_device_jp" : null;
        } else {
            string = bundle.getString("com.amazon.identity.ap.assoc_handle");
        }
        if (string != null) {
            c(string);
        }
        String string3 = bundle.getString(MAPAccountManager.AuthPortalOptions.KEY_CLIENT_CONTEXT);
        if (string3 != null) {
            this.f1550a.put("clientContext", string3);
        }
        Bundle bundle2 = bundle.getBundle(MAPAccountManager.AuthPortalOptions.KEY_ADDITIONAL_SIGN_IN_PARAMETERS);
        if (bundle2 != null) {
            for (String str : bundle2.keySet()) {
                this.f1550a.put(str, (String) bundle2.get(str));
            }
        }
        Bundle bundle3 = bundle.getBundle(MAPAccountManager.AuthPortalOptions.KEY_REQUEST_PARAMETERS);
        if (bundle3 != null) {
            for (String str2 : bundle3.keySet()) {
                Object obj = bundle3.get(str2);
                if (obj == null) {
                    o7.d("OpenIdRequest", "The value of input key " + str2 + " is null!");
                } else {
                    if (!(obj instanceof String)) {
                        String str3 = "Invalid value type passed in for AuthPortalOptions.KEY_REQUEST_PARAMETERS, only strings are allowed, please us Bundle.putString. Object in violation key: " + str2 + " object type: " + obj.getClass().getName();
                        o7.a("OpenIdRequest", str3);
                        throw new IllegalArgumentException(String.format(str3, new Object[0]));
                    }
                    this.f1550a.put(str2, (String) obj);
                }
            }
        }
        FederatedAuthConfig federatedAuthConfig = (FederatedAuthConfig) bundle.getParcelable(MAPAccountManager.KEY_FEDERATED_AUTH_CONFIG);
        if (federatedAuthConfig != null) {
            this.f1550a.put("relyingParty", federatedAuthConfig.getRelyingParty());
            this.f1550a.put("identityProvider", federatedAuthConfig.getIdentityProvider().getValue());
            this.f1550a.put("request", "signin");
        }
    }

    public final String a() {
        Uri uriBuild = this.f1554e.build();
        String scheme = uriBuild.getScheme();
        String authority = uriBuild.getAuthority();
        Locale locale = Locale.US;
        return Exif$$ExternalSyntheticOutline0.m(scheme, "://", authority);
    }

    public final void a(HashMap map) {
        this.f1555f = map;
    }

    public final void a(boolean z2) {
        this.f1550a.put("disableLoginPrepopulate", z2 ? "1" : WebrtcBuildVersion.maint_version);
    }

    public final String c() {
        return this.f1554e.build().getAuthority();
    }

    public final void c(String str) {
        this.f1550a.put("openid.assoc_handle", str);
    }

    public final Bundle d() {
        Bundle bundle = new Bundle();
        HashMap map = this.f1550a;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    bundle.putString((String) entry.getKey(), (String) entry.getValue());
                }
            }
        }
        return bundle;
    }

    public final void d(String str) {
        this.f1550a.put("openid.claimed_id", str);
        this.f1550a.put("openid.identity", str);
    }

    public final HashMap e() {
        HashMap map = new HashMap();
        FederatedAuthConfig federatedAuthConfig = (FederatedAuthConfig) this.f1552c.getParcelable(MAPAccountManager.KEY_FEDERATED_AUTH_CONFIG);
        if (federatedAuthConfig != null) {
            map.put("3p_access_token", federatedAuthConfig.getAccessToken());
        }
        return map;
    }

    public final void e(String str) {
        this.f1550a.put("openid.oa2.client_id", "device:" + str);
    }

    public final REQUEST_TYPE f() {
        return this.f1551b;
    }

    public final void f(String str) {
        this.f1553d = str;
        this.f1550a.put("openid.return_to", str);
    }

    public final String g() {
        Uri.Builder builderBuildUpon = this.f1554e.build().buildUpon();
        if (this.f1552c.getBoolean(MAPAccountManager.KEY_IS_CALLBACK_FROM_3P_PARAM)) {
            builderBuildUpon.encodedQuery(this.f1552c.getString(MAPAccountManager.KEY_3P_CALLBACK_QUERY_PARAM));
        } else {
            Map<String, String> map = this.f1555f;
            if (map != null && map.size() > 0) {
                this.f1550a.putAll(this.f1555f);
                this.f1555f.clear();
            }
            Uri uriBuild = builderBuildUpon.build();
            Set<String> queryParameterNames = uriBuild.getQueryParameterNames();
            HashMap map2 = new HashMap(this.f1550a);
            for (String str : queryParameterNames) {
                map2.put(str, uriBuild.getQueryParameter(str));
            }
            builderBuildUpon.clearQuery();
            for (Map.Entry entry : map2.entrySet()) {
                builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
        }
        Uri uriBuild2 = builderBuildUpon.build();
        String queryParameter = uriBuild2.getQueryParameter("openid.oa2.code_challenge");
        String queryParameter2 = uriBuild2.getQueryParameter("openid.oa2.code_challenge_method");
        if (!TextUtils.equals(queryParameter, (CharSequence) this.f1550a.get("openid.oa2.code_challenge")) || !TextUtils.equals(queryParameter2, (CharSequence) this.f1550a.get("openid.oa2.code_challenge_method"))) {
            Set<String> queryParameterNames2 = uriBuild2.getQueryParameterNames();
            Uri.Builder builderClearQuery = uriBuild2.buildUpon().clearQuery();
            for (String str2 : queryParameterNames2) {
                if (TextUtils.equals(str2, "openid.oa2.code_challenge")) {
                    if (TextUtils.isEmpty((CharSequence) this.f1550a.get("openid.oa2.code_challenge"))) {
                        o7.b("OpenIdRequest");
                    } else {
                        builderClearQuery.appendQueryParameter(str2, (String) this.f1550a.get("openid.oa2.code_challenge"));
                    }
                } else if (!TextUtils.equals(str2, "openid.oa2.code_challenge_method")) {
                    builderClearQuery.appendQueryParameter(str2, uriBuild2.getQueryParameter(str2));
                } else if (TextUtils.isEmpty((CharSequence) this.f1550a.get("openid.oa2.code_challenge_method"))) {
                    o7.b("OpenIdRequest");
                } else {
                    builderClearQuery.appendQueryParameter(str2, (String) this.f1550a.get("openid.oa2.code_challenge_method"));
                }
            }
            uriBuild2 = builderClearQuery.build();
        }
        return uriBuild2.toString();
    }

    public final String h() {
        return this.f1553d;
    }

    public final void i() {
        this.f1550a.put("authCookies", WebrtcBuildVersion.maint_version);
    }

    public final void j() {
        this.f1550a.put("openid.pape.max_auth_age", WebrtcBuildVersion.maint_version);
    }
}
