package com.amazon.rabbit.android.payments.sdk.model;

import com.amazon.rabbit.android.data.currency.Money;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PendingCash.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/model/PendingCashLiability;", "", "money", "Lcom/amazon/rabbit/android/data/currency/Money;", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "Ljava/util/Date;", "<init>", "(Lcom/amazon/rabbit/android/data/currency/Money;Ljava/util/Date;)V", "getMoney", "()Lcom/amazon/rabbit/android/data/currency/Money;", "getTimestamp", "()Ljava/util/Date;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PendingCashLiability {
    private final Money money;
    private final Date timestamp;

    public PendingCashLiability(Money money, Date timestamp) {
        Intrinsics.checkNotNullParameter(money, "money");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        this.money = money;
        this.timestamp = timestamp;
    }

    public static /* synthetic */ PendingCashLiability copy$default(PendingCashLiability pendingCashLiability, Money money, Date date, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            money = pendingCashLiability.money;
        }
        if ((i2 & 2) != 0) {
            date = pendingCashLiability.timestamp;
        }
        return pendingCashLiability.copy(money, date);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Money getMoney() {
        return this.money;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Date getTimestamp() {
        return this.timestamp;
    }

    public final PendingCashLiability copy(Money money, Date timestamp) {
        Intrinsics.checkNotNullParameter(money, "money");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        return new PendingCashLiability(money, timestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingCashLiability)) {
            return false;
        }
        PendingCashLiability pendingCashLiability = (PendingCashLiability) other;
        return Intrinsics.areEqual(this.money, pendingCashLiability.money) && Intrinsics.areEqual(this.timestamp, pendingCashLiability.timestamp);
    }

    public final Money getMoney() {
        return this.money;
    }

    public final Date getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return this.timestamp.hashCode() + (this.money.hashCode() * 31);
    }

    public String toString() {
        return "PendingCashLiability(money=" + this.money + ", timestamp=" + this.timestamp + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
