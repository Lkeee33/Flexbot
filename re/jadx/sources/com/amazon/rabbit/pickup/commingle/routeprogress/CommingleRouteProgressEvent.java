package com.amazon.rabbit.pickup.commingle.routeprogress;

import com.amazon.rabbit.business.metrics.PickupPreReqMetricsDelegateImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RouteProgressInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/pickup/commingle/routeprogress/CommingleRouteProgressEvent;", "", "<init>", "()V", PickupPreReqMetricsDelegateImpl.FINISH, "Init", "OnContinueClicked", "OnViewItineraryButtonClicked", "Lcom/amazon/rabbit/pickup/commingle/routeprogress/CommingleRouteProgressEvent$Finish;", "Lcom/amazon/rabbit/pickup/commingle/routeprogress/CommingleRouteProgressEvent$Init;", "Lcom/amazon/rabbit/pickup/commingle/routeprogress/CommingleRouteProgressEvent$OnContinueClicked;", "Lcom/amazon/rabbit/pickup/commingle/routeprogress/CommingleRouteProgressEvent$OnViewItineraryButtonClicked;", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CommingleRouteProgressEvent {

    /* JADX INFO: compiled from: RouteProgressInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/commingle/routeprogress/CommingleRouteProgressEvent$Finish;", "Lcom/amazon/rabbit/pickup/commingle/routeprogress/CommingleRouteProgressEvent;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Finish extends CommingleRouteProgressEvent {
        public static final Finish INSTANCE = new Finish();

        private Finish() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RouteProgressInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/commingle/routeprogress/CommingleRouteProgressEvent$Init;", "Lcom/amazon/rabbit/pickup/commingle/routeprogress/CommingleRouteProgressEvent;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Init extends CommingleRouteProgressEvent {
        public static final Init INSTANCE = new Init();

        private Init() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RouteProgressInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/commingle/routeprogress/CommingleRouteProgressEvent$OnContinueClicked;", "Lcom/amazon/rabbit/pickup/commingle/routeprogress/CommingleRouteProgressEvent;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnContinueClicked extends CommingleRouteProgressEvent {
        public static final OnContinueClicked INSTANCE = new OnContinueClicked();

        private OnContinueClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RouteProgressInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/commingle/routeprogress/CommingleRouteProgressEvent$OnViewItineraryButtonClicked;", "Lcom/amazon/rabbit/pickup/commingle/routeprogress/CommingleRouteProgressEvent;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnViewItineraryButtonClicked extends CommingleRouteProgressEvent {
        public static final OnViewItineraryButtonClicked INSTANCE = new OnViewItineraryButtonClicked();

        private OnViewItineraryButtonClicked() {
            super(null);
        }
    }

    private CommingleRouteProgressEvent() {
    }

    public /* synthetic */ CommingleRouteProgressEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
