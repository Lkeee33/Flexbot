package com.amazon.rabbit.android.payments.sdk.presentation;

import com.amazon.rabbit.android.darkmode.presentation.FragmentWithDarkMode;
import com.amazon.rabbit.android.data.currency.Money;
import com.amazon.rabbit.android.payments.sdk.presentation.view.CashOnDeliveryPaymentView;
import com.amazon.rabbit.payments.common.currency.RabbitCurrencyFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CashOnDeliveryFragment.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b&\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0010\u001a\u00020\u0011H\u0004R\u001a\u0010\u0004\u001a\u00020\u0005X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/presentation/CashOnDeliveryFragment;", "Lcom/amazon/rabbit/android/darkmode/presentation/FragmentWithDarkMode;", "<init>", "()V", "cashOnDeliveryPaymentView", "Lcom/amazon/rabbit/android/payments/sdk/presentation/view/CashOnDeliveryPaymentView;", "getCashOnDeliveryPaymentView", "()Lcom/amazon/rabbit/android/payments/sdk/presentation/view/CashOnDeliveryPaymentView;", "setCashOnDeliveryPaymentView", "(Lcom/amazon/rabbit/android/payments/sdk/presentation/view/CashOnDeliveryPaymentView;)V", "balanceDue", "Lcom/amazon/rabbit/android/data/currency/Money;", "getBalanceDue", "()Lcom/amazon/rabbit/android/data/currency/Money;", "setBalanceDue", "(Lcom/amazon/rabbit/android/data/currency/Money;)V", "enableCodDetailsView", "", "Companion", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CashOnDeliveryFragment extends FragmentWithDarkMode {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "CashOnDeliveryFragment";
    protected Money balanceDue;
    protected CashOnDeliveryPaymentView cashOnDeliveryPaymentView;

    /* JADX INFO: compiled from: CashOnDeliveryFragment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0019\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/presentation/CashOnDeliveryFragment$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getTAG() {
            return CashOnDeliveryFragment.TAG;
        }
    }

    public final void enableCodDetailsView() {
        getCashOnDeliveryPaymentView().setAmount(new RabbitCurrencyFormat().format(getBalanceDue()));
    }

    public final Money getBalanceDue() {
        Money money = this.balanceDue;
        if (money != null) {
            return money;
        }
        Intrinsics.throwUninitializedPropertyAccessException("balanceDue");
        return null;
    }

    public final CashOnDeliveryPaymentView getCashOnDeliveryPaymentView() {
        CashOnDeliveryPaymentView cashOnDeliveryPaymentView = this.cashOnDeliveryPaymentView;
        if (cashOnDeliveryPaymentView != null) {
            return cashOnDeliveryPaymentView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cashOnDeliveryPaymentView");
        return null;
    }

    public final void setBalanceDue(Money money) {
        Intrinsics.checkNotNullParameter(money, "<set-?>");
        this.balanceDue = money;
    }

    public final void setCashOnDeliveryPaymentView(CashOnDeliveryPaymentView cashOnDeliveryPaymentView) {
        Intrinsics.checkNotNullParameter(cashOnDeliveryPaymentView, "<set-?>");
        this.cashOnDeliveryPaymentView = cashOnDeliveryPaymentView;
    }
}
