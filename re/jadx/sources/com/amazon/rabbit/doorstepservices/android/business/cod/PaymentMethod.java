package com.amazon.rabbit.doorstepservices.android.business.cod;

import androidx.annotation.StringRes;
import com.amazon.rabbit.doorstepservices.R;
import com.amazon.rabbit.ees.PaymentType;

/* JADX INFO: loaded from: classes15.dex */
public enum PaymentMethod {
    CASH(R.string.cod_payment_method_cash, R.string.cash_on_delivery_title_paid_in_cash, PaymentType.CASH, com.amazon.rabbit.itinerarycontract.tr.PaymentMethod.CASH),
    CARD(R.string.cod_payment_method_card, R.string.cash_on_delivery_title_paid_with_card, PaymentType.MPOS, com.amazon.rabbit.itinerarycontract.tr.PaymentMethod.MPOS);

    private static final String MPOS = "MPOS";

    @StringRes
    public final int amountPaidStringId;
    public final PaymentType eesPaymentType;

    @StringRes
    public final int nameStringId;
    public final com.amazon.rabbit.itinerarycontract.tr.PaymentMethod ptrsPaymentMethod;

    PaymentMethod(int i2, int i3, PaymentType paymentType, com.amazon.rabbit.itinerarycontract.tr.PaymentMethod paymentMethod) {
        this.nameStringId = i2;
        this.amountPaidStringId = i3;
        this.eesPaymentType = paymentType;
        this.ptrsPaymentMethod = paymentMethod;
    }

    public String getValue() {
        return this == CARD ? MPOS : name();
    }
}
