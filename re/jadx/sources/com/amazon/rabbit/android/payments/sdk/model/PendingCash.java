package com.amazon.rabbit.android.payments.sdk.model;

import com.amazon.rabbit.android.data.currency.Money;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PendingCash.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\nHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/model/PendingCash;", "", "transporterId", "", "liability", "Lcom/amazon/rabbit/android/payments/sdk/model/PendingCashLiability;", "breakdown", "", "Lcom/amazon/rabbit/android/payments/sdk/model/PendingCashBreakdown;", "trailingBalance", "Lcom/amazon/rabbit/android/data/currency/Money;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/payments/sdk/model/PendingCashLiability;Ljava/util/List;Lcom/amazon/rabbit/android/data/currency/Money;)V", "getTransporterId", "()Ljava/lang/String;", "getLiability", "()Lcom/amazon/rabbit/android/payments/sdk/model/PendingCashLiability;", "getBreakdown", "()Ljava/util/List;", "getTrailingBalance", "()Lcom/amazon/rabbit/android/data/currency/Money;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PendingCash {
    private final List<PendingCashBreakdown> breakdown;
    private final PendingCashLiability liability;
    private final Money trailingBalance;
    private final String transporterId;

    public PendingCash(String transporterId, PendingCashLiability pendingCashLiability, List<PendingCashBreakdown> list, Money trailingBalance) {
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(trailingBalance, "trailingBalance");
        this.transporterId = transporterId;
        this.liability = pendingCashLiability;
        this.breakdown = list;
        this.trailingBalance = trailingBalance;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PendingCash(String str, PendingCashLiability pendingCashLiability, List list, Money ZERO, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        pendingCashLiability = (i2 & 2) != 0 ? null : pendingCashLiability;
        list = (i2 & 4) != 0 ? null : list;
        if ((i2 & 8) != 0) {
            ZERO = Money.ZERO;
            Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
        }
        this(str, pendingCashLiability, list, ZERO);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PendingCash copy$default(PendingCash pendingCash, String str, PendingCashLiability pendingCashLiability, List list, Money money, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = pendingCash.transporterId;
        }
        if ((i2 & 2) != 0) {
            pendingCashLiability = pendingCash.liability;
        }
        if ((i2 & 4) != 0) {
            list = pendingCash.breakdown;
        }
        if ((i2 & 8) != 0) {
            money = pendingCash.trailingBalance;
        }
        return pendingCash.copy(str, pendingCashLiability, list, money);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTransporterId() {
        return this.transporterId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PendingCashLiability getLiability() {
        return this.liability;
    }

    public final List<PendingCashBreakdown> component3() {
        return this.breakdown;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Money getTrailingBalance() {
        return this.trailingBalance;
    }

    public final PendingCash copy(String transporterId, PendingCashLiability liability, List<PendingCashBreakdown> breakdown, Money trailingBalance) {
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(trailingBalance, "trailingBalance");
        return new PendingCash(transporterId, liability, breakdown, trailingBalance);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingCash)) {
            return false;
        }
        PendingCash pendingCash = (PendingCash) other;
        return Intrinsics.areEqual(this.transporterId, pendingCash.transporterId) && Intrinsics.areEqual(this.liability, pendingCash.liability) && Intrinsics.areEqual(this.breakdown, pendingCash.breakdown) && Intrinsics.areEqual(this.trailingBalance, pendingCash.trailingBalance);
    }

    public final List<PendingCashBreakdown> getBreakdown() {
        return this.breakdown;
    }

    public final PendingCashLiability getLiability() {
        return this.liability;
    }

    public final Money getTrailingBalance() {
        return this.trailingBalance;
    }

    public final String getTransporterId() {
        return this.transporterId;
    }

    public int hashCode() {
        int iHashCode = this.transporterId.hashCode() * 31;
        PendingCashLiability pendingCashLiability = this.liability;
        int iHashCode2 = (iHashCode + (pendingCashLiability == null ? 0 : pendingCashLiability.hashCode())) * 31;
        List<PendingCashBreakdown> list = this.breakdown;
        return this.trailingBalance.hashCode() + ((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31);
    }

    public String toString() {
        return "PendingCash(transporterId=" + this.transporterId + ", liability=" + this.liability + ", breakdown=" + this.breakdown + ", trailingBalance=" + this.trailingBalance + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
