package com.amazon.rabbit.android.auth;

import android.content.Context;
import android.text.TextUtils;
import com.amazon.identity.auth.device.api.TokenKeys;
import com.amazon.identity.auth.device.api.TokenManagement;
import com.amazon.rabbit.android.business.authentication.Authenticator;
import com.amazon.rabbit.android.business.authentication.OAuthHelper;
import com.amazon.rabbit.android.log.RLog;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes27.dex */
public class RabbitOAuthHelper implements OAuthHelper, com.amazon.client.metrics.thirdparty.transport.OAuthHelper {
    private static final String LOG_TAG = "RabbitOAuthHelper";
    private Authenticator mAuthenticator;
    private Context mContext;

    @Inject
    public RabbitOAuthHelper(Context context, Authenticator authenticator) {
        this.mContext = context;
        this.mAuthenticator = authenticator;
    }

    @Override // com.amazon.rabbit.android.business.authentication.OAuthHelper, com.amazon.client.metrics.thirdparty.transport.OAuthHelper
    public String getAccessToken() {
        String directedId = this.mAuthenticator.getDirectedId();
        if (TextUtils.isEmpty(directedId)) {
            throw new IllegalStateException("no MAP account");
        }
        try {
            return new TokenManagement(this.mContext).getToken(directedId, TokenKeys.getAccessTokenKeyForPackage(this.mContext.getPackageName()), null, null).get().getString("value_key");
        } catch (Exception e2) {
            RLog.w(LOG_TAG, "Error while getting access token from token manager.", e2);
            return null;
        }
    }
}
