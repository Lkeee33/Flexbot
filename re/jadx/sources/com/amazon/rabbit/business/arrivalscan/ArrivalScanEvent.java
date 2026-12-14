package com.amazon.rabbit.business.arrivalscan;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ArrivalScanIncorrectLocationInteractor.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/business/arrivalscan/ArrivalScanEvent;", "", "<init>", "()V", "Initiate", "RetryScan", "Lcom/amazon/rabbit/business/arrivalscan/ArrivalScanEvent$Initiate;", "Lcom/amazon/rabbit/business/arrivalscan/ArrivalScanEvent$RetryScan;", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ArrivalScanEvent {

    /* JADX INFO: compiled from: ArrivalScanIncorrectLocationInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/arrivalscan/ArrivalScanEvent$Initiate;", "Lcom/amazon/rabbit/business/arrivalscan/ArrivalScanEvent;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Initiate extends ArrivalScanEvent {
        public static final Initiate INSTANCE = new Initiate();

        private Initiate() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ArrivalScanIncorrectLocationInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/arrivalscan/ArrivalScanEvent$RetryScan;", "Lcom/amazon/rabbit/business/arrivalscan/ArrivalScanEvent;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RetryScan extends ArrivalScanEvent {
        public static final RetryScan INSTANCE = new RetryScan();

        private RetryScan() {
            super(null);
        }
    }

    private ArrivalScanEvent() {
    }

    public /* synthetic */ ArrivalScanEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
