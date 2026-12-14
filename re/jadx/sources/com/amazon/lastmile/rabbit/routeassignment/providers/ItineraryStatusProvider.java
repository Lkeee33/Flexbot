package com.amazon.lastmile.rabbit.routeassignment.providers;

import com.amazon.lastmile.rabbit.routeassignment.models.ItineraryStatusUpdate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteAssignmentProvider.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/rabbit/routeassignment/providers/ItineraryStatusProvider;", "Lcom/amazon/lastmile/rabbit/routeassignment/providers/RouteAssignmentProvider;", "Lcom/amazon/lastmile/rabbit/routeassignment/models/ItineraryStatusUpdate;", "route-assignment-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ItineraryStatusProvider extends RouteAssignmentProvider<ItineraryStatusUpdate> {

    /* JADX INFO: compiled from: RouteAssignmentProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static RouteAssignmentProvider.RefreshFrequency getRefreshFrequency(ItineraryStatusProvider itineraryStatusProvider) {
            return ItineraryStatusProvider.super.getRefreshFrequency();
        }

        @Deprecated
        public static void setRefreshFrequency(ItineraryStatusProvider itineraryStatusProvider, RouteAssignmentProvider.RefreshFrequency value) {
            Intrinsics.checkNotNullParameter(value, "value");
            ItineraryStatusProvider.super.setRefreshFrequency(value);
        }
    }
}
