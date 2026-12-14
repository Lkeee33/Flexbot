package com.amazon.rabbit.android.payments.sdk.model;

import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.currency.Money;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PendingCash.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/model/PendingCashBreakdown;", "", "collectedFromCustomer", "Lcom/amazon/rabbit/android/data/currency/Money;", "submittedToStation", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "Ljava/util/Date;", "<init>", "(Lcom/amazon/rabbit/android/data/currency/Money;Lcom/amazon/rabbit/android/data/currency/Money;Ljava/util/Date;)V", "getCollectedFromCustomer", "()Lcom/amazon/rabbit/android/data/currency/Money;", "getSubmittedToStation", "getTimestamp", "()Ljava/util/Date;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PendingCashBreakdown {
    private final Money collectedFromCustomer;
    private final Money submittedToStation;
    private final Date timestamp;

    public PendingCashBreakdown(Money collectedFromCustomer, Money submittedToStation, Date timestamp) {
        Intrinsics.checkNotNullParameter(collectedFromCustomer, "collectedFromCustomer");
        Intrinsics.checkNotNullParameter(submittedToStation, "submittedToStation");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        this.collectedFromCustomer = collectedFromCustomer;
        this.submittedToStation = submittedToStation;
        this.timestamp = timestamp;
    }

    public static /* synthetic */ PendingCashBreakdown copy$default(PendingCashBreakdown pendingCashBreakdown, Money money, Money money2, Date date, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            money = pendingCashBreakdown.collectedFromCustomer;
        }
        if ((i2 & 2) != 0) {
            money2 = pendingCashBreakdown.submittedToStation;
        }
        if ((i2 & 4) != 0) {
            date = pendingCashBreakdown.timestamp;
        }
        return pendingCashBreakdown.copy(money, money2, date);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Money getCollectedFromCustomer() {
        return this.collectedFromCustomer;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Money getSubmittedToStation() {
        return this.submittedToStation;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Date getTimestamp() {
        return this.timestamp;
    }

    public final PendingCashBreakdown copy(Money collectedFromCustomer, Money submittedToStation, Date timestamp) {
        Intrinsics.checkNotNullParameter(collectedFromCustomer, "collectedFromCustomer");
        Intrinsics.checkNotNullParameter(submittedToStation, "submittedToStation");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        return new PendingCashBreakdown(collectedFromCustomer, submittedToStation, timestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingCashBreakdown)) {
            return false;
        }
        PendingCashBreakdown pendingCashBreakdown = (PendingCashBreakdown) other;
        return Intrinsics.areEqual(this.collectedFromCustomer, pendingCashBreakdown.collectedFromCustomer) && Intrinsics.areEqual(this.submittedToStation, pendingCashBreakdown.submittedToStation) && Intrinsics.areEqual(this.timestamp, pendingCashBreakdown.timestamp);
    }

    public final Money getCollectedFromCustomer() {
        return this.collectedFromCustomer;
    }

    public final Money getSubmittedToStation() {
        return this.submittedToStation;
    }

    public final Date getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return this.timestamp.hashCode() + PendingValue$$ExternalSyntheticOutline0.m(this.submittedToStation, this.collectedFromCustomer.hashCode() * 31, 31);
    }

    public String toString() {
        return "PendingCashBreakdown(collectedFromCustomer=" + this.collectedFromCustomer + ", submittedToStation=" + this.submittedToStation + ", timestamp=" + this.timestamp + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
