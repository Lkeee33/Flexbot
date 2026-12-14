package com.amazon.rabbit.android.payments.presentation.paymentsummary;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ReviewPaymentSummaryInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/payments/presentation/paymentsummary/ReviewPaymentSummaryEvent;", "", "<init>", "()V", "Initialize", "PrimaryButtonClicked", "Lcom/amazon/rabbit/android/payments/presentation/paymentsummary/ReviewPaymentSummaryEvent$Initialize;", "Lcom/amazon/rabbit/android/payments/presentation/paymentsummary/ReviewPaymentSummaryEvent$PrimaryButtonClicked;", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ReviewPaymentSummaryEvent {

    /* JADX INFO: compiled from: ReviewPaymentSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/payments/presentation/paymentsummary/ReviewPaymentSummaryEvent$Initialize;", "Lcom/amazon/rabbit/android/payments/presentation/paymentsummary/ReviewPaymentSummaryEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Initialize extends ReviewPaymentSummaryEvent {
        public static final Initialize INSTANCE = new Initialize();

        private Initialize() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Initialize);
        }

        public int hashCode() {
            return 901029569;
        }

        public String toString() {
            return "Initialize";
        }
    }

    /* JADX INFO: compiled from: ReviewPaymentSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/payments/presentation/paymentsummary/ReviewPaymentSummaryEvent$PrimaryButtonClicked;", "Lcom/amazon/rabbit/android/payments/presentation/paymentsummary/ReviewPaymentSummaryEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PrimaryButtonClicked extends ReviewPaymentSummaryEvent {
        public static final PrimaryButtonClicked INSTANCE = new PrimaryButtonClicked();

        private PrimaryButtonClicked() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PrimaryButtonClicked);
        }

        public int hashCode() {
            return 928621476;
        }

        public String toString() {
            return "PrimaryButtonClicked";
        }
    }

    private ReviewPaymentSummaryEvent() {
    }

    public /* synthetic */ ReviewPaymentSummaryEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
