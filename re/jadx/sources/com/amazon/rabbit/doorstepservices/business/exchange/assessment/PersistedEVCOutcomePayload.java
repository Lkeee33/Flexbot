package com.amazon.rabbit.doorstepservices.business.exchange.assessment;

import a.J$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.doorstepservices.business.exchange.EVCValue;
import com.amazon.rabbit.doorstepservices.business.exchange.ExchangeResultType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PersistedEVCOutcomePayload.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0013R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/business/exchange/assessment/PersistedEVCOutcomePayload;", "", "currency", "", "changedEvcValue", "Lcom/amazon/rabbit/doorstepservices/business/exchange/EVCValue;", "exchangeResultType", "Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;", "isNonVCQuestionFailed", "", "isHelpMenuCancelSelected", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/doorstepservices/business/exchange/EVCValue;Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;ZZ)V", "getCurrency", "()Ljava/lang/String;", "getChangedEvcValue", "()Lcom/amazon/rabbit/doorstepservices/business/exchange/EVCValue;", "getExchangeResultType", "()Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PersistedEVCOutcomePayload {
    private final EVCValue changedEvcValue;
    private final String currency;
    private final ExchangeResultType exchangeResultType;
    private final boolean isHelpMenuCancelSelected;
    private final boolean isNonVCQuestionFailed;

    public PersistedEVCOutcomePayload(String str, EVCValue changedEvcValue, ExchangeResultType exchangeResultType, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(changedEvcValue, "changedEvcValue");
        Intrinsics.checkNotNullParameter(exchangeResultType, "exchangeResultType");
        this.currency = str;
        this.changedEvcValue = changedEvcValue;
        this.exchangeResultType = exchangeResultType;
        this.isNonVCQuestionFailed = z2;
        this.isHelpMenuCancelSelected = z3;
    }

    public /* synthetic */ PersistedEVCOutcomePayload(String str, EVCValue eVCValue, ExchangeResultType exchangeResultType, boolean z2, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, eVCValue, exchangeResultType, (i2 & 8) != 0 ? false : z2, (i2 & 16) != 0 ? false : z3);
    }

    public static /* synthetic */ PersistedEVCOutcomePayload copy$default(PersistedEVCOutcomePayload persistedEVCOutcomePayload, String str, EVCValue eVCValue, ExchangeResultType exchangeResultType, boolean z2, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = persistedEVCOutcomePayload.currency;
        }
        if ((i2 & 2) != 0) {
            eVCValue = persistedEVCOutcomePayload.changedEvcValue;
        }
        if ((i2 & 4) != 0) {
            exchangeResultType = persistedEVCOutcomePayload.exchangeResultType;
        }
        if ((i2 & 8) != 0) {
            z2 = persistedEVCOutcomePayload.isNonVCQuestionFailed;
        }
        if ((i2 & 16) != 0) {
            z3 = persistedEVCOutcomePayload.isHelpMenuCancelSelected;
        }
        boolean z4 = z3;
        ExchangeResultType exchangeResultType2 = exchangeResultType;
        return persistedEVCOutcomePayload.copy(str, eVCValue, exchangeResultType2, z2, z4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCurrency() {
        return this.currency;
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
    public final boolean getIsNonVCQuestionFailed() {
        return this.isNonVCQuestionFailed;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsHelpMenuCancelSelected() {
        return this.isHelpMenuCancelSelected;
    }

    public final PersistedEVCOutcomePayload copy(String currency, EVCValue changedEvcValue, ExchangeResultType exchangeResultType, boolean isNonVCQuestionFailed, boolean isHelpMenuCancelSelected) {
        Intrinsics.checkNotNullParameter(changedEvcValue, "changedEvcValue");
        Intrinsics.checkNotNullParameter(exchangeResultType, "exchangeResultType");
        return new PersistedEVCOutcomePayload(currency, changedEvcValue, exchangeResultType, isNonVCQuestionFailed, isHelpMenuCancelSelected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersistedEVCOutcomePayload)) {
            return false;
        }
        PersistedEVCOutcomePayload persistedEVCOutcomePayload = (PersistedEVCOutcomePayload) other;
        return Intrinsics.areEqual(this.currency, persistedEVCOutcomePayload.currency) && Intrinsics.areEqual(this.changedEvcValue, persistedEVCOutcomePayload.changedEvcValue) && this.exchangeResultType == persistedEVCOutcomePayload.exchangeResultType && this.isNonVCQuestionFailed == persistedEVCOutcomePayload.isNonVCQuestionFailed && this.isHelpMenuCancelSelected == persistedEVCOutcomePayload.isHelpMenuCancelSelected;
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

    public int hashCode() {
        String str = this.currency;
        return Boolean.hashCode(this.isHelpMenuCancelSelected) + J$$ExternalSyntheticOutline0.m((this.exchangeResultType.hashCode() + ((this.changedEvcValue.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31)) * 31, 31, this.isNonVCQuestionFailed);
    }

    public final boolean isHelpMenuCancelSelected() {
        return this.isHelpMenuCancelSelected;
    }

    public final boolean isNonVCQuestionFailed() {
        return this.isNonVCQuestionFailed;
    }

    public String toString() {
        String str = this.currency;
        EVCValue eVCValue = this.changedEvcValue;
        ExchangeResultType exchangeResultType = this.exchangeResultType;
        boolean z2 = this.isNonVCQuestionFailed;
        boolean z3 = this.isHelpMenuCancelSelected;
        StringBuilder sb = new StringBuilder("PersistedEVCOutcomePayload(currency=");
        sb.append(str);
        sb.append(", changedEvcValue=");
        sb.append(eVCValue);
        sb.append(", exchangeResultType=");
        sb.append(exchangeResultType);
        sb.append(", isNonVCQuestionFailed=");
        sb.append(z2);
        sb.append(", isHelpMenuCancelSelected=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
