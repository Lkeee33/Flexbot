package com.amazon.rabbit.routeassignment.business.helpers;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.presentation.pickup.unified.extensions.BlockedDelegate;
import com.amazon.rabbit.android.presentation.pickup.unified.extensions.PresentOfferDelegate;
import com.amazon.rabbit.android.presentation.pickup.unified.extensions.QueryAssignmentWorkflowDelegate;
import com.amazon.rabbit.android.presentation.pickup.unified.extensions.ReadyForPickupDelegate;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* JADX INFO: compiled from: RouteAssignmentStateMachineToWorkflowNameMap.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/routeassignment/business/helpers/RouteAssignmentStateMachineToWorkflowNameMap;", "", "<init>", "()V", "nameMap", "", "", "Lcom/amazon/rabbit/routeassignment/business/helpers/RouteAssignmentWorkflowName;", "getNameMap", "()Ljava/util/Map;", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RouteAssignmentStateMachineToWorkflowNameMap {
    public static final RouteAssignmentStateMachineToWorkflowNameMap INSTANCE = new RouteAssignmentStateMachineToWorkflowNameMap();
    private static final Map<String, RouteAssignmentWorkflowName> nameMap = MapsKt__MapsKt.mapOf(TuplesKt.to("AutoAssignStatusStateMachine", RouteAssignmentWorkflowName.STATUS), TuplesKt.to(BlockedDelegate.BLOCKED_SM, RouteAssignmentWorkflowName.BLOCKED), TuplesKt.to(PresentOfferDelegate.PRESENT_OFFER_SM, RouteAssignmentWorkflowName.PRESENT_OFFER), TuplesKt.to(QueryAssignmentWorkflowDelegate.QUERY_AUTO_ASSIGN_SM, RouteAssignmentWorkflowName.AWF_CONFIG_FETCH), TuplesKt.to(ReadyForPickupDelegate.READY_FOR_PICKUP_SM, RouteAssignmentWorkflowName.ROUTE_READY));
    public static final int $stable = 8;

    private RouteAssignmentStateMachineToWorkflowNameMap() {
    }

    public final Map<String, RouteAssignmentWorkflowName> getNameMap() {
        return nameMap;
    }
}
