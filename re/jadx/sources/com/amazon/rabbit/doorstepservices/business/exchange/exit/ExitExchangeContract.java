package com.amazon.rabbit.doorstepservices.business.exchange.exit;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.doorstepservices.business.exchange.EVCValue;
import com.amazon.rabbit.doorstepservices.business.exchange.ExchangeResultType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExitExchangeContract.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/business/exchange/exit/ExitExchangeContract;", "", "stopId", "", "evcValue", "Lcom/amazon/rabbit/doorstepservices/business/exchange/EVCValue;", "exchangeResultType", "Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/doorstepservices/business/exchange/EVCValue;Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;)V", "getStopId", "()Ljava/lang/String;", "getEvcValue", "()Lcom/amazon/rabbit/doorstepservices/business/exchange/EVCValue;", "getExchangeResultType", "()Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ExitExchangeContract {
    private final EVCValue evcValue;
    private final ExchangeResultType exchangeResultType;
    private final String stopId;

    public ExitExchangeContract(String stopId, EVCValue evcValue, ExchangeResultType exchangeResultType) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(evcValue, "evcValue");
        Intrinsics.checkNotNullParameter(exchangeResultType, "exchangeResultType");
        this.stopId = stopId;
        this.evcValue = evcValue;
        this.exchangeResultType = exchangeResultType;
    }

    public static /* synthetic */ ExitExchangeContract copy$default(ExitExchangeContract exitExchangeContract, String str, EVCValue eVCValue, ExchangeResultType exchangeResultType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = exitExchangeContract.stopId;
        }
        if ((i2 & 2) != 0) {
            eVCValue = exitExchangeContract.evcValue;
        }
        if ((i2 & 4) != 0) {
            exchangeResultType = exitExchangeContract.exchangeResultType;
        }
        return exitExchangeContract.copy(str, eVCValue, exchangeResultType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final EVCValue getEvcValue() {
        return this.evcValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ExchangeResultType getExchangeResultType() {
        return this.exchangeResultType;
    }

    public final ExitExchangeContract copy(String stopId, EVCValue evcValue, ExchangeResultType exchangeResultType) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(evcValue, "evcValue");
        Intrinsics.checkNotNullParameter(exchangeResultType, "exchangeResultType");
        return new ExitExchangeContract(stopId, evcValue, exchangeResultType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExitExchangeContract)) {
            return false;
        }
        ExitExchangeContract exitExchangeContract = (ExitExchangeContract) other;
        return Intrinsics.areEqual(this.stopId, exitExchangeContract.stopId) && Intrinsics.areEqual(this.evcValue, exitExchangeContract.evcValue) && this.exchangeResultType == exitExchangeContract.exchangeResultType;
    }

    public final EVCValue getEvcValue() {
        return this.evcValue;
    }

    public final ExchangeResultType getExchangeResultType() {
        return this.exchangeResultType;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public int hashCode() {
        return this.exchangeResultType.hashCode() + ((this.evcValue.hashCode() + (this.stopId.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "ExitExchangeContract(stopId=" + this.stopId + ", evcValue=" + this.evcValue + ", exchangeResultType=" + this.exchangeResultType + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
