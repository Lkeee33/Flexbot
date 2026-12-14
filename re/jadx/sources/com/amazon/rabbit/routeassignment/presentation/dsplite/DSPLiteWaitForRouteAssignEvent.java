package com.amazon.rabbit.routeassignment.presentation.dsplite;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DSPLiteWaitForRouteAssignInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/routeassignment/presentation/dsplite/DSPLiteWaitForRouteAssignEvent;", "", "<init>", "()V", "Initiate", "StartPeriodicItineraryRequests", "StopPeriodicItineraryRequests", "OnTimeOut", "ValidateItineraryUpdate", "OnManualPickup", "OnRouteAssigned", "Lcom/amazon/rabbit/routeassignment/presentation/dsplite/DSPLiteWaitForRouteAssignEvent$Initiate;", "Lcom/amazon/rabbit/routeassignment/presentation/dsplite/DSPLiteWaitForRouteAssignEvent$OnManualPickup;", "Lcom/amazon/rabbit/routeassignment/presentation/dsplite/DSPLiteWaitForRouteAssignEvent$OnRouteAssigned;", "Lcom/amazon/rabbit/routeassignment/presentation/dsplite/DSPLiteWaitForRouteAssignEvent$OnTimeOut;", "Lcom/amazon/rabbit/routeassignment/presentation/dsplite/DSPLiteWaitForRouteAssignEvent$StartPeriodicItineraryRequests;", "Lcom/amazon/rabbit/routeassignment/presentation/dsplite/DSPLiteWaitForRouteAssignEvent$StopPeriodicItineraryRequests;", "Lcom/amazon/rabbit/routeassignment/presentation/dsplite/DSPLiteWaitForRouteAssignEvent$ValidateItineraryUpdate;", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DSPLiteWaitForRouteAssignEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: DSPLiteWaitForRouteAssignInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/routeassignment/presentation/dsplite/DSPLiteWaitForRouteAssignEvent$Initiate;", "Lcom/amazon/rabbit/routeassignment/presentation/dsplite/DSPLiteWaitForRouteAssignEvent;", "<init>", "()V", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Initiate extends DSPLiteWaitForRouteAssignEvent {
        public static final int $stable = 0;
        public static final Initiate INSTANCE = new Initiate();

        private Initiate() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DSPLiteWaitForRouteAssignInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/routeassignment/presentation/dsplite/DSPLiteWaitForRouteAssignEvent$OnManualPickup;", "Lcom/amazon/rabbit/routeassignment/presentation/dsplite/DSPLiteWaitForRouteAssignEvent;", "<init>", "()V", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnManualPickup extends DSPLiteWaitForRouteAssignEvent {
        public static final int $stable = 0;
        public static final OnManualPickup INSTANCE = new OnManualPickup();

        private OnManualPickup() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DSPLiteWaitForRouteAssignInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/routeassignment/presentation/dsplite/DSPLiteWaitForRouteAssignEvent$OnRouteAssigned;", "Lcom/amazon/rabbit/routeassignment/presentation/dsplite/DSPLiteWaitForRouteAssignEvent;", "<init>", "()V", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnRouteAssigned extends DSPLiteWaitForRouteAssignEvent {
        public static final int $stable = 0;
        public static final OnRouteAssigned INSTANCE = new OnRouteAssigned();

        private OnRouteAssigned() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DSPLiteWaitForRouteAssignInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/routeassignment/presentation/dsplite/DSPLiteWaitForRouteAssignEvent$OnTimeOut;", "Lcom/amazon/rabbit/routeassignment/presentation/dsplite/DSPLiteWaitForRouteAssignEvent;", "<init>", "()V", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnTimeOut extends DSPLiteWaitForRouteAssignEvent {
        public static final int $stable = 0;
        public static final OnTimeOut INSTANCE = new OnTimeOut();

        private OnTimeOut() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DSPLiteWaitForRouteAssignInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/routeassignment/presentation/dsplite/DSPLiteWaitForRouteAssignEvent$StartPeriodicItineraryRequests;", "Lcom/amazon/rabbit/routeassignment/presentation/dsplite/DSPLiteWaitForRouteAssignEvent;", "<init>", "()V", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class StartPeriodicItineraryRequests extends DSPLiteWaitForRouteAssignEvent {
        public static final int $stable = 0;
        public static final StartPeriodicItineraryRequests INSTANCE = new StartPeriodicItineraryRequests();

        private StartPeriodicItineraryRequests() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DSPLiteWaitForRouteAssignInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/routeassignment/presentation/dsplite/DSPLiteWaitForRouteAssignEvent$StopPeriodicItineraryRequests;", "Lcom/amazon/rabbit/routeassignment/presentation/dsplite/DSPLiteWaitForRouteAssignEvent;", "<init>", "()V", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class StopPeriodicItineraryRequests extends DSPLiteWaitForRouteAssignEvent {
        public static final int $stable = 0;
        public static final StopPeriodicItineraryRequests INSTANCE = new StopPeriodicItineraryRequests();

        private StopPeriodicItineraryRequests() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DSPLiteWaitForRouteAssignInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/routeassignment/presentation/dsplite/DSPLiteWaitForRouteAssignEvent$ValidateItineraryUpdate;", "Lcom/amazon/rabbit/routeassignment/presentation/dsplite/DSPLiteWaitForRouteAssignEvent;", "<init>", "()V", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ValidateItineraryUpdate extends DSPLiteWaitForRouteAssignEvent {
        public static final int $stable = 0;
        public static final ValidateItineraryUpdate INSTANCE = new ValidateItineraryUpdate();

        private ValidateItineraryUpdate() {
            super(null);
        }
    }

    private DSPLiteWaitForRouteAssignEvent() {
    }

    public /* synthetic */ DSPLiteWaitForRouteAssignEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
