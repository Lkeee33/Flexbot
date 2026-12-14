package com.amazon.rabbit.doorstepservices.presentation.exchangeoptions;

import a.B$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import a.V$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.motivation.utils.QueryValidator;
import com.amazon.rabbit.doorstepservices.business.exchange.EVCValue;
import com.amazon.rabbit.doorstepservices.business.exchange.ExchangeOrderType;
import com.amazon.rabbit.doorstepservices.business.exchange.ExchangeResultType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExchangeOptionsContract.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\t\u0010*\u001a\u00020\u000bHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010,\u001a\u00020\u000bHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0010HÆ\u0003Jc\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0014\u0010/\u001a\u00020\u000b2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00101\u001a\u000202HÖ\u0081\u0004J\n\u00103\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u001dR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u00064"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsContract;", "", "stopId", "", QueryValidator.TR_ID_PARAM, "", "changedEvcValue", "Lcom/amazon/rabbit/doorstepservices/business/exchange/EVCValue;", "exchangeResultType", "Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;", "isHelpMenuCancelSelected", "", "itemQuestions", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/RemainingItemQuestions;", "isNonVCQuestionFailed", "orderType", "Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeOrderType;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/amazon/rabbit/doorstepservices/business/exchange/EVCValue;Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;ZLcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/RemainingItemQuestions;ZLcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeOrderType;)V", "getStopId", "()Ljava/lang/String;", "getTransportRequestIds", "()Ljava/util/List;", "getChangedEvcValue", "()Lcom/amazon/rabbit/doorstepservices/business/exchange/EVCValue;", "getExchangeResultType", "()Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;", "setExchangeResultType", "(Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;)V", "()Z", "setHelpMenuCancelSelected", "(Z)V", "getItemQuestions", "()Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/RemainingItemQuestions;", "setItemQuestions", "(Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/RemainingItemQuestions;)V", "getOrderType", "()Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeOrderType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ExchangeOptionsContract {
    private final EVCValue changedEvcValue;
    private ExchangeResultType exchangeResultType;
    private boolean isHelpMenuCancelSelected;
    private final boolean isNonVCQuestionFailed;
    private RemainingItemQuestions itemQuestions;
    private final ExchangeOrderType orderType;
    private final String stopId;
    private final List<String> transportRequestIds;

    public ExchangeOptionsContract(String stopId, List<String> transportRequestIds, EVCValue changedEvcValue, ExchangeResultType exchangeResultType, boolean z2, RemainingItemQuestions remainingItemQuestions, boolean z3, ExchangeOrderType exchangeOrderType) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(transportRequestIds, "transportRequestIds");
        Intrinsics.checkNotNullParameter(changedEvcValue, "changedEvcValue");
        Intrinsics.checkNotNullParameter(exchangeResultType, "exchangeResultType");
        this.stopId = stopId;
        this.transportRequestIds = transportRequestIds;
        this.changedEvcValue = changedEvcValue;
        this.exchangeResultType = exchangeResultType;
        this.isHelpMenuCancelSelected = z2;
        this.itemQuestions = remainingItemQuestions;
        this.isNonVCQuestionFailed = z3;
        this.orderType = exchangeOrderType;
    }

    public /* synthetic */ ExchangeOptionsContract(String str, List list, EVCValue eVCValue, ExchangeResultType exchangeResultType, boolean z2, RemainingItemQuestions remainingItemQuestions, boolean z3, ExchangeOrderType exchangeOrderType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, eVCValue, (i2 & 8) != 0 ? ExchangeResultType.NONE : exchangeResultType, (i2 & 16) != 0 ? false : z2, (i2 & 32) != 0 ? null : remainingItemQuestions, (i2 & 64) != 0 ? false : z3, (i2 & 128) != 0 ? null : exchangeOrderType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExchangeOptionsContract copy$default(ExchangeOptionsContract exchangeOptionsContract, String str, List list, EVCValue eVCValue, ExchangeResultType exchangeResultType, boolean z2, RemainingItemQuestions remainingItemQuestions, boolean z3, ExchangeOrderType exchangeOrderType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = exchangeOptionsContract.stopId;
        }
        if ((i2 & 2) != 0) {
            list = exchangeOptionsContract.transportRequestIds;
        }
        if ((i2 & 4) != 0) {
            eVCValue = exchangeOptionsContract.changedEvcValue;
        }
        if ((i2 & 8) != 0) {
            exchangeResultType = exchangeOptionsContract.exchangeResultType;
        }
        if ((i2 & 16) != 0) {
            z2 = exchangeOptionsContract.isHelpMenuCancelSelected;
        }
        if ((i2 & 32) != 0) {
            remainingItemQuestions = exchangeOptionsContract.itemQuestions;
        }
        if ((i2 & 64) != 0) {
            z3 = exchangeOptionsContract.isNonVCQuestionFailed;
        }
        if ((i2 & 128) != 0) {
            exchangeOrderType = exchangeOptionsContract.orderType;
        }
        boolean z4 = z3;
        ExchangeOrderType exchangeOrderType2 = exchangeOrderType;
        boolean z5 = z2;
        RemainingItemQuestions remainingItemQuestions2 = remainingItemQuestions;
        return exchangeOptionsContract.copy(str, list, eVCValue, exchangeResultType, z5, remainingItemQuestions2, z4, exchangeOrderType2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    public final List<String> component2() {
        return this.transportRequestIds;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final EVCValue getChangedEvcValue() {
        return this.changedEvcValue;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ExchangeResultType getExchangeResultType() {
        return this.exchangeResultType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsHelpMenuCancelSelected() {
        return this.isHelpMenuCancelSelected;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final RemainingItemQuestions getItemQuestions() {
        return this.itemQuestions;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsNonVCQuestionFailed() {
        return this.isNonVCQuestionFailed;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ExchangeOrderType getOrderType() {
        return this.orderType;
    }

    public final ExchangeOptionsContract copy(String stopId, List<String> transportRequestIds, EVCValue changedEvcValue, ExchangeResultType exchangeResultType, boolean isHelpMenuCancelSelected, RemainingItemQuestions itemQuestions, boolean isNonVCQuestionFailed, ExchangeOrderType orderType) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(transportRequestIds, "transportRequestIds");
        Intrinsics.checkNotNullParameter(changedEvcValue, "changedEvcValue");
        Intrinsics.checkNotNullParameter(exchangeResultType, "exchangeResultType");
        return new ExchangeOptionsContract(stopId, transportRequestIds, changedEvcValue, exchangeResultType, isHelpMenuCancelSelected, itemQuestions, isNonVCQuestionFailed, orderType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExchangeOptionsContract)) {
            return false;
        }
        ExchangeOptionsContract exchangeOptionsContract = (ExchangeOptionsContract) other;
        return Intrinsics.areEqual(this.stopId, exchangeOptionsContract.stopId) && Intrinsics.areEqual(this.transportRequestIds, exchangeOptionsContract.transportRequestIds) && Intrinsics.areEqual(this.changedEvcValue, exchangeOptionsContract.changedEvcValue) && this.exchangeResultType == exchangeOptionsContract.exchangeResultType && this.isHelpMenuCancelSelected == exchangeOptionsContract.isHelpMenuCancelSelected && Intrinsics.areEqual(this.itemQuestions, exchangeOptionsContract.itemQuestions) && this.isNonVCQuestionFailed == exchangeOptionsContract.isNonVCQuestionFailed && this.orderType == exchangeOptionsContract.orderType;
    }

    public final EVCValue getChangedEvcValue() {
        return this.changedEvcValue;
    }

    public final ExchangeResultType getExchangeResultType() {
        return this.exchangeResultType;
    }

    public final RemainingItemQuestions getItemQuestions() {
        return this.itemQuestions;
    }

    public final ExchangeOrderType getOrderType() {
        return this.orderType;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public final List<String> getTransportRequestIds() {
        return this.transportRequestIds;
    }

    public int hashCode() {
        int iM = J$$ExternalSyntheticOutline0.m((this.exchangeResultType.hashCode() + ((this.changedEvcValue.hashCode() + B$$ExternalSyntheticOutline0.m(this.stopId.hashCode() * 31, 31, this.transportRequestIds)) * 31)) * 31, 31, this.isHelpMenuCancelSelected);
        RemainingItemQuestions remainingItemQuestions = this.itemQuestions;
        int iM2 = J$$ExternalSyntheticOutline0.m((iM + (remainingItemQuestions == null ? 0 : remainingItemQuestions.hashCode())) * 31, 31, this.isNonVCQuestionFailed);
        ExchangeOrderType exchangeOrderType = this.orderType;
        return iM2 + (exchangeOrderType != null ? exchangeOrderType.hashCode() : 0);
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

    public final void setItemQuestions(RemainingItemQuestions remainingItemQuestions) {
        this.itemQuestions = remainingItemQuestions;
    }

    public String toString() {
        String str = this.stopId;
        List<String> list = this.transportRequestIds;
        EVCValue eVCValue = this.changedEvcValue;
        ExchangeResultType exchangeResultType = this.exchangeResultType;
        boolean z2 = this.isHelpMenuCancelSelected;
        RemainingItemQuestions remainingItemQuestions = this.itemQuestions;
        boolean z3 = this.isNonVCQuestionFailed;
        ExchangeOrderType exchangeOrderType = this.orderType;
        StringBuilder sbM = V$$ExternalSyntheticOutline0.m("ExchangeOptionsContract(stopId=", str, ", transportRequestIds=", ", changedEvcValue=", list);
        sbM.append(eVCValue);
        sbM.append(", exchangeResultType=");
        sbM.append(exchangeResultType);
        sbM.append(", isHelpMenuCancelSelected=");
        sbM.append(z2);
        sbM.append(", itemQuestions=");
        sbM.append(remainingItemQuestions);
        sbM.append(", isNonVCQuestionFailed=");
        sbM.append(z3);
        sbM.append(", orderType=");
        sbM.append(exchangeOrderType);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
