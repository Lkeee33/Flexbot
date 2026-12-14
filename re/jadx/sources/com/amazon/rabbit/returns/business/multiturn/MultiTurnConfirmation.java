package com.amazon.rabbit.returns.business.multiturn;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MultiTurnConfirmationInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/returns/business/multiturn/MultiTurnConfirmation;", "", "Command", "Event", "ViewState", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MultiTurnConfirmation {

    /* JADX INFO: compiled from: MultiTurnConfirmationInteractor.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/returns/business/multiturn/MultiTurnConfirmation$Command;", "", "Complete", "Lcom/amazon/rabbit/returns/business/multiturn/MultiTurnConfirmation$Command$Complete;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Command {

        /* JADX INFO: compiled from: MultiTurnConfirmationInteractor.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/returns/business/multiturn/MultiTurnConfirmation$Command$Complete;", "Lcom/amazon/rabbit/returns/business/multiturn/MultiTurnConfirmation$Command;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Complete implements Command {
            public static final Complete INSTANCE = new Complete();

            private Complete() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Complete);
            }

            public int hashCode() {
                return 775210083;
            }

            public String toString() {
                return "Complete";
            }
        }
    }

    /* JADX INFO: compiled from: MultiTurnConfirmationInteractor.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/returns/business/multiturn/MultiTurnConfirmation$Event;", "", "PrimaryClicked", "Lcom/amazon/rabbit/returns/business/multiturn/MultiTurnConfirmation$Event$PrimaryClicked;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Event {

        /* JADX INFO: compiled from: MultiTurnConfirmationInteractor.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/returns/business/multiturn/MultiTurnConfirmation$Event$PrimaryClicked;", "Lcom/amazon/rabbit/returns/business/multiturn/MultiTurnConfirmation$Event;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class PrimaryClicked implements Event {
            public static final PrimaryClicked INSTANCE = new PrimaryClicked();

            private PrimaryClicked() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof PrimaryClicked);
            }

            public int hashCode() {
                return 1030240768;
            }

            public String toString() {
                return "PrimaryClicked";
            }
        }
    }

    /* JADX INFO: compiled from: MultiTurnConfirmationInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/returns/business/multiturn/MultiTurnConfirmation$ViewState;", "", "contract", "Lcom/amazon/rabbit/returns/business/multiturn/MultiTurnConfirmationContract;", "<init>", "(Lcom/amazon/rabbit/returns/business/multiturn/MultiTurnConfirmationContract;)V", "getContract", "()Lcom/amazon/rabbit/returns/business/multiturn/MultiTurnConfirmationContract;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ViewState {
        private final MultiTurnConfirmationContract contract;

        public ViewState(MultiTurnConfirmationContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ ViewState copy$default(ViewState viewState, MultiTurnConfirmationContract multiTurnConfirmationContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                multiTurnConfirmationContract = viewState.contract;
            }
            return viewState.copy(multiTurnConfirmationContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MultiTurnConfirmationContract getContract() {
            return this.contract;
        }

        public final ViewState copy(MultiTurnConfirmationContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new ViewState(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ViewState) && Intrinsics.areEqual(this.contract, ((ViewState) other).contract);
        }

        public final MultiTurnConfirmationContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "ViewState(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }
}
