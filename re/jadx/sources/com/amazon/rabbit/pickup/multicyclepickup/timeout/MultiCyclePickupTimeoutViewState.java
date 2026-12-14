package com.amazon.rabbit.pickup.multicyclepickup.timeout;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: MultiCyclePickupTimeoutInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/pickup/multicyclepickup/timeout/MultiCyclePickupTimeoutViewState;", "", "<init>", "()V", "Idle", "Initialize", "Lcom/amazon/rabbit/pickup/multicyclepickup/timeout/MultiCyclePickupTimeoutViewState$Idle;", "Lcom/amazon/rabbit/pickup/multicyclepickup/timeout/MultiCyclePickupTimeoutViewState$Initialize;", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class MultiCyclePickupTimeoutViewState {

    /* JADX INFO: compiled from: MultiCyclePickupTimeoutInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/multicyclepickup/timeout/MultiCyclePickupTimeoutViewState$Idle;", "Lcom/amazon/rabbit/pickup/multicyclepickup/timeout/MultiCyclePickupTimeoutViewState;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Idle extends MultiCyclePickupTimeoutViewState {
        public static final Idle INSTANCE = new Idle();

        private Idle() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MultiCyclePickupTimeoutInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/multicyclepickup/timeout/MultiCyclePickupTimeoutViewState$Initialize;", "Lcom/amazon/rabbit/pickup/multicyclepickup/timeout/MultiCyclePickupTimeoutViewState;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Initialize extends MultiCyclePickupTimeoutViewState {
        public static final Initialize INSTANCE = new Initialize();

        private Initialize() {
            super(null);
        }
    }

    private MultiCyclePickupTimeoutViewState() {
    }

    public /* synthetic */ MultiCyclePickupTimeoutViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
