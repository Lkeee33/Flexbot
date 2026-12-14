package com.amazon.rabbit.blockextension.taskhandlers.extensionoffermodal;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ExtensionOfferModalInteractor.kt */
/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/blockextension/taskhandlers/extensionoffermodal/ExtensionOfferModalCommand;", "", "<init>", "()V", "Continue", "GoBack", "OnTimeOut", "Lcom/amazon/rabbit/blockextension/taskhandlers/extensionoffermodal/ExtensionOfferModalCommand$Continue;", "Lcom/amazon/rabbit/blockextension/taskhandlers/extensionoffermodal/ExtensionOfferModalCommand$GoBack;", "Lcom/amazon/rabbit/blockextension/taskhandlers/extensionoffermodal/ExtensionOfferModalCommand$OnTimeOut;", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ExtensionOfferModalCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: ExtensionOfferModalInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/blockextension/taskhandlers/extensionoffermodal/ExtensionOfferModalCommand$Continue;", "Lcom/amazon/rabbit/blockextension/taskhandlers/extensionoffermodal/ExtensionOfferModalCommand;", "<init>", "()V", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Continue extends ExtensionOfferModalCommand {
        public static final int $stable = 0;
        public static final Continue INSTANCE = new Continue();

        private Continue() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ExtensionOfferModalInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/blockextension/taskhandlers/extensionoffermodal/ExtensionOfferModalCommand$GoBack;", "Lcom/amazon/rabbit/blockextension/taskhandlers/extensionoffermodal/ExtensionOfferModalCommand;", "<init>", "()V", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class GoBack extends ExtensionOfferModalCommand {
        public static final int $stable = 0;
        public static final GoBack INSTANCE = new GoBack();

        private GoBack() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ExtensionOfferModalInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/blockextension/taskhandlers/extensionoffermodal/ExtensionOfferModalCommand$OnTimeOut;", "Lcom/amazon/rabbit/blockextension/taskhandlers/extensionoffermodal/ExtensionOfferModalCommand;", "<init>", "()V", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnTimeOut extends ExtensionOfferModalCommand {
        public static final int $stable = 0;
        public static final OnTimeOut INSTANCE = new OnTimeOut();

        private OnTimeOut() {
            super(null);
        }
    }

    private ExtensionOfferModalCommand() {
    }

    public /* synthetic */ ExtensionOfferModalCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
