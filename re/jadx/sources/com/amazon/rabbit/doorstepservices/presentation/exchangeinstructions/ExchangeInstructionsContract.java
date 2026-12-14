package com.amazon.rabbit.doorstepservices.presentation.exchangeinstructions;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.doorstepservices.business.exchange.ExchangeResultType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExchangeInstructionsContract.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeinstructions/ExchangeInstructionsContract;", "", "exchangeResultType", "Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;", "<init>", "(Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;)V", "getExchangeResultType", "()Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;", "setExchangeResultType", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ExchangeInstructionsContract {
    private ExchangeResultType exchangeResultType;

    public ExchangeInstructionsContract(ExchangeResultType exchangeResultType) {
        Intrinsics.checkNotNullParameter(exchangeResultType, "exchangeResultType");
        this.exchangeResultType = exchangeResultType;
    }

    public static /* synthetic */ ExchangeInstructionsContract copy$default(ExchangeInstructionsContract exchangeInstructionsContract, ExchangeResultType exchangeResultType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            exchangeResultType = exchangeInstructionsContract.exchangeResultType;
        }
        return exchangeInstructionsContract.copy(exchangeResultType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ExchangeResultType getExchangeResultType() {
        return this.exchangeResultType;
    }

    public final ExchangeInstructionsContract copy(ExchangeResultType exchangeResultType) {
        Intrinsics.checkNotNullParameter(exchangeResultType, "exchangeResultType");
        return new ExchangeInstructionsContract(exchangeResultType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ExchangeInstructionsContract) && this.exchangeResultType == ((ExchangeInstructionsContract) other).exchangeResultType;
    }

    public final ExchangeResultType getExchangeResultType() {
        return this.exchangeResultType;
    }

    public int hashCode() {
        return this.exchangeResultType.hashCode();
    }

    public final void setExchangeResultType(ExchangeResultType exchangeResultType) {
        Intrinsics.checkNotNullParameter(exchangeResultType, "<set-?>");
        this.exchangeResultType = exchangeResultType;
    }

    public String toString() {
        return "ExchangeInstructionsContract(exchangeResultType=" + this.exchangeResultType + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
