package com.amazon.rabbit.pickup.declineroutemodal;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DeclineRouteModalTaskHandlerInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/pickup/declineroutemodal/DeclineRouteModalEvent;", "", "<init>", "()V", "ViewLoaded", "ContinueClick", "GoBackClick", "Lcom/amazon/rabbit/pickup/declineroutemodal/DeclineRouteModalEvent$ContinueClick;", "Lcom/amazon/rabbit/pickup/declineroutemodal/DeclineRouteModalEvent$GoBackClick;", "Lcom/amazon/rabbit/pickup/declineroutemodal/DeclineRouteModalEvent$ViewLoaded;", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DeclineRouteModalEvent {

    /* JADX INFO: compiled from: DeclineRouteModalTaskHandlerInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/declineroutemodal/DeclineRouteModalEvent$ContinueClick;", "Lcom/amazon/rabbit/pickup/declineroutemodal/DeclineRouteModalEvent;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ContinueClick extends DeclineRouteModalEvent {
        public static final ContinueClick INSTANCE = new ContinueClick();

        private ContinueClick() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DeclineRouteModalTaskHandlerInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/declineroutemodal/DeclineRouteModalEvent$GoBackClick;", "Lcom/amazon/rabbit/pickup/declineroutemodal/DeclineRouteModalEvent;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class GoBackClick extends DeclineRouteModalEvent {
        public static final GoBackClick INSTANCE = new GoBackClick();

        private GoBackClick() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DeclineRouteModalTaskHandlerInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/declineroutemodal/DeclineRouteModalEvent$ViewLoaded;", "Lcom/amazon/rabbit/pickup/declineroutemodal/DeclineRouteModalEvent;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ViewLoaded extends DeclineRouteModalEvent {
        public static final ViewLoaded INSTANCE = new ViewLoaded();

        private ViewLoaded() {
            super(null);
        }
    }

    private DeclineRouteModalEvent() {
    }

    public /* synthetic */ DeclineRouteModalEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
