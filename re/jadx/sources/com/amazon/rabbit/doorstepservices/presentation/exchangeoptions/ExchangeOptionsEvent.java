package com.amazon.rabbit.doorstepservices.presentation.exchangeoptions;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.business.metrics.PickupPreReqMetricsDelegateImpl;
import com.amazon.rabbit.doorstepservices.business.exchange.ExchangeResultType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExchangeOptionsInteractor.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsEvent;", "", "<init>", "()V", "ContinueButtonPressed", "FinishSelection", PickupPreReqMetricsDelegateImpl.START, "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsEvent$ContinueButtonPressed;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsEvent$FinishSelection;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsEvent$Start;", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ExchangeOptionsEvent {

    /* JADX INFO: compiled from: ExchangeOptionsInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsEvent$ContinueButtonPressed;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsEvent;", "selectedExchangeOption", "Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;", "<init>", "(Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;)V", "getSelectedExchangeOption", "()Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ContinueButtonPressed extends ExchangeOptionsEvent {
        private final ExchangeResultType selectedExchangeOption;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ContinueButtonPressed(ExchangeResultType selectedExchangeOption) {
            super(null);
            Intrinsics.checkNotNullParameter(selectedExchangeOption, "selectedExchangeOption");
            this.selectedExchangeOption = selectedExchangeOption;
        }

        public static /* synthetic */ ContinueButtonPressed copy$default(ContinueButtonPressed continueButtonPressed, ExchangeResultType exchangeResultType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                exchangeResultType = continueButtonPressed.selectedExchangeOption;
            }
            return continueButtonPressed.copy(exchangeResultType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ExchangeResultType getSelectedExchangeOption() {
            return this.selectedExchangeOption;
        }

        public final ContinueButtonPressed copy(ExchangeResultType selectedExchangeOption) {
            Intrinsics.checkNotNullParameter(selectedExchangeOption, "selectedExchangeOption");
            return new ContinueButtonPressed(selectedExchangeOption);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ContinueButtonPressed) && this.selectedExchangeOption == ((ContinueButtonPressed) other).selectedExchangeOption;
        }

        public final ExchangeResultType getSelectedExchangeOption() {
            return this.selectedExchangeOption;
        }

        public int hashCode() {
            return this.selectedExchangeOption.hashCode();
        }

        public String toString() {
            return "ContinueButtonPressed(selectedExchangeOption=" + this.selectedExchangeOption + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ExchangeOptionsInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsEvent$FinishSelection;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsEvent;", "contract", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsContract;", "<init>", "(Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsContract;)V", "getContract", "()Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class FinishSelection extends ExchangeOptionsEvent {
        private final ExchangeOptionsContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FinishSelection(ExchangeOptionsContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ FinishSelection copy$default(FinishSelection finishSelection, ExchangeOptionsContract exchangeOptionsContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                exchangeOptionsContract = finishSelection.contract;
            }
            return finishSelection.copy(exchangeOptionsContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ExchangeOptionsContract getContract() {
            return this.contract;
        }

        public final FinishSelection copy(ExchangeOptionsContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new FinishSelection(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FinishSelection) && Intrinsics.areEqual(this.contract, ((FinishSelection) other).contract);
        }

        public final ExchangeOptionsContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "FinishSelection(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ExchangeOptionsInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsEvent$Start;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsEvent;", "<init>", "()V", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Start extends ExchangeOptionsEvent {
        public static final Start INSTANCE = new Start();

        private Start() {
            super(null);
        }
    }

    private ExchangeOptionsEvent() {
    }

    public /* synthetic */ ExchangeOptionsEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
