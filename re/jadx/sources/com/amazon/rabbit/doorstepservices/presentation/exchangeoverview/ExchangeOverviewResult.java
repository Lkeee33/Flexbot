package com.amazon.rabbit.doorstepservices.presentation.exchangeoverview;

import a.J$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.doorstepservices.business.exchange.EVCValue;
import com.amazon.rabbit.doorstepservices.business.exchange.ExchangeResultType;
import com.amazon.rabbit.doorstepservices.business.exchange.standardize.FetchItemQuestionsResult;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExchangeOverviewContract.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003Jg\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0014\u0010$\u001a\u00020\u00032\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010&\u001a\u00020'HÖ\u0081\u0004J\n\u0010(\u001a\u00020)HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0011R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0011R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0011¨\u0006*"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoverview/ExchangeOverviewResult;", "", "isQuestionsChecked", "", "changedEvcValue", "Lcom/amazon/rabbit/doorstepservices/business/exchange/EVCValue;", "exchangeResultType", "Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;", "itemQuestionsResult", "Lcom/amazon/rabbit/doorstepservices/business/exchange/standardize/FetchItemQuestionsResult;", "hasLocalQuestionResponses", "isExchangeConsolidatedSummaryShown", "customerChoice", "isNonVCQuestionFailed", "isHelpMenuCancelSelected", "<init>", "(ZLcom/amazon/rabbit/doorstepservices/business/exchange/EVCValue;Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;Lcom/amazon/rabbit/doorstepservices/business/exchange/standardize/FetchItemQuestionsResult;ZZLcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;ZZ)V", "()Z", "getChangedEvcValue", "()Lcom/amazon/rabbit/doorstepservices/business/exchange/EVCValue;", "getExchangeResultType", "()Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;", "getItemQuestionsResult", "()Lcom/amazon/rabbit/doorstepservices/business/exchange/standardize/FetchItemQuestionsResult;", "getHasLocalQuestionResponses", "getCustomerChoice", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ExchangeOverviewResult {
    private final EVCValue changedEvcValue;
    private final ExchangeResultType customerChoice;
    private final ExchangeResultType exchangeResultType;
    private final boolean hasLocalQuestionResponses;
    private final boolean isExchangeConsolidatedSummaryShown;
    private final boolean isHelpMenuCancelSelected;
    private final boolean isNonVCQuestionFailed;
    private final boolean isQuestionsChecked;
    private final FetchItemQuestionsResult itemQuestionsResult;

    public ExchangeOverviewResult(boolean z2, EVCValue changedEvcValue, ExchangeResultType exchangeResultType, FetchItemQuestionsResult fetchItemQuestionsResult, boolean z3, boolean z4, ExchangeResultType exchangeResultType2, boolean z5, boolean z6) {
        Intrinsics.checkNotNullParameter(changedEvcValue, "changedEvcValue");
        Intrinsics.checkNotNullParameter(exchangeResultType, "exchangeResultType");
        this.isQuestionsChecked = z2;
        this.changedEvcValue = changedEvcValue;
        this.exchangeResultType = exchangeResultType;
        this.itemQuestionsResult = fetchItemQuestionsResult;
        this.hasLocalQuestionResponses = z3;
        this.isExchangeConsolidatedSummaryShown = z4;
        this.customerChoice = exchangeResultType2;
        this.isNonVCQuestionFailed = z5;
        this.isHelpMenuCancelSelected = z6;
    }

    public /* synthetic */ ExchangeOverviewResult(boolean z2, EVCValue eVCValue, ExchangeResultType exchangeResultType, FetchItemQuestionsResult fetchItemQuestionsResult, boolean z3, boolean z4, ExchangeResultType exchangeResultType2, boolean z5, boolean z6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z2, eVCValue, (i2 & 4) != 0 ? ExchangeResultType.NONE : exchangeResultType, fetchItemQuestionsResult, (i2 & 16) != 0 ? false : z3, (i2 & 32) != 0 ? false : z4, (i2 & 64) != 0 ? null : exchangeResultType2, (i2 & 128) != 0 ? false : z5, (i2 & 256) != 0 ? false : z6);
    }

    public static /* synthetic */ ExchangeOverviewResult copy$default(ExchangeOverviewResult exchangeOverviewResult, boolean z2, EVCValue eVCValue, ExchangeResultType exchangeResultType, FetchItemQuestionsResult fetchItemQuestionsResult, boolean z3, boolean z4, ExchangeResultType exchangeResultType2, boolean z5, boolean z6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = exchangeOverviewResult.isQuestionsChecked;
        }
        if ((i2 & 2) != 0) {
            eVCValue = exchangeOverviewResult.changedEvcValue;
        }
        if ((i2 & 4) != 0) {
            exchangeResultType = exchangeOverviewResult.exchangeResultType;
        }
        if ((i2 & 8) != 0) {
            fetchItemQuestionsResult = exchangeOverviewResult.itemQuestionsResult;
        }
        if ((i2 & 16) != 0) {
            z3 = exchangeOverviewResult.hasLocalQuestionResponses;
        }
        if ((i2 & 32) != 0) {
            z4 = exchangeOverviewResult.isExchangeConsolidatedSummaryShown;
        }
        if ((i2 & 64) != 0) {
            exchangeResultType2 = exchangeOverviewResult.customerChoice;
        }
        if ((i2 & 128) != 0) {
            z5 = exchangeOverviewResult.isNonVCQuestionFailed;
        }
        if ((i2 & 256) != 0) {
            z6 = exchangeOverviewResult.isHelpMenuCancelSelected;
        }
        boolean z7 = z5;
        boolean z8 = z6;
        boolean z9 = z4;
        ExchangeResultType exchangeResultType3 = exchangeResultType2;
        boolean z10 = z3;
        ExchangeResultType exchangeResultType4 = exchangeResultType;
        return exchangeOverviewResult.copy(z2, eVCValue, exchangeResultType4, fetchItemQuestionsResult, z10, z9, exchangeResultType3, z7, z8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsQuestionsChecked() {
        return this.isQuestionsChecked;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final EVCValue getChangedEvcValue() {
        return this.changedEvcValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ExchangeResultType getExchangeResultType() {
        return this.exchangeResultType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final FetchItemQuestionsResult getItemQuestionsResult() {
        return this.itemQuestionsResult;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getHasLocalQuestionResponses() {
        return this.hasLocalQuestionResponses;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsExchangeConsolidatedSummaryShown() {
        return this.isExchangeConsolidatedSummaryShown;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ExchangeResultType getCustomerChoice() {
        return this.customerChoice;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsNonVCQuestionFailed() {
        return this.isNonVCQuestionFailed;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsHelpMenuCancelSelected() {
        return this.isHelpMenuCancelSelected;
    }

    public final ExchangeOverviewResult copy(boolean isQuestionsChecked, EVCValue changedEvcValue, ExchangeResultType exchangeResultType, FetchItemQuestionsResult itemQuestionsResult, boolean hasLocalQuestionResponses, boolean isExchangeConsolidatedSummaryShown, ExchangeResultType customerChoice, boolean isNonVCQuestionFailed, boolean isHelpMenuCancelSelected) {
        Intrinsics.checkNotNullParameter(changedEvcValue, "changedEvcValue");
        Intrinsics.checkNotNullParameter(exchangeResultType, "exchangeResultType");
        return new ExchangeOverviewResult(isQuestionsChecked, changedEvcValue, exchangeResultType, itemQuestionsResult, hasLocalQuestionResponses, isExchangeConsolidatedSummaryShown, customerChoice, isNonVCQuestionFailed, isHelpMenuCancelSelected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExchangeOverviewResult)) {
            return false;
        }
        ExchangeOverviewResult exchangeOverviewResult = (ExchangeOverviewResult) other;
        return this.isQuestionsChecked == exchangeOverviewResult.isQuestionsChecked && Intrinsics.areEqual(this.changedEvcValue, exchangeOverviewResult.changedEvcValue) && this.exchangeResultType == exchangeOverviewResult.exchangeResultType && Intrinsics.areEqual(this.itemQuestionsResult, exchangeOverviewResult.itemQuestionsResult) && this.hasLocalQuestionResponses == exchangeOverviewResult.hasLocalQuestionResponses && this.isExchangeConsolidatedSummaryShown == exchangeOverviewResult.isExchangeConsolidatedSummaryShown && this.customerChoice == exchangeOverviewResult.customerChoice && this.isNonVCQuestionFailed == exchangeOverviewResult.isNonVCQuestionFailed && this.isHelpMenuCancelSelected == exchangeOverviewResult.isHelpMenuCancelSelected;
    }

    public final EVCValue getChangedEvcValue() {
        return this.changedEvcValue;
    }

    public final ExchangeResultType getCustomerChoice() {
        return this.customerChoice;
    }

    public final ExchangeResultType getExchangeResultType() {
        return this.exchangeResultType;
    }

    public final boolean getHasLocalQuestionResponses() {
        return this.hasLocalQuestionResponses;
    }

    public final FetchItemQuestionsResult getItemQuestionsResult() {
        return this.itemQuestionsResult;
    }

    public int hashCode() {
        int iHashCode = (this.exchangeResultType.hashCode() + ((this.changedEvcValue.hashCode() + (Boolean.hashCode(this.isQuestionsChecked) * 31)) * 31)) * 31;
        FetchItemQuestionsResult fetchItemQuestionsResult = this.itemQuestionsResult;
        int iM = J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m((iHashCode + (fetchItemQuestionsResult == null ? 0 : fetchItemQuestionsResult.hashCode())) * 31, 31, this.hasLocalQuestionResponses), 31, this.isExchangeConsolidatedSummaryShown);
        ExchangeResultType exchangeResultType = this.customerChoice;
        return Boolean.hashCode(this.isHelpMenuCancelSelected) + J$$ExternalSyntheticOutline0.m((iM + (exchangeResultType != null ? exchangeResultType.hashCode() : 0)) * 31, 31, this.isNonVCQuestionFailed);
    }

    public final boolean isExchangeConsolidatedSummaryShown() {
        return this.isExchangeConsolidatedSummaryShown;
    }

    public final boolean isHelpMenuCancelSelected() {
        return this.isHelpMenuCancelSelected;
    }

    public final boolean isNonVCQuestionFailed() {
        return this.isNonVCQuestionFailed;
    }

    public final boolean isQuestionsChecked() {
        return this.isQuestionsChecked;
    }

    public String toString() {
        boolean z2 = this.isQuestionsChecked;
        EVCValue eVCValue = this.changedEvcValue;
        ExchangeResultType exchangeResultType = this.exchangeResultType;
        FetchItemQuestionsResult fetchItemQuestionsResult = this.itemQuestionsResult;
        boolean z3 = this.hasLocalQuestionResponses;
        boolean z4 = this.isExchangeConsolidatedSummaryShown;
        ExchangeResultType exchangeResultType2 = this.customerChoice;
        boolean z5 = this.isNonVCQuestionFailed;
        boolean z6 = this.isHelpMenuCancelSelected;
        StringBuilder sb = new StringBuilder("ExchangeOverviewResult(isQuestionsChecked=");
        sb.append(z2);
        sb.append(", changedEvcValue=");
        sb.append(eVCValue);
        sb.append(", exchangeResultType=");
        sb.append(exchangeResultType);
        sb.append(", itemQuestionsResult=");
        sb.append(fetchItemQuestionsResult);
        sb.append(", hasLocalQuestionResponses=");
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sb, z3, ", isExchangeConsolidatedSummaryShown=", z4, ", customerChoice=");
        sb.append(exchangeResultType2);
        sb.append(", isNonVCQuestionFailed=");
        sb.append(z5);
        sb.append(", isHelpMenuCancelSelected=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z6, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
