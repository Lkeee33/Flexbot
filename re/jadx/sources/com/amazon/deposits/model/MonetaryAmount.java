package com.amazon.deposits.model;

import com.amazon.rabbit.android.presentation.core.Extras;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MonetaryAmount.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0000H\u0086\u0002J\u0011\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0000H\u0086\u0002J\u0011\u0010\u000f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0000H\u0086\u0002J\u0011\u0010\u000f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0010H\u0086\u0002J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0014H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/deposits/model/MonetaryAmount;", "", "amount", "Ljava/math/BigDecimal;", "currencyUnit", "Ljava/util/Currency;", "<init>", "(Ljava/math/BigDecimal;Ljava/util/Currency;)V", "getAmount", "()Ljava/math/BigDecimal;", "getCurrencyUnit", "()Ljava/util/Currency;", "plus", "other", "minus", "times", "", "checkCurrencyUnitsForEquality", "", "opType", "", "Companion", "DepositsRefundSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MonetaryAmount {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final MonetaryAmount ZERO;
    private final BigDecimal amount;
    private final Currency currencyUnit;

    /* JADX INFO: compiled from: MonetaryAmount.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/amazon/deposits/model/MonetaryAmount$Companion;", "", "<init>", "()V", "ZERO", "Lcom/amazon/deposits/model/MonetaryAmount;", "getZERO", "()Lcom/amazon/deposits/model/MonetaryAmount;", "getZero", "locale", "Ljava/util/Locale;", "DepositsRefundSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MonetaryAmount getZERO() {
            return MonetaryAmount.ZERO;
        }

        public final MonetaryAmount getZero(Locale locale) {
            Intrinsics.checkNotNullParameter(locale, "locale");
            try {
                BigDecimal ZERO = BigDecimal.ZERO;
                Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
                Currency currency = Currency.getInstance(locale);
                Intrinsics.checkNotNullExpressionValue(currency, "getInstance(...)");
                return new MonetaryAmount(ZERO, currency);
            } catch (IllegalArgumentException unused) {
                BigDecimal ZERO2 = BigDecimal.ZERO;
                Intrinsics.checkNotNullExpressionValue(ZERO2, "ZERO");
                Currency currency2 = Currency.getInstance(Extras.INVALID_CURRENCY);
                Intrinsics.checkNotNullExpressionValue(currency2, "getInstance(...)");
                return new MonetaryAmount(ZERO2, currency2);
            }
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        ZERO = companion.getZero(locale);
    }

    public MonetaryAmount(BigDecimal amount, Currency currencyUnit) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(currencyUnit, "currencyUnit");
        this.amount = amount;
        this.currencyUnit = currencyUnit;
    }

    private final void checkCurrencyUnitsForEquality(Currency other, String opType) {
        if (!this.currencyUnit.equals(other)) {
            throw new IllegalArgumentException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Currency units must be same for ", opType, " operation"));
        }
    }

    public final BigDecimal getAmount() {
        return this.amount;
    }

    public final Currency getCurrencyUnit() {
        return this.currencyUnit;
    }

    public final MonetaryAmount minus(MonetaryAmount other) {
        Intrinsics.checkNotNullParameter(other, "other");
        checkCurrencyUnitsForEquality(other.currencyUnit, "Subtract");
        BigDecimal bigDecimalSubtract = this.amount.subtract(other.amount);
        Intrinsics.checkNotNullExpressionValue(bigDecimalSubtract, "subtract(...)");
        return new MonetaryAmount(bigDecimalSubtract, this.currencyUnit);
    }

    public final MonetaryAmount plus(MonetaryAmount other) {
        Intrinsics.checkNotNullParameter(other, "other");
        checkCurrencyUnitsForEquality(other.currencyUnit, "Add");
        BigDecimal bigDecimalAdd = this.amount.add(other.amount);
        Intrinsics.checkNotNullExpressionValue(bigDecimalAdd, "add(...)");
        return new MonetaryAmount(bigDecimalAdd, this.currencyUnit);
    }

    public final MonetaryAmount times(int other) {
        BigDecimal bigDecimalMultiply = this.amount.multiply(new BigDecimal(String.valueOf(other)));
        Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply, "multiply(...)");
        return new MonetaryAmount(bigDecimalMultiply, this.currencyUnit);
    }

    public final MonetaryAmount times(MonetaryAmount other) {
        Intrinsics.checkNotNullParameter(other, "other");
        checkCurrencyUnitsForEquality(other.currencyUnit, "Multiply");
        BigDecimal bigDecimalMultiply = this.amount.multiply(other.amount);
        Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply, "multiply(...)");
        return new MonetaryAmount(bigDecimalMultiply, this.currencyUnit);
    }
}
