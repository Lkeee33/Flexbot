package com.amazon.rabbit.business.processrearrivalqrcodescan.taskhandler;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ProcessReArrivalQRCodeScanTaskHandlerInteractor.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/business/processrearrivalqrcodescan/taskhandler/ProcessReArrivalTaskHandlerQRCodeScanEvent;", "", "<init>", "()V", "RedirectToIncorrectArrivalScreen", "RedirectToReArrivalScreen", "Lcom/amazon/rabbit/business/processrearrivalqrcodescan/taskhandler/ProcessReArrivalTaskHandlerQRCodeScanEvent$RedirectToIncorrectArrivalScreen;", "Lcom/amazon/rabbit/business/processrearrivalqrcodescan/taskhandler/ProcessReArrivalTaskHandlerQRCodeScanEvent$RedirectToReArrivalScreen;", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ProcessReArrivalTaskHandlerQRCodeScanEvent {

    /* JADX INFO: compiled from: ProcessReArrivalQRCodeScanTaskHandlerInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/processrearrivalqrcodescan/taskhandler/ProcessReArrivalTaskHandlerQRCodeScanEvent$RedirectToIncorrectArrivalScreen;", "Lcom/amazon/rabbit/business/processrearrivalqrcodescan/taskhandler/ProcessReArrivalTaskHandlerQRCodeScanEvent;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RedirectToIncorrectArrivalScreen extends ProcessReArrivalTaskHandlerQRCodeScanEvent {
        public static final RedirectToIncorrectArrivalScreen INSTANCE = new RedirectToIncorrectArrivalScreen();

        private RedirectToIncorrectArrivalScreen() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ProcessReArrivalQRCodeScanTaskHandlerInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/processrearrivalqrcodescan/taskhandler/ProcessReArrivalTaskHandlerQRCodeScanEvent$RedirectToReArrivalScreen;", "Lcom/amazon/rabbit/business/processrearrivalqrcodescan/taskhandler/ProcessReArrivalTaskHandlerQRCodeScanEvent;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RedirectToReArrivalScreen extends ProcessReArrivalTaskHandlerQRCodeScanEvent {
        public static final RedirectToReArrivalScreen INSTANCE = new RedirectToReArrivalScreen();

        private RedirectToReArrivalScreen() {
            super(null);
        }
    }

    private ProcessReArrivalTaskHandlerQRCodeScanEvent() {
    }

    public /* synthetic */ ProcessReArrivalTaskHandlerQRCodeScanEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
