package com.amazon.lastmile.rabbit.routeassignment.providers;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.lastmile.rabbit.routeassignment.models.ResolvingDataModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: RouteAssignmentProvider.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000fB!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/amazon/lastmile/rabbit/routeassignment/providers/ResolvingDataProvider;", "Lcom/amazon/lastmile/rabbit/routeassignment/providers/RouteAssignmentProvider;", "Lcom/amazon/lastmile/rabbit/routeassignment/models/ResolvingDataModel;", "sessionStatusProvider", "Lcom/amazon/lastmile/rabbit/routeassignment/providers/SessionStatusProvider;", "itineraryStatusProvider", "Lcom/amazon/lastmile/rabbit/routeassignment/providers/ItineraryStatusProvider;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lcom/amazon/lastmile/rabbit/routeassignment/providers/SessionStatusProvider;Lcom/amazon/lastmile/rabbit/routeassignment/providers/ItineraryStatusProvider;Lkotlinx/coroutines/CoroutineScope;)V", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "Component", "route-assignment-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ResolvingDataProvider implements RouteAssignmentProvider<ResolvingDataModel> {
    public static final int $stable = 8;
    private final StateFlow<ResolvingDataModel> model;

    /* JADX INFO: compiled from: RouteAssignmentProvider.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0017¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/rabbit/routeassignment/providers/ResolvingDataProvider$Component;", "", "provideResolvingDataProvider", "Lcom/amazon/lastmile/rabbit/routeassignment/providers/ResolvingDataProvider;", "sessionStatusProvider", "Lcom/amazon/lastmile/rabbit/routeassignment/providers/SessionStatusProvider;", "itineraryStatusProvider", "Lcom/amazon/lastmile/rabbit/routeassignment/providers/ItineraryStatusProvider;", "route-assignment-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Component {

        /* JADX INFO: compiled from: RouteAssignmentProvider.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static ResolvingDataProvider provideResolvingDataProvider(Component component, SessionStatusProvider sessionStatusProvider, ItineraryStatusProvider itineraryStatusProvider) {
                Intrinsics.checkNotNullParameter(sessionStatusProvider, "sessionStatusProvider");
                Intrinsics.checkNotNullParameter(itineraryStatusProvider, "itineraryStatusProvider");
                return Component.super.provideResolvingDataProvider(sessionStatusProvider, itineraryStatusProvider);
            }
        }

        default ResolvingDataProvider provideResolvingDataProvider(SessionStatusProvider sessionStatusProvider, ItineraryStatusProvider itineraryStatusProvider) {
            Intrinsics.checkNotNullParameter(sessionStatusProvider, "sessionStatusProvider");
            Intrinsics.checkNotNullParameter(itineraryStatusProvider, "itineraryStatusProvider");
            return new ResolvingDataProvider(sessionStatusProvider, itineraryStatusProvider, null, 4, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ResolvingDataProvider(SessionStatusProvider sessionStatusProvider, ItineraryStatusProvider itineraryStatusProvider, CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(sessionStatusProvider, "sessionStatusProvider");
        Intrinsics.checkNotNullParameter(itineraryStatusProvider, "itineraryStatusProvider");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Flow flowCombine = FlowKt.combine(sessionStatusProvider.getModel(), itineraryStatusProvider.getModel(), new ResolvingDataProvider$model$1(null));
        SharingStarted.Companion.getClass();
        this.model = FlowKt.stateIn(flowCombine, coroutineScope, SharingStarted.Companion.getEagerly(), new ResolvingDataModel(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0));
    }

    public /* synthetic */ ResolvingDataProvider(SessionStatusProvider sessionStatusProvider, ItineraryStatusProvider itineraryStatusProvider, CoroutineScope coroutineScope, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(sessionStatusProvider, itineraryStatusProvider, (i2 & 4) != 0 ? CoroutineScopeKt.MainScope() : coroutineScope);
    }

    @Override // com.amazon.lastmile.rabbit.routeassignment.providers.RouteAssignmentProvider
    public StateFlow<ResolvingDataModel> getModel() {
        return this.model;
    }

    @Override // com.amazon.lastmile.rabbit.routeassignment.providers.RouteAssignmentProvider
    public /* bridge */ RouteAssignmentProvider.RefreshFrequency getRefreshFrequency() {
        return super.getRefreshFrequency();
    }

    @Override // com.amazon.lastmile.rabbit.routeassignment.providers.RouteAssignmentProvider
    public /* bridge */ void setRefreshFrequency(RouteAssignmentProvider.RefreshFrequency refreshFrequency) {
        super.setRefreshFrequency(refreshFrequency);
    }
}
