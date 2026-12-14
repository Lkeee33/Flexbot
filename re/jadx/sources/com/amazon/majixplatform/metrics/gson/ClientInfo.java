package com.amazon.majixplatform.metrics.gson;

import com.amazon.identity.auth.device.utils.AccountConstants;
import com.amazon.majixplatform.texmex.BaseTexMexInfoProvider;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ClientInfo.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0010\u0010\u0002\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/amazon/majixplatform/metrics/gson/ClientInfo;", "", BaseTexMexInfoProvider.CLIENT_ID, "", "cognitoId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ClientInfo {

    @SerializedName(AccountConstants.KEY_CLIENT_ID)
    private final String clientId;

    @SerializedName("cognito_id")
    private final String cognitoId;

    public ClientInfo(String clientId, String cognitoId) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(cognitoId, "cognitoId");
        this.clientId = clientId;
        this.cognitoId = cognitoId;
    }
}
