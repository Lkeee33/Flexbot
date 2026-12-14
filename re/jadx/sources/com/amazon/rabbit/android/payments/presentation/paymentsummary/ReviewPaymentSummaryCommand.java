package com.amazon.rabbit.android.payments.presentation.paymentsummary;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ReviewPaymentSummaryInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/payments/presentation/paymentsummary/ReviewPaymentSummaryCommand;", "", "<init>", "()V", "Complete", "Failure", "Lcom/amazon/rabbit/android/payments/presentation/paymentsummary/ReviewPaymentSummaryCommand$Complete;", "Lcom/amazon/rabbit/android/payments/presentation/paymentsummary/ReviewPaymentSummaryCommand$Failure;", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ReviewPaymentSummaryCommand {

    /* JADX INFO: compiled from: ReviewPaymentSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/payments/presentation/paymentsummary/ReviewPaymentSummaryCommand$Complete;", "Lcom/amazon/rabbit/android/payments/presentation/paymentsummary/ReviewPaymentSummaryCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends ReviewPaymentSummaryCommand {
        public static final Complete INSTANCE = new Complete();

        private Complete() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Complete);
        }

        public int hashCode() {
            return 190299097;
        }

        public String toString() {
            return "Complete";
        }
    }

    /* JADX INFO: compiled from: ReviewPaymentSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/payments/presentation/paymentsummary/ReviewPaymentSummaryCommand$Failure;", "Lcom/amazon/rabbit/android/payments/presentation/paymentsummary/ReviewPaymentSummaryCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Failure extends ReviewPaymentSummaryCommand {
        public static final Failure INSTANCE = new Failure();

        private Failure() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Failure);
        }

        public int hashCode() {
            return 878564074;
        }

        public String toString() {
            return "Failure";
        }
    }

    private ReviewPaymentSummaryCommand() {
    }

    public /* synthetic */ ReviewPaymentSummaryCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
