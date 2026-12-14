package com.amazon.rabbit.android.payments.presentation.row.paymentsummary.bric;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShowPaymentSummaryInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/payments/presentation/row/paymentsummary/bric/ShowPaymentSummaryViewState;", "", "paymentSummary", "Lcom/amazon/rabbit/android/payments/presentation/row/paymentsummary/bric/PaymentSummary;", "<init>", "(Lcom/amazon/rabbit/android/payments/presentation/row/paymentsummary/bric/PaymentSummary;)V", "getPaymentSummary", "()Lcom/amazon/rabbit/android/payments/presentation/row/paymentsummary/bric/PaymentSummary;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ShowPaymentSummaryViewState {
    private final PaymentSummary paymentSummary;

    public ShowPaymentSummaryViewState(PaymentSummary paymentSummary) {
        Intrinsics.checkNotNullParameter(paymentSummary, "paymentSummary");
        this.paymentSummary = paymentSummary;
    }

    public static /* synthetic */ ShowPaymentSummaryViewState copy$default(ShowPaymentSummaryViewState showPaymentSummaryViewState, PaymentSummary paymentSummary, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            paymentSummary = showPaymentSummaryViewState.paymentSummary;
        }
        return showPaymentSummaryViewState.copy(paymentSummary);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PaymentSummary getPaymentSummary() {
        return this.paymentSummary;
    }

    public final ShowPaymentSummaryViewState copy(PaymentSummary paymentSummary) {
        Intrinsics.checkNotNullParameter(paymentSummary, "paymentSummary");
        return new ShowPaymentSummaryViewState(paymentSummary);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ShowPaymentSummaryViewState) && Intrinsics.areEqual(this.paymentSummary, ((ShowPaymentSummaryViewState) other).paymentSummary);
    }

    public final PaymentSummary getPaymentSummary() {
        return this.paymentSummary;
    }

    public int hashCode() {
        return this.paymentSummary.hashCode();
    }

    public String toString() {
        return "ShowPaymentSummaryViewState(paymentSummary=" + this.paymentSummary + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
