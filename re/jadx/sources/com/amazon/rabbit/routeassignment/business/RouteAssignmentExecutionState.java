package com.amazon.rabbit.routeassignment.business;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RouteAssignmentExecutionState.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/routeassignment/business/RouteAssignmentExecutionState;", "", "<init>", "()V", "PENDING_ASSIGNMENT", "ROUTE_ASSIGNED_PENDING_PICKUP", "PENDING_FETCH_REQUIREMENT", "NO_ASSIGNMENT_REQUIRED", "Lcom/amazon/rabbit/routeassignment/business/RouteAssignmentExecutionState$NO_ASSIGNMENT_REQUIRED;", "Lcom/amazon/rabbit/routeassignment/business/RouteAssignmentExecutionState$PENDING_ASSIGNMENT;", "Lcom/amazon/rabbit/routeassignment/business/RouteAssignmentExecutionState$PENDING_FETCH_REQUIREMENT;", "Lcom/amazon/rabbit/routeassignment/business/RouteAssignmentExecutionState$ROUTE_ASSIGNED_PENDING_PICKUP;", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class RouteAssignmentExecutionState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: RouteAssignmentExecutionState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u00020\u0005H\u0096\u0080\u0004¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/routeassignment/business/RouteAssignmentExecutionState$NO_ASSIGNMENT_REQUIRED;", "Lcom/amazon/rabbit/routeassignment/business/RouteAssignmentExecutionState;", "<init>", "()V", "toString", "", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NO_ASSIGNMENT_REQUIRED extends RouteAssignmentExecutionState {
        public static final int $stable = 0;
        public static final NO_ASSIGNMENT_REQUIRED INSTANCE = new NO_ASSIGNMENT_REQUIRED();

        private NO_ASSIGNMENT_REQUIRED() {
            super(null);
        }

        public String toString() {
            return "NO_ASSIGNMENT_REQUIRED";
        }
    }

    /* JADX INFO: compiled from: RouteAssignmentExecutionState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u00020\u0005H\u0096\u0080\u0004¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/routeassignment/business/RouteAssignmentExecutionState$PENDING_ASSIGNMENT;", "Lcom/amazon/rabbit/routeassignment/business/RouteAssignmentExecutionState;", "<init>", "()V", "toString", "", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PENDING_ASSIGNMENT extends RouteAssignmentExecutionState {
        public static final int $stable = 0;
        public static final PENDING_ASSIGNMENT INSTANCE = new PENDING_ASSIGNMENT();

        private PENDING_ASSIGNMENT() {
            super(null);
        }

        public String toString() {
            return "PENDING_ASSIGNMENT";
        }
    }

    /* JADX INFO: compiled from: RouteAssignmentExecutionState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u00020\u0005H\u0096\u0080\u0004¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/routeassignment/business/RouteAssignmentExecutionState$PENDING_FETCH_REQUIREMENT;", "Lcom/amazon/rabbit/routeassignment/business/RouteAssignmentExecutionState;", "<init>", "()V", "toString", "", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PENDING_FETCH_REQUIREMENT extends RouteAssignmentExecutionState {
        public static final int $stable = 0;
        public static final PENDING_FETCH_REQUIREMENT INSTANCE = new PENDING_FETCH_REQUIREMENT();

        private PENDING_FETCH_REQUIREMENT() {
            super(null);
        }

        public String toString() {
            return "PENDING_FETCH_REQUIREMENT";
        }
    }

    /* JADX INFO: compiled from: RouteAssignmentExecutionState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u00020\u0005H\u0096\u0080\u0004¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/routeassignment/business/RouteAssignmentExecutionState$ROUTE_ASSIGNED_PENDING_PICKUP;", "Lcom/amazon/rabbit/routeassignment/business/RouteAssignmentExecutionState;", "<init>", "()V", "toString", "", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ROUTE_ASSIGNED_PENDING_PICKUP extends RouteAssignmentExecutionState {
        public static final int $stable = 0;
        public static final ROUTE_ASSIGNED_PENDING_PICKUP INSTANCE = new ROUTE_ASSIGNED_PENDING_PICKUP();

        private ROUTE_ASSIGNED_PENDING_PICKUP() {
            super(null);
        }

        public String toString() {
            return "ROUTE_ASSIGNED_PENDING_PICKUP";
        }
    }

    private RouteAssignmentExecutionState() {
    }

    public /* synthetic */ RouteAssignmentExecutionState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
