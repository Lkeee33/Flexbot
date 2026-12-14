package com.amazon.rabbit.doorstepservices.presentation.exchangeconsolidatedsummaryphase2;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ExchangeConsolidatedSummaryPhase2Contract.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u000e\u0010\u000e\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u000fJ\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummaryphase2/ExchangeSummaryPhase2Result;", "", "isExchangeSummaryShown", "", "exchangeSummaryNotificationResendAttempt", "", "<init>", "(ZI)V", "isExchangeSummaryShown$RabbitAndroidDoorStepServices_release", "()Z", "getExchangeSummaryNotificationResendAttempt$RabbitAndroidDoorStepServices_release", "()I", "component1", "component1$RabbitAndroidDoorStepServices_release", "component2", "component2$RabbitAndroidDoorStepServices_release", "copy", "equals", "other", "hashCode", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ExchangeSummaryPhase2Result {
    private final int exchangeSummaryNotificationResendAttempt;
    private final boolean isExchangeSummaryShown;

    public ExchangeSummaryPhase2Result(boolean z2, int i2) {
        this.isExchangeSummaryShown = z2;
        this.exchangeSummaryNotificationResendAttempt = i2;
    }

    public /* synthetic */ ExchangeSummaryPhase2Result(boolean z2, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z2, i2);
    }

    public static /* synthetic */ ExchangeSummaryPhase2Result copy$default(ExchangeSummaryPhase2Result exchangeSummaryPhase2Result, boolean z2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = exchangeSummaryPhase2Result.isExchangeSummaryShown;
        }
        if ((i3 & 2) != 0) {
            i2 = exchangeSummaryPhase2Result.exchangeSummaryNotificationResendAttempt;
        }
        return exchangeSummaryPhase2Result.copy(z2, i2);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidDoorStepServices_release, reason: from getter */
    public final boolean getIsExchangeSummaryShown() {
        return this.isExchangeSummaryShown;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidDoorStepServices_release, reason: from getter */
    public final int getExchangeSummaryNotificationResendAttempt() {
        return this.exchangeSummaryNotificationResendAttempt;
    }

    public final ExchangeSummaryPhase2Result copy(boolean isExchangeSummaryShown, int exchangeSummaryNotificationResendAttempt) {
        return new ExchangeSummaryPhase2Result(isExchangeSummaryShown, exchangeSummaryNotificationResendAttempt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExchangeSummaryPhase2Result)) {
            return false;
        }
        ExchangeSummaryPhase2Result exchangeSummaryPhase2Result = (ExchangeSummaryPhase2Result) other;
        return this.isExchangeSummaryShown == exchangeSummaryPhase2Result.isExchangeSummaryShown && this.exchangeSummaryNotificationResendAttempt == exchangeSummaryPhase2Result.exchangeSummaryNotificationResendAttempt;
    }

    public final int getExchangeSummaryNotificationResendAttempt$RabbitAndroidDoorStepServices_release() {
        return this.exchangeSummaryNotificationResendAttempt;
    }

    public int hashCode() {
        return Integer.hashCode(this.exchangeSummaryNotificationResendAttempt) + (Boolean.hashCode(this.isExchangeSummaryShown) * 31);
    }

    public final boolean isExchangeSummaryShown$RabbitAndroidDoorStepServices_release() {
        return this.isExchangeSummaryShown;
    }

    public String toString() {
        return "ExchangeSummaryPhase2Result(isExchangeSummaryShown=" + this.isExchangeSummaryShown + ", exchangeSummaryNotificationResendAttempt=" + this.exchangeSummaryNotificationResendAttempt + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
