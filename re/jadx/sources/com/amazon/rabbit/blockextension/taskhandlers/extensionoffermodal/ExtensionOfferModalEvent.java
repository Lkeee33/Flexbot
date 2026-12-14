package com.amazon.rabbit.blockextension.taskhandlers.extensionoffermodal;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ExtensionOfferModalInteractor.kt */
/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/blockextension/taskhandlers/extensionoffermodal/ExtensionOfferModalEvent;", "", "<init>", "()V", "ViewLoaded", "ContinueClick", "GoBackClick", "StartPeriodicTimeoutCheck", "StopPeriodicTimeoutCheck", "OnTimeOut", "Lcom/amazon/rabbit/blockextension/taskhandlers/extensionoffermodal/ExtensionOfferModalEvent$ContinueClick;", "Lcom/amazon/rabbit/blockextension/taskhandlers/extensionoffermodal/ExtensionOfferModalEvent$GoBackClick;", "Lcom/amazon/rabbit/blockextension/taskhandlers/extensionoffermodal/ExtensionOfferModalEvent$OnTimeOut;", "Lcom/amazon/rabbit/blockextension/taskhandlers/extensionoffermodal/ExtensionOfferModalEvent$StartPeriodicTimeoutCheck;", "Lcom/amazon/rabbit/blockextension/taskhandlers/extensionoffermodal/ExtensionOfferModalEvent$StopPeriodicTimeoutCheck;", "Lcom/amazon/rabbit/blockextension/taskhandlers/extensionoffermodal/ExtensionOfferModalEvent$ViewLoaded;", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ExtensionOfferModalEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: ExtensionOfferModalInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/blockextension/taskhandlers/extensionoffermodal/ExtensionOfferModalEvent$ContinueClick;", "Lcom/amazon/rabbit/blockextension/taskhandlers/extensionoffermodal/ExtensionOfferModalEvent;", "<init>", "()V", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ContinueClick extends ExtensionOfferModalEvent {
        public static final int $stable = 0;
        public static final ContinueClick INSTANCE = new ContinueClick();

        private ContinueClick() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ExtensionOfferModalInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/blockextension/taskhandlers/extensionoffermodal/ExtensionOfferModalEvent$GoBackClick;", "Lcom/amazon/rabbit/blockextension/taskhandlers/extensionoffermodal/ExtensionOfferModalEvent;", "<init>", "()V", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class GoBackClick extends ExtensionOfferModalEvent {
        public static final int $stable = 0;
        public static final GoBackClick INSTANCE = new GoBackClick();

        private GoBackClick() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ExtensionOfferModalInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/blockextension/taskhandlers/extensionoffermodal/ExtensionOfferModalEvent$OnTimeOut;", "Lcom/amazon/rabbit/blockextension/taskhandlers/extensionoffermodal/ExtensionOfferModalEvent;", "<init>", "()V", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnTimeOut extends ExtensionOfferModalEvent {
        public static final int $stable = 0;
        public static final OnTimeOut INSTANCE = new OnTimeOut();

        private OnTimeOut() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ExtensionOfferModalInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/blockextension/taskhandlers/extensionoffermodal/ExtensionOfferModalEvent$StartPeriodicTimeoutCheck;", "Lcom/amazon/rabbit/blockextension/taskhandlers/extensionoffermodal/ExtensionOfferModalEvent;", "<init>", "()V", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class StartPeriodicTimeoutCheck extends ExtensionOfferModalEvent {
        public static final int $stable = 0;
        public static final StartPeriodicTimeoutCheck INSTANCE = new StartPeriodicTimeoutCheck();

        private StartPeriodicTimeoutCheck() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ExtensionOfferModalInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/blockextension/taskhandlers/extensionoffermodal/ExtensionOfferModalEvent$StopPeriodicTimeoutCheck;", "Lcom/amazon/rabbit/blockextension/taskhandlers/extensionoffermodal/ExtensionOfferModalEvent;", "<init>", "()V", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class StopPeriodicTimeoutCheck extends ExtensionOfferModalEvent {
        public static final int $stable = 0;
        public static final StopPeriodicTimeoutCheck INSTANCE = new StopPeriodicTimeoutCheck();

        private StopPeriodicTimeoutCheck() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ExtensionOfferModalInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/blockextension/taskhandlers/extensionoffermodal/ExtensionOfferModalEvent$ViewLoaded;", "Lcom/amazon/rabbit/blockextension/taskhandlers/extensionoffermodal/ExtensionOfferModalEvent;", "<init>", "()V", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ViewLoaded extends ExtensionOfferModalEvent {
        public static final int $stable = 0;
        public static final ViewLoaded INSTANCE = new ViewLoaded();

        private ViewLoaded() {
            super(null);
        }
    }

    private ExtensionOfferModalEvent() {
    }

    public /* synthetic */ ExtensionOfferModalEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
