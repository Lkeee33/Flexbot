package com.amazon.identity.auth.device.api;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.amazon.fireos.sdk.annotations.FireOsSdk;
import com.amazon.identity.auth.device.ba;
import com.amazon.identity.auth.device.d2;
import com.amazon.identity.auth.device.features.a;
import com.amazon.identity.auth.device.o7;
import com.amazon.identity.auth.device.t2;
import com.amazon.identity.auth.device.t7;
import com.amazon.identity.auth.device.ub;
import com.amazon.identity.auth.device.x2;
import com.amazon.identity.auth.request.NoCredentialsException;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public abstract class AuthenticationMethod {

    @FireOsSdk
    public static final String KEY_AUTH_HEADERS = "auth.headers";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final MAPAccountManager f1142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ub f1143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String f1144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String f1145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final a f1146e;

    /* JADX INFO: compiled from: DCP */
    public static final class GetAuthenticationHeadersForRequestError {

        @FireOsSdk
        public static final int INVALID_ARGUMENT = 3;

        @FireOsSdk
        public static final int IPC_ERROR = 1;

        @FireOsSdk
        public static final String KEY_ERROR_CODE = "error_code_key";

        @FireOsSdk
        public static final String KEY_ERROR_MESSAGE = "error_message_key";

        @FireOsSdk
        public static final int NOT_SUPPORTED = 5;

        @FireOsSdk
        public static final int NO_CREDENTIALS = 2;

        @FireOsSdk
        public static final int PACKAGE_NOT_WHITE_LIST = 4;

        @FireOsSdk
        public static final int UNRECOGNIZED = 6;

        private GetAuthenticationHeadersForRequestError() {
        }
    }

    public AuthenticationMethod(Context context, String str, AuthenticationType authenticationType) {
        this(context, str, authenticationType.getValue());
    }

    public AuthenticationMethod(Context context, String str, String str2) {
        if (str2 == null) {
            throw new IllegalArgumentException("Must Specify an Authentication Type");
        }
        MAPInit.getInstance(context).initialize();
        this.f1144c = str;
        this.f1145d = str2;
        ub ubVarA = ub.a(context);
        this.f1143b = ubVarA;
        this.f1142a = new MAPAccountManager(ubVarA);
        this.f1146e = ubVarA.b();
    }

    private void a() throws NoCredentialsException {
        String str = this.f1144c;
        if (str == null) {
            if (AuthenticationType.OAuth.getValue().equals(this.f1145d)) {
                o7.a("AuthenticationMethod", "OAuth does not support anonymous credentials");
                throw new NoCredentialsException("OAuth does not support anonymous credentials");
            }
        } else {
            if (this.f1142a.isAccountRegistered(str)) {
                return;
            }
            o7.a("AuthenticationMethod", "The account that this AuthenticationMethod with is no longer registered");
            o7.a("AuthenticationMethod", this.f1144c, this.f1142a.getAccounts());
            throw new NoCredentialsException("The account that this AuthenticationMethod with is no longer registered");
        }
    }

    public static void a(x2 x2Var, int i2, String str, Bundle bundle) {
        if (x2Var == null) {
            return;
        }
        o7.a("AuthenticationMethod", str);
        Bundle bundle2 = new Bundle();
        bundle2.putInt("error_code_key", i2);
        bundle2.putString("error_message_key", str);
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        x2Var.onError(bundle2);
    }

    public final void a(com.amazon.identity.auth.request.a aVar) throws IOException {
        Map<String, List<String>> headers;
        byte[] body;
        a();
        ba baVarC = t7.c(getClass().getSimpleName(), "getAuthenticationBundle");
        Uri uri = aVar.getUri();
        String httpVerb = aVar.getHttpVerb();
        if (AuthenticationType.OAuth.getValue().equals(this.f1145d)) {
            headers = Collections.EMPTY_MAP;
            body = new byte[0];
        } else {
            headers = aVar.getHeaders();
            body = aVar.getBody();
        }
        try {
            MAPFuture<Bundle> authenticationBundle = getAuthenticationBundle(uri, httpVerb, headers, body, new x2(null));
            if (authenticationBundle == null) {
                throw new AuthenticatedURLConnection.AuthenticationFailureIOException("The future result is null!");
            }
            Bundle bundle = authenticationBundle.get();
            baVarC.a();
            if (bundle == null) {
                throw new AuthenticatedURLConnection.AuthenticationFailureIOException("Cannot authenticate because we received no token, the getToken call failed");
            }
            int i2 = d2.f1435b;
            HashMap map = new HashMap();
            Bundle bundle2 = bundle.getBundle(KEY_AUTH_HEADERS);
            if (bundle2 != null) {
                for (String str : bundle2.keySet()) {
                    map.put(str, bundle2.getString(str));
                }
            }
            if (map.size() == 0) {
                o7.b("AuthenticationMethod");
                return;
            }
            for (Map.Entry entry : map.entrySet()) {
                if (aVar.getHeader((String) entry.getKey()) != null) {
                    String.format("Overridding header %s because it is needed for authentication", entry.getKey());
                    o7.b("AuthenticationMethod");
                }
                aVar.setHeader((String) entry.getKey(), (String) entry.getValue());
            }
        } catch (MAPCallbackErrorException e2) {
            Bundle errorBundle = e2.getErrorBundle();
            Bundle bundle3 = errorBundle.getBundle("com.amazon.identity.mobi.account.recover.context");
            if (bundle3 != null) {
                o7.a("AuthenticationMethod", "Error happened when try to get authentication bundle. Account needs to be recovered.");
                throw new AuthenticatedURLConnection.AccountNeedsRecoveryException("Error happened when try to get authentication bundle", bundle3);
            }
            o7.a("AuthenticationMethod", "Error happened when try to get authentication bundle, the error message is: " + t2.c(errorBundle));
            throw new AuthenticatedURLConnection.AuthenticationFailureIOException("Error happened when try to get authentication bundle");
        } catch (InterruptedException e3) {
            Thread.currentThread().interrupt();
            o7.a("AuthenticationMethod", "InterruptedException happened when try to get authentication bundle result", e3);
            throw new AuthenticatedURLConnection.AuthenticationFailureIOException("InterruptedException happened when try to get authentication bundle. " + e3.getMessage());
        } catch (ExecutionException e4) {
            o7.a("AuthenticationMethod", "ExecutionException happened when try to get authentication bundle result", e4);
            throw new AuthenticatedURLConnection.AuthenticationFailureIOException("ExecutionException happened when try to get authentication bundle. " + e4.getMessage());
        }
    }

    public abstract MAPFuture<Bundle> getAuthenticationBundle(Uri uri, String str, Map map, byte[] bArr, x2 x2Var) throws IOException;

    @FireOsSdk
    public MAPFuture<Bundle> getAuthenticationHeadersForRequest(Uri uri, String str, Map map, byte[] bArr, Callback callback) {
        x2 x2Var = new x2(callback);
        try {
            a();
            if (uri == null) {
                a(x2Var, 3, "The serviceUri cannot be null, please check your parameters!", null);
                return x2Var;
            }
            if (TextUtils.isEmpty(str)) {
                a(x2Var, 3, "The verb of the request cannot be null, please check your parameters!", null);
                return x2Var;
            }
            if (TextUtils.isEmpty(this.f1145d)) {
                a(x2Var, 3, "Please specify an authentication type!", null);
                return x2Var;
            }
            AuthenticationType authenticationType = AuthenticationType.parse(this.f1145d);
            if (!AuthenticationType.ADPAuthenticator.equals(authenticationType) && !AuthenticationType.OAuth.equals(authenticationType)) {
                a(x2Var, 5, "Currently MAP just support ADP and OAuh authentication type for this API. Please check your authentication type.", null);
                return x2Var;
            }
            ba baVarC = t7.c(getClass().getSimpleName(), "getAuthenticationBundle");
            try {
                try {
                    getAuthenticationBundle(uri, str, map, bArr, x2Var);
                } catch (IOException unused) {
                    o7.a("AuthenticationMethod", "Error happened when trying to sign the request components and get the http headers back!");
                }
                return x2Var;
            } finally {
                baVarC.a();
            }
        } catch (NoCredentialsException unused2) {
            a(x2Var, 2, "The given directedId does not exist!", null);
            return x2Var;
        }
    }
}
