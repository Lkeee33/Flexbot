package com.amazon.rabbit.doorstepservices.presentation.updateevcamountsync;

import a.J$$ExternalSyntheticOutline0;
import a.V$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.motivation.utils.QueryValidator;
import com.amazon.rabbit.doorstepservices.business.exchange.EVCValue;
import com.amazon.rabbit.doorstepservices.business.exchange.ExchangeResultType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UpdateEVCAmountSyncContract.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\t\u0010\u001f\u001a\u00020\fHÆ\u0003J\t\u0010 \u001a\u00020\fHÆ\u0003J[\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001J\u0014\u0010\"\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010$\u001a\u00020%HÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0019R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0019¨\u0006'"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/updateevcamountsync/UpdateEVCAmountSyncContract;", "", "stopId", "", QueryValidator.TR_ID_PARAM, "", "currency", "changedEvcValue", "Lcom/amazon/rabbit/doorstepservices/business/exchange/EVCValue;", "exchangeResultType", "Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;", "isNonVCQuestionFailed", "", "isHelpMenuCancelSelected", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/amazon/rabbit/doorstepservices/business/exchange/EVCValue;Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;ZZ)V", "getStopId", "()Ljava/lang/String;", "getTransportRequestIds", "()Ljava/util/List;", "getCurrency", "getChangedEvcValue", "()Lcom/amazon/rabbit/doorstepservices/business/exchange/EVCValue;", "getExchangeResultType", "()Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UpdateEVCAmountSyncContract {
    private final EVCValue changedEvcValue;
    private final String currency;
    private final ExchangeResultType exchangeResultType;
    private final boolean isHelpMenuCancelSelected;
    private final boolean isNonVCQuestionFailed;
    private final String stopId;
    private final List<String> transportRequestIds;

    public UpdateEVCAmountSyncContract(String str, List<String> list, String str2, EVCValue changedEvcValue, ExchangeResultType exchangeResultType, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(changedEvcValue, "changedEvcValue");
        Intrinsics.checkNotNullParameter(exchangeResultType, "exchangeResultType");
        this.stopId = str;
        this.transportRequestIds = list;
        this.currency = str2;
        this.changedEvcValue = changedEvcValue;
        this.exchangeResultType = exchangeResultType;
        this.isNonVCQuestionFailed = z2;
        this.isHelpMenuCancelSelected = z3;
    }

    public /* synthetic */ UpdateEVCAmountSyncContract(String str, List list, String str2, EVCValue eVCValue, ExchangeResultType exchangeResultType, boolean z2, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, str2, eVCValue, exchangeResultType, z2, (i2 & 64) != 0 ? false : z3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpdateEVCAmountSyncContract copy$default(UpdateEVCAmountSyncContract updateEVCAmountSyncContract, String str, List list, String str2, EVCValue eVCValue, ExchangeResultType exchangeResultType, boolean z2, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = updateEVCAmountSyncContract.stopId;
        }
        if ((i2 & 2) != 0) {
            list = updateEVCAmountSyncContract.transportRequestIds;
        }
        if ((i2 & 4) != 0) {
            str2 = updateEVCAmountSyncContract.currency;
        }
        if ((i2 & 8) != 0) {
            eVCValue = updateEVCAmountSyncContract.changedEvcValue;
        }
        if ((i2 & 16) != 0) {
            exchangeResultType = updateEVCAmountSyncContract.exchangeResultType;
        }
        if ((i2 & 32) != 0) {
            z2 = updateEVCAmountSyncContract.isNonVCQuestionFailed;
        }
        if ((i2 & 64) != 0) {
            z3 = updateEVCAmountSyncContract.isHelpMenuCancelSelected;
        }
        boolean z4 = z2;
        boolean z5 = z3;
        ExchangeResultType exchangeResultType2 = exchangeResultType;
        String str3 = str2;
        return updateEVCAmountSyncContract.copy(str, list, str3, eVCValue, exchangeResultType2, z4, z5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    public final List<String> component2() {
        return this.transportRequestIds;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final EVCValue getChangedEvcValue() {
        return this.changedEvcValue;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ExchangeResultType getExchangeResultType() {
        return this.exchangeResultType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsNonVCQuestionFailed() {
        return this.isNonVCQuestionFailed;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsHelpMenuCancelSelected() {
        return this.isHelpMenuCancelSelected;
    }

    public final UpdateEVCAmountSyncContract copy(String stopId, List<String> transportRequestIds, String currency, EVCValue changedEvcValue, ExchangeResultType exchangeResultType, boolean isNonVCQuestionFailed, boolean isHelpMenuCancelSelected) {
        Intrinsics.checkNotNullParameter(changedEvcValue, "changedEvcValue");
        Intrinsics.checkNotNullParameter(exchangeResultType, "exchangeResultType");
        return new UpdateEVCAmountSyncContract(stopId, transportRequestIds, currency, changedEvcValue, exchangeResultType, isNonVCQuestionFailed, isHelpMenuCancelSelected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateEVCAmountSyncContract)) {
            return false;
        }
        UpdateEVCAmountSyncContract updateEVCAmountSyncContract = (UpdateEVCAmountSyncContract) other;
        return Intrinsics.areEqual(this.stopId, updateEVCAmountSyncContract.stopId) && Intrinsics.areEqual(this.transportRequestIds, updateEVCAmountSyncContract.transportRequestIds) && Intrinsics.areEqual(this.currency, updateEVCAmountSyncContract.currency) && Intrinsics.areEqual(this.changedEvcValue, updateEVCAmountSyncContract.changedEvcValue) && this.exchangeResultType == updateEVCAmountSyncContract.exchangeResultType && this.isNonVCQuestionFailed == updateEVCAmountSyncContract.isNonVCQuestionFailed && this.isHelpMenuCancelSelected == updateEVCAmountSyncContract.isHelpMenuCancelSelected;
    }

    public final EVCValue getChangedEvcValue() {
        return this.changedEvcValue;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final ExchangeResultType getExchangeResultType() {
        return this.exchangeResultType;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public final List<String> getTransportRequestIds() {
        return this.transportRequestIds;
    }

    public int hashCode() {
        String str = this.stopId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.transportRequestIds;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.currency;
        return Boolean.hashCode(this.isHelpMenuCancelSelected) + J$$ExternalSyntheticOutline0.m((this.exchangeResultType.hashCode() + ((this.changedEvcValue.hashCode() + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31)) * 31, 31, this.isNonVCQuestionFailed);
    }

    public final boolean isHelpMenuCancelSelected() {
        return this.isHelpMenuCancelSelected;
    }

    public final boolean isNonVCQuestionFailed() {
        return this.isNonVCQuestionFailed;
    }

    public String toString() {
        String str = this.stopId;
        List<String> list = this.transportRequestIds;
        String str2 = this.currency;
        EVCValue eVCValue = this.changedEvcValue;
        ExchangeResultType exchangeResultType = this.exchangeResultType;
        boolean z2 = this.isNonVCQuestionFailed;
        boolean z3 = this.isHelpMenuCancelSelected;
        StringBuilder sbM = V$$ExternalSyntheticOutline0.m("UpdateEVCAmountSyncContract(stopId=", str, ", transportRequestIds=", ", currency=", list);
        sbM.append(str2);
        sbM.append(", changedEvcValue=");
        sbM.append(eVCValue);
        sbM.append(", exchangeResultType=");
        sbM.append(exchangeResultType);
        sbM.append(", isNonVCQuestionFailed=");
        sbM.append(z2);
        sbM.append(", isHelpMenuCancelSelected=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM, z3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
