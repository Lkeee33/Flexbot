package com.amazon.rabbit.routeassignment.presentation.routeoverview;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteOverviewInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/routeassignment/presentation/routeoverview/RouteOverviewViewState;", "", "<init>", "()V", "Initiate", "Lcom/amazon/rabbit/routeassignment/presentation/routeoverview/RouteOverviewViewState$Initiate;", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class RouteOverviewViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: RouteOverviewInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/routeassignment/presentation/routeoverview/RouteOverviewViewState$Initiate;", "Lcom/amazon/rabbit/routeassignment/presentation/routeoverview/RouteOverviewViewState;", "contract", "Lcom/amazon/rabbit/routeassignment/presentation/routeoverview/RouteOverviewContract;", "<init>", "(Lcom/amazon/rabbit/routeassignment/presentation/routeoverview/RouteOverviewContract;)V", "getContract", "()Lcom/amazon/rabbit/routeassignment/presentation/routeoverview/RouteOverviewContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Initiate extends RouteOverviewViewState {
        public static final int $stable = 0;
        private final RouteOverviewContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Initiate(RouteOverviewContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ Initiate copy$default(Initiate initiate, RouteOverviewContract routeOverviewContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                routeOverviewContract = initiate.contract;
            }
            return initiate.copy(routeOverviewContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RouteOverviewContract getContract() {
            return this.contract;
        }

        public final Initiate copy(RouteOverviewContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new Initiate(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Initiate) && Intrinsics.areEqual(this.contract, ((Initiate) other).contract);
        }

        public final RouteOverviewContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "Initiate(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private RouteOverviewViewState() {
    }

    public /* synthetic */ RouteOverviewViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
