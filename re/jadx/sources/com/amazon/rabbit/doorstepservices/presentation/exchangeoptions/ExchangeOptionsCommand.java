package com.amazon.rabbit.doorstepservices.presentation.exchangeoptions;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExchangeOptionsInteractor.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsCommand;", "", "<init>", "()V", "Complete", "ShowConvertToRegularModal", "ShowCancelExchangeOrderModal", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsCommand$Complete;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsCommand$ShowCancelExchangeOrderModal;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsCommand$ShowConvertToRegularModal;", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ExchangeOptionsCommand {

    /* JADX INFO: compiled from: ExchangeOptionsInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsCommand$Complete;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsCommand;", "contract", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsContract;", "<init>", "(Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsContract;)V", "getContract$RabbitAndroidDoorStepServices_release", "()Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsContract;", "component1", "component1$RabbitAndroidDoorStepServices_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends ExchangeOptionsCommand {
        private final ExchangeOptionsContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(ExchangeOptionsContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, ExchangeOptionsContract exchangeOptionsContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                exchangeOptionsContract = complete.contract;
            }
            return complete.copy(exchangeOptionsContract);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidDoorStepServices_release, reason: from getter */
        public final ExchangeOptionsContract getContract() {
            return this.contract;
        }

        public final Complete copy(ExchangeOptionsContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new Complete(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && Intrinsics.areEqual(this.contract, ((Complete) other).contract);
        }

        public final ExchangeOptionsContract getContract$RabbitAndroidDoorStepServices_release() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "Complete(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ExchangeOptionsInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsCommand$ShowCancelExchangeOrderModal;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsCommand;", "contract", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsContract;", "<init>", "(Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsContract;)V", "getContract", "()Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowCancelExchangeOrderModal extends ExchangeOptionsCommand {
        private final ExchangeOptionsContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowCancelExchangeOrderModal(ExchangeOptionsContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ ShowCancelExchangeOrderModal copy$default(ShowCancelExchangeOrderModal showCancelExchangeOrderModal, ExchangeOptionsContract exchangeOptionsContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                exchangeOptionsContract = showCancelExchangeOrderModal.contract;
            }
            return showCancelExchangeOrderModal.copy(exchangeOptionsContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ExchangeOptionsContract getContract() {
            return this.contract;
        }

        public final ShowCancelExchangeOrderModal copy(ExchangeOptionsContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new ShowCancelExchangeOrderModal(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowCancelExchangeOrderModal) && Intrinsics.areEqual(this.contract, ((ShowCancelExchangeOrderModal) other).contract);
        }

        public final ExchangeOptionsContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "ShowCancelExchangeOrderModal(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ExchangeOptionsInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsCommand$ShowConvertToRegularModal;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsCommand;", "contract", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsContract;", "<init>", "(Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsContract;)V", "getContract", "()Lcom/amazon/rabbit/doorstepservices/presentation/exchangeoptions/ExchangeOptionsContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowConvertToRegularModal extends ExchangeOptionsCommand {
        private final ExchangeOptionsContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowConvertToRegularModal(ExchangeOptionsContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ ShowConvertToRegularModal copy$default(ShowConvertToRegularModal showConvertToRegularModal, ExchangeOptionsContract exchangeOptionsContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                exchangeOptionsContract = showConvertToRegularModal.contract;
            }
            return showConvertToRegularModal.copy(exchangeOptionsContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ExchangeOptionsContract getContract() {
            return this.contract;
        }

        public final ShowConvertToRegularModal copy(ExchangeOptionsContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new ShowConvertToRegularModal(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowConvertToRegularModal) && Intrinsics.areEqual(this.contract, ((ShowConvertToRegularModal) other).contract);
        }

        public final ExchangeOptionsContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "ShowConvertToRegularModal(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private ExchangeOptionsCommand() {
    }

    public /* synthetic */ ExchangeOptionsCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
