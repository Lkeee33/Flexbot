package com.amazon.rabbit.android.presentation.autoassign.waiting;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.autoassign.AutoAssignContract;
import com.amazon.rabbit.pickup.data.AutoAssignCommingledType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AutoAssignWaitInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/waiting/AutoAssignWaitViewState;", "", "<init>", "()V", "Initialize", "WaitingForAssignment", "AssignmentReady", "AssignmentDelayed", "RouteUnasigned", "Lcom/amazon/rabbit/android/presentation/autoassign/waiting/AutoAssignWaitViewState$AssignmentDelayed;", "Lcom/amazon/rabbit/android/presentation/autoassign/waiting/AutoAssignWaitViewState$AssignmentReady;", "Lcom/amazon/rabbit/android/presentation/autoassign/waiting/AutoAssignWaitViewState$Initialize;", "Lcom/amazon/rabbit/android/presentation/autoassign/waiting/AutoAssignWaitViewState$RouteUnasigned;", "Lcom/amazon/rabbit/android/presentation/autoassign/waiting/AutoAssignWaitViewState$WaitingForAssignment;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AutoAssignWaitViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: AutoAssignWaitInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/waiting/AutoAssignWaitViewState$AssignmentDelayed;", "Lcom/amazon/rabbit/android/presentation/autoassign/waiting/AutoAssignWaitViewState;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AssignmentDelayed extends AutoAssignWaitViewState {
        public static final int $stable = 0;
        public static final AssignmentDelayed INSTANCE = new AssignmentDelayed();

        private AssignmentDelayed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AutoAssignWaitInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/waiting/AutoAssignWaitViewState$AssignmentReady;", "Lcom/amazon/rabbit/android/presentation/autoassign/waiting/AutoAssignWaitViewState;", "contract", "Lcom/amazon/rabbit/android/presentation/autoassign/AutoAssignContract;", "commingledType", "Lcom/amazon/rabbit/pickup/data/AutoAssignCommingledType;", "isSsdRoute", "", "<init>", "(Lcom/amazon/rabbit/android/presentation/autoassign/AutoAssignContract;Lcom/amazon/rabbit/pickup/data/AutoAssignCommingledType;Z)V", "getContract", "()Lcom/amazon/rabbit/android/presentation/autoassign/AutoAssignContract;", "getCommingledType", "()Lcom/amazon/rabbit/pickup/data/AutoAssignCommingledType;", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AssignmentReady extends AutoAssignWaitViewState {
        public static final int $stable = 0;
        private final AutoAssignCommingledType commingledType;
        private final AutoAssignContract contract;
        private final boolean isSsdRoute;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AssignmentReady(AutoAssignContract contract, AutoAssignCommingledType commingledType, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            Intrinsics.checkNotNullParameter(commingledType, "commingledType");
            this.contract = contract;
            this.commingledType = commingledType;
            this.isSsdRoute = z2;
        }

        public /* synthetic */ AssignmentReady(AutoAssignContract autoAssignContract, AutoAssignCommingledType autoAssignCommingledType, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(autoAssignContract, autoAssignCommingledType, (i2 & 4) != 0 ? false : z2);
        }

        public static /* synthetic */ AssignmentReady copy$default(AssignmentReady assignmentReady, AutoAssignContract autoAssignContract, AutoAssignCommingledType autoAssignCommingledType, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                autoAssignContract = assignmentReady.contract;
            }
            if ((i2 & 2) != 0) {
                autoAssignCommingledType = assignmentReady.commingledType;
            }
            if ((i2 & 4) != 0) {
                z2 = assignmentReady.isSsdRoute;
            }
            return assignmentReady.copy(autoAssignContract, autoAssignCommingledType, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AutoAssignContract getContract() {
            return this.contract;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final AutoAssignCommingledType getCommingledType() {
            return this.commingledType;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsSsdRoute() {
            return this.isSsdRoute;
        }

        public final AssignmentReady copy(AutoAssignContract contract, AutoAssignCommingledType commingledType, boolean isSsdRoute) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            Intrinsics.checkNotNullParameter(commingledType, "commingledType");
            return new AssignmentReady(contract, commingledType, isSsdRoute);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AssignmentReady)) {
                return false;
            }
            AssignmentReady assignmentReady = (AssignmentReady) other;
            return Intrinsics.areEqual(this.contract, assignmentReady.contract) && this.commingledType == assignmentReady.commingledType && this.isSsdRoute == assignmentReady.isSsdRoute;
        }

        public final AutoAssignCommingledType getCommingledType() {
            return this.commingledType;
        }

        public final AutoAssignContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isSsdRoute) + ((this.commingledType.hashCode() + (this.contract.hashCode() * 31)) * 31);
        }

        public final boolean isSsdRoute() {
            return this.isSsdRoute;
        }

        public String toString() {
            AutoAssignContract autoAssignContract = this.contract;
            AutoAssignCommingledType autoAssignCommingledType = this.commingledType;
            boolean z2 = this.isSsdRoute;
            StringBuilder sb = new StringBuilder("AssignmentReady(contract=");
            sb.append(autoAssignContract);
            sb.append(", commingledType=");
            sb.append(autoAssignCommingledType);
            sb.append(", isSsdRoute=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: AutoAssignWaitInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/waiting/AutoAssignWaitViewState$Initialize;", "Lcom/amazon/rabbit/android/presentation/autoassign/waiting/AutoAssignWaitViewState;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Initialize extends AutoAssignWaitViewState {
        public static final int $stable = 0;
        public static final Initialize INSTANCE = new Initialize();

        private Initialize() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AutoAssignWaitInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/waiting/AutoAssignWaitViewState$RouteUnasigned;", "Lcom/amazon/rabbit/android/presentation/autoassign/waiting/AutoAssignWaitViewState;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RouteUnasigned extends AutoAssignWaitViewState {
        public static final int $stable = 0;
        public static final RouteUnasigned INSTANCE = new RouteUnasigned();

        private RouteUnasigned() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AutoAssignWaitInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/waiting/AutoAssignWaitViewState$WaitingForAssignment;", "Lcom/amazon/rabbit/android/presentation/autoassign/waiting/AutoAssignWaitViewState;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class WaitingForAssignment extends AutoAssignWaitViewState {
        public static final int $stable = 0;
        public static final WaitingForAssignment INSTANCE = new WaitingForAssignment();

        private WaitingForAssignment() {
            super(null);
        }
    }

    private AutoAssignWaitViewState() {
    }

    public /* synthetic */ AutoAssignWaitViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
