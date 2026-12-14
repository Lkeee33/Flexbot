package com.amazon.rabbitmetrics.telemetry;

import com.amazon.identity.auth.device.utils.AccountConstants;
import com.amazon.switchyard.logging.javax.inject.Inject;
import com.amazon.switchyard.logging.javax.inject.Singleton;
import com.amazonaws.auth.CognitoCachingCredentialsProvider;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes17.dex */
@Singleton
class ClientInfo {

    @SerializedName(AccountConstants.KEY_CLIENT_ID)
    private final String clientId;

    @SerializedName("cognito_id")
    private final String cognitoId;

    @Inject
    public ClientInfo(CognitoCachingCredentialsProvider cognitoCachingCredentialsProvider, TelemetryEventClientConfig telemetryEventClientConfig) {
        this.clientId = telemetryEventClientConfig.getClientId();
        this.cognitoId = cognitoCachingCredentialsProvider.getCachedIdentityId();
    }

    public ClientInfo(String str, String str2) {
        this.clientId = str;
        this.cognitoId = str2;
    }
}
