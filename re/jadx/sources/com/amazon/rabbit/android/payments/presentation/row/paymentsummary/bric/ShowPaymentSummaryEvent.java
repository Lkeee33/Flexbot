package com.amazon.rabbit.android.payments.presentation.row.paymentsummary.bric;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShowPaymentSummaryInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/payments/presentation/row/paymentsummary/bric/ShowPaymentSummaryEvent;", "", "<init>", "()V", "MainButtonClicked", "PaymentSummaryShown", "Lcom/amazon/rabbit/android/payments/presentation/row/paymentsummary/bric/ShowPaymentSummaryEvent$MainButtonClicked;", "Lcom/amazon/rabbit/android/payments/presentation/row/paymentsummary/bric/ShowPaymentSummaryEvent$PaymentSummaryShown;", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ShowPaymentSummaryEvent {

    /* JADX INFO: compiled from: ShowPaymentSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/payments/presentation/row/paymentsummary/bric/ShowPaymentSummaryEvent$MainButtonClicked;", "Lcom/amazon/rabbit/android/payments/presentation/row/paymentsummary/bric/ShowPaymentSummaryEvent;", "durationMetric", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "<init>", "(Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;)V", "getDurationMetric", "()Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class MainButtonClicked extends ShowPaymentSummaryEvent {
        private final RabbitMetric durationMetric;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MainButtonClicked(RabbitMetric durationMetric) {
            super(null);
            Intrinsics.checkNotNullParameter(durationMetric, "durationMetric");
            this.durationMetric = durationMetric;
        }

        public static /* synthetic */ MainButtonClicked copy$default(MainButtonClicked mainButtonClicked, RabbitMetric rabbitMetric, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                rabbitMetric = mainButtonClicked.durationMetric;
            }
            return mainButtonClicked.copy(rabbitMetric);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RabbitMetric getDurationMetric() {
            return this.durationMetric;
        }

        public final MainButtonClicked copy(RabbitMetric durationMetric) {
            Intrinsics.checkNotNullParameter(durationMetric, "durationMetric");
            return new MainButtonClicked(durationMetric);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MainButtonClicked) && Intrinsics.areEqual(this.durationMetric, ((MainButtonClicked) other).durationMetric);
        }

        public final RabbitMetric getDurationMetric() {
            return this.durationMetric;
        }

        public int hashCode() {
            return this.durationMetric.hashCode();
        }

        public String toString() {
            return "MainButtonClicked(durationMetric=" + this.durationMetric + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ShowPaymentSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/payments/presentation/row/paymentsummary/bric/ShowPaymentSummaryEvent$PaymentSummaryShown;", "Lcom/amazon/rabbit/android/payments/presentation/row/paymentsummary/bric/ShowPaymentSummaryEvent;", "<init>", "()V", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PaymentSummaryShown extends ShowPaymentSummaryEvent {
        public static final PaymentSummaryShown INSTANCE = new PaymentSummaryShown();

        private PaymentSummaryShown() {
            super(null);
        }
    }

    private ShowPaymentSummaryEvent() {
    }

    public /* synthetic */ ShowPaymentSummaryEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
