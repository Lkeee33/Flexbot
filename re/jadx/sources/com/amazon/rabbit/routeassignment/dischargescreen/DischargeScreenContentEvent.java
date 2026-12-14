package com.amazon.rabbit.routeassignment.dischargescreen;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DischargeScreenContentInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/routeassignment/dischargescreen/DischargeScreenContentEvent;", "", "<init>", "()V", "ContactSupportClicked", "ContinueClicked", "Initialize", "Lcom/amazon/rabbit/routeassignment/dischargescreen/DischargeScreenContentEvent$ContactSupportClicked;", "Lcom/amazon/rabbit/routeassignment/dischargescreen/DischargeScreenContentEvent$ContinueClicked;", "Lcom/amazon/rabbit/routeassignment/dischargescreen/DischargeScreenContentEvent$Initialize;", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DischargeScreenContentEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: DischargeScreenContentInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/routeassignment/dischargescreen/DischargeScreenContentEvent$ContactSupportClicked;", "Lcom/amazon/rabbit/routeassignment/dischargescreen/DischargeScreenContentEvent;", "<init>", "()V", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ContactSupportClicked extends DischargeScreenContentEvent {
        public static final int $stable = 0;
        public static final ContactSupportClicked INSTANCE = new ContactSupportClicked();

        private ContactSupportClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DischargeScreenContentInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/routeassignment/dischargescreen/DischargeScreenContentEvent$ContinueClicked;", "Lcom/amazon/rabbit/routeassignment/dischargescreen/DischargeScreenContentEvent;", "<init>", "()V", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ContinueClicked extends DischargeScreenContentEvent {
        public static final int $stable = 0;
        public static final ContinueClicked INSTANCE = new ContinueClicked();

        private ContinueClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DischargeScreenContentInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/routeassignment/dischargescreen/DischargeScreenContentEvent$Initialize;", "Lcom/amazon/rabbit/routeassignment/dischargescreen/DischargeScreenContentEvent;", "<init>", "()V", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Initialize extends DischargeScreenContentEvent {
        public static final int $stable = 0;
        public static final Initialize INSTANCE = new Initialize();

        private Initialize() {
            super(null);
        }
    }

    private DischargeScreenContentEvent() {
    }

    public /* synthetic */ DischargeScreenContentEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
