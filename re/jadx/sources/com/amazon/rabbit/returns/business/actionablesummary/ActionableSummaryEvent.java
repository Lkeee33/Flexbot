package com.amazon.rabbit.returns.business.actionablesummary;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ActionableSummaryInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/returns/business/actionablesummary/ActionableSummaryEvent;", "", "<init>", "()V", "ReturnToStationClicked", "AddPackageClicked", "Lcom/amazon/rabbit/returns/business/actionablesummary/ActionableSummaryEvent$AddPackageClicked;", "Lcom/amazon/rabbit/returns/business/actionablesummary/ActionableSummaryEvent$ReturnToStationClicked;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ActionableSummaryEvent {

    /* JADX INFO: compiled from: ActionableSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/returns/business/actionablesummary/ActionableSummaryEvent$AddPackageClicked;", "Lcom/amazon/rabbit/returns/business/actionablesummary/ActionableSummaryEvent;", "<init>", "()V", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AddPackageClicked extends ActionableSummaryEvent {
        public static final AddPackageClicked INSTANCE = new AddPackageClicked();

        private AddPackageClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ActionableSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/returns/business/actionablesummary/ActionableSummaryEvent$ReturnToStationClicked;", "Lcom/amazon/rabbit/returns/business/actionablesummary/ActionableSummaryEvent;", "<init>", "()V", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ReturnToStationClicked extends ActionableSummaryEvent {
        public static final ReturnToStationClicked INSTANCE = new ReturnToStationClicked();

        private ReturnToStationClicked() {
            super(null);
        }
    }

    private ActionableSummaryEvent() {
    }

    public /* synthetic */ ActionableSummaryEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
