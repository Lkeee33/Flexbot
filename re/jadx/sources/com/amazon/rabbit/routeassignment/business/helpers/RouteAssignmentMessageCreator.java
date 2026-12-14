package com.amazon.rabbit.routeassignment.business.helpers;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.routeassignment.business.models.RabbitUserPerformedCheckin;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteAssignmentMessageCreator.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 1)
@Singleton
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/routeassignment/business/helpers/RouteAssignmentMessageCreator;", "", "<init>", "()V", "createUserPerformedCheckinMessage", "Lcom/amazon/rabbit/routeassignment/business/models/RabbitUserPerformedCheckin$V1;", "sessionId", "", "providerReservationId", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class RouteAssignmentMessageCreator {
    public static final int $stable = 0;

    @Inject
    public RouteAssignmentMessageCreator() {
    }

    public RabbitUserPerformedCheckin.V1 createUserPerformedCheckinMessage(String sessionId, String providerReservationId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(providerReservationId, "providerReservationId");
        return new RabbitUserPerformedCheckin.V1(sessionId, providerReservationId, true, null, 8, null);
    }
}
