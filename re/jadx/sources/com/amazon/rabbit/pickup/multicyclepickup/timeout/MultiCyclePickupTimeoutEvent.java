package com.amazon.rabbit.pickup.multicyclepickup.timeout;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: MultiCyclePickupTimeoutInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/pickup/multicyclepickup/timeout/MultiCyclePickupTimeoutEvent;", "", "<init>", "()V", "Init", "SearchForRoute", "EndWork", "Lcom/amazon/rabbit/pickup/multicyclepickup/timeout/MultiCyclePickupTimeoutEvent$EndWork;", "Lcom/amazon/rabbit/pickup/multicyclepickup/timeout/MultiCyclePickupTimeoutEvent$Init;", "Lcom/amazon/rabbit/pickup/multicyclepickup/timeout/MultiCyclePickupTimeoutEvent$SearchForRoute;", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class MultiCyclePickupTimeoutEvent {

    /* JADX INFO: compiled from: MultiCyclePickupTimeoutInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/multicyclepickup/timeout/MultiCyclePickupTimeoutEvent$EndWork;", "Lcom/amazon/rabbit/pickup/multicyclepickup/timeout/MultiCyclePickupTimeoutEvent;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class EndWork extends MultiCyclePickupTimeoutEvent {
        public static final EndWork INSTANCE = new EndWork();

        private EndWork() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MultiCyclePickupTimeoutInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/multicyclepickup/timeout/MultiCyclePickupTimeoutEvent$Init;", "Lcom/amazon/rabbit/pickup/multicyclepickup/timeout/MultiCyclePickupTimeoutEvent;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Init extends MultiCyclePickupTimeoutEvent {
        public static final Init INSTANCE = new Init();

        private Init() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MultiCyclePickupTimeoutInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/multicyclepickup/timeout/MultiCyclePickupTimeoutEvent$SearchForRoute;", "Lcom/amazon/rabbit/pickup/multicyclepickup/timeout/MultiCyclePickupTimeoutEvent;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SearchForRoute extends MultiCyclePickupTimeoutEvent {
        public static final SearchForRoute INSTANCE = new SearchForRoute();

        private SearchForRoute() {
            super(null);
        }
    }

    private MultiCyclePickupTimeoutEvent() {
    }

    public /* synthetic */ MultiCyclePickupTimeoutEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
