package com.amazon.lastmile.rabbit.routeassignment.providers;

import com.amazon.lastmile.rabbit.routeassignment.models.RouteOfferDetails;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteAssignmentProvider.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0004H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/rabbit/routeassignment/providers/RouteOfferProvider;", "Lcom/amazon/lastmile/rabbit/routeassignment/providers/RouteAssignmentProvider;", "Lcom/amazon/lastmile/rabbit/routeassignment/models/RouteOfferDetails;", "clearRouteOfferDetails", "", "route-assignment-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RouteOfferProvider extends RouteAssignmentProvider<RouteOfferDetails> {

    /* JADX INFO: compiled from: RouteAssignmentProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static RouteAssignmentProvider.RefreshFrequency getRefreshFrequency(RouteOfferProvider routeOfferProvider) {
            return RouteOfferProvider.super.getRefreshFrequency();
        }

        @Deprecated
        public static void setRefreshFrequency(RouteOfferProvider routeOfferProvider, RouteAssignmentProvider.RefreshFrequency value) {
            Intrinsics.checkNotNullParameter(value, "value");
            RouteOfferProvider.super.setRefreshFrequency(value);
        }
    }

    void clearRouteOfferDetails();
}
