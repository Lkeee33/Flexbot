package com.amazon.rabbit.business.nfcscan.nfclatecheckin;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: NFCLateCheckinInteractor.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/nfclatecheckin/NFCLateCheckinEvent;", "", "<init>", "()V", "Initiate", "HelpMenuRequested", "CloseRequested", "Lcom/amazon/rabbit/business/nfcscan/nfclatecheckin/NFCLateCheckinEvent$CloseRequested;", "Lcom/amazon/rabbit/business/nfcscan/nfclatecheckin/NFCLateCheckinEvent$HelpMenuRequested;", "Lcom/amazon/rabbit/business/nfcscan/nfclatecheckin/NFCLateCheckinEvent$Initiate;", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class NFCLateCheckinEvent {

    /* JADX INFO: compiled from: NFCLateCheckinInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/nfclatecheckin/NFCLateCheckinEvent$CloseRequested;", "Lcom/amazon/rabbit/business/nfcscan/nfclatecheckin/NFCLateCheckinEvent;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CloseRequested extends NFCLateCheckinEvent {
        public static final CloseRequested INSTANCE = new CloseRequested();

        private CloseRequested() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: NFCLateCheckinInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/nfclatecheckin/NFCLateCheckinEvent$HelpMenuRequested;", "Lcom/amazon/rabbit/business/nfcscan/nfclatecheckin/NFCLateCheckinEvent;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class HelpMenuRequested extends NFCLateCheckinEvent {
        public static final HelpMenuRequested INSTANCE = new HelpMenuRequested();

        private HelpMenuRequested() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: NFCLateCheckinInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/nfclatecheckin/NFCLateCheckinEvent$Initiate;", "Lcom/amazon/rabbit/business/nfcscan/nfclatecheckin/NFCLateCheckinEvent;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Initiate extends NFCLateCheckinEvent {
        public static final Initiate INSTANCE = new Initiate();

        private Initiate() {
            super(null);
        }
    }

    private NFCLateCheckinEvent() {
    }

    public /* synthetic */ NFCLateCheckinEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
