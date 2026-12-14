package com.amazon.rabbit.android.payments.presentation.paymentmethodselection;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.payments.presentation.row.paymentsummary.ShowPaymentSummaryFragmentKt;
import com.amazon.rabbit.android.payments.util.PaymentMethodOption;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectPaymentMethodInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/payments/presentation/paymentmethodselection/SelectPaymentMethodViewState;", "", "<init>", "()V", "Empty", "ShowPaymentMethods", "Lcom/amazon/rabbit/android/payments/presentation/paymentmethodselection/SelectPaymentMethodViewState$Empty;", "Lcom/amazon/rabbit/android/payments/presentation/paymentmethodselection/SelectPaymentMethodViewState$ShowPaymentMethods;", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SelectPaymentMethodViewState {

    /* JADX INFO: compiled from: SelectPaymentMethodInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/payments/presentation/paymentmethodselection/SelectPaymentMethodViewState$Empty;", "Lcom/amazon/rabbit/android/payments/presentation/paymentmethodselection/SelectPaymentMethodViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Empty extends SelectPaymentMethodViewState {
        public static final Empty INSTANCE = new Empty();

        private Empty() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Empty);
        }

        public int hashCode() {
            return 2044474912;
        }

        public String toString() {
            return "Empty";
        }
    }

    /* JADX INFO: compiled from: SelectPaymentMethodInteractor.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/payments/presentation/paymentmethodselection/SelectPaymentMethodViewState$ShowPaymentMethods;", "Lcom/amazon/rabbit/android/payments/presentation/paymentmethodselection/SelectPaymentMethodViewState;", ShowPaymentSummaryFragmentKt.AMOUNT_TO_COLLECT, "", "availablePaymentMethods", "", "Lcom/amazon/rabbit/android/payments/util/PaymentMethodOption;", "<init>", "(Ljava/lang/String;Ljava/util/Set;)V", "getAmountToCollect", "()Ljava/lang/String;", "getAvailablePaymentMethods", "()Ljava/util/Set;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowPaymentMethods extends SelectPaymentMethodViewState {
        private final String amountToCollect;
        private final Set<PaymentMethodOption> availablePaymentMethods;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ShowPaymentMethods(String amountToCollect, Set<? extends PaymentMethodOption> availablePaymentMethods) {
            super(null);
            Intrinsics.checkNotNullParameter(amountToCollect, "amountToCollect");
            Intrinsics.checkNotNullParameter(availablePaymentMethods, "availablePaymentMethods");
            this.amountToCollect = amountToCollect;
            this.availablePaymentMethods = availablePaymentMethods;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ShowPaymentMethods copy$default(ShowPaymentMethods showPaymentMethods, String str, Set set, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = showPaymentMethods.amountToCollect;
            }
            if ((i2 & 2) != 0) {
                set = showPaymentMethods.availablePaymentMethods;
            }
            return showPaymentMethods.copy(str, set);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAmountToCollect() {
            return this.amountToCollect;
        }

        public final Set<PaymentMethodOption> component2() {
            return this.availablePaymentMethods;
        }

        public final ShowPaymentMethods copy(String amountToCollect, Set<? extends PaymentMethodOption> availablePaymentMethods) {
            Intrinsics.checkNotNullParameter(amountToCollect, "amountToCollect");
            Intrinsics.checkNotNullParameter(availablePaymentMethods, "availablePaymentMethods");
            return new ShowPaymentMethods(amountToCollect, availablePaymentMethods);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowPaymentMethods)) {
                return false;
            }
            ShowPaymentMethods showPaymentMethods = (ShowPaymentMethods) other;
            return Intrinsics.areEqual(this.amountToCollect, showPaymentMethods.amountToCollect) && Intrinsics.areEqual(this.availablePaymentMethods, showPaymentMethods.availablePaymentMethods);
        }

        public final String getAmountToCollect() {
            return this.amountToCollect;
        }

        public final Set<PaymentMethodOption> getAvailablePaymentMethods() {
            return this.availablePaymentMethods;
        }

        public int hashCode() {
            return this.availablePaymentMethods.hashCode() + (this.amountToCollect.hashCode() * 31);
        }

        public String toString() {
            return "ShowPaymentMethods(amountToCollect=" + this.amountToCollect + ", availablePaymentMethods=" + this.availablePaymentMethods + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private SelectPaymentMethodViewState() {
    }

    public /* synthetic */ SelectPaymentMethodViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
