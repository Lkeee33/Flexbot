package com.amazon.rabbit.unifiedautoassign.routeready;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RouteReadyInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/unifiedautoassign/routeready/RouteReadyCommand;", "", "<init>", "()V", "Continue", "Lcom/amazon/rabbit/unifiedautoassign/routeready/RouteReadyCommand$Continue;", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class RouteReadyCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: RouteReadyInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/unifiedautoassign/routeready/RouteReadyCommand$Continue;", "Lcom/amazon/rabbit/unifiedautoassign/routeready/RouteReadyCommand;", "<init>", "()V", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Continue extends RouteReadyCommand {
        public static final int $stable = 0;
        public static final Continue INSTANCE = new Continue();

        private Continue() {
            super(null);
        }
    }

    private RouteReadyCommand() {
    }

    public /* synthetic */ RouteReadyCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
