package com.amazon.rabbit.lmp.earnings.presentation.common.model;

import com.amazon.rabbit.android.data.currency.Money;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderEarningsSummaryPage.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B3\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsSummaryPage;", "", "providerEarnings", "", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "currentBalance", "Lcom/amazon/rabbit/android/data/currency/Money;", "earningsBiller", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;", "earningsPaymentPreference", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/BillerPaymentPreferenceInternal;", "<init>", "(Ljava/util/List;Lcom/amazon/rabbit/android/data/currency/Money;Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/BillerPaymentPreferenceInternal;)V", "getProviderEarnings", "()Ljava/util/List;", "getCurrentBalance", "()Lcom/amazon/rabbit/android/data/currency/Money;", "getEarningsBiller", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsBillerInternal;", "getEarningsPaymentPreference", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/BillerPaymentPreferenceInternal;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ProviderEarningsSummaryPage {
    private final Money currentBalance;
    private final ProviderEarningsBillerInternal earningsBiller;
    private final BillerPaymentPreferenceInternal earningsPaymentPreference;
    private final List<ProviderEarningsInternal> providerEarnings;

    /* JADX WARN: Multi-variable type inference failed */
    public ProviderEarningsSummaryPage(List<? extends ProviderEarningsInternal> providerEarnings, Money money, ProviderEarningsBillerInternal providerEarningsBillerInternal, BillerPaymentPreferenceInternal billerPaymentPreferenceInternal) {
        Intrinsics.checkNotNullParameter(providerEarnings, "providerEarnings");
        this.providerEarnings = providerEarnings;
        this.currentBalance = money;
        this.earningsBiller = providerEarningsBillerInternal;
        this.earningsPaymentPreference = billerPaymentPreferenceInternal;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProviderEarningsSummaryPage copy$default(ProviderEarningsSummaryPage providerEarningsSummaryPage, List list, Money money, ProviderEarningsBillerInternal providerEarningsBillerInternal, BillerPaymentPreferenceInternal billerPaymentPreferenceInternal, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = providerEarningsSummaryPage.providerEarnings;
        }
        if ((i2 & 2) != 0) {
            money = providerEarningsSummaryPage.currentBalance;
        }
        if ((i2 & 4) != 0) {
            providerEarningsBillerInternal = providerEarningsSummaryPage.earningsBiller;
        }
        if ((i2 & 8) != 0) {
            billerPaymentPreferenceInternal = providerEarningsSummaryPage.earningsPaymentPreference;
        }
        return providerEarningsSummaryPage.copy(list, money, providerEarningsBillerInternal, billerPaymentPreferenceInternal);
    }

    public final List<ProviderEarningsInternal> component1() {
        return this.providerEarnings;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Money getCurrentBalance() {
        return this.currentBalance;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ProviderEarningsBillerInternal getEarningsBiller() {
        return this.earningsBiller;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final BillerPaymentPreferenceInternal getEarningsPaymentPreference() {
        return this.earningsPaymentPreference;
    }

    public final ProviderEarningsSummaryPage copy(List<? extends ProviderEarningsInternal> providerEarnings, Money currentBalance, ProviderEarningsBillerInternal earningsBiller, BillerPaymentPreferenceInternal earningsPaymentPreference) {
        Intrinsics.checkNotNullParameter(providerEarnings, "providerEarnings");
        return new ProviderEarningsSummaryPage(providerEarnings, currentBalance, earningsBiller, earningsPaymentPreference);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProviderEarningsSummaryPage)) {
            return false;
        }
        ProviderEarningsSummaryPage providerEarningsSummaryPage = (ProviderEarningsSummaryPage) other;
        return Intrinsics.areEqual(this.providerEarnings, providerEarningsSummaryPage.providerEarnings) && Intrinsics.areEqual(this.currentBalance, providerEarningsSummaryPage.currentBalance) && Intrinsics.areEqual(this.earningsBiller, providerEarningsSummaryPage.earningsBiller) && Intrinsics.areEqual(this.earningsPaymentPreference, providerEarningsSummaryPage.earningsPaymentPreference);
    }

    public final Money getCurrentBalance() {
        return this.currentBalance;
    }

    public final ProviderEarningsBillerInternal getEarningsBiller() {
        return this.earningsBiller;
    }

    public final BillerPaymentPreferenceInternal getEarningsPaymentPreference() {
        return this.earningsPaymentPreference;
    }

    public final List<ProviderEarningsInternal> getProviderEarnings() {
        return this.providerEarnings;
    }

    public int hashCode() {
        int iHashCode = this.providerEarnings.hashCode() * 31;
        Money money = this.currentBalance;
        int iHashCode2 = (iHashCode + (money == null ? 0 : money.hashCode())) * 31;
        ProviderEarningsBillerInternal providerEarningsBillerInternal = this.earningsBiller;
        int iHashCode3 = (iHashCode2 + (providerEarningsBillerInternal == null ? 0 : providerEarningsBillerInternal.hashCode())) * 31;
        BillerPaymentPreferenceInternal billerPaymentPreferenceInternal = this.earningsPaymentPreference;
        return iHashCode3 + (billerPaymentPreferenceInternal != null ? billerPaymentPreferenceInternal.hashCode() : 0);
    }

    public String toString() {
        return "ProviderEarningsSummaryPage(providerEarnings=" + this.providerEarnings + ", currentBalance=" + this.currentBalance + ", earningsBiller=" + this.earningsBiller + ", earningsPaymentPreference=" + this.earningsPaymentPreference + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
