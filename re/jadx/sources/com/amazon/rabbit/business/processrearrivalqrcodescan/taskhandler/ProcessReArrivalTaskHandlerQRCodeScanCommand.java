package com.amazon.rabbit.business.processrearrivalqrcodescan.taskhandler;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ProcessReArrivalQRCodeScanTaskHandlerInteractor.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/business/processrearrivalqrcodescan/taskhandler/ProcessReArrivalTaskHandlerQRCodeScanCommand;", "", "<init>", "()V", "RedirectToIncorrectArrivalScreen", "RedirectToReArrivalScreen", "DetachCurrentAttachedChildRouter", "Lcom/amazon/rabbit/business/processrearrivalqrcodescan/taskhandler/ProcessReArrivalTaskHandlerQRCodeScanCommand$DetachCurrentAttachedChildRouter;", "Lcom/amazon/rabbit/business/processrearrivalqrcodescan/taskhandler/ProcessReArrivalTaskHandlerQRCodeScanCommand$RedirectToIncorrectArrivalScreen;", "Lcom/amazon/rabbit/business/processrearrivalqrcodescan/taskhandler/ProcessReArrivalTaskHandlerQRCodeScanCommand$RedirectToReArrivalScreen;", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ProcessReArrivalTaskHandlerQRCodeScanCommand {

    /* JADX INFO: compiled from: ProcessReArrivalQRCodeScanTaskHandlerInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/processrearrivalqrcodescan/taskhandler/ProcessReArrivalTaskHandlerQRCodeScanCommand$DetachCurrentAttachedChildRouter;", "Lcom/amazon/rabbit/business/processrearrivalqrcodescan/taskhandler/ProcessReArrivalTaskHandlerQRCodeScanCommand;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DetachCurrentAttachedChildRouter extends ProcessReArrivalTaskHandlerQRCodeScanCommand {
        public static final DetachCurrentAttachedChildRouter INSTANCE = new DetachCurrentAttachedChildRouter();

        private DetachCurrentAttachedChildRouter() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ProcessReArrivalQRCodeScanTaskHandlerInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/processrearrivalqrcodescan/taskhandler/ProcessReArrivalTaskHandlerQRCodeScanCommand$RedirectToIncorrectArrivalScreen;", "Lcom/amazon/rabbit/business/processrearrivalqrcodescan/taskhandler/ProcessReArrivalTaskHandlerQRCodeScanCommand;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RedirectToIncorrectArrivalScreen extends ProcessReArrivalTaskHandlerQRCodeScanCommand {
        public static final RedirectToIncorrectArrivalScreen INSTANCE = new RedirectToIncorrectArrivalScreen();

        private RedirectToIncorrectArrivalScreen() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ProcessReArrivalQRCodeScanTaskHandlerInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/processrearrivalqrcodescan/taskhandler/ProcessReArrivalTaskHandlerQRCodeScanCommand$RedirectToReArrivalScreen;", "Lcom/amazon/rabbit/business/processrearrivalqrcodescan/taskhandler/ProcessReArrivalTaskHandlerQRCodeScanCommand;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RedirectToReArrivalScreen extends ProcessReArrivalTaskHandlerQRCodeScanCommand {
        public static final RedirectToReArrivalScreen INSTANCE = new RedirectToReArrivalScreen();

        private RedirectToReArrivalScreen() {
            super(null);
        }
    }

    private ProcessReArrivalTaskHandlerQRCodeScanCommand() {
    }

    public /* synthetic */ ProcessReArrivalTaskHandlerQRCodeScanCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
