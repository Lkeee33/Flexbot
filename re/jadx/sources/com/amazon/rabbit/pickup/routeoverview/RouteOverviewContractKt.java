package com.amazon.rabbit.pickup.routeoverview;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteOverviewContract.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003¨\u0006\u0004"}, d2 = {"isTipsEligible", "", "Lcom/amazon/rabbit/pickup/routeoverview/RouteOverview;", "(Lcom/amazon/rabbit/pickup/routeoverview/RouteOverview;)Z", "RabbitPickup-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RouteOverviewContractKt {
    public static final boolean isTipsEligible(RouteOverview routeOverview) {
        Intrinsics.checkNotNullParameter(routeOverview, "<this>");
        return routeOverview.getEstimatedTips() > 0.0d;
    }
}
