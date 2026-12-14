package com.amazon.rabbit.android.payments.presentation.paymentmethodselection;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.payments.util.PaymentMethodOption;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectPaymentMethodInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/payments/presentation/paymentmethodselection/SelectPaymentMethodEvent;", "", "<init>", "()V", "Initialize", "PaymentMethodSelected", "Lcom/amazon/rabbit/android/payments/presentation/paymentmethodselection/SelectPaymentMethodEvent$Initialize;", "Lcom/amazon/rabbit/android/payments/presentation/paymentmethodselection/SelectPaymentMethodEvent$PaymentMethodSelected;", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SelectPaymentMethodEvent {

    /* JADX INFO: compiled from: SelectPaymentMethodInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/payments/presentation/paymentmethodselection/SelectPaymentMethodEvent$Initialize;", "Lcom/amazon/rabbit/android/payments/presentation/paymentmethodselection/SelectPaymentMethodEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Initialize extends SelectPaymentMethodEvent {
        public static final Initialize INSTANCE = new Initialize();

        private Initialize() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Initialize);
        }

        public int hashCode() {
            return 782270895;
        }

        public String toString() {
            return "Initialize";
        }
    }

    /* JADX INFO: compiled from: SelectPaymentMethodInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/payments/presentation/paymentmethodselection/SelectPaymentMethodEvent$PaymentMethodSelected;", "Lcom/amazon/rabbit/android/payments/presentation/paymentmethodselection/SelectPaymentMethodEvent;", "method", "Lcom/amazon/rabbit/android/payments/util/PaymentMethodOption;", "<init>", "(Lcom/amazon/rabbit/android/payments/util/PaymentMethodOption;)V", "getMethod", "()Lcom/amazon/rabbit/android/payments/util/PaymentMethodOption;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PaymentMethodSelected extends SelectPaymentMethodEvent {
        private final PaymentMethodOption method;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PaymentMethodSelected(PaymentMethodOption method) {
            super(null);
            Intrinsics.checkNotNullParameter(method, "method");
            this.method = method;
        }

        public static /* synthetic */ PaymentMethodSelected copy$default(PaymentMethodSelected paymentMethodSelected, PaymentMethodOption paymentMethodOption, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                paymentMethodOption = paymentMethodSelected.method;
            }
            return paymentMethodSelected.copy(paymentMethodOption);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PaymentMethodOption getMethod() {
            return this.method;
        }

        public final PaymentMethodSelected copy(PaymentMethodOption method) {
            Intrinsics.checkNotNullParameter(method, "method");
            return new PaymentMethodSelected(method);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PaymentMethodSelected) && this.method == ((PaymentMethodSelected) other).method;
        }

        public final PaymentMethodOption getMethod() {
            return this.method;
        }

        public int hashCode() {
            return this.method.hashCode();
        }

        public String toString() {
            return "PaymentMethodSelected(method=" + this.method + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private SelectPaymentMethodEvent() {
    }

    public /* synthetic */ SelectPaymentMethodEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
