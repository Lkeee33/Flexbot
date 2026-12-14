package com.amazon.lastmile.rabbit.routeassignment.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransporterSessionDetails.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0003\"\u0015\u0010\u0005\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003\"\u0015\u0010\u0006\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0003¨\u0006\u0007"}, d2 = {"isBlocked", "", "Lcom/amazon/lastmile/rabbit/routeassignment/models/TransporterSessionDetails;", "(Lcom/amazon/lastmile/rabbit/routeassignment/models/TransporterSessionDetails;)Z", "isPendingArrival", "isIneligible", "isOffDuty", "route-assignment-internal.release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TransporterSessionDetailsKt {
    public static final boolean isBlocked(TransporterSessionDetails transporterSessionDetails) {
        Intrinsics.checkNotNullParameter(transporterSessionDetails, "<this>");
        return transporterSessionDetails.getRouteAssignmentStatus() == SessionRouteAssignmentStatus.Blocked;
    }

    public static final boolean isIneligible(TransporterSessionDetails transporterSessionDetails) {
        Intrinsics.checkNotNullParameter(transporterSessionDetails, "<this>");
        return transporterSessionDetails.getRouteAssignmentStatus() == SessionRouteAssignmentStatus.Ineligible;
    }

    public static final boolean isOffDuty(TransporterSessionDetails transporterSessionDetails) {
        Intrinsics.checkNotNullParameter(transporterSessionDetails, "<this>");
        return transporterSessionDetails.getRouteAssignmentStatus() == SessionRouteAssignmentStatus.OffDuty;
    }

    public static final boolean isPendingArrival(TransporterSessionDetails transporterSessionDetails) {
        Intrinsics.checkNotNullParameter(transporterSessionDetails, "<this>");
        return transporterSessionDetails.getRouteAssignmentStatus() == SessionRouteAssignmentStatus.PendingArrival;
    }
}
