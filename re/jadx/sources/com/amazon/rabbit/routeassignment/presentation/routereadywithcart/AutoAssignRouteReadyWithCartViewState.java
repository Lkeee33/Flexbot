package com.amazon.rabbit.routeassignment.presentation.routereadywithcart;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AutoAssignRouteReadyWithCartInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/routeassignment/presentation/routereadywithcart/AutoAssignRouteReadyWithCartViewState;", "", "<init>", "()V", "Initialize", "UpdateRouteReadyView", "Lcom/amazon/rabbit/routeassignment/presentation/routereadywithcart/AutoAssignRouteReadyWithCartViewState$Initialize;", "Lcom/amazon/rabbit/routeassignment/presentation/routereadywithcart/AutoAssignRouteReadyWithCartViewState$UpdateRouteReadyView;", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AutoAssignRouteReadyWithCartViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: AutoAssignRouteReadyWithCartInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/routeassignment/presentation/routereadywithcart/AutoAssignRouteReadyWithCartViewState$Initialize;", "Lcom/amazon/rabbit/routeassignment/presentation/routereadywithcart/AutoAssignRouteReadyWithCartViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Initialize extends AutoAssignRouteReadyWithCartViewState {
        public static final int $stable = 0;
        public static final Initialize INSTANCE = new Initialize();

        private Initialize() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Initialize);
        }

        public int hashCode() {
            return 1602942297;
        }

        public String toString() {
            return "Initialize";
        }
    }

    /* JADX INFO: compiled from: AutoAssignRouteReadyWithCartInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/routeassignment/presentation/routereadywithcart/AutoAssignRouteReadyWithCartViewState$UpdateRouteReadyView;", "Lcom/amazon/rabbit/routeassignment/presentation/routereadywithcart/AutoAssignRouteReadyWithCartViewState;", "contract", "Lcom/amazon/rabbit/routeassignment/presentation/routereadywithcart/AutoAssignRouteReadyWithCartContract;", "shouldShowSeeRouteOverviewButton", "", "<init>", "(Lcom/amazon/rabbit/routeassignment/presentation/routereadywithcart/AutoAssignRouteReadyWithCartContract;Z)V", "getContract", "()Lcom/amazon/rabbit/routeassignment/presentation/routereadywithcart/AutoAssignRouteReadyWithCartContract;", "getShouldShowSeeRouteOverviewButton", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UpdateRouteReadyView extends AutoAssignRouteReadyWithCartViewState {
        public static final int $stable = 0;
        private final AutoAssignRouteReadyWithCartContract contract;
        private final boolean shouldShowSeeRouteOverviewButton;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateRouteReadyView(AutoAssignRouteReadyWithCartContract contract, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
            this.shouldShowSeeRouteOverviewButton = z2;
        }

        public static /* synthetic */ UpdateRouteReadyView copy$default(UpdateRouteReadyView updateRouteReadyView, AutoAssignRouteReadyWithCartContract autoAssignRouteReadyWithCartContract, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                autoAssignRouteReadyWithCartContract = updateRouteReadyView.contract;
            }
            if ((i2 & 2) != 0) {
                z2 = updateRouteReadyView.shouldShowSeeRouteOverviewButton;
            }
            return updateRouteReadyView.copy(autoAssignRouteReadyWithCartContract, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AutoAssignRouteReadyWithCartContract getContract() {
            return this.contract;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getShouldShowSeeRouteOverviewButton() {
            return this.shouldShowSeeRouteOverviewButton;
        }

        public final UpdateRouteReadyView copy(AutoAssignRouteReadyWithCartContract contract, boolean shouldShowSeeRouteOverviewButton) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new UpdateRouteReadyView(contract, shouldShowSeeRouteOverviewButton);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateRouteReadyView)) {
                return false;
            }
            UpdateRouteReadyView updateRouteReadyView = (UpdateRouteReadyView) other;
            return Intrinsics.areEqual(this.contract, updateRouteReadyView.contract) && this.shouldShowSeeRouteOverviewButton == updateRouteReadyView.shouldShowSeeRouteOverviewButton;
        }

        public final AutoAssignRouteReadyWithCartContract getContract() {
            return this.contract;
        }

        public final boolean getShouldShowSeeRouteOverviewButton() {
            return this.shouldShowSeeRouteOverviewButton;
        }

        public int hashCode() {
            return Boolean.hashCode(this.shouldShowSeeRouteOverviewButton) + (this.contract.hashCode() * 31);
        }

        public String toString() {
            return "UpdateRouteReadyView(contract=" + this.contract + ", shouldShowSeeRouteOverviewButton=" + this.shouldShowSeeRouteOverviewButton + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private AutoAssignRouteReadyWithCartViewState() {
    }

    public /* synthetic */ AutoAssignRouteReadyWithCartViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
