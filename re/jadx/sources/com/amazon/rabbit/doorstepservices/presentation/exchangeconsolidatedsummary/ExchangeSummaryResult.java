package com.amazon.rabbit.doorstepservices.presentation.exchangeconsolidatedsummary;

import a.F$$ExternalSyntheticOutline0;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.doorstepservices.business.exchange.ExchangeResultType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ExchangeConsolidatedSummaryContract.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0011J\u000e\u0010\u0012\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u0013J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÀ\u0003¢\u0006\u0002\b\u0015J)\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ExchangeSummaryResult;", "", "isExchangeSummaryShown", "", "exchangeSummaryNotificationResendAttempt", "", "customerChoice", "Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;", "<init>", "(ZILcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;)V", "isExchangeSummaryShown$RabbitAndroidDoorStepServices_release", "()Z", "getExchangeSummaryNotificationResendAttempt$RabbitAndroidDoorStepServices_release", "()I", "getCustomerChoice$RabbitAndroidDoorStepServices_release", "()Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;", "component1", "component1$RabbitAndroidDoorStepServices_release", "component2", "component2$RabbitAndroidDoorStepServices_release", "component3", "component3$RabbitAndroidDoorStepServices_release", "copy", "equals", "other", "hashCode", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ExchangeSummaryResult {
    private final ExchangeResultType customerChoice;
    private final int exchangeSummaryNotificationResendAttempt;
    private final boolean isExchangeSummaryShown;

    public ExchangeSummaryResult(boolean z2, int i2, ExchangeResultType exchangeResultType) {
        this.isExchangeSummaryShown = z2;
        this.exchangeSummaryNotificationResendAttempt = i2;
        this.customerChoice = exchangeResultType;
    }

    public /* synthetic */ ExchangeSummaryResult(boolean z2, int i2, ExchangeResultType exchangeResultType, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z2, i2, (i3 & 4) != 0 ? null : exchangeResultType);
    }

    public static /* synthetic */ ExchangeSummaryResult copy$default(ExchangeSummaryResult exchangeSummaryResult, boolean z2, int i2, ExchangeResultType exchangeResultType, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = exchangeSummaryResult.isExchangeSummaryShown;
        }
        if ((i3 & 2) != 0) {
            i2 = exchangeSummaryResult.exchangeSummaryNotificationResendAttempt;
        }
        if ((i3 & 4) != 0) {
            exchangeResultType = exchangeSummaryResult.customerChoice;
        }
        return exchangeSummaryResult.copy(z2, i2, exchangeResultType);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidDoorStepServices_release, reason: from getter */
    public final boolean getIsExchangeSummaryShown() {
        return this.isExchangeSummaryShown;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidDoorStepServices_release, reason: from getter */
    public final int getExchangeSummaryNotificationResendAttempt() {
        return this.exchangeSummaryNotificationResendAttempt;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidDoorStepServices_release, reason: from getter */
    public final ExchangeResultType getCustomerChoice() {
        return this.customerChoice;
    }

    public final ExchangeSummaryResult copy(boolean isExchangeSummaryShown, int exchangeSummaryNotificationResendAttempt, ExchangeResultType customerChoice) {
        return new ExchangeSummaryResult(isExchangeSummaryShown, exchangeSummaryNotificationResendAttempt, customerChoice);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExchangeSummaryResult)) {
            return false;
        }
        ExchangeSummaryResult exchangeSummaryResult = (ExchangeSummaryResult) other;
        return this.isExchangeSummaryShown == exchangeSummaryResult.isExchangeSummaryShown && this.exchangeSummaryNotificationResendAttempt == exchangeSummaryResult.exchangeSummaryNotificationResendAttempt && this.customerChoice == exchangeSummaryResult.customerChoice;
    }

    public final ExchangeResultType getCustomerChoice$RabbitAndroidDoorStepServices_release() {
        return this.customerChoice;
    }

    public final int getExchangeSummaryNotificationResendAttempt$RabbitAndroidDoorStepServices_release() {
        return this.exchangeSummaryNotificationResendAttempt;
    }

    public int hashCode() {
        int iM = F$$ExternalSyntheticOutline0.m(this.exchangeSummaryNotificationResendAttempt, Boolean.hashCode(this.isExchangeSummaryShown) * 31, 31);
        ExchangeResultType exchangeResultType = this.customerChoice;
        return iM + (exchangeResultType == null ? 0 : exchangeResultType.hashCode());
    }

    public final boolean isExchangeSummaryShown$RabbitAndroidDoorStepServices_release() {
        return this.isExchangeSummaryShown;
    }

    public String toString() {
        boolean z2 = this.isExchangeSummaryShown;
        int i2 = this.exchangeSummaryNotificationResendAttempt;
        ExchangeResultType exchangeResultType = this.customerChoice;
        StringBuilder sbM = ByteBufferAllocator$$ExternalSyntheticLambda0.m("ExchangeSummaryResult(isExchangeSummaryShown=", i2, ", exchangeSummaryNotificationResendAttempt=", ", customerChoice=", z2);
        sbM.append(exchangeResultType);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
