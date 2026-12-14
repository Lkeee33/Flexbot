package com.amazon.rabbit.lmp.earnings.gateway.models;

import a.D$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BelizeProviderEarnings.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/gateway/models/GetEarningsForInvoiceResponse;", "", "earningsId", "", "earningsBusiness", "Lcom/amazon/rabbit/lmp/earnings/gateway/models/EarningsBusiness;", "providerEarningsList", "", "Lcom/amazon/rabbit/lmp/earnings/gateway/models/ProviderEarnings;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/lmp/earnings/gateway/models/EarningsBusiness;Ljava/util/List;)V", "getEarningsId", "()Ljava/lang/String;", "getEarningsBusiness", "()Lcom/amazon/rabbit/lmp/earnings/gateway/models/EarningsBusiness;", "getProviderEarningsList", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GetEarningsForInvoiceResponse {
    private final EarningsBusiness earningsBusiness;
    private final String earningsId;
    private final List<ProviderEarnings> providerEarningsList;

    /* JADX WARN: Multi-variable type inference failed */
    public GetEarningsForInvoiceResponse(String earningsId, EarningsBusiness earningsBusiness, List<? extends ProviderEarnings> providerEarningsList) {
        Intrinsics.checkNotNullParameter(earningsId, "earningsId");
        Intrinsics.checkNotNullParameter(providerEarningsList, "providerEarningsList");
        this.earningsId = earningsId;
        this.earningsBusiness = earningsBusiness;
        this.providerEarningsList = providerEarningsList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetEarningsForInvoiceResponse copy$default(GetEarningsForInvoiceResponse getEarningsForInvoiceResponse, String str, EarningsBusiness earningsBusiness, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = getEarningsForInvoiceResponse.earningsId;
        }
        if ((i2 & 2) != 0) {
            earningsBusiness = getEarningsForInvoiceResponse.earningsBusiness;
        }
        if ((i2 & 4) != 0) {
            list = getEarningsForInvoiceResponse.providerEarningsList;
        }
        return getEarningsForInvoiceResponse.copy(str, earningsBusiness, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEarningsId() {
        return this.earningsId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final EarningsBusiness getEarningsBusiness() {
        return this.earningsBusiness;
    }

    public final List<ProviderEarnings> component3() {
        return this.providerEarningsList;
    }

    public final GetEarningsForInvoiceResponse copy(String earningsId, EarningsBusiness earningsBusiness, List<? extends ProviderEarnings> providerEarningsList) {
        Intrinsics.checkNotNullParameter(earningsId, "earningsId");
        Intrinsics.checkNotNullParameter(providerEarningsList, "providerEarningsList");
        return new GetEarningsForInvoiceResponse(earningsId, earningsBusiness, providerEarningsList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetEarningsForInvoiceResponse)) {
            return false;
        }
        GetEarningsForInvoiceResponse getEarningsForInvoiceResponse = (GetEarningsForInvoiceResponse) other;
        return Intrinsics.areEqual(this.earningsId, getEarningsForInvoiceResponse.earningsId) && this.earningsBusiness == getEarningsForInvoiceResponse.earningsBusiness && Intrinsics.areEqual(this.providerEarningsList, getEarningsForInvoiceResponse.providerEarningsList);
    }

    public final EarningsBusiness getEarningsBusiness() {
        return this.earningsBusiness;
    }

    public final String getEarningsId() {
        return this.earningsId;
    }

    public final List<ProviderEarnings> getProviderEarningsList() {
        return this.providerEarningsList;
    }

    public int hashCode() {
        int iHashCode = this.earningsId.hashCode() * 31;
        EarningsBusiness earningsBusiness = this.earningsBusiness;
        return this.providerEarningsList.hashCode() + ((iHashCode + (earningsBusiness == null ? 0 : earningsBusiness.hashCode())) * 31);
    }

    public String toString() {
        String str = this.earningsId;
        EarningsBusiness earningsBusiness = this.earningsBusiness;
        List<ProviderEarnings> list = this.providerEarningsList;
        StringBuilder sb = new StringBuilder("GetEarningsForInvoiceResponse(earningsId=");
        sb.append(str);
        sb.append(", earningsBusiness=");
        sb.append(earningsBusiness);
        sb.append(", providerEarningsList=");
        return D$$ExternalSyntheticOutline0.m(sb, list, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
