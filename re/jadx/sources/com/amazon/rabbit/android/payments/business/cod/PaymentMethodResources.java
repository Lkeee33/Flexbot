package com.amazon.rabbit.android.payments.business.cod;

import androidx.annotation.StringRes;
import com.amazon.rabbit.android.payments.sdk.R;
import com.amazon.rabbit.ees.PaymentType;
import com.amazon.rabbit.payments.common.model.PaymentMethod;

/* JADX INFO: loaded from: classes9.dex */
public class PaymentMethodResources {

    /* JADX INFO: renamed from: com.amazon.rabbit.android.payments.business.cod.PaymentMethodResources$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$amazon$rabbit$payments$common$model$PaymentMethod;

        static {
            int[] iArr = new int[PaymentMethod.values().length];
            $SwitchMap$com$amazon$rabbit$payments$common$model$PaymentMethod = iArr;
            try {
                iArr[PaymentMethod.CASH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$payments$common$model$PaymentMethod[PaymentMethod.CARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @StringRes
    public static int getAmountPaidStringId(PaymentMethod paymentMethod) {
        int i2 = AnonymousClass1.$SwitchMap$com$amazon$rabbit$payments$common$model$PaymentMethod[paymentMethod.ordinal()];
        if (i2 == 1) {
            return R.string.cash_on_delivery_title_paid_in_cash;
        }
        if (i2 == 2) {
            return R.string.cash_on_delivery_title_paid_with_card;
        }
        throw new IllegalArgumentException("Unknown PaymentMethod: " + paymentMethod);
    }

    public static PaymentType getEesPaymentType(PaymentMethod paymentMethod) {
        int i2 = AnonymousClass1.$SwitchMap$com$amazon$rabbit$payments$common$model$PaymentMethod[paymentMethod.ordinal()];
        if (i2 == 1) {
            return PaymentType.CASH;
        }
        if (i2 == 2) {
            return PaymentType.MPOS;
        }
        throw new IllegalArgumentException("Unknown PaymentMethod: " + paymentMethod);
    }

    @StringRes
    public static int getNameStringId(PaymentMethod paymentMethod) {
        int i2 = AnonymousClass1.$SwitchMap$com$amazon$rabbit$payments$common$model$PaymentMethod[paymentMethod.ordinal()];
        if (i2 == 1) {
            return R.string.cod_payment_method_cash;
        }
        if (i2 == 2) {
            return R.string.cod_payment_method_card;
        }
        throw new IllegalArgumentException("Unknown PaymentMethod: " + paymentMethod);
    }

    public static com.amazon.rabbit.itinerarycontract.tr.PaymentMethod getPtrsPaymentMethod(PaymentMethod paymentMethod) {
        int i2 = AnonymousClass1.$SwitchMap$com$amazon$rabbit$payments$common$model$PaymentMethod[paymentMethod.ordinal()];
        if (i2 == 1) {
            return com.amazon.rabbit.itinerarycontract.tr.PaymentMethod.CASH;
        }
        if (i2 == 2) {
            return com.amazon.rabbit.itinerarycontract.tr.PaymentMethod.MPOS;
        }
        throw new IllegalArgumentException("Unknown PaymentMethod: " + paymentMethod);
    }

    public static String getValue(PaymentMethod paymentMethod) {
        return AnonymousClass1.$SwitchMap$com$amazon$rabbit$payments$common$model$PaymentMethod[paymentMethod.ordinal()] != 2 ? paymentMethod.name() : "MPOS";
    }
}
