package com.amazon.rabbit.android.payments.presentation.paymentmethodselection;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.payments.util.PaymentMethodOption;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectPaymentMethodInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/payments/presentation/paymentmethodselection/SelectPaymentMethodCommand;", "", "<init>", "()V", "Complete", "Failure", "Lcom/amazon/rabbit/android/payments/presentation/paymentmethodselection/SelectPaymentMethodCommand$Complete;", "Lcom/amazon/rabbit/android/payments/presentation/paymentmethodselection/SelectPaymentMethodCommand$Failure;", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SelectPaymentMethodCommand {

    /* JADX INFO: compiled from: SelectPaymentMethodInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/payments/presentation/paymentmethodselection/SelectPaymentMethodCommand$Complete;", "Lcom/amazon/rabbit/android/payments/presentation/paymentmethodselection/SelectPaymentMethodCommand;", "selectedMethod", "Lcom/amazon/rabbit/android/payments/util/PaymentMethodOption;", "<init>", "(Lcom/amazon/rabbit/android/payments/util/PaymentMethodOption;)V", "getSelectedMethod", "()Lcom/amazon/rabbit/android/payments/util/PaymentMethodOption;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends SelectPaymentMethodCommand {
        private final PaymentMethodOption selectedMethod;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(PaymentMethodOption selectedMethod) {
            super(null);
            Intrinsics.checkNotNullParameter(selectedMethod, "selectedMethod");
            this.selectedMethod = selectedMethod;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, PaymentMethodOption paymentMethodOption, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                paymentMethodOption = complete.selectedMethod;
            }
            return complete.copy(paymentMethodOption);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PaymentMethodOption getSelectedMethod() {
            return this.selectedMethod;
        }

        public final Complete copy(PaymentMethodOption selectedMethod) {
            Intrinsics.checkNotNullParameter(selectedMethod, "selectedMethod");
            return new Complete(selectedMethod);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && this.selectedMethod == ((Complete) other).selectedMethod;
        }

        public final PaymentMethodOption getSelectedMethod() {
            return this.selectedMethod;
        }

        public int hashCode() {
            return this.selectedMethod.hashCode();
        }

        public String toString() {
            return "Complete(selectedMethod=" + this.selectedMethod + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: SelectPaymentMethodInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/payments/presentation/paymentmethodselection/SelectPaymentMethodCommand$Failure;", "Lcom/amazon/rabbit/android/payments/presentation/paymentmethodselection/SelectPaymentMethodCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Failure extends SelectPaymentMethodCommand {
        public static final Failure INSTANCE = new Failure();

        private Failure() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Failure);
        }

        public int hashCode() {
            return -233645508;
        }

        public String toString() {
            return "Failure";
        }
    }

    private SelectPaymentMethodCommand() {
    }

    public /* synthetic */ SelectPaymentMethodCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
