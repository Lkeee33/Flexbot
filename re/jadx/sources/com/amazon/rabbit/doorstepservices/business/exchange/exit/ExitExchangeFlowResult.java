package com.amazon.rabbit.doorstepservices.business.exchange.exit;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.doorstepservices.business.exchange.EVCValue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExitExchangeContract.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/business/exchange/exit/ExitExchangeFlowResult;", "", "status", "", "evcValue", "Lcom/amazon/rabbit/doorstepservices/business/exchange/EVCValue;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/doorstepservices/business/exchange/EVCValue;)V", "getStatus", "()Ljava/lang/String;", "getEvcValue", "()Lcom/amazon/rabbit/doorstepservices/business/exchange/EVCValue;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ExitExchangeFlowResult {
    private final EVCValue evcValue;
    private final String status;

    public ExitExchangeFlowResult(String status, EVCValue evcValue) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(evcValue, "evcValue");
        this.status = status;
        this.evcValue = evcValue;
    }

    public static /* synthetic */ ExitExchangeFlowResult copy$default(ExitExchangeFlowResult exitExchangeFlowResult, String str, EVCValue eVCValue, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = exitExchangeFlowResult.status;
        }
        if ((i2 & 2) != 0) {
            eVCValue = exitExchangeFlowResult.evcValue;
        }
        return exitExchangeFlowResult.copy(str, eVCValue);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final EVCValue getEvcValue() {
        return this.evcValue;
    }

    public final ExitExchangeFlowResult copy(String status, EVCValue evcValue) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(evcValue, "evcValue");
        return new ExitExchangeFlowResult(status, evcValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExitExchangeFlowResult)) {
            return false;
        }
        ExitExchangeFlowResult exitExchangeFlowResult = (ExitExchangeFlowResult) other;
        return Intrinsics.areEqual(this.status, exitExchangeFlowResult.status) && Intrinsics.areEqual(this.evcValue, exitExchangeFlowResult.evcValue);
    }

    public final EVCValue getEvcValue() {
        return this.evcValue;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        return this.evcValue.hashCode() + (this.status.hashCode() * 31);
    }

    public String toString() {
        return "ExitExchangeFlowResult(status=" + this.status + ", evcValue=" + this.evcValue + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
