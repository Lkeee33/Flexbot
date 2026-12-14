package com.amazon.rabbit.routeassignment.presentation.routereadywithcart;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AutoAssignRouteReadyWithCartInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/routeassignment/presentation/routereadywithcart/AutoAssignRouteReadyWithCartEvent;", "", "<init>", "()V", "ContinueButtonClicked", "ShowSeeRouteOverviewButton", "SeeRouteOverviewButtonClicked", "Initialize", "Lcom/amazon/rabbit/routeassignment/presentation/routereadywithcart/AutoAssignRouteReadyWithCartEvent$ContinueButtonClicked;", "Lcom/amazon/rabbit/routeassignment/presentation/routereadywithcart/AutoAssignRouteReadyWithCartEvent$Initialize;", "Lcom/amazon/rabbit/routeassignment/presentation/routereadywithcart/AutoAssignRouteReadyWithCartEvent$SeeRouteOverviewButtonClicked;", "Lcom/amazon/rabbit/routeassignment/presentation/routereadywithcart/AutoAssignRouteReadyWithCartEvent$ShowSeeRouteOverviewButton;", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AutoAssignRouteReadyWithCartEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: AutoAssignRouteReadyWithCartInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/routeassignment/presentation/routereadywithcart/AutoAssignRouteReadyWithCartEvent$ContinueButtonClicked;", "Lcom/amazon/rabbit/routeassignment/presentation/routereadywithcart/AutoAssignRouteReadyWithCartEvent;", "<init>", "()V", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ContinueButtonClicked extends AutoAssignRouteReadyWithCartEvent {
        public static final int $stable = 0;
        public static final ContinueButtonClicked INSTANCE = new ContinueButtonClicked();

        private ContinueButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AutoAssignRouteReadyWithCartInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/routeassignment/presentation/routereadywithcart/AutoAssignRouteReadyWithCartEvent$Initialize;", "Lcom/amazon/rabbit/routeassignment/presentation/routereadywithcart/AutoAssignRouteReadyWithCartEvent;", "contract", "Lcom/amazon/rabbit/routeassignment/presentation/routereadywithcart/AutoAssignRouteReadyWithCartContract;", "<init>", "(Lcom/amazon/rabbit/routeassignment/presentation/routereadywithcart/AutoAssignRouteReadyWithCartContract;)V", "getContract", "()Lcom/amazon/rabbit/routeassignment/presentation/routereadywithcart/AutoAssignRouteReadyWithCartContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Initialize extends AutoAssignRouteReadyWithCartEvent {
        public static final int $stable = 0;
        private final AutoAssignRouteReadyWithCartContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Initialize(AutoAssignRouteReadyWithCartContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ Initialize copy$default(Initialize initialize, AutoAssignRouteReadyWithCartContract autoAssignRouteReadyWithCartContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                autoAssignRouteReadyWithCartContract = initialize.contract;
            }
            return initialize.copy(autoAssignRouteReadyWithCartContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AutoAssignRouteReadyWithCartContract getContract() {
            return this.contract;
        }

        public final Initialize copy(AutoAssignRouteReadyWithCartContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new Initialize(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Initialize) && Intrinsics.areEqual(this.contract, ((Initialize) other).contract);
        }

        public final AutoAssignRouteReadyWithCartContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "Initialize(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: AutoAssignRouteReadyWithCartInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/routeassignment/presentation/routereadywithcart/AutoAssignRouteReadyWithCartEvent$SeeRouteOverviewButtonClicked;", "Lcom/amazon/rabbit/routeassignment/presentation/routereadywithcart/AutoAssignRouteReadyWithCartEvent;", "<init>", "()V", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SeeRouteOverviewButtonClicked extends AutoAssignRouteReadyWithCartEvent {
        public static final int $stable = 0;
        public static final SeeRouteOverviewButtonClicked INSTANCE = new SeeRouteOverviewButtonClicked();

        private SeeRouteOverviewButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AutoAssignRouteReadyWithCartInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/routeassignment/presentation/routereadywithcart/AutoAssignRouteReadyWithCartEvent$ShowSeeRouteOverviewButton;", "Lcom/amazon/rabbit/routeassignment/presentation/routereadywithcart/AutoAssignRouteReadyWithCartEvent;", "<init>", "()V", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ShowSeeRouteOverviewButton extends AutoAssignRouteReadyWithCartEvent {
        public static final int $stable = 0;
        public static final ShowSeeRouteOverviewButton INSTANCE = new ShowSeeRouteOverviewButton();

        private ShowSeeRouteOverviewButton() {
            super(null);
        }
    }

    private AutoAssignRouteReadyWithCartEvent() {
    }

    public /* synthetic */ AutoAssignRouteReadyWithCartEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
