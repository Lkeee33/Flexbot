package com.amazon.lastmile.rabbit.routeassignment.app.platform;

import kotlin.Metadata;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: RouteAssignmentScopeProvider.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/rabbit/routeassignment/app/platform/RouteAssignmentScopeProvider;", "", "routeAssignmentScope", "Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/CoroutineScope;", "getRouteAssignmentScope", "()Lkotlinx/coroutines/flow/StateFlow;", "route-assignment-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RouteAssignmentScopeProvider {
    StateFlow<CoroutineScope> getRouteAssignmentScope();
}
