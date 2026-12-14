package com.amazon.rabbit.pickup.dasegrocery.waitforwork;

import com.amazon.rabbit.business.metrics.PickupPreReqMetricsDelegateImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: WaitForWorkInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/pickup/dasegrocery/waitforwork/WaitForWorkEvent;", "", "<init>", "()V", PickupPreReqMetricsDelegateImpl.FINISH, "Init", "ManualPickup", "EndWork", "Lcom/amazon/rabbit/pickup/dasegrocery/waitforwork/WaitForWorkEvent$EndWork;", "Lcom/amazon/rabbit/pickup/dasegrocery/waitforwork/WaitForWorkEvent$Finish;", "Lcom/amazon/rabbit/pickup/dasegrocery/waitforwork/WaitForWorkEvent$Init;", "Lcom/amazon/rabbit/pickup/dasegrocery/waitforwork/WaitForWorkEvent$ManualPickup;", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class WaitForWorkEvent {

    /* JADX INFO: compiled from: WaitForWorkInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/dasegrocery/waitforwork/WaitForWorkEvent$EndWork;", "Lcom/amazon/rabbit/pickup/dasegrocery/waitforwork/WaitForWorkEvent;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class EndWork extends WaitForWorkEvent {
        public static final EndWork INSTANCE = new EndWork();

        private EndWork() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: WaitForWorkInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/dasegrocery/waitforwork/WaitForWorkEvent$Finish;", "Lcom/amazon/rabbit/pickup/dasegrocery/waitforwork/WaitForWorkEvent;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Finish extends WaitForWorkEvent {
        public static final Finish INSTANCE = new Finish();

        private Finish() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: WaitForWorkInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/dasegrocery/waitforwork/WaitForWorkEvent$Init;", "Lcom/amazon/rabbit/pickup/dasegrocery/waitforwork/WaitForWorkEvent;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Init extends WaitForWorkEvent {
        public static final Init INSTANCE = new Init();

        private Init() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: WaitForWorkInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/dasegrocery/waitforwork/WaitForWorkEvent$ManualPickup;", "Lcom/amazon/rabbit/pickup/dasegrocery/waitforwork/WaitForWorkEvent;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ManualPickup extends WaitForWorkEvent {
        public static final ManualPickup INSTANCE = new ManualPickup();

        private ManualPickup() {
            super(null);
        }
    }

    private WaitForWorkEvent() {
    }

    public /* synthetic */ WaitForWorkEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
