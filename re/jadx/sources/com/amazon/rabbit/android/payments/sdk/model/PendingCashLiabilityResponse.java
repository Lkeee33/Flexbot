package com.amazon.rabbit.android.payments.sdk.model;

import a.F$$ExternalSyntheticOutline2;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PendingCashResponse.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/model/PendingCashLiabilityResponse;", "", "amount", "", "currency", "", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "<init>", "(DLjava/lang/String;J)V", "getAmount", "()D", "getCurrency", "()Ljava/lang/String;", "getTimestamp", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PendingCashLiabilityResponse {
    private final double amount;
    private final String currency;
    private final long timestamp;

    public PendingCashLiabilityResponse(double d2, String currency, long j2) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        this.amount = d2;
        this.currency = currency;
        this.timestamp = j2;
    }

    public static /* synthetic */ PendingCashLiabilityResponse copy$default(PendingCashLiabilityResponse pendingCashLiabilityResponse, double d2, String str, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = pendingCashLiabilityResponse.amount;
        }
        double d3 = d2;
        if ((i2 & 2) != 0) {
            str = pendingCashLiabilityResponse.currency;
        }
        String str2 = str;
        if ((i2 & 4) != 0) {
            j2 = pendingCashLiabilityResponse.timestamp;
        }
        return pendingCashLiabilityResponse.copy(d3, str2, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    public final PendingCashLiabilityResponse copy(double amount, String currency, long timestamp) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        return new PendingCashLiabilityResponse(amount, currency, timestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingCashLiabilityResponse)) {
            return false;
        }
        PendingCashLiabilityResponse pendingCashLiabilityResponse = (PendingCashLiabilityResponse) other;
        return Double.compare(this.amount, pendingCashLiabilityResponse.amount) == 0 && Intrinsics.areEqual(this.currency, pendingCashLiabilityResponse.currency) && this.timestamp == pendingCashLiabilityResponse.timestamp;
    }

    public final double getAmount() {
        return this.amount;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return Long.hashCode(this.timestamp) + c$$ExternalSyntheticOutline0.m(Double.hashCode(this.amount) * 31, 31, this.currency);
    }

    public String toString() {
        double d2 = this.amount;
        String str = this.currency;
        long j2 = this.timestamp;
        StringBuilder sb = new StringBuilder("PendingCashLiabilityResponse(amount=");
        sb.append(d2);
        sb.append(", currency=");
        sb.append(str);
        return F$$ExternalSyntheticOutline2.m(j2, ", timestamp=", CrashDetailKeys.CLOSED_PARENTHESIS, sb);
    }
}
