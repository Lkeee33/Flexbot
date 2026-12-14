package com.amazon.rabbit.lmp.earnings.gateway.models;

import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.currency.Money;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BelizeProviderEarnings.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/gateway/models/SettlementAmountDetails;", "", "baseAmount", "Lcom/amazon/rabbit/android/data/currency/Money;", "tipsAmount", "totalAmount", "<init>", "(Lcom/amazon/rabbit/android/data/currency/Money;Lcom/amazon/rabbit/android/data/currency/Money;Lcom/amazon/rabbit/android/data/currency/Money;)V", "getBaseAmount", "()Lcom/amazon/rabbit/android/data/currency/Money;", "getTipsAmount", "getTotalAmount", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SettlementAmountDetails {
    private final Money baseAmount;
    private final Money tipsAmount;
    private final Money totalAmount;

    public SettlementAmountDetails(Money baseAmount, Money tipsAmount, Money totalAmount) {
        Intrinsics.checkNotNullParameter(baseAmount, "baseAmount");
        Intrinsics.checkNotNullParameter(tipsAmount, "tipsAmount");
        Intrinsics.checkNotNullParameter(totalAmount, "totalAmount");
        this.baseAmount = baseAmount;
        this.tipsAmount = tipsAmount;
        this.totalAmount = totalAmount;
    }

    public static /* synthetic */ SettlementAmountDetails copy$default(SettlementAmountDetails settlementAmountDetails, Money money, Money money2, Money money3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            money = settlementAmountDetails.baseAmount;
        }
        if ((i2 & 2) != 0) {
            money2 = settlementAmountDetails.tipsAmount;
        }
        if ((i2 & 4) != 0) {
            money3 = settlementAmountDetails.totalAmount;
        }
        return settlementAmountDetails.copy(money, money2, money3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Money getBaseAmount() {
        return this.baseAmount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Money getTipsAmount() {
        return this.tipsAmount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Money getTotalAmount() {
        return this.totalAmount;
    }

    public final SettlementAmountDetails copy(Money baseAmount, Money tipsAmount, Money totalAmount) {
        Intrinsics.checkNotNullParameter(baseAmount, "baseAmount");
        Intrinsics.checkNotNullParameter(tipsAmount, "tipsAmount");
        Intrinsics.checkNotNullParameter(totalAmount, "totalAmount");
        return new SettlementAmountDetails(baseAmount, tipsAmount, totalAmount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SettlementAmountDetails)) {
            return false;
        }
        SettlementAmountDetails settlementAmountDetails = (SettlementAmountDetails) other;
        return Intrinsics.areEqual(this.baseAmount, settlementAmountDetails.baseAmount) && Intrinsics.areEqual(this.tipsAmount, settlementAmountDetails.tipsAmount) && Intrinsics.areEqual(this.totalAmount, settlementAmountDetails.totalAmount);
    }

    public final Money getBaseAmount() {
        return this.baseAmount;
    }

    public final Money getTipsAmount() {
        return this.tipsAmount;
    }

    public final Money getTotalAmount() {
        return this.totalAmount;
    }

    public int hashCode() {
        return this.totalAmount.hashCode() + PendingValue$$ExternalSyntheticOutline0.m(this.tipsAmount, this.baseAmount.hashCode() * 31, 31);
    }

    public String toString() {
        return "SettlementAmountDetails(baseAmount=" + this.baseAmount + ", tipsAmount=" + this.tipsAmount + ", totalAmount=" + this.totalAmount + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
