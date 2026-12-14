package com.amazon.rabbit.pickup.dasegrocery.endworkconfirmation;

import com.amazon.rabbit.business.metrics.PickupPreReqMetricsDelegateImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: EndWorkConfirmationInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/pickup/dasegrocery/endworkconfirmation/EndWorkConfirmationEvent;", "", "<init>", "()V", PickupPreReqMetricsDelegateImpl.FINISH, "Init", "OnContinue", "Lcom/amazon/rabbit/pickup/dasegrocery/endworkconfirmation/EndWorkConfirmationEvent$Finish;", "Lcom/amazon/rabbit/pickup/dasegrocery/endworkconfirmation/EndWorkConfirmationEvent$Init;", "Lcom/amazon/rabbit/pickup/dasegrocery/endworkconfirmation/EndWorkConfirmationEvent$OnContinue;", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class EndWorkConfirmationEvent {

    /* JADX INFO: compiled from: EndWorkConfirmationInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/dasegrocery/endworkconfirmation/EndWorkConfirmationEvent$Finish;", "Lcom/amazon/rabbit/pickup/dasegrocery/endworkconfirmation/EndWorkConfirmationEvent;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Finish extends EndWorkConfirmationEvent {
        public static final Finish INSTANCE = new Finish();

        private Finish() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: EndWorkConfirmationInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/dasegrocery/endworkconfirmation/EndWorkConfirmationEvent$Init;", "Lcom/amazon/rabbit/pickup/dasegrocery/endworkconfirmation/EndWorkConfirmationEvent;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Init extends EndWorkConfirmationEvent {
        public static final Init INSTANCE = new Init();

        private Init() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: EndWorkConfirmationInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/dasegrocery/endworkconfirmation/EndWorkConfirmationEvent$OnContinue;", "Lcom/amazon/rabbit/pickup/dasegrocery/endworkconfirmation/EndWorkConfirmationEvent;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnContinue extends EndWorkConfirmationEvent {
        public static final OnContinue INSTANCE = new OnContinue();

        private OnContinue() {
            super(null);
        }
    }

    private EndWorkConfirmationEvent() {
    }

    public /* synthetic */ EndWorkConfirmationEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
