package com.amazon.rabbit.pickup.routescaninstructions;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RouteScanInstructionsInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/pickup/routescaninstructions/RouteScanInstructionsEvent;", "", "<init>", "()V", "ScanRouteCode", "NoRouteAvailable", "Lcom/amazon/rabbit/pickup/routescaninstructions/RouteScanInstructionsEvent$NoRouteAvailable;", "Lcom/amazon/rabbit/pickup/routescaninstructions/RouteScanInstructionsEvent$ScanRouteCode;", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class RouteScanInstructionsEvent {

    /* JADX INFO: compiled from: RouteScanInstructionsInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/routescaninstructions/RouteScanInstructionsEvent$NoRouteAvailable;", "Lcom/amazon/rabbit/pickup/routescaninstructions/RouteScanInstructionsEvent;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NoRouteAvailable extends RouteScanInstructionsEvent {
        public static final NoRouteAvailable INSTANCE = new NoRouteAvailable();

        private NoRouteAvailable() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RouteScanInstructionsInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/routescaninstructions/RouteScanInstructionsEvent$ScanRouteCode;", "Lcom/amazon/rabbit/pickup/routescaninstructions/RouteScanInstructionsEvent;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ScanRouteCode extends RouteScanInstructionsEvent {
        public static final ScanRouteCode INSTANCE = new ScanRouteCode();

        private ScanRouteCode() {
            super(null);
        }
    }

    private RouteScanInstructionsEvent() {
    }

    public /* synthetic */ RouteScanInstructionsEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
