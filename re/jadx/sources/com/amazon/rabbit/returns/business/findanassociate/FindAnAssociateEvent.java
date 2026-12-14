package com.amazon.rabbit.returns.business.findanassociate;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FindAnAssociateInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/returns/business/findanassociate/FindAnAssociateEvent;", "", "<init>", "()V", "Continue", "Init", "ValidateItineraryUpdate", "Lcom/amazon/rabbit/returns/business/findanassociate/FindAnAssociateEvent$Continue;", "Lcom/amazon/rabbit/returns/business/findanassociate/FindAnAssociateEvent$Init;", "Lcom/amazon/rabbit/returns/business/findanassociate/FindAnAssociateEvent$ValidateItineraryUpdate;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class FindAnAssociateEvent {

    /* JADX INFO: compiled from: FindAnAssociateInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/returns/business/findanassociate/FindAnAssociateEvent$Continue;", "Lcom/amazon/rabbit/returns/business/findanassociate/FindAnAssociateEvent;", "<init>", "()V", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Continue extends FindAnAssociateEvent {
        public static final Continue INSTANCE = new Continue();

        private Continue() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: FindAnAssociateInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/returns/business/findanassociate/FindAnAssociateEvent$Init;", "Lcom/amazon/rabbit/returns/business/findanassociate/FindAnAssociateEvent;", "<init>", "()V", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Init extends FindAnAssociateEvent {
        public static final Init INSTANCE = new Init();

        private Init() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: FindAnAssociateInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/returns/business/findanassociate/FindAnAssociateEvent$ValidateItineraryUpdate;", "Lcom/amazon/rabbit/returns/business/findanassociate/FindAnAssociateEvent;", "<init>", "()V", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ValidateItineraryUpdate extends FindAnAssociateEvent {
        public static final ValidateItineraryUpdate INSTANCE = new ValidateItineraryUpdate();

        private ValidateItineraryUpdate() {
            super(null);
        }
    }

    private FindAnAssociateEvent() {
    }

    public /* synthetic */ FindAnAssociateEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
