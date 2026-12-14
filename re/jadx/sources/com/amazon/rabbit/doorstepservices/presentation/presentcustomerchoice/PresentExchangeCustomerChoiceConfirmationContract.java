package com.amazon.rabbit.doorstepservices.presentation.presentcustomerchoice;

import a.B$$ExternalSyntheticOutline0;
import a.V$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.doorstepservices.business.exchange.EVCValue;
import com.amazon.rabbit.doorstepservices.business.exchange.ExchangeResultType;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PresentExchangeCustomerChoiceConfirmationContract.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003JY\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\u0007HÆ\u0001J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010'\u001a\u00020(HÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u001b¨\u0006*"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/presentcustomerchoice/PresentExchangeCustomerChoiceConfirmationContract;", "", "stopId", "", ExecutionEventDaoConstants.COLUMN_RELEVANT_SCANNABLE_IDS, "", "customerChoice", "Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;", "changedEvcValue", "Lcom/amazon/rabbit/doorstepservices/business/exchange/EVCValue;", "currencyCode", "orderType", "exchangeResultType", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;Lcom/amazon/rabbit/doorstepservices/business/exchange/EVCValue;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;)V", "getStopId", "()Ljava/lang/String;", "getScannableIds", "()Ljava/util/List;", "getCustomerChoice", "()Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;", "getChangedEvcValue", "()Lcom/amazon/rabbit/doorstepservices/business/exchange/EVCValue;", "getCurrencyCode", "getOrderType", "getExchangeResultType", "setExchangeResultType", "(Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PresentExchangeCustomerChoiceConfirmationContract {
    private final EVCValue changedEvcValue;
    private final String currencyCode;
    private final ExchangeResultType customerChoice;
    private ExchangeResultType exchangeResultType;
    private final String orderType;
    private final List<String> scannableIds;
    private final String stopId;

    public PresentExchangeCustomerChoiceConfirmationContract(String stopId, List<String> scannableIds, ExchangeResultType customerChoice, EVCValue changedEvcValue, String str, String str2, ExchangeResultType exchangeResultType) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        Intrinsics.checkNotNullParameter(customerChoice, "customerChoice");
        Intrinsics.checkNotNullParameter(changedEvcValue, "changedEvcValue");
        Intrinsics.checkNotNullParameter(exchangeResultType, "exchangeResultType");
        this.stopId = stopId;
        this.scannableIds = scannableIds;
        this.customerChoice = customerChoice;
        this.changedEvcValue = changedEvcValue;
        this.currencyCode = str;
        this.orderType = str2;
        this.exchangeResultType = exchangeResultType;
    }

    public /* synthetic */ PresentExchangeCustomerChoiceConfirmationContract(String str, List list, ExchangeResultType exchangeResultType, EVCValue eVCValue, String str2, String str3, ExchangeResultType exchangeResultType2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, exchangeResultType, eVCValue, (i2 & 16) != 0 ? null : str2, (i2 & 32) != 0 ? null : str3, (i2 & 64) != 0 ? ExchangeResultType.NONE : exchangeResultType2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PresentExchangeCustomerChoiceConfirmationContract copy$default(PresentExchangeCustomerChoiceConfirmationContract presentExchangeCustomerChoiceConfirmationContract, String str, List list, ExchangeResultType exchangeResultType, EVCValue eVCValue, String str2, String str3, ExchangeResultType exchangeResultType2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = presentExchangeCustomerChoiceConfirmationContract.stopId;
        }
        if ((i2 & 2) != 0) {
            list = presentExchangeCustomerChoiceConfirmationContract.scannableIds;
        }
        if ((i2 & 4) != 0) {
            exchangeResultType = presentExchangeCustomerChoiceConfirmationContract.customerChoice;
        }
        if ((i2 & 8) != 0) {
            eVCValue = presentExchangeCustomerChoiceConfirmationContract.changedEvcValue;
        }
        if ((i2 & 16) != 0) {
            str2 = presentExchangeCustomerChoiceConfirmationContract.currencyCode;
        }
        if ((i2 & 32) != 0) {
            str3 = presentExchangeCustomerChoiceConfirmationContract.orderType;
        }
        if ((i2 & 64) != 0) {
            exchangeResultType2 = presentExchangeCustomerChoiceConfirmationContract.exchangeResultType;
        }
        String str4 = str3;
        ExchangeResultType exchangeResultType3 = exchangeResultType2;
        String str5 = str2;
        ExchangeResultType exchangeResultType4 = exchangeResultType;
        return presentExchangeCustomerChoiceConfirmationContract.copy(str, list, exchangeResultType4, eVCValue, str5, str4, exchangeResultType3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    public final List<String> component2() {
        return this.scannableIds;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ExchangeResultType getCustomerChoice() {
        return this.customerChoice;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final EVCValue getChangedEvcValue() {
        return this.changedEvcValue;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getOrderType() {
        return this.orderType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ExchangeResultType getExchangeResultType() {
        return this.exchangeResultType;
    }

    public final PresentExchangeCustomerChoiceConfirmationContract copy(String stopId, List<String> scannableIds, ExchangeResultType customerChoice, EVCValue changedEvcValue, String currencyCode, String orderType, ExchangeResultType exchangeResultType) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
        Intrinsics.checkNotNullParameter(customerChoice, "customerChoice");
        Intrinsics.checkNotNullParameter(changedEvcValue, "changedEvcValue");
        Intrinsics.checkNotNullParameter(exchangeResultType, "exchangeResultType");
        return new PresentExchangeCustomerChoiceConfirmationContract(stopId, scannableIds, customerChoice, changedEvcValue, currencyCode, orderType, exchangeResultType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PresentExchangeCustomerChoiceConfirmationContract)) {
            return false;
        }
        PresentExchangeCustomerChoiceConfirmationContract presentExchangeCustomerChoiceConfirmationContract = (PresentExchangeCustomerChoiceConfirmationContract) other;
        return Intrinsics.areEqual(this.stopId, presentExchangeCustomerChoiceConfirmationContract.stopId) && Intrinsics.areEqual(this.scannableIds, presentExchangeCustomerChoiceConfirmationContract.scannableIds) && this.customerChoice == presentExchangeCustomerChoiceConfirmationContract.customerChoice && Intrinsics.areEqual(this.changedEvcValue, presentExchangeCustomerChoiceConfirmationContract.changedEvcValue) && Intrinsics.areEqual(this.currencyCode, presentExchangeCustomerChoiceConfirmationContract.currencyCode) && Intrinsics.areEqual(this.orderType, presentExchangeCustomerChoiceConfirmationContract.orderType) && this.exchangeResultType == presentExchangeCustomerChoiceConfirmationContract.exchangeResultType;
    }

    public final EVCValue getChangedEvcValue() {
        return this.changedEvcValue;
    }

    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    public final ExchangeResultType getCustomerChoice() {
        return this.customerChoice;
    }

    public final ExchangeResultType getExchangeResultType() {
        return this.exchangeResultType;
    }

    public final String getOrderType() {
        return this.orderType;
    }

    public final List<String> getScannableIds() {
        return this.scannableIds;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public int hashCode() {
        int iHashCode = (this.changedEvcValue.hashCode() + ((this.customerChoice.hashCode() + B$$ExternalSyntheticOutline0.m(this.stopId.hashCode() * 31, 31, this.scannableIds)) * 31)) * 31;
        String str = this.currencyCode;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.orderType;
        return this.exchangeResultType.hashCode() + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final void setExchangeResultType(ExchangeResultType exchangeResultType) {
        Intrinsics.checkNotNullParameter(exchangeResultType, "<set-?>");
        this.exchangeResultType = exchangeResultType;
    }

    public String toString() {
        String str = this.stopId;
        List<String> list = this.scannableIds;
        ExchangeResultType exchangeResultType = this.customerChoice;
        EVCValue eVCValue = this.changedEvcValue;
        String str2 = this.currencyCode;
        String str3 = this.orderType;
        ExchangeResultType exchangeResultType2 = this.exchangeResultType;
        StringBuilder sbM = V$$ExternalSyntheticOutline0.m("PresentExchangeCustomerChoiceConfirmationContract(stopId=", str, ", scannableIds=", ", customerChoice=", list);
        sbM.append(exchangeResultType);
        sbM.append(", changedEvcValue=");
        sbM.append(eVCValue);
        sbM.append(", currencyCode=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str2, ", orderType=", str3, ", exchangeResultType=");
        sbM.append(exchangeResultType2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
