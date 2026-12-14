package com.amazon.rabbit.routeassignment.presentation.dsplite.contactdsp;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DSPLiteContactDSPInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/routeassignment/presentation/dsplite/contactdsp/DSPLiteContactDSPEvent;", "", "<init>", "()V", "Initiate", "OnManualPickup", "ValidateItineraryUpdate", "OnRouteAssigned", "Lcom/amazon/rabbit/routeassignment/presentation/dsplite/contactdsp/DSPLiteContactDSPEvent$Initiate;", "Lcom/amazon/rabbit/routeassignment/presentation/dsplite/contactdsp/DSPLiteContactDSPEvent$OnManualPickup;", "Lcom/amazon/rabbit/routeassignment/presentation/dsplite/contactdsp/DSPLiteContactDSPEvent$OnRouteAssigned;", "Lcom/amazon/rabbit/routeassignment/presentation/dsplite/contactdsp/DSPLiteContactDSPEvent$ValidateItineraryUpdate;", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DSPLiteContactDSPEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: DSPLiteContactDSPInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/routeassignment/presentation/dsplite/contactdsp/DSPLiteContactDSPEvent$Initiate;", "Lcom/amazon/rabbit/routeassignment/presentation/dsplite/contactdsp/DSPLiteContactDSPEvent;", "<init>", "()V", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Initiate extends DSPLiteContactDSPEvent {
        public static final int $stable = 0;
        public static final Initiate INSTANCE = new Initiate();

        private Initiate() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DSPLiteContactDSPInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/routeassignment/presentation/dsplite/contactdsp/DSPLiteContactDSPEvent$OnManualPickup;", "Lcom/amazon/rabbit/routeassignment/presentation/dsplite/contactdsp/DSPLiteContactDSPEvent;", "<init>", "()V", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnManualPickup extends DSPLiteContactDSPEvent {
        public static final int $stable = 0;
        public static final OnManualPickup INSTANCE = new OnManualPickup();

        private OnManualPickup() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DSPLiteContactDSPInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/routeassignment/presentation/dsplite/contactdsp/DSPLiteContactDSPEvent$OnRouteAssigned;", "Lcom/amazon/rabbit/routeassignment/presentation/dsplite/contactdsp/DSPLiteContactDSPEvent;", "<init>", "()V", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnRouteAssigned extends DSPLiteContactDSPEvent {
        public static final int $stable = 0;
        public static final OnRouteAssigned INSTANCE = new OnRouteAssigned();

        private OnRouteAssigned() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DSPLiteContactDSPInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/routeassignment/presentation/dsplite/contactdsp/DSPLiteContactDSPEvent$ValidateItineraryUpdate;", "Lcom/amazon/rabbit/routeassignment/presentation/dsplite/contactdsp/DSPLiteContactDSPEvent;", "<init>", "()V", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ValidateItineraryUpdate extends DSPLiteContactDSPEvent {
        public static final int $stable = 0;
        public static final ValidateItineraryUpdate INSTANCE = new ValidateItineraryUpdate();

        private ValidateItineraryUpdate() {
            super(null);
        }
    }

    private DSPLiteContactDSPEvent() {
    }

    public /* synthetic */ DSPLiteContactDSPEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
