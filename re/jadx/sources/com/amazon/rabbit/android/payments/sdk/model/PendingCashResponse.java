package com.amazon.rabbit.android.payments.sdk.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PendingCashResponse.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0014JB\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014¨\u0006\""}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/model/PendingCashResponse;", "", "transporterId", "", "liability", "Lcom/amazon/rabbit/android/payments/sdk/model/PendingCashLiabilityResponse;", "breakdown", "", "Lcom/amazon/rabbit/android/payments/sdk/model/PendingCashBreakdownResponse;", "trailingBalance", "", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/payments/sdk/model/PendingCashLiabilityResponse;Ljava/util/List;Ljava/lang/Double;)V", "getTransporterId", "()Ljava/lang/String;", "getLiability", "()Lcom/amazon/rabbit/android/payments/sdk/model/PendingCashLiabilityResponse;", "getBreakdown", "()Ljava/util/List;", "getTrailingBalance", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Lcom/amazon/rabbit/android/payments/sdk/model/PendingCashLiabilityResponse;Ljava/util/List;Ljava/lang/Double;)Lcom/amazon/rabbit/android/payments/sdk/model/PendingCashResponse;", "equals", "", "other", "hashCode", "", "toString", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PendingCashResponse {
    private final List<PendingCashBreakdownResponse> breakdown;
    private final PendingCashLiabilityResponse liability;

    @SerializedName("trailing_balance")
    private final Double trailingBalance;
    private final String transporterId;

    public PendingCashResponse(String transporterId, PendingCashLiabilityResponse pendingCashLiabilityResponse, List<PendingCashBreakdownResponse> list, Double d2) {
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        this.transporterId = transporterId;
        this.liability = pendingCashLiabilityResponse;
        this.breakdown = list;
        this.trailingBalance = d2;
    }

    public /* synthetic */ PendingCashResponse(String str, PendingCashLiabilityResponse pendingCashLiabilityResponse, List list, Double d2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : pendingCashLiabilityResponse, (i2 & 4) != 0 ? null : list, (i2 & 8) != 0 ? null : d2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PendingCashResponse copy$default(PendingCashResponse pendingCashResponse, String str, PendingCashLiabilityResponse pendingCashLiabilityResponse, List list, Double d2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = pendingCashResponse.transporterId;
        }
        if ((i2 & 2) != 0) {
            pendingCashLiabilityResponse = pendingCashResponse.liability;
        }
        if ((i2 & 4) != 0) {
            list = pendingCashResponse.breakdown;
        }
        if ((i2 & 8) != 0) {
            d2 = pendingCashResponse.trailingBalance;
        }
        return pendingCashResponse.copy(str, pendingCashLiabilityResponse, list, d2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTransporterId() {
        return this.transporterId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PendingCashLiabilityResponse getLiability() {
        return this.liability;
    }

    public final List<PendingCashBreakdownResponse> component3() {
        return this.breakdown;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getTrailingBalance() {
        return this.trailingBalance;
    }

    public final PendingCashResponse copy(String transporterId, PendingCashLiabilityResponse liability, List<PendingCashBreakdownResponse> breakdown, Double trailingBalance) {
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        return new PendingCashResponse(transporterId, liability, breakdown, trailingBalance);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingCashResponse)) {
            return false;
        }
        PendingCashResponse pendingCashResponse = (PendingCashResponse) other;
        return Intrinsics.areEqual(this.transporterId, pendingCashResponse.transporterId) && Intrinsics.areEqual(this.liability, pendingCashResponse.liability) && Intrinsics.areEqual(this.breakdown, pendingCashResponse.breakdown) && Intrinsics.areEqual((Object) this.trailingBalance, (Object) pendingCashResponse.trailingBalance);
    }

    public final List<PendingCashBreakdownResponse> getBreakdown() {
        return this.breakdown;
    }

    public final PendingCashLiabilityResponse getLiability() {
        return this.liability;
    }

    public final Double getTrailingBalance() {
        return this.trailingBalance;
    }

    public final String getTransporterId() {
        return this.transporterId;
    }

    public int hashCode() {
        int iHashCode = this.transporterId.hashCode() * 31;
        PendingCashLiabilityResponse pendingCashLiabilityResponse = this.liability;
        int iHashCode2 = (iHashCode + (pendingCashLiabilityResponse == null ? 0 : pendingCashLiabilityResponse.hashCode())) * 31;
        List<PendingCashBreakdownResponse> list = this.breakdown;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Double d2 = this.trailingBalance;
        return iHashCode3 + (d2 != null ? d2.hashCode() : 0);
    }

    public String toString() {
        return "PendingCashResponse(transporterId=" + this.transporterId + ", liability=" + this.liability + ", breakdown=" + this.breakdown + ", trailingBalance=" + this.trailingBalance + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
