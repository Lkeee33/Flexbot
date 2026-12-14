package com.amazon.rabbit.payments.common.currency;

import com.amazon.rabbit.android.data.currency.Money;
import com.withpersona.sdk2.inquiry.network.dto.InquiryField;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RabbitCurrencyFormat.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0013\b\u0017\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/payments/common/currency/RabbitCurrencyFormat;", "", "<init>", "()V", "locale", "Ljava/util/Locale;", "(Ljava/util/Locale;)V", "currencyFormat", "Ljava/text/NumberFormat;", "hideFractionalZeroes", "", "setHideFractionalZeroes", "", "format", "", "money", "Lcom/amazon/rabbit/android/data/currency/Money;", "isInteger", InquiryField.FloatField.TYPE2, "Ljava/math/BigDecimal;", "RabbitAndroidPayments-Public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RabbitCurrencyFormat {
    private NumberFormat currencyFormat;
    private boolean hideFractionalZeroes;

    public RabbitCurrencyFormat() {
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(Locale.getDefault());
        Intrinsics.checkNotNullExpressionValue(currencyInstance, "getCurrencyInstance(...)");
        this.currencyFormat = currencyInstance;
    }

    public RabbitCurrencyFormat(Locale locale) {
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(locale);
        Intrinsics.checkNotNullExpressionValue(currencyInstance, "getCurrencyInstance(...)");
        this.currencyFormat = currencyInstance;
    }

    private final boolean isInteger(BigDecimal number) {
        return number.signum() == 0 || number.scale() <= 0 || number.stripTrailingZeros().scale() <= 0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    public final String format(Money money) {
        Intrinsics.checkNotNullParameter(money, "money");
        this.currencyFormat.setCurrency(money.currency);
        if (this.hideFractionalZeroes) {
            BigDecimal amount = money.amount;
            Intrinsics.checkNotNullExpressionValue(amount, "amount");
            if (isInteger(amount)) {
                this.currencyFormat.setMinimumFractionDigits(0);
            } else {
                this.currencyFormat.setMinimumFractionDigits(money.currency.getDefaultFractionDigits());
            }
        } else {
            this.currencyFormat.setMinimumFractionDigits(money.currency.getDefaultFractionDigits());
        }
        String str = this.currencyFormat.format(money.amount);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final void setHideFractionalZeroes(boolean hideFractionalZeroes) {
        this.hideFractionalZeroes = hideFractionalZeroes;
    }
}
