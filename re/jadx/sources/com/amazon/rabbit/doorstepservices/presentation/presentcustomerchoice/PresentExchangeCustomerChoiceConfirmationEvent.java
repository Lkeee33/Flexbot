package com.amazon.rabbit.doorstepservices.presentation.presentcustomerchoice;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PresentExchangeCustomerChoiceConfirmationInteractor.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/presentcustomerchoice/PresentExchangeCustomerChoiceConfirmationEvent;", "", "<init>", "()V", "Init", "CloseButtonClicked", "Lcom/amazon/rabbit/doorstepservices/presentation/presentcustomerchoice/PresentExchangeCustomerChoiceConfirmationEvent$CloseButtonClicked;", "Lcom/amazon/rabbit/doorstepservices/presentation/presentcustomerchoice/PresentExchangeCustomerChoiceConfirmationEvent$Init;", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PresentExchangeCustomerChoiceConfirmationEvent {

    /* JADX INFO: compiled from: PresentExchangeCustomerChoiceConfirmationInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/presentcustomerchoice/PresentExchangeCustomerChoiceConfirmationEvent$CloseButtonClicked;", "Lcom/amazon/rabbit/doorstepservices/presentation/presentcustomerchoice/PresentExchangeCustomerChoiceConfirmationEvent;", "<init>", "()V", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CloseButtonClicked extends PresentExchangeCustomerChoiceConfirmationEvent {
        public static final CloseButtonClicked INSTANCE = new CloseButtonClicked();

        private CloseButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PresentExchangeCustomerChoiceConfirmationInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/presentcustomerchoice/PresentExchangeCustomerChoiceConfirmationEvent$Init;", "Lcom/amazon/rabbit/doorstepservices/presentation/presentcustomerchoice/PresentExchangeCustomerChoiceConfirmationEvent;", "<init>", "()V", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Init extends PresentExchangeCustomerChoiceConfirmationEvent {
        public static final Init INSTANCE = new Init();

        private Init() {
            super(null);
        }
    }

    private PresentExchangeCustomerChoiceConfirmationEvent() {
    }

    public /* synthetic */ PresentExchangeCustomerChoiceConfirmationEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
