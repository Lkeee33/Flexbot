package com.amazon.rabbit.lmp.earnings.gateway.models;

import a.B$$ExternalSyntheticOutline0;
import a.V$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.currency.Money;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BelizeProviderEarnings.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\fHÆ\u0003JU\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0014\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010%\u001a\u00020&HÖ\u0081\u0004J\n\u0010'\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019¨\u0006("}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/gateway/models/GetProviderEarningsSummaryResponse;", "", "nextPageToken", "", "providerEarningsList", "", "Lcom/amazon/rabbit/lmp/earnings/gateway/models/ProviderEarnings;", "currentBalance", "Lcom/amazon/rabbit/android/data/currency/Money;", "biller", "Lcom/amazon/rabbit/lmp/earnings/gateway/models/ProviderEarningsBiller;", "billerPaymentPreferences", "Lcom/amazon/rabbit/lmp/earnings/gateway/models/BillerPaymentPreferences;", "activeBillerPaymentPreferences", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/amazon/rabbit/android/data/currency/Money;Lcom/amazon/rabbit/lmp/earnings/gateway/models/ProviderEarningsBiller;Lcom/amazon/rabbit/lmp/earnings/gateway/models/BillerPaymentPreferences;Lcom/amazon/rabbit/lmp/earnings/gateway/models/BillerPaymentPreferences;)V", "getNextPageToken", "()Ljava/lang/String;", "getProviderEarningsList", "()Ljava/util/List;", "getCurrentBalance", "()Lcom/amazon/rabbit/android/data/currency/Money;", "getBiller", "()Lcom/amazon/rabbit/lmp/earnings/gateway/models/ProviderEarningsBiller;", "getBillerPaymentPreferences", "()Lcom/amazon/rabbit/lmp/earnings/gateway/models/BillerPaymentPreferences;", "getActiveBillerPaymentPreferences", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GetProviderEarningsSummaryResponse {
    private final BillerPaymentPreferences activeBillerPaymentPreferences;
    private final ProviderEarningsBiller biller;
    private final BillerPaymentPreferences billerPaymentPreferences;
    private final Money currentBalance;
    private final String nextPageToken;
    private final List<ProviderEarnings> providerEarningsList;

    /* JADX WARN: Multi-variable type inference failed */
    public GetProviderEarningsSummaryResponse(String str, List<? extends ProviderEarnings> providerEarningsList, Money money, ProviderEarningsBiller providerEarningsBiller, BillerPaymentPreferences billerPaymentPreferences, BillerPaymentPreferences billerPaymentPreferences2) {
        Intrinsics.checkNotNullParameter(providerEarningsList, "providerEarningsList");
        this.nextPageToken = str;
        this.providerEarningsList = providerEarningsList;
        this.currentBalance = money;
        this.biller = providerEarningsBiller;
        this.billerPaymentPreferences = billerPaymentPreferences;
        this.activeBillerPaymentPreferences = billerPaymentPreferences2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetProviderEarningsSummaryResponse copy$default(GetProviderEarningsSummaryResponse getProviderEarningsSummaryResponse, String str, List list, Money money, ProviderEarningsBiller providerEarningsBiller, BillerPaymentPreferences billerPaymentPreferences, BillerPaymentPreferences billerPaymentPreferences2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = getProviderEarningsSummaryResponse.nextPageToken;
        }
        if ((i2 & 2) != 0) {
            list = getProviderEarningsSummaryResponse.providerEarningsList;
        }
        if ((i2 & 4) != 0) {
            money = getProviderEarningsSummaryResponse.currentBalance;
        }
        if ((i2 & 8) != 0) {
            providerEarningsBiller = getProviderEarningsSummaryResponse.biller;
        }
        if ((i2 & 16) != 0) {
            billerPaymentPreferences = getProviderEarningsSummaryResponse.billerPaymentPreferences;
        }
        if ((i2 & 32) != 0) {
            billerPaymentPreferences2 = getProviderEarningsSummaryResponse.activeBillerPaymentPreferences;
        }
        BillerPaymentPreferences billerPaymentPreferences3 = billerPaymentPreferences;
        BillerPaymentPreferences billerPaymentPreferences4 = billerPaymentPreferences2;
        return getProviderEarningsSummaryResponse.copy(str, list, money, providerEarningsBiller, billerPaymentPreferences3, billerPaymentPreferences4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNextPageToken() {
        return this.nextPageToken;
    }

    public final List<ProviderEarnings> component2() {
        return this.providerEarningsList;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Money getCurrentBalance() {
        return this.currentBalance;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ProviderEarningsBiller getBiller() {
        return this.biller;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final BillerPaymentPreferences getBillerPaymentPreferences() {
        return this.billerPaymentPreferences;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final BillerPaymentPreferences getActiveBillerPaymentPreferences() {
        return this.activeBillerPaymentPreferences;
    }

    public final GetProviderEarningsSummaryResponse copy(String nextPageToken, List<? extends ProviderEarnings> providerEarningsList, Money currentBalance, ProviderEarningsBiller biller, BillerPaymentPreferences billerPaymentPreferences, BillerPaymentPreferences activeBillerPaymentPreferences) {
        Intrinsics.checkNotNullParameter(providerEarningsList, "providerEarningsList");
        return new GetProviderEarningsSummaryResponse(nextPageToken, providerEarningsList, currentBalance, biller, billerPaymentPreferences, activeBillerPaymentPreferences);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetProviderEarningsSummaryResponse)) {
            return false;
        }
        GetProviderEarningsSummaryResponse getProviderEarningsSummaryResponse = (GetProviderEarningsSummaryResponse) other;
        return Intrinsics.areEqual(this.nextPageToken, getProviderEarningsSummaryResponse.nextPageToken) && Intrinsics.areEqual(this.providerEarningsList, getProviderEarningsSummaryResponse.providerEarningsList) && Intrinsics.areEqual(this.currentBalance, getProviderEarningsSummaryResponse.currentBalance) && Intrinsics.areEqual(this.biller, getProviderEarningsSummaryResponse.biller) && Intrinsics.areEqual(this.billerPaymentPreferences, getProviderEarningsSummaryResponse.billerPaymentPreferences) && Intrinsics.areEqual(this.activeBillerPaymentPreferences, getProviderEarningsSummaryResponse.activeBillerPaymentPreferences);
    }

    public final BillerPaymentPreferences getActiveBillerPaymentPreferences() {
        return this.activeBillerPaymentPreferences;
    }

    public final ProviderEarningsBiller getBiller() {
        return this.biller;
    }

    public final BillerPaymentPreferences getBillerPaymentPreferences() {
        return this.billerPaymentPreferences;
    }

    public final Money getCurrentBalance() {
        return this.currentBalance;
    }

    public final String getNextPageToken() {
        return this.nextPageToken;
    }

    public final List<ProviderEarnings> getProviderEarningsList() {
        return this.providerEarningsList;
    }

    public int hashCode() {
        String str = this.nextPageToken;
        int iM = B$$ExternalSyntheticOutline0.m((str == null ? 0 : str.hashCode()) * 31, 31, this.providerEarningsList);
        Money money = this.currentBalance;
        int iHashCode = (iM + (money == null ? 0 : money.hashCode())) * 31;
        ProviderEarningsBiller providerEarningsBiller = this.biller;
        int iHashCode2 = (iHashCode + (providerEarningsBiller == null ? 0 : providerEarningsBiller.hashCode())) * 31;
        BillerPaymentPreferences billerPaymentPreferences = this.billerPaymentPreferences;
        int iHashCode3 = (iHashCode2 + (billerPaymentPreferences == null ? 0 : billerPaymentPreferences.hashCode())) * 31;
        BillerPaymentPreferences billerPaymentPreferences2 = this.activeBillerPaymentPreferences;
        return iHashCode3 + (billerPaymentPreferences2 != null ? billerPaymentPreferences2.hashCode() : 0);
    }

    public String toString() {
        String str = this.nextPageToken;
        List<ProviderEarnings> list = this.providerEarningsList;
        Money money = this.currentBalance;
        ProviderEarningsBiller providerEarningsBiller = this.biller;
        BillerPaymentPreferences billerPaymentPreferences = this.billerPaymentPreferences;
        BillerPaymentPreferences billerPaymentPreferences2 = this.activeBillerPaymentPreferences;
        StringBuilder sbM = V$$ExternalSyntheticOutline0.m("GetProviderEarningsSummaryResponse(nextPageToken=", str, ", providerEarningsList=", ", currentBalance=", list);
        sbM.append(money);
        sbM.append(", biller=");
        sbM.append(providerEarningsBiller);
        sbM.append(", billerPaymentPreferences=");
        sbM.append(billerPaymentPreferences);
        sbM.append(", activeBillerPaymentPreferences=");
        sbM.append(billerPaymentPreferences2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
