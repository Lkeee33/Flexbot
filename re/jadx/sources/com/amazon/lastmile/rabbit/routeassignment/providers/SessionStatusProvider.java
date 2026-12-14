package com.amazon.lastmile.rabbit.routeassignment.providers;

import com.amazon.lastmile.rabbit.routeassignment.models.TransporterSessionDetails;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteAssignmentProvider.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/rabbit/routeassignment/providers/SessionStatusProvider;", "Lcom/amazon/lastmile/rabbit/routeassignment/providers/RouteAssignmentProvider;", "Lcom/amazon/lastmile/rabbit/routeassignment/models/TransporterSessionDetails;", "route-assignment-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SessionStatusProvider extends RouteAssignmentProvider<TransporterSessionDetails> {

    /* JADX INFO: compiled from: RouteAssignmentProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static RouteAssignmentProvider.RefreshFrequency getRefreshFrequency(SessionStatusProvider sessionStatusProvider) {
            return SessionStatusProvider.super.getRefreshFrequency();
        }

        @Deprecated
        public static void setRefreshFrequency(SessionStatusProvider sessionStatusProvider, RouteAssignmentProvider.RefreshFrequency value) {
            Intrinsics.checkNotNullParameter(value, "value");
            SessionStatusProvider.super.setRefreshFrequency(value);
        }
    }
}
