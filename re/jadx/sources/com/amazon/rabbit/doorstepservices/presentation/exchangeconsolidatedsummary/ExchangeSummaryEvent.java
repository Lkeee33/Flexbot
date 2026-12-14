package com.amazon.rabbit.doorstepservices.presentation.exchangeconsolidatedsummary;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.doorstepservices.business.exchange.ExchangeResultType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExchangeConsolidatedSummaryInteractor.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\t\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ExchangeSummaryEvent;", "", "<init>", "()V", "Init", "SummaryPageRenderedEvent", "PrimaryButtonClicked", "ResendNotification", "NotificationSent", "CustomerResponseReceived", "CountdownElapsed", "ViewResumed", "ViewPaused", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ExchangeSummaryEvent$CountdownElapsed;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ExchangeSummaryEvent$CustomerResponseReceived;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ExchangeSummaryEvent$Init;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ExchangeSummaryEvent$NotificationSent;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ExchangeSummaryEvent$PrimaryButtonClicked;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ExchangeSummaryEvent$ResendNotification;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ExchangeSummaryEvent$SummaryPageRenderedEvent;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ExchangeSummaryEvent$ViewPaused;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ExchangeSummaryEvent$ViewResumed;", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ExchangeSummaryEvent {

    /* JADX INFO: compiled from: ExchangeConsolidatedSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ExchangeSummaryEvent$CountdownElapsed;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ExchangeSummaryEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CountdownElapsed extends ExchangeSummaryEvent {
        public static final CountdownElapsed INSTANCE = new CountdownElapsed();

        private CountdownElapsed() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof CountdownElapsed);
        }

        public int hashCode() {
            return 1200896071;
        }

        public String toString() {
            return "CountdownElapsed";
        }
    }

    /* JADX INFO: compiled from: ExchangeConsolidatedSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ExchangeSummaryEvent$CustomerResponseReceived;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ExchangeSummaryEvent;", "customerChoice", "Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;", "<init>", "(Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;)V", "getCustomerChoice$RabbitAndroidDoorStepServices_release", "()Lcom/amazon/rabbit/doorstepservices/business/exchange/ExchangeResultType;", "component1", "component1$RabbitAndroidDoorStepServices_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CustomerResponseReceived extends ExchangeSummaryEvent {
        private final ExchangeResultType customerChoice;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CustomerResponseReceived(ExchangeResultType customerChoice) {
            super(null);
            Intrinsics.checkNotNullParameter(customerChoice, "customerChoice");
            this.customerChoice = customerChoice;
        }

        public static /* synthetic */ CustomerResponseReceived copy$default(CustomerResponseReceived customerResponseReceived, ExchangeResultType exchangeResultType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                exchangeResultType = customerResponseReceived.customerChoice;
            }
            return customerResponseReceived.copy(exchangeResultType);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidDoorStepServices_release, reason: from getter */
        public final ExchangeResultType getCustomerChoice() {
            return this.customerChoice;
        }

        public final CustomerResponseReceived copy(ExchangeResultType customerChoice) {
            Intrinsics.checkNotNullParameter(customerChoice, "customerChoice");
            return new CustomerResponseReceived(customerChoice);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CustomerResponseReceived) && this.customerChoice == ((CustomerResponseReceived) other).customerChoice;
        }

        public final ExchangeResultType getCustomerChoice$RabbitAndroidDoorStepServices_release() {
            return this.customerChoice;
        }

        public int hashCode() {
            return this.customerChoice.hashCode();
        }

        public String toString() {
            return "CustomerResponseReceived(customerChoice=" + this.customerChoice + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ExchangeConsolidatedSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ExchangeSummaryEvent$Init;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ExchangeSummaryEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Init extends ExchangeSummaryEvent {
        public static final Init INSTANCE = new Init();

        private Init() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Init);
        }

        public int hashCode() {
            return 2044964172;
        }

        public String toString() {
            return "Init";
        }
    }

    /* JADX INFO: compiled from: ExchangeConsolidatedSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ExchangeSummaryEvent$NotificationSent;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ExchangeSummaryEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NotificationSent extends ExchangeSummaryEvent {
        public static final NotificationSent INSTANCE = new NotificationSent();

        private NotificationSent() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NotificationSent);
        }

        public int hashCode() {
            return -1622594209;
        }

        public String toString() {
            return "NotificationSent";
        }
    }

    /* JADX INFO: compiled from: ExchangeConsolidatedSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ExchangeSummaryEvent$PrimaryButtonClicked;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ExchangeSummaryEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PrimaryButtonClicked extends ExchangeSummaryEvent {
        public static final PrimaryButtonClicked INSTANCE = new PrimaryButtonClicked();

        private PrimaryButtonClicked() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PrimaryButtonClicked);
        }

        public int hashCode() {
            return 1416145391;
        }

        public String toString() {
            return "PrimaryButtonClicked";
        }
    }

    /* JADX INFO: compiled from: ExchangeConsolidatedSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ExchangeSummaryEvent$ResendNotification;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ExchangeSummaryEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ResendNotification extends ExchangeSummaryEvent {
        public static final ResendNotification INSTANCE = new ResendNotification();

        private ResendNotification() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ResendNotification);
        }

        public int hashCode() {
            return -380299262;
        }

        public String toString() {
            return "ResendNotification";
        }
    }

    /* JADX INFO: compiled from: ExchangeConsolidatedSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ExchangeSummaryEvent$SummaryPageRenderedEvent;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ExchangeSummaryEvent;", "report", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ExchangeSummaryReport;", "<init>", "(Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ExchangeSummaryReport;)V", "getReport$RabbitAndroidDoorStepServices_release", "()Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ExchangeSummaryReport;", "component1", "component1$RabbitAndroidDoorStepServices_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SummaryPageRenderedEvent extends ExchangeSummaryEvent {
        private final ExchangeSummaryReport report;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SummaryPageRenderedEvent(ExchangeSummaryReport report) {
            super(null);
            Intrinsics.checkNotNullParameter(report, "report");
            this.report = report;
        }

        public static /* synthetic */ SummaryPageRenderedEvent copy$default(SummaryPageRenderedEvent summaryPageRenderedEvent, ExchangeSummaryReport exchangeSummaryReport, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                exchangeSummaryReport = summaryPageRenderedEvent.report;
            }
            return summaryPageRenderedEvent.copy(exchangeSummaryReport);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidDoorStepServices_release, reason: from getter */
        public final ExchangeSummaryReport getReport() {
            return this.report;
        }

        public final SummaryPageRenderedEvent copy(ExchangeSummaryReport report) {
            Intrinsics.checkNotNullParameter(report, "report");
            return new SummaryPageRenderedEvent(report);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SummaryPageRenderedEvent) && Intrinsics.areEqual(this.report, ((SummaryPageRenderedEvent) other).report);
        }

        public final ExchangeSummaryReport getReport$RabbitAndroidDoorStepServices_release() {
            return this.report;
        }

        public int hashCode() {
            return this.report.hashCode();
        }

        public String toString() {
            return "SummaryPageRenderedEvent(report=" + this.report + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ExchangeConsolidatedSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ExchangeSummaryEvent$ViewPaused;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ExchangeSummaryEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ViewPaused extends ExchangeSummaryEvent {
        public static final ViewPaused INSTANCE = new ViewPaused();

        private ViewPaused() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ViewPaused);
        }

        public int hashCode() {
            return -1649697937;
        }

        public String toString() {
            return "ViewPaused";
        }
    }

    /* JADX INFO: compiled from: ExchangeConsolidatedSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ExchangeSummaryEvent$ViewResumed;", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummary/ExchangeSummaryEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ViewResumed extends ExchangeSummaryEvent {
        public static final ViewResumed INSTANCE = new ViewResumed();

        private ViewResumed() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ViewResumed);
        }

        public int hashCode() {
            return -2008251466;
        }

        public String toString() {
            return "ViewResumed";
        }
    }

    private ExchangeSummaryEvent() {
    }

    public /* synthetic */ ExchangeSummaryEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
