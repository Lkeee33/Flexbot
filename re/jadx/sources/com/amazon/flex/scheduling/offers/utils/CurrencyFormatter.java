package com.amazon.flex.scheduling.offers.utils;

import android.content.res.Resources;
import android.icu.text.NumberFormat;
import android.icu.util.Currency;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.currency.Money;
import com.google.common.base.MoreObjects;
import java.math.BigDecimal;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CurrencyFormatter.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u001a\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\"\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\r\u001a\u00020\u000eJ\"\u0010\u000f\u001a\u00020\u00102\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/offers/utils/CurrencyFormatter;", "", "<init>", "()V", "bigDecimalToMoney", "Lcom/amazon/rabbit/android/data/currency/Money;", "currency", "", "price", "Ljava/math/BigDecimal;", "getFormattedPrice", "formatPrice", "currencyCode", "display", "Lcom/amazon/flex/scheduling/offers/utils/TrailingZeroDisplay;", "determineMinimumFractionDigits", "", "defaultDigits", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CurrencyFormatter {
    public static final int $stable = 0;
    public static final CurrencyFormatter INSTANCE = new CurrencyFormatter();

    private CurrencyFormatter() {
    }

    private final Money bigDecimalToMoney(String currency, BigDecimal price) {
        return new Money((BigDecimal) MoreObjects.firstNonNull(price, BigDecimal.valueOf(0L)), (String) MoreObjects.firstNonNull(currency, ""));
    }

    private final int determineMinimumFractionDigits(BigDecimal price, TrailingZeroDisplay display, int defaultDigits) {
        if (price != null) {
            int iScale = price.stripTrailingZeros().scale();
            BigDecimal bigDecimal = BigDecimal.ZERO;
            if (iScale <= bigDecimal.intValue() && display == TrailingZeroDisplay.HIDE_IF_WHOLE) {
                return bigDecimal.intValue();
            }
        }
        return defaultDigits;
    }

    public static /* synthetic */ String formatPrice$default(CurrencyFormatter currencyFormatter, String str, BigDecimal bigDecimal, TrailingZeroDisplay trailingZeroDisplay, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            trailingZeroDisplay = TrailingZeroDisplay.AUTO;
        }
        return currencyFormatter.formatPrice(str, bigDecimal, trailingZeroDisplay);
    }

    public final String formatPrice(String currencyCode, BigDecimal price, TrailingZeroDisplay display) {
        Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
        Intrinsics.checkNotNullParameter(display, "display");
        Currency currency = Currency.getInstance(currencyCode);
        int defaultFractionDigits = currency.getDefaultFractionDigits();
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(Resources.getSystem().getConfiguration().getLocales().get(0));
        currencyInstance.setCurrency(currency);
        currencyInstance.setMinimumFractionDigits(INSTANCE.determineMinimumFractionDigits(price, display, defaultFractionDigits));
        currencyInstance.setMaximumFractionDigits(defaultFractionDigits);
        String str = currencyInstance.format(price);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Deprecated
    public final String getFormattedPrice(String currency, BigDecimal price) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        return new FSKCurrencyFormat().format(bigDecimalToMoney(currency, price));
    }
}
