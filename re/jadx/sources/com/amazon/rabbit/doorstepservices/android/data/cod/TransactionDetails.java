package com.amazon.rabbit.doorstepservices.android.data.cod;

import com.amazon.rabbit.android.data.currency.Money;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.common.base.Optional;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransactionDetails.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\n\u0010\u0012\u001a\u00020\bH\u0096\u0080\u0004J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\u0012\u0010\u0016\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0004J\n\u0010\u0017\u001a\u00020\u0018H\u0096\u0080\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u00118\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/android/data/cod/TransactionDetails;", "", "totalCashTendered", "Lcom/amazon/rabbit/android/data/currency/Money;", "paidWithCard", "cashChangeReturned", "svaCashLoadAmount", "id", "", "<init>", "(Lcom/amazon/rabbit/android/data/currency/Money;Lcom/amazon/rabbit/android/data/currency/Money;Lcom/amazon/rabbit/android/data/currency/Money;Lcom/amazon/rabbit/android/data/currency/Money;Ljava/lang/String;)V", "getTotalCashTendered", "()Lcom/amazon/rabbit/android/data/currency/Money;", "getPaidWithCard", "getCashChangeReturned", "getSvaCashLoadAmount", "transactionId", "Lcom/google/common/base/Optional;", "toString", "equals", "", "other", "canEqual", "hashCode", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TransactionDetails {
    private final Money cashChangeReturned;
    private final Money paidWithCard;
    private final Money svaCashLoadAmount;
    private final Money totalCashTendered;
    public final Optional<String> transactionId;

    public TransactionDetails(Money money, Money money2, Money money3, Money money4, String str) {
        this.totalCashTendered = money;
        this.paidWithCard = money2;
        this.cashChangeReturned = money3;
        this.svaCashLoadAmount = money4;
        Optional<String> optionalFromNullable = Optional.fromNullable(str);
        Intrinsics.checkNotNullExpressionValue(optionalFromNullable, "fromNullable(...)");
        this.transactionId = optionalFromNullable;
    }

    public final boolean canEqual(Object other) {
        return other instanceof TransactionDetails;
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof TransactionDetails)) {
            return false;
        }
        TransactionDetails transactionDetails = (TransactionDetails) other;
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type kotlin.Any");
        if (!transactionDetails.canEqual(this)) {
            return false;
        }
        Money money = this.totalCashTendered;
        Money money2 = transactionDetails.totalCashTendered;
        if (money != null ? !Intrinsics.areEqual(money, money2) : money2 != null) {
            return false;
        }
        Money money3 = this.paidWithCard;
        Money money4 = transactionDetails.paidWithCard;
        if (money3 != null ? !Intrinsics.areEqual(money3, money4) : money4 != null) {
            return false;
        }
        Money money5 = this.cashChangeReturned;
        Money money6 = transactionDetails.cashChangeReturned;
        if (money5 != null ? !Intrinsics.areEqual(money5, money6) : money6 != null) {
            return false;
        }
        Money money7 = this.svaCashLoadAmount;
        Money money8 = transactionDetails.svaCashLoadAmount;
        if (money7 != null ? Intrinsics.areEqual(money7, money8) : money8 == null) {
            return Intrinsics.areEqual(this.transactionId, transactionDetails.transactionId);
        }
        return false;
    }

    public final Money getCashChangeReturned() {
        return this.cashChangeReturned;
    }

    public final Money getPaidWithCard() {
        return this.paidWithCard;
    }

    public final Money getSvaCashLoadAmount() {
        return this.svaCashLoadAmount;
    }

    public final Money getTotalCashTendered() {
        return this.totalCashTendered;
    }

    public int hashCode() {
        Money money = this.totalCashTendered;
        int iHashCode = money != null ? money.hashCode() : 43;
        Money money2 = this.paidWithCard;
        int iHashCode2 = ((iHashCode + 59) * 59) + (money2 != null ? money2.hashCode() : 43);
        Money money3 = this.cashChangeReturned;
        int iHashCode3 = (iHashCode2 * 59) + (money3 != null ? money3.hashCode() : 43);
        Money money4 = this.svaCashLoadAmount;
        return this.transactionId.hashCode() + (((iHashCode3 * 59) + (money4 != null ? money4.hashCode() : 43)) * 59);
    }

    public String toString() {
        return "TransactionDetails(totalCashTendered=" + this.totalCashTendered + ", paidWithCard=" + this.paidWithCard + ", cashChangeReturned=" + this.cashChangeReturned + ", svaCashLoadAmount=" + this.svaCashLoadAmount + ", transactionId=" + this.transactionId + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
