package com.amazon.rabbit.returns.business.instationconfirmation;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InStationConfirmationInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/rabbit/returns/business/instationconfirmation/InStationConfirmationEvent;", "", "<init>", "()V", "ConfirmationButtonClicked", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class InStationConfirmationEvent {

    /* JADX INFO: compiled from: InStationConfirmationInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/returns/business/instationconfirmation/InStationConfirmationEvent$ConfirmationButtonClicked;", "Lcom/amazon/rabbit/returns/business/instationconfirmation/InStationConfirmationEvent;", "contract", "Lcom/amazon/rabbit/returns/business/instationconfirmation/InStationConfirmationContract;", "<init>", "(Lcom/amazon/rabbit/returns/business/instationconfirmation/InStationConfirmationContract;)V", "getContract", "()Lcom/amazon/rabbit/returns/business/instationconfirmation/InStationConfirmationContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ConfirmationButtonClicked extends InStationConfirmationEvent {
        private final InStationConfirmationContract contract;

        public ConfirmationButtonClicked(InStationConfirmationContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ ConfirmationButtonClicked copy$default(ConfirmationButtonClicked confirmationButtonClicked, InStationConfirmationContract inStationConfirmationContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                inStationConfirmationContract = confirmationButtonClicked.contract;
            }
            return confirmationButtonClicked.copy(inStationConfirmationContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final InStationConfirmationContract getContract() {
            return this.contract;
        }

        public final ConfirmationButtonClicked copy(InStationConfirmationContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new ConfirmationButtonClicked(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ConfirmationButtonClicked) && Intrinsics.areEqual(this.contract, ((ConfirmationButtonClicked) other).contract);
        }

        public final InStationConfirmationContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "ConfirmationButtonClicked(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }
}
