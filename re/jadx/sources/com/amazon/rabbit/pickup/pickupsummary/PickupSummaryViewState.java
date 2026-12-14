package com.amazon.rabbit.pickup.pickupsummary;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickupSummaryInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/pickup/pickupsummary/PickupSummaryViewState;", "", "<init>", "()V", "InitializeRefactor", "Initialize", "Lcom/amazon/rabbit/pickup/pickupsummary/PickupSummaryViewState$Initialize;", "Lcom/amazon/rabbit/pickup/pickupsummary/PickupSummaryViewState$InitializeRefactor;", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PickupSummaryViewState {

    /* JADX INFO: compiled from: PickupSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/pickup/pickupsummary/PickupSummaryViewState$Initialize;", "Lcom/amazon/rabbit/pickup/pickupsummary/PickupSummaryViewState;", "contract", "Lcom/amazon/rabbit/pickup/pickupsummary/PickupSummaryContract;", "<init>", "(Lcom/amazon/rabbit/pickup/pickupsummary/PickupSummaryContract;)V", "getContract", "()Lcom/amazon/rabbit/pickup/pickupsummary/PickupSummaryContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Initialize extends PickupSummaryViewState {
        private final PickupSummaryContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Initialize(PickupSummaryContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ Initialize copy$default(Initialize initialize, PickupSummaryContract pickupSummaryContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                pickupSummaryContract = initialize.contract;
            }
            return initialize.copy(pickupSummaryContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PickupSummaryContract getContract() {
            return this.contract;
        }

        public final Initialize copy(PickupSummaryContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new Initialize(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Initialize) && Intrinsics.areEqual(this.contract, ((Initialize) other).contract);
        }

        public final PickupSummaryContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "Initialize(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: PickupSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/pickup/pickupsummary/PickupSummaryViewState$InitializeRefactor;", "Lcom/amazon/rabbit/pickup/pickupsummary/PickupSummaryViewState;", "contract", "Lcom/amazon/rabbit/pickup/pickupsummary/PickupSummaryExtensionContract;", "<init>", "(Lcom/amazon/rabbit/pickup/pickupsummary/PickupSummaryExtensionContract;)V", "getContract", "()Lcom/amazon/rabbit/pickup/pickupsummary/PickupSummaryExtensionContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class InitializeRefactor extends PickupSummaryViewState {
        private final PickupSummaryExtensionContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InitializeRefactor(PickupSummaryExtensionContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ InitializeRefactor copy$default(InitializeRefactor initializeRefactor, PickupSummaryExtensionContract pickupSummaryExtensionContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                pickupSummaryExtensionContract = initializeRefactor.contract;
            }
            return initializeRefactor.copy(pickupSummaryExtensionContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PickupSummaryExtensionContract getContract() {
            return this.contract;
        }

        public final InitializeRefactor copy(PickupSummaryExtensionContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new InitializeRefactor(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InitializeRefactor) && Intrinsics.areEqual(this.contract, ((InitializeRefactor) other).contract);
        }

        public final PickupSummaryExtensionContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "InitializeRefactor(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private PickupSummaryViewState() {
    }

    public /* synthetic */ PickupSummaryViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
