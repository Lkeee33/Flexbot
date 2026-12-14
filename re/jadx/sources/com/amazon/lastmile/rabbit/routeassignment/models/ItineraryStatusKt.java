package com.amazon.lastmile.rabbit.routeassignment.models;

import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItineraryStatus.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"isRouteAssigned", "", "Lcom/amazon/lastmile/rabbit/routeassignment/models/ItineraryStatus;", "(Lcom/amazon/lastmile/rabbit/routeassignment/models/ItineraryStatus;)Z", "itineraryIsEmpty", "Lcom/amazon/lastmile/rabbit/routeassignment/models/ItineraryStatusUpdate;", "getItineraryIsEmpty", "(Lcom/amazon/lastmile/rabbit/routeassignment/models/ItineraryStatusUpdate;)Z", "route-assignment-internal.release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ItineraryStatusKt {
    public static final boolean getItineraryIsEmpty(ItineraryStatusUpdate itineraryStatusUpdate) {
        Intrinsics.checkNotNullParameter(itineraryStatusUpdate, "<this>");
        return itineraryStatusUpdate.getStatus() == null || itineraryStatusUpdate.getStatus() == ItineraryStatus.Empty;
    }

    public static final boolean isRouteAssigned(ItineraryStatus itineraryStatus) {
        Intrinsics.checkNotNullParameter(itineraryStatus, "<this>");
        return SetsKt__SetsKt.setOf((Object[]) new ItineraryStatus[]{ItineraryStatus.Assigned, ItineraryStatus.ReadyForPickup}).contains(itineraryStatus);
    }
}
