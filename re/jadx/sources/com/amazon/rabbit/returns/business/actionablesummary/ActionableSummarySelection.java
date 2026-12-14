package com.amazon.rabbit.returns.business.actionablesummary;

import com.amazon.rabbit.android.presentation.core.BaseHelpOptions;
import com.amazon.rabbit.pickup.dasegrocery.metrics.DASEGroceryMetricsDelegate;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ActionableSummaryInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/returns/business/actionablesummary/ActionableSummarySelection;", "", "<init>", "()V", "stringValue", "", "getStringValue", "()Ljava/lang/String;", "AddPackage", BaseHelpOptions.RETURN_TO_STATION_OPTION_TAG, "ReportReturnIssue", "Lcom/amazon/rabbit/returns/business/actionablesummary/ActionableSummarySelection$AddPackage;", "Lcom/amazon/rabbit/returns/business/actionablesummary/ActionableSummarySelection$ReportReturnIssue;", "Lcom/amazon/rabbit/returns/business/actionablesummary/ActionableSummarySelection$ReturnToStation;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ActionableSummarySelection {

    /* JADX INFO: compiled from: ActionableSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/returns/business/actionablesummary/ActionableSummarySelection$AddPackage;", "Lcom/amazon/rabbit/returns/business/actionablesummary/ActionableSummarySelection;", "<init>", "()V", "stringValue", "", "getStringValue", "()Ljava/lang/String;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AddPackage extends ActionableSummarySelection {
        public static final AddPackage INSTANCE = new AddPackage();

        private AddPackage() {
            super(null);
        }

        @Override // com.amazon.rabbit.returns.business.actionablesummary.ActionableSummarySelection
        public String getStringValue() {
            return "ADD_RETURN_PACKAGE";
        }
    }

    /* JADX INFO: compiled from: ActionableSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/returns/business/actionablesummary/ActionableSummarySelection$ReportReturnIssue;", "Lcom/amazon/rabbit/returns/business/actionablesummary/ActionableSummarySelection;", "<init>", "()V", "stringValue", "", "getStringValue", "()Ljava/lang/String;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ReportReturnIssue extends ActionableSummarySelection {
        public static final ReportReturnIssue INSTANCE = new ReportReturnIssue();

        private ReportReturnIssue() {
            super(null);
        }

        @Override // com.amazon.rabbit.returns.business.actionablesummary.ActionableSummarySelection
        public String getStringValue() {
            return "REPORT_RETURN_ISSUE";
        }
    }

    /* JADX INFO: compiled from: ActionableSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/returns/business/actionablesummary/ActionableSummarySelection$ReturnToStation;", "Lcom/amazon/rabbit/returns/business/actionablesummary/ActionableSummarySelection;", "<init>", "()V", "stringValue", "", "getStringValue", "()Ljava/lang/String;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ReturnToStation extends ActionableSummarySelection {
        public static final ReturnToStation INSTANCE = new ReturnToStation();

        private ReturnToStation() {
            super(null);
        }

        @Override // com.amazon.rabbit.returns.business.actionablesummary.ActionableSummarySelection
        public String getStringValue() {
            return DASEGroceryMetricsDelegate.UIELEMENT.RETURN_TO_STATION;
        }
    }

    private ActionableSummarySelection() {
    }

    public /* synthetic */ ActionableSummarySelection(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getStringValue();
}
