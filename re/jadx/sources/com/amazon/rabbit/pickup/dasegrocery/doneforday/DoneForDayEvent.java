package com.amazon.rabbit.pickup.dasegrocery.doneforday;

import com.amazon.rabbit.android.presentation.core.BaseHelpOptions;
import com.amazon.rabbit.business.metrics.PickupPreReqMetricsDelegateImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DoneForDayInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/pickup/dasegrocery/doneforday/DoneForDayEvent;", "", "<init>", "()V", PickupPreReqMetricsDelegateImpl.FINISH, "Init", "EndWork", BaseHelpOptions.RETURN_TO_STATION_OPTION_TAG, "Lcom/amazon/rabbit/pickup/dasegrocery/doneforday/DoneForDayEvent$EndWork;", "Lcom/amazon/rabbit/pickup/dasegrocery/doneforday/DoneForDayEvent$Finish;", "Lcom/amazon/rabbit/pickup/dasegrocery/doneforday/DoneForDayEvent$Init;", "Lcom/amazon/rabbit/pickup/dasegrocery/doneforday/DoneForDayEvent$ReturnToStation;", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DoneForDayEvent {

    /* JADX INFO: compiled from: DoneForDayInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/dasegrocery/doneforday/DoneForDayEvent$EndWork;", "Lcom/amazon/rabbit/pickup/dasegrocery/doneforday/DoneForDayEvent;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class EndWork extends DoneForDayEvent {
        public static final EndWork INSTANCE = new EndWork();

        private EndWork() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DoneForDayInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/dasegrocery/doneforday/DoneForDayEvent$Finish;", "Lcom/amazon/rabbit/pickup/dasegrocery/doneforday/DoneForDayEvent;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Finish extends DoneForDayEvent {
        public static final Finish INSTANCE = new Finish();

        private Finish() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DoneForDayInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/dasegrocery/doneforday/DoneForDayEvent$Init;", "Lcom/amazon/rabbit/pickup/dasegrocery/doneforday/DoneForDayEvent;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Init extends DoneForDayEvent {
        public static final Init INSTANCE = new Init();

        private Init() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DoneForDayInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/dasegrocery/doneforday/DoneForDayEvent$ReturnToStation;", "Lcom/amazon/rabbit/pickup/dasegrocery/doneforday/DoneForDayEvent;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ReturnToStation extends DoneForDayEvent {
        public static final ReturnToStation INSTANCE = new ReturnToStation();

        private ReturnToStation() {
            super(null);
        }
    }

    private DoneForDayEvent() {
    }

    public /* synthetic */ DoneForDayEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
