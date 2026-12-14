package com.amazon.rabbit.doorstepservices.business.exchange.calculation;

import a.J$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.doorstepservices.business.exchange.EVCValue;
import com.amazon.rabbit.doorstepservices.business.exchange.ExchangeResultType;
import com.google.crypto.tink.aead.AesGcmSivProtoSerialization$$ExternalSyntheticLambda1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CalculateEVCContract.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/business/exchange/calculation/CalculateEVCResult;", "", "changedEvcValue", "Lcom/amazon/rabbit/doorstepservices/business/exchange/EVCValue;", "exchangeResultType", "Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;", "isHelpMenuCancelSelected", "", "isNonVCQuestionFailed", "<init>", "(Lcom/amazon/rabbit/doorstepservices/business/exchange/EVCValue;Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;ZZ)V", "getChangedEvcValue", "()Lcom/amazon/rabbit/doorstepservices/business/exchange/EVCValue;", "getExchangeResultType", "()Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;", "setExchangeResultType", "(Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;)V", "()Z", "setHelpMenuCancelSelected", "(Z)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CalculateEVCResult {
    private final EVCValue changedEvcValue;
    private ExchangeResultType exchangeResultType;
    private boolean isHelpMenuCancelSelected;
    private final boolean isNonVCQuestionFailed;

    public CalculateEVCResult(EVCValue changedEvcValue, ExchangeResultType exchangeResultType, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(changedEvcValue, "changedEvcValue");
        Intrinsics.checkNotNullParameter(exchangeResultType, "exchangeResultType");
        this.changedEvcValue = changedEvcValue;
        this.exchangeResultType = exchangeResultType;
        this.isHelpMenuCancelSelected = z2;
        this.isNonVCQuestionFailed = z3;
    }

    public /* synthetic */ CalculateEVCResult(EVCValue eVCValue, ExchangeResultType exchangeResultType, boolean z2, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVCValue, (i2 & 2) != 0 ? ExchangeResultType.EXCHANGE_SUCCESS : exchangeResultType, (i2 & 4) != 0 ? false : z2, (i2 & 8) != 0 ? false : z3);
    }

    public static /* synthetic */ CalculateEVCResult copy$default(CalculateEVCResult calculateEVCResult, EVCValue eVCValue, ExchangeResultType exchangeResultType, boolean z2, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            eVCValue = calculateEVCResult.changedEvcValue;
        }
        if ((i2 & 2) != 0) {
            exchangeResultType = calculateEVCResult.exchangeResultType;
        }
        if ((i2 & 4) != 0) {
            z2 = calculateEVCResult.isHelpMenuCancelSelected;
        }
        if ((i2 & 8) != 0) {
            z3 = calculateEVCResult.isNonVCQuestionFailed;
        }
        return calculateEVCResult.copy(eVCValue, exchangeResultType, z2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final EVCValue getChangedEvcValue() {
        return this.changedEvcValue;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ExchangeResultType getExchangeResultType() {
        return this.exchangeResultType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsHelpMenuCancelSelected() {
        return this.isHelpMenuCancelSelected;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsNonVCQuestionFailed() {
        return this.isNonVCQuestionFailed;
    }

    public final CalculateEVCResult copy(EVCValue changedEvcValue, ExchangeResultType exchangeResultType, boolean isHelpMenuCancelSelected, boolean isNonVCQuestionFailed) {
        Intrinsics.checkNotNullParameter(changedEvcValue, "changedEvcValue");
        Intrinsics.checkNotNullParameter(exchangeResultType, "exchangeResultType");
        return new CalculateEVCResult(changedEvcValue, exchangeResultType, isHelpMenuCancelSelected, isNonVCQuestionFailed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalculateEVCResult)) {
            return false;
        }
        CalculateEVCResult calculateEVCResult = (CalculateEVCResult) other;
        return Intrinsics.areEqual(this.changedEvcValue, calculateEVCResult.changedEvcValue) && this.exchangeResultType == calculateEVCResult.exchangeResultType && this.isHelpMenuCancelSelected == calculateEVCResult.isHelpMenuCancelSelected && this.isNonVCQuestionFailed == calculateEVCResult.isNonVCQuestionFailed;
    }

    public final EVCValue getChangedEvcValue() {
        return this.changedEvcValue;
    }

    public final ExchangeResultType getExchangeResultType() {
        return this.exchangeResultType;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isNonVCQuestionFailed) + J$$ExternalSyntheticOutline0.m((this.exchangeResultType.hashCode() + (this.changedEvcValue.hashCode() * 31)) * 31, 31, this.isHelpMenuCancelSelected);
    }

    public final boolean isHelpMenuCancelSelected() {
        return this.isHelpMenuCancelSelected;
    }

    public final boolean isNonVCQuestionFailed() {
        return this.isNonVCQuestionFailed;
    }

    public final void setExchangeResultType(ExchangeResultType exchangeResultType) {
        Intrinsics.checkNotNullParameter(exchangeResultType, "<set-?>");
        this.exchangeResultType = exchangeResultType;
    }

    public final void setHelpMenuCancelSelected(boolean z2) {
        this.isHelpMenuCancelSelected = z2;
    }

    public String toString() {
        EVCValue eVCValue = this.changedEvcValue;
        ExchangeResultType exchangeResultType = this.exchangeResultType;
        boolean z2 = this.isHelpMenuCancelSelected;
        boolean z3 = this.isNonVCQuestionFailed;
        StringBuilder sb = new StringBuilder("CalculateEVCResult(changedEvcValue=");
        sb.append(eVCValue);
        sb.append(", exchangeResultType=");
        sb.append(exchangeResultType);
        sb.append(", isHelpMenuCancelSelected=");
        return AesGcmSivProtoSerialization$$ExternalSyntheticLambda1.m(sb, z2, ", isNonVCQuestionFailed=", z3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
