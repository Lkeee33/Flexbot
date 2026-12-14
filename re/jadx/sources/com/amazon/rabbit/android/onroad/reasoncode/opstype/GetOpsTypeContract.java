package com.amazon.rabbit.android.onroad.reasoncode.opstype;

import com.amazon.lastmile.itinerary.models.ClientMetaData;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.onroad.core.transporter.OpsType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetOpsTypeContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\r\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0019\u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/onroad/reasoncode/opstype/GetOpsTypeContract;", "", "clientMetaData", "Lcom/amazon/lastmile/itinerary/models/ClientMetaData;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/ClientMetaData;", "defaultOpsType", "Lcom/amazon/rabbit/android/onroad/core/transporter/OpsType;", "<init>", "(Lcom/amazon/lastmile/itinerary/models/ClientMetaData;Lcom/amazon/rabbit/android/onroad/core/transporter/OpsType;)V", "getClientMetaData", "()Lcom/amazon/lastmile/itinerary/models/ClientMetaData;", "getDefaultOpsType", "()Lcom/amazon/rabbit/android/onroad/core/transporter/OpsType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GetOpsTypeContract {
    private final ClientMetaData clientMetaData;
    private final OpsType defaultOpsType;

    public GetOpsTypeContract(ClientMetaData clientMetaData, OpsType defaultOpsType) {
        Intrinsics.checkNotNullParameter(defaultOpsType, "defaultOpsType");
        this.clientMetaData = clientMetaData;
        this.defaultOpsType = defaultOpsType;
    }

    public static /* synthetic */ GetOpsTypeContract copy$default(GetOpsTypeContract getOpsTypeContract, ClientMetaData clientMetaData, OpsType opsType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            clientMetaData = getOpsTypeContract.clientMetaData;
        }
        if ((i2 & 2) != 0) {
            opsType = getOpsTypeContract.defaultOpsType;
        }
        return getOpsTypeContract.copy(clientMetaData, opsType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ClientMetaData getClientMetaData() {
        return this.clientMetaData;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OpsType getDefaultOpsType() {
        return this.defaultOpsType;
    }

    public final GetOpsTypeContract copy(ClientMetaData clientMetaData, OpsType defaultOpsType) {
        Intrinsics.checkNotNullParameter(defaultOpsType, "defaultOpsType");
        return new GetOpsTypeContract(clientMetaData, defaultOpsType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetOpsTypeContract)) {
            return false;
        }
        GetOpsTypeContract getOpsTypeContract = (GetOpsTypeContract) other;
        return Intrinsics.areEqual(this.clientMetaData, getOpsTypeContract.clientMetaData) && this.defaultOpsType == getOpsTypeContract.defaultOpsType;
    }

    public final ClientMetaData getClientMetaData() {
        return this.clientMetaData;
    }

    public final OpsType getDefaultOpsType() {
        return this.defaultOpsType;
    }

    public int hashCode() {
        ClientMetaData clientMetaData = this.clientMetaData;
        return this.defaultOpsType.hashCode() + ((clientMetaData == null ? 0 : clientMetaData.hashCode()) * 31);
    }

    public String toString() {
        return "GetOpsTypeContract(clientMetaData=" + this.clientMetaData + ", defaultOpsType=" + this.defaultOpsType + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
